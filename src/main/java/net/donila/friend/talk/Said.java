/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 */
package net.donila.friend.talk;

import java.util.LinkedHashMap;
import java.util.Map;
import net.donila.friend.talk.Lines;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;

public final class Said {
    public static final long МОЛЧАТЬ = 36000L;
    public static final long МОЛЧАТЬ_СО_СТРАХУ = 1200L;
    public static final long МОЛЧАТЬ_НА_ВЗГЛЯД = 1200L;
    public static final long МОЛЧАТЬ_У_ВОДЫ = 6000L;
    public static final long МОЛЧАТЬ_ДОЖДЬ_НАЧАЛСЯ = 6000L;
    public static final long МОЛЧАТЬ_ДОЖДЬ = 2400L;
    public static final long МОЛЧАТЬ_ДОЖДЬ_КОНЧИЛСЯ = 1200L;
    public static final long МОЛЧАТЬ_СНЕГ = 6000L;
    public static final long МОЛЧАТЬ_НОЧЬ = 6000L;
    public static final long ПАУЗА_БОЯ = 200L;
    public static final long ПАУЗА_ДРАКИ = 100L;
    private final Map<ResourceLocation, Long> когда = new LinkedHashMap<ResourceLocation, Long>();
    private long бой = -4611686018427387904L;
    private boolean молчит;

    public static long срок(ResourceLocation вид) {
        if (Lines.БОЙ.contains(вид)) {
            if (Lines.БОЙ_СЗАДИ.equals((Object)вид) || Lines.БОЙ_КРИПЕР.equals((Object)вид)) {
                return 200L;
            }
            if (Lines.БОЙ_ЗАМЕТИЛ.equals((Object)вид)) {
                return 3600L;
            }
            if (Lines.БОЙ_РАНЕН.equals((Object)вид) || Lines.БОЙ_НА_СТОЛБЕ.equals((Object)вид)) {
                return 1200L;
            }
            if (Lines.БОЙ_НЕ_ЛЕЧЬ.equals((Object)вид)) {
                return 6000L;
            }
            if (Lines.БОЙ_ПО_ДОРОГЕ.equals((Object)вид)) {
                return 1800L;
            }
            if (Lines.БОЙ_ОПАСНО.equals((Object)вид) || Lines.БОЙ_ПРОВОДИ.equals((Object)вид) || Lines.БОЙ_НЕ_ПРОВОДИЛ.equals((Object)вид) || Lines.БОЙ_ПОШЛИ.equals((Object)вид) || Lines.БОЙ_ДОШЛИ.equals((Object)вид) || Lines.БОЙ_НЕ_ТУДА.equals((Object)вид) || Lines.БОЙ_УТРО.equals((Object)вид) || Lines.БОЙ_С_ТОБОЙ.equals((Object)вид) || Lines.БОЙ_ПРОВОДИ_СНОВА.equals((Object)вид) || Lines.БОЙ_БРОСИЛ.equals((Object)вид) || Lines.БОЙ_С_ТОБОЙ_СНОВА.equals((Object)вид) || Lines.БОЙ_ДАЛЬШЕ_САМ.equals((Object)вид) || Lines.БОЙ_Я_ТУТ.equals((Object)вид) || Lines.БОЙ_ОН_ТУТ.equals((Object)вид) || Lines.БОЙ_НЕ_УХОДИ.equals((Object)вид) || Lines.БОЙ_ВЫЛЕЗ.equals((Object)вид)) {
                return 20L;
            }
            return 600L;
        }
        if (Lines.ЛОПАТА_НЕ_УМЕЮ.equals((Object)вид)) {
            return 600L;
        }
        if (Lines.ЕДА.contains(вид)) {
            return 20L;
        }
        if (Lines.НАЙДИ.contains(вид) || Lines.ЕДА_ТЫ_ЕШЬ.equals((Object)вид) || Lines.ЕДА_ЗОЛОТО_ВМЕСТО.equals((Object)вид)) {
            return 20L;
        }
        if (Lines.ЕДА_БЕЗ_ПРОСЬБЫ.equals((Object)вид) || Lines.ЕДА_БЕЗ_ПРОСЬБЫ_МНОГО.equals((Object)вид)) {
            return 600L;
        }
        if (Lines.ЦВЕТЫ.contains(вид)) {
            return 20L;
        }
        if (Lines.ПОДАРКИ.contains(вид)) {
            return 20L;
        }
        if (Lines.ШАХТА_БЕЗ_СИЛ.equals((Object)вид) || Lines.ШАХТА_УСТАЛ.equals((Object)вид)) {
            return 2400L;
        }
        if (Lines.ШАХТА.contains(вид)) {
            return 20L;
        }
        if (Lines.ГОРИТ.equals((Object)вид)) {
            return 200L;
        }
        if (Lines.БЛОКИ.contains(вид)) {
            return 20L;
        }
        if (Lines.САЖЕНЦЫ_СПАСИБО.equals((Object)вид) || Lines.САЖЕНЦЫ_МНОГО.equals((Object)вид)) {
            return 20L;
        }
        if (Lines.ИНСТР_СДЕЛАЛ.equals((Object)вид) || Lines.КАМЕНЬ_СДЕЛАЛ.equals((Object)вид) || Lines.ЖЕЛЕЗО_СДЕЛАЛ.equals((Object)вид)) {
            return 1200L;
        }
        if (Lines.ИНСТРУМЕНТЫ_САМ.contains(вид) || Lines.КАМЕНЬ_САМ.contains(вид) || Lines.ЖЕЛЕЗО_САМ.contains(вид)) {
            return 20L;
        }
        if (Lines.ИНВЕНТАРЬ.contains(вид)) {
            return 20L;
        }
        if (Lines.ДРОВА.contains(вид)) {
            return Lines.ДРОВА_НОЧЬЮ.equals((Object)вид) ? 6000L : 20L;
        }
        if (Lines.дождь(вид)) {
            if (Lines.ДОЖДЬ_НАЧАЛСЯ.equals((Object)вид)) {
                return 6000L;
            }
            if (Lines.ДОЖДЬ_КОНЧИЛСЯ.equals((Object)вид)) {
                return 1200L;
            }
            return Lines.СНЕГ.equals((Object)вид) ? 6000L : 2400L;
        }
        if (Lines.УСТАВИЛСЯ.equals((Object)вид)) {
            return 1200L;
        }
        if (Lines.УСТАЛ.equals((Object)вид)) {
            return 3600L;
        }
        if (Lines.ЖДУ_НОЧИ.equals((Object)вид) || Lines.УСТАЛ_ЗА_ТОБОЙ.equals((Object)вид)) {
            return 6000L;
        }
        if (Lines.БЕЗ_СИЛ.equals((Object)вид)) {
            return 2400L;
        }
        if (Lines.УДАРИЛИ_СОННОГО.equals((Object)вид) || Lines.ДАЛ_СДАЧИ.equals((Object)вид) || Lines.НЕ_ДОГНАЛ.equals((Object)вид) || Lines.ОТСТАЛ.equals((Object)вид) || Lines.ЗАМУРОВАН_ЗАЧЕМ.equals((Object)вид) || Lines.ЗАМУРОВАН_ЛОМАЮ.equals((Object)вид) || Lines.ЗАМУРОВАН_УКРЫТИЕ.equals((Object)вид) || Lines.ЗАМУРОВАН_ПРЕДУПРЕЖДАЮ.equals((Object)вид) || Lines.ЗАМУРОВАН_УХОЖУ.equals((Object)вид) || Lines.ВОДА_СТОЛКНУЛ.equals((Object)вид) || Lines.ЦЕННОЕ.equals((Object)вид) || Lines.ДОЛГИЙ_БЕГ.equals((Object)вид)) {
            return 20L;
        }
        if (Lines.НЕ_ПОЙДУ.equals((Object)вид) || Lines.РАЗБУДИЛ.equals((Object)вид) || Lines.ОЧНУЛСЯ.equals((Object)вид) || Lines.ПАДАЮ.equals((Object)вид) || Lines.КРОВАТЬ_ЗАНЯЛ.equals((Object)вид) || Lines.УСТУПИЛ.equals((Object)вид) || Lines.ИДУ_ЗА_ТОБОЙ.equals((Object)вид) || Lines.ЗЛЮСЬ.equals((Object)вид) || Lines.ЗАМУРОВАН_ЗЛЮСЬ.equals((Object)вид) || Lines.ЗАМУРОВАН_ДРОВА_ЗЛЮСЬ.equals((Object)вид) || Lines.ДОБЫЧА_ЗЛЮСЬ.equals((Object)вид) || Lines.ДОБЫЧА_ДРОВА_ЗЛЮСЬ.equals((Object)вид) || Lines.ВОДА_ЗЛЮСЬ.equals((Object)вид) || Lines.ВОДА_ДРОВА_ЗЛЮСЬ.equals((Object)вид) || Lines.ПЕЧКА_ЗЛЮСЬ.equals((Object)вид) || Lines.ПЕЧКА_ДРОВА_ЗЛЮСЬ.equals((Object)вид) || Lines.НОВАЯ_КРОВАТЬ.equals((Object)вид) || Lines.КРОВАТЬ_СМЕНИЛАСЬ_В_ПУТИ.equals((Object)вид) || Lines.КРОВАТЬ_УЖЕ_НЕ_МОЯ.equals((Object)вид) || Lines.НЕСУ_А_ТЫ_ЗОВЁШЬ.equals((Object)вид)) {
            return 600L;
        }
        if (Lines.СПЛЮ_ДНЁМ.equals((Object)вид) || Lines.НЕТ_КРОВАТИ.equals((Object)вид) || Lines.НЕТ_ДОМА.equals((Object)вид) || Lines.СПАТЬ_ПОД_ДОЖДЁМ.equals((Object)вид) || Lines.КРОВАТЬ_СЛОМАЛИ.equals((Object)вид) || Lines.МОКНУ.equals((Object)вид) || Lines.МОКНУ_БЕЗ_СИЛ.equals((Object)вид) || Lines.КРОВАТЬ_НЕ_ПРОЙТИ.equals((Object)вид) || Lines.НЕСУ_КРОВАТЬ.equals((Object)вид)) {
            return 6000L;
        }
        if (Lines.В_ВОДЕ_БЕЗ_СИЛ.equals((Object)вид)) {
            return 1200L;
        }
        if (Lines.БОЙ_ПРОСИТСЯ_НОЧЬЮ.equals((Object)вид) || Lines.БОЙ_ХОТЕЛ_ДРАТЬСЯ.equals((Object)вид)) {
            return 6000L;
        }
        if (Lines.СПОКОЙНОЙ_НОЧИ.equals((Object)вид) || Lines.ВСТАЛ_ЗА_ТОБОЙ.equals((Object)вид) || Lines.ГРОЗА_ДНЁМ.equals((Object)вид) || Lines.ДВОЙНАЯ.equals((Object)вид) || Lines.ИДУ_СПАТЬ.equals((Object)вид) || Lines.УТРО.equals((Object)вид) || Lines.НЕ_ВЫСПАЛСЯ.equals((Object)вид) || Lines.ПРОМОК_ВО_СНЕ.equals((Object)вид)) {
            return 6000L;
        }
        if (Lines.вода(вид)) {
            return 6000L;
        }
        if (Lines.грохот(вид)) {
            return 1200L;
        }
        return Lines.боится(вид) ? 1200L : 36000L;
    }

    public boolean паузаБоя(long сейчас) {
        return сейчас - this.бой < 200L;
    }

    public boolean паузаДраки(long сейчас) {
        return сейчас - this.бой < 100L;
    }

    public void сказалВБою(long сейчас) {
        this.бой = сейчас;
    }

    public boolean можно(ResourceLocation вид, long сейчас) {
        Long было = this.когда.get(вид);
        return было == null || сейчас - было >= Said.срок(вид);
    }

    public void молчит(boolean да) {
        this.молчит = да;
    }

    public void сказал(ResourceLocation вид, long сейчас) {
        if (this.молчит) {
            return;
        }
        this.когда.put(вид, сейчас);
    }

    public void было(ResourceLocation вид, long сейчас) {
        this.когда.put(вид, сейчас);
    }

    public long ждать(ResourceLocation вид, long сейчас) {
        Long было = this.когда.get(вид);
        if (было == null) {
            return 0L;
        }
        return Math.max(0L, Said.срок(вид) - (сейчас - было));
    }

    public void забыть(ResourceLocation вид) {
        this.когда.remove(вид);
    }

    public void забыть() {
        this.когда.clear();
        this.бой = -4611686018427387904L;
    }

    public void save(CompoundTag tag) {
        CompoundTag когда = new CompoundTag();
        for (Map.Entry<ResourceLocation, Long> одно : this.когда.entrySet()) {
            когда.putLong(одно.getKey().toString(), одно.getValue().longValue());
        }
        tag.put("Молчание", (Tag)когда);
    }

    public void load(CompoundTag tag, long сейчас) {
        this.когда.clear();
        CompoundTag когда = tag.getCompound("Молчание");
        for (String вид : когда.getAllKeys()) {
            ResourceLocation кто = ResourceLocation.tryParse((String)вид);
            if (кто == null) continue;
            this.когда.put(кто, Math.min(когда.getLong(вид), сейчас));
        }
    }
}

