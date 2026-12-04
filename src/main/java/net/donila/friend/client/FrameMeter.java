/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext
 */
package net.donila.friend.client;

import net.donila.friend.McFriend;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.donila.friend.compat.fabric.fabric.api.client.rendering.v1.WorldRenderContext;

@Environment(value=EnvType.CLIENT)
public final class FrameMeter {
    private static final double LOUD_MS = 40.0;
    private static final double AWFUL_MS = 100.0;
    private static final long WINDOW_NS = 60000000000L;
    private static long previous;
    private static long windowBegan;
    private static int stalls;
    private static double worst;

    private FrameMeter() {
    }

    public static void frame(WorldRenderContext context) {
        long now = System.nanoTime();
        if (previous == 0L || now - previous > 1000000000L) {
            previous = now;
            windowBegan = now;
            return;
        }
        double ms = (double)(now - previous) / 1000000.0;
        previous = now;
        if (ms >= 40.0) {
            ++stalls;
            worst = Math.max(worst, ms);
            McFriend.LOGGER.warn("КАДР ЗАСТРЯЛ: {} мс{}", (Object)String.format("%.0f", ms), (Object)(ms >= 100.0 ? " — это уже видно невооружённым глазом" : ""));
        }
        if (now - windowBegan >= 60000000000L) {
            if (stalls > 0) {
                McFriend.LOGGER.warn("ЗА МИНУТУ: застреваний {}, самое долгое {} мс", (Object)stalls, (Object)String.format("%.0f", worst));
            }
            windowBegan = now;
            stalls = 0;
            worst = 0.0;
        }
    }
}

