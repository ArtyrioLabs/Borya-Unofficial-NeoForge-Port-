package net.donila.friend.compat.fabric.fabric.api.entity.event.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class ServerEntityWorldChangeEvents {
    @FunctionalInterface public interface AfterPlayerChange {
        void afterChangeWorld(ServerPlayer player, ServerLevel origin, ServerLevel destination);
    }
    public static final Event<AfterPlayerChange> AFTER_PLAYER_CHANGE_WORLD = new Event<>(l -> (p, o, d) -> {
        for (var x : l) x.afterChangeWorld(p, o, d);
    });
}
