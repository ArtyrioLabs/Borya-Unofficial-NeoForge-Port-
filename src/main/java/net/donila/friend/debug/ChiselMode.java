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

public record ChiselMode(boolean on) implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<ChiselMode> TYPE = new CustomPacketPayload.Type(McFriend.id("chisel_mode"));
    public static final StreamCodec<FriendlyByteBuf, ChiselMode> CODEC = CustomPacketPayload.codec(ChiselMode::write, ChiselMode::read);

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeBoolean(this.on);
    }

    private static ChiselMode read(FriendlyByteBuf buf) {
        return new ChiselMode(buf.readBoolean());
    }
}

