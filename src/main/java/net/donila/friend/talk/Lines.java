/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.entity.ambient.Bat
 *  net.minecraft.world.entity.animal.Sheep
 *  net.minecraft.world.entity.animal.horse.AbstractHorse
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.npc.WanderingTrader
 *  net.minecraft.util.RandomSource
 *  net.minecraft.core.registries.BuiltInRegistries
 */
package net.donila.friend.talk;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.face.Trick;
import net.donila.friend.home.HomeEvents;
import net.donila.friend.home.HomeGuess;
import net.donila.friend.home.Structures;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Met;
import net.donila.friend.talk.Sounds;
import net.donila.friend.task.Enemies;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.util.RandomSource;
import net.minecraft.core.registries.BuiltInRegistries;

public final class Lines {
    private static final String МУРЧИТ = "мурчит";
    private static final String МУРЧИТ_СЛОВО = "(мурчит)";
    private static final Pattern ПАУЗА = Pattern.compile("^пауза\\s+(\\d+(?:[.,]\\d+)?)$");
    private static final String ТЕБЕ = "тебе";
    private static final String ХРАБРИТСЯ = "храбрится";
    private static final String ПРЯЧЕТСЯ = "прячется";
    private static final String ПОД_КРОВАТЬ = "под кровать";
    private static final String НА_ВЕЩИ = "смотрит на вещи";
    private static final String ВЕНА = "вена";
    private static final String НА_РЕЛЬСЫ = "на рельсы";
    private static final Set<String> ПОВАДКИ = Set.of("пятится", "не моргает", "тебе", "храбрится", "прячется", "под кровать", "смотрит на вещи", "вена", "на рельсы");
    private static final Set<String> ОБСТАНОВКА = Lines.обстановка();
    private static final String МОРГНУТЬ = "моргнуть";
    private static final Set<String> УСЛОВИЯ = Set.of("нет других", "впервые", "уже видел", "один раз", "есть шерсть", "стриженая", "ручной", "дикий", "сидит", "не сидит", "с торговцем", "без торговца", "встречал торговца", "не встречал торговца", "первой", "летает", "висит", "в снегу", "не в снегу", "высоко", "полнолуние", "близко", "рядом", "видел", "у реки", "есть кровать", "нет кровати", "есть укрытие", "под крышей", "не под крышей", "нарочно", "случайно");
    private static final ResourceLocation ТОРГОВЕЦ = ResourceLocation.withDefaultNamespace((String)"wandering_trader");
    public static final ResourceLocation СОЛНЦЕ = McFriend.id("sun");
    public static final ResourceLocation ЛУНА = McFriend.id("moon");
    public static final ResourceLocation МЫСЛЬ = McFriend.id("thought");
    public static final ResourceLocation УСТАВИЛСЯ = McFriend.id("stare");
    public static final ResourceLocation РЫБА_В_ДЕЛЕ = McFriend.id("fish_in");
    public static final ResourceLocation ВЗРЫВ = McFriend.id("boom");
    public static final ResourceLocation МОЛНИЯ = McFriend.id("lightning");
    public static final ResourceLocation СПРЯТАЛСЯ = McFriend.id("lightning_hid");
    public static final ResourceLocation КРОВАТЬ = McFriend.id("lightning_bed");
    public static final ResourceLocation ФИТИЛЬ = McFriend.id("fuse");
    public static final ResourceLocation ПОСЛЕ_ФИТИЛЯ = McFriend.id("fuse_after");
    public static final ResourceLocation ПЕРЕД_ВОДОЙ = McFriend.id("water_before");
    public static final ResourceLocation ПЛЮХ = McFriend.id("water_in");
    public static final ResourceLocation ВЫЛЕЗ = McFriend.id("water_out");
    public static final ResourceLocation ДОМ_НАЧАЛ = McFriend.id("home_start");
    public static final ResourceLocation ДОМОЙ_ИДУ = McFriend.id("go_home");
    public static final ResourceLocation ДОМОЙ_ЗЛОЙ = McFriend.id("go_home_angry");
    public static final ResourceLocation ДОМОЙ_БЕЗ_СИЛ = McFriend.id("go_home_tired");
    public static final ResourceLocation ПЕРВАЯ_ФРАЗА = McFriend.id("first_meet");
    public static final ResourceLocation ДОМ_ПОЧТИ = McFriend.id("home_almost");
    public static final ResourceLocation ДОМ_СТАЛ = McFriend.id("home_done");
    public static final ResourceLocation ДОЖДЬ_НАЧАЛСЯ = McFriend.id("rain_start");
    public static final ResourceLocation ДОЖДЬ_БЕЖИТ = McFriend.id("rain_run");
    public static final ResourceLocation ДОЖДЬ_УКРЫЛСЯ = McFriend.id("rain_hid");
    public static final ResourceLocation ДОЖДЬ_ДОМА = McFriend.id("rain_home");
    public static final ResourceLocation ДОЖДЬ_НЕГДЕ = McFriend.id("rain_none");
    public static final ResourceLocation ДОЖДЬ_ЖДЁТ = McFriend.id("rain_wait");
    public static final ResourceLocation ДОЖДЬ_КОНЧИЛСЯ = McFriend.id("rain_end");
    public static final ResourceLocation СНЕГ = McFriend.id("snow");
    public static final ResourceLocation СПОКОЙНОЙ_НОЧИ = McFriend.id("goodnight");
    public static final ResourceLocation ЖИТЕЛЬ_В_КРОВАТИ = McFriend.id("bed_villager");
    public static final ResourceLocation ЖИТЕЛЬ_В_ЧУЖОЙ = McFriend.id("bed_villager_other");
    public static final ResourceLocation ВСТАЛ_ЗА_ТОБОЙ = McFriend.id("bed_follow_up");
    public static final ResourceLocation УСТАЛ = McFriend.id("tired");
    public static final ResourceLocation ЖДУ_НОЧИ = McFriend.id("tired_wait");
    public static final ResourceLocation БЕЗ_СИЛ = McFriend.id("no_strength");
    public static final ResourceLocation НЕ_ПОЙДУ = McFriend.id("refuse_order");
    public static final ResourceLocation ОЧНУЛСЯ = McFriend.id("woke_faint");
    public static final ResourceLocation РАЗБУДИЛ = McFriend.id("woke_by_you");
    public static final ResourceLocation СПЛЮ_ДНЁМ = McFriend.id("sleep_day");
    public static final ResourceLocation НЕТ_КРОВАТИ = McFriend.id("no_bed");
    public static final ResourceLocation НЕТ_ДОМА = McFriend.id("no_home");
    public static final ResourceLocation СПАТЬ_ПОД_ДОЖДЁМ = McFriend.id("sleep_rain");
    public static final ResourceLocation УДАРИЛИ_СОННОГО = McFriend.id("woke_hit");
    public static final ResourceLocation В_ВОДЕ_БЕЗ_СИЛ = McFriend.id("water_weak");
    public static final ResourceLocation КРОВАТЬ_СЛОМАЛИ = McFriend.id("bed_broken");
    public static final ResourceLocation МОКНУ = McFriend.id("bed_wet");
    public static final ResourceLocation МОКНУ_БЕЗ_СИЛ = McFriend.id("bed_wet_tired");
    public static final ResourceLocation КРОВАТЬ_ЗАНЯЛ = McFriend.id("bed_taken");
    public static final ResourceLocation УСТУПИЛ = McFriend.id("bed_yield");
    public static final ResourceLocation ИДУ_ЗА_ТОБОЙ = McFriend.id("follow_me");
    public static final ResourceLocation ЗА_МНОЙ_ХВАТИТ = McFriend.id("follow_release");
    public static final ResourceLocation ДАЛ_СДАЧИ = McFriend.id("hit_back");
    public static final ResourceLocation ЗЛЮСЬ = McFriend.id("angry_refuse");
    public static final ResourceLocation ШАХТА_НЕ_ПОЛЕЗУ = McFriend.id("follow_mine_stop");
    public static final ResourceLocation ШАХТА_ДОМОЙ = McFriend.id("follow_mine_home");
    public static final ResourceLocation ШАХТА_ВЫШЕЛ = McFriend.id("follow_mine_out");
    public static final ResourceLocation НЕ_ДОГНАЛ = McFriend.id("hit_back_missed");
    public static final ResourceLocation ОТСТАЛ = McFriend.id("left_behind");
    public static final ResourceLocation НОВАЯ_КРОВАТЬ = McFriend.id("bed_new");
    public static final String КОЛЕСОМ = "колесом";
    public static final String САМ = "сам";
    public static final ResourceLocation КРОВАТЬ_СМЕНИЛАСЬ_В_ПУТИ = McFriend.id("bed_changed_way");
    public static final ResourceLocation КРОВАТЬ_УЖЕ_НЕ_МОЯ = McFriend.id("bed_changed_here");
    public static final ResourceLocation КРОВАТЬ_НЕ_ПРОЙТИ = McFriend.id("bed_unreachable");
    public static final ResourceLocation ИДУ_СПАТЬ = McFriend.id("bed_go");
    public static final ResourceLocation УТРО = McFriend.id("morning");
    public static final ResourceLocation НЕ_ВЫСПАЛСЯ = McFriend.id("woke_tired");
    public static final ResourceLocation ПРОМОК_ВО_СНЕ = McFriend.id("woke_wet");
    public static final ResourceLocation ДВОЙНАЯ = McFriend.id("bed_double");
    public static final ResourceLocation НЕСУ_КРОВАТЬ = McFriend.id("bed_carry");
    public static final ResourceLocation НЕСУ_А_ТЫ_ЗОВЁШЬ = McFriend.id("bed_carry_follow");
    public static final ResourceLocation ДРОВА_ИДУ = McFriend.id("wood_start");
    public static final ResourceLocation ДРОВА_НЕТ_ТОПОРА = McFriend.id("wood_no_axe");
    public static final ResourceLocation ДРОВА_ВЗЯЛ_ТОПОР = McFriend.id("wood_axe_got");
    public static final ResourceLocation ДРОВА_СПАСИБО_А_ТОПОР = McFriend.id("wood_thanks_more");
    public static final ResourceLocation ДРОВА_РУКАМИ = McFriend.id("wood_by_hand");
    public static final ResourceLocation ДРОВА_ДРУГАЯ_ПОРОДА = McFriend.id("wood_other_kind");
    public static final ResourceLocation ДРОВА_МОЖНО_ТВОЁ = McFriend.id("wood_ask_yours");
    public static final ResourceLocation ДРОВА_МОЖНО = McFriend.id("wood_ask_yes");
    public static final ResourceLocation ДРОВА_НЕЛЬЗЯ = McFriend.id("wood_ask_no");
    public static final ResourceLocation ДРОВА_ДЕРЖИ = McFriend.id("wood_give");
    public static final ResourceLocation ДРОВА_ЯБЛОКО = McFriend.id("wood_apple");
    public static final ResourceLocation ДРОВА_В_СУНДУКЕ = McFriend.id("wood_in_chest");
    public static final ResourceLocation ДРОВА_ИЗ_СУНДУКА = McFriend.id("wood_from_chest");
    public static final ResourceLocation ДРОВА_ПРИ_ВСТРЕЧЕ = McFriend.id("wood_met_give");
    public static final ResourceLocation ДРОВА_ИЩУ_ДАЛЬШЕ = McFriend.id("wood_search_far");
    public static final ResourceLocation ДРОВА_НЕ_НАШЁЛ = McFriend.id("wood_none");
    public static final ResourceLocation ДРОВА_ТОПОР_СЛОМАЛСЯ = McFriend.id("wood_axe_broke");
    public static final ResourceLocation ДРОВА_БЕЗ_СИЛ = McFriend.id("wood_tired_refuse");
    public static final ResourceLocation ДРОВА_УСТАЛ = McFriend.id("wood_tired_stop");
    public static final ResourceLocation ДРОВА_ВЫСПАЛСЯ = McFriend.id("wood_rested_give");
    public static final ResourceLocation ДРОВА_ДОЖДЬ = McFriend.id("wood_rain_refuse");
    public static final ResourceLocation ДРОВА_ДОЖДЬ_ПОШЁЛ = McFriend.id("wood_rain_stop");
    public static final ResourceLocation ДРОВА_ПРЯЧУСЬ = McFriend.id("wood_rain_hide");
    public static final ResourceLocation ДРОВА_УКРЫТИЕ_ДЕРЖИ = McFriend.id("wood_rain_shelter_give");
    public static final ResourceLocation ДРОВА_ДОЖДЬ_ДЕРЖИ = McFriend.id("wood_rain_near_give");
    public static final ResourceLocation ДРОВА_НОЧЬЮ = McFriend.id("wood_night");
    public static final ResourceLocation ДРОВА_ПОМОГУ = McFriend.id("wood_help_offer");
    public static final ResourceLocation ДРОВА_БЕРУСЬ_РЯДОМ = McFriend.id("wood_help_start");
    public static final ResourceLocation ДРОВА_ПОМОГ_ДЕРЖИ = McFriend.id("wood_help_give");
    public static final ResourceLocation ДРОВА_ЗЛЮСЬ = McFriend.id("wood_angry");
    public static final ResourceLocation ДРОВА_НЕ_ПОДНЯЛ = McFriend.id("wood_bag_full");
    public static final ResourceLocation ДРОВА_УЖЕ = McFriend.id("wood_already");
    public static final ResourceLocation ДРОВА_УЖЕ_ПОМОГАЮ = McFriend.id("wood_help_already");
    public static final ResourceLocation ДРОВА_ОТДАМ_СНОВА = McFriend.id("wood_give_again");
    public static final ResourceLocation ДРОВА_БРОСАЮ_СНИЗУ = McFriend.id("wood_toss_from");
    public static final ResourceLocation ДРОВА_БРОСАЮ_ОТСЮДА = McFriend.id("wood_toss_level");
    public static final ResourceLocation ДРОВА_СПУСКАЙСЯ = McFriend.id("wood_come_down");
    public static final ResourceLocation ДРОВА_МЕСТО_ЕСТЬ = McFriend.id("wood_bag_free");
    public static final ResourceLocation ДРОВА_ЕЩЁ_А_В_СУНДУКЕ = McFriend.id("wood_more_chest");
    public static final ResourceLocation ДРОВА_БОЛЬШЕ_НЕТ = McFriend.id("wood_ran_out");
    public static final ResourceLocation ДРОВА_НЕ_УМЕЮ = McFriend.id("wood_axe_too_good");
    public static final ResourceLocation ДРОВА_ПОДОЖДУ = McFriend.id("wood_help_wait");
    public static final ResourceLocation ДРОВА_ДЕРЕВЬЕВ_НЕТ = McFriend.id("wood_help_no_trees");
    public static final ResourceLocation ДРОВА_ДАЛЕКО = McFriend.id("wood_help_far");
    public static final ResourceLocation ДРОВА_ТЫ_УБЕЖАЛ = McFriend.id("wood_help_ran_off");
    public static final ResourceLocation ДРОВА_ТЫ_УШЁЛ = McFriend.id("wood_help_follow_give");
    public static final ResourceLocation ДРОВА_ТЫ_ЗАБРАЛ = McFriend.id("wood_chest_taken");
    public static final ResourceLocation ЗАМУРОВАН_ЗАЧЕМ = McFriend.id("walled_why");
    public static final ResourceLocation ЗАМУРОВАН_ЛОМАЮ = McFriend.id("walled_break");
    public static final ResourceLocation ЗАМУРОВАН_ЗЛЮСЬ = McFriend.id("walled_refuse");
    public static final ResourceLocation ЗАМУРОВАН_ДРОВА_ЗЛЮСЬ = McFriend.id("walled_wood_refuse");
    public static final ResourceLocation ЗАМУРОВАН_УКРЫТИЕ = McFriend.id("walled_shelter");
    public static final ResourceLocation ЗАМУРОВАН_ПРЕДУПРЕЖДАЮ = McFriend.id("walled_warn");
    public static final ResourceLocation ЗАМУРОВАН_УХОЖУ = McFriend.id("walled_leave");
    public static final ResourceLocation ВОДА_СТОЛКНУЛ = McFriend.id("push_water");
    public static final ResourceLocation ВОДА_ЗЛЮСЬ = McFriend.id("push_refuse");
    public static final ResourceLocation ВОДА_ДРОВА_ЗЛЮСЬ = McFriend.id("push_wood_refuse");
    public static final ResourceLocation ЦЕННОЕ = McFriend.id("gift_valuable");
    public static final ResourceLocation ДРОВА_НЕ_УСПЕЛ = McFriend.id("wood_help_follow_empty");
    public static final ResourceLocation ДРОВА_ДОРУБЛЮ = McFriend.id("wood_resume");
    public static final ResourceLocation ДРОВА_ХВАТИТ = McFriend.id("wood_enough");
    public static final Set<ResourceLocation> ДРОВА = Set.of(ДРОВА_ИДУ, ДРОВА_НЕТ_ТОПОРА, ДРОВА_ВЗЯЛ_ТОПОР, ДРОВА_СПАСИБО_А_ТОПОР, ДРОВА_РУКАМИ, ДРОВА_ДРУГАЯ_ПОРОДА, ДРОВА_МОЖНО_ТВОЁ, ДРОВА_МОЖНО, ДРОВА_НЕЛЬЗЯ, ДРОВА_ДЕРЖИ, ДРОВА_ЯБЛОКО, ДРОВА_В_СУНДУКЕ, ДРОВА_ИЗ_СУНДУКА, ДРОВА_ПРИ_ВСТРЕЧЕ, ДРОВА_ИЩУ_ДАЛЬШЕ, ДРОВА_НЕ_НАШЁЛ, ДРОВА_ТОПОР_СЛОМАЛСЯ, ДРОВА_БЕЗ_СИЛ, ДРОВА_УСТАЛ, ДРОВА_ВЫСПАЛСЯ, ДРОВА_ДОЖДЬ, ДРОВА_ДОЖДЬ_ПОШЁЛ, ДРОВА_ПРЯЧУСЬ, ДРОВА_УКРЫТИЕ_ДЕРЖИ, ДРОВА_ДОЖДЬ_ДЕРЖИ, ДРОВА_НОЧЬЮ, ДРОВА_ПОМОГУ, ДРОВА_БЕРУСЬ_РЯДОМ, ДРОВА_ПОМОГ_ДЕРЖИ, ДРОВА_ЗЛЮСЬ, ДРОВА_НЕ_ПОДНЯЛ, ДРОВА_УЖЕ, ДРОВА_ДОРУБЛЮ, ДРОВА_ХВАТИТ, ДРОВА_УЖЕ_ПОМОГАЮ, ДРОВА_ОТДАМ_СНОВА, ДРОВА_БРОСАЮ_СНИЗУ, ДРОВА_БРОСАЮ_ОТСЮДА, ДРОВА_СПУСКАЙСЯ, ДРОВА_МЕСТО_ЕСТЬ, ДРОВА_ЕЩЁ_А_В_СУНДУКЕ, ДРОВА_БОЛЬШЕ_НЕТ, ДРОВА_НЕ_УМЕЮ, ДРОВА_ПОДОЖДУ, ДРОВА_ДЕРЕВЬЕВ_НЕТ, ДРОВА_ДАЛЕКО, ДРОВА_ТЫ_УБЕЖАЛ, ДРОВА_ТЫ_УШЁЛ, ДРОВА_НЕ_УСПЕЛ, ДРОВА_ТЫ_ЗАБРАЛ);
    public static final ResourceLocation УСТАЛ_ЗА_ТОБОЙ = McFriend.id("tired_follow");
    public static final String БОДРЫЙ = "бодрый";
    public static final String УСТАВШИЙ = "уставший";
    public static final String БЕЗ_СИЛ_МЕТКА = "без сил";
    public static final String ЛЁГ_С_ТОБОЙ = "лёг с тобой";
    public static final String В_ОБМОРОКЕ = "в обмороке";
    public static final String ДОМ_ДАЛЕКО = "дом далеко";
    public static final String КРОВАТИ_НЕТ = "кровати нет";
    public static final String СВОЯ = "своя";
    public static final String ТВОЯ = "твоя";
    public static final String НИЧЬЯ = "ничья";
    public static final ResourceLocation ПАДАЮ = McFriend.id("faint_fall");
    public static final ResourceLocation ГРОЗА_ДНЁМ = McFriend.id("sleep_storm");
    public static final List<String> ЭНЕРГИЯ_МЕТКИ = List.of("энергия 0-3", "энергия 3-5", "энергия 5-7", "энергия 7-9", "энергия 9-10");
    public static final ResourceLocation БОЙ_ЗАМЕТИЛ = McFriend.id("foe_seen");
    public static final ResourceLocation БОЙ_К_ТЕБЕ = McFriend.id("foe_to_you");
    public static final ResourceLocation БОЙ_ЗА_СПИНОЙ = McFriend.id("foe_behind");
    public static final ResourceLocation БОЙ_ДОМОЙ = McFriend.id("foe_home");
    public static final ResourceLocation БОЙ_СПАССЯ = McFriend.id("foe_safe");
    public static final ResourceLocation БОЙ_СЗАДИ = McFriend.id("foe_warn");
    public static final ResourceLocation БОЙ_ДЕРЖИСЬ = McFriend.id("foe_cheer");
    public static final ResourceLocation БОЙ_РАНЕН = McFriend.id("foe_hurt");
    public static final ResourceLocation БОЙ_НА_СТОЛБЕ = McFriend.id("foe_pillar");
    public static final ResourceLocation БОЙ_В_ДОМЕ = McFriend.id("foe_in_house");
    public static final ResourceLocation БОЙ_НОРА = McFriend.id("foe_burrow");
    public static final ResourceLocation БОЙ_КРИПЕР = McFriend.id("foe_creeper");
    public static final ResourceLocation БОЙ_НЕ_ЛЕЧЬ = McFriend.id("foe_no_sleep");
    public static final ResourceLocation БОЙ_ОПАСНО = McFriend.id("foe_refuse");
    public static final ResourceLocation БОЙ_ПРОВОДИ = McFriend.id("foe_escort");
    public static final ResourceLocation БОЙ_НЕ_ПРОВОДИЛ = McFriend.id("foe_escort_no");
    public static final ResourceLocation БОЙ_ПОШЛИ = McFriend.id("foe_escort_yes");
    public static final ResourceLocation БОЙ_ДОШЛИ = McFriend.id("foe_escort_home");
    public static final ResourceLocation БОЙ_СТРЕЛЯЕТ = McFriend.id("foe_arrows");
    public static final ResourceLocation БОЙ_НЕ_ТУДА = McFriend.id("foe_escort_wrong");
    public static final ResourceLocation БОЙ_ПО_ДОРОГЕ = McFriend.id("foe_escort_talk");
    public static final ResourceLocation БОЙ_УТРО = McFriend.id("foe_escort_morning");
    public static final ResourceLocation БОЙ_С_ТОБОЙ = McFriend.id("foe_with_you");
    public static final ResourceLocation БОЙ_ПРОВОДИ_СНОВА = McFriend.id("foe_escort_again");
    public static final ResourceLocation БОЙ_ДЕРУСЬ = McFriend.id("fight_start");
    public static final ResourceLocation БОЙ_ПОМОГАЮ = McFriend.id("fight_help");
    public static final ResourceLocation БОЙ_ПОБЕДИЛ = McFriend.id("fight_won");
    public static final ResourceLocation БОЙ_БРОСАЮ = McFriend.id("fight_quit");
    public static final ResourceLocation БОЙ_ИЗВИНИ = McFriend.id("fight_sorry");
    public static final ResourceLocation БОЙ_ВЗЯЛ = McFriend.id("fight_gear_got");
    public static final ResourceLocation БОЙ_НЕ_УМЕЮ = McFriend.id("fight_gear_too_good");
    public static final ResourceLocation ЛОПАТА_НЕ_УМЕЮ = McFriend.id("shovel_too_good");
    public static final ResourceLocation ПОДАРОК_УДОЧКА = McFriend.id("gift_rod");
    public static final ResourceLocation ПОДАРОК_ЗАНЯТ = McFriend.id("gift_busy");
    public static final ResourceLocation ПОДАРОК_ПОЧТИ = McFriend.id("gift_worn");
    public static final ResourceLocation ПОДАРОК_НЕКУДА = McFriend.id("gift_full");
    public static final ResourceLocation ПОДАРОК_МНОГО = McFriend.id("gift_many");
    public static final Set<ResourceLocation> ПОДАРКИ = Lines.подарки();
    public static final ResourceLocation БЛОКИ_ИДУ = McFriend.id("blocks_go");
    public static final ResourceLocation БЛОКИ_РЯДОМ = McFriend.id("blocks_dig_near");
    public static final ResourceLocation БЛОКИ_СПАСИБО = McFriend.id("blocks_thanks");
    public static final ResourceLocation БЛОКИ_ПЕРЕЕХАЛ = McFriend.id("blocks_spot_moved");
    public static final ResourceLocation БЛОКИ_УБЕЖАЛ = McFriend.id("blocks_ran_off");
    public static final ResourceLocation БЛОКИ_МНОГО = McFriend.id("blocks_too_many");
    public static final ResourceLocation БЛОКИ_ДАЙ = McFriend.id("blocks_ask");
    public static final Set<ResourceLocation> БЛОКИ = Set.of(БЛОКИ_ИДУ, БЛОКИ_РЯДОМ, БЛОКИ_СПАСИБО, БЛОКИ_ПЕРЕЕХАЛ, БЛОКИ_УБЕЖАЛ, БЛОКИ_МНОГО, БЛОКИ_ДАЙ);
    public static final ResourceLocation САЖЕНЦЫ_ИДУ = McFriend.id("sapling_go");
    public static final ResourceLocation РОЩА_ИДУ = McFriend.id("grove_go");
    public static final ResourceLocation САЖЕНЦЫ_СПАСИБО = McFriend.id("gift_sapling");
    public static final ResourceLocation САЖЕНЦЫ_МНОГО = McFriend.id("gift_sapling_many");
    public static final ResourceLocation ИНСТР_САМ_ТОПОР = McFriend.id("tools_axe_myself");
    public static final ResourceLocation ИНСТР_ТОПОР_В_ЛЕСУ = McFriend.id("tools_axe_forest");
    public static final ResourceLocation ИНСТР_СПАСИБО = McFriend.id("tools_thanks");
    public static final ResourceLocation ИНСТР_ДЕРЕВА_НЕТ = McFriend.id("tools_no_trees");
    public static final ResourceLocation ИНСТР_СДЕЛАЛ = McFriend.id("tools_made");
    public static final ResourceLocation ИНСТР_ИДУ = McFriend.id("tools_go");
    public static final ResourceLocation ВЕРСТАК_ГДЕ = McFriend.id("table_where");
    public static final ResourceLocation ВЕРСТАК_ПОКАЖУ = McFriend.id("table_show");
    public static final ResourceLocation ВЕРСТАК_ГДЕ_ХОЧЕШЬ = McFriend.id("table_anywhere");
    public static final ResourceLocation ВЕРСТАК_ПОСТАВИЛ = McFriend.id("table_placed");
    public static final Set<ResourceLocation> ИНСТРУМЕНТЫ_САМ = Set.of(ИНСТР_САМ_ТОПОР, ИНСТР_ТОПОР_В_ЛЕСУ, ИНСТР_СПАСИБО, ИНСТР_ДЕРЕВА_НЕТ, ИНСТР_ИДУ, ВЕРСТАК_ГДЕ, ВЕРСТАК_ПОКАЖУ, ВЕРСТАК_ГДЕ_ХОЧЕШЬ, ВЕРСТАК_ПОСТАВИЛ);
    public static final ResourceLocation КАМЕНЬ_ИДУ = McFriend.id("stone_go");
    public static final ResourceLocation КАМЕНЬ_РЯДОМ = McFriend.id("stone_dig_near");
    public static final ResourceLocation КАМЕНЬ_УБЕЖАЛ = McFriend.id("stone_ran_off");
    public static final ResourceLocation КАМЕНЬ_ДАЙ = McFriend.id("stone_ask");
    public static final ResourceLocation КАМЕНЬ_СПАСИБО = McFriend.id("stone_thanks");
    public static final ResourceLocation КАМЕНЬ_КИРКА_ТУТ = McFriend.id("stone_pickaxe_here");
    public static final ResourceLocation КАМЕНЬ_СДЕЛАЛ = McFriend.id("stone_made");
    public static final Set<ResourceLocation> КАМЕНЬ_САМ = Set.of(КАМЕНЬ_ИДУ, КАМЕНЬ_РЯДОМ, КАМЕНЬ_УБЕЖАЛ, КАМЕНЬ_ДАЙ, КАМЕНЬ_СПАСИБО, КАМЕНЬ_КИРКА_ТУТ);
    public static final ResourceLocation ЖЕЛЕЗО_ДАЙ = McFriend.id("iron_ask");
    public static final String ЖЕЛЕЗА_НЕТ = "железа нет";
    public static final ResourceLocation ЖЕЛЕЗО_СПАСИБО = McFriend.id("iron_thanks");
    public static final ResourceLocation ЖЕЛЕЗО_БЕЗ_ПРОСЬБЫ = McFriend.id("iron_thanks_unasked");
    public static final ResourceLocation ПЕЧКА_ГДЕ = McFriend.id("furnace_where");
    public static final ResourceLocation ПЕЧКА_ПОКАЖУ = McFriend.id("furnace_show");
    public static final ResourceLocation ПЕЧКА_ГДЕ_ХОЧЕШЬ = McFriend.id("furnace_anywhere");
    public static final ResourceLocation ПЕЧКА_ПОСТАВИЛ = McFriend.id("furnace_placed");
    public static final ResourceLocation ПЕЧКА_КАМЕНЬ_ДАЙ = McFriend.id("furnace_stone_ask");
    public static final ResourceLocation ПЕЧКА_КАМЕНЬ_СПАСИБО = McFriend.id("furnace_stone_thanks");
    public static final ResourceLocation ПЕЧКА_КАМЕНЬ_МАЛО = McFriend.id("furnace_stone_few");
    public static final ResourceLocation ПЕЧКА_ЖДЁТ = McFriend.id("furnace_wait");
    public static final ResourceLocation ПЕЧКА_ВЕРНИ_СЛИТКИ = McFriend.id("furnace_give_ingots");
    public static final ResourceLocation ПЕЧКА_ВЕРНИ_РУДУ = McFriend.id("furnace_give_ore");
    public static final ResourceLocation ПЕЧКА_ВЕРНИ_ТОПЛИВО = McFriend.id("furnace_give_fuel");
    public static final ResourceLocation ПЕЧКА_ТОПЛИВО = McFriend.id("furnace_fuel_taken");
    public static final ResourceLocation ПЕЧКА_ВЕРНУЛ = McFriend.id("furnace_returned");
    public static final ResourceLocation ПЕЧКА_ЗЛЮСЬ = McFriend.id("furnace_refuse");
    public static final ResourceLocation ПЕЧКА_ДРОВА_ЗЛЮСЬ = McFriend.id("furnace_wood_refuse");
    public static final ResourceLocation НАЙДИ_ЗЛЮСЬ_ПЕЧКА = McFriend.id("hunger_fetch_refuse_furnace");
    public static final ResourceLocation ПЕЧКА_СЛОМАЛ = McFriend.id("furnace_broken");
    public static final ResourceLocation ШАХТА_ОСТАВИЛ_СЕБЕ = McFriend.id("mine_ore_keep");
    public static final ResourceLocation ЖЕЛЕЗО_СДЕЛАЛ = McFriend.id("iron_made");
    public static final Set<ResourceLocation> ЖЕЛЕЗО_САМ = Set.of(ЖЕЛЕЗО_ДАЙ, ЖЕЛЕЗО_СПАСИБО, ЖЕЛЕЗО_БЕЗ_ПРОСЬБЫ, ПЕЧКА_ГДЕ, ПЕЧКА_ПОКАЖУ, ПЕЧКА_ГДЕ_ХОЧЕШЬ, ПЕЧКА_ПОСТАВИЛ, ПЕЧКА_КАМЕНЬ_ДАЙ, ПЕЧКА_КАМЕНЬ_СПАСИБО, ПЕЧКА_КАМЕНЬ_МАЛО, ПЕЧКА_ЖДЁТ, ПЕЧКА_ВЕРНИ_СЛИТКИ, ПЕЧКА_ВЕРНИ_РУДУ, ПЕЧКА_ВЕРНИ_ТОПЛИВО, ПЕЧКА_ТОПЛИВО, ПЕЧКА_ВЕРНУЛ, ПЕЧКА_СЛОМАЛ, ШАХТА_ОСТАВИЛ_СЕБЕ);
    public static final ResourceLocation ИНВ_ДОМОЙ = McFriend.id("inv_go_unload");
    public static final ResourceLocation ИНВ_ЗАБИТ = McFriend.id("inv_follow_full");
    public static final ResourceLocation ИНВ_ВЫКИНУЛ = McFriend.id("inv_drop");
    public static final ResourceLocation ИНВ_ДОГОНЮ = McFriend.id("inv_follow_unload");
    public static final Set<ResourceLocation> ИНВЕНТАРЬ = Set.of(ИНВ_ДОМОЙ, ИНВ_ЗАБИТ, ИНВ_ВЫКИНУЛ, ИНВ_ДОГОНЮ);
    public static final ResourceLocation ШАХТА_ВСКРЫЛ = McFriend.id("mine_ore_opened");
    public static final ResourceLocation ШАХТА_ЗАМЕТИЛ = McFriend.id("mine_ore_seen");
    public static final ResourceLocation ШАХТА_СЛЫШУ_БОЮСЬ = McFriend.id("mine_heard_scared");
    public static final ResourceLocation ШАХТА_СЛЫШУ_НЕ_БОЮСЬ = McFriend.id("mine_heard_brave");
    public static final ResourceLocation ШАХТА_ОТДАЮ = McFriend.id("mine_ore_return");
    public static final ResourceLocation ШАХТА_ПРИМЕТА = McFriend.id("mine_danger_signs");
    public static final ResourceLocation ШАХТА_ПЫШНАЯ = McFriend.id("mine_lush_first");
    public static final ResourceLocation ШАХТА_ЯГОДЫ_ЧТО = McFriend.id("mine_berries_ask");
    public static final ResourceLocation ШАХТА_ЯГОДЫ_СЪЕЛ = McFriend.id("mine_berries_ate");
    public static final ResourceLocation ШАХТА_КАРСТОВАЯ = McFriend.id("mine_dripstone_first");
    public static final ResourceLocation ШАХТА_ВСПОМНИЛ = McFriend.id("mine_first_meet_recall");
    public static final ResourceLocation ШАХТА_ПРОСИТСЯ = McFriend.id("mine_ask_along");
    public static final ResourceLocation ШАХТА_ПОШЛИ = McFriend.id("mine_ask_yes");
    public static final ResourceLocation ШАХТА_НЕ_ВЗЯЛ = McFriend.id("mine_ask_no");
    public static final ResourceLocation ШАХТА_ДНЁМ_ПРОСИТСЯ = McFriend.id("ask_mine_day");
    public static final ResourceLocation ШАХТА_ДНЁМ_ПОШЛИ = McFriend.id("ask_mine_day_yes");
    public static final ResourceLocation ШАХТА_ДНЁМ_НЕТ = McFriend.id("ask_mine_day_no");
    public static final ResourceLocation БОЙ_ПРОСИТСЯ_НОЧЬЮ = McFriend.id("ask_fight_night");
    public static final ResourceLocation БОЙ_ХОТЕЛ_ДРАТЬСЯ = McFriend.id("ask_bed_wanted");
    public static final ResourceLocation ДОЛГИЙ_ПУТЬ = McFriend.id("follow_long_way");
    public static final ResourceLocation ДОЛГИЙ_БЕГ = McFriend.id("follow_run_long");
    public static final ResourceLocation ШАХТА_ЗАБРОШЕННАЯ = McFriend.id("mine_mineshaft_first");
    public static final ResourceLocation ШАХТА_ТЕЛЕЖКА = McFriend.id("mine_cart_chest");
    public static final ResourceLocation ШАХТА_ПАУТИНА = McFriend.id("mine_web_stuck");
    public static final ResourceLocation ШАХТА_РЕЛЬСЫ = McFriend.id("mine_rails");
    public static final ResourceLocation ШАХТА_СПАВНЕР_ПАУКОВ = McFriend.id("mine_spawner_spiders");
    public static final ResourceLocation ШАХТА_ТЕМНИЦА = McFriend.id("mine_dungeon_after");
    public static final ResourceLocation ШАХТА_СПАВНЕР = McFriend.id("mine_dungeon_spawner");
    public static final ResourceLocation ШАХТА_СПАВНЕР_СЛОМАН = McFriend.id("mine_spawner_broken");
    public static final ResourceLocation ШАХТА_ФАКЕЛ = McFriend.id("mine_spawner_torch");
    public static final ResourceLocation ШАХТА_КРЕПОСТЬ = McFriend.id("mine_stronghold_first");
    public static final ResourceLocation ШАХТА_БИБЛИОТЕКА = McFriend.id("mine_library");
    public static final ResourceLocation ШАХТА_РАМКА = McFriend.id("mine_end_portal_room");
    public static final ResourceLocation ШАХТА_ЧЕШУЙНИЦА = McFriend.id("mine_silverfish");
    public static final ResourceLocation ШАХТА_ПОРТАЛ_КРАЙ = McFriend.id("mine_end_portal_open");
    public static final ResourceLocation ШАХТА_ГОРОД = McFriend.id("mine_ancient_city_first");
    public static final ResourceLocation ШАХТА_КРИКУН = McFriend.id("mine_shrieker");
    public static final ResourceLocation ШАХТА_ВАРДЕН = McFriend.id("mine_warden");
    public static final ResourceLocation ШАХТА_ЗАЛЫ = McFriend.id("mine_trial_first");
    public static final ResourceLocation ШАХТА_ИСПЫТАНИЕ = McFriend.id("mine_trial_start");
    public static final ResourceLocation ШАХТА_БРИЗ = McFriend.id("mine_breeze_first");
    public static final ResourceLocation ШАХТА_ХРАНИЛИЩЕ = McFriend.id("mine_vault_open");
    public static final ResourceLocation ШАХТА_РАЗРУШЕННЫЙ_ПОРТАЛ = McFriend.id("mine_ruined_portal");
    public static final ResourceLocation ШАХТА_ПОРТАЛ_АД = McFriend.id("mine_nether_portal_lit");
    public static final ResourceLocation ШАХТА_ТЬМА = McFriend.id("mine_deep_dark_first");
    public static final ResourceLocation ШАХТА_ЖЕОДА = McFriend.id("mine_geode_first");
    public static final ResourceLocation ШАХТА_ЖЕОДА_ИГРАЕТ = McFriend.id("mine_geode_play");
    public static final ResourceLocation ШАХТА_КОСТИ = McFriend.id("mine_fossil_first");
    public static final ResourceLocation ШАХТА_КАНЬОН = McFriend.id("mine_canyon_first");
    public static final ResourceLocation ШАХТА_КАНЬОН_ЛАВА = McFriend.id("mine_canyon_lava");
    public static final ResourceLocation ШАХТА_ОГРОМНАЯ = McFriend.id("mine_huge_cave_first");
    public static final ResourceLocation ШАХТА_СЛИЗЕНЬ = McFriend.id("mine_slime_first");
    public static final ResourceLocation ШАХТА_ВЕРНУЛСЯ = McFriend.id("mine_nether_return");
    public static final ResourceLocation ШАХТА_ДРАКОН = McFriend.id("mine_end_dragon_won");
    public static final ResourceLocation ГОРИТ = McFriend.id("on_fire");
    public static final ResourceLocation ШАХТА_НАУЧИЛСЯ = McFriend.id("mine_pickaxe_learned");
    public static final ResourceLocation ШАХТА_ПЕРВЫЙ_УГОЛЬ = McFriend.id("mine_first_coal");
    public static final ResourceLocation ШАХТА_ПЕРВОЕ_ЖЕЛЕЗО = McFriend.id("mine_first_iron");
    public static final ResourceLocation ШАХТА_ПЕРВЫЙ_ЛАЗУРИТ = McFriend.id("mine_first_lapis");
    public static final ResourceLocation ШАХТА_ПЕРВОЕ_ЗОЛОТО = McFriend.id("mine_first_gold");
    public static final ResourceLocation ШАХТА_ПЕРВАЯ_КРАСНАЯ = McFriend.id("mine_first_redstone");
    public static final ResourceLocation ШАХТА_ПЕРВЫЙ_АЛМАЗ = McFriend.id("mine_first_diamond");
    public static final ResourceLocation ШАХТА_ПЕРВЫЙ_ИЗУМРУД = McFriend.id("mine_first_emerald");
    public static final ResourceLocation ШАХТА_ОТДАЛ_РУДУ = McFriend.id("mine_ore_give");
    public static final ResourceLocation САМ_В_ШАХТУ_ИДУ = McFriend.id("mine_solo_go");
    public static final ResourceLocation САМ_В_ШАХТУ_ПОСЛЕ_ДОЖДЯ = McFriend.id("mine_solo_rain");
    public static final ResourceLocation САМ_В_ШАХТУ_ТЫ_ПРИШЁЛ = McFriend.id("mine_solo_guest");
    public static final ResourceLocation САМ_В_ШАХТУ_Я_С_ТОБОЙ = McFriend.id("mine_solo_with_you");
    public static final ResourceLocation ШАХТА_КИРКА_ТРЕЩИТ = McFriend.id("mine_old_pickaxe_worn");
    public static final ResourceLocation ШАХТА_КИРКА_ХОЗЯЙКИ_ВСЁ = McFriend.id("mine_old_pickaxe_broke");
    public static final ResourceLocation ШАХТА_ДАЙ_КИРКУ = McFriend.id("mine_pickaxe_ask");
    public static final ResourceLocation ШАХТА_КИРКА_ВСЁ = McFriend.id("mine_pickaxe_broke");
    public static final ResourceLocation ШАХТА_НЕ_ВЗЯТЬ = McFriend.id("mine_ore_cant_pickaxe");
    public static final ResourceLocation ШАХТА_ЛАВА_ЗА = McFriend.id("mine_ore_lava_behind");
    public static final ResourceLocation ШАХТА_ЛАВА_У = McFriend.id("mine_ore_lava_near");
    public static final ResourceLocation ШАХТА_УСТАЛ = McFriend.id("mine_tired_stop");
    public static final ResourceLocation ШАХТА_БЕЗ_СИЛ = McFriend.id("mine_exhausted_home");
    public static final ResourceLocation СОН_НЕТ_ВТОРОЙ = McFriend.id("sleep_no_bed_near_you");
    public static final ResourceLocation СОН_ТЫ_ПОСТАВИЛ = McFriend.id("sleep_bed_you_placed");
    public static final ResourceLocation СОН_ОДИН_ДАЛЕКО = McFriend.id("sleep_woke_alone_far");
    public static final ResourceLocation СОН_ТЫ_НЕДАЛЕКО = McFriend.id("sleep_woke_you_near");
    public static final ResourceLocation СОН_ТЫ_ТУТ = McFriend.id("sleep_woke_you_here");
    public static final Set<ResourceLocation> ШАХТА_МЕСТА = Set.of(ШАХТА_ЗАБРОШЕННАЯ, ШАХТА_ТЕЛЕЖКА, ШАХТА_ПАУТИНА, ШАХТА_РЕЛЬСЫ, ШАХТА_СПАВНЕР_ПАУКОВ, ШАХТА_ТЕМНИЦА, ШАХТА_СПАВНЕР, ШАХТА_СПАВНЕР_СЛОМАН, ШАХТА_ФАКЕЛ, ШАХТА_КРЕПОСТЬ, ШАХТА_БИБЛИОТЕКА, ШАХТА_РАМКА, ШАХТА_ЧЕШУЙНИЦА, ШАХТА_ПОРТАЛ_КРАЙ, ШАХТА_ГОРОД, ШАХТА_КРИКУН, ШАХТА_ВАРДЕН, ШАХТА_ЗАЛЫ, ШАХТА_ИСПЫТАНИЕ, ШАХТА_БРИЗ, ШАХТА_ХРАНИЛИЩЕ, ШАХТА_РАЗРУШЕННЫЙ_ПОРТАЛ, ШАХТА_ПОРТАЛ_АД, ШАХТА_ТЬМА, ШАХТА_ЖЕОДА, ШАХТА_ЖЕОДА_ИГРАЕТ, ШАХТА_КОСТИ, ШАХТА_КАНЬОН, ШАХТА_КАНЬОН_ЛАВА, ШАХТА_ОГРОМНАЯ, ШАХТА_СЛИЗЕНЬ, ШАХТА_ВЕРНУЛСЯ, ШАХТА_ДРАКОН);
    public static final Set<ResourceLocation> ШАХТА = Lines.вместе(ШАХТА_МЕСТА, ШАХТА_ВСКРЫЛ, ШАХТА_ЗАМЕТИЛ, ШАХТА_СЛЫШУ_БОЮСЬ, ШАХТА_СЛЫШУ_НЕ_БОЮСЬ, ШАХТА_ОТДАЮ, ШАХТА_ПРИМЕТА, ШАХТА_ПЫШНАЯ, ШАХТА_ЯГОДЫ_ЧТО, ШАХТА_ЯГОДЫ_СЪЕЛ, ШАХТА_КАРСТОВАЯ, ШАХТА_ВСПОМНИЛ, ШАХТА_ПРОСИТСЯ, ШАХТА_ПОШЛИ, ШАХТА_НЕ_ВЗЯЛ, ШАХТА_ДНЁМ_ПРОСИТСЯ, ШАХТА_ДНЁМ_ПОШЛИ, ШАХТА_ДНЁМ_НЕТ, ШАХТА_ПЕРВОЕ_ЖЕЛЕЗО, ШАХТА_ПЕРВЫЙ_ЛАЗУРИТ, ШАХТА_ПЕРВОЕ_ЗОЛОТО, ШАХТА_ПЕРВАЯ_КРАСНАЯ, ШАХТА_ПЕРВЫЙ_АЛМАЗ, ШАХТА_ПЕРВЫЙ_ИЗУМРУД, ШАХТА_НАУЧИЛСЯ, ШАХТА_ПЕРВЫЙ_УГОЛЬ, ШАХТА_ОТДАЛ_РУДУ, САМ_В_ШАХТУ_ИДУ, САМ_В_ШАХТУ_ПОСЛЕ_ДОЖДЯ, САМ_В_ШАХТУ_ТЫ_ПРИШЁЛ, САМ_В_ШАХТУ_Я_С_ТОБОЙ, ШАХТА_КИРКА_ТРЕЩИТ, ШАХТА_КИРКА_ХОЗЯЙКИ_ВСЁ, ШАХТА_ДАЙ_КИРКУ, ШАХТА_КИРКА_ВСЁ, ШАХТА_НЕ_ВЗЯТЬ, ШАХТА_ЛАВА_ЗА, ШАХТА_ЛАВА_У, ШАХТА_УСТАЛ, ШАХТА_БЕЗ_СИЛ, СОН_НЕТ_ВТОРОЙ, СОН_ТЫ_ПОСТАВИЛ, СОН_ОДИН_ДАЛЕКО, СОН_ТЫ_НЕДАЛЕКО, СОН_ТЫ_ТУТ);
    public static final ResourceLocation БОЙ_ДАЙ = McFriend.id("fight_gear_ask");
    public static final ResourceLocation БОЙ_КУЛАКАМИ = McFriend.id("fight_gear_fists");
    public static final ResourceLocation БОЙ_СЛОМАЛОСЬ = McFriend.id("fight_gear_broke");
    public static final ResourceLocation БОЙ_СТРЕЛ_НЕТ = McFriend.id("fight_arrows_out");
    public static final ResourceLocation БОЙ_МИМО = McFriend.id("fight_dodge");
    public static final ResourceLocation БОЙ_В_ЩИТ = McFriend.id("fight_shield_arrow");
    public static final ResourceLocation БОЙ_КРИПЕР_ОТСКОК = McFriend.id("fight_creeper_hop");
    public static final ResourceLocation БОЙ_КРИПЕР_ЦЕЛ = McFriend.id("fight_creeper_safe");
    public static final ResourceLocation БОЙ_КРИПЕР_ЗАДЕЛО = McFriend.id("fight_creeper_hurt");
    public static final ResourceLocation БОЙ_КРИПЕР_ЩИТ = McFriend.id("fight_creeper_pit");
    public static final ResourceLocation БОЙ_БРОСИЛ = McFriend.id("foe_escort_left");
    public static final ResourceLocation БОЙ_С_ТОБОЙ_СНОВА = McFriend.id("foe_with_you_again");
    public static final ResourceLocation БОЙ_ДАЛЬШЕ_САМ = McFriend.id("foe_escort_self");
    public static final ResourceLocation БОЙ_ИЗ_НОРЫ_ДОМОЙ = McFriend.id("foe_burrow_self");
    public static final ResourceLocation БОЙ_Я_ТУТ = McFriend.id("foe_burrow_here");
    public static final ResourceLocation БОЙ_ОН_ТУТ = McFriend.id("foe_burrow_still");
    public static final ResourceLocation БОЙ_НЕ_УХОДИ = McFriend.id("foe_burrow_dontgo");
    public static final ResourceLocation БОЙ_ВЫЛЕЗ = McFriend.id("foe_burrow_out");
    public static final ResourceLocation БОЙ_КОРОБКА = McFriend.id("foe_box");
    public static final ResourceLocation БОЙ_ДРУГОЕ = McFriend.id("fight_gear_more");
    public static final Set<ResourceLocation> БОЙ = Set.of(БОЙ_ЗАМЕТИЛ, БОЙ_К_ТЕБЕ, БОЙ_ЗА_СПИНОЙ, БОЙ_ДОМОЙ, БОЙ_СПАССЯ, БОЙ_СЗАДИ, БОЙ_ДЕРЖИСЬ, БОЙ_РАНЕН, БОЙ_НА_СТОЛБЕ, БОЙ_В_ДОМЕ, БОЙ_НОРА, БОЙ_КРИПЕР, БОЙ_НЕ_ЛЕЧЬ, БОЙ_ОПАСНО, БОЙ_ПРОВОДИ, БОЙ_НЕ_ПРОВОДИЛ, БОЙ_ПОШЛИ, БОЙ_ДОШЛИ, БОЙ_СТРЕЛЯЕТ, БОЙ_НЕ_ТУДА, БОЙ_ПО_ДОРОГЕ, БОЙ_УТРО, БОЙ_С_ТОБОЙ, БОЙ_ПРОВОДИ_СНОВА, БОЙ_БРОСИЛ, БОЙ_ДЕРУСЬ, БОЙ_ПОМОГАЮ, БОЙ_ПОБЕДИЛ, БОЙ_БРОСАЮ, БОЙ_ИЗВИНИ, БОЙ_ВЗЯЛ, БОЙ_НЕ_УМЕЮ, БОЙ_ДАЙ, БОЙ_КУЛАКАМИ, БОЙ_СЛОМАЛОСЬ, БОЙ_С_ТОБОЙ_СНОВА, БОЙ_ДАЛЬШЕ_САМ, БОЙ_ИЗ_НОРЫ_ДОМОЙ, БОЙ_Я_ТУТ, БОЙ_ОН_ТУТ, БОЙ_НЕ_УХОДИ, БОЙ_ВЫЛЕЗ, БОЙ_КОРОБКА, БОЙ_ДРУГОЕ, БОЙ_СТРЕЛ_НЕТ, БОЙ_МИМО, БОЙ_В_ЩИТ, БОЙ_КРИПЕР_ОТСКОК, БОЙ_КРИПЕР_ЦЕЛ, БОЙ_КРИПЕР_ЗАДЕЛО, БОЙ_КРИПЕР_ЩИТ);
    public static final List<String> ЦВЕТЫ_ОБЫЧНЫЕ = List.of("dandelion", "poppy", "blue_orchid", "allium", "azure_bluet", "red_tulip", "orange_tulip", "white_tulip", "pink_tulip", "oxeye_daisy", "cornflower", "lily_of_the_valley", "sunflower", "lilac", "peony", "rose_bush");
    public static final List<String> ЦВЕТЫ_ОСОБЫЕ = List.of("wither_rose", "torchflower", "pitcher_plant");
    public static final ResourceLocation ЦВЕТЫ_РАЗНЫЕ = McFriend.id("flower_many");
    public static final Set<ResourceLocation> ЦВЕТЫ = Lines.цветы();
    public static final ResourceLocation ЕДА_ПРОСИТ = McFriend.id("hunger_ask");
    public static final ResourceLocation ЕДА_НАПОМНИТЬ = McFriend.id("hunger_remind");
    public static final ResourceLocation ЕДА_СПАСИБО = McFriend.id("hunger_thanks");
    public static final ResourceLocation ЕДА_НЕ_ЕДА = McFriend.id("hunger_not_food");
    public static final ResourceLocation ЕДА_НУ_ЛАДНО = McFriend.id("hunger_never_mind");
    public static final ResourceLocation ЕДА_СХОЖУ = McFriend.id("hunger_go");
    public static final ResourceLocation ЕДА_ПОЕЛ = McFriend.id("hunger_back");
    public static final ResourceLocation ЕДА_МОЁ = McFriend.id("hunger_mine");
    public static final ResourceLocation ЕДА_МОЁ_СПАСИБО = McFriend.id("hunger_mine_thanks");
    public static final ResourceLocation ЕДА_МОЁ_НЕТ = McFriend.id("hunger_mine_no");
    public static final ResourceLocation ДОБЫЧА_ЗЛЮСЬ = McFriend.id("hunger_mine_refuse");
    public static final ResourceLocation ДОБЫЧА_ДРОВА_ЗЛЮСЬ = McFriend.id("hunger_mine_wood_refuse");
    public static final ResourceLocation ЕДА_ОТДАЁТ_СВОЮ = McFriend.id("hunger_give_own");
    public static final ResourceLocation ЕДА_ОХОТА = McFriend.id("hunger_hunt");
    public static final ResourceLocation ЕДА_ДОБЫЛ = McFriend.id("hunger_got");
    public static final ResourceLocation ЕДА_СЫРОЕ = McFriend.id("hunger_raw");
    public static final ResourceLocation ЕДА_ЛЕНЬ = McFriend.id("hunger_lazy_ask");
    public static final ResourceLocation ЕДА_ОХОТА_НЕ_ВЫШЛА = McFriend.id("hunger_hunt_fail");
    public static final ResourceLocation ЕДА_ЗВЕРЬ_В_ВОДЕ = McFriend.id("hunger_animal_water");
    public static final ResourceLocation ЕДА_МЯСО_В_ВОДЕ = McFriend.id("hunger_meat_water");
    public static final ResourceLocation ЕДА_НЕ_ДОСТАТЬ_КОРОВУ = McFriend.id("hunger_cant_reach_cow");
    public static final ResourceLocation ЕДА_НЕ_ДОСТАТЬ_СВИНЬЮ = McFriend.id("hunger_cant_reach_pig");
    public static final ResourceLocation ЕДА_НЕ_ДОСТАТЬ_ОВЦУ = McFriend.id("hunger_cant_reach_sheep");
    public static final ResourceLocation ЕДА_НЕ_ДОСТАТЬ_КУРИЦУ = McFriend.id("hunger_cant_reach_chicken");
    public static final ResourceLocation ЕДА_ЗАМЕТИЛ = McFriend.id("hunger_spotted");
    public static final ResourceLocation ЕДА_ОБОШЁЛ = McFriend.id("hunger_around_empty");
    public static final ResourceLocation ЕДА_ДОМОЙ = McFriend.id("hunger_go_home");
    public static final ResourceLocation ЕДА_ПРИШЁЛ = McFriend.id("hunger_came_to_you");
    public static final ResourceLocation ЕДА_УБЕЖАЛ = McFriend.id("hunger_escaped");
    public static final ResourceLocation НАЙДИ_ИДУ = McFriend.id("hunger_fetch_ok");
    public static final ResourceLocation НАЙДИ_ДОЖДЬ = McFriend.id("hunger_fetch_rain");
    public static final ResourceLocation НАЙДИ_УСТАЛ = McFriend.id("hunger_fetch_tired");
    public static final ResourceLocation НАЙДИ_ПОД_ЗЕМЛЁЙ = McFriend.id("hunger_fetch_underground");
    public static final ResourceLocation НАЙДИ_ДЕРЖИ = McFriend.id("hunger_fetch_give");
    public static final ResourceLocation НАЙДИ_НИЧЕГО = McFriend.id("hunger_fetch_none");
    public static final ResourceLocation НАЙДИ_СЪЕЛ = McFriend.id("hunger_fetch_eat_own");
    public static final ResourceLocation НАЙДИ_НАШЁЛ_ТЕБЯ = McFriend.id("hunger_fetch_found_you");
    public static final ResourceLocation НАЙДИ_ПОЛНЫЙ = McFriend.id("hunger_fetch_full");
    public static final ResourceLocation НАЙДИ_ЗЛЮСЬ_УДАРЫ = McFriend.id("hunger_fetch_refuse_hit");
    public static final ResourceLocation НАЙДИ_ЗЛЮСЬ_СТЕНА = McFriend.id("hunger_fetch_refuse_wall");
    public static final ResourceLocation НАЙДИ_ЗЛЮСЬ_ДОБЫЧА = McFriend.id("hunger_fetch_refuse_loot");
    public static final ResourceLocation НАЙДИ_ЗЛЮСЬ_ВОДА = McFriend.id("hunger_fetch_refuse_push");
    public static final ResourceLocation НАЙДИ_ЗА_МНОЙ_ДЕРЖИ = McFriend.id("hunger_fetch_follow_give");
    public static final ResourceLocation НАЙДИ_ЗА_МНОЙ_ПУСТО = McFriend.id("hunger_fetch_follow_empty");
    public static final ResourceLocation ЕДА_БУРЧИТ = McFriend.id("hunger_follow_grumble");
    public static final ResourceLocation ЕДА_ТЫ_ЕШЬ = McFriend.id("hunger_you_eat");
    public static final ResourceLocation ЕДА_ЖДАЛ = McFriend.id("hunger_long_waited");
    public static final ResourceLocation ЕДА_ЖИТЕЛЬ = McFriend.id("hunger_village_house");
    public static final ResourceLocation ЕДА_ЗОЛОТО = McFriend.id("hunger_golden_given");
    public static final ResourceLocation ЕДА_ЗОЛОТО_СЪЕЛ = McFriend.id("hunger_golden_eaten");
    public static final ResourceLocation ЕДА_БЕЗ_ПРОСЬБЫ = McFriend.id("hunger_unasked_thanks");
    public static final ResourceLocation ЕДА_БЕЗ_ПРОСЬБЫ_МНОГО = McFriend.id("hunger_unasked_plenty");
    public static final ResourceLocation ЕДА_ЗОЛОТО_ВМЕСТО = McFriend.id("hunger_golden_instead");
    public static final Set<ResourceLocation> НАЙДИ = Set.of(НАЙДИ_ИДУ, НАЙДИ_ДОЖДЬ, НАЙДИ_УСТАЛ, НАЙДИ_ПОД_ЗЕМЛЁЙ, НАЙДИ_ЗЛЮСЬ_УДАРЫ, НАЙДИ_ЗЛЮСЬ_СТЕНА, НАЙДИ_ЗЛЮСЬ_ДОБЫЧА, НАЙДИ_ЗЛЮСЬ_ВОДА, НАЙДИ_ЗЛЮСЬ_ПЕЧКА, НАЙДИ_ЗА_МНОЙ_ДЕРЖИ, НАЙДИ_ЗА_МНОЙ_ПУСТО);
    public static final Set<ResourceLocation> ЕДА = Set.of(ЕДА_ПРОСИТ, ЕДА_НАПОМНИТЬ, ЕДА_СПАСИБО, ЕДА_НЕ_ЕДА, ЕДА_НУ_ЛАДНО, ЕДА_СХОЖУ, ЕДА_ПОЕЛ, ЕДА_МОЁ, ЕДА_МОЁ_СПАСИБО, ЕДА_МОЁ_НЕТ);
    private static final List<ResourceLocation> НЕ_ЗВЕРИ = List.of(МЫСЛЬ, ЖЕЛЕЗО_ДАЙ, ЖЕЛЕЗО_СПАСИБО, ЖЕЛЕЗО_БЕЗ_ПРОСЬБЫ, ПЕЧКА_ГДЕ, ПЕЧКА_ПОКАЖУ, ПЕЧКА_ГДЕ_ХОЧЕШЬ, ПЕЧКА_ПОСТАВИЛ, ПЕЧКА_КАМЕНЬ_ДАЙ, ПЕЧКА_КАМЕНЬ_СПАСИБО, ПЕЧКА_КАМЕНЬ_МАЛО, ПЕЧКА_ЖДЁТ, ПЕЧКА_ВЕРНИ_СЛИТКИ, ПЕЧКА_ВЕРНИ_РУДУ, ПЕЧКА_ВЕРНИ_ТОПЛИВО, ПЕЧКА_ТОПЛИВО, ПЕЧКА_ВЕРНУЛ, ПЕЧКА_ЗЛЮСЬ, ПЕЧКА_ДРОВА_ЗЛЮСЬ, НАЙДИ_ЗЛЮСЬ_ПЕЧКА, ПЕЧКА_СЛОМАЛ, ШАХТА_ОСТАВИЛ_СЕБЕ, ЖЕЛЕЗО_СДЕЛАЛ, ДРОВА_ТЫ_ЗАБРАЛ, ЗАМУРОВАН_УКРЫТИЕ, ЗАМУРОВАН_ПРЕДУПРЕЖДАЮ, ЗАМУРОВАН_УХОЖУ, ВОДА_СТОЛКНУЛ, ВОДА_ЗЛЮСЬ, ВОДА_ДРОВА_ЗЛЮСЬ, ЦЕННОЕ, НАЙДИ_ЗЛЮСЬ_ВОДА, НАЙДИ_ЗА_МНОЙ_ДЕРЖИ, НАЙДИ_ЗА_МНОЙ_ПУСТО, СОЛНЦЕ, ЛУНА, УСТАВИЛСЯ, ВЗРЫВ, МОЛНИЯ, СПРЯТАЛСЯ, КРОВАТЬ, ФИТИЛЬ, ПОСЛЕ_ФИТИЛЯ, ПЕРЕД_ВОДОЙ, ПЛЮХ, ВЫЛЕЗ, ДОМ_НАЧАЛ, ДОМ_ПОЧТИ, ДОМ_СТАЛ, ДОЖДЬ_НАЧАЛСЯ, ДОЖДЬ_БЕЖИТ, ДОЖДЬ_УКРЫЛСЯ, ДОЖДЬ_ДОМА, ДОЖДЬ_НЕГДЕ, ДОЖДЬ_ЖДЁТ, ДОЖДЬ_КОНЧИЛСЯ, СНЕГ, СПОКОЙНОЙ_НОЧИ, ЖИТЕЛЬ_В_КРОВАТИ, ЖИТЕЛЬ_В_ЧУЖОЙ, ВСТАЛ_ЗА_ТОБОЙ, УСТАЛ, ЖДУ_НОЧИ, БЕЗ_СИЛ, НЕ_ПОЙДУ, ОЧНУЛСЯ, РАЗБУДИЛ, СПЛЮ_ДНЁМ, НЕТ_КРОВАТИ, НЕТ_ДОМА, СПАТЬ_ПОД_ДОЖДЁМ, УДАРИЛИ_СОННОГО, В_ВОДЕ_БЕЗ_СИЛ, КРОВАТЬ_СЛОМАЛИ, МОКНУ, МОКНУ_БЕЗ_СИЛ, ГРОЗА_ДНЁМ, ПАДАЮ, КРОВАТЬ_ЗАНЯЛ, УСТУПИЛ, ИДУ_ЗА_ТОБОЙ, ЗА_МНОЙ_ХВАТИТ, ШАХТА_НЕ_ПОЛЕЗУ, ШАХТА_ДОМОЙ, ШАХТА_ВЫШЕЛ, УСТАЛ_ЗА_ТОБОЙ, ДАЛ_СДАЧИ, ЗЛЮСЬ, ЗАМУРОВАН_ЗЛЮСЬ, ЗАМУРОВАН_ДРОВА_ЗЛЮСЬ, ДОБЫЧА_ЗЛЮСЬ, ДОБЫЧА_ДРОВА_ЗЛЮСЬ, ЕДА_ОТДАЁТ_СВОЮ, ЕДА_ОХОТА, ЕДА_ДОБЫЛ, ЕДА_СЫРОЕ, ЕДА_ЛЕНЬ, ЕДА_ОХОТА_НЕ_ВЫШЛА, ЕДА_ЗВЕРЬ_В_ВОДЕ, ЕДА_МЯСО_В_ВОДЕ, ЕДА_НЕ_ДОСТАТЬ_КОРОВУ, ЕДА_НЕ_ДОСТАТЬ_СВИНЬЮ, ЕДА_НЕ_ДОСТАТЬ_ОВЦУ, ЕДА_НЕ_ДОСТАТЬ_КУРИЦУ, ЕДА_ЗАМЕТИЛ, ЕДА_ОБОШЁЛ, ЕДА_ДОМОЙ, ЕДА_ПРИШЁЛ, ЕДА_УБЕЖАЛ, НАЙДИ_ИДУ, НАЙДИ_ДОЖДЬ, НАЙДИ_УСТАЛ, НАЙДИ_ПОД_ЗЕМЛЁЙ, НАЙДИ_ДЕРЖИ, НАЙДИ_НИЧЕГО, НАЙДИ_СЪЕЛ, НАЙДИ_НАШЁЛ_ТЕБЯ, НАЙДИ_ПОЛНЫЙ, НАЙДИ_ЗЛЮСЬ_УДАРЫ, НАЙДИ_ЗЛЮСЬ_СТЕНА, НАЙДИ_ЗЛЮСЬ_ДОБЫЧА, ЕДА_БУРЧИТ, ЕДА_ТЫ_ЕШЬ, ЕДА_ЖДАЛ, ЕДА_ЖИТЕЛЬ, ЕДА_ЗОЛОТО, ЕДА_ЗОЛОТО_СЪЕЛ, ЕДА_БЕЗ_ПРОСЬБЫ, ЕДА_БЕЗ_ПРОСЬБЫ_МНОГО, ЕДА_ЗОЛОТО_ВМЕСТО, НЕ_ДОГНАЛ, ОТСТАЛ, НОВАЯ_КРОВАТЬ, КРОВАТЬ_СМЕНИЛАСЬ_В_ПУТИ, КРОВАТЬ_УЖЕ_НЕ_МОЯ, КРОВАТЬ_НЕ_ПРОЙТИ, ИДУ_СПАТЬ, УТРО, НЕ_ВЫСПАЛСЯ, ПРОМОК_ВО_СНЕ, ДВОЙНАЯ, НЕСУ_КРОВАТЬ, НЕСУ_А_ТЫ_ЗОВЁШЬ, ДРОВА_ИДУ, ДРОВА_НЕТ_ТОПОРА, ДРОВА_ВЗЯЛ_ТОПОР, ДРОВА_СПАСИБО_А_ТОПОР, ДРОВА_РУКАМИ, ДРОВА_ДРУГАЯ_ПОРОДА, ДРОВА_МОЖНО_ТВОЁ, ДРОВА_МОЖНО, ДРОВА_НЕЛЬЗЯ, ДРОВА_ДЕРЖИ, ДРОВА_ЯБЛОКО, ДРОВА_В_СУНДУКЕ, ДРОВА_ИЗ_СУНДУКА, ДРОВА_ПРИ_ВСТРЕЧЕ, ДРОВА_ИЩУ_ДАЛЬШЕ, ДРОВА_НЕ_НАШЁЛ, ДРОВА_ТОПОР_СЛОМАЛСЯ, ДРОВА_БЕЗ_СИЛ, ДРОВА_УСТАЛ, ДРОВА_ВЫСПАЛСЯ, ДРОВА_ДОЖДЬ, ДРОВА_ДОЖДЬ_ПОШЁЛ, ДРОВА_ПРЯЧУСЬ, ДРОВА_УКРЫТИЕ_ДЕРЖИ, ДРОВА_ДОЖДЬ_ДЕРЖИ, ДРОВА_НОЧЬЮ, ДРОВА_ПОМОГУ, ДРОВА_БЕРУСЬ_РЯДОМ, ДРОВА_ПОМОГ_ДЕРЖИ, ДРОВА_ЗЛЮСЬ, ДРОВА_НЕ_ПОДНЯЛ, ДРОВА_УЖЕ, ДРОВА_ДОРУБЛЮ, ДРОВА_ХВАТИТ, ДРОВА_УЖЕ_ПОМОГАЮ, ДРОВА_ОТДАМ_СНОВА, ДРОВА_БРОСАЮ_СНИЗУ, ДРОВА_БРОСАЮ_ОТСЮДА, ДРОВА_СПУСКАЙСЯ, ДРОВА_МЕСТО_ЕСТЬ, ДРОВА_ЕЩЁ_А_В_СУНДУКЕ, ДРОВА_БОЛЬШЕ_НЕТ, ДРОВА_НЕ_УМЕЮ, ДРОВА_ПОДОЖДУ, ДРОВА_ДЕРЕВЬЕВ_НЕТ, ДРОВА_ДАЛЕКО, ДРОВА_ТЫ_УБЕЖАЛ, ДРОВА_ТЫ_УШЁЛ, ДРОВА_НЕ_УСПЕЛ, ЗАМУРОВАН_ЗАЧЕМ, ЗАМУРОВАН_ЛОМАЮ, БОЙ_ЗАМЕТИЛ, БОЙ_К_ТЕБЕ, БОЙ_ЗА_СПИНОЙ, БОЙ_ДОМОЙ, БОЙ_СПАССЯ, БОЙ_СЗАДИ, БОЙ_ДЕРЖИСЬ, БОЙ_РАНЕН, БОЙ_НА_СТОЛБЕ, БОЙ_В_ДОМЕ, БОЙ_НОРА, БОЙ_КРИПЕР, БОЙ_НЕ_ЛЕЧЬ, БОЙ_ОПАСНО, БОЙ_ПРОВОДИ, БОЙ_НЕ_ПРОВОДИЛ, БОЙ_ПОШЛИ, БОЙ_ДОШЛИ, БОЙ_СТРЕЛЯЕТ, БОЙ_НЕ_ТУДА, БОЙ_ПО_ДОРОГЕ, БОЙ_УТРО, БОЙ_С_ТОБОЙ, БОЙ_ПРОВОДИ_СНОВА, БОЙ_БРОСИЛ, БОЙ_ДЕРУСЬ, БОЙ_ПОМОГАЮ, БОЙ_ПОБЕДИЛ, БОЙ_БРОСАЮ, БОЙ_ИЗВИНИ, БОЙ_ВЗЯЛ, БОЙ_НЕ_УМЕЮ, БОЙ_ДАЙ, БОЙ_КУЛАКАМИ, БОЙ_СЛОМАЛОСЬ, БОЙ_С_ТОБОЙ_СНОВА, БОЙ_ДАЛЬШЕ_САМ, БОЙ_ИЗ_НОРЫ_ДОМОЙ, БОЙ_Я_ТУТ, БОЙ_ОН_ТУТ, БОЙ_НЕ_УХОДИ, БОЙ_ВЫЛЕЗ, БОЙ_КОРОБКА, БОЙ_ДРУГОЕ, БОЙ_СТРЕЛ_НЕТ, БОЙ_МИМО, БОЙ_В_ЩИТ, БОЙ_КРИПЕР_ОТСКОК, БОЙ_КРИПЕР_ЦЕЛ, БОЙ_КРИПЕР_ЗАДЕЛО, БОЙ_КРИПЕР_ЩИТ, ЛОПАТА_НЕ_УМЕЮ, РЫБА_В_ДЕЛЕ, БЛОКИ_ИДУ, БЛОКИ_РЯДОМ, БЛОКИ_СПАСИБО, БЛОКИ_ПЕРЕЕХАЛ, БЛОКИ_УБЕЖАЛ, БЛОКИ_МНОГО, БЛОКИ_ДАЙ, САЖЕНЦЫ_ИДУ, РОЩА_ИДУ, САЖЕНЦЫ_СПАСИБО, САЖЕНЦЫ_МНОГО, ИНСТР_САМ_ТОПОР, ИНСТР_ТОПОР_В_ЛЕСУ, ИНСТР_СПАСИБО, ИНСТР_ДЕРЕВА_НЕТ, ИНСТР_СДЕЛАЛ, ИНСТР_ИДУ, ВЕРСТАК_ГДЕ, ВЕРСТАК_ПОКАЖУ, ВЕРСТАК_ГДЕ_ХОЧЕШЬ, ВЕРСТАК_ПОСТАВИЛ, КАМЕНЬ_ИДУ, КАМЕНЬ_РЯДОМ, КАМЕНЬ_УБЕЖАЛ, КАМЕНЬ_ДАЙ, КАМЕНЬ_СПАСИБО, КАМЕНЬ_КИРКА_ТУТ, КАМЕНЬ_СДЕЛАЛ, ШАХТА_ВСКРЫЛ, ШАХТА_ЗАМЕТИЛ, ШАХТА_СЛЫШУ_БОЮСЬ, ШАХТА_СЛЫШУ_НЕ_БОЮСЬ, ШАХТА_ОТДАЮ, ШАХТА_ПРИМЕТА, ШАХТА_ПЫШНАЯ, ШАХТА_ЯГОДЫ_ЧТО, ШАХТА_ЯГОДЫ_СЪЕЛ, ШАХТА_КАРСТОВАЯ, ШАХТА_ВСПОМНИЛ, ШАХТА_ПРОСИТСЯ, ШАХТА_ПОШЛИ, ШАХТА_НЕ_ВЗЯЛ, ШАХТА_ДНЁМ_ПРОСИТСЯ, ШАХТА_ДНЁМ_ПОШЛИ, ШАХТА_ДНЁМ_НЕТ, БОЙ_ПРОСИТСЯ_НОЧЬЮ, БОЙ_ХОТЕЛ_ДРАТЬСЯ, ДОЛГИЙ_ПУТЬ, ДОЛГИЙ_БЕГ, ШАХТА_ЗАБРОШЕННАЯ, ШАХТА_ТЕЛЕЖКА, ШАХТА_ПАУТИНА, ШАХТА_РЕЛЬСЫ, ШАХТА_СПАВНЕР_ПАУКОВ, ШАХТА_ТЕМНИЦА, ШАХТА_СПАВНЕР, ШАХТА_СПАВНЕР_СЛОМАН, ШАХТА_ФАКЕЛ, ШАХТА_КРЕПОСТЬ, ШАХТА_БИБЛИОТЕКА, ШАХТА_РАМКА, ШАХТА_ЧЕШУЙНИЦА, ШАХТА_ПОРТАЛ_КРАЙ, ШАХТА_ГОРОД, ШАХТА_КРИКУН, ШАХТА_ВАРДЕН, ШАХТА_ЗАЛЫ, ШАХТА_ИСПЫТАНИЕ, ШАХТА_БРИЗ, ШАХТА_ХРАНИЛИЩЕ, ШАХТА_РАЗРУШЕННЫЙ_ПОРТАЛ, ШАХТА_ПОРТАЛ_АД, ШАХТА_ТЬМА, ШАХТА_ЖЕОДА, ШАХТА_ЖЕОДА_ИГРАЕТ, ШАХТА_КОСТИ, ШАХТА_КАНЬОН, ШАХТА_КАНЬОН_ЛАВА, ШАХТА_ОГРОМНАЯ, ШАХТА_СЛИЗЕНЬ, ШАХТА_ВЕРНУЛСЯ, ШАХТА_ДРАКОН, ИНВ_ДОМОЙ, ИНВ_ЗАБИТ, ИНВ_ВЫКИНУЛ, ИНВ_ДОГОНЮ, ДОМОЙ_ИДУ, ДОМОЙ_ЗЛОЙ, ДОМОЙ_БЕЗ_СИЛ, ПЕРВАЯ_ФРАЗА, ГОРИТ, ШАХТА_ПЕРВОЕ_ЖЕЛЕЗО, ШАХТА_ПЕРВЫЙ_ЛАЗУРИТ, ШАХТА_ПЕРВОЕ_ЗОЛОТО, ШАХТА_ПЕРВАЯ_КРАСНАЯ, ШАХТА_ПЕРВЫЙ_АЛМАЗ, ШАХТА_ПЕРВЫЙ_ИЗУМРУД, ШАХТА_НАУЧИЛСЯ, ШАХТА_ПЕРВЫЙ_УГОЛЬ, ШАХТА_ОТДАЛ_РУДУ, САМ_В_ШАХТУ_ИДУ, САМ_В_ШАХТУ_ПОСЛЕ_ДОЖДЯ, САМ_В_ШАХТУ_ТЫ_ПРИШЁЛ, САМ_В_ШАХТУ_Я_С_ТОБОЙ, ШАХТА_КИРКА_ТРЕЩИТ, ШАХТА_КИРКА_ХОЗЯЙКИ_ВСЁ, ШАХТА_ДАЙ_КИРКУ, ШАХТА_КИРКА_ВСЁ, ШАХТА_НЕ_ВЗЯТЬ, ШАХТА_ЛАВА_ЗА, ШАХТА_ЛАВА_У, ШАХТА_УСТАЛ, ШАХТА_БЕЗ_СИЛ, СОН_НЕТ_ВТОРОЙ, СОН_ТЫ_ПОСТАВИЛ, СОН_ОДИН_ДАЛЕКО, СОН_ТЫ_НЕДАЛЕКО, СОН_ТЫ_ТУТ);
    private static final Map<ResourceLocation, Integer> ПРИОРИТЕТ = new LinkedHashMap<ResourceLocation, Integer>();
    private static final double РЯДОМ = 16.0;
    private static final Pattern МЕТКА = Pattern.compile("\\[([^\\]]+)\\]");
    private static final Pattern ХВОСТ = Pattern.compile("\\s*\\[([^\\]]+)\\]\\s*$");
    private static final Map<ResourceLocation, List<Реплика>> ПРО = new LinkedHashMap<ResourceLocation, List<Реплика>>();
    private static final Map<ResourceLocation, String> ЗОВУТ = new LinkedHashMap<ResourceLocation, String>();
    private static int отложено;
    private static final String ПАПКА = "assets/mcfriend/lines/";
    private static final Pattern С_НОМЕРОМ;
    private static final Pattern ПРИОРИТЕТ_СТРОКА;
    private static final Pattern ВЗГЛЯД_СТРОКА;
    private static final Pattern ГОЛОС_СТРОКА;
    private static final String ПОТОМ = ", потом ";
    private static final Map<String, Integer> ВЗГЛЯДЫ;
    static final double ТЕБЕ_СЛЫШНО = 16.0;
    private static final Map<ResourceLocation, Integer> ВЗГЛЯД;
    private static final Map<ResourceLocation, String> ГОЛОС;
    private static final Map<ResourceLocation, String> ГОЛОС_СНАЧАЛА;
    private static final Map<ResourceLocation, ResourceLocation> ГРУППА;
    private static final Pattern ГРУППА_СТРОКА;
    private static final Set<ResourceLocation> БОИТСЯ;
    private static final Set<ResourceLocation> ВЕНОЙ;
    private static final Map<ResourceLocation, Double> ИЗДАЛЕКА;
    private static final Pattern ИЗДАЛЕКА_СТРОКА;
    private static final double ИЗДАЛЕКА_ОБЫЧНО = 16.0;
    private static final double ВЫСОКО;

    private Lines() {
    }

    private static Set<String> обстановка() {
        LinkedHashSet<String> все = new LinkedHashSet<String>(List.of("близко", "рядом", "видел", "у реки", "есть кровать", "нет кровати", "есть укрытие", "под крышей", "не под крышей", "нарочно", "случайно", "сухой", "ты под дождём", "не дома", "есть печка", "печка горит", "под деревом", "не под деревом", "мокрый", "энергия 0-3", "энергия 3-5", "энергия 5-7", "энергия 7-9", "энергия 9-10", БОДРЫЙ, УСТАВШИЙ, БЕЗ_СИЛ_МЕТКА, ЛЁГ_С_ТОБОЙ, В_ОБМОРОКЕ, ДОМ_ДАЛЕКО, СВОЯ, ТВОЯ, НИЧЬЯ, КОЛЕСОМ, САМ, КРОВАТИ_НЕТ));
        все.addAll(Enemies.ГРУППЫ);
        все.addAll(Enemies.ПРИМЕТЫ);
        все.addAll(List.of("ясно", "у дома", "на меня"));
        все.addAll(List.of("один злой", "много злых"));
        все.addAll(List.of("неуверенный", "нейтральный", "уверенный", "кулаки", "много", "разные", "ранен", "ещё", "вместе", "меч", "броня", "лук", "стрелы", "щит", "умеет алмазный", "деревянный", "каменный", "железный", "золотой", "алмазный", "незеритовый", "кожаная", "кольчужная", "железная", "золотая", "алмазная", "незеритовая", "в воде", "на суше", "в деревне"));
        все.addAll(List.of("деревянная", "каменная"));
        все.add("ты пришёл");
        все.add("под");
        все.addAll(List.of("первый такой", "раз 1", "раз 2", "раз 3"));
        все.addAll(List.of("охота", "выше", "ниже", "за преградой", "сырое", "ел сам"));
        все.addAll(List.of("уголь", "железо", "золото", "красная пыль", "лазурит", "алмаз", "изумруд", "в темноте", "кто-то", "за стеной", "лава сверху", "лава звук", "гравий", "вода сверху", "пышная", "карстовая", "летучая мышь", "спрут", "аксолотль", "общее", "снова", "засвечусь"));
        все.add("туда");
        все.addAll(List.of("зачарованное яблоко", "незерит", "тотем", "элитры", "свой в деревне"));
        все.addAll(List.of("дом", "первый взгляд", "зазвенел"));
        все.addAll(List.of("роща есть", "рощи нет"));
        все.add(ЖЕЛЕЗА_НЕТ);
        все.addAll(Structures.метки());
        for (HomeGuess.Ступень ступень : HomeGuess.Ступень.values()) {
            все.add(ступень.слово);
        }
        for (Enum enum_ : HomeEvents.Как.values()) {
            все.add(((HomeEvents.Как)enum_).слово);
        }
        return Collections.unmodifiableSet(все);
    }

    public static String меткаЭнергии(double сил) {
        return сил < 3.0 ? ЭНЕРГИЯ_МЕТКИ.get(0) : (сил < 5.0 ? ЭНЕРГИЯ_МЕТКИ.get(1) : (сил < 7.0 ? ЭНЕРГИЯ_МЕТКИ.get(2) : (сил < 9.0 ? ЭНЕРГИЯ_МЕТКИ.get(3) : ЭНЕРГИЯ_МЕТКИ.get(4))));
    }

    public static ResourceLocation подарок(String род, String место) {
        return McFriend.id("gift_" + род + "_" + место);
    }

    private static Set<ResourceLocation> подарки() {
        LinkedHashSet<ResourceLocation> все = new LinkedHashSet<ResourceLocation>();
        for (String род : List.of("pickaxe", "axe", "shovel", "hoe")) {
            for (String место : List.of("thanks", "spare", "third", "better_spare", "better_main")) {
                все.add(Lines.подарок(род, место));
            }
        }
        все.add(Lines.подарок("axe", "too_good"));
        все.add(Lines.подарок("hoe", "too_good"));
        все.add(Lines.подарок("pickaxe", "too_good"));
        все.addAll(List.of(ПОДАРОК_УДОЧКА, ПОДАРОК_ЗАНЯТ, ПОДАРОК_ПОЧТИ, ПОДАРОК_НЕКУДА, ПОДАРОК_МНОГО));
        return Collections.unmodifiableSet(все);
    }

    private static Set<ResourceLocation> вместе(Set<ResourceLocation> было, ResourceLocation ... ещё) {
        HashSet<ResourceLocation> все = new HashSet<ResourceLocation>(было);
        Collections.addAll(все, ещё);
        return Set.copyOf(все);
    }

    public static ResourceLocation цветок(String имя) {
        return McFriend.id("flower_" + имя);
    }

    private static Set<ResourceLocation> цветы() {
        LinkedHashSet<ResourceLocation> все = new LinkedHashSet<ResourceLocation>();
        for (String имя : ЦВЕТЫ_ОБЫЧНЫЕ) {
            все.add(Lines.цветок(имя));
        }
        for (String имя : ЦВЕТЫ_ОСОБЫЕ) {
            все.add(Lines.цветок(имя));
        }
        все.add(ЦВЕТЫ_РАЗНЫЕ);
        return Collections.unmodifiableSet(все);
    }

    public static boolean дождь(ResourceLocation вид) {
        return ДОЖДЬ_НАЧАЛСЯ.equals((Object)вид) || ДОЖДЬ_БЕЖИТ.equals((Object)вид) || ДОЖДЬ_УКРЫЛСЯ.equals((Object)вид) || ДОЖДЬ_ДОМА.equals((Object)вид) || ДОЖДЬ_НЕГДЕ.equals((Object)вид) || ДОЖДЬ_ЖДЁТ.equals((Object)вид) || ДОЖДЬ_КОНЧИЛСЯ.equals((Object)вид) || СНЕГ.equals((Object)вид);
    }

    public static boolean грохот(ResourceLocation вид) {
        return ВЗРЫВ.equals((Object)вид) || МОЛНИЯ.equals((Object)вид) || СПРЯТАЛСЯ.equals((Object)вид) || КРОВАТЬ.equals((Object)вид) || ФИТИЛЬ.equals((Object)вид) || ПОСЛЕ_ФИТИЛЯ.equals((Object)вид);
    }

    public static boolean вода(ResourceLocation вид) {
        return ПЕРЕД_ВОДОЙ.equals((Object)вид) || ПЛЮХ.equals((Object)вид) || ВЫЛЕЗ.equals((Object)вид);
    }

    private static Integer взгляд(String слово) {
        Integer встроенное = ВЗГЛЯДЫ.get(слово);
        return встроенное != null ? встроенное : Trick.свой(слово);
    }

    private static boolean тыРядом(Entity кто) {
        return кто.level().getNearestPlayer(кто.getX(), кто.getY(), кто.getZ(), 16.0, ты -> !ты.isSpectator() && ты.isAlive()) != null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static List<String> прочитать(String имя) {
        String файл = ПАПКА + имя + ".md";
        try (InputStream in = Lines.class.getClassLoader().getResourceAsStream(файл);){
            if (in == null) {
                List<String> list2 = null;
                return list2;
            }
            List<String> list = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8)).lines().toList();
            return list;
        }
        catch (Exception беда) {
            McFriend.LOGGER.warn("Реплики: {} не прочитался — {}", (Object)файл, (Object)беда.toString());
            return null;
        }
    }

    private static String группа(List<String> строки) {
        for (String строка : строки) {
            Matcher м = ГРУППА_СТРОКА.matcher(строка.trim().toLowerCase(Locale.ROOT));
            if (!м.matches()) continue;
            return м.group(1);
        }
        return null;
    }

    public static void load() {
        List<String> строки;
        ПРО.clear();
        ЗОВУТ.clear();
        ПРИОРИТЕТ.clear();
        ВЗГЛЯД.clear();
        ГОЛОС.clear();
        ГОЛОС_СНАЧАЛА.clear();
        БОИТСЯ.clear();
        ВЕНОЙ.clear();
        ИЗДАЛЕКА.clear();
        отложено = 0;
        ГРУППА.clear();
        for (ResourceLocation вид : BuiltInRegistries.ENTITY_TYPE.keySet()) {
            строки = Lines.прочитать((String)("minecraft".equals(вид.getNamespace()) ? вид.getPath() : вид.getNamespace() + "_" + вид.getPath()));
            if (строки == null) continue;
            String группа = Lines.группа(строки);
            if (группа != null) {
                ГРУППА.put(вид, McFriend.id(группа));
                continue;
            }
            Lines.разобрать(вид, строки);
        }
        for (ResourceLocation группа : new LinkedHashSet<ResourceLocation>(ГРУППА.values())) {
            строки = Lines.прочитать(группа.getPath());
            if (строки == null) {
                McFriend.LOGGER.warn("Реплики: группы «{}» нет — файла {}{}.md не нашлось", группа.getPath(), ПАПКА, группа.getPath());
                continue;
            }
            Lines.разобрать(группа, строки);
        }
        for (ResourceLocation что : НЕ_ЗВЕРИ) {
            строки = Lines.прочитать(что.getPath());
            if (строки == null) continue;
            Lines.разобрать(что, строки);
        }
        for (ResourceLocation что : ЦВЕТЫ) {
            строки = Lines.прочитать(что.getPath());
            if (строки == null) continue;
            Lines.разобрать(что, строки);
        }
        for (ResourceLocation что : ЕДА) {
            строки = Lines.прочитать(что.getPath());
            if (строки == null) continue;
            Lines.разобрать(что, строки);
        }
        for (ResourceLocation что : ПОДАРКИ) {
            строки = Lines.прочитать(что.getPath());
            if (строки != null) {
                Lines.разобрать(что, строки);
                continue;
            }
            McFriend.LOGGER.warn("Реплики: нет файла {}{}.md (инструменты, список беты п. 22)", (Object)ПАПКА, (Object)что.getPath());
        }
        int всего = ПРО.values().stream().mapToInt(List::size).sum();
        McFriend.LOGGER.info("Реплики: {} зверей, {} фраз; ещё {} ждут условий и пока молчат", ПРО.size(), всего, отложено);
    }

    private static void разобрать(ResourceLocation вид, List<String> строки) {
        ЗОВУТ.put(вид, вид.getPath());
        ПРИОРИТЕТ.put(вид, 1);
        for (String сырая : строки) {
            String строка = сырая.trim();
            if (строка.startsWith("# ")) {
                ЗОВУТ.put(вид, строка.substring(2).trim());
                continue;
            }
            if ("боится".equals(строка.toLowerCase(Locale.ROOT))) {
                БОИТСЯ.add(вид);
                continue;
            }
            if ("значок вена".equals(строка.toLowerCase(Locale.ROOT))) {
                ВЕНОЙ.add(вид);
                continue;
            }
            Matcher издалека = ИЗДАЛЕКА_СТРОКА.matcher(строка.toLowerCase(Locale.ROOT));
            if (издалека.matches()) {
                ИЗДАЛЕКА.put(вид, издалека.group(1) == null ? 16.0 : Double.parseDouble(издалека.group(1)));
                continue;
            }
            Matcher приоритет = ПРИОРИТЕТ_СТРОКА.matcher(строка.toLowerCase(Locale.ROOT));
            if (приоритет.matches()) {
                ПРИОРИТЕТ.put(вид, Integer.parseInt(приоритет.group(1)));
                continue;
            }
            Matcher взгляд = ВЗГЛЯД_СТРОКА.matcher(строка.toLowerCase(Locale.ROOT));
            if (взгляд.matches()) {
                Integer какой = Lines.взгляд(взгляд.group(1).trim());
                if (какой != null) {
                    ВЗГЛЯД.put(вид, какой);
                    continue;
                }
                McFriend.LOGGER.warn("Реплики: у «{}» взгляд «{}» мод не знает — знает {}", вид, взгляд.group(1).trim(), ВЗГЛЯДЫ.keySet());
                continue;
            }
            Matcher голос = ГОЛОС_СТРОКА.matcher(строка.toLowerCase(Locale.ROOT));
            if (голос.matches()) {
                String какой = голос.group(1).trim();
                String сначала = null;
                int потом = какой.indexOf(ПОТОМ);
                if (потом >= 0) {
                    сначала = какой.substring(0, потом).trim();
                    какой = какой.substring(потом + ПОТОМ.length()).trim();
                }
                if (Sounds.знаю(какой) && (сначала == null || Sounds.знаю(сначала))) {
                    ГОЛОС.put(вид, какой);
                    if (сначала == null) continue;
                    ГОЛОС_СНАЧАЛА.put(вид, сначала);
                    continue;
                }
                McFriend.LOGGER.warn("Реплики: у «{}» голос «{}» мод не знает", (Object)вид, (Object)голос.group(1).trim());
                continue;
            }
            Matcher номер = С_НОМЕРОМ.matcher(строка);
            if (!номер.matches()) continue;
            String текст = номер.group(1).trim();
            if (текст.contains("(")) {
                ++отложено;
                continue;
            }
            Реплика реплика = Lines.реплика(текст);
            if (реплика == null) {
                ++отложено;
                continue;
            }
            if (реплика.текст().isEmpty()) continue;
            ПРО.computeIfAbsent(вид, любой -> new ArrayList()).add(реплика);
        }
    }

    private static Реплика реплика(String строка) {
        ArrayList<String> условия = new ArrayList<String>();
        ArrayList<Часть> части = new ArrayList<Часть>();
        Integer взгляд = null;
        String голос = null;
        int пауза = 0;
        boolean моргнуть = false;
        Integer взглядВсей = null;
        String голосВсей = null;
        String тело = строка.trim();
        ArrayList<String> хвост = new ArrayList<String>();
        Matcher конец = ХВОСТ.matcher(тело);
        while (конец.find()) {
            хвост.add(0, конец.group(1));
            тело = тело.substring(0, конец.start()).trim();
            конец = ХВОСТ.matcher(тело);
        }
        boolean мурчитВКонце = false;
        for (String сырая : хвост) {
            if (МУРЧИТ.equals(сырая.trim().toLowerCase(Locale.ROOT))) {
                мурчитВКонце = true;
                continue;
            }
            Что что = Lines.разобрать(сырая, строка);
            if (что == null) {
                return null;
            }
            взглядВсей = что.взгляд() != null ? что.взгляд() : взглядВсей;
            String string = голосВсей = что.голос() != null ? что.голос() : голосВсей;
            if (что.условие() == null) continue;
            условия.add(что.условие());
        }
        for (String сырой : Bubble.нарезать(тело)) {
            Matcher м = МЕТКА.matcher(сырой);
            while (м.find()) {
                Matcher какПауза = ПАУЗА.matcher(м.group(1).trim().toLowerCase(Locale.ROOT));
                if (какПауза.matches()) {
                    пауза = Math.round(Float.parseFloat(какПауза.group(1).replace(',', '.')) * 20.0f);
                    continue;
                }
                if (МОРГНУТЬ.equals(м.group(1).trim().toLowerCase(Locale.ROOT))) {
                    моргнуть = true;
                    continue;
                }
                if (МУРЧИТ.equals(м.group(1).trim().toLowerCase(Locale.ROOT))) {
                    части.add(new Часть("", взгляд, МУРЧИТ, пауза, моргнуть));
                    пауза = 0;
                    моргнуть = false;
                    continue;
                }
                Что что = Lines.разобрать(м.group(1), строка);
                if (что == null) {
                    return null;
                }
                взгляд = что.взгляд() != null ? что.взгляд() : взгляд;
                String string = голос = что.голос() != null ? что.голос() : голос;
                if (что.условие() == null) continue;
                условия.add(что.условие());
            }
            String текст = МЕТКА.matcher(сырой).replaceAll("").trim();
            if (текст.isEmpty()) continue;
            части.add(new Часть(текст, взгляд, голос, пауза, моргнуть));
            пауза = 0;
            моргнуть = false;
        }
        if (мурчитВКонце) {
            части.add(new Часть("", взгляд, МУРЧИТ, пауза, моргнуть));
        }
        if (взглядВсей != null || голосВсей != null) {
            for (int i = 0; i < части.size(); ++i) {
                Часть ч = (Часть)части.get(i);
                части.set(i, new Часть(ч.текст(), ч.взгляд() != null ? ч.взгляд() : взглядВсей, ч.голос() != null ? ч.голос() : голосВсей, ч.пауза(), ч.моргнуть()));
            }
        }
        StringBuilder текст = new StringBuilder();
        for (Часть ч : части) {
            текст.append(текст.isEmpty() ? "" : " ").append(ч.текст().isEmpty() && МУРЧИТ.equals(ч.голос()) ? МУРЧИТ_СЛОВО : ч.текст());
        }
        return new Реплика(текст.toString(), List.copyOf(условия), List.copyOf(части));
    }

    private static Что разобрать(String сырая, String строка) {
        String метка = сырая.trim().toLowerCase(Locale.ROOT);
        Matcher какВзгляд = ВЗГЛЯД_СТРОКА.matcher(метка);
        if (какВзгляд.matches()) {
            Integer взгляд = Lines.взгляд(какВзгляд.group(1).trim());
            if (взгляд == null) {
                McFriend.LOGGER.warn("Реплики: [{}] — такого взгляда мод не знает, знает {}; «{}» пока молчит", метка, ВЗГЛЯДЫ.keySet(), строка);
                return null;
            }
            return new Что(взгляд, null, null);
        }
        Matcher какГолос = ГОЛОС_СТРОКА.matcher(метка);
        if (какГолос.matches()) {
            String голос = какГолос.group(1).trim();
            if (!Sounds.знаю(голос)) {
                McFriend.LOGGER.warn("Реплики: [{}] — такого голоса мод не знает; «{}» пока молчит", (Object)метка, (Object)строка);
                return null;
            }
            return new Что(null, голос, null);
        }
        if (ПОВАДКИ.contains(метка)) {
            return new Что(null, null, метка);
        }
        if (!УСЛОВИЯ.contains(метка) && !ОБСТАНОВКА.contains(метка)) {
            McFriend.LOGGER.warn("Реплики: метку [{}] мод не знает — «{}» пока молчит", (Object)метка, (Object)строка);
            return null;
        }
        return new Что(null, null, метка);
    }

    public static boolean знаем(Entity кто) {
        return Lines.знаем(Lines.имя(кто));
    }

    public static boolean знаем(ResourceLocation вид) {
        return !ПРО.getOrDefault(вид, List.of()).isEmpty();
    }

    public static boolean сМетками(ResourceLocation вид, Set<String> метки) {
        for (Реплика р : ПРО.getOrDefault(вид, List.of())) {
            if (!р.условия().containsAll(метки)) continue;
            return true;
        }
        return false;
    }

    public static boolean сМеткой(ResourceLocation вид, String метка) {
        for (Реплика р : ПРО.getOrDefault(вид, List.of())) {
            if (!р.условия().contains(метка)) continue;
            return true;
        }
        return false;
    }

    public static Фраза про(Entity кто, Met встречи, RandomSource жребий) {
        return Lines.про(Lines.имя(кто), кто, встречи, жребий);
    }

    public static Фраза про(ResourceLocation вид, Entity кто, Met встречи, RandomSource жребий) {
        return Lines.про(вид, кто, встречи, жребий, Set.of());
    }

    public static Фраза про(ResourceLocation вид, Entity кто, Met встречи, RandomSource жребий, Set<String> есть) {
        return Lines.про(вид, кто, встречи, жребий, есть, Set.of());
    }

    public static Фраза про(ResourceLocation вид, Entity кто, Met встречи, RandomSource жребий, Set<String> есть, Set<String> нужно) {
        BoryaEntity боря;
        ArrayList<Реплика> можно = new ArrayList<Реплика>();
        for (Реплика р2 : ПРО.getOrDefault(вид, List.of())) {
            if (!р2.условия().containsAll(нужно) || !Lines.выполнено(р2, вид, кто, встречи, есть)) continue;
            можно.add(р2);
        }
        if (можно.isEmpty()) {
            return new Фраза(List.of(), Lines.взгляд(вид), Lines.голос(вид));
        }
        if (кто != null && можно.stream().anyMatch(р -> р.условия().contains(ТЕБЕ)) && (!Lines.тыРядом(кто) || кто instanceof BoryaEntity && (боря = (BoryaEntity)кто).тебяНеВидит(null))) {
            ArrayList<Реплика> безТебя = new ArrayList<Реплика>();
            for (Реплика р2 : можно) {
                if (р2.условия().contains(ТЕБЕ)) continue;
                безТебя.add(р2);
            }
            if (!безТебя.isEmpty()) {
                можно = безТебя;
            }
        }
        ArrayList<Реплика> впервые = new ArrayList<Реплика>();
        boolean перваяВстреча = встречи.встреч(вид) == 0;
        for (Реплика р3 : можно) {
            if (!р3.условия().contains("впервые") && (!перваяВстреча || !р3.условия().contains("первой"))) continue;
            впервые.add(р3);
        }
        if (!впервые.isEmpty()) {
            можно = впервые;
        }
        Set<String> было = встречи.колода(вид);
        ArrayList<Реплика> свежие = new ArrayList<Реплика>();
        for (Реплика реплика : можно) {
            if (было.contains(реплика.текст())) continue;
            свежие.add(реплика);
        }
        if (свежие.isEmpty()) {
            было.clear();
            String прошлая = встречи.прошлая(вид);
            for (Реплика р5 : можно) {
                if (р5.текст().equals(прошлая)) continue;
                свежие.add(р5);
            }
            if (свежие.isEmpty()) {
                свежие.addAll(можно);
            }
        }
        Реплика выбрана = (Реплика)свежие.get(жребий.nextInt(свежие.size()));
        String string = выбрана.текст();
        было.add(string);
        встречи.прошлая(вид, string);
        if (выбрана.условия().contains("один раз")) {
            встречи.сказалРаз(вид, string);
        }
        return Lines.собрать(выбрана, вид);
    }

    public static List<Фраза> все(ResourceLocation вид) {
        ArrayList<Фраза> все = new ArrayList<Фраза>();
        for (Реплика р : ПРО.getOrDefault(вид, List.of())) {
            все.add(Lines.собрать(р, вид));
        }
        return все;
    }

    private static Фраза собрать(Реплика выбрана, ResourceLocation вид) {
        int взглядЗверя = Lines.взгляд(вид);
        String голосЗверя = Lines.голос(вид);
        String голосСначала = ГОЛОС_СНАЧАЛА.get(вид);
        ArrayList<Кусок> куски = new ArrayList<Кусок>();
        for (Часть ч : выбрана.части()) {
            String голосКуска = ч.голос() != null ? ч.голос() : (куски.isEmpty() && голосСначала != null ? голосСначала : голосЗверя);
            куски.add(new Кусок(ч.текст(), ч.взгляд() != null ? ч.взгляд() : взглядЗверя, голосКуска, ч.пауза(), ч.моргнуть()));
        }
        HashSet<String> повадки = new HashSet<String>(выбрана.условия());
        повадки.retainAll(ПОВАДКИ);
        if (ВЕНОЙ.contains(вид)) {
            повадки.add(ВЕНА);
        }
        return new Фраза(List.copyOf(куски), взглядЗверя, голосЗверя, Set.copyOf(повадки));
    }

    public static Set<String> тексты(ResourceLocation вид, String условие) {
        HashSet<String> все = new HashSet<String>();
        for (Реплика р : ПРО.getOrDefault(вид, List.of())) {
            if (!р.условия().contains(условие)) continue;
            все.add(р.текст());
        }
        return все;
    }

    private static boolean выполнено(Реплика р, ResourceLocation вид, Entity кто, Met встречи, Set<String> есть) {
        int встреч = встречи.встреч(вид);
        Iterator<String> iterator = р.условия().iterator();
        while (iterator.hasNext()) {
            boolean да;
            String условие;
            if (да = (switch (условие = iterator.next()) {
                case "нет других" -> {
                    if (!Lines.естьТакиеЖе(кто)) {
                        yield true;
                    }
                    yield false;
                }
                case "впервые" -> {
                    if (встреч == 0) {
                        yield true;
                    }
                    yield false;
                }
                case "уже видел" -> {
                    if (встреч > 0) {
                        yield true;
                    }
                    yield false;
                }
                case "один раз" -> {
                    if (!встречи.сказанаРаз(вид, р.текст())) {
                        yield true;
                    }
                    yield false;
                }
                case "есть шерсть" -> {
                    Sheep овца;
                    if (кто instanceof Sheep && !(овца = (Sheep)кто).isSheared()) {
                        yield true;
                    }
                    yield false;
                }
                case "стриженая" -> {
                    Sheep овца;
                    if (кто instanceof Sheep && (овца = (Sheep)кто).isSheared()) {
                        yield true;
                    }
                    yield false;
                }
                case "ручной" -> Lines.ручной(кто);
                case "дикий" -> {
                    if (!Lines.ручной(кто)) {
                        yield true;
                    }
                    yield false;
                }
                case "сидит" -> Lines.сидит(кто);
                case "не сидит" -> {
                    if (!Lines.сидит(кто)) {
                        yield true;
                    }
                    yield false;
                }
                case "с торговцем" -> Lines.сТорговцем(кто);
                case "без торговца" -> {
                    if (!Lines.сТорговцем(кто)) {
                        yield true;
                    }
                    yield false;
                }
                case "встречал торговца" -> {
                    if (встречи.встреч(ТОРГОВЕЦ) > 0) {
                        yield true;
                    }
                    yield false;
                }
                case "не встречал торговца" -> {
                    if (встречи.встреч(ТОРГОВЕЦ) == 0) {
                        yield true;
                    }
                    yield false;
                }
                case "пятится", "не моргает", ТЕБЕ, ХРАБРИТСЯ, ПРЯЧЕТСЯ, ПОД_КРОВАТЬ, НА_ВЕЩИ, ВЕНА, НА_РЕЛЬСЫ -> true;
                case "близко", "рядом", "видел", "у реки", "есть кровать", "нет кровати", "есть укрытие", "под крышей", "не под крышей", "нарочно", "случайно" -> есть.contains(условие);
                case "первой" -> true;
                case "летает" -> Lines.летает(кто);
                case "висит" -> {
                    Bat мышь;
                    if (кто instanceof Bat && (мышь = (Bat)кто).isResting()) {
                        yield true;
                    }
                    yield false;
                }
                case "в снегу" -> Lines.вСнегу(кто);
                case "не в снегу" -> {
                    if (!Lines.вСнегу(кто)) {
                        yield true;
                    }
                    yield false;
                }
                case "высоко" -> Lines.солнцеВысоко(кто);
                case "полнолуние" -> {
                    if (кто.level().getMoonPhase() == 0) {
                        yield true;
                    }
                    yield false;
                }
                default -> ОБСТАНОВКА.contains(условие) && есть.contains(условие);
            })) continue;
            return false;
        }
        return true;
    }

    public static boolean ручной(Entity кто) {
        AbstractHorse лошадь;
        if (кто instanceof TamableAnimal) {
            TamableAnimal зверь = (TamableAnimal)кто;
            return зверь.isTame();
        }
        return кто instanceof AbstractHorse && (лошадь = (AbstractHorse)кто).isTamed();
    }

    private static boolean сидит(Entity кто) {
        TamableAnimal зверь;
        return кто instanceof TamableAnimal && (зверь = (TamableAnimal)кто).isInSittingPose();
    }

    public static boolean боится(Entity кто) {
        return БОИТСЯ.contains(Lines.имя(кто));
    }

    public static boolean боится(ResourceLocation вид) {
        return БОИТСЯ.contains(вид);
    }

    public static boolean издалека(Entity кто) {
        return ИЗДАЛЕКА.containsKey(Lines.имя(кто));
    }

    public static double издалекаДаль(Entity кто) {
        return ИЗДАЛЕКА.getOrDefault(Lines.имя(кто), 0.0);
    }

    private static boolean летает(Entity кто) {
        Bat мышь;
        return кто instanceof Bat && !(мышь = (Bat)кто).isResting();
    }

    private static boolean сТорговцем(Entity кто) {
        return !кто.level().getEntitiesOfClass(WanderingTrader.class, кто.getBoundingBox().inflate(16.0), Entity::isAlive).isEmpty();
    }

    public static int приоритет(Entity кто) {
        return ПРИОРИТЕТ.getOrDefault(Lines.имя(кто), 1);
    }

    public static int взгляд(ResourceLocation вид) {
        return ВЗГЛЯД.getOrDefault(вид, 6);
    }

    private static String голос(ResourceLocation вид) {
        return ГОЛОС.getOrDefault(вид, "спокойно");
    }

    private static boolean вСнегу(Entity кто) {
        BlockPos где = кто.blockPosition();
        return ((Biome)кто.level().getBiome(где).value()).coldEnoughToSnow(где);
    }

    private static boolean солнцеВысоко(Entity кто) {
        return Math.cos(кто.level().getSunAngle(1.0f)) >= ВЫСОКО;
    }

    private static boolean естьТакиеЖе(Entity кто) {
        EntityType вид = кто.getType();
        return !кто.level().getEntities(кто, кто.getBoundingBox().inflate(16.0), рядом -> рядом.getType() == вид && рядом.isAlive()).isEmpty();
    }

    public static ResourceLocation имя(Entity кто) {
        ResourceLocation вид = BuiltInRegistries.ENTITY_TYPE.getKey(кто.getType());
        return ГРУППА.getOrDefault(вид, вид);
    }

    public static String зовут(ResourceLocation вид) {
        return ЗОВУТ.getOrDefault(вид, вид.getPath());
    }

    public static Map<ResourceLocation, String> звери() {
        return Collections.unmodifiableMap(ЗОВУТ);
    }

    public static boolean незверь(ResourceLocation вид) {
        return НЕ_ЗВЕРИ.contains(вид) || ПОДАРКИ.contains(вид);
    }

    public static int сколько(ResourceLocation вид) {
        return ПРО.getOrDefault(вид, List.of()).size();
    }

    public static EntityType<?> вид(ResourceLocation имя) {
        return BuiltInRegistries.ENTITY_TYPE.getOptional(имя).orElse(null);
    }

    static {
        С_НОМЕРОМ = Pattern.compile("^\\d+\\.\\s*(.*)$");
        ПРИОРИТЕТ_СТРОКА = Pattern.compile("^приоритет\\s+(-?\\d+)$");
        ВЗГЛЯД_СТРОКА = Pattern.compile("^взгляд\\s+(.+)$");
        ГОЛОС_СТРОКА = Pattern.compile("^голос\\s+(.+)$");
        ВЗГЛЯДЫ = Map.ofEntries(Map.entry("удивление", 6), Map.entry("прищур", 3), Map.entry("испуг", 5), Map.entry("обычный", 0), Map.entry("сильный прищур", 7), Map.entry("вопрос", 8), Map.entry("радость", 9), Map.entry("не испугался", 10), Map.entry("злость", 11), Map.entry("грусть", 12), Map.entry("обида", 13), Map.entry("недовольный", 14), Map.entry("настороженный", 15), Map.entry("страх", 16));
        ВЗГЛЯД = new LinkedHashMap<ResourceLocation, Integer>();
        ГОЛОС = new LinkedHashMap<ResourceLocation, String>();
        ГОЛОС_СНАЧАЛА = new LinkedHashMap<ResourceLocation, String>();
        ГРУППА = new LinkedHashMap<ResourceLocation, ResourceLocation>();
        ГРУППА_СТРОКА = Pattern.compile("^группа\\s+([a-z0-9_]+)$");
        БОИТСЯ = new HashSet<ResourceLocation>();
        ВЕНОЙ = new HashSet<ResourceLocation>();
        ИЗДАЛЕКА = new LinkedHashMap<ResourceLocation, Double>();
        ИЗДАЛЕКА_СТРОКА = Pattern.compile("^издалека(?:\\s+(\\d+))?$");
        ВЫСОКО = Math.sin(Math.toRadians(60.0));
    }

    private record Реплика(String текст, List<String> условия, List<Часть> части) {
    }

    private record Что(Integer взгляд, String голос, String условие) {
    }

    private record Часть(String текст, Integer взгляд, String голос, int пауза, boolean моргнуть) {
    }

    public record Фраза(List<Кусок> куски, int взгляд, String голос, Set<String> повадки) {
        public Фраза(List<Кусок> куски, int взгляд, String голос) {
            this(куски, взгляд, голос, Set.of());
        }

        public boolean пусто() {
            return this.куски.isEmpty();
        }

        public boolean пятится() {
            return this.повадки.contains("пятится");
        }

        public boolean неМоргает() {
            return this.повадки.contains("не моргает");
        }

        public boolean вена() {
            return this.повадки.contains(Lines.ВЕНА);
        }

        public boolean тебе() {
            return this.повадки.contains(Lines.ТЕБЕ);
        }

        public boolean храбрится() {
            return this.повадки.contains(Lines.ХРАБРИТСЯ);
        }

        public boolean прячется() {
            return this.повадки.contains(Lines.ПРЯЧЕТСЯ);
        }

        public boolean подКровать() {
            return this.повадки.contains(Lines.ПОД_КРОВАТЬ);
        }

        public boolean наРельсы() {
            return this.повадки.contains(Lines.НА_РЕЛЬСЫ);
        }

        public boolean наВещи() {
            return this.повадки.contains(Lines.НА_ВЕЩИ);
        }

        public Фраза тон(String взгляд, String голос) {
            Integer лицо = взгляд == null ? null : Lines.взгляд(взгляд);
            ArrayList<Кусок> вышло = new ArrayList<Кусок>();
            for (Кусок к : this.куски) {
                вышло.add(new Кусок(к.текст(), лицо != null ? лицо.intValue() : к.взгляд(), голос != null ? голос : к.голос(), к.пауза(), к.моргнуть()));
            }
            return new Фраза(List.copyOf(вышло), лицо != null ? лицо : this.взгляд, голос != null ? голос : this.голос, this.повадки);
        }

        public Фраза безИспуга() {
            ArrayList<Кусок> тише = new ArrayList<Кусок>();
            for (Кусок к : this.куски) {
                тише.add(new Кусок(к.текст(), к.взгляд() == 5 ? 15 : к.взгляд(), "урон".equals(к.голос()) ? "ворчит" : к.голос(), к.пауза(), к.моргнуть()));
            }
            return new Фраза(List.copyOf(тише), this.взгляд == 5 ? 15 : this.взгляд, "урон".equals(this.голос) ? "ворчит" : this.голос, this.повадки);
        }

        public Фраза подставить(Map<String, String> слова) {
            if (слова.isEmpty()) {
                return this;
            }
            ArrayList<Кусок> вышло = new ArrayList<Кусок>();
            for (Кусок к : this.куски) {
                Object т = к.текст();
                for (Map.Entry<String, String> с : слова.entrySet()) {
                    int i;
                    String метка = "{" + с.getKey() + "}";
                    while ((i = ((String)т).indexOf(метка)) >= 0) {
                        String до = ((String)т).substring(0, i).stripTrailing();
                        boolean сБольшой = до.isEmpty() || до.endsWith(".") || до.endsWith("!") || до.endsWith("?");
                        Object слово = с.getValue();
                        if (сБольшой && !((String)слово).isEmpty()) {
                            слово = Character.toUpperCase(((String)слово).charAt(0)) + ((String)слово).substring(1);
                        }
                        т = ((String)т).substring(0, i) + (String)слово + ((String)т).substring(i + метка.length());
                    }
                }
                вышло.add(new Кусок((String)т, к.взгляд(), к.голос(), к.пауза(), к.моргнуть()));
            }
            return new Фраза(List.copyOf(вышло), this.взгляд, this.голос, this.повадки);
        }

        public String текст() {
            StringBuilder всё = new StringBuilder();
            for (Кусок к : this.куски) {
                всё.append(всё.isEmpty() ? "" : " ").append(к.слово());
            }
            return всё.toString();
        }

        public int взглядНачала() {
            return this.куски.isEmpty() ? this.взгляд : this.куски.get(0).взгляд();
        }

        public int взглядКуска(int с) {
            return с < 0 || с >= this.куски.size() ? this.взгляд : this.куски.get(с).взгляд();
        }

        public float прогон(int с) {
            if (с < 0 || с >= this.куски.size()) {
                return 0.0f;
            }
            int лицо = this.куски.get(с).взгляд();
            int тиков = 0;
            for (int i = с; i < this.куски.size() && this.куски.get(i).взгляд() == лицо; ++i) {
                тиков += Bubble.висеть(this.куски.get(i));
            }
            return (float)тиков / 20.0f;
        }

        public float держать(int с) {
            if (с < 0 || с >= this.куски.size()) {
                return 0.0f;
            }
            int лицо = this.куски.get(с).взгляд();
            int тиков = 0;
            for (int i = с; i < this.куски.size() && this.куски.get(i).взгляд() == лицо; ++i) {
                тиков += Bubble.висеть(this.куски.get(i)) + this.куски.get(i).пауза();
            }
            return (float)тиков / 20.0f;
        }

        public float длится() {
            int тиков = 0;
            for (Кусок к : this.куски) {
                тиков += Bubble.висеть(к) + к.пауза();
            }
            return (float)тиков / 20.0f;
        }
    }

    public record Кусок(String текст, int взгляд, String голос, int пауза, boolean моргнуть) {
        public Кусок(String текст, int взгляд, String голос) {
            this(текст, взгляд, голос, 0, false);
        }

        public Кусок(String текст, int взгляд, String голос, int пауза) {
            this(текст, взгляд, голос, пауза, false);
        }

        public boolean мурчит() {
            return this.текст.isEmpty() && Lines.МУРЧИТ.equals(this.голос);
        }

        String слово() {
            return this.мурчит() ? Lines.МУРЧИТ_СЛОВО : this.текст;
        }
    }
}

