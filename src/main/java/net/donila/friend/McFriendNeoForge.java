package net.donila.friend;

import net.donila.friend.compat.fabric.fabric.api.command.v2.CommandRegistrationCallback;
import net.donila.friend.compat.fabric.fabric.api.entity.event.v1.ServerEntityWorldChangeEvents;
import net.donila.friend.compat.fabric.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.donila.friend.compat.fabric.fabric.api.event.lifecycle.v1.ServerWorldEvents;
import net.donila.friend.compat.fabric.fabric.api.event.player.*;
import net.donila.friend.compat.fabric.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.PayloadTypeRegistry;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.donila.friend.compat.fabric.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.entity.EntityLeaveLevelEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.LevelEvent;
import net.neoforged.neoforge.event.server.*;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(McFriend.MOD_ID)
public class McFriendNeoForge {
    private static boolean initialized = false;

    public McFriendNeoForge(IEventBus modBus) {
        modBus.addListener(this::onRegister);
        modBus.addListener(this::onCommonSetup);
        modBus.addListener((net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent e) -> {
            ensureCommonInitialized();
            FabricDefaultAttributeRegistry.onEntityAttributeCreation(e);
        });
        modBus.addListener((net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent e) -> {
            ensureCommonInitialized();
            ItemGroupEvents.onBuildCreativeModeTabContents(e);
        });
        modBus.addListener((net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent e) -> {
            ensureCommonInitialized();
            PayloadTypeRegistry.onRegisterPayloadHandlers(e);
        });

        if (FMLEnvironment.dist == Dist.CLIENT) {
            McFriendNeoForgeClient.init(modBus);
        }

        var bus = NeoForge.EVENT_BUS;
        bus.addListener((ServerTickEvent.Pre e) -> ServerTickEvents.START_SERVER_TICK.invoker().onStartTick(e.getServer()));
        bus.addListener((ServerTickEvent.Post e) -> ServerTickEvents.END_SERVER_TICK.invoker().onEndTick(e.getServer()));
        bus.addListener((LevelTickEvent.Pre e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerTickEvents.START_WORLD_TICK.invoker().onStartTick(sl);
        });
        bus.addListener((LevelTickEvent.Post e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerTickEvents.END_WORLD_TICK.invoker().onEndTick(sl);
        });

        bus.addListener((ServerStartingEvent e) -> ServerLifecycleEvents.SERVER_STARTING.invoker().onServerStarting(e.getServer()));
        bus.addListener((ServerStartedEvent e) -> ServerLifecycleEvents.SERVER_STARTED.invoker().onServerStarted(e.getServer()));
        bus.addListener((ServerStoppingEvent e) -> ServerLifecycleEvents.SERVER_STOPPING.invoker().onServerStopping(e.getServer()));
        bus.addListener((ServerStoppedEvent e) -> ServerLifecycleEvents.SERVER_STOPPED.invoker().onServerStopped(e.getServer()));

        bus.addListener((LevelEvent.Load e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerWorldEvents.LOAD.invoker().onWorldLoad(sl.getServer(), sl);
        });
        bus.addListener((LevelEvent.Unload e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerWorldEvents.UNLOAD.invoker().onWorldUnload(sl.getServer(), sl);
        });

        bus.addListener((EntityJoinLevelEvent e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerEntityEvents.ENTITY_LOAD.invoker().onLoad(e.getEntity(), sl);
        });
        bus.addListener((EntityLeaveLevelEvent e) -> {
            if (e.getLevel() instanceof ServerLevel sl) ServerEntityEvents.ENTITY_UNLOAD.invoker().onUnload(e.getEntity(), sl);
        });

        bus.addListener((LivingDamageEvent.Post e) ->
                ServerLivingEntityEvents.AFTER_DAMAGE.invoker().afterDamage(e.getEntity(), e.getSource(), e.getOriginalDamage(), e.getNewDamage(), e.getBlockedDamage() > 0));
        bus.addListener((LivingDeathEvent e) -> {
            if (!ServerLivingEntityEvents.ALLOW_DEATH.invoker().allowDeath(e.getEntity(), e.getSource(), 0)) {
                e.setCanceled(true);
            } else {
                ServerLivingEntityEvents.AFTER_DEATH.invoker().afterDeath(e.getEntity(), e.getSource());
            }
        });

        bus.addListener((PlayerEvent.PlayerChangedDimensionEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer sp && sp.getServer() != null) {
                ServerLevel from = sp.getServer().getLevel(e.getFrom());
                ServerLevel to = sp.getServer().getLevel(e.getTo());
                if (from != null && to != null) {
                    ServerEntityWorldChangeEvents.AFTER_PLAYER_CHANGE_WORLD.invoker().afterChangeWorld(sp, from, to);
                }
            }
        });

        bus.addListener((PlayerEvent.PlayerLoggedInEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer sp && sp.getServer() != null) {
                ServerPlayConnectionEvents.JOIN.invoker().onPlayReady(sp.connection, new ServerPlayConnectionEvents.PacketSender() {}, sp.getServer());
            }
        });
        bus.addListener((PlayerEvent.PlayerLoggedOutEvent e) -> {
            if (e.getEntity() instanceof ServerPlayer sp && sp.getServer() != null) {
                ServerPlayConnectionEvents.DISCONNECT.invoker().onPlayDisconnect(sp.connection, sp.getServer());
            }
        });

        bus.addListener((PlayerInteractEvent.LeftClickBlock e) -> {
            if (e.getAction() == PlayerInteractEvent.LeftClickBlock.Action.START) {
                InteractionResult r = AttackBlockCallback.EVENT.invoker().interact(e.getEntity(), e.getLevel(), e.getHand(), e.getPos(), e.getFace());
                if (r != InteractionResult.PASS) e.setCanceled(true);
            }
        });
        bus.addListener((AttackEntityEvent e) -> {
            InteractionResult r = AttackEntityCallback.EVENT.invoker().interact(e.getEntity(), e.getEntity().level(), net.minecraft.world.InteractionHand.MAIN_HAND, e.getTarget(), null);
            if (r != InteractionResult.PASS) e.setCanceled(true);
        });
        bus.addListener((BlockEvent.BreakEvent e) -> {
            if (!PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak((net.minecraft.world.level.Level) e.getLevel(), e.getPlayer(), e.getPos(), e.getState(), e.getLevel().getBlockEntity(e.getPos()))) {
                e.setCanceled(true);
            } else {
                PlayerBlockBreakEvents.AFTER.invoker().afterBlockBreak((net.minecraft.world.level.Level) e.getLevel(), e.getPlayer(), e.getPos(), e.getState(), e.getLevel().getBlockEntity(e.getPos()));
            }
        });
        bus.addListener((PlayerInteractEvent.RightClickBlock e) -> {
            InteractionResult r = UseBlockCallback.EVENT.invoker().interact(e.getEntity(), e.getLevel(), e.getHand(), e.getHitVec());
            if (r != InteractionResult.PASS) {
                e.setCancellationResult(r);
                e.setCanceled(true);
            }
        });
        bus.addListener((PlayerInteractEvent.EntityInteract e) -> {
            InteractionResult r = UseEntityCallback.EVENT.invoker().interact(e.getEntity(), e.getLevel(), e.getHand(), e.getTarget(), null);
            if (r != InteractionResult.PASS) {
                e.setCancellationResult(r);
                e.setCanceled(true);
            }
        });
        bus.addListener((PlayerInteractEvent.RightClickItem e) -> {
            InteractionResultHolder<ItemStack> r = UseItemCallback.EVENT.invoker().interact(e.getEntity(), e.getLevel(), e.getHand());
            if (r.getResult() != InteractionResult.PASS) {
                e.setCancellationResult(r.getResult());
                e.setCanceled(true);
            }
        });
        bus.addListener((RegisterCommandsEvent e) ->
                CommandRegistrationCallback.EVENT.invoker().register(e.getDispatcher(), e.getBuildContext(), e.getCommandSelection()));
    }

    private void onRegister(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.ENTITY_TYPE)) {
            net.donila.friend.entity.ModEntities.registerEntitiesNeo(event);
            net.donila.friend.face.Peepers.registerEntityNeo(event);
        } else if (event.getRegistryKey().equals(Registries.ITEM)) {
            net.donila.friend.item.ModItems.registerItemsNeo(event);
            net.donila.friend.face.Peepers.registerItemNeo(event);
        } else if (event.getRegistryKey().equals(Registries.MENU)) {
            net.donila.friend.entity.BoryaBag.registerMenuNeo(event);
            event.register(net.minecraft.core.registries.Registries.MENU, helper -> net.donila.friend.okno.ОкноБори.registerMenu(helper));
        } else if (event.getRegistryKey().equals(Registries.SOUND_EVENT)) {
            net.donila.friend.talk.Sounds.registerSoundsNeo(event);
        }
    }

    public static synchronized void ensureCommonInitialized() {
        if (!initialized) {
            initialized = true;
            new McFriend().onInitialize();
        }
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        ensureCommonInitialized();
    }
}
