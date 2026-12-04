package net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.server.MinecraftServer;

public final class ServerLifecycleEvents {
    @FunctionalInterface public interface ServerStarting { void onServerStarting(MinecraftServer server); }
    @FunctionalInterface public interface ServerStarted { void onServerStarted(MinecraftServer server); }
    @FunctionalInterface public interface ServerStopping { void onServerStopping(MinecraftServer server); }
    @FunctionalInterface public interface ServerStopped { void onServerStopped(MinecraftServer server); }

    public static final Event<ServerStarting> SERVER_STARTING = new Event<>(l -> s -> { for (var x : l) x.onServerStarting(s); });
    public static final Event<ServerStarted> SERVER_STARTED = new Event<>(l -> s -> { for (var x : l) x.onServerStarted(s); });
    public static final Event<ServerStopping> SERVER_STOPPING = new Event<>(l -> s -> { for (var x : l) x.onServerStopping(s); });
    public static final Event<ServerStopped> SERVER_STOPPED = new Event<>(l -> s -> { for (var x : l) x.onServerStopped(s); });
}
