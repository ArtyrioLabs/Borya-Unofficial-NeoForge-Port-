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

public record PlacedMarks(long[] cells) implements CustomPacketPayload
{
    public static final CustomPacketPayload.Type<PlacedMarks> TYPE = new CustomPacketPayload.Type(McFriend.id("placed_marks"));
    public static final StreamCodec<FriendlyByteBuf, PlacedMarks> CODEC = CustomPacketPayload.codec(PlacedMarks::write, PlacedMarks::read);

    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    private void write(FriendlyByteBuf buf) {
        buf.writeLongArray(this.cells);
    }

    private static PlacedMarks read(FriendlyByteBuf buf) {
        return new PlacedMarks(buf.readLongArray());
    }
}

