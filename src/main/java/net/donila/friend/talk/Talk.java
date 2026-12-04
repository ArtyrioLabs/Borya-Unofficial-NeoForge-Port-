/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.loader.api.FabricLoader
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.network.chat.ClickEvent
 *  net.minecraft.network.chat.ClickEvent.Action
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.HoverEvent
 *  net.minecraft.network.chat.HoverEvent.Action
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.talk;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.donila.friend.McFriend;
import net.donila.friend.diary.Diary;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.meter.Meter;
import net.donila.friend.compat.fabric.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;

public final class Talk {
    public static final String МОЛЧИТ = "молчит";
    public static final String ДАЛ_ВЕЩЬ = "дал вещь";
    public static final int LONGEST_WAIT = 600;
    static final String COMMAND = "mcfriend";
    static final int SILENCE = -1;
    private static final Map<Long, Line> open = new HashMap<Long, Line>();
    private static long nextId = 1L;

    private Talk() {
    }

    public static Line begin(BoryaEntity who, ServerPlayer to, String name, String task, List<String> answers, boolean wait, int seconds, boolean llm, Object чья) {
        MinecraftServer server = to.server;
        ArrayList<String> own = new ArrayList<String>();
        boolean wantsGift = false;
        for (String answer : answers) {
            if (МОЛЧИТ.equals(answer)) continue;
            if (ДАЛ_ВЕЩЬ.equals(answer)) {
                wantsGift = true;
                continue;
            }
            own.add(answer);
        }
        long until = wait ? (long)server.getTickCount() + 20L * (long)Math.max(1, Math.min(600, seconds)) : Long.MAX_VALUE;
        Line line = new Line(nextId++, to.getUUID(), who.getUUID(), own, wait && wantsGift, until);
        Talk.prompt(who, name, task, own, wait, line.wantsGift, line.id);
        if (llm) {
            to.sendSystemMessage((Component)Component.literal((String)"[ЛЛМ ещё не подключена — говорю по-тестовому]").withStyle(ChatFormatting.DARK_GRAY));
        }
        who.bubble().сказать(task, "спокойно", чья);
        if (!wait) {
            line.answer = "";
            return line;
        }
        to.sendSystemMessage(Talk.buttons(line));
        open.put(line.id, line);
        return line;
    }

    private static Component buttons(Line line) {
        MutableComponent row = Component.literal((String)"  ");
        for (int i = 0; i < line.answers.size(); ++i) {
            row.append(Talk.button("[" + line.answers.get(i) + "]", line.id, i, ChatFormatting.YELLOW));
            row.append(" ");
        }
        return row.append(Talk.button("[промолчать]", line.id, -1, ChatFormatting.GRAY));
    }

    private static Component button(String text, long id, int index, ChatFormatting colour) {
        return Component.literal((String)text).withStyle(style -> style.withColor(colour).withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/mcfriend answer " + id + " " + index)).withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal((String)(index == -1 ? "ответить молчанием" : "ответить так")))));
    }

    static Reply answer(long id, int index, ServerPlayer from) {
        Line line = open.get(id);
        if (line == null) {
            return new Reply(false, "этот разговор уже кончился");
        }
        if (!line.player.equals(from.getUUID())) {
            return new Reply(false, "спрашивали не тебя");
        }
        if (index != -1 && (index < 0 || index >= line.answers.size())) {
            return new Reply(false, "такого ответа нет");
        }
        String chosen = index == -1 ? МОЛЧИТ : line.answers.get(index);
        Talk.finish(line, chosen);
        return new Reply(true, chosen);
    }

    public static void gift(BoryaEntity who, Player from, ItemStack what) {
        if (from == null || what == null || what.isEmpty() || open.isEmpty()) {
            return;
        }
        for (Line line : List.copyOf(open.values())) {
            if (!line.wantsGift || !line.player.equals(from.getUUID()) || !line.asked.equals(who.getUUID())) continue;
            line.given = what.copy();
            line.giver = from;
            Talk.finish(line, ДАЛ_ВЕЩЬ);
            return;
        }
    }

    public static void cancel(Line line) {
        if (line != null) {
            open.remove(line.id);
        }
    }

    public static void hold(Line line) {
        if (line != null && line.answer == null && line.until != Long.MAX_VALUE) {
            ++line.until;
        }
    }

    public static void tick(MinecraftServer server) {
        if (open.isEmpty()) {
            return;
        }
        long now = server.getTickCount();
        Iterator<Line> it = open.values().iterator();
        while (it.hasNext()) {
            Line line = it.next();
            if (now <= line.until) continue;
            it.remove();
            Talk.settle(line, МОЛЧИТ);
        }
    }

    private static void finish(Line line, String answer) {
        open.remove(line.id);
        Talk.settle(line, answer);
    }

    private static void settle(Line line, String answer) {
        line.answer = answer;
        McFriend.LOGGER.info("Разговор {}: кончился ответом «{}»", (Object)line.id, (Object)answer);
        if (line.then != null) {
            line.then.accept(answer);
        }
    }

    private static void prompt(BoryaEntity who, String name, String task, List<String> answers, boolean wait, boolean gift, long id) {
        StringBuilder text = new StringBuilder();
        text.append("# разговор «").append(name).append("», ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n\n");
        text.append("=== задача ===\n").append(task).append("\n\n");
        text.append("=== кто говорит ===\n").append(who.getName().getString()).append('\n');
        for (Meter meter : who.meters().all()) {
            text.append(String.format("%s %.1f из %.0f%n", meter.name(), meter.value(), meter.max()));
        }
        text.append("\n=== чем может кончиться ===\n");
        if (!wait) {
            text.append("(ответа не ждём — просто сказать)\n");
        } else {
            for (String answer : answers) {
                text.append("- ").append(answer).append('\n');
            }
            if (gift) {
                text.append("- ").append(ДАЛ_ВЕЩЬ).append("   (не ответил словами, а дал вещь в руки или бросил под ноги)\n");
            }
            text.append("- ").append(МОЛЧИТ).append("   (не ответил вовремя)\n");
        }
        long now = who.level().getGameTime();
        List<Diary.Entry> recent = who.diary().all(now);
        text.append("\n=== недавнее из журнала ===\n");
        if (recent.isEmpty()) {
            text.append("(пусто)\n");
        }
        for (int i = 0; i < recent.size() && i < 10; ++i) {
            Diary.Entry entry = recent.get(i);
            String обстановка = String.join((CharSequence)"; ", Stream.of(entry.place(), entry.daytime()).filter(s -> !s.isEmpty()).toList());
            text.append(String.format("%d мин назад%s: %s%s %s%s%s%n", (now - entry.when()) / 1200L, обстановка.isEmpty() ? "" : " (" + обстановка + ")", entry.what(), entry.whom().isEmpty() ? "" : " (" + entry.whom() + ")", entry.detail(), entry.count() > 1 ? " ×" + entry.count() : "", entry.why().isEmpty() ? "" : " — " + entry.why()));
        }
        try {
            Path folder = FabricLoader.getInstance().getGameDir().resolve(COMMAND).resolve("разговор");
            Files.createDirectories(folder, new FileAttribute[0]);
            String file = name.replaceAll("[\\\\/:*?\"<>|]", "_").trim() + ".txt";
            Files.writeString(folder.resolve(file), (CharSequence)text.toString(), StandardCharsets.UTF_8, new OpenOption[0]);
        }
        catch (IOException | RuntimeException fault) {
            McFriend.LOGGER.warn("Разговор {}: промт не записался — {}", (Object)id, (Object)fault.toString());
        }
    }

    public static final class Line {
        final long id;
        final UUID player;
        final UUID asked;
        final List<String> answers;
        final boolean wantsGift;
        ItemStack given = ItemStack.EMPTY;
        Player giver;
        long until;
        String answer;
        Consumer<String> then;

        private Line(long id, UUID player, UUID asked, List<String> answers, boolean wantsGift, long until) {
            this.id = id;
            this.player = player;
            this.asked = asked;
            this.answers = answers;
            this.wantsGift = wantsGift;
            this.until = until;
        }

        public String answer() {
            return this.answer;
        }

        public ItemStack given() {
            return this.given;
        }

        public Player giver() {
            return this.giver;
        }
    }

    record Reply(boolean taken, String text) {
    }
}

