/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity.RemovalReason
 *  net.minecraft.world.entity.LightningBolt
 *  net.minecraft.world.entity.item.PrimedTnt
 *  net.minecraft.world.entity.monster.Creeper
 *  net.minecraft.world.entity.vehicle.MinecartTNT
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.gameevent.EntityPositionSource
 *  net.minecraft.world.level.gameevent.GameEvent
 *  net.minecraft.world.level.gameevent.GameEvent.Context
 *  net.minecraft.world.level.gameevent.GameEventListener
 *  net.minecraft.world.level.gameevent.PositionSource
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder.Reference
 */
package net.donila.friend.perception;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.vehicle.MinecartTNT;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.gameevent.EntityPositionSource;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.core.Holder;

public final class Ears
implements GameEventListener {
    public static final int СЛЫШНО = 16;
    private static final int ПОМНИТ = 100;
    private static final int НЕ_БОЛЬШЕ = 32;
    private final PositionSource где;
    private final ArrayDeque<Звук> звуки = new ArrayDeque();
    private static final List<Holder.Reference<GameEvent>> СЛУШАЕМ = List.of(GameEvent.EXPLODE, GameEvent.PRIME_FUSE, GameEvent.BLOCK_DESTROY, GameEvent.BLOCK_PLACE, GameEvent.CONTAINER_OPEN, GameEvent.BLOCK_OPEN, GameEvent.EAT);
    public static final int МОЛНИЮ_СЛЫШНО = 48;
    public static final int ВЗРЫВ_СЛЫШНО = 25;
    private final List<Entity> вотВот = new ArrayList<Entity>();
    private final LinkedHashSet<Integer> молнии = new LinkedHashSet();

    public Ears(Entity who) {
        this.где = new EntityPositionSource(who, 1.0f);
    }

    public PositionSource getListenerSource() {
        return this.где;
    }

    public int getListenerRadius() {
        return 16;
    }

    private static boolean слушаем(Holder<GameEvent> что) {
        for (Holder.Reference<GameEvent> какой : СЛУШАЕМ) {
            if (!что.is(какой.key())) continue;
            return true;
        }
        return false;
    }

    public void взрывы(Entity who) {
        Level class_19372 = who.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        long сейчас = мир.getGameTime();
        for (Entity был : this.вотВот) {
            Vec3 где = был.position();
            if (был.getRemovalReason() != Entity.RemovalReason.DISCARDED || this.есть(сейчас, arg_0 -> Ears.mcfriend$lambda$взрывы$0(сейчас, где, arg_0))) continue;
            this.запомнить(new Звук((Holder<GameEvent>)GameEvent.EXPLODE, где, был, сейчас));
        }
        this.вотВот.clear();
        this.вотВот.addAll(мир.getEntities(who, who.getBoundingBox().inflate(25.0), кто -> кто.distanceTo(who) <= 25.0f && Ears.рванёт(кто)));
    }

    private static boolean рванёт(Entity кто) {
        MinecartTNT вагонетка;
        if (!кто.isAlive()) {
            return false;
        }
        if (кто instanceof PrimedTnt) {
            PrimedTnt динамит = (PrimedTnt)кто;
            return динамит.getFuse() <= 2;
        }
        if (кто instanceof Creeper) {
            Creeper крипер = (Creeper)кто;
            return крипер.getSwelling(1.0f) >= 1.0f;
        }
        return кто instanceof MinecartTNT && (вагонетка = (MinecartTNT)кто).isPrimed() && вагонетка.getFuse() <= 2;
    }

    public void небо(Entity who) {
        Level class_19372 = who.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        List<LightningBolt> удары = мир.getEntitiesOfClass(LightningBolt.class, who.getBoundingBox().inflate(48.0), удар -> удар.isAlive() && удар.distanceTo(who) <= 48.0f);
        for (LightningBolt удар2 : удары) {
            if (!this.молнии.add(удар2.getId())) continue;
            while (this.молнии.size() > 16) {
                Iterator и = this.молнии.iterator();
                и.next();
                и.remove();
            }
            this.запомнить(new Звук((Holder<GameEvent>)GameEvent.LIGHTNING_STRIKE, удар2.position(), (Entity)удар2, мир.getGameTime()));
        }
    }

    public boolean handleGameEvent(ServerLevel мир, Holder<GameEvent> что, GameEvent.Context откуда, Vec3 где) {
        if (!Ears.слушаем(что)) {
            return false;
        }
        this.запомнить(new Звук(что, где, откуда.sourceEntity(), мир.getGameTime()));
        return true;
    }

    private void запомнить(Звук з) {
        this.забыть(з.когда());
        this.звуки.addLast(з);
        while (this.звуки.size() > 32) {
            this.звуки.removeFirst();
        }
    }

    public boolean есть(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        for (Звук з : this.звуки) {
            if (!какой.test(з)) continue;
            return true;
        }
        return false;
    }

    public Звук найти(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        for (Звук з : this.звуки) {
            if (!какой.test(з)) continue;
            return з;
        }
        return null;
    }

    public Звук взять(long сейчас, Predicate<Звук> какой) {
        this.забыть(сейчас);
        Iterator<Звук> и = this.звуки.iterator();
        while (и.hasNext()) {
            Звук з = и.next();
            if (!какой.test(з)) continue;
            и.remove();
            return з;
        }
        return null;
    }

    private void забыть(long сейчас) {
        while (!this.звуки.isEmpty() && сейчас - this.звуки.peekFirst().когда() > 100L) {
            this.звуки.removeFirst();
        }
    }

    public static String словами(Holder<GameEvent> что) {
        return что.unwrapKey().map(ResourceKey::location).map(Object::toString).orElse("?");
    }

    private static boolean mcfriend$lambda$взрывы$0(long сейчас, Vec3 где, Звук з) {
        return з.это((Holder.Reference<GameEvent>)GameEvent.EXPLODE) && сейчас - з.когда() <= 2L && з.где().distanceTo(где) < 4.0;
    }

    public record Звук(Holder<GameEvent> что, Vec3 где, Entity кто, long когда) {
        public boolean это(Holder.Reference<GameEvent> какой) {
            return this.что.is(какой.key());
        }
    }
}

