/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.itemgroup.v1.ItemGroupEvents
 *  net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType.Builder
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 */
package net.donila.friend.face;

import net.donila.friend.McFriend;
import net.donila.friend.face.EyeWand;
import net.donila.friend.face.FacePanel;
import net.donila.friend.face.Peeper;
import net.donila.friend.compat.fabric.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;

public final class Peepers {
    public static final EntityType<Peeper> PEEPER = EntityType.Builder.of(Peeper::new, MobCategory.CREATURE).sized(0.6f, 1.8f).build("lupoglazych");
    public static final Item GAZE = new EyeWand(new Item.Properties().stacksTo(1));
    private static final ResourceKey<CreativeModeTab> TOOLS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("tools_and_utilities"));

    private Peepers() {
    }

    public static void registerEntityNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(Registries.ENTITY_TYPE, helper -> helper.register(McFriend.id("lupoglazych"), PEEPER));
    }

    public static void registerItemNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(Registries.ITEM, helper -> helper.register(McFriend.id("gaze"), GAZE));
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(PEEPER, (AttributeSupplier.Builder)Peeper.createAttributes());
        ItemGroupEvents.modifyEntriesEvent(TOOLS).register(entries -> entries.accept((ItemLike)GAZE));
        FacePanel.start();
    }
}

