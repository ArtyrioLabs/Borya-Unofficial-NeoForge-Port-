/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 */
package net.donila.friend.item;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.debug.JumpTest;
import net.donila.friend.debug.SpeedTest;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.move.Terrain;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class Gauge
extends Item {
    private static final Map<UUID, BlockPos> STARTS = new HashMap<UUID, BlockPos>();
    private static final Map<UUID, BlockPos> FINISHES = new HashMap<UUID, BlockPos>();

    public Gauge(Item.Properties properties) {
        super(properties);
    }

    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().isClientSide) {
            return InteractionResult.SUCCESS;
        }
        Player class_16572 = context.getPlayer();
        if (!(class_16572 instanceof ServerPlayer)) {
            return InteractionResult.PASS;
        }
        ServerPlayer player = (ServerPlayer)class_16572;
        BlockPos spot = Terrain.footing((BlockGetter)context.getLevel(), context.getClickedPos().relative(context.getClickedFace()), 1.8);
        return player.isShiftKeyDown() ? this.begin(player) : this.mark((Player)player, spot);
    }

    private InteractionResult mark(Player player, BlockPos spot) {
        UUID id = player.getUUID();
        if (STARTS.get(id) == null) {
            STARTS.put(id, spot);
            FINISHES.remove(id);
            Gauge.say(player, "Старт: " + spot.toShortString() + ". Теперь ткни в конец");
            return InteractionResult.CONSUME;
        }
        if (FINISHES.get(id) == null) {
            FINISHES.put(id, spot);
            double length = Math.sqrt(STARTS.get(id).distSqr((Vec3i)spot));
            Gauge.say(player, "Финиш: " + spot.toShortString() + ", длина " + String.format("%.0f", length) + " бл. Шифт — поехали");
            return InteractionResult.CONSUME;
        }
        STARTS.put(id, spot);
        FINISHES.remove(id);
        Gauge.say(player, "Начинаю заново. Старт: " + spot.toShortString());
        return InteractionResult.CONSUME;
    }

    private InteractionResult begin(ServerPlayer player) {
        if (SpeedTest.running()) {
            SpeedTest.stop();
            Gauge.say((Player)player, "Прежний замер оборван");
            return InteractionResult.CONSUME;
        }
        BlockPos start = STARTS.get(player.getUUID());
        BlockPos finish = FINISHES.get(player.getUUID());
        if (start == null || finish == null) {
            Gauge.say((Player)player, "Нужны обе точки: ткни в начало, потом в конец");
            return InteractionResult.FAIL;
        }
        SpeedTest.start(player, start, finish);
        return InteractionResult.CONSUME;
    }

    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack held = player.getItemInHand(hand);
        if (level.isClientSide || !(player instanceof ServerPlayer)) {
            return InteractionResultHolder.success(held);
        }
        ServerPlayer server = (ServerPlayer)player;
        if (player.isShiftKeyDown()) {
            WalkerEntity.tracing = !WalkerEntity.tracing;
            Gauge.say(player, WalkerEntity.tracing ? "След включён — теперь каждый тик пишется в лог" : "След выключен");
            return InteractionResultHolder.consume(held);
        }
        if (JumpTest.running()) {
            JumpTest.stop();
            Gauge.say(player, "Прежний замер прыжка оборван");
            return InteractionResultHolder.consume(held);
        }
        BlockPos start = STARTS.get(player.getUUID());
        BlockPos line = FINISHES.get(player.getUUID());
        if (start == null || line == null) {
            Gauge.say(player, "Нужны обе точки: начало разбега и черта, с которой прыгать");
            return InteractionResultHolder.fail(held);
        }
        JumpTest.start(server, start, line);
        return InteractionResultHolder.consume(held);
    }

    private static void say(Player player, String text) {
        player.displayClientMessage((Component)Component.literal((String)("[мерка] " + text)), true);
    }
}

