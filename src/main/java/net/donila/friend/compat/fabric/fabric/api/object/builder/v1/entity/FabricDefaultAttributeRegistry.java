package net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public final class FabricDefaultAttributeRegistry {
    private static final Map<EntityType<? extends LivingEntity>, AttributeSupplier.Builder> ENTRIES = new LinkedHashMap<>();
    private FabricDefaultAttributeRegistry() {}

    public static void register(EntityType<? extends LivingEntity> type, AttributeSupplier.Builder builder) {
        ENTRIES.put(type, builder);
    }

    public static void onEntityAttributeCreation(EntityAttributeCreationEvent event) {
        ENTRIES.forEach((type, builder) -> event.put(type, builder.build()));
    }
}
