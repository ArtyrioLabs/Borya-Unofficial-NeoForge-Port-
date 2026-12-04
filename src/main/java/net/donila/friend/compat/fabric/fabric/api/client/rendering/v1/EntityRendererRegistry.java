package net.donila.friend.compat.fabric.fabric.api.client.rendering.v1;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

import java.util.ArrayList;
import java.util.List;

public final class EntityRendererRegistry {
    private record Entry<T extends Entity>(EntityType<? extends T> type, EntityRendererProvider<T> provider) {}
    private static final List<Entry<?>> ENTRIES = new ArrayList<>();

    public static <E extends Entity> void register(EntityType<? extends E> entityType, EntityRendererProvider<E> provider) {
        ENTRIES.add(new Entry<>(entityType, provider));
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        for (Entry e : ENTRIES) {
            event.registerEntityRenderer(e.type(), e.provider());
        }
    }
}
