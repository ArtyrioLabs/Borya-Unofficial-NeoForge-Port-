package net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;

public final class ServerWorldEvents {
    @FunctionalInterface public interface Load { void onWorldLoad(MinecraftServer server, ServerLevel world); }
    @FunctionalInterface public interface Unload { void onWorldUnload(MinecraftServer server, ServerLevel world); }

    public static final Event<Load> LOAD = new Event<>(l -> (s, w) -> { for (var x : l) x.onWorldLoad(s, w); });
    public static final Event<Unload> UNLOAD = new Event<>(l -> (s, w) -> { for (var x : l) x.onWorldUnload(s, w); });
}
