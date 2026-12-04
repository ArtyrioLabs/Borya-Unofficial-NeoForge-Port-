/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.api.EnvType
 *  net.donila.friend.compat.fabric.api.Environment
 *  net.minecraft.client.resources.sounds.SimpleSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.client.Minecraft
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.util.RandomSource
 */
package net.donila.friend.client.skills;

import net.donila.friend.McFriend;
import net.donila.friend.compat.fabric.api.EnvType;
import net.donila.friend.compat.fabric.api.Environment;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;

@Environment(value=EnvType.CLIENT)
final class SkillSounds {
    static final RandomSource СЛУЧАЙ = RandomSource.create();
    static final SoundEvent МУРЧАНИЕ = SoundEvent.createVariableRangeEvent((ResourceLocation)McFriend.id("skills.purr"));
    static final SoundEvent АМЕТИСТ = SoundEvent.createVariableRangeEvent((ResourceLocation)McFriend.id("skills.amethyst"));
    static final SoundEvent РАЙЗЕР = SoundEvent.createVariableRangeEvent((ResourceLocation)McFriend.id("skills.riser"));
    static final SoundEvent СТУК = SoundEvent.createVariableRangeEvent((ResourceLocation)McFriend.id("skills.stone_hit"));
    static Слух слух;

    private SkillSounds() {
    }

    static float случ(double a, double b) {
        return (float)(a + СЛУЧАЙ.nextDouble() * (b - a));
    }

    static float разброс() {
        return СЛУЧАЙ.nextFloat() - СЛУЧАЙ.nextFloat();
    }

    static void звук(SoundEvent з, double громкость, double высота) {
        if (слух != null) {
            слух.звук(з.getLocation().toString(), громкость, высота);
            return;
        }
        Minecraft.getInstance().getSoundManager().play((SoundInstance)SimpleSoundInstance.forUI((SoundEvent)з, (float)((float)высота), (float)((float)громкость)));
    }

    @Environment(value=EnvType.CLIENT)
    static interface Слух {
        public void звук(String var1, double var2, double var4);
    }
}

