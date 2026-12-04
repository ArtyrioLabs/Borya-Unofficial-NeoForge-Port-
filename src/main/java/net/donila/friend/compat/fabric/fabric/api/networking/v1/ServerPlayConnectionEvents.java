package net.donila.friend.compat.fabric.fabric.api.networking.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;

public final class ServerPlayConnectionEvents {
    @FunctionalInterface
    public interface Join {
        void onPlayReady(ServerGamePacketListenerImpl handler, PacketSender sender, MinecraftServer server);
    }

    @FunctionalInterface
    public interface Disconnect {
        void onPlayDisconnect(ServerGamePacketListenerImpl handler, MinecraftServer server);
    }

    public interface PacketSender {}

    public static final Event<Join> JOIN = new Event<>(list -> (h, s, srv) -> {
        for (Join j : list) j.onPlayReady(h, s, srv);
    });

    public static final Event<Disconnect> DISCONNECT = new Event<>(list -> (h, srv) -> {
        for (Disconnect d : list) d.onPlayDisconnect(h, srv);
    });
}
