/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 */
package net.donila.friend.item;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Executor;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Surface;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

public class Exit
extends Item {
    private static final double SEARCH = 256.0;

    public Exit(Item.Properties properties) {
        super(properties);
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (level.isClientSide) {
            return InteractionResultHolder.success(held);
        }
        List<WalkerEntity> walkers = level.getEntitiesOfClass(WalkerEntity.class, player.getBoundingBox().inflate(256.0));
        if (walkers.isEmpty()) {
            Exit.say(player, "Ходока рядом нет");
            return InteractionResultHolder.fail(held);
        }
        walkers.sort(Comparator.comparingDouble(player::distanceToSqr));
        WalkerEntity walker = (WalkerEntity)((Object)walkers.get(0));
        BlockPos where = walker.blockPosition();
        if (Surface.outside((ServerLevel)level, where)) {
            Exit.say(player, "Он и так под открытым небом");
            return InteractionResultHolder.fail(held);
        }
        Surface.Exit exit = Surface.near((ServerLevel)level, where);
        if (exit != null) {
            Exit.go(walker, player, where, exit);
            return InteractionResultHolder.success(held);
        }
        Exit.say(player, "Рядом выхода нет — ищу сушу по карте мира…");
        Surface.farLater((ServerLevel)level, where).thenAcceptAsync(far -> {
            if (!walker.isAlive() || player.isRemoved()) {
                return;
            }
            if (far == null) {
                Exit.say(player, "Выхода наверх не нашёл даже по карте мира — вокруг вода");
                return;
            }
            Exit.go(walker, player, where, far);
        }, (Executor)((ServerLevel)level).getServer());
        return InteractionResultHolder.success(held);
    }

    private static void go(WalkerEntity walker, Player player, BlockPos where, Surface.Exit exit) {
        BlockPos top = exit.feet();
        walker.sendTo(top, player);
        Exit.say(player, "Наверх, до " + top.toShortString() + " (" + (top.getY() - where.getY()) + " блоков вверх, " + exit.how() + ")");
    }

    private static void say(Player player, String text) {
        player.displayClientMessage((Component)Component.literal((String)("[выход] " + text)), true);
    }
}

