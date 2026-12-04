/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 */
package net.donila.friend.task;

import java.util.Set;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.Ashore;
import net.donila.friend.task.Boom;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Fallen;
import net.donila.friend.task.Fear;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tell;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;

public final class TiredTalk {
    public static final double ЗЕВАЕТ = 5.0;
    static final double РЯДОМ = 16.0;
    static final int УТРОМ_ЧЕРЕЗ = 100;
    static final int УТРОМ_РАЗБРОС = 100;
    private ResourceLocation утроВид;
    private long утроВ;

    public void утром(BoryaEntity who, ResourceLocation вид) {
        long сейчас = who.level().getGameTime();
        this.утроВид = вид;
        this.утроВ = сейчас + 100L + (long)who.getRandom().nextInt(101);
        if (Lines.НЕ_ВЫСПАЛСЯ.equals((Object)вид)) {
            who.said().сказал(Lines.УСТАЛ, сейчас);
        }
    }

    private void утроСказать(BoryaEntity who) {
        ResourceLocation вид = this.утроВид;
        this.утроВид = null;
        Task дело = who.tasks().current();
        if (!(who.isSleeping() || who.вОбмороке() || дело instanceof Boom || дело instanceof Fear || дело instanceof Foe || дело instanceof Fight || дело instanceof Fallen)) {
            Remark.сказать(who, вид, null);
        }
    }

    public void tick(BoryaEntity who) {
        ServerLevel мир2;
        ServerLevel мир;
        ServerLevel мирШ;
        ServerLevel мир0;
        Level class_19372;
        if (this.утроВид != null && who.level().getGameTime() >= this.утроВ) {
            this.утроСказать(who);
        }
        if (who.tickCount % 20 != 0 || who.isSleeping() || who.вОбмороке() || who.meters().value("энергия") >= 5.0 || who.bubble().говорит()) {
            return;
        }
        Task дело = who.tasks().current();
        if (дело instanceof Boom || дело instanceof Fear || дело instanceof Tell || дело instanceof Ashore || дело instanceof Faint || дело instanceof Foe || дело instanceof Fallen) {
            return;
        }
        double сил = who.meters().value("энергия");
        if (who.isInWater() && сил <= 1.0 && this.вместо(who, Lines.В_ВОДЕ_БЕЗ_СИЛ)) {
            return;
        }
        if (дело instanceof Sleep) {
            return;
        }
        if (!who.switched("ходить за мной") && (class_19372 = who.level()) instanceof ServerLevel && Sleep.ночь(мир0 = (ServerLevel)class_19372) && Sleep.кудаЛечь(мир0, who) != null) {
            return;
        }
        if (Tiredness.безСил(who) && who.шахта().заперта() && (class_19372 = who.level()) instanceof ServerLevel && (мирШ = (ServerLevel)class_19372).getNearestPlayer((Entity)who, 16.0) != null && Sleep.кроватьВШахте(мирШ, who) == null && this.вместо(who, Lines.ШАХТА_БЕЗ_СИЛ)) {
            return;
        }
        if (Tiredness.устал(who) && !who.шахта().заперта() && (class_19372 = who.level()) instanceof ServerLevel && (мир = (ServerLevel)class_19372).getNearestPlayer((Entity)who, 16.0) != null && Sleep.кудаЛечь(мир, who) == null && this.вместо(who, who.дом().дом() == null ? Lines.НЕТ_ДОМА : Lines.НЕТ_КРОВАТИ, Sleep.домОченьДалеко(who) ? Set.of("дом далеко") : Set.of("кровати нет"))) {
            return;
        }
        if (Tiredness.устал(who) && who.switched("ходить за мной")) {
            ServerLevel мир3;
            class_19372 = who.level();
            if (class_19372 instanceof ServerLevel && (мир3 = (ServerLevel)class_19372).getNearestPlayer((Entity)who, 16.0) != null) {
                this.вместо(who, Lines.УСТАЛ_ЗА_ТОБОЙ);
            }
            return;
        }
        if (who.ждётНочиУ() != null && (class_19372 = who.level()) instanceof ServerLevel && (мир2 = (ServerLevel)class_19372).getNearestPlayer((Entity)who, 16.0) != null && this.вместо(who, Lines.ЖДУ_НОЧИ)) {
            return;
        }
        Remark.сказать(who, Lines.УСТАЛ, this);
    }

    private boolean вместо(BoryaEntity who, ResourceLocation вид) {
        return this.вместо(who, вид, Set.of());
    }

    private boolean вместо(BoryaEntity who, ResourceLocation вид, Set<String> есть) {
        if (!Remark.сказать(who, вид, this, есть)) {
            return false;
        }
        who.said().сказал(Lines.УСТАЛ, who.level().getGameTime());
        return true;
    }
}

