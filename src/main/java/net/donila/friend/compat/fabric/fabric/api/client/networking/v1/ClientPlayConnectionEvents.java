package net.donila.friend.compat.fabric.fabric.api.client.networking.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;

public final class ClientPlayConnectionEvents {
    @FunctionalInterface public interface Join {
        void onPlayReady(ClientPacketListener handler, Object sender, Minecraft client);
    }
    @FunctionalInterface public interface Disconnect {
        void onPlayDisconnect(ClientPacketListener handler, Minecraft client);
    }

    public static final Event<Join> JOIN = new Event<>(l -> (h, s, c) -> { for (var x : l) x.onPlayReady(h, s, c); });
    public static final Event<Disconnect> DISCONNECT = new Event<>(l -> (h, c) -> { for (var x : l) x.onPlayDisconnect(h, c); });
}
