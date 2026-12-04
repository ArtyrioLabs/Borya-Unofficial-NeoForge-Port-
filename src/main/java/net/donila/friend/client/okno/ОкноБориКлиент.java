/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper
 *  net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback
 *  com.mojang.blaze3d.vertex.DefaultVertexFormat
 *  net.minecraft.client.KeyMapping
 *  net.minecraft.client.Minecraft
 *  com.mojang.blaze3d.platform.InputConstants
 *  com.mojang.blaze3d.platform.InputConstants.Key
 *  com.mojang.blaze3d.platform.InputConstants.Type
 *  net.minecraft.client.gui.screens.MenuScreens
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  org.lwjgl.glfw.GLFW
 */
package net.donila.friend.client.okno;

import net.donila.friend.McFriend;
import net.donila.friend.client.okno.КамераБори;
import net.donila.friend.client.okno.МирКопия;
import net.donila.friend.client.okno.ОкноБориScreen;
import net.donila.friend.client.okno.СуществаВОкне;
import net.donila.friend.okno.ОкноБори;
import net.donila.friend.okno.ОкноБориМир;
import net.donila.friend.okno.ОкноБориОткрыть;
import net.donila.friend.okno.ОкноБориСостояние;
import net.donila.friend.okno.ОкноБориСущества;
import net.donila.friend.okno.ОкноБориФигура;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.donila.friend.compat.fabric.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.CoreShaderRegistrationCallback;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import org.lwjgl.glfw.GLFW;

@Environment(value=EnvType.CLIENT)
public final class ОкноБориКлиент {
    static KeyMapping клавиша;
    static boolean зажатаБыла;

    private ОкноБориКлиент() {
    }

    static boolean зажата(Minecraft игра) {
        InputConstants.Key кнопка = KeyBindingHelper.getBoundKeyOf((KeyMapping)клавиша);
        long окно = игра.getWindow().getWindow();
        if (кнопка.getType() == InputConstants.Type.MOUSE) {
            return GLFW.glfwGetMouseButton((long)окно, (int)кнопка.getValue()) == 1;
        }
        return кнопка.getValue() != InputConstants.UNKNOWN.getValue() && InputConstants.isKeyDown((long)окно, (int)кнопка.getValue());
    }

    public static void register() {
        // MenuScreens.register handled by McFriendNeoForgeClient RegisterMenuScreensEvent
        клавиша = KeyBindingHelper.registerKeyBinding((KeyMapping)new KeyMapping("key.mcfriend.borya_window", InputConstants.Type.KEYSYM, 72, "category.mcfriend"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean было = зажатаБыла;
            зажатаБыла = ОкноБориКлиент.зажата(client);
            boolean щёлкнули = false;
            while (клавиша.consumeClick()) {
                щёлкнули = true;
            }
            if (щёлкнули && !было && client.screen == null && client.player != null) {
                ClientPlayNetworking.send((CustomPacketPayload)new ОкноБориОткрыть());
            }
        });
        ClientPlayNetworking.registerGlobalReceiver(ОкноБориСостояние.TYPE, (состояние, context) -> context.client().execute(() -> {
            ОкноБориScreen.состояние = состояние;
        }));
        ClientPlayNetworking.registerGlobalReceiver(ОкноБориФигура.TYPE, (фигура, context) -> context.client().execute(() -> ОкноБориScreen.фигура(фигура)));
        ClientPlayNetworking.registerGlobalReceiver(ОкноБориМир.TYPE, (мир, context) -> context.client().execute(() -> МирКопия.принять(мир)));
        ClientPlayNetworking.registerGlobalReceiver(ОкноБориСущества.TYPE, (кто, context) -> context.client().execute(() -> СуществаВОкне.принять(кто)));
        CoreShaderRegistrationCallback.EVENT.register(контекст -> контекст.register(McFriend.id("okno_mir"), DefaultVertexFormat.BLOCK, шейдер -> {
            КамераБори.шейдер = шейдер;
        }));
    }
}

