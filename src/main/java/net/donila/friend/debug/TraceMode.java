/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type
 *  net.minecraft.network.codec.StreamCodec
 */
package net.donila.friend.debug;

import net.donila.friend.McFriend;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;

public record TraceMode(boolean on) implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<TraceMode> TYPE = new CustomPacketPayload.Type(McFriend.id("trace_mode"));
    public static final StreamCodec<FriendlyByteBuf, TraceMode> CODEC = CustomPacketPayload.codec(TraceMode::write, TraceMode::read);

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeBoolean(this.on);
    }

    private static TraceMode read(FriendlyByteBuf buf) {
        return new TraceMode(buf.readBoolean());
    }
}

