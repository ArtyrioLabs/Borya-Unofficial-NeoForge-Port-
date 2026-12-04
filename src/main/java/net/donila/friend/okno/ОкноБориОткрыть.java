/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type
 *  net.minecraft.network.RegistryFriendlyByteBuf
 *  net.minecraft.network.codec.StreamCodec
 */
package net.donila.friend.okno;

import net.donila.friend.McFriend;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record ОкноБориОткрыть() implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<ОкноБориОткрыть> TYPE = new CustomPacketPayload.Type(McFriend.id("borya_window_open"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ОкноБориОткрыть> CODEC = StreamCodec.unit(new ОкноБориОткрыть());

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

