/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload.Type
 *  net.minecraft.network.codec.StreamCodec
 */
package net.donila.friend.home;

import net.donila.friend.McFriend;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;

public record BoryaBeds(long[] heads) implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<BoryaBeds> TYPE = new CustomPacketPayload.Type(McFriend.id("borya_beds"));
    public static final StreamCodec<FriendlyByteBuf, BoryaBeds> CODEC = CustomPacketPayload.codec(BoryaBeds::write, BoryaBeds::read);

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeLongArray(this.heads);
    }

    private static BoryaBeds read(FriendlyByteBuf buf) {
        return new BoryaBeds(buf.readLongArray());
    }
}

