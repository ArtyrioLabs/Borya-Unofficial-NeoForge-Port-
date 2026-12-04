/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 */
package net.donila.friend.face;

import net.donila.friend.face.Aim;
import net.minecraft.ChatFormatting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;

public class EyeWand
extends Item {
    private static volatile Vec3 target;
    private static volatile ResourceKey<Level> where;
    private static volatile Entity живое;

    public EyeWand(Item.Properties properties) {
        super(properties);
    }

    public static Vec3 target(Level level) {
        ResourceKey<Level> мир = where;
        if (мир == null || !мир.equals((Object)level.dimension())) {
            return null;
        }
        Entity кто = живое;
        if (кто != null) {
            if (кто.isRemoved() || кто.level() != level) {
                живое = null;
            } else {
                return кто.getEyePosition();
            }
        }
        return target;
    }

    public static boolean alive() {
        Entity кто = живое;
        return кто != null && !кто.isRemoved();
    }

    public static void forget() {
        target = null;
        where = null;
        живое = null;
    }

    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        target = context.getClickLocation();
        where = level.dimension();
        живое = null;
        EyeWand.сказать(context.getPlayer(), String.format("[глаза] смотрит сюда: %.1f %.1f %.1f", EyeWand.target.x, EyeWand.target.y, EyeWand.target.z));
        return InteractionResult.CONSUME;
    }

    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity кто, InteractionHand hand) {
        Level level = player.level();
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        живое = кто;
        target = кто.getEyePosition();
        where = level.dimension();
        EyeWand.сказать(player, "[глаза] смотрит на " + кто.getName().getString() + " — цель живая, плавание слабее");
        return InteractionResult.CONSUME;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide) {
            EyeWand.forget();
            EyeWand.сказать(player, "[глаза] отпустил, взгляд снова по ползункам");
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), (boolean)level.isClientSide);
    }

    private static void сказать(Player кому, String что) {
        if (кому != null) {
            кому.displayClientMessage((Component)Component.literal((String)что).withStyle(ChatFormatting.GRAY), true);
        }
    }

    public static float[] aim(Vec3 eye, Vec3 at, float headYaw, float headPitch, float sweep) {
        return Aim.pupil(eye.x, eye.y, eye.z, at.x, at.y, at.z, headYaw, headPitch, sweep);
    }
}

