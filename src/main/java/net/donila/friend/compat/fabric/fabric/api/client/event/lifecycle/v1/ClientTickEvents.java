package net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;

public final class ClientTickEvents {
    @FunctionalInterface public interface StartTick { void onStartTick(Minecraft client); }
    @FunctionalInterface public interface EndTick { void onEndTick(Minecraft client); }
    @FunctionalInterface public interface StartWorldTick { void onStartTick(ClientLevel world); }
    @FunctionalInterface public interface EndWorldTick { void onEndTick(ClientLevel world); }

    public static final Event<StartTick> START_CLIENT_TICK = new Event<>(l -> c -> { for (var x : l) x.onStartTick(c); });
    public static final Event<EndTick> END_CLIENT_TICK = new Event<>(l -> c -> { for (var x : l) x.onEndTick(c); });
    public static final Event<StartWorldTick> START_WORLD_TICK = new Event<>(l -> w -> { for (var x : l) x.onStartTick(w); });
    public static final Event<EndWorldTick> END_WORLD_TICK = new Event<>(l -> w -> { for (var x : l) x.onEndTick(w); });
}
