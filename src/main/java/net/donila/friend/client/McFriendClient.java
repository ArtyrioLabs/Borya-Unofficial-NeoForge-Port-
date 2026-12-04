/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.ClientModInitializer
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper
 *  net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayConnectionEvents
 *  net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.EntityRendererRegistry
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.HudRenderCallback
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderEvents
 *  net.donila.friend.compat.fabric.loader.api.FabricLoader
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.HitResult.Type
 *  net.minecraft.network.chat.Component
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  com.mojang.blaze3d.platform.InputConstants.Type
 *  net.minecraft.client.gui.screens.MenuScreens
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 */
package net.donila.friend.client;

import net.donila.friend.client.BedPawRenderer;
import net.donila.friend.client.BoryaBagScreen;
import net.donila.friend.client.BoryaRenderer;
import net.donila.friend.client.BoxRenderer;
import net.donila.friend.client.BubbleHud;
import net.donila.friend.client.Bubbles;
import net.donila.friend.client.ChiselRenderer;
import net.donila.friend.client.EyesDebugRenderer;
import net.donila.friend.client.FaceLayer;
import net.donila.friend.client.FrameMeter;
import net.donila.friend.client.FriendRenderer;
import net.donila.friend.client.MarkScreen;
import net.donila.friend.client.PathDebugRenderer;
import net.donila.friend.client.PeeperRenderer;
import net.donila.friend.client.PlacedRenderer;
import net.donila.friend.client.RouteDebugRenderer;
import net.donila.friend.client.Tracer;
import net.donila.friend.client.WalkerRenderer;
import net.donila.friend.client.WalkerWatch;
import net.donila.friend.client.okno.ОкноБориКлиент;
import net.donila.friend.client.skills.SkillsScreen;
import net.donila.friend.client.wheel.WheelScreen;
import net.donila.friend.client.ВерстакПризрак;
import net.donila.friend.client.КамераПовтора;
import net.donila.friend.client.МирЗагруженКлиент;
import net.donila.friend.client.ПроверкаКлиент;
import net.donila.friend.debug.BoxReport;
import net.donila.friend.debug.ChiselMode;
import net.donila.friend.debug.HoldKeys;
import net.donila.friend.debug.PathReport;
import net.donila.friend.debug.RouteReport;
import net.donila.friend.debug.TraceMode;
import net.donila.friend.entity.BoryaBag;
import net.donila.friend.entity.ModEntities;
import net.donila.friend.face.Peepers;
import net.donila.friend.home.BoryaBeds;
import net.donila.friend.home.HomeZones;
import net.donila.friend.home.PlacedMarks;
import net.donila.friend.skills.MineProgress;
import net.donila.friend.skills.ОкноШахты;
import net.donila.friend.task.ВерстакПоказ;
import net.donila.friend.wheel.WheelAsk;
import net.donila.friend.wheel.WheelShow;
import net.donila.friend.compat.fabric.api.ClientModInitializer;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.HudRenderCallback;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.donila.friend.compat.fabric.loader.api.FabricLoader;
import net.minecraft.world.phys.HitResult;
import net.minecraft.network.chat.Component;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

@Environment(value=EnvType.CLIENT)
public class McFriendClient
implements ClientModInitializer {
    private static KeyMapping toggleEyes;
    private static KeyMapping togglePaths;
    private static KeyMapping toggleRoute;
    private static KeyMapping togglePlaced;
    private static KeyMapping openSkills;
    private static KeyMapping openWheel;
    private static KeyMapping openMark;

    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.FRIEND, FriendRenderer::new);
        EntityRendererRegistry.register(ModEntities.WALKER, WalkerRenderer::new);
        EntityRendererRegistry.register(ModEntities.BORYA, BoryaRenderer::new);
        // Registered via RegisterMenuScreensEvent in McFriendNeoForgeClient
        EntityRendererRegistry.register(Peepers.PEEPER, PeeperRenderer::new);
        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            toggleEyes = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.toggle_eyes", InputConstants.Type.KEYSYM, 295, "category.mcfriend"));
            togglePaths = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.toggle_paths", InputConstants.Type.KEYSYM, 296, "category.mcfriend"));
            toggleRoute = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.toggle_route", InputConstants.Type.KEYSYM, 297, "category.mcfriend"));
            togglePlaced = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.toggle_placed", InputConstants.Type.KEYSYM, 298, "category.mcfriend"));
        }
        SkillsScreen.клавиша = openSkills = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.skills", InputConstants.Type.KEYSYM, 75, "category.mcfriend"));
        WheelScreen.клавиша = openWheel = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.wheel", InputConstants.Type.KEYSYM, 82, "category.mcfriend"));
        ПроверкаКлиент.register();
        openMark = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.mark", InputConstants.Type.KEYSYM, 66, "category.mcfriend"));
        ОкноБориКлиент.register();
        ClientPlayNetworking.registerGlobalReceiver(ОкноШахты.TYPE, (payload, context) -> context.client().execute(() -> {
            SkillsScreen.шахтуСразу = true;
        }));
        ClientPlayNetworking.registerGlobalReceiver(WheelShow.TYPE, (payload, context) -> context.client().execute(() -> {
            if (context.client().screen == null) {
                context.client().setScreen((Screen)new WheelScreen((WheelShow)payload));
            }
        }));
        ClientPlayNetworking.registerGlobalReceiver(PathReport.TYPE, (payload, context) -> PathDebugRenderer.accept(payload));
        ClientPlayNetworking.registerGlobalReceiver(RouteReport.TYPE, (payload, context) -> RouteDebugRenderer.accept(payload));
        ClientPlayNetworking.registerGlobalReceiver(ChiselMode.TYPE, (payload, context) -> context.client().execute(() -> ChiselRenderer.showing(payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(TraceMode.TYPE, (payload, context) -> context.client().execute(() -> Tracer.set(context.client(), payload.on())));
        ClientPlayNetworking.registerGlobalReceiver(BoxReport.TYPE, (payload, context) -> context.client().execute(() -> BoxRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(PlacedMarks.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(BoryaBeds.TYPE, (payload, context) -> context.client().execute(() -> BedPawRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(ВерстакПоказ.TYPE, (payload, context) -> context.client().execute(() -> ВерстакПризрак.показ(payload.on(), payload.печка())));
        ClientPlayNetworking.registerGlobalReceiver(HomeZones.TYPE, (payload, context) -> context.client().execute(() -> PlacedRenderer.accept(payload)));
        ClientPlayNetworking.registerGlobalReceiver(HoldKeys.TYPE, (payload, context) -> {
            Minecraft client = Minecraft.getInstance();
            client.options.keyUp.setDown(payload.forward());
            client.options.keySprint.setDown(payload.sprint());
            client.options.keyJump.setDown(payload.jump());
            if (client.player != null) {
                client.player.setSprinting(payload.sprint());
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            PathDebugRenderer.forget();
            RouteDebugRenderer.forget();
            BoxRenderer.forget();
            PlacedRenderer.forget();
            BedPawRenderer.forget();
            ВерстакПризрак.forget();
            client.options.keyUp.setDown(false);
            client.options.keySprint.setDown(false);
            client.options.keyJump.setDown(false);
        });
        ClientTickEvents.END_CLIENT_TICK.register(Bubbles::слушать);
        ClientTickEvents.END_CLIENT_TICK.register(МирЗагруженКлиент::тик);
        КамераПовтора.init();
        HudRenderCallback.EVENT.register((холст, доля) -> BubbleHud.draw(холст));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            WalkerWatch.tick(client);
            Tracer.tick(client);
            boolean можно = SkillsScreen.можноОткрыть(client);
            while (openSkills.consumeClick()) {
                if (!можно || client.screen != null) continue;
                client.setScreen((Screen)new SkillsScreen());
            }
            if (client.screen == null && client.player != null) {
                MineProgress.вИгре();
            }
            if (SkillsScreen.шахтуСразу && client.player != null) {
                if (client.screen == null) {
                    client.setScreen((Screen)new SkillsScreen());
                } else {
                    Screen patt0$temp = client.screen;
                    if (patt0$temp instanceof SkillsScreen) {
                        SkillsScreen главный = (SkillsScreen)patt0$temp;
                        главный.шахтуЕслиМожно();
                    }
                }
            }
            while (openMark.consumeClick()) {
                if (client.screen != null || client.player == null) continue;
                MarkScreen.открыть(client);
            }
            boolean колесоМожно = WheelScreen.можноОткрыть(client);
            while (openWheel.consumeClick()) {
                BlockHitResult блок;
                if (!колесоМожно || client.screen != null || client.player == null) continue;
                HitResult patt0$temp = client.hitResult;
                long смотрю = patt0$temp instanceof BlockHitResult && (блок = (BlockHitResult)patt0$temp).getType() == HitResult.Type.BLOCK ? блок.getBlockPos().asLong() : Long.MIN_VALUE;
                ClientPlayNetworking.send((CustomPacketPayload)new WheelAsk(смотрю));
            }
            while (togglePlaced != null && togglePlaced.consumeClick()) {
                int режим = PlacedRenderer.toggle();
                if (client.player == null) continue;
                LocalPlayer class_7462 = client.player;
                class_7462.displayClientMessage((Component)Component.literal((String)(switch (режим) {
                    case 1 -> "[дом] поставленное игроком";
                    case 2 -> "[дом] примерная зона";
                    default -> "[дом] скрыто";
                })), true);
            }
            PlacedRenderer.tick(client);
            while (toggleRoute != null && toggleRoute.consumeClick()) {
                int mode = RouteDebugRenderer.cycle();
                FaceLayer.lasers(mode != 0);
                if (client.player == null) continue;
                LocalPlayer ChatTypeDecoration = client.player;
                ChatTypeDecoration.displayClientMessage((Component)Component.literal((String)(switch (mode) {
                    case 1 -> "[маршрут] плитки";
                    case 2 -> "[маршрут] плитки с номерами";
                    default -> "[маршрут] выключено";
                })), true);
            }
            while (togglePaths != null && togglePaths.consumeClick()) {
                PathDebugRenderer.toggle();
                if (client.player == null) continue;
                client.player.displayClientMessage((Component)Component.literal((String)(PathDebugRenderer.isEnabled() ? "[маршруты] показ включён" : "[маршруты] показ выключен")), true);
            }
            while (toggleEyes != null && toggleEyes.consumeClick()) {
                EyesDebugRenderer.toggle();
                if (client.player == null) continue;
                client.player.displayClientMessage((Component)Component.literal((String)(EyesDebugRenderer.isEnabled() ? "[глаза] показ фильтров включён" : "[глаза] показ фильтров выключен")), true);
            }
        });
        WorldRenderEvents.AFTER_ENTITIES.register(FrameMeter::frame);
        WorldRenderEvents.AFTER_ENTITIES.register(ChiselRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(EyesDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(PathDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(BoxRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(RouteDebugRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(PlacedRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(BedPawRenderer::render);
        WorldRenderEvents.AFTER_ENTITIES.register(ВерстакПризрак::render);
    }
}

