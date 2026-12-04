package net.donila.friend.compat.fabric.fabric.api.client.rendering.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;

public final class WorldRenderEvents {
    @FunctionalInterface public interface AfterEntities { void afterEntities(WorldRenderContext context); }
    @FunctionalInterface public interface AfterTranslucent { void afterTranslucent(WorldRenderContext context); }
    @FunctionalInterface public interface Last { void onLast(WorldRenderContext context); }

    public static final Event<AfterEntities> AFTER_ENTITIES = new Event<>(l -> c -> { for (var x : l) x.afterEntities(c); });
    public static final Event<AfterTranslucent> AFTER_TRANSLUCENT = new Event<>(l -> c -> { for (var x : l) x.afterTranslucent(c); });
    public static final Event<Last> LAST = new Event<>(l -> c -> { for (var x : l) x.onLast(c); });
}
