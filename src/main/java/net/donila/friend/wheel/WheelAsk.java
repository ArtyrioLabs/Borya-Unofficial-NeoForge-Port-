/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type
 *  net.minecraft.network.codec.StreamCodec
 */
package net.donila.friend.wheel;

import net.donila.friend.McFriend;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;

public record WheelAsk(long смотрю) implements CustomPacketPayload
{
    public static final long НИКУДА = Long.MIN_VALUE;
    public static final CustomPacketPayload.Type<WheelAsk> TYPE = new CustomPacketPayload.Type(McFriend.id("wheel_ask"));
    public static final StreamCodec<FriendlyByteBuf, WheelAsk> CODEC = CustomPacketPayload.codec(WheelAsk::write, WheelAsk::read);

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeLong(this.смотрю);
    }

    private static WheelAsk read(FriendlyByteBuf buf) {
        return new WheelAsk(buf.readLong());
    }
}

