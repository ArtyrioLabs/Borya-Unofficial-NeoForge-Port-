package net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

public final class ServerEntityEvents {
    @FunctionalInterface public interface Load { void onLoad(Entity entity, ServerLevel world); }
    @FunctionalInterface public interface Unload { void onUnload(Entity entity, ServerLevel world); }

    public static final Event<Load> ENTITY_LOAD = new Event<>(l -> (e, w) -> { for (var x : l) x.onLoad(e, w); });
    public static final Event<Unload> ENTITY_UNLOAD = new Event<>(l -> (e, w) -> { for (var x : l) x.onUnload(e, w); });
}
