/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffect
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.entity.AreaEffectCloud
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity.RemovalReason
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntitySelector
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.EquipmentSlot.Type
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier
 *  net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.control.BodyRotationControl
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.monster.Creeper
 *  net.minecraft.world.entity.monster.Enemy
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.AbstractArrow
 *  net.minecraft.world.entity.projectile.ThrownPotion
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.PickaxeItem
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.ChunkPos
 *  net.minecraft.world.level.Level
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction.Axis
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.core.Vec3i
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.entity.RelativeMovement
 *  net.minecraft.world.level.levelgen.Heightmap.Types
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.network.syncher.SynchedEntityData.DataValue
 *  net.minecraft.network.syncher.SynchedEntityData.Builder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.stats.Stats
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.effect.MobEffectCategory
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.level.portal.DimensionTransition
 *  net.minecraft.world.level.gameevent.GameEventListener
 *  net.minecraft.world.level.gameevent.DynamicGameEventListener
 *  net.minecraft.core.Holder
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.world.damagesource.DamageType
 *  net.minecraft.world.damagesource.DamageTypes
 */
package net.donila.friend.entity;

import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import net.donila.friend.McFriend;
import net.donila.friend.debug.ActionLog;
import net.donila.friend.debug.Panel;
import net.donila.friend.debug.WeatherPanel;
import net.donila.friend.debug.Откуда;
import net.donila.friend.diary.Diary;
import net.donila.friend.diary.When;
import net.donila.friend.diary.Where;
import net.donila.friend.drop.Drops;
import net.donila.friend.entity.OwnLoading;
import net.donila.friend.entity.WalkerEntity;
import net.donila.friend.entity.МешокБори;
import net.donila.friend.entity.Появление;
import net.donila.friend.face.Eyes;
import net.donila.friend.face.Faced;
import net.donila.friend.home.BoryaBed;
import net.donila.friend.home.HomeEvents;
import net.donila.friend.home.HomeMemory;
import net.donila.friend.home.Placed;
import net.donila.friend.item.КиркаХозяйки;
import net.donila.friend.meter.Meter;
import net.donila.friend.meter.Meters;
import net.donila.friend.meter.Tiredness;
import net.donila.friend.mind.Settings;
import net.donila.friend.move.Danger;
import net.donila.friend.move.Move;
import net.donila.friend.move.Moves;
import net.donila.friend.move.Terrain;
import net.donila.friend.note.Notes;
import net.donila.friend.perception.Ears;
import net.donila.friend.perception.Weather;
import net.donila.friend.skills.BoryaProgress;
import net.donila.friend.skills.FightProgress;
import net.donila.friend.talk.Bubble;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Met;
import net.donila.friend.talk.Remark;
import net.donila.friend.talk.Said;
import net.donila.friend.talk.Speaks;
import net.donila.friend.talk.Talk;
import net.donila.friend.talk.TalkPanel;
import net.donila.friend.task.Ashore;
import net.donila.friend.task.Boom;
import net.donila.friend.task.Enemies;
import net.donila.friend.task.Faint;
import net.donila.friend.task.Fear;
import net.donila.friend.task.Fight;
import net.donila.friend.task.Foe;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.HomeIdle;
import net.donila.friend.task.NothingToDo;
import net.donila.friend.task.RainTalk;
import net.donila.friend.task.Shelter;
import net.donila.friend.task.Sights;
import net.donila.friend.task.Sleep;
import net.donila.friend.task.Spots;
import net.donila.friend.task.Task;
import net.donila.friend.task.Tasks;
import net.donila.friend.task.Teleport;
import net.donila.friend.task.TiredTalk;
import net.donila.friend.task.Watched;
import net.donila.friend.task.Water;
import net.donila.friend.task.Wood;
import net.donila.friend.task.Броски;
import net.donila.friend.task.Голод;
import net.donila.friend.task.ДержитРыбу;
import net.donila.friend.task.ДолгийБег;
import net.donila.friend.task.ДругойМир;
import net.donila.friend.task.Замурован;
import net.donila.friend.task.ЗапасБлоков;
import net.donila.friend.task.ЗапасДерева;
import net.donila.friend.task.ЗапасЖелеза;
import net.donila.friend.task.Инвентарь;
import net.donila.friend.task.Кирка;
import net.donila.friend.task.ПодЗемлёй;
import net.donila.friend.task.Поесть;
import net.donila.friend.task.ПоказываетРуду;
import net.donila.friend.task.Получил;
import net.donila.friend.task.Постройка;
import net.donila.friend.task.Постройки;
import net.donila.friend.task.Разглядывает;
import net.donila.friend.task.Разлука;
import net.donila.friend.task.Роща;
import net.donila.friend.task.Рыба;
import net.donila.friend.task.СвояШахта;
import net.donila.friend.task.Снаряжение;
import net.donila.friend.task.Теснота;
import net.donila.friend.task.УВхода;
import net.donila.friend.task.Цветок;
import net.donila.friend.task.Цветы;
import net.donila.friend.task.Ценности;
import net.donila.friend.task.Шахта;
import net.donila.friend.wheel.Wheel;
import net.donila.friend.wood.Request;
import net.minecraft.ChatFormatting;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.control.BodyRotationControl;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.RelativeMovement;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;

public class BoryaEntity
extends WalkerEntity
implements Faced,
Speaks {
    private static final EntityDataAccessor<CompoundTag> FACE = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.COMPOUND_TAG);
    private final Eyes eyes = new Eyes((Mob)this, FACE).головаСвоя(false);
    private static final EntityDataAccessor<CompoundTag> SAYS = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.COMPOUND_TAG);
    private static final EntityDataAccessor<Integer> VEIN = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VEIN_HOLD = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Integer> LIE = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> SHOWS = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> LOOKS = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> TIGHT = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private int теснотаДо;
    private int осматриваетсяДо;
    private static final EntityDataAccessor<Float> HUNT = SynchedEntityData.defineId(BoryaEntity.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    private final Bubble bubble = new Bubble((Mob)this, SAYS);
    private final Said said = new Said();
    private final Met met = new Met();
    private ResourceLocation велено;
    private long веленоКогда;
    private boolean присел;
    private static final double СДВИНУЛИ = 0.5;
    private Vec3 гдеПрисел;
    private boolean крадётся;
    ChunkPos билетГде;
    int билетРадиус;
    private boolean вЩитСейчас;
    private static final double ПЫЛЬ_ОТ = 0.1;
    private long щитНельзяДо;
    private String щитГде;
    private long отпустилВ = -4611686018427387904L;
    private static final ResourceLocation ЩИТ_МЕДЛЕННО = McFriend.id("shield_slow");
    private final ArrayDeque<UUID> стрелыВНего = new ArrayDeque();
    private long взрывомВ = -1000L;
    public static final float ЗЕЛЬЯ_СЛАБЕЕ = 2.5f;
    private long больноВ = -4611686018427387904L;
    private boolean горел;
    public static final int НЕ_ДО_РАЗГОВОРОВ = 60;
    private final Meters meters = Meters.forBorya(Settings.get().satietyPerMinute(), Settings.get().attentionPerMinute(), Settings.get().energyPerMinute());
    private final Tiredness усталость = new Tiredness();
    private final TiredTalk обУсталости = new TiredTalk();
    private boolean обморокСохранён;
    private List<BlockPos> нораОткрыть = List.of();
    private List<BlockPos> нораВход = List.of();
    private boolean нораСтоя;
    private BlockPos ждётНочиУ;
    private long разбудилиВ = -1L;
    private boolean разбудилиДоУтра;
    private boolean разбудилиБезСил;
    private final Object ворчание = new Object();
    private Player ворчитНа;
    private static final double ВОРЧАТЬ_ДАЛЬ = 16.0;
    private int ударовВоСне;
    private long ударыВоСнеС = -1L;
    private long обиделсяДо = -1L;
    public static final long УДАРЫ_ОКНО = 2400L;
    private UUID дуетсяНа;
    private long дуетсяДо = -1L;
    private long обидаЗаСтенуДо = -1L;
    private long обидаЗаДобычуДо = -1L;
    private long обидаЗаВодуДо = -1L;
    private long обидаЗаПечкуДо = -1L;
    private UUID толкнулКто;
    private long толкнулВ = -4611686018427387904L;
    private Player сдачиКому;
    private long сдачиВ = -1L;
    private static final double СДАЧИ_ДОСТАТЬ = 3.5;
    private static final int СДАЧИ_ВСТАТЬ = 6;
    private static final int СДАЧИ_ЖДАТЬ = 160;
    private static final double СДАЧИ_ДОГОНЯТЬ = 16.0;
    private static final int СДАЧИ_ДОГОНЯТЬ_ТИКОВ = 200;
    private long сдачиДогоняетС = -1L;
    private ResourceLocation подойдёшьВид;
    private Player подойдёшьКому;
    private long подойдёшьДо = -1L;
    public static final double ПОДОЙДЁШЬ_БЛИЖЕ = 5.0;
    private static final long НЕ_ДОГНАЛ_ПОМНИТ = 2400L;
    private Vec3 смотрюНа;
    private Object смотрюЧья;
    private long смотрюЖдатьДо;
    private boolean смотрюНачал;
    private Object ответ = new Object();
    private Player отвечаю;
    private long отвечаюС = -1L;
    private long отвечаюДоехал = -1L;
    private long отвечаюВ = -1L;
    static final int ОТВЕТ_ЖДЁТ = 200;
    static final int ГЛЯНУТЬ_ОТВЕЧАЯ = 20;
    static final int ГЛЯНУТЬ_НЕ_ДОЛЬШЕ = 40;
    private static final double ПРЫЖОК_БЕЗ_ПОЛЁТА = 16.0;
    private Lines.Фраза тебеФраза;
    private Player тебеКто;
    private long тебеС = -1L;
    private long тебеДоехал = -1L;
    static final double ТЕБЕ_РЯДОМ = 12.0;
    static final int ПОСЛЕ_ДРАКИ_ГЛЯДИТ = 30;
    static final int ПОСЛЕ_ДРАКИ_НЕ_ДОЛЬШЕ = 60;
    private Player послеДракиКто;
    private long послеДракиС;
    private long послеДракиДоехал = -1L;
    private boolean послеДракиСказать;
    private boolean пронеслоСказать;
    private final Броски броски = new Броски();
    private static final ResourceKey<DamageType> СДАЧИ_ВИД = ResourceKey.create((ResourceKey)Registries.DAMAGE_TYPE, (ResourceLocation)McFriend.id("borya_hit"));
    private static final float СДАЧИ_УРОН = 1.0f;
    private BlockPos замуровал;
    private UUID замуровалКто;
    private static final float ВЕНА_ПУЛЬС = 0.4f;
    private static final float ВЕНА_ГАСНЕТ = 0.2f;
    private static final int ВЕНА_ЗЛОЙ = 100;
    private int венаЗнал = -1;
    private long венаС;
    private float венаДержит;
    private static final double ЛЁЖА_ДЛИНА = 2.0;
    private static final double ЛЁЖА_ВБОК = 0.35;
    private static final double ЛЁЖА_УШИ = 0.1;
    private boolean вКровать;
    private long злойОтказалДо = -1L;
    private boolean погиб;
    private long пострадалВ = -4611686018427387904L;
    static final int ЛЕЧИТСЯ_ПОСЛЕ = 200;
    static final int ЛЕЧИТСЯ_КАЖДЫЕ = 80;
    private Проводить проводить = Проводить.НЕТ;
    private String ответПроводить = "";
    private boolean отказалиПроводить;
    private final Снаряжение снаряжение = new Снаряжение();
    private final ПодЗемлёй подЗемлёй = new ПодЗемлёй();
    private final Кирка кирка = new Кирка();
    private final Постройки постройки = new Постройки();
    private final ДругойМир другойМир = new ДругойМир();
    private boolean изЗаписи;
    private final Инвентарь инвентарь = new Инвентарь();
    private final ЗапасБлоков запасБлоков = new ЗапасБлоков();
    private final ЗапасДерева запасДерева = new ЗапасДерева();
    private final ЗапасЖелеза запасЖелеза = new ЗапасЖелеза();
    private final Роща роща = new Роща();
    private boolean дерётся;
    private boolean бросили;
    private int уровеньПоказанДо;
    private final Notes notes = new Notes();
    public static final String ДАЛ = "игрок дал";
    public static final String СКАЗАЛ = "сказал игроку";
    public static final String СКАЗАЛ_ЗВЕРЮ_ИГРОКА = "сказал зверю игрока";
    public static final String СКАЗАЛ_ЗВЕРЮ = "сказал зверю";
    public static final String СКАЗАЛ_ПРО_НЕБО = "сказал про небо";
    public static final String БРОСИЛ_РАЗГОВОР = "бросил разговор";
    public static final String СКАЗАЛ_ПРО_ГРОХОТ = "сказал про грохот";
    public static final String ВЗДРОГНУЛ = "вздрогнул";
    public static final String ОБМОРОК = "обморок";
    public static final String ПОГИБ = "без сознания";
    public static final String ДИНАМИТ_ИГРОКА = "игрок поджёг динамит";
    private final DynamicGameEventListener<Ears> уши = new DynamicGameEventListener((GameEventListener)new Ears((Entity)this));
    private final Enemies враги = new Enemies();
    private final Watched watched = new Watched();
    private final HomeMemory дом = new HomeMemory();
    private final BoryaBed кровать = new BoryaBed();
    private final HomeEvents событияДома = new HomeEvents();
    private final Water вода = new Water();
    private final Weather погода = new Weather();
    private final Шахта шахта = new Шахта();
    private final Разлука разлука = new Разлука();
    private final ДолгийБег долгийБег = new ДолгийБег();
    private final Цветы цветы = new Цветы();
    private final Ценности ценности = new Ценности();
    private final Голод голод = new Голод();
    private final Рыба рыба = new Рыба();
    private final СвояШахта свояШахта = new СвояШахта();
    private final ArrayDeque<Vec3> тыБыл = new ArrayDeque();
    private UUID тыБылКто;
    private boolean заМнойДалеко;
    public static final double ДАЛЕКО_ОТ_ДОМА = 100.0;
    public static final double ДОМА_РЯДОМ = 32.0;
    private final Shelter укрытие = new Shelter();
    private final RainTalk оДожде = new RainTalk();
    private final Diary diary = new Diary();
    private static final int GATHER_EVERY = 10;
    private int sinceGathered;
    private final Map<String, Хочет> хочет;
    private Request дрова;
    private UUID найдиЕды;
    private long найдиЕдыС;
    private boolean найдиЕдыЗаМной;
    private boolean найдиЕдыПозвал;
    private boolean уДома;
    private boolean домойПоКнопке;
    private boolean домойРазошлись;
    private boolean поздороваться;
    private boolean домДошёл;
    private long помощьНеНадо;
    private boolean былЗанят;
    public static final double СЛЫШНО = 24.0;
    public static volatile boolean УДАР_НЕ_СБИВАЕТ_ДОМОЙ;
    static final double КОРОТКИЙ_ДАЛЬШЕ = 64.0;
    static final double КОРОТКИЙ_ОТ_ДОМА = 32.0;
    private String дроваОтказ;
    public static final String ОТКАЗ_ДОЖДЬ = "дождь";
    public static final String ОТКАЗ_УСТАЛ = "устал";
    private String едаОтказ;
    private static final double ДОМОЙ_ВЕРНУТЬСЯ_БЛИЖЕ = 20.0;
    private boolean былРядом;
    private boolean пешкомПослеСмерти;
    private int твоихСмертей;
    private Подобрал подобрал;
    private final ArrayDeque<Подобрал> подобрано;
    static final int ПОМНИТ_ПОДОБРАННОГО = 32;
    private static final int EVERY = 5;
    private int sinceShown;
    public static final String ЗА_МНОЙ = "ходить за мной";
    public static final String ИЗ_СУНДУКОВ = "брать из моих сундуков";
    public static final String ЛЛМ = "говорить через ЛЛМ";
    private final Map<String, Boolean> switches;
    private BlockPos заМнойМесто;
    private long заМнойС;
    private final Tasks tasks;
    private boolean ordered;
    private int trip;
    private boolean hurry;
    private boolean догоняет;
    private boolean удирает;
    private boolean бежитОтЗлого;
    private BlockPos целишьсяВ;
    private long целишьсяКогда;
    private BlockPos сломалГде;
    private long сломалКогда;
    private int стоитНаЗвукДо;
    static final double ЗЛЫЕ_ДАЛЬ = 48.0;
    private boolean вплавь;
    private boolean строить;
    private boolean строитьЕслиНет;
    private boolean копатьЗаБлоками;
    private final Постройка постройка;
    private long вплавьДо;
    private boolean digging;
    private boolean безЛопаты;
    private boolean подСебя;
    private boolean подЗемлёйКопает;
    private boolean пешком;
    private static final double ПОД_ЗЕМЛЁЙ_К_ТЕБЕ = 8.0;
    private long наверхЖдуС;
    private static final long НАВЕРХ_ЖДАТЬ = 600L;
    private int круговБезТолку;
    private long кругБлижеТик;
    private static final int ПРОСТОР = 64;

    public BoryaEntity(EntityType<? extends BoryaEntity> type, Level level) {
        super(type, level);
        this.diary.обстановка(() -> {
            Diary.Обстановка обстановка;
            Level patt0$temp = this.level();
            if (patt0$temp instanceof ServerLevel) {
                ServerLevel мир = (ServerLevel)patt0$temp;
                обстановка = new Diary.Обстановка(Where.словами(мир, this.blockPosition()), When.словами((Level)мир, this.blockPosition()));
            } else {
                обстановка = Diary.Обстановка.НЕ_ЗНАЕМ;
            }
            return обстановка;
        });
        this.хочет = new HashMap<String, Хочет>();
        this.помощьНеНадо = -2L;
        this.дроваОтказ = "";
        this.едаОтказ = "";
        this.твоихСмертей = -1;
        this.подобрано = new ArrayDeque();
        this.switches = new LinkedHashMap<String, Boolean>();
        this.switches.put(ЗА_МНОЙ, false);
        this.switches.put(ИЗ_СУНДУКОВ, false);
        this.switches.put(ЛЛМ, false);
        this.tasks = Tasks.forBorya();
        this.целишьсяКогда = -1L;
        this.сломалКогда = -1L;
        this.стоитНаЗвукДо = -1073741824;
        this.постройка = new Постройка();
        this.вплавьДо = Long.MIN_VALUE;
        this.наверхЖдуС = -1L;
        this.кругБлижеТик = Long.MIN_VALUE;
    }

    @Override
    public Eyes eyes() {
        return this.eyes;
    }

    public int getHeadRotSpeed() {
        return this.eyes != null && this.eyes.ставитГолову() ? this.eyes.getHeadRotSpeed() : super.getHeadRotSpeed();
    }

    @Override
    protected boolean глядетьГлазами(Vec3 куда, boolean работа) {
        this.eyes.ноги(куда, работа);
        return true;
    }

    public boolean показывает() {
        return (Boolean)this.entityData.get(SHOWS);
    }

    public void показывать(boolean да) {
        this.entityData.set(SHOWS, да);
    }

    public boolean тесно() {
        return (Boolean)this.entityData.get(TIGHT);
    }

    public boolean isPushable() {
        return !this.тесно() && super.isPushable();
    }

    public boolean isPickable() {
        return !this.тесно() && super.isPickable();
    }

    protected void doPush(Entity кого) {
        if (!this.тесно()) {
            super.doPush(кого);
        }
    }

    public boolean осматривается() {
        return (Boolean)this.entityData.get(LOOKS);
    }

    public void осматриваться() {
        this.осматриваетсяДо = this.tickCount + 2;
        if (!((Boolean)this.entityData.get(LOOKS)).booleanValue()) {
            this.entityData.set(LOOKS, true);
        }
    }

    protected BodyRotationControl createBodyControl() {
        return new BodyRotationControl((Mob)this){
            private int головаСтоит;
            private float головаГде;

            public void clientTick() {
                BoryaEntity я = BoryaEntity.this;
                double dx = я.getX() - я.xo;
                double dz = я.getZ() - я.zo;
                float предел = я.getMaxHeadYRot();
                if (dx * dx + dz * dz > 2.500000277905201E-7) {
                    я.yBodyRot = я.getYRot();
                    this.головаГде = я.yHeadRot = Mth.rotateIfNecessary((float)я.yHeadRot, (float)я.yBodyRot, (float)предел);
                    this.головаСтоит = 0;
                    return;
                }
                if (я.getFirstPassenger() instanceof Mob) {
                    return;
                }
                if (я.осматривается()) {
                    я.yBodyRot = Mth.rotateIfNecessary((float)я.yBodyRot, (float)я.yHeadRot, (float)(предел - 10.0f));
                    this.головаГде = я.yHeadRot;
                    this.головаСтоит = 0;
                    return;
                }
                if (Math.abs(я.yHeadRot - this.головаГде) > 15.0f) {
                    this.головаСтоит = 0;
                    this.головаГде = я.yHeadRot;
                    я.yBodyRot = Mth.rotateIfNecessary((float)я.yBodyRot, (float)я.yHeadRot, (float)предел);
                } else if (++this.головаСтоит > 10) {
                    float доля = Mth.clamp((float)((float)(this.головаСтоит - 10) / 10.0f), (float)0.0f, (float)1.0f);
                    я.yBodyRot = Mth.rotateIfNecessary((float)я.yBodyRot, (float)я.yHeadRot, (float)(предел * (1.0f - доля)));
                }
            }
        };
    }

    public float охотаСила() {
        return ((Float)this.entityData.get(HUNT)).floatValue();
    }

    public void охотаСила(float сила) {
        if (Math.abs(((Float)this.entityData.get(HUNT)).floatValue() - сила) >= 0.02f) {
            this.entityData.set(HUNT, Float.valueOf(сила));
        }
    }

    @Override
    public Bubble bubble() {
        return this.bubble;
    }

    public Said said() {
        return this.said;
    }

    public Met met() {
        return this.met;
    }

    public void присесть(boolean надо) {
        if (надо && !this.присел) {
            this.гдеПрисел = this.position();
        }
        this.присел = надо;
    }

    public void крадётся(boolean надо) {
        this.крадётся = надо;
    }

    @Override
    protected boolean присесть() {
        if (this.крадётся || this.постройки.присев()) {
            return true;
        }
        if (this.присел && this.гдеПрисел != null && this.position().distanceToSqr(this.гдеПрисел) > 0.25) {
            this.присел = false;
        }
        return this.присел;
    }

    public void велеть(ResourceLocation вид) {
        this.велено = вид;
        this.веленоКогда = this.level().getGameTime();
    }

    public ResourceLocation велено() {
        ResourceLocation вид = this.велено;
        this.велено = null;
        if (вид != null && this.level().getGameTime() - this.веленоКогда > 100L) {
            return null;
        }
        return вид;
    }

    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(FACE, Eyes.начало());
        builder.define(SAYS, Bubble.начало());
        builder.define(VEIN, 0);
        builder.define(VEIN_HOLD, 0.0f);
        builder.define(LIE, -1);
        builder.define(SHOWS, false);
        builder.define(HUNT, 0.0f);
        builder.define(LOOKS, false);
        builder.define(TIGHT, false);
    }

    @Override
    public void tick() {
        super.tick();
        if (this.неВСвоёмМире()) {
            return;
        }
        if (!this.level().isClientSide && this.tickCount > this.осматриваетсяДо && ((Boolean)this.entityData.get(LOOKS)).booleanValue()) {
            this.entityData.set(LOOKS, false);
        }
        if (!this.level().isClientSide && this.tickCount % 5 == 0 && Теснота.узко(this.level(), this.blockPosition()) && Теснота.подЗемлёй(this.level(), this.blockPosition()) && this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), 8.0, кто -> EntitySelector.NO_SPECTATORS.test(кто)) != null) {
            this.теснотаДо = this.tickCount + 40;
        }
        if (!this.level().isClientSide && this.tickCount < this.теснотаДо != (Boolean)this.entityData.get(TIGHT)) {
            this.entityData.set(TIGHT, this.tickCount < this.теснотаДо);
        }
        this.eyes.tick();
        this.bubble.tick();
        if (!this.level().isClientSide && this.злится() && this.tickCount % 100 == 0 && !this.bubble.говорит() && !this.isSleeping()) {
            this.вена(1.2f);
        }
        if (!this.level().isClientSide) {
            long сейчас = this.level().getGameTime();
            boolean злится = сейчас < this.обиделсяДо && this.isAlive() && !this.isSleeping() && !this.вОбмороке();
            Task дело = this.tasks.current();
            boolean важное = this.bubble.говорит() || дело instanceof Boom || дело instanceof Fear;
            this.eyes.злиться(злится ? (float)(this.обиделсяДо - сейчас) / 20.0f : 0.0f, важное);
        }
        if (!this.level().isClientSide && this.isAlive()) {
            OwnLoading.держать(this);
        }
        if (!this.level().isClientSide && this.isLeashed()) {
            this.dropLeash(true, true);
        }
        if (!this.level().isClientSide && this.hasPose(Pose.SLEEPING)) {
            this.setYHeadRot(this.yBodyRot);
            this.yHeadRotO = this.yHeadRot;
            this.setXRot(0.0f);
            this.xRotO = 0.0f;
        }
        if (!this.level().isClientSide) {
            boolean горит;
            boolean bl = горит = this.isOnFire() && this.isAlive();
            if (горит && !this.горел) {
                this.загорелся();
            }
            this.горел = горит;
        }
        if (!this.level().isClientSide) {
            ActionLog.тик(this);
        } else {
            ActionLog.тикКлиента(this);
        }
    }

    protected SoundEvent getHurtSound(DamageSource откуда) {
        return SoundEvents.CAT_HURT;
    }

    public void knockback(double сила, double x, double z) {
        if (this.вЩитСейчас) {
            return;
        }
        super.knockback(сила, x, z);
    }

    protected void playHurtSound(DamageSource откуда) {
        if (this.вЩитСейчас) {
            return;
        }
        super.playHurtSound(откуда);
    }

    public boolean canSpawnSprintParticle() {
        return super.canSpawnSprintParticle() && this.getDeltaMovement().horizontalDistance() > 0.1;
    }

    public boolean canBeLeashed() {
        return false;
    }

    public boolean щитМожно() {
        return this.level().getGameTime() >= this.щитНельзяДо;
    }

    public boolean щитПоднят() {
        return this.isUsingItem() && this.getUseItem().is(Items.SHIELD);
    }

    public void поднятьЩит() {
        if (this.щитПоднят() || !this.getOffhandItem().is(Items.SHIELD) || !this.щитМожно() || this.снаряжение.щитТолькоВзял(this)) {
            return;
        }
        if (this.isUsingItem()) {
            this.stopUsingItem();
        }
        this.startUsingItem(InteractionHand.OFF_HAND);
    }

    public void опуститьЩит() {
        if (this.щитПоднят()) {
            this.stopUsingItem();
        }
    }

    public String щитГде() {
        return this.щитГде;
    }

    public void startUsingItem(InteractionHand рука) {
        if (!this.level().isClientSide && this.level().getGameTime() == this.отпустилВ) {
            return;
        }
        super.startUsingItem(рука);
        if (!this.level().isClientSide && this.щитПоднят()) {
            this.щитГде = Откуда.где(BoryaEntity.class);
        }
    }

    public void stopUsingItem() {
        if (!this.level().isClientSide && this.isUsingItem()) {
            this.отпустилВ = this.level().getGameTime();
        }
        if (!this.level().isClientSide && this.щитПоднят()) {
            this.щитГде = Откуда.где(BoryaEntity.class);
        }
        super.stopUsingItem();
    }

    @Override
    protected void дорогиНет(BlockPos куда) {
        ActionLog.дорогиНет(this, куда);
    }

    public void hurtCurrentlyUsedShield(float урон) {
        if (!this.useItem.is(Items.SHIELD) || урон < 3.0f) {
            return;
        }
        InteractionHand рука = this.getUsedItemHand();
        this.useItem.hurtAndBreak(1 + Mth.floor((float)урон), (LivingEntity)this, BoryaEntity.getSlotForHand((InteractionHand)рука));
        if (this.useItem.isEmpty()) {
            this.щитГде = "щит сломался";
            this.setItemSlot(рука == InteractionHand.MAIN_HAND ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND, ItemStack.EMPTY);
            this.useItem = ItemStack.EMPTY;
            this.playSound(SoundEvents.SHIELD_BREAK, 0.8f, 0.8f + this.level().random.nextFloat() * 0.4f);
            Remark.сказать(this, Lines.БОЙ_СЛОМАЛОСЬ, null, Set.of("щит"));
        }
    }

    protected void blockUsingShield(LivingEntity кто) {
        super.blockUsingShield(кто);
        if (кто.canDisableShield()) {
            this.щитНельзяДо = this.level().getGameTime() + 100L;
            this.stopUsingItem();
            this.level().broadcastEntityEvent((Entity)this, (byte)30);
        }
    }

    private void щитЗамедляет() {
        AttributeInstance скорость = this.getAttribute(Attributes.MOVEMENT_SPEED);
        if (скорость == null || this.щитПоднят() == скорость.hasModifier(ЩИТ_МЕДЛЕННО)) {
            return;
        }
        if (this.щитПоднят()) {
            скорость.addTransientModifier(new AttributeModifier(ЩИТ_МЕДЛЕННО, -0.8, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
        } else {
            скорость.removeModifier(ЩИТ_МЕДЛЕННО);
        }
    }

    public boolean стрелаПопала(UUID стрела) {
        return this.стрелыВНего.contains(стрела);
    }

    public long взрывомВ() {
        return this.взрывомВ;
    }

    public boolean addEffect(MobEffectInstance эффект, Entity откуда) {
        return super.addEffect(BoryaEntity.слабее(эффект), откуда);
    }

    private static MobEffectInstance слабее(MobEffectInstance эффект) {
        Holder что = эффект.getEffect();
        if (((MobEffect)что.value()).getCategory() != MobEffectCategory.HARMFUL || ((MobEffect)что.value()).isInstantenous() || эффект.isInfiniteDuration()) {
            return эффект;
        }
        return new MobEffectInstance(что, Math.max(1, Math.round((float)эффект.getDuration() / 2.5f)), эффект.getAmplifier(), эффект.isAmbient(), эффект.isVisible(), эффект.showIcon());
    }

    public boolean неДоРазговоров() {
        return this.isOnFire() || this.level().getGameTime() - this.больноВ < 60L;
    }

    private void загорелся() {
        boolean сказал = !this.isSleeping() && !this.вОбмороке() && Remark.сказать(this, Lines.ГОРИТ, null);
        McFriend.LOGGER.info("Боря: загорелся — {}", (Object)(сказал ? "фраза про огонь" : "молча"));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean hurt(DamageSource откуда, float сколько) {
        Creeper крипер;
        Player игрок;
        Entity class_12972;
        boolean больно;
        boolean щит;
        Entity class_12973;
        if (откуда.is(DamageTypes.MAGIC) && откуда.getEntity() == null && сколько > 1.0f || откуда.is(DamageTypes.INDIRECT_MAGIC) && (откуда.getDirectEntity() instanceof ThrownPotion || откуда.getDirectEntity() instanceof AreaEffectCloud)) {
            сколько /= 2.5f;
        }
        if (!this.level().isClientSide && (class_12973 = откуда.getDirectEntity()) instanceof AbstractArrow) {
            AbstractArrow стрела = (AbstractArrow)class_12973;
            this.стрелыВНего.addLast(стрела.getUUID());
            while (this.стрелыВНего.size() > 8) {
                this.стрелыВНего.removeFirst();
            }
        }
        int щитТиков = (щит = this.щитПоднят()) ? this.getTicksUsingItem() : -1;
        boolean держит = this.isBlocking();
        boolean вЩит = !this.level().isClientSide && this.isDamageSourceBlocked(откуда);
        float было = this.getHealth();
        Vec3 ходДо = this.getDeltaMovement();
        this.вЩитСейчас = вЩит && сколько > 0.0f;
        try {
            больно = super.hurt(откуда, сколько);
        }
        finally {
            this.вЩитСейчас = false;
        }
        if (!this.level().isClientSide && (class_12972 = откуда.getEntity()) instanceof Player && !(игрок = (Player)class_12972).isSpectator()) {
            this.толкнули(игрок);
        }
        if (вЩит && сколько > 0.0f) {
            this.playSound(SoundEvents.SHIELD_BLOCK, 1.0f, 0.8f + this.level().random.nextFloat() * 0.4f);
        }
        if (больно && !this.level().isClientSide && откуда.is(DamageTypeTags.IS_EXPLOSION)) {
            this.взрывомВ = this.level().getGameTime();
        }
        if (вЩит && откуда.getDirectEntity() instanceof AbstractArrow && this.getRandom().nextInt(3) == 0) {
            Remark.сказать(this, Lines.БОЙ_В_ЩИТ, this.tasks.current());
        }
        if (!(this.level().isClientSide || !больно && !вЩит || откуда.getEntity() == null && откуда.getDirectEntity() == null)) {
            ActionLog.поНему(this, откуда, было, щит, щитТиков, держит, вЩит, this.getDeltaMovement().subtract(ходДо).horizontalDistance());
        }
        if (больно && !this.level().isClientSide) {
            this.eyes.ударили(откуда);
            this.больноВ = this.level().getGameTime();
            this.присел = false;
            if (откуда.getEntity() != null || откуда.getDirectEntity() != null) {
                this.bubble.замолчать();
                if (!Foe.ударНеСбивает(this) && !this.ударНеСбиваетДорогуДомой(откуда)) {
                    this.tasks.прервать(this, "ударили");
                }
            }
        }
        if (больно && !this.level().isClientSide && откуда.is(DamageTypeTags.IS_EXPLOSION) && (class_12972 = откуда.getEntity()) instanceof Creeper && Fight.ждалВзрыва((Entity)(крипер = (Creeper)class_12972), this.level().getGameTime())) {
            Fight.рванулЗадело(this);
        }
        return больно;
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> ключ) {
        super.onSyncedDataUpdated(ключ);
        if (this.eyes == null) {
            return;
        }
        this.eyes.число(ключ);
        this.bubble.число(ключ);
    }

    public void onSyncedDataUpdated(List<SynchedEntityData.DataValue<?>> список) {
        super.onSyncedDataUpdated(список);
        if (this.eyes == null) {
            return;
        }
        this.eyes.числа(список);
        this.bubble.числа(список);
    }

    public Meters meters() {
        return this.meters;
    }

    public Tiredness усталость() {
        return this.усталость;
    }

    public TiredTalk обУсталости() {
        return this.обУсталости;
    }

    public boolean вОбмороке() {
        return this.tasks.current() instanceof Faint;
    }

    public boolean обморокСохранён() {
        return this.обморокСохранён;
    }

    public void обморокСохранён(boolean было) {
        this.обморокСохранён = было;
    }

    public List<BlockPos> нораОткрыть() {
        return this.нораОткрыть;
    }

    public void нораОткрыть(List<BlockPos> что) {
        this.нораОткрыть = List.copyOf(что);
        if (что.isEmpty()) {
            this.нораСтоя = false;
            this.нораВход = List.of();
        }
    }

    public List<BlockPos> нораВход() {
        return this.нораВход;
    }

    public void нораВход(List<BlockPos> что) {
        this.нораВход = List.copyOf(что);
    }

    public boolean нораСтоя() {
        return this.нораСтоя;
    }

    public void нораСтоя(boolean стоя) {
        this.нораСтоя = стоя;
    }

    public BlockPos ждётНочиУ() {
        return this.ждётНочиУ;
    }

    public void ждётНочиУ(BlockPos кровать) {
        this.ждётНочиУ = кровать;
    }

    public long разбудилиВ() {
        return this.разбудилиВ;
    }

    public boolean разбудилиДоУтра() {
        return this.разбудилиДоУтра;
    }

    public boolean разбудилиБезСил() {
        return this.разбудилиБезСил;
    }

    public void разбудили(long когда, boolean доУтра, boolean безСил) {
        this.разбудилиВ = когда;
        this.разбудилиДоУтра = доУтра;
        this.разбудилиБезСил = безСил;
    }

    public void разбудилиЗабыть() {
        this.разбудилиВ = -1L;
        this.разбудилиДоУтра = false;
        this.разбудилиБезСил = false;
    }

    public boolean ворчать(ResourceLocation вид, Set<String> есть, Player кому) {
        if (!Remark.сказать(this, вид, this.ворчание, есть)) {
            return false;
        }
        this.ворчитНа = кому;
        return true;
    }

    public boolean ворчатьНеГлядя(ResourceLocation вид) {
        this.ворчитНа = null;
        return Remark.сказать(this, вид, this.ворчание, Set.of());
    }

    public Player ворчитНа() {
        return this.ворчитНа;
    }

    private void ворчит() {
        if (!(this.ворчитНа == null || this.bubble.моя(this.ворчание) && this.ворчитНа.isAlive() && this.ворчитНа.level() == this.level() && !((double)this.ворчитНа.distanceTo((Entity)this) > 16.0))) {
            this.ворчитНа = null;
        }
    }

    public int ударВоСне(long сейчас) {
        if (this.ударыВоСнеС < 0L || сейчас - this.ударыВоСнеС > 2400L) {
            this.ударовВоСне = 0;
            this.ударыВоСнеС = сейчас;
        }
        return ++this.ударовВоСне;
    }

    public void ударыВоСнеЗабыть() {
        this.ударовВоСне = 0;
        this.ударыВоСнеС = -1L;
    }

    public long обиделсяДо() {
        return this.обиделсяДо;
    }

    public void обиделсяДо(long когда) {
        this.обиделсяДо = когда;
    }

    public void дуться(Player на, long до) {
        this.дуетсяНа = на.getUUID();
        this.дуетсяДо = до;
    }

    public boolean дуетсяНа(Entity кто) {
        return кто != null && this.дуетсяНа != null && this.дуетсяНа.equals(кто.getUUID()) && this.level().getGameTime() < this.дуетсяДо;
    }

    public Player дуетсяНаКого() {
        return this.дуетсяНа == null || this.level().getGameTime() >= this.дуетсяДо ? null : this.level().getPlayerByUUID(this.дуетсяНа);
    }

    public void обиделсяЗаСтену(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаСтенуДо = когда;
    }

    public boolean злитсяЗаСтену() {
        return this.злится() && this.обиделсяДо == this.обидаЗаСтенуДо;
    }

    public void обиделсяЗаДобычу(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаДобычуДо = когда;
    }

    public boolean злитсяЗаДобычу() {
        return this.злится() && this.обиделсяДо == this.обидаЗаДобычуДо;
    }

    public void обиделсяЗаВоду(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаВодуДо = когда;
    }

    public boolean злитсяЗаВоду() {
        return this.злится() && this.обиделсяДо == this.обидаЗаВодуДо;
    }

    public void обиделсяЗаПечку(long когда) {
        this.обиделсяДо = когда;
        this.обидаЗаПечкуДо = когда;
    }

    public boolean злитсяЗаПечку() {
        return this.злится() && this.обиделсяДо == this.обидаЗаПечкуДо;
    }

    public Player толкнул(long тиков) {
        if (this.толкнулКто == null || this.level().getGameTime() - this.толкнулВ > тиков) {
            return null;
        }
        return this.level().getPlayerByUUID(this.толкнулКто);
    }

    private void толкнули(Player кто) {
        this.толкнулКто = кто.getUUID();
        this.толкнулВ = this.level().getGameTime();
    }

    public void push(Entity кто) {
        Player игрок;
        if (!this.level().isClientSide && кто instanceof Player && !(игрок = (Player)кто).isSpectator()) {
            this.толкнули(игрок);
        }
        super.push(кто);
    }

    public void скажуКогдаПодойдёшь(ResourceLocation вид, Player кому, long помнитТиков) {
        this.подойдёшьВид = вид;
        this.подойдёшьКому = кому;
        this.подойдёшьДо = this.level().getGameTime() + помнитТиков;
    }

    public ResourceLocation скажуКогдаПодойдёшь() {
        return this.подойдёшьВид;
    }

    private void когдаПодойдёшь() {
        if (this.подойдёшьВид == null) {
            return;
        }
        Player ты = this.подойдёшьКому;
        if (this.level().getGameTime() > this.подойдёшьДо || ты == null || !ты.isAlive() || ты.level() != this.level()) {
            this.подойдёшьВид = null;
            this.подойдёшьКому = null;
            return;
        }
        if ((double)ты.distanceTo((Entity)this) > 5.0 || this.isSleeping() || this.вОбмороке() || this.bubble.говорит()) {
            return;
        }
        ResourceLocation вид = this.подойдёшьВид;
        this.подойдёшьВид = null;
        this.подойдёшьКому = null;
        this.ворчать(вид, Set.of(), ты);
        McFriend.LOGGER.info("Боря: ты подошёл — «{}»", (Object)вид.getPath());
    }

    private void ворчаГлядит() {
        if (this.ворчитНа != null && this.bubble.чья() == this.ворчание && !this.isSleeping() && !this.вОбмороке() && this.eyes().кто() != this.ворчитНа) {
            this.eyes().оглянуться(this.ворчитНа.getEyePosition(), 2);
        }
    }

    public void смотретьПокаГоворит(Vec3 куда, Object чья) {
        this.смотрюНа = куда;
        this.смотрюЧья = чья;
        this.смотрюЖдатьДо = this.level().getGameTime() + 600L;
        this.смотрюНачал = false;
    }

    public Vec3 смотритПодРеплику() {
        return this.смотрюНа != null && this.bubble.чья() == this.смотрюЧья ? this.смотрюНа : null;
    }

    private void смотритПокаГоворит() {
        if (this.смотрюНа == null) {
            return;
        }
        if (this.bubble.чья() == this.смотрюЧья) {
            this.смотрюНачал = true;
            if (!this.isSleeping() && !this.вОбмороке()) {
                this.eyes().оглянуться(this.смотрюНа, 2);
            }
            return;
        }
        if (this.смотрюНачал || !this.bubble.моя(this.смотрюЧья) || this.level().getGameTime() > this.смотрюЖдатьДо) {
            this.смотрюНа = null;
            this.смотрюЧья = null;
        }
    }

    public boolean ответить(ResourceLocation вид, Player кому) {
        return this.ответить(вид, кому, Set.of());
    }

    public boolean ответить(ResourceLocation вид, Player кому, Set<String> есть) {
        Object знак = new Object();
        if (!Remark.сказать(this, вид, знак, есть)) {
            return false;
        }
        this.ответ = знак;
        this.отвечаю = кому;
        this.отвечаюС = -1L;
        this.отвечаюДоехал = -1L;
        this.отвечаюВ = this.level().getGameTime();
        return true;
    }

    public void lerpTo(double x, double y, double z, float поворот, float наклон, int шагов) {
        if (this.level().isClientSide() && this.distanceToSqr(x, y, z) > 256.0) {
            this.setPos(x, y, z);
            this.xo = this.xOld = x;
            this.yo = this.yOld = y;
            this.zo = this.zOld = z;
        }
        super.lerpTo(x, y, z, поворот, наклон, шагов);
    }

    public boolean отвечает() {
        return this.отвечаю != null || this.тебеФраза != null && !this.опасно();
    }

    private boolean безДела() {
        Task дело = this.tasks.current();
        return дело == null || дело instanceof NothingToDo || дело instanceof HomeIdle || дело instanceof УВхода || this.tasks.стоитЗаТобой(this);
    }

    public void тебеЗазвучала(Lines.Фраза фраза, Object чья) {
        if (this.level().isClientSide() || фраза == null || this.isSleeping() || this.вОбмороке()) {
            return;
        }
        if (this.свойВзгляд(чья)) {
            return;
        }
        if (фраза.наВещи() || фраза.прячется() || фраза.храбрится() || фраза.подКровать() || фраза.пятится()) {
            return;
        }
        Player ты = this.level().getNearestPlayer((Entity)this, 12.0);
        if (ты == null || ты.isSpectator()) {
            return;
        }
        this.тебеФраза = фраза;
        this.тебеКто = ты;
        this.тебеС = this.level().getGameTime();
        this.тебеДоехал = -1L;
    }

    public boolean фразаТебе() {
        Object чья = this.bubble.чья();
        if (чья == null) {
            return false;
        }
        if (чья == this.ответ || чья == this.ворчание) {
            return true;
        }
        Lines.Фраза ф = this.bubble.фразаСейчас();
        return ф != null && ф.тебе();
    }

    public boolean тебяНеВидит(Object чья) {
        if (this.level().isClientSide() || this.isSleeping() || this.вОбмороке() || this.дерётся || this.опасно() || this.tasks.current() instanceof Foe || чья instanceof Foe || чья instanceof Fight) {
            return false;
        }
        if (this.tasks.current() instanceof Замурован) {
            return false;
        }
        Player ты = this.level().getNearestPlayer((Entity)this, 64.0);
        return ты != null && !ты.isSpectator() && !Sights.видитТебя((Entity)this, (Entity)ты);
    }

    private void тебеГлядит() {
        boolean хватит;
        if (this.тебеФраза == null) {
            return;
        }
        long сейчас = this.level().getGameTime();
        Player ты = this.тебеКто;
        if (this.bubble.фразаСейчас() != this.тебеФраза || ты == null || !ты.isAlive() || ты.level() != this.level() || this.isSleeping() || this.вОбмороке() || this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья) {
            this.тебеФраза = null;
            this.тебеКто = null;
            return;
        }
        if (this.дерётся || Foe.смотритНаЗлого(this)) {
            return;
        }
        double вбок = Gaze.вбокДо((Mob)this, ты.getEyePosition());
        if (this.тебеДоехал < 0L && вбок <= (double)this.eyes().ходЗрачков()) {
            this.тебеДоехал = сейчас;
        }
        хватит = !this.безДела() && (this.тебеДоехал >= 0L ? сейчас - this.тебеДоехал >= 20L : сейчас - this.тебеС >= 40L);
        if (хватит) {
            this.тебеФраза = null;
            this.тебеКто = null;
            return;
        }
        if (this.опасно()) {
            if (вбок <= (double)this.eyes().ходЗрачков()) {
                this.eyes().оглянуться(ты.getEyePosition(), 2);
            }
            return;
        }
        this.eyes().глядетьГоловой(ты.getEyePosition(), 2);
    }

    public void послеДраки(Player ты) {
        if (this.level().isClientSide() || ты == null || this.isSleeping() || this.вОбмороке()) {
            return;
        }
        McFriend.LOGGER.info("Боря: после драки — гляжу на тебя");
        this.послеДракиКто = ты;
        this.послеДракиС = this.level().getGameTime();
        this.послеДракиДоехал = -1L;
        this.послеДракиСказать = true;
    }

    public void пронесло() {
        this.пронеслоСказать = true;
    }

    private void послеДракиГлядит() {
        boolean хватит;
        Player ты;
        if (this.пронеслоСказать && !Boom.смотритНаВзрыв(this)) {
            this.пронеслоСказать = false;
            if (!(this.isSleeping() || this.вОбмороке() || Remark.сказать(this, Lines.БОЙ_СПАССЯ, null))) {
                this.eyes().выходка(9, 1.0f);
            }
        }
        if ((ты = this.послеДракиКто) == null) {
            return;
        }
        long сейчас = this.level().getGameTime();
        if (Boom.смотритНаВзрыв(this)) {
            this.послеДракиС = сейчас;
            this.послеДракиДоехал = -1L;
            return;
        }
        if (!ты.isAlive() || ты.level() != this.level() || this.isSleeping() || this.вОбмороке() || (double)ты.distanceTo((Entity)this) > 24.0) {
            McFriend.LOGGER.info("Боря: после драки глядеть не вышло — {}", (Object)(!ты.isAlive() ? "тебя нет" : (this.isSleeping() ? "спит" : (this.вОбмороке() ? "в обмороке" : "ты далеко"))));
            this.послеДракиКто = null;
            return;
        }
        double вбок = Gaze.вбокДо((Mob)this, ты.getEyePosition());
        if (this.послеДракиДоехал < 0L && вбок <= (double)this.eyes().ходЗрачков()) {
            this.послеДракиДоехал = сейчас;
            if (this.послеДракиСказать) {
                this.послеДракиСказать = false;
                Remark.сказать(this, Lines.БОЙ_СПАССЯ, null);
            }
        }
        хватит = this.послеДракиДоехал >= 0L ? сейчас - this.послеДракиДоехал >= 30L : сейчас - this.послеДракиС >= 60L;
        if (хватит) {
            this.послеДракиКто = null;
            return;
        }
        this.eyes().оглянуться(ты.getEyePosition(), 2);
    }

    private boolean свойВзгляд(Object чья) {
        return чья != null && (чья == this.ответ || чья == this.ворчание || чья == this.смотрюЧья);
    }

    public boolean стеречьМожно() {
        return !(this.isSleeping() || this.вОбмороке() || this.опасно() || this.тебеФраза != null || this.отвечаю != null && this.отвечаюС >= 0L || this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья);
    }

    public String почемуНеСтеречь() {
        if (this.isSleeping()) {
            return "спит";
        }
        if (this.вОбмороке()) {
            return "в обмороке";
        }
        if (this.опасно()) {
            return this.удирает ? "удирает" : "опасно";
        }
        if (this.тебеФраза != null) {
            return "фраза тебе";
        }
        if (this.отвечаю != null && this.отвечаюС >= 0L) {
            return "отвечает тебе";
        }
        return this.смотрюЧья != null && this.bubble.чья() == this.смотрюЧья ? "смотрит, пока говорит" : "";
    }

    private boolean опасно() {
        Task дело = this.tasks.current();
        return дело instanceof Fear || дело instanceof Ashore || дело instanceof Boom || дело instanceof Faint || this.удирает || this.isOnFire() || this.isInLava();
    }

    private boolean стоитГлядя() {
        if (this.tasks.ведётВТоннеле(this)) {
            return false;
        }
        boolean глядит = this.тебеФраза != null || this.отвечаю != null && this.отвечаюС >= 0L || this.послеДракиКто != null;
        return глядит && !this.дерётся && !this.опасно() && this.onGround() && !this.isInWater() && !this.onClimbable();
    }

    private void отвечаетГлядя() {
        boolean хватит;
        boolean ждёт;
        boolean звучит;
        if (this.отвечаю == null) {
            return;
        }
        long сейчас = this.level().getGameTime();
        boolean bl = звучит = this.bubble.чья() == this.ответ;
        if (звучит && this.отвечаюС < 0L) {
            this.отвечаюС = сейчас;
        }
        if (звучит && this.отвечаюДоехал < 0L && Gaze.вбокДо((Mob)this, this.отвечаю.getEyePosition()) <= (double)this.eyes().ходЗрачков()) {
            this.отвечаюДоехал = сейчас;
        }
        boolean bl2 = ждёт = this.отвечаюС < 0L && this.bubble.моя(this.ответ) && сейчас - this.отвечаюВ <= 200L;
        хватит = !this.безДела() && (this.отвечаюДоехал >= 0L ? сейчас - this.отвечаюДоехал >= 20L : сейчас - this.отвечаюС >= 40L);
        if (!ждёт && (!звучит || хватит) || !this.отвечаю.isAlive() || this.отвечаю.level() != this.level() || this.isSleeping() || this.вОбмороке()) {
            this.отвечаю = null;
            return;
        }
        if (звучит && !this.дерётся && !Foe.смотритНаЗлого(this)) {
            this.eyes().глядетьГоловой(this.отвечаю.getEyePosition(), 2);
        }
    }

    public Броски броски() {
        return this.броски;
    }

    public boolean цветокМусор(ItemEntity e) {
        return this.броски.мусор(e);
    }

    public Boolean судилПодарок(ItemEntity e) {
        return this.броски.судил(e);
    }

    public ItemEntity брошеноМне() {
        return this.броски.ближнийПодарок(this, s -> true);
    }

    public ItemEntity брошеноМне(Predicate<ItemStack> какой) {
        return this.броски.ближнийПодарок(this, какой);
    }

    private void глядетьНаБросок() {
        ItemEntity e = this.броски.глядеть(this.level().getGameTime());
        if (!(e == null || this.isSleeping() || this.вОбмороке() || this.дерётся)) {
            this.eyes().оглянуться(e.position().add(0.0, 0.2, 0.0), 2);
        }
    }

    public void датьСдачи(Player кому) {
        this.сдачиКому = кому;
        this.сдачиВ = this.level().getGameTime();
    }

    public boolean сдачиЖдут() {
        return this.сдачиКому != null;
    }

    public Player сдачиКому() {
        return this.сдачиКому;
    }

    public boolean сдачиДогоняет() {
        return this.сдачиКому != null && this.сдачиДогоняетС >= 0L;
    }

    public boolean злится() {
        return this.level().getGameTime() < this.обиделсяДо;
    }

    public BlockPos замуровал() {
        return this.замуровал;
    }

    public UUID замуровалКто() {
        return this.замуровалКто;
    }

    public void замуровал(BlockPos блок, UUID кто) {
        this.замуровал = блок;
        this.замуровалКто = кто;
    }

    public boolean злитсяМолчит(Object чья) {
        return this.злится() && чья != this.ворчание;
    }

    public void вена(float секунд) {
        if (this.level().isClientSide) {
            return;
        }
        this.entityData.set(VEIN_HOLD, Math.max(1.2f, секунд));
        this.entityData.set(VEIN, (Integer)this.entityData.get(VEIN) + 1);
    }

    public int венаНомер() {
        return (Integer)this.entityData.get(VEIN);
    }

    public float венаМасштаб() {
        int номер = (Integer)this.entityData.get(VEIN);
        if (this.венаЗнал < 0) {
            this.венаЗнал = номер;
            return 0.0f;
        }
        if (номер != this.венаЗнал) {
            this.венаЗнал = номер;
            this.венаС = System.nanoTime();
            this.венаДержит = ((Float)this.entityData.get(VEIN_HOLD)).floatValue();
        }
        if (this.венаС == 0L) {
            return 0.0f;
        }
        double прошло = (double)(System.nanoTime() - this.венаС) / 1.0E9;
        if (прошло >= (double)(this.венаДержит + 0.2f)) {
            return 0.0f;
        }
        float масштаб = 1.0f;
        if (прошло < (double)1.2f) {
            double доля = прошло % (double)0.4f / (double)0.4f;
            масштаб += 0.25f * (float)Math.sin(доля * Math.PI);
        }
        if (прошло > (double)this.венаДержит) {
            масштаб *= (float)(1.0 - (прошло - (double)this.венаДержит) / (double)0.2f);
        }
        return масштаб;
    }

    public void startSleeping(BlockPos где) {
        this.вКровать = true;
        try {
            super.startSleeping(где);
        }
        finally {
            this.вКровать = false;
        }
    }

    public void setPose(Pose поза) {
        super.setPose(поза);
        if (this.level().isClientSide) {
            return;
        }
        if (поза != Pose.SLEEPING) {
            this.entityData.set(LIE, -1);
        } else if (!this.вКровать && this.getSleepingPos().isEmpty() && (Integer)this.entityData.get(LIE) < 0) {
            this.entityData.set(LIE, this.лечьКуда().get2DDataValue());
        }
    }

    public Direction getBedOrientation() {
        Direction кровать = super.getBedOrientation();
        if (кровать != null || !this.hasPose(Pose.SLEEPING) || this.getSleepingPos().isPresent()) {
            return кровать;
        }
        int куда = (Integer)this.entityData.get(LIE);
        return куда >= 0 ? Direction.from2DDataValue((int)куда) : null;
    }

    private Direction лечьКуда() {
        Direction лицом = Direction.fromYRot((double)this.yBodyRot);
        Direction[] порядок = new Direction[]{лицом, лицом.getOpposite(), лицом.getClockWise(), лицом.getCounterClockWise()};
        Vec3 тут = this.position();
        Vec3 середина = new Vec3(Math.floor(тут.x) + 0.5, тут.y, Math.floor(тут.z) + 0.5);
        for (double уши : new double[]{0.0, 0.1}) {
            for (Vec3 где : new Vec3[]{тут, середина}) {
                for (Direction куда : порядок) {
                    if (!this.level().noCollision((Entity)this, this.лёжаТело(где, куда, уши))) continue;
                    if (где != тут) {
                        this.setPos(где.x, где.y, где.z);
                        McFriend.LOGGER.info("Боря: лёг — сдвинулся на середину клетки");
                    }
                    return куда;
                }
            }
        }
        Direction лучше = лицом;
        int меньше = Integer.MAX_VALUE;
        for (Direction куда : порядок) {
            int упёрся = 0;
            for (VoxelShape форма : this.level().getBlockCollisions((Entity)this, this.лёжаТело(тут, куда, 0.1))) {
                if (форма.isEmpty()) continue;
                ++упёрся;
            }
            if (упёрся >= меньше) continue;
            меньше = упёрся;
            лучше = куда;
        }
        McFriend.LOGGER.info("Боря: лёг — тесно со всех сторон, головой на {} (упёрся в {})", (Object)лучше.getName(), (Object)меньше);
        return лучше;
    }

    private AABB лёжаТело(Vec3 где, Direction куда, double уши) {
        double назад = (double)this.getEyeHeight(Pose.STANDING) - 0.1;
        double от = -назад + 0.05;
        double до = 2.0 - назад - уши;
        double x1 = где.x + (double)куда.getStepX() * от;
        double x2 = где.x + (double)куда.getStepX() * до;
        double z1 = где.z + (double)куда.getStepZ() * от;
        double z2 = где.z + (double)куда.getStepZ() * до;
        if (куда.getAxis() == Direction.Axis.X) {
            z1 = где.z - 0.35;
            z2 = где.z + 0.35;
        } else {
            x1 = где.x - 0.35;
            x2 = где.x + 0.35;
        }
        return new AABB(Math.min(x1, x2), где.y + 0.1, Math.min(z1, z2), Math.max(x1, x2), где.y + 0.25, Math.max(z1, z2));
    }

    public Object ворчание() {
        return this.ворчание;
    }

    public boolean злойОтказал() {
        return this.level().getGameTime() < this.злойОтказалДо;
    }

    public void злойОтказал(long до) {
        this.злойОтказалДо = до;
    }

    private void сдачи() {
        boolean ранил;
        if (this.сдачиКому == null) {
            return;
        }
        long прошло = this.level().getGameTime() - this.сдачиВ;
        if (прошло < 6L || this.bubble.моя(this.ворчание) && прошло < 160L) {
            return;
        }
        Object чья = this.bubble.чья();
        if (чья != null && чья != this.ворчание || this.вОбмороке() || this.isSleeping()) {
            this.сдачиКому = null;
            this.сдачиДогоняетС = -1L;
            McFriend.LOGGER.info("Боря: сдачи — не стал: «Ах так?!» оборвали или упал");
            return;
        }
        Player кому = this.сдачиКому;
        if (!кому.isAlive() || кому.level() != this.level()) {
            this.сдачиКому = null;
            this.сдачиДогоняетС = -1L;
            return;
        }
        double даль = кому.distanceTo((Entity)this);
        if (даль > 3.5) {
            long сейчас = this.level().getGameTime();
            if (this.сдачиДогоняетС < 0L) {
                this.сдачиДогоняетС = сейчас;
            }
            if (даль > 16.0 || сейчас - this.сдачиДогоняетС > 200L) {
                this.сдачиКому = null;
                this.сдачиДогоняетС = -1L;
                this.скажуКогдаПодойдёшь(Lines.НЕ_ДОГНАЛ, кому, 2400L);
                McFriend.LOGGER.info("Боря: сдачи — не догнал ({} бл)", (Object)String.format(Locale.ROOT, "%.1f", даль));
            }
            return;
        }
        this.сдачиКому = null;
        this.сдачиДогоняетС = -1L;
        Gaze.глазами(this, (Entity)кому);
        this.swing(InteractionHand.MAIN_HAND);
        boolean bl = ранил = кому.getHealth() > 2.0f && кому.hurt(this.сдачиУдар(), 1.0f);
        if (!ранил) {
            кому.knockback(0.4, this.getX() - кому.getX(), this.getZ() - кому.getZ());
            кому.hurtMarked = true;
        }
        McFriend.LOGGER.info("Боря: третий удар во сне — дал сдачи{}", (Object)(ранил ? "" : " (толчком, без урона)"));
    }

    private DamageSource сдачиУдар() {
        return this.level().registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolder(СДАЧИ_ВИД).map(вид -> new DamageSource((Holder)вид, (Entity)this)).orElseGet(() -> this.damageSources().mobAttack((LivingEntity)this));
    }

    @Override
    protected boolean безСознания() {
        return Faint.лежит(this) || this.погиб || Foe.лежит(this);
    }

    public boolean погиб() {
        return this.погиб;
    }

    public Проводить проводить() {
        return this.проводить;
    }

    public void проводить(Проводить как) {
        this.проводить = как;
        this.ответПроводить = "";
    }

    public String ответПроводить() {
        return this.ответПроводить;
    }

    public void ответПроводить(String ответ) {
        this.ответПроводить = ответ;
    }

    public boolean отказалиПроводить() {
        return this.отказалиПроводить;
    }

    public void отказалиПроводить(boolean было) {
        this.отказалиПроводить = было;
    }

    public Снаряжение снаряжение() {
        return this.снаряжение;
    }

    public ПодЗемлёй подЗемлёй() {
        return this.подЗемлёй;
    }

    public Кирка кирка() {
        return this.кирка;
    }

    public Постройки постройки() {
        return this.постройки;
    }

    public ДругойМир другойМир() {
        return this.другойМир;
    }

    public void смотретьДальше(Vec3 куда, Object чья) {
        if (this.смотрюЧья == чья && this.смотрюНа != null) {
            this.смотрюНа = куда;
        }
    }

    public boolean dampensVibrations() {
        return true;
    }

    public boolean canUsePortal(boolean сПассажирами) {
        return false;
    }

    public boolean canChangeDimensions(Level откуда, Level куда) {
        return ДругойМир.верхний(куда);
    }

    public Entity changeDimension(DimensionTransition переход) {
        if (!ДругойМир.верхний((Level)переход.newLevel())) {
            McFriend.LOGGER.info("Боря: в {} меня не перенести — порталы и переносы в другой мир на меня не работают", (Object)переход.newLevel().dimension().location().getPath());
            return null;
        }
        return super.changeDimension(переход);
    }

    private boolean неВСвоёмМире() {
        ServerLevel мир;
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel) || ДругойМир.верхний((Level)(мир = (ServerLevel)class_19372))) {
            return false;
        }
        if (!this.изЗаписи) {
            McFriend.LOGGER.info("Боря: появиться в {} не могу — только в обычном мире", (Object)мир.dimension().location().getPath());
            this.discard();
            return true;
        }
        ServerLevel верх = мир.getServer().overworld();
        HomeMemory.Дом дом = this.дом().дом();
        BlockPos куда = дом != null ? BlockPos.containing((double)дом.x(), (double)дом.низ(), (double)дом.z()) : верх.getSharedSpawnPos();
        верх.getChunk(куда);
        int y = верх.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, куда.getX(), куда.getZ());
        McFriend.LOGGER.info("Боря: я в {} — назад в обычный мир, {}", (Object)мир.dimension().location().getPath(), (Object)куда.toShortString());
        this.changeDimension(new DimensionTransition(верх, new Vec3((double)куда.getX() + 0.5, дом != null ? (double)куда.getY() : (double)y, (double)куда.getZ() + 0.5), Vec3.ZERO, this.getYRot(), this.getXRot(), DimensionTransition.DO_NOTHING));
        return true;
    }

    @Override
    protected boolean тихоИдёт() {
        return this.постройки.тьма();
    }

    public Инвентарь инвентарь() {
        return this.инвентарь;
    }

    public ЗапасБлоков запасБлоков() {
        return this.запасБлоков;
    }

    public ЗапасДерева запасДерева() {
        return this.запасДерева;
    }

    public ЗапасЖелеза запасЖелеза() {
        return this.запасЖелеза;
    }

    public Роща роща() {
        return this.роща;
    }

    public void hurtArmor(DamageSource откуда, float сколько) {
        this.doHurtEquipment(откуда, сколько, new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS, EquipmentSlot.CHEST, EquipmentSlot.HEAD});
    }

    public void onEquippedItemBroken(Item что, EquipmentSlot место) {
        super.onEquippedItemBroken(что, место);
        if (!this.level().isClientSide && место.getType() == EquipmentSlot.Type.HUMANOID_ARMOR) {
            McFriend.LOGGER.info("Боря: сломалась броня — {}", (Object)что);
            Remark.сказать(this, Lines.БОЙ_СЛОМАЛОСЬ, null, Set.of("броня"));
            Снаряжение.надеть(this);
        }
        if (!this.level().isClientSide && место == EquipmentSlot.MAINHAND) {
            this.кирка.сломалась(this, что);
        }
    }

    public boolean дерётсяСейчас() {
        return this.дерётся;
    }

    public void дерётся(boolean да) {
        this.дерётся = да;
    }

    public boolean бросили() {
        return this.бросили;
    }

    public void бросили(boolean было) {
        this.бросили = было;
    }

    private void ждётОтвета() {
        if (this.tickCount % 40 != 0) {
            return;
        }
        boolean ждёт = Wheel.ждётОтвета(this);
        if (!(ждёт || (FightProgress.естьНаЧтоПотратить() || BoryaProgress.естьНаЧтоПотратить()) && this.tickCount >= this.уровеньПоказанДо)) {
            return;
        }
        Player ты = this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), 32.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive());
        if (ты instanceof ServerPlayer) {
            ServerPlayer игрок = (ServerPlayer)ты;
            игрок.displayClientMessage((Component)(ждёт ? Component.translatable((String)"mcfriend.wheel.waiting", (Object[])new Object[]{Component.keybind((String)"key.mcfriend.wheel")}) : Component.translatable((String)"mcfriend.fight.points")), true);
        }
    }

    private void очкоБори() {
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        BoryaProgress.боряЕсть(мир);
        if (this.tickCount % 20 != 0 || мир.players().stream().noneMatch(игрок -> (double)игрок.distanceTo((Entity)this) <= 32.0)) {
            return;
        }
        int очко = BoryaProgress.новоеОчко();
        if (очко <= 0) {
            return;
        }
        if (!BoryaProgress.естьНаЧтоПотратить()) {
            McFriend.LOGGER.info("Боря: новое очко ветки Бори, заработано {}, неистрачено {} — потратить не на что, молчу", (Object)очко, (Object)BoryaProgress.очки());
            return;
        }
        McFriend.LOGGER.info("Боря: новое очко ветки Бори, заработано {}, неистрачено {}", (Object)очко, (Object)BoryaProgress.очки());
        мир.sendParticles((ParticleOptions)ParticleTypes.HAPPY_VILLAGER, this.getX(), this.getY() + 1.0, this.getZ(), 40, 0.5, 0.9, 0.5, 0.05);
        this.показалУровень();
        for (Player игрок2 : мир.players()) {
            if (!((double)игрок2.distanceTo((Entity)this) <= 32.0)) continue;
            игрок2.displayClientMessage((Component)Component.translatable((String)"mcfriend.borya.point"), true);
            игрок2.playNotifySound(SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0f, 1.0f);
            игрок2.playNotifySound((SoundEvent)SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.PLAYERS, 0.8f, 1.0f);
            игрок2.displayClientMessage((Component)Component.translatable((String)"mcfriend.borya.point_chat", (Object[])new Object[]{Component.keybind((String)"key.mcfriend.skills")}).withStyle(ChatFormatting.GREEN), false);
        }
    }

    public void показалУровень() {
        this.уровеньПоказанДо = this.tickCount + 60;
    }

    public boolean ранен() {
        return this.getHealth() < this.getMaxHealth() / 2.0f;
    }

    private void лечиться() {
        if (this.погиб || !this.isAlive() || this.isSleeping() || this.вОбмороке() || this.getHealth() >= this.getMaxHealth() || this.meters.value("сытость") < 5.0) {
            return;
        }
        if (this.level().getGameTime() - this.пострадалВ >= 200L && this.tickCount % 80 == 0) {
            this.heal(1.0f);
        }
    }

    protected void actuallyHurt(DamageSource откуда, float сколько) {
        if (откуда.getEntity() instanceof Player) {
            return;
        }
        float было = this.getHealth();
        super.actuallyHurt(откуда, сколько);
        if (this.getHealth() < было) {
            this.пострадалВ = this.level().getGameTime();
        }
    }

    public void die(DamageSource откуда) {
        if (this.level().isClientSide || откуда.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            super.die(откуда);
            return;
        }
        this.setHealth(1.0f);
        if (!this.погиб) {
            this.погибнуть();
        }
    }

    private void погибнуть() {
        this.погиб = true;
        Component причина = this.getCombatTracker().getDeathMessage();
        BlockPos где = this.blockPosition();
        this.bubble.замолчать();
        this.tasks.прервать(this, "здоровье кончилось");
        this.stop();
        this.diary.write(this.level().getGameTime(), ПОГИБ, "упал без сознания", "", 1, ПОГИБ, причина.getString());
        Level class_19372 = this.level();
        if (class_19372 instanceof ServerLevel) {
            ServerLevel мир = (ServerLevel)class_19372;
            мир.getServer().getPlayerList().broadcastSystemMessage((Component)Component.translatable((String)"mcfriend.fell", (Object[])new Object[]{причина, где.getX(), где.getY(), где.getZ()}), false);
        }
        McFriend.LOGGER.info("Боря: ЗДОРОВЬЕ КОНЧИЛОСЬ — без сознания, {} ({})", (Object)где.toShortString(), (Object)причина.getString());
    }

    public void очнуться() {
        if (!this.погиб) {
            return;
        }
        this.погиб = false;
        this.setHealth(this.getMaxHealth());
        this.пострадалВ = -4611686018427387904L;
        McFriend.LOGGER.info("Боря: очнулся (/боря очнись)");
    }

    public boolean isInvulnerableTo(DamageSource откуда) {
        return this.погиб && !откуда.is(DamageTypeTags.BYPASSES_INVULNERABILITY) || super.isInvulnerableTo(откуда);
    }

    public boolean canBeSeenAsEnemy() {
        return !this.погиб && super.canBeSeenAsEnemy();
    }

    public Notes notes() {
        return this.notes;
    }

    public Enemies враги() {
        return this.враги;
    }

    public Ears уши() {
        return (Ears)this.уши.getListener();
    }

    public Watched watched() {
        return this.watched;
    }

    public HomeMemory дом() {
        return this.дом;
    }

    public BoryaBed кровать() {
        return this.кровать;
    }

    public HomeEvents событияДома() {
        return this.событияДома;
    }

    public Water вода() {
        return this.вода;
    }

    public Разлука разлука() {
        return this.разлука;
    }

    public ДолгийБег долгийБег() {
        return this.долгийБег;
    }

    public Ценности ценности() {
        return this.ценности;
    }

    public Голод голод() {
        return this.голод;
    }

    public Цветы цветы() {
        return this.цветы;
    }

    public Рыба рыба() {
        return this.рыба;
    }

    public boolean isLeftHanded() {
        return false;
    }

    public Шахта шахта() {
        return this.шахта;
    }

    public СвояШахта свояШахта() {
        return this.свояШахта;
    }

    public boolean заМнойДалеко() {
        return this.заМнойДалеко;
    }

    public void заМнойДалекоСразу() {
        this.заМнойДалекоПроверить();
    }

    private void тыБылЗаписать() {
        Player ты = this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), -1.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive());
        if (ты == null) {
            this.тыБыл.clear();
            this.тыБылКто = null;
            return;
        }
        if (!ты.getUUID().equals(this.тыБылКто)) {
            this.тыБыл.clear();
            this.тыБылКто = ты.getUUID();
        }
        this.тыБыл.addLast(ты.position());
        while (this.тыБыл.size() > 6) {
            this.тыБыл.removeFirst();
        }
    }

    public boolean тыОстановился() {
        if (this.тыБыл.size() < 6) {
            return false;
        }
        Vec3 было = this.тыБыл.peekFirst();
        Vec3 стало = this.тыБыл.peekLast();
        return Math.hypot(стало.x - было.x, стало.z - было.z) < 10.0;
    }

    private void заМнойДалекоПроверить() {
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        HomeMemory.Дом дом = this.дом.дом();
        boolean кнопка = this.switched(ЗА_МНОЙ) || this.дрова != null && this.дрова.заМной || this.найдиЕды != null && this.найдиЕдыЗаМной;
        Player ты = мир.getNearestPlayer(this.getX(), this.getY(), this.getZ(), -1.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive());
        if (дом == null || !кнопка || ты == null) {
            if (this.заМнойДалеко) {
                this.заМнойДалеко = false;
                McFriend.LOGGER.info("Боря: кнопка «Иди за мной» далеко от дома больше не заперта — {}", (Object)(дом == null ? "дома нет" : (!кнопка ? "кнопка выключена" : "тебя в этом мире нет")));
            }
            return;
        }
        double ты_ = Math.hypot(ты.getX() - дом.x(), ты.getZ() - дом.z());
        double он = Math.hypot(this.getX() - дом.x(), this.getZ() - дом.z());
        if (!this.заМнойДалеко && ты_ > 100.0 && он > 100.0) {
            this.заМнойДалеко = true;
            McFriend.LOGGER.info("Боря: мы с кнопкой далеко от дома (ты в {} бл, я в {} бл) — «Иди за мной» заперта, пока оба не вернёмся к дому", (Object)String.format(Locale.ROOT, "%.0f", ты_), (Object)String.format(Locale.ROOT, "%.0f", он));
        } else if (this.заМнойДалеко && ты_ <= 32.0 && он <= 32.0) {
            this.заМнойДалеко = false;
            McFriend.LOGGER.info("Боря: мы оба у дома — «Иди за мной» снова можно выключить");
        }
    }

    public Weather погода() {
        return this.погода;
    }

    public Shelter укрытие() {
        return this.укрытие;
    }

    public RainTalk оДожде() {
        return this.оДожде;
    }

    public void updateDynamicGameEventListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> вешать) {
        Level class_19372 = this.level();
        if (class_19372 instanceof ServerLevel) {
            ServerLevel мир = (ServerLevel)class_19372;
            вешать.accept(this.уши, мир);
        }
    }

    public Diary diary() {
        return this.diary;
    }

    @Override
    protected void given(Player who, ItemStack what) {
        super.given(who, what);
        this.noteGift(what, who);
    }

    @Override
    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        return InteractionResult.PASS;
    }

    private void gather() {
        if (this.hasPose(Pose.SLEEPING)) {
            return;
        }
        if (++this.sinceGathered < 10) {
            return;
        }
        this.sinceGathered = 0;
        double reach = Settings.get().pickupReach();
        AABB коробка = this.getBoundingBox().inflate(reach, 0.5, reach);
        Predicate<ItemEntity> берёт = Drops.ОТЛЕЖАВШЕЕСЯ.and(лежит -> this.проситДело((ItemEntity)лежит) || Drops.notFrom((Entity)this).test((ItemEntity)лежит) && (BoryaEntity.брошеноТобой(лежит) && !this.цветокМусор((ItemEntity)лежит) && !this.броски.ждётСуда((ItemEntity)лежит) && !ПодЗемлёй.лишнийКамень(this, лежит) || this.хочетПоднять((ItemEntity)лежит)));
        for (Drops.Taken taken : Drops.gather((LivingEntity)this, коробка, this::stow, берёт)) {
            this.взял(taken);
        }
        this.инвентарь.подбор(this, коробка, берёт);
    }

    private void взял(Drops.Taken taken) {
        long когда = this.level().getGameTime();
        this.noteGift(taken.what(), taken.from());
        this.подобрал = new Подобрал(taken.what().copy(), taken.from(), когда, когда - (long)taken.возраст());
        this.подобрано.addLast(this.подобрал);
        if (this.подобрано.size() > 32) {
            this.подобрано.removeFirst();
        }
        this.цветы.подобрал(this, taken);
        this.подЗемлёй.подобрал(this, taken);
        this.рыба.подобрал(this, taken);
        this.снаряжение.инструменты().подобрал(this, taken);
        this.ценности.подобрал(this, taken);
    }

    public boolean притянуть(ItemEntity лежит) {
        boolean взял = false;
        for (Drops.Taken taken : Drops.gather((LivingEntity)this, лежит.getBoundingBox(), this::stow, Drops.ОТЛЕЖАВШЕЕСЯ.and(e -> e == лежит))) {
            this.взял(taken);
            взял = true;
        }
        return взял;
    }

    private boolean хочетПоднять(ItemEntity лежит) {
        long сейчас = this.level().getGameTime();
        this.хочет.values().removeIf(х -> х.до() < сейчас);
        for (Хочет х2 : this.хочет.values()) {
            if (!х2.что().test(лежит)) continue;
            return true;
        }
        return false;
    }

    private static boolean брошеноТобой(ItemEntity лежит) {
        return лежит.getOwner() instanceof Player;
    }

    private boolean проситДело(ItemEntity лежит) {
        return this.хочет.containsKey("обратно") && this.хочет.get("обратно").что().test(лежит) && this.хочет.get("обратно").до() >= this.level().getGameTime();
    }

    public void хочу(String зачем, Predicate<ItemEntity> что, long до) {
        this.хочет.put(зачем, new Хочет(что, до));
    }

    public void неХочу(String зачем) {
        this.хочет.remove(зачем);
    }

    public UUID найдиЕды() {
        return this.найдиЕды;
    }

    public long найдиЕдыС() {
        return this.найдиЕдыС;
    }

    public boolean найдиЕдыЗаМной() {
        return this.найдиЕдыЗаМной;
    }

    public void найдиЕды(UUID кому, long с, boolean заМной) {
        this.найдиЕды = кому;
        this.найдиЕдыС = с;
        this.найдиЕдыЗаМной = заМной;
        this.найдиЕдыПозвал = false;
    }

    public boolean найдиЕдыПозвал() {
        return this.найдиЕдыПозвал;
    }

    public void найдиЕдыПозвать() {
        this.найдиЕдыПозвал = true;
        this.найдиЕдыЗаМной = true;
    }

    public Request дрова() {
        return this.дрова;
    }

    public void дрова(Request просьба) {
        this.дрова = просьба;
    }

    public long помощьНеНадо() {
        return this.помощьНеНадо;
    }

    public void помощьНеНадо(long серия) {
        this.помощьНеНадо = серия;
    }

    public boolean уДома() {
        return this.уДома;
    }

    public boolean домойПоКнопке() {
        return this.домойПоКнопке;
    }

    public void домой() {
        this.домойПоКнопке = true;
        this.домойРазошлись = false;
        this.домДошёл = false;
        this.уДома = true;
        McFriend.LOGGER.info("Боря: «Иди домой» — иду домой сам");
    }

    public boolean молчитБезТебя() {
        return this.уДома && this.level().getNearestPlayer((Entity)this, 24.0) == null;
    }

    private boolean ударНеСбиваетДорогуДомой(DamageSource откуда) {
        return УДАР_НЕ_СБИВАЕТ_ДОМОЙ && !(откуда.getEntity() instanceof Player) && this.tasks.current() instanceof HomeIdle && this.вПутиДомой();
    }

    public boolean вПутиДомой() {
        HomeMemory.Дом д = this.дом.дом();
        return this.уДома && д != null && (!this.домДошёл || Math.hypot(this.getX() - д.x(), this.getZ() - д.z()) > 32.0);
    }

    public void домДошёл(boolean да) {
        this.домДошёл = да;
    }

    public boolean поздороваться() {
        return this.поздороваться;
    }

    public void поздороваться(boolean да) {
        this.поздороваться = да;
    }

    @Override
    protected boolean короткийПервый(BlockPos from, BlockPos where) {
        boolean приЗлых;
        boolean bl = приЗлых = СПОСОБ_ЗЛЫЕ == 2 && this.вПутиДомой() && this.злыеРядом().есть();
        if (!this.tasks().заТобой() && !приЗлых || from.distSqr((Vec3i)where) <= 4096.0 || BoryaEntity.подЗемлёй(this.level(), from)) {
            return false;
        }
        HomeMemory.Дом дом = this.дом().дом();
        return дом == null || Math.hypot((double)from.getX() + 0.5 - дом.x(), (double)from.getZ() + 0.5 - дом.z()) > 32.0;
    }

    public void освободился() {
        this.уДомаПроверить();
    }

    public String дроваОтказ() {
        return this.дроваОтказ;
    }

    public void дроваОтказ(String почему) {
        this.дроваОтказ = почему;
    }

    public String едаОтказ() {
        return this.едаОтказ;
    }

    public void едаОтказ(String почему) {
        this.едаОтказ = почему;
    }

    private void дроваОтказПроверить() {
        boolean прошло;
        Level class_19372;
        if (this.tickCount % 20 != 0 || !((class_19372 = this.level()) instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        if (!this.едаОтказ.isEmpty() && (ОТКАЗ_УСТАЛ.equals(this.едаОтказ) ? !Tiredness.устал(this) : !Wood.дождь(мир, this))) {
            this.едаОтказ = "";
        }
        if (this.дроваОтказ.isEmpty()) {
            return;
        }
        прошло = ОТКАЗ_ДОЖДЬ.equals(this.дроваОтказ) ? !Wood.дождь(мир, this) : !Tiredness.устал(this);
        if (прошло) {
            this.дроваОтказ = "";
        }
    }

    /*
     * Unable to fully structure code
     */
    private void уДомаПроверить() {
        net.donila.friend.task.Task сейчас = this.tasks.current();
        boolean занят = сейчас != null && !(сейчас instanceof NothingToDo) && !"ходить за мной".equals(сейчас.name()) && !(сейчас instanceof HomeIdle) && !(сейчас instanceof УВхода);
        Player ты = this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), -1.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive());
        boolean вШахте = this.шахта.нельзяЗаТобой();
        boolean рядом = ты != null && (double)this.distanceTo((Entity)ты) <= 60.0 && !вШахте;
        boolean домЕсть = this.дом.дом() != null;
        boolean наблюдаешь = ты == null && this.level().players().stream().anyMatch(Player::isSpectator);
        boolean умер = ты == null && this.level().players().stream().anyMatch(п -> !п.isAlive() && !п.isSpectator());
        block5: {
            block6: {
                if (!this.домойПоКнопке) break block5;
                double до = ты == null ? 1.7976931348623157E308 : (double)this.distanceTo((Entity)ты);
                if (до > 60.0) {
                    this.домойРазошлись = true;
                }
                if (!домЕсть || this.switched("ходить за мной")) break block6;
                if (!this.домойРазошлись || !(до <= (this.домДошёл ? 60.0 : 20.0))) {
                    this.уДома = true;
                    this.былЗанят = занят;
                    return;
                }
            }
            this.домойПоКнопке = false;
            this.домойРазошлись = false;
            McFriend.LOGGER.info("Боря: «Иди домой» — всё, {}", (Object)(домЕсть == false ? "дома нет" : (this.switched("ходить за мной") != false ? "«Иди за мной»" : "ты пришёл")));
        }
        if (!(!this.былЗанят && !наблюдаешь && !this.шахта.пораДомой(this) || занят || рядом || !домЕсть || this.switched("ходить за мной") || this.уДома || умер || this.пешкомПослеСмерти || this.свояШахта.вПоходе())) {
            this.уДома = true;
            McFriend.LOGGER.info("Боря: освободился без тебя — буду у дома");
        }
        if (this.уДома && (рядом || this.switched("ходить за мной") || !домЕсть)) {
            this.уДома = false;
            McFriend.LOGGER.info("Боря: у дома — всё, {}", (Object)(рядом != false ? "ты пришёл" : (this.switched("ходить за мной") != false ? "«Иди за мной»" : "дома нет")));
        }
        this.былЗанят = занят;
    }

    public boolean былРядом() {
        return this.былРядом;
    }

    public void пешкомКТебе() {
        this.пешкомПослеСмерти = true;
        this.былРядом = false;
        if (!this.level().isClientSide) {
            OwnLoading.держать(this);
        }
    }

    public boolean пешкомПослеСмерти() {
        return this.пешкомПослеСмерти || this.другойМир.домойПешком();
    }

    private void послеСмертиПроверить() {
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        Player ты = мир.getNearestPlayer(this.getX(), this.getY(), this.getZ(), -1.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive());
        if (!(ты instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer игрок = (ServerPlayer)ты;
        int смертей = игрок.getStats().getValue(Stats.CUSTOM.get(Stats.DEATHS));
        double даль = this.distanceTo((Entity)игрок);
        if (this.твоихСмертей < 0 || смертей < this.твоихСмертей) {
            this.твоихСмертей = смертей;
        } else if (смертей > this.твоихСмертей) {
            this.твоихСмертей = смертей;
            if (даль > 60.0) {
                this.пешкомПослеСмерти = true;
                this.былРядом = false;
                McFriend.LOGGER.info("Боря: ты умер — иду к тебе пешком, без телепорта, пока не подойду ближе {} (ты в {} бл)", (Object)String.format("%.0f", 60.0), (Object)String.format("%.0f", даль));
            }
        }
        if (this.пешкомПослеСмерти && даль <= 60.0) {
            this.пешкомПослеСмерти = false;
            McFriend.LOGGER.info("Боря: дошёл до тебя после твоей смерти (в {} бл) — телепорт снова можно", (Object)String.format("%.0f", даль));
        }
    }

    private void рядомПроверить() {
        Player ты;
        boolean свободен;
        Task сейчас = this.tasks.current();
        boolean bl = свободен = !this.ordered() && (сейчас == null || сейчас instanceof NothingToDo || сейчас instanceof УВхода || ЗА_МНОЙ.equals(сейчас.name()));
        if (!свободен) {
            boolean поручениеСКнопкой;
            boolean bl2 = поручениеСКнопкой = this.дрова != null && this.дрова.заМной || this.найдиЕды != null && this.найдиЕдыЗаМной;
            if (!(!this.былРядом || this.switched(ЗА_МНОЙ) || поручениеСКнопкой || сейчас instanceof Поесть && this.switched(ЗА_МНОЙ) || сейчас instanceof Fight || сейчас instanceof Foe)) {
                this.былРядом = false;
            }
            return;
        }
        if (!this.былРядом && (ты = this.level().getNearestPlayer(this.getX(), this.getY(), this.getZ(), -1.0, кто -> EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive())) != null && (double)this.distanceTo((Entity)ты) <= 60.0) {
            this.былРядом = true;
            McFriend.LOGGER.info("Боря: рядом с тобой — отстану, догоню телепортом");
        }
    }

    public Подобрал подобрал() {
        return this.подобрал;
    }

    public Collection<Подобрал> подобрано() {
        return Collections.unmodifiableCollection(this.подобрано);
    }

    private void noteGift(ItemStack what, Player from) {
        if (from == null || what.isEmpty()) {
            return;
        }
        Task now = this.tasks.current();
        this.diary.write(this.level().getGameTime(), ДАЛ, what.getHoverName().getString(), BuiltInRegistries.ITEM.getKey(what.getItem()).toString(), what.getCount(), now == null ? "" : now.name());
        Talk.gift(this, from, what);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        this.notes.tidy(this.level().getGameTime());
        this.gather();
        for (Panel.Flip flip : Panel.flips(this.getId())) {
            this.flip(flip.name(), flip.on());
        }
        TalkPanel.take(this);
        for (Panel.Edit edit : Panel.take(this.getId())) {
            this.meters.set(edit.meter(), edit.value());
        }
        for (Panel.Forget forget : Panel.forgets(this.getId())) {
            this.diary.drop(forget.entry());
        }
        this.усталость.tick(this);
        if (this.ordered && Tiredness.безСил(this)) {
            McFriend.LOGGER.info("Боря: сил нет — приказ бросаю");
            this.stop();
            Remark.сказать(this, Lines.БЕЗ_СИЛ, null);
        }
        this.ворчит();
        this.сдачи();
        this.когдаПодойдёшь();
        this.броски.тик(this);
        this.глядетьНаБросок();
        this.ворчаГлядит();
        this.смотритПокаГоворит();
        this.отвечаетГлядя();
        this.тебеГлядит();
        this.послеДракиГлядит();
        if (Tiredness.шагом(this) && !this.удирает) {
            this.наШаг(ОТКАЗ_УСТАЛ);
        }
        for (Meters.Change change : this.meters.tick()) {
            McFriend.LOGGER.info("Боря: {} {} — пояс {} из {}", change.meter().name(), change.down() ? "упало до" : "поднялось до", change.to(), change.meter().levels() - 1);
        }
        this.уши().небо((Entity)this);
        this.уши().взрывы((Entity)this);
        this.watched.tick(this);
        this.погода.tick(this);
        this.укрытие.tick(this);
        WeatherPanel.боря(this);
        if (this.дом.tick(this)) {
            this.событияДома.проверить(this, this.дом.игрок(), this.дом.последние());
            this.кровать.проверить(this);
        }
        if (this.tickCount % 20 == 0) {
            this.кровать.глядеть(this);
        }
        if (this.tickCount % 20 == 0) {
            this.кровать.сказатьПроНовую(this);
        }
        this.шахта.tick(this);
        this.свояШахта.tick(this);
        this.разлука.tick(this);
        this.голод.tick(this);
        this.послеСмертиПроверить();
        this.уДомаПроверить();
        boolean тихо = this.молчитБезТебя();
        this.met.молчит(тихо);
        this.said.молчит(тихо);
        if (this.поздороваться && this.tickCount % 5 == 0) {
            Появление.поздороваться(this);
        }
        this.дроваОтказПроверить();
        this.рядомПроверить();
        if (this.tickCount % 20 == 0) {
            this.заМнойДалекоПроверить();
            this.тыБылЗаписать();
        }
        this.враги.tick(this);
        this.лечиться();
        if (this.отказалиПроводить && this.level().isDay()) {
            this.отказалиПроводить = false;
        }
        if (this.switched(ЗА_МНОЙ) && Появление.первыеДни(this.level())) {
            this.flip(ЗА_МНОЙ, false);
        }
        if (this.бросили && this.level().isDay()) {
            this.бросили = false;
        }
        this.очкоБори();
        this.ждётОтвета();
        Teleport.tick(this);
        this.долгийБег.tick(this);
        this.tasks.tick(this);
        this.снаряжение.тик(this);
        this.запасБлоков.тик(this);
        this.запасДерева.тик(this);
        this.запасЖелеза.тик(this);
        this.роща.тик(this);
        this.постройки.tick(this);
        this.подЗемлёй.tick(this);
        this.кирка.tick(this);
        this.другойМир.tick(this);
        this.щитЗамедляет();
        if (this.isSleeping() && !(this.tasks.current() instanceof Sleep)) {
            this.stopSleeping();
            this.bubble.спит(false);
        } else if (this.isSleeping()) {
            this.getSleepingPos().ifPresent(к -> {
                this.setPos((double)к.getX() + 0.5, (double)к.getY() + 0.6875, (double)к.getZ() + 0.5);
                this.setDeltaMovement(Vec3.ZERO);
            });
        }
        this.вода.tick(this);
        this.оДожде.tick(this);
        this.обУсталости.tick(this);
        if (Panel.running() && ++this.sinceShown >= 5) {
            this.sinceShown = 0;
            Panel.publish(this.getId(), this.snapshot());
        }
    }

    private String snapshot() {
        StringBuilder json = new StringBuilder();
        json.append("{\"кто\":").append(this.getId()).append(",\"имя\":").append(Panel.quote(this.getName().getString())).append(",\"где\":").append(Panel.quote(String.format("%d, %d, %d", this.blockPosition().getX(), this.blockPosition().getY(), this.blockPosition().getZ()))).append(",\"дело\":").append(Panel.quote(this.ordered ? "приказ человека" : this.tasks.now())).append(",\"здоровье\":").append(Panel.quote(String.format(Locale.ROOT, "%.1f из %.0f", Float.valueOf(this.getHealth()), Float.valueOf(this.getMaxHealth())))).append(",\"погода\":").append(Panel.quote(this.погода.сейчас().словами())).append(",\"мокрый\":").append(this.вода.мокрый() ? this.вода.уровень() : 0).append(",\"вВоде\":").append(this.вода.вВоде()).append(",\"укрытие\":").append(Panel.quote(this.укрытие.словами())).append(",\"показатели\":[");
        boolean first = true;
        for (Meter meter : this.meters.all()) {
            if (!first) {
                json.append(',');
            }
            first = false;
            json.append("{\"имя\":").append(Panel.quote(meter.name())).append(",\"число\":").append(BoryaEntity.round(meter.value())).append(",\"низ\":").append(BoryaEntity.round(meter.min())).append(",\"верх\":").append(BoryaEntity.round(meter.max())).append(",\"пояс\":").append(meter.level()).append(",\"поясов\":").append(meter.levels()).append(",\"заминуту\":").append(BoryaEntity.round(meter.perMinute())).append(",\"границы\":[");
            double[] dArray = meter.edges();
            for (int i = 0; i < dArray.length; ++i) {
                if (i > 0) {
                    json.append(',');
                }
                json.append(BoryaEntity.round(dArray[i]));
            }
            json.append("]}");
        }
        json.append("],\"выключатели\":[");
        boolean firstSwitch = true;
        for (Map.Entry<String, Boolean> entry : this.switches.entrySet()) {
            if (!firstSwitch) {
                json.append(',');
            }
            firstSwitch = false;
            json.append("{\"имя\":").append(Panel.quote(entry.getKey())).append(",\"включён\":").append(entry.getValue()).append('}');
        }
        json.append("],\"журнал\":[");
        long l = this.level().getGameTime();
        boolean firstEntry = true;
        for (Diary.Entry entry : this.diary.all(l)) {
            if (!firstEntry) {
                json.append(',');
            }
            firstEntry = false;
            json.append("{\"номер\":").append(entry.id()).append(",\"назад\":").append((l - entry.when()) / 20L).append(",\"что\":").append(Panel.quote(entry.what())).append(",\"с\":").append(Panel.quote(entry.detail())).append(",\"вещь\":").append(Panel.quote(entry.thing())).append(",\"сколько\":").append(entry.count()).append(",\"дело\":").append(Panel.quote(entry.chapter())).append(",\"почему\":").append(Panel.quote(entry.why())).append(",\"кому\":").append(Panel.quote(entry.whom())).append(",\"где\":").append(Panel.quote(entry.place())).append(",\"когда\":").append(Panel.quote(entry.daytime())).append(",\"класс\":").append(Panel.quote(Diary.классСобытия((String)entry.what()).имя)).append('}');
        }
        return json.append("]}").toString();
    }

    public boolean switched(String name) {
        return Boolean.TRUE.equals(this.switches.get(name));
    }

    public void flip(String name, boolean on) {
        if (this.switches.containsKey(name)) {
            this.switches.put(name, on);
        }
        if (ЗА_МНОЙ.equals(name)) {
            this.заМнойМесто = null;
        }
    }

    public BlockPos заМнойМесто() {
        return this.заМнойМесто;
    }

    public long заМнойС() {
        return this.заМнойС;
    }

    public void заМнойОтсюда(BlockPos место, long с) {
        this.заМнойМесто = место;
        this.заМнойС = с;
    }

    private static String round(double raw) {
        return String.format(Locale.ROOT, "%.2f", raw);
    }

    public boolean ordered() {
        return this.ordered;
    }

    public int trip() {
        return this.trip;
    }

    public Tasks tasks() {
        return this.tasks;
    }

    public boolean hurrying() {
        return this.hurry;
    }

    public void hurry(boolean hurry) {
        this.hurry = hurry;
    }

    @Override
    protected boolean runsNow() {
        if (Tiredness.шагом(this) && !this.удирает) {
            return false;
        }
        if (this.ordered) {
            return super.runsNow();
        }
        if (this.удирает || this.догоняет) {
            return true;
        }
        return this.hurry && super.runsNow();
    }

    public void догоняет(boolean надо) {
        this.догоняет = надо;
    }

    public boolean удираетСейчас() {
        return this.удирает;
    }

    public void удирает(boolean надо) {
        this.удирает = надо;
    }

    public boolean бежитОтЗлого() {
        return this.бежитОтЗлого;
    }

    public void бежитОтЗлого(boolean надо) {
        if (надо && !this.бежитОтЗлого) {
            this.eyes().наБегу();
        }
        this.бежитОтЗлого = надо;
    }

    @Override
    protected boolean mayRunInstead() {
        if (Tiredness.шагом(this) && !this.удирает) {
            return false;
        }
        return this.ordered || this.hurry;
    }

    @Override
    public boolean sendTo(BlockPos destination, Player owner) {
        if (owner != null && this.погиб) {
            return false;
        }
        if (owner != null && (Tiredness.безСил(this) || this.вОбмороке())) {
            McFriend.LOGGER.info("Боря: приказ не беру — сил нет");
            Remark.сказать(this, Lines.НЕ_ПОЙДУ, null);
            return false;
        }
        this.ordered = owner != null;
        this.digging = false;
        this.подСебя = false;
        this.подЗемлёйКопает = false;
        this.наверхЖдуС = -1L;
        ++this.trip;
        this.присел = false;
        return super.sendTo(destination, owner);
    }

    @Override
    public void stop() {
        super.stop();
        this.ordered = false;
        this.digging = false;
        this.подСебя = false;
        this.подЗемлёйКопает = false;
        this.наверхЖдуС = -1L;
        ++this.trip;
    }

    @Override
    protected void fled() {
        ++this.trip;
        this.присел = false;
    }

    public void teleportTo(double x, double y, double z) {
        super.teleportTo(x, y, z);
        this.держатьПослеПереноса();
    }

    public boolean teleportTo(ServerLevel мир, double x, double y, double z, Set<RelativeMovement> как, float поворот, float наклон) {
        boolean вышло = super.teleportTo(мир, x, y, z, как, поворот, наклон);
        this.держатьПослеПереноса();
        return вышло;
    }

    private void держатьПослеПереноса() {
        Level class_19372 = this.level();
        if (class_19372 instanceof ServerLevel) {
            ServerLevel мир = (ServerLevel)class_19372;
            if (this.isAlive() && !this.isRemoved()) {
                мир.getChunk(this.chunkPosition().x, this.chunkPosition().z);
                OwnLoading.держать(this);
            }
        }
    }

    public void целишьсяВ(BlockPos клетка) {
        this.целишьсяВ = клетка.immutable();
        this.целишьсяКогда = this.level().getGameTime();
    }

    public BlockPos целишьсяВ() {
        return this.целишьсяВ;
    }

    public long целишьсяКогда() {
        return this.целишьсяКогда;
    }

    public void сломалРядом(BlockPos блок) {
        this.сломалГде = блок.immutable();
        this.сломалКогда = this.level().getGameTime();
    }

    public BlockPos сломалГде() {
        return this.сломалГде;
    }

    public long сломалКогда() {
        return this.сломалКогда;
    }

    @Override
    protected boolean постоять(Move move) {
        return super.постоять(move) || this.вода.постоять(this, move) || this.стоитГлядя() || this.стоитНаЗвук();
    }

    public void стоятьНаЗвук(int тиков) {
        this.стоитНаЗвукДо = this.tickCount + тиков;
    }

    private boolean стоитНаЗвук() {
        return this.tickCount < this.стоитНаЗвукДо && this.onGround() && !this.isInWater() && !this.onClimbable();
    }

    @Override
    protected boolean hasWaterDoor() {
        return true;
    }

    @Override
    protected Danger злыеРядом() {
        if (!this.вПутиДомой()) {
            return Danger.NONE;
        }
        ArrayList<Vec3> где = new ArrayList<Vec3>();
        for (Mob м2 : this.level().getEntitiesOfClass(Mob.class, this.getBoundingBox().inflate(48.0), м -> м instanceof Enemy && м.isAlive())) {
            boolean ударил;
            boolean bl = ударил = м2 == this.getLastHurtByMob() && this.tickCount - this.getLastHurtByMobTimestamp() <= 40;
            if (!this.враги.знает(м2) && м2.getTarget() != this && !ударил) continue;
            где.add(м2.position());
        }
        return где.isEmpty() ? Danger.NONE : new Danger(List.copyOf(где));
    }

    @Override
    protected boolean объезжатьЗлых() {
        return this.tasks.current() instanceof HomeIdle;
    }

    @Override
    public Moves.Body body() {
        Moves.Digging копать;
        Moves.Body body = super.body();
        body = body.digging(body.digging().withShaft());
        if (this.подСебя) {
            Moves.Digging копать2;
            Moves.Digging digging = копать2 = this.ordered ? body.digging() : body.digging().only(Moves.Only.NATURE).own(this.постройка.блоки());
            if (this.копатьЗаБлоками && !this.ordered) {
                копать2 = копать2.чужое(this.твоёРядом());
            }
            Moves.Body последняя = body.digging(копать2.lastResort()).laying(Moves.Laying.NO);
            return this.ordered || this.вплавь ? последняя : последняя.afraidOfWater();
        }
        if (this.ordered) {
            return body;
        }
        Moves.Laying стелет = this.строить || this.подЗемлёйКопает ? body.laying().cautious() : Moves.Laying.NO;
        boolean вШахте = this.вШахтеКопает();
        копать = this.подЗемлёйКопает || вШахте ? body.digging().only(this.естьКирка() ? Moves.Only.ANY : Moves.Only.МЯГКОЕ).own(this.постройка.блоки()).чужое(this.твоёРядом()) : body.digging().only(Moves.Only.NATURE).own(this.постройка.блоки());
        if (this.копатьЗаБлоками) {
            копать = копать.чужое(this.твоёРядом());
        }
        Moves.Body сам = body.digging(this.digging || вШахте || this.выбираетсяНаружу() ? копать : копать.underfootOnly()).laying(стелет);
        Moves.Body итог = this.вплавь ? сам : сам.afraidOfWater();
        return итог.danger(this.злыеРядом());
    }

    public void вплавь(boolean можно) {
        this.вплавь = можно;
    }

    public void строить(boolean можно) {
        this.строить = можно;
    }

    public void строитьЕслиНет(boolean можно) {
        this.строитьЕслиНет = можно;
    }

    public void копатьЗаБлоками(boolean можно) {
        this.копатьЗаБлоками = можно;
    }

    private Set<BlockPos> твоёРядом() {
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return Set.of();
        }
        ServerLevel мир = (ServerLevel)class_19372;
        HashSet<BlockPos> твоё = new HashSet<BlockPos>();
        for (long к : Placed.of(мир).рядом(this.blockPosition(), 72)) {
            твоё.add(BlockPos.of((long)к));
        }
        твоё.addAll(this.свояШахта().неКопать());
        return твоё;
    }

    public boolean естьЧемСтроить() {
        return this.howMany(Items.COBBLESTONE) + this.howMany(Items.DIRT) > 0;
    }

    @Override
    protected boolean стелитьВообще() {
        return !this.ordered || super.стелитьВообще();
    }

    @Override
    protected boolean кирпич(ItemStack stack) {
        return super.кирпич(stack) && (this.ordered || stack.is(Items.COBBLESTONE) || stack.is(Items.DIRT));
    }

    @Override
    protected int кирпичей(ItemStack found) {
        return this.ordered ? super.кирпичей(found) : this.howMany(Items.COBBLESTONE) + this.howMany(Items.DIRT);
    }

    @Override
    protected void положил(BlockPos cell) {
        if (!this.ordered) {
            this.постройка.положил(cell);
        }
    }

    public Постройка постройка() {
        return this.постройка;
    }

    public void вплавьДо(long до) {
        this.вплавьДо = до;
    }

    @Override
    protected boolean плывётПоДелу() {
        return this.level().getGameTime() < this.вплавьДо;
    }

    public void безЛопаты(boolean нельзя) {
        this.безЛопаты = нельзя;
    }

    public boolean подЗемлёйКопает() {
        return this.подЗемлёйКопает;
    }

    private boolean вШахтеКопает() {
        ServerLevel мир;
        Level class_19372;
        return !this.пешком && (class_19372 = this.level()) instanceof ServerLevel && Where.подЗемлёй(мир = (ServerLevel)class_19372, this.blockPosition());
    }

    public void пешком(boolean только) {
        this.пешком = только;
    }

    private boolean подЗемлёйКопатьЕсть() {
        if (this.выбираетсяНаружу()) {
            return true;
        }
        Task дело = this.tasks().current();
        if (дело == null || дело instanceof ПоказываетРуду || дело instanceof Разглядывает || дело instanceof NothingToDo) {
            return false;
        }
        BlockPos цель = this.цельХода();
        return цель != null && this.level().getNearestPlayer((double)цель.getX() + 0.5, (double)цель.getY(), (double)цель.getZ() + 0.5, 8.0, кто -> !кто.isSpectator() && кто.isAlive()) != null;
    }

    @Override
    protected boolean наверхБезКирки(BlockPos from) {
        Level class_19372;
        if (this.естьКирка() || !((class_19372 = this.level()) instanceof ServerLevel)) {
            return false;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        long сейчас = мир.getGameTime();
        if (this.наверхЖдуС >= 0L && сейчас - this.наверхЖдуС > 600L) {
            return false;
        }
        int x = from.getX();
        int z = from.getZ();
        мир.getChunk(x >> 4, z >> 4);
        BlockPos над = new BlockPos(x, мир.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z), z);
        if (Teleport.наверх(this, над)) {
            this.наверхЖдуС = -1L;
            McFriend.LOGGER.info("Боря: выбираюсь наверх, а кирки нет — камень рукой не ломаю: наверх над собой, в {}, дальше пешком", (Object)this.blockPosition().toShortString());
            return true;
        }
        if (this.наверхЖдуС < 0L) {
            this.наверхЖдуС = сейчас;
            McFriend.LOGGER.info("Боря: выбираюсь наверх, а кирки нет — наверх перенестись не вышло (ты видишь или места нет): жду");
        }
        return true;
    }

    public boolean естьКирка() {
        if (BoryaEntity.кирка(this.getMainHandItem()) || BoryaEntity.кирка(this.getOffhandItem())) {
            return true;
        }
        for (int i = 0; i < this.bag().getContainerSize(); ++i) {
            if (!BoryaEntity.кирка(this.bag().getItem(i))) continue;
            return true;
        }
        return false;
    }

    private static boolean кирка(ItemStack s) {
        return s.getItem() instanceof PickaxeItem && !КиркаХозяйки.спрятана(s) && МешокБори.поСилам(s);
    }

    @Override
    protected boolean mustReach() {
        return this.подСебя;
    }

    @Override
    protected boolean послеПоследней() {
        if (!this.подСебя) {
            return false;
        }
        this.подСебя = false;
        if (this.обычныйПусто() || this.давноНеБлиже()) {
            return false;
        }
        if (this.обычныйИсчерпан()) {
            this.круговБезТолку = this.ближеТик() == this.кругБлижеТик ? this.круговБезТолку + 1 : 1;
            this.кругБлижеТик = this.ближеТик();
            if (this.круговБезТолку >= 2) {
                this.круговБезТолку = 0;
                McFriend.LOGGER.info("Боря: поиск обшарил всё, дороги нет и с копанием, второй круг подряд — сдаюсь сразу");
                return false;
            }
        } else {
            this.круговБезТолку = 0;
        }
        McFriend.LOGGER.info("Боря: последняя попытка пути до цели не дала — снова обычный поиск");
        return true;
    }

    @Override
    protected boolean tryHarder(String why) {
        ServerLevel мирПодЗемлёй;
        Level class_19372;
        if (this.пешком) {
            return false;
        }
        if (this.строитьЕслиНет && !this.строить && !this.подСебя) {
            this.строить = true;
            McFriend.LOGGER.info("Боря: {} — пешком к тебе не пройти, строю дорогу", (Object)why);
            return true;
        }
        if (!this.подЗемлёйКопает && !this.подСебя && (class_19372 = this.level()) instanceof ServerLevel && Where.подЗемлёй(мирПодЗемлёй = (ServerLevel)class_19372, this.blockPosition()) && this.подЗемлёйКопатьЕсть()) {
            this.подЗемлёйКопает = true;
            this.digging = true;
            McFriend.LOGGER.info("Боря: {} — под землёй дороги нет: копаю {}, строю тем, что есть, твоё не трогаю", (Object)why, (Object)(this.естьКирка() ? "всё, кроме твоего" : "рукой (земля, песок, гравий)"));
            return true;
        }
        if (this.безЛопаты || this.подСебя) {
            return false;
        }
        if (this.ordered || this.digging) {
            this.подСебя = true;
            McFriend.LOGGER.info("Боря: {} — последняя попытка: копать под себя, без стройки", (Object)why);
            return true;
        }
        if (this.копатьЗаБлоками) {
            this.digging = true;
            McFriend.LOGGER.info("Боря: {} — иду за блоками: прокапываю природное, твоё не трогаю", (Object)why);
            return true;
        }
        if (!this.застрял()) {
            McFriend.LOGGER.info("Боря: {} — но я не застрял, копать не стану", (Object)why);
            return false;
        }
        this.digging = true;
        McFriend.LOGGER.info("Боря: {} — застрял, пробую ещё раз, с лопатой (только природное)", (Object)why);
        return true;
    }

    private boolean застрял() {
        Level мир = this.level();
        Spots.Columns колонны = Spots.of(мир);
        double рост = this.getBbHeight();
        ArrayDeque<BlockPos> очередь = new ArrayDeque<BlockPos>();
        HashSet<BlockPos> были = new HashSet<BlockPos>();
        очередь.add(this.blockPosition());
        были.add(this.blockPosition());
        int[][] стороны = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int[] высоты = new int[]{0, 1, -1, -2, -3};
        while (!очередь.isEmpty()) {
            BlockPos здесь = (BlockPos)очередь.poll();
            block1: for (int[] с : стороны) {
                int z;
                int x = здесь.getX() + с[0];
                if (!колонны.loaded(x, z = здесь.getZ() + с[1])) {
                    return false;
                }
                for (int dy : высоты) {
                    BlockPos туда = new BlockPos(x, здесь.getY() + dy, z);
                    BlockState там = мир.getBlockState(туда);
                    if (Terrain.wet(там) || !Terrain.standable((BlockGetter)мир, туда, рост, там)) continue;
                    if (!были.add(туда)) continue block1;
                    if (были.size() >= 64) {
                        return false;
                    }
                    очередь.add(туда);
                    continue block1;
                }
            }
        }
        return true;
    }

    public void remove(Entity.RemovalReason reason) {
        if (!this.level().isClientSide) {
            OwnLoading.отпустить(this, reason);
            if (reason.shouldDestroy()) {
                this.другойМир.отпустить(this);
            }
        }
        super.remove(reason);
        Panel.forget(this.getId());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.найдиЕды = tag.hasUUID("НайдиЕды") ? tag.getUUID("НайдиЕды") : null;
        this.найдиЕдыС = tag.getLong("НайдиЕдыС");
        this.найдиЕдыЗаМной = tag.getBoolean("НайдиЕдыЗаМной");
        Цветок.убратьИзРуки(this);
        ДержитРыбу.убратьИзРуки(this);
        Получил.убратьИзРуки(this);
        this.цветы.load(tag);
        this.рыба.load(tag);
        this.meters.load(tag);
        this.усталость.load(tag);
        this.обморокСохранён = tag.getBoolean("Обморок");
        this.погиб = tag.getBoolean("Погиб");
        int проводы = tag.getInt("Проводы");
        this.проводить = проводы >= 0 && проводы < Проводить.values().length ? Проводить.values()[проводы] : Проводить.НЕТ;
        this.отказалиПроводить = tag.getBoolean("ПроводыОтказ");
        this.бросили = tag.getBoolean("ПроводыБросили");
        this.замуровал = tag.contains("Замуровал") ? BlockPos.of((long)tag.getLong("Замуровал")) : null;
        this.замуровалКто = tag.hasUUID("ЗамуровалКто") ? tag.getUUID("ЗамуровалКто") : null;
        this.снаряжение.прочитать(tag);
        this.запасБлоков.прочитать(tag);
        this.запасДерева.прочитать(tag, this.level().getGameTime());
        this.запасЖелеза.прочитать(tag);
        this.роща.прочитать(tag, this.level().getGameTime());
        this.заМнойМесто = tag.contains("ЗаМнойМесто") ? BlockPos.of((long)tag.getLong("ЗаМнойМесто")) : null;
        this.заМнойС = tag.getLong("ЗаМнойС");
        this.разбудилиВ = tag.contains("РазбудилиВ") ? Math.min(tag.getLong("РазбудилиВ"), this.level().getGameTime()) : -1L;
        this.разбудилиДоУтра = tag.getBoolean("РазбудилиДоУтра");
        this.разбудилиБезСил = tag.getBoolean("РазбудилиБезСил");
        this.обиделсяДо = tag.contains("ОбиделсяДо") ? Math.min(tag.getLong("ОбиделсяДо"), this.level().getGameTime() + 1200L) : -1L;
        this.обидаЗаСтенуДо = tag.getBoolean("ОбидаЗаСтену") ? this.обиделсяДо : -1L;
        this.ударовВоСне = tag.getInt("УдаровВоСне");
        this.ударыВоСнеС = tag.contains("УдарыВоСнеС") ? Math.min(tag.getLong("УдарыВоСнеС"), this.level().getGameTime()) : -1L;
        ArrayList<BlockPos> нора = new ArrayList<BlockPos>();
        for (long где : tag.getLongArray("НораОткрыть")) {
            нора.add(BlockPos.of((long)где));
        }
        this.нораОткрыть = List.copyOf(нора);
        this.нораСтоя = tag.getBoolean("НораСтоя") && !нора.isEmpty();
        ArrayList<BlockPos> вход = new ArrayList<BlockPos>();
        for (long где : tag.getLongArray("НораВход")) {
            вход.add(BlockPos.of((long)где));
        }
        this.нораВход = нора.isEmpty() ? List.of() : List.copyOf(вход);
        this.notes.load(tag);
        this.diary.load(tag);
        this.дом.load(tag);
        this.кровать.load(tag);
        this.событияДома.load(tag, this.level().getGameTime());
        this.met.load(tag);
        this.said.load(tag, this.level().getGameTime());
        this.дрова = tag.contains("Дрова") ? Request.load(tag.getCompound("Дрова")) : null;
        this.инвентарь.load(tag.getCompound("Инвентарь"));
        this.уДома = tag.getBoolean("УДома");
        this.домойПоКнопке = tag.getBoolean("ДомойПоКнопке");
        this.домойРазошлись = tag.getBoolean("ДомойРазошлись");
        this.поздороваться = tag.getBoolean("Поздороваться");
        this.былРядом = tag.getBoolean("БылРядом");
        this.заМнойДалеко = tag.getBoolean("ЗаМнойДалеко");
        this.пешкомПослеСмерти = tag.getBoolean("ПешкомПослеСмерти");
        this.твоихСмертей = tag.contains("ТвоихСмертей") ? tag.getInt("ТвоихСмертей") : -1;
        this.шахта.load(tag);
        this.свояШахта.load(tag, this.level().getGameTime());
        this.разлука.load(tag);
        this.долгийБег.load(tag);
        this.подЗемлёй.load(tag);
        this.кирка.load(tag);
        this.постройки.load(tag);
        this.другойМир.load(tag);
        this.изЗаписи = true;
        this.голод.load(tag, this.level().getGameTime());
        this.постройка.load(tag);
        this.дуетсяНа = tag.hasUUID("ДуетсяНа") ? tag.getUUID("ДуетсяНа") : null;
        this.дуетсяДо = tag.contains("ДуетсяДо") ? Math.min(tag.getLong("ДуетсяДо"), this.level().getGameTime() + 1200L) : -1L;
        this.дроваОтказ = tag.getString("ДроваОтказ");
        if (tag.contains("Выключатели")) {
            CompoundTag mine = tag.getCompound("Выключатели");
            for (String name : this.switches.keySet()) {
                if (!mine.contains(name)) continue;
                this.switches.put(name, mine.getBoolean(name));
            }
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        this.цветы.save(tag);
        this.рыба.save(tag);
        this.meters.save(tag);
        this.усталость.save(tag);
        tag.putBoolean("Обморок", this.вОбмороке() || this.обморокСохранён);
        tag.putBoolean("Погиб", this.погиб);
        if (this.найдиЕды != null) {
            tag.putUUID("НайдиЕды", this.найдиЕды);
            tag.putLong("НайдиЕдыС", this.найдиЕдыС);
            tag.putBoolean("НайдиЕдыЗаМной", this.найдиЕдыЗаМной);
        }
        tag.putInt("Проводы", this.проводить.ordinal());
        tag.putBoolean("ПроводыОтказ", this.отказалиПроводить);
        tag.putBoolean("ПроводыБросили", this.бросили);
        if (this.замуровал != null) {
            tag.putLong("Замуровал", this.замуровал.asLong());
        }
        if (this.замуровалКто != null) {
            tag.putUUID("ЗамуровалКто", this.замуровалКто);
        }
        this.снаряжение.сохранить(tag);
        this.запасБлоков.сохранить(tag);
        this.запасДерева.сохранить(tag);
        this.запасЖелеза.сохранить(tag);
        this.роща.сохранить(tag);
        if (this.заМнойМесто != null) {
            tag.putLong("ЗаМнойМесто", this.заМнойМесто.asLong());
        }
        tag.putLong("ЗаМнойС", this.заМнойС);
        tag.putLong("РазбудилиВ", this.разбудилиВ);
        tag.putBoolean("РазбудилиДоУтра", this.разбудилиДоУтра);
        tag.putBoolean("РазбудилиБезСил", this.разбудилиБезСил);
        tag.putLong("ОбиделсяДо", this.обиделсяДо);
        tag.putBoolean("ОбидаЗаСтену", this.обиделсяДо == this.обидаЗаСтенуДо);
        tag.putInt("УдаровВоСне", this.ударовВоСне);
        tag.putLong("УдарыВоСнеС", this.ударыВоСнеС);
        tag.putLongArray("НораОткрыть", this.нораОткрыть.stream().mapToLong(BlockPos::asLong).toArray());
        tag.putBoolean("НораСтоя", this.нораСтоя);
        tag.putLongArray("НораВход", this.нораВход.stream().mapToLong(BlockPos::asLong).toArray());
        this.notes.save(tag);
        this.diary.save(tag);
        this.дом.save(tag);
        this.кровать.save(tag);
        this.событияДома.save(tag);
        this.met.save(tag);
        this.said.save(tag);
        if (this.дрова != null) {
            tag.put("Дрова", (Tag)this.дрова.save());
        }
        tag.put("Инвентарь", (Tag)this.инвентарь.save());
        tag.putBoolean("УДома", this.уДома);
        tag.putBoolean("ДомойПоКнопке", this.домойПоКнопке);
        tag.putBoolean("ДомойРазошлись", this.домойРазошлись);
        tag.putBoolean("Поздороваться", this.поздороваться);
        tag.putBoolean("БылРядом", this.былРядом);
        tag.putBoolean("ЗаМнойДалеко", this.заМнойДалеко);
        tag.putBoolean("ПешкомПослеСмерти", this.пешкомПослеСмерти);
        tag.putInt("ТвоихСмертей", this.твоихСмертей);
        this.шахта.save(tag);
        this.свояШахта.save(tag);
        this.разлука.save(tag);
        this.долгийБег.save(tag);
        this.подЗемлёй.save(tag);
        this.кирка.save(tag);
        this.постройки.save(tag);
        this.другойМир.save(tag);
        this.голод.save(tag);
        this.постройка.save(tag);
        if (this.дуетсяНа != null) {
            tag.putUUID("ДуетсяНа", this.дуетсяНа);
            tag.putLong("ДуетсяДо", this.дуетсяДо);
        }
        tag.putString("ДроваОтказ", this.дроваОтказ);
        CompoundTag mine = new CompoundTag();
        for (Map.Entry<String, Boolean> one : this.switches.entrySet()) {
            mine.putBoolean(one.getKey(), one.getValue().booleanValue());
        }
        tag.put("Выключатели", (Tag)mine);
    }

    private static boolean mcfriend$lambda$уДомаПроверить$13(Player п) {
        return !п.isAlive() && !п.isSpectator();
    }

    private static boolean mcfriend$lambda$уДомаПроверить$12(Entity кто) {
        return EntitySelector.NO_SPECTATORS.test(кто) && кто.isAlive();
    }

    static {
        Diary.класс(СКАЗАЛ, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(СКАЗАЛ_ЗВЕРЮ_ИГРОКА, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(СКАЗАЛ_ЗВЕРЮ, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(СКАЗАЛ_ПРО_НЕБО, Diary.Класс.ВПЕЧАТЛЕНИЯ);
        Diary.класс(БРОСИЛ_РАЗГОВОР, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(СКАЗАЛ_ПРО_ГРОХОТ, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(ВЗДРОГНУЛ, Diary.Класс.ОПАСНОСТЬ);
        Diary.класс(ДИНАМИТ_ИГРОКА, Diary.Класс.ТЫ_И_ОН);
        Diary.класс(ПОГИБ, Diary.Класс.ОПАСНОСТЬ);
        УДАР_НЕ_СБИВАЕТ_ДОМОЙ = true;
    }

    public static enum Проводить {
        НЕТ,
        ПРОСИТ,
        ПРОВОЖАЮТ;

    }

    public record Подобрал(ItemStack что, Player от, long когда, long брошено) {
    }

    public record Хочет(Predicate<ItemEntity> что, long до) {
    }
}

