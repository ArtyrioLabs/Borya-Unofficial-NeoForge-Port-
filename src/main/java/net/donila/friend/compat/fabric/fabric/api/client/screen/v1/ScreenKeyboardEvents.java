package net.donila.friend.compat.fabric.fabric.api.client.screen.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.gui.screens.Screen;

import java.util.Map;
import java.util.WeakHashMap;

public final class ScreenKeyboardEvents {
    @FunctionalInterface public interface AllowKeyPress {
        boolean allowKeyPress(Screen screen, int key, int scancode, int modifiers);
    }
    @FunctionalInterface public interface AfterKeyPress {
        void afterKeyPress(Screen screen, int key, int scancode, int modifiers);
    }

    private static final Map<Screen, Event<AllowKeyPress>> ALLOW = new WeakHashMap<>();
    private static final Map<Screen, Event<AfterKeyPress>> AFTER = new WeakHashMap<>();

    public static Event<AllowKeyPress> allowKeyPress(Screen screen) {
        return ALLOW.computeIfAbsent(screen, s -> new Event<>(l -> (sc, k, scancode, m) -> {
            for (var x : l) if (!x.allowKeyPress(sc, k, scancode, m)) return false;
            return true;
        }));
    }

    public static Event<AfterKeyPress> afterKeyPress(Screen screen) {
        return AFTER.computeIfAbsent(screen, s -> new Event<>(l -> (sc, k, scancode, m) -> {
            for (var x : l) x.afterKeyPress(sc, k, scancode, m);
        }));
    }
}
