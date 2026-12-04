/*
 * Decompiled with CFR 0.152.
 */
package net.donila.friend.mind;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.donila.friend.McFriend;
import net.donila.friend.mind.Llm;
import net.donila.friend.mind.Prompt;
import net.donila.friend.mind.Settings;
import net.donila.friend.mind.Transcript;

public class Mind {
    private final Queue<String> ready = new ConcurrentLinkedQueue<String>();
    private final AtomicBoolean thinking = new AtomicBoolean(false);

    public boolean isThinking() {
        return this.thinking.get();
    }

    public boolean ask(String playerName, String memory, String situation) {
        Settings settings = Settings.get();
        if (!settings.enabled) {
            return false;
        }
        if (!this.thinking.compareAndSet(false, true)) {
            return false;
        }
        String system = Prompt.system(playerName, memory);
        Transcript.rememberSystem(system);
        long started = System.currentTimeMillis();
        Llm.ask(settings.forRequest(), system, situation).whenComplete((answer, error) -> {
            long millis = System.currentTimeMillis() - started;
            if (error != null) {
                String why = Mind.rootMessage(error);
                McFriend.LOGGER.warn("Мозг молчит: {}", (Object)why);
                Transcript.add(situation, why, millis, true);
            } else if (answer != null && !answer.isBlank()) {
                this.ready.add((String)answer);
                Transcript.add(situation, answer, millis, false);
            }
            this.thinking.set(false);
        });
        return true;
    }

    public String take() {
        return this.ready.poll();
    }

    private static String rootMessage(Throwable e) {
        Throwable t = e;
        while (t.getCause() != null) {
            t = t.getCause();
        }
        return t.getMessage() == null ? t.getClass().getSimpleName() : t.getMessage();
    }
}

