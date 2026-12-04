/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.talk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.donila.friend.McFriend;
import net.donila.friend.task.Постройки;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.core.registries.BuiltInRegistries;

public final class Sounds {
    private static final Map<String, List<SoundEvent>> ГОЛОСА = new LinkedHashMap<String, List<SoundEvent>>();
    private static final Map<String, Integer> ПРОШЛЫЙ = new LinkedHashMap<String, Integer>();
    private static final Map<String, String> ПОКА = Map.of("злой", "ворчит");
    public static final String УРОН = "урон";
    public static final String МУРЧИТ = "мурчит";

    private Sounds() {
    }

    public static void registerSoundsNeo(net.neoforged.neoforge.registries.RegisterEvent event) {
        event.register(net.minecraft.core.registries.Registries.SOUND_EVENT, helper -> {
            registerGroup(helper, "спокойно", "calm", 6);
            registerGroup(helper, "радость", "joy", 0);
            registerGroup(helper, "испуг", "fear", 0);
            registerGroup(helper, "вопрос", "ask", 0);
            registerGroup(helper, "ворчит", "mad", 5);
            registerGroup(helper, "злой", "angry", 0);
        });
    }

    private static void registerGroup(net.neoforged.neoforge.registries.RegisterEvent.RegisterHelper<SoundEvent> helper, String настроение, String файл, int сколько) {
        ArrayList<SoundEvent> голоса = new ArrayList<SoundEvent>();
        for (int номер = 1; номер <= сколько; ++номер) {
            ResourceLocation имя = McFriend.id(файл + номер);
            SoundEvent ev = SoundEvent.createVariableRangeEvent(имя);
            helper.register(имя, ev);
            голоса.add(ev);
        }
        ГОЛОСА.put(настроение, голоса);
    }

    public static void register() {
        // Registered via RegisterEvent in registerSoundsNeo
    }

    private static String какое(String настроение) {
        if (Sounds.есть(настроение)) {
            return настроение;
        }
        String замена = ПОКА.get(настроение);
        return замена != null && Sounds.есть(замена) ? замена : "спокойно";
    }

    private static boolean есть(String настроение) {
        return ГОЛОСА.containsKey(настроение) && !ГОЛОСА.get(настроение).isEmpty();
    }

    public static void ай(Entity who) {
        who.level().playSound(null, who, SoundEvents.CAT_HURT, SoundSource.NEUTRAL, Постройки.тише(who), 1.0f);
    }

    public static void голосом(Entity who, String настроение) {
        if (УРОН.equals(настроение)) {
            Sounds.ай(who);
            return;
        }
        List<SoundEvent> голоса = ГОЛОСА.get(Sounds.какое(настроение));
        if (голоса == null || голоса.isEmpty()) {
            return;
        }
        who.level().playSound(null, who, голоса.get(who.getRandom().nextInt(голоса.size())), SoundSource.NEUTRAL, Постройки.тише(who), 1.0f);
    }

    public static boolean знаю(String настроение) {
        return УРОН.equals(настроение) || ГОЛОСА.containsKey(настроение);
    }

    private static void завести(String настроение, String файл, int сколько) {
        ArrayList<SoundEvent> голоса = new ArrayList<SoundEvent>();
        for (int номер = 1; номер <= сколько; ++номер) {
            ResourceLocation имя = McFriend.id(файл + номер);
            голоса.add((SoundEvent)Registry.register((Registry)BuiltInRegistries.SOUND_EVENT, (ResourceLocation)имя, (Object)SoundEvent.createVariableRangeEvent((ResourceLocation)имя)));
        }
        ГОЛОСА.put(настроение, голоса);
    }

    public static void мяу(Entity who, String настроение) {
        float громкость = Постройки.тише(who);
        if (УРОН.equals(настроение)) {
            who.level().playLocalSound(who, SoundEvents.CAT_HURT, SoundSource.NEUTRAL, громкость, 1.0f);
            return;
        }
        if (МУРЧИТ.equals(настроение)) {
            who.level().playLocalSound(who, SoundEvents.CAT_PURR, SoundSource.NEUTRAL, громкость, 1.0f);
            return;
        }
        String какое = Sounds.какое(настроение);
        List<SoundEvent> голоса = ГОЛОСА.get(какое);
        if (голоса == null || голоса.isEmpty()) {
            return;
        }
        who.level().playLocalSound(who, Sounds.выбрать(какое, голоса), SoundSource.NEUTRAL, громкость, 1.0f);
    }

    private static SoundEvent выбрать(String настроение, List<SoundEvent> голоса) {
        if (голоса.size() == 1) {
            return голоса.get(0);
        }
        Integer прошлый = ПРОШЛЫЙ.get(настроение);
        int взят = (int)(Math.random() * (double)(голоса.size() - (прошлый == null ? 0 : 1)));
        if (прошлый != null && взят >= прошлый) {
            ++взят;
        }
        ПРОШЛЫЙ.put(настроение, взят);
        return голоса.get(взят);
    }
}

