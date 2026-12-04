/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 */
package net.donila.friend.item;

import java.util.Comparator;
import java.util.List;
import net.donila.friend.entity.WalkerEntity;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class Call
extends Item {
    private static final double SEARCH = 1024.0;
    private static final double ASIDE = 1.0;

    public Call(Item.Properties properties) {
        super(properties);
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.success(held);
        }
        List<WalkerEntity> walkers = level.getEntitiesOfClass(WalkerEntity.class, player.getBoundingBox().inflate(1024.0));
        if (walkers.isEmpty()) {
            Call.say(player, "Ходока поблизости нет — может, кусок мира не загружен");
            return InteractionResultHolder.fail(held);
        }
        walkers.sort(Comparator.comparingDouble(player::distanceToSqr));
        WalkerEntity walker = (WalkerEntity)((Object)walkers.get(0));
        int away = (int)Math.round(Math.sqrt(player.distanceToSqr((Entity)walker)));
        if (player.isShiftKeyDown()) {
            this.bring(level, player, walker, away);
        } else {
            this.go(level, player, walker, away);
        }
        return InteractionResultHolder.success(held);
    }

    private void go(Level level, Player player, WalkerEntity walker, int away) {
        ServerPlayer server;
        block3: {
            block2: {
                if (!(player instanceof ServerPlayer)) break block2;
                server = (ServerPlayer)player;
                if (level instanceof ServerLevel) break block3;
            }
            return;
        }
        ServerLevel world = (ServerLevel)level;
        double x = walker.getX() + 1.0;
        double z = walker.getZ();
        server.teleportTo(world, x, walker.getY(), z, server.getYRot(), server.getXRot());
        this.puff(level, walker.blockPosition());
        this.puff(level, BlockPos.containing((double)x, (double)walker.getY(), (double)z));
        Call.say(player, "Ты у Ходока (было " + away + " бл)");
    }

    private void bring(Level level, Player player, WalkerEntity walker, int away) {
        BlockPos where = player.blockPosition();
        walker.stop();
        walker.teleportTo((double)where.getX() + 0.5, where.getY(), (double)where.getZ() + 0.5);
        this.puff(level, where);
        Call.say(player, "Ходок здесь (был в " + away + " бл), приказ снят");
    }

    private void puff(Level level, BlockPos where) {
        level.playSound(null, where, SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 0.6f, 1.4f);
    }

    private static void say(Player player, String text) {
        player.displayClientMessage((Component)Component.literal((String)("[зов] " + text)), true);
    }
}

