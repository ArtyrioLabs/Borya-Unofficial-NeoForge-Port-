package net.donila.friend.compat.fabric.fabric.api.entity.event.v1;

import net.donila.friend.compat.fabric.fabric.api.event.Event;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

public final class ServerLivingEntityEvents {
    @FunctionalInterface public interface AfterDamage {
        void afterDamage(LivingEntity entity, DamageSource source, float baseDamageTaken, float damageTaken, boolean blocked);
    }
    @FunctionalInterface public interface AfterDeath {
        void afterDeath(LivingEntity entity, DamageSource damageSource);
    }
    @FunctionalInterface public interface AllowDeath {
        boolean allowDeath(LivingEntity entity, DamageSource damageSource, float damageAmount);
    }

    public static final Event<AfterDamage> AFTER_DAMAGE = new Event<>(l -> (e, s, b, t, bl) -> {
        for (var x : l) x.afterDamage(e, s, b, t, bl);
    });
    public static final Event<AfterDeath> AFTER_DEATH = new Event<>(l -> (e, s) -> {
        for (var x : l) x.afterDeath(e, s);
    });
    public static final Event<AllowDeath> ALLOW_DEATH = new Event<>(l -> (e, s, d) -> {
        for (var x : l) if (!x.allowDeath(e, s, d)) return false;
        return true;
    });
}
