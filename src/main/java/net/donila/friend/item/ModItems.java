/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.itemgroup.v1.ItemGroupEvents
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item.Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Registry
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.server.MinecraftServer
 */
package net.donila.friend.item;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.donila.friend.McFriend;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.debug.Slice;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.item.Call;
import net.donila.friend.item.Chisel;
import net.donila.friend.item.Exit;
import net.donila.friend.item.Frame;
import net.donila.friend.item.Gauge;
import net.donila.friend.item.Marker;
import net.donila.friend.item.Recorder;
import net.donila.friend.item.Stamp;
import net.donila.friend.move.Breaking;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Route;
import net.donila.friend.move.Router;
import net.donila.friend.move.Terrain;
import net.donila.friend.compat.fabric.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.MinecraftServer;

public class ModItems {
    public static final Item WAND = new Wand(new Item.Properties().stacksTo(1));
    private static final ResourceKey<CreativeModeTab> TOOLS = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.withDefaultNamespace("tools_and_utilities"));
    public static final Item MARKER = new Marker(new Item.Properties().stacksTo(1));
    public static final Item GAUGE = new Gauge(new Item.Properties().stacksTo(1));
    public static final Item CHISEL = new Chisel(new Item.Properties().stacksTo(1));
    public static final Item FRAME = new Frame(new Item.Properties().stacksTo(1));
    public static final Item STAMP = new Stamp(new Item.Properties().stacksTo(1));
    public static final Item CALL = new Call(new Item.Properties().stacksTo(1));
    public static final Item EXIT = new Exit(new Item.Properties().stacksTo(1));
    public static final Item RECORDER = new Recorder(new Item.Properties().stacksTo(1));

    public static void registerItemsNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(Registries.ITEM, helper -> {
            helper.register(McFriend.id("wand"), WAND);
            helper.register(McFriend.id("marker"), MARKER);
            helper.register(McFriend.id("gauge"), GAUGE);
            helper.register(McFriend.id("chisel"), CHISEL);
            helper.register(McFriend.id("frame"), FRAME);
            helper.register(McFriend.id("stamp"), STAMP);
            helper.register(McFriend.id("call"), CALL);
            helper.register(McFriend.id("exit"), EXIT);
            helper.register(McFriend.id("recorder"), RECORDER);
        });
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(TOOLS).register(entries -> {
            entries.accept((ItemLike)WAND);
            entries.accept((ItemLike)MARKER);
            entries.accept((ItemLike)GAUGE);
            entries.accept((ItemLike)CHISEL);
            entries.accept((ItemLike)CALL);
            entries.accept((ItemLike)EXIT);
            entries.accept((ItemLike)RECORDER);
            entries.accept((ItemLike)STAMP);
            entries.accept((ItemLike)FRAME);
        });
    }

    public static class Wand
    extends Item {
        private static final double SEARCH = 256.0;
        private static final int LOG_MOVES = 80;
        private static final Map<UUID, BlockPos> STARTS = new HashMap<UUID, BlockPos>();
        private static final Map<UUID, Plan> PLANS = new HashMap<UUID, Plan>();
        private static float millis;
        private static int cells;

        public static BlockPos[] lastPair(Player player) {
            BlockPos[] class_2338Array;
            Plan plan = PLANS.get(player.getUUID());
            if (plan == null) {
                class_2338Array = null;
            } else {
                BlockPos[] class_2338Array2 = new BlockPos[2];
                class_2338Array2[0] = plan.from();
                class_2338Array = class_2338Array2;
                class_2338Array2[1] = plan.to();
            }
            return class_2338Array;
        }

        public static void watchTools(MinecraftServer server) {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                Plan plan = PLANS.get(player.getUUID());
                if (plan == null) continue;
                ItemStack now = player.getOffhandItem();
                double mining = player.getAttributeValue(Attributes.MINING_EFFICIENCY);
                if (now.getItem() == plan.tool() && Math.abs(mining - plan.mining()) < 1.0E-6) continue;
                Wand.replan(player, plan.from(), plan.to());
            }
        }

        private static void replan(ServerPlayer player, BlockPos from, BlockPos to) {
            long began = System.nanoTime();
            Found found = Wand.plan((Player)player, from, to);
            double ms = (double)(System.nanoTime() - began) / 1000000.0;
            Route route = found.route();
            Wand.remember((Player)player, from, to);
            Wand.draw((Player)player, from, to, route);
            ItemStack tool = player.getOffhandItem();
            player.displayClientMessage((Component)Component.literal((String)String.format("[%s · %s] %d ходов, цена %.0f тиков", tool.isEmpty() ? "рукой" : tool.getHoverName().getString(), found.run() ? "бегом" : "шагом", route.size(), route.cost())), true);
            McFriend.LOGGER.info("Указка: переложила маршрут под «{}» {} — {} ходов, цена {}, {} мс", tool.isEmpty() ? "рукой" : tool.getHoverName().getString(), found.run() ? "БЕГОМ" : "ШАГОМ", route.size(), String.format("%.1f", route.cost()), String.format("%.1f", ms));
        }

        private static void remember(Player player, BlockPos from, BlockPos to) {
            PLANS.put(player.getUUID(), new Plan(from, to, player.getOffhandItem().getItem(), player.getAttributeValue(Attributes.MINING_EFFICIENCY)));
        }

        public Wand(Item.Properties properties) {
            super(properties);
        }

        public InteractionResult useOn(UseOnContext context) {
            Level level = context.getLevel();
            if (level.isClientSide) {
                return InteractionResult.SUCCESS;
            }
            Player player = context.getPlayer();
            BlockPos spot = Terrain.footing((BlockGetter)level, context.getClickedPos().relative(context.getClickedFace()), 1.8);
            if (player != null && player.isShiftKeyDown()) {
                return this.plan(context, player, spot);
            }
            return this.send(context, player, spot);
        }

        public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
            ItemStack held = player.getItemInHand(hand);
            if (level.isClientSide) {
                return InteractionResultHolder.success(held);
            }
            if (!player.isShiftKeyDown()) {
                return InteractionResultHolder.pass(held);
            }
            List<WalkerEntity> walkers = level.getEntitiesOfClass(WalkerEntity.class, player.getBoundingBox().inflate(256.0));
            if (walkers.isEmpty()) {
                player.displayClientMessage((Component)Component.literal((String)"[ходок] Ходока рядом нет"), true);
                return InteractionResultHolder.fail(held);
            }
            walkers.sort(Comparator.comparingDouble(player::distanceToSqr));
            WalkerEntity.Mode became = ((WalkerEntity)((Object)walkers.get(0))).flipMode();
            player.displayClientMessage((Component)Component.literal((String)("[ходок] Поиск: " + became.label())), true);
            return InteractionResultHolder.success(held);
        }

        private InteractionResult plan(UseOnContext context, Player player, BlockPos spot) {
            BlockPos start = STARTS.remove(player.getUUID());
            if (start == null) {
                STARTS.put(player.getUUID(), spot);
                Wand.say(context, "Начало: " + spot.toShortString() + ". Ткни с шифтом ещё раз — конец");
                Wand.clear(player);
                return InteractionResult.CONSUME;
            }
            long began = System.nanoTime();
            Found found = Wand.plan(player, start, spot);
            double ms = (double)(System.nanoTime() - began) / 1000000.0;
            Route route = found.route();
            Wand.describe(context.getLevel(), start, spot, route, found.body(), ms);
            Wand.remember(player, start, spot);
            Wand.draw(player, start, spot, route);
            Wand.say(context, (String)(route.reached() ? String.format("Маршрут %s: %d ходов, цена %.1f", found.run() ? "бегом" : "шагом", route.size(), route.cost()) : "До конца дороги нет. Дотянулся на " + route.size() + " ходов"));
            return InteractionResult.CONSUME;
        }

        private static void describe(Level level, BlockPos start, BlockPos goal, Route route, Moves.Body body, double ms) {
            McFriend.LOGGER.info("=== МАРШРУТ {} -> {} ===", (Object)start.toShortString(), (Object)goal.toShortString());
            Moves.Digging digs = body.digging();
            McFriend.LOGGER.info("тело: шаг блока {} тиков, переступает {}, рост {}, прыжок={}, копает {}", String.format("%.2f", body.walkCost()), String.format("%.2f", body.stepHeight()), String.format("%.2f", body.height()), body.canJump(), !digs.allowed() ? "НЕТ" : (digs.tool().isEmpty() ? "РУКОЙ" : digs.tool().getHoverName().getString()));
            if (route.isEmpty()) {
                McFriend.LOGGER.info("ходов нет вообще. {} | просмотрено {} | за {} мс", route.why(), route.visited(), String.format("%.1f", ms));
                return;
            }
            int shown = Math.min(route.size(), 80);
            for (int i = 0; i < shown; ++i) {
                Move move = route.moves().get(i);
                McFriend.LOGGER.info("{}. {} -> {}  {}  {} тиков", i + 1, move.from().toShortString(), move.to().toShortString(), Wand.name(move.kind()), String.format("%.2f", move.cost()));
                if (move.kind() != Move.Kind.JUMP) continue;
                McFriend.LOGGER.info(Slice.overJump(level, move.from(), move.to(), body));
            }
            if (route.size() > shown) {
                McFriend.LOGGER.info("... и ещё {} ходов", (Object)(route.size() - shown));
            }
            McFriend.LOGGER.info("итого: {} ходов, цена {} тиков, посчитал за {} мс", route.size(), String.format("%.1f", route.cost()), String.format("%.1f", ms));
            McFriend.LOGGER.info("ПОЧЕМУ ЗАКОНЧИЛ: {} | просмотрено клеток {} | за радиусом {}", route.why(), route.visited(), route.clipped());
        }

        private static String name(Move.Kind kind) {
            return switch (kind) {
                default -> throw new MatchException(null, null);
                case Move.Kind.WALK -> "шаг     ";
                case Move.Kind.DIAGONAL -> "наискось";
                case Move.Kind.ASCEND -> "подъём  ";
                case Move.Kind.DESCEND -> "спуск   ";
                case Move.Kind.JUMP -> "ПРЫЖОК  ";
                case Move.Kind.DROP -> "СХОД    ";
                case Move.Kind.DIG -> "ПРОКОПАТЬ";
                case Move.Kind.DOOR -> "ДВЕРЬ";
                case Move.Kind.LADDER -> "ЛЕСТНИЦА";
                case Move.Kind.SWIM -> "ЛИФТ    ";
                case Move.Kind.BRIDGE -> "МОСТ    ";
                case Move.Kind.PILLAR -> "СТОЛБ   ";
                case Move.Kind.STEP_OUT -> "ИЗ ВОДЫ ";
                case Move.Kind.DRY_SHAFT -> "СУХАЯ ШАХТА";
            };
        }

        private static void draw(Player player, BlockPos start, BlockPos goal, Route route) {
            if (!(player instanceof ServerPlayer)) {
                return;
            }
            ServerPlayer server = (ServerPlayer)player;
            List<BlockPos> steps = route.isEmpty() ? List.of(start) : route.positions();
            ArrayList<Integer> kinds = new ArrayList<Integer>(route.size());
            for (Move move : route.moves()) {
                kinds.add(move.kind().ordinal());
            }
            ServerPlayNetworking.send((ServerPlayer)server, (CustomPacketPayload)new RouteReport(player.getId(), steps, kinds, -1, goal, 1, millis, cells));
        }

        private static void clear(Player player) {
            if (player instanceof ServerPlayer) {
                ServerPlayer server = (ServerPlayer)player;
                ServerPlayNetworking.send((ServerPlayer)server, (CustomPacketPayload)new RouteReport(player.getId(), List.of(), List.of(), -1, null, 1));
            }
        }

        private static Found plan(Player player, BlockPos from, BlockPos to) {
            double far = Math.sqrt(from.distSqr((Vec3i)to));
            boolean run = WalkerEntity.runsFrom(far);
            Moves.Body body = Wand.bodyOf(player, run);
            long began = System.nanoTime();
            Route route = Router.find((BlockGetter)player.level(), from, to, body);
            if (!run && !WalkerEntity.walkFits(route, far, body)) {
                Moves.Body faster = Wand.bodyOf(player, true);
                Route again = Router.find((BlockGetter)player.level(), from, to, faster);
                millis = (float)((double)(System.nanoTime() - began) / 1000000.0);
                cells = again.visited();
                return new Found(again, faster, true);
            }
            millis = (float)((double)(System.nanoTime() - began) / 1000000.0);
            cells = route.visited();
            return new Found(route, body, run);
        }

        public static Moves.Body bodyFor(Player player, boolean run) {
            return Wand.bodyOf(player, run);
        }

        private static Moves.Body bodyOf(Player player, boolean run) {
            List walkers = player.level().getEntitiesOfClass(WalkerEntity.class, player.getBoundingBox().inflate(256.0));
            Moves.Digging digs = new Moves.Digging(true, player.getOffhandItem(), Breaking.mining((LivingEntity)player), Breaking.haste((LivingEntity)player));
            return (walkers.isEmpty() ? WalkerEntity.defaultBody(run) : ((WalkerEntity)((Object)walkers.get(0))).body(run)).jumping().honestly().digging(digs);
        }

        private InteractionResult send(UseOnContext context, Player player, BlockPos destination) {
            AABB around = player != null ? player.getBoundingBox().inflate(256.0) : new AABB(context.getClickedPos()).inflate(256.0);
            List<WalkerEntity> walkers = context.getLevel().getEntitiesOfClass(WalkerEntity.class, around);
            if (walkers.isEmpty()) {
                Wand.say(context, "Ходока рядом нет");
                return InteractionResult.FAIL;
            }
            walkers.sort(Comparator.comparingDouble(walker -> walker.distanceToSqr(destination.getX(), destination.getY(), destination.getZ())));
            WalkerEntity walker2 = (WalkerEntity)((Object)walkers.get(0));
            walker2.sendTo(destination, context.getPlayer());
            Wand.say(context, "Думаю, как дойти до " + destination.toShortString());
            return InteractionResult.CONSUME;
        }

        private static void say(UseOnContext context, String text) {
            if (context.getPlayer() != null) {
                context.getPlayer().displayClientMessage((Component)Component.literal((String)("[ходок] " + text)), true);
            }
        }

        private record Plan(BlockPos from, BlockPos to, Item tool, double mining) {
        }

        private record Found(Route route, Moves.Body body, boolean run) {
        }
    }
}

