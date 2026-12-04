/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 */
package net.donila.friend.client;

import net.donila.friend.entity.МирЗагружен;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

@Environment(value=EnvType.CLIENT)
public final class МирЗагруженКлиент {
    private static Object сказано;

    private МирЗагруженКлиент() {
    }

    public static void тик(Minecraft игра) {
        if (игра.player == null || игра.level == null) {
            сказано = null;
            return;
        }
        if (сказано == игра.level || игра.screen != null || !ClientPlayNetworking.canSend(МирЗагружен.TYPE)) {
            return;
        }
        сказано = игра.level;
        ClientPlayNetworking.send((CustomPacketPayload)new МирЗагружен());
    }
}

