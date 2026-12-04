package net.donila.friend;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.donila.friend.client.McFriendClient;
import net.donila.friend.compat.fabric.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.donila.friend.compat.fabric.fabric.api.client.command.v2.FabricClientCommandSource;
import net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.*;
import net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenEvents;
import net.donila.friend.compat.fabric.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.common.NeoForge;
import org.joml.Matrix4f;

import java.io.IOException;
import java.util.function.Consumer;

public final class McFriendNeoForgeClient {
    private static boolean clientInitialized = false;
    private McFriendNeoForgeClient() {}

    public static synchronized void ensureClientInitialized() {
        if (!clientInitialized) {
            clientInitialized = true;
            McFriendNeoForge.ensureCommonInitialized();
            new McFriendClient().onInitializeClient();
        }
    }

    public static void init(IEventBus modBus) {
        modBus.addListener((RegisterKeyMappingsEvent e) -> {
            ensureClientInitialized();
            KeyBindingHelper.onRegisterKeyMappings(e);
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> {
            ensureClientInitialized();
            EntityRendererRegistry.onRegisterRenderers(e);
        });
        modBus.addListener((RegisterMenuScreensEvent e) -> {
            ensureClientInitialized();
            e.register(net.donila.friend.entity.BoryaBag.ТИП, net.donila.friend.client.BoryaBagScreen::new);
            e.register(net.donila.friend.okno.ОкноБори.ТИП, net.donila.friend.client.okno.ОкноБориScreen::new);
        });
        modBus.addListener((RegisterShadersEvent e) -> {
            ensureClientInitialized();
            try {
                CoreShaderRegistrationCallback.EVENT.invoker().registerShaders(new CoreShaderRegistrationCallback.RegistrationContext() {
                    @Override
                    public void register(ResourceLocation id, VertexFormat vertexFormat, Consumer<ShaderInstance> loadCallback) throws IOException {
                        e.registerShader(new ShaderInstance(e.getResourceProvider(), id, vertexFormat), loadCallback);
                    }
                });
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });

        var bus = NeoForge.EVENT_BUS;
        bus.addListener((ClientTickEvent.Pre e) -> {
            Minecraft mc = Minecraft.getInstance();
            ClientTickEvents.START_CLIENT_TICK.invoker().onStartTick(mc);
            if (mc.level != null) ClientTickEvents.START_WORLD_TICK.invoker().onStartTick(mc.level);
        });
        bus.addListener((ClientTickEvent.Post e) -> {
            Minecraft mc = Minecraft.getInstance();
            ClientTickEvents.END_CLIENT_TICK.invoker().onEndTick(mc);
            if (mc.level != null) ClientTickEvents.END_WORLD_TICK.invoker().onEndTick(mc.level);
        });
        bus.addListener((ClientPlayerNetworkEvent.LoggingIn e) ->
                ClientPlayConnectionEvents.JOIN.invoker().onPlayReady(Minecraft.getInstance().getConnection(), new Object(), Minecraft.getInstance()));
        bus.addListener((ClientPlayerNetworkEvent.LoggingOut e) ->
                ClientPlayConnectionEvents.DISCONNECT.invoker().onPlayDisconnect(Minecraft.getInstance().getConnection(), Minecraft.getInstance()));

        bus.addListener((RenderGuiEvent.Post e) ->
                HudRenderCallback.EVENT.invoker().onHudRender(e.getGuiGraphics(), e.getPartialTick()));

        bus.addListener((RenderLevelStageEvent e) -> {
            WorldRenderContext ctx = new WorldRenderContext() {
                @Override public PoseStack matrixStack() { return e.getPoseStack(); }
                @Override public MultiBufferSource consumers() { return Minecraft.getInstance().renderBuffers().bufferSource(); }
                @Override public Camera camera() { return e.getCamera(); }
                @Override public ClientLevel world() { return Minecraft.getInstance().level; }
                @Override public DeltaTracker tickCounter() { return e.getPartialTick(); }
                @Override public Matrix4f positionMatrix() { return e.getModelViewMatrix(); }
            };
            if (e.getStage() == RenderLevelStageEvent.Stage.AFTER_ENTITIES) {
                WorldRenderEvents.AFTER_ENTITIES.invoker().afterEntities(ctx);
            } else if (e.getStage() == RenderLevelStageEvent.Stage.AFTER_TRANSLUCENT_BLOCKS) {
                WorldRenderEvents.AFTER_TRANSLUCENT.invoker().afterTranslucent(ctx);
            } else if (e.getStage() == RenderLevelStageEvent.Stage.AFTER_LEVEL) {
                WorldRenderEvents.LAST.invoker().onLast(ctx);
            }
        });

        bus.addListener((ScreenEvent.Init.Pre e) ->
                ScreenEvents.BEFORE_INIT.invoker().beforeInit(Minecraft.getInstance(), e.getScreen(), e.getScreen().width, e.getScreen().height));
        bus.addListener((ScreenEvent.Init.Post e) ->
                ScreenEvents.AFTER_INIT.invoker().afterInit(Minecraft.getInstance(), e.getScreen(), e.getScreen().width, e.getScreen().height));
        bus.addListener((ScreenEvent.KeyPressed.Pre e) -> {
            if (!ScreenKeyboardEvents.allowKeyPress(e.getScreen()).invoker().allowKeyPress(e.getScreen(), e.getKeyCode(), e.getScanCode(), e.getModifiers())) {
                e.setCanceled(true);
            }
        });
        bus.addListener((ScreenEvent.KeyPressed.Post e) ->
                ScreenKeyboardEvents.afterKeyPress(e.getScreen()).invoker().afterKeyPress(e.getScreen(), e.getKeyCode(), e.getScanCode(), e.getModifiers()));

        bus.addListener((RegisterClientCommandsEvent e) -> {
            // Bridge dispatcher if needed
        });
    }

    public static void onClientSetup() {
        ensureClientInitialized();
    }
}
