/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.game.ClientboundLevelEventPacket
 *  net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 */
package net.donila.friend.okno;

import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.okno.МирВокругБори;
import net.donila.friend.okno.ОкноБори;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLevelEventPacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

public final class ЧастицыОкну {
    static final double У_БОРИ = 30.0;
    static final double ИГРА_ЧАСТИЦЫ = 32.0;
    static final double ИГРА_СОБЫТИЯ = 64.0;

    private ЧастицыОкну() {
    }

    public static <T extends ParticleOptions> void частицы(ServerLevel мир, T что, double x, double y, double z, int сколько, double dx, double dy, double dz, double скорость) {
        for (ServerPlayer игрок : мир.players()) {
            if (!ЧастицыОкну.смотрит(игрок, мир, x, y, z, 32.0)) continue;
            игрок.connection.send((Packet)new ClientboundLevelParticlesPacket(что, true, x, y, z, (float)dx, (float)dy, (float)dz, (float)скорость, сколько));
        }
    }

    public static void событие(ServerLevel мир, int вид, BlockPos где, int данные) {
        for (ServerPlayer игрок : мир.players()) {
            if (!ЧастицыОкну.смотрит(игрок, мир, (double)где.getX() + 0.5, (double)где.getY() + 0.5, (double)где.getZ() + 0.5, 64.0)) continue;
            игрок.connection.send((Packet)new ClientboundLevelEventPacket(вид, где, данные, false));
        }
    }

    private static boolean смотрит(ServerPlayer игрок, ServerLevel мир, double x, double y, double z, double играШлёт) {
        if (!(игрок.containerMenu instanceof ОкноБори окно)) {
            return false;
        }
        BoryaEntity боря = окно.чей();
        if (боря == null || боря.level() != мир) {
            return false;
        }
        return боря.distanceToSqr(x, y, z) <= 900.0 && игрок.distanceToSqr(x, y, z) > играШлёт * играШлёт && МирВокругБори.видноБоре(боря, x, y, z);
    }
}

