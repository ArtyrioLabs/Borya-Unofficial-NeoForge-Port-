/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType.Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.entity;

import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.entity.FriendEntity;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.core.registries.BuiltInRegistries;

public class ModEntities {
    public static final EntityType<FriendEntity> FRIEND = EntityType.Builder.of(FriendEntity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("friend");
    public static final EntityType<WalkerEntity> WALKER = EntityType.Builder.of(WalkerEntity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("walker");
    public static final EntityType<BoryaEntity> BORYA = EntityType.Builder.of(BoryaEntity::new, MobCategory.CREATURE).sized(0.6f, 1.8f).clientTrackingRange(10).build("borya");

    public static void registerEntitiesNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(net.minecraft.core.registries.Registries.ENTITY_TYPE, helper -> {
            helper.register(McFriend.id("friend"), FRIEND);
            helper.register(McFriend.id("walker"), WALKER);
            helper.register(McFriend.id("borya"), BORYA);
        });
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(FRIEND, (AttributeSupplier.Builder)FriendEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(WALKER, (AttributeSupplier.Builder)WalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BORYA, (AttributeSupplier.Builder)WalkerEntity.createAttributes());
    }
}

