package net.donila.friend.compat.fabric.fabric.api.client.screen.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;

public final class ScreenEvents {
    @FunctionalInterface public interface AfterInit {
        void afterInit(Minecraft client, Screen screen, int scaledWidth, int scaledHeight);
    }
    @FunctionalInterface public interface BeforeInit {
        void beforeInit(Minecraft client, Screen screen, int scaledWidth, int scaledHeight);
    }

    public static final Event<AfterInit> AFTER_INIT = new Event<>(l -> (c, s, w, h) -> {
        for (var x : l) x.afterInit(c, s, w, h);
    });
    public static final Event<BeforeInit> BEFORE_INIT = new Event<>(l -> (c, s, w, h) -> {
        for (var x : l) x.beforeInit(c, s, w, h);
    });
}
