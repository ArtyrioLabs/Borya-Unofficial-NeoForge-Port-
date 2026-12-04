/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking
 *  net.minecraft.ChatFormatting
 *  net.minecraft.world.Container
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.PickaxeItem
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.util.Mth
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 */
package net.donila.friend.task;

import java.util.List;
import net.donila.friend.McFriend;
import net.donila.friend.entity.BoryaEntity;
import net.donila.friend.item.КиркаХозяйки;
import net.donila.friend.skills.MineProgress;
import net.donila.friend.skills.ОкноШахты;
import net.donila.friend.talk.Lines;
import net.donila.friend.talk.Remark;
import net.donila.friend.task.Gaze;
import net.donila.friend.task.Task;
import net.donila.friend.task.Кирка;
import net.donila.friend.task.ПодЗемлёй;
import net.donila.friend.task.Получил;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.ChatFormatting;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public final class УчитсяКопать
implements Task {
    static final int RANK = 12;
    static final int СМОТРЕТЬ = 15;
    static final int ДОЛЬШЕ = 600;
    private Шаг шаг = Шаг.ДОСТАЁТ;
    private Player ты;
    private int с;
    private boolean кончил;
    private boolean научился;
    private boolean окно;
    private Vec3 рука;
    public static volatile int эффектов;

    @Override
    public String name() {
        return "учится копать";
    }

    @Override
    public String doing() {
        return this.шаг == Шаг.ДОСТАЁТ ? "достаёт кирку хозяйки" : "научился копать";
    }

    @Override
    public int rank() {
        return 12;
    }

    @Override
    public boolean claims(BoryaEntity who) {
        Level class_19372;
        if (who.tasks().current() == this) {
            return !this.кончил;
        }
        if (!Кирка.пораУчиться() || !((class_19372 = who.level()) instanceof ServerLevel)) {
            return false;
        }
        ServerLevel мир = (ServerLevel)class_19372;
        Player ты = Кирка.ты(мир, who, 20.0);
        return Кирка.вместе(мир, who, ты) && ПодЗемлёй.свободен(who) && !who.bubble().говорит() && who.onGround() && !who.isInWater();
    }

    @Override
    public void begin(BoryaEntity who) {
        Player class_16572;
        this.шаг = Шаг.ДОСТАЁТ;
        this.с = who.tickCount;
        this.кончил = false;
        this.научился = false;
        this.окно = false;
        Level class_19372 = who.level();
        if (class_19372 instanceof ServerLevel) {
            ServerLevel мир = (ServerLevel)class_19372;
            class_16572 = Кирка.ты(мир, who, 28.0);
        } else {
            class_16572 = null;
        }
        this.ты = class_16572;
        who.stop();
        ItemStack кирка = УчитсяКопать.найтиКирку(who);
        if (!кирка.isEmpty()) {
            Container class_12632;
            ItemStack вПравой = who.getMainHandItem();
            if (!вПравой.isEmpty() && (class_12632 = who.bag()) instanceof SimpleContainer) {
                SimpleContainer мешок = (SimpleContainer)class_12632;
                ItemStack не = мешок.addItem(вПравой.copy());
                who.setItemInHand(InteractionHand.MAIN_HAND, не.isEmpty() ? ItemStack.EMPTY : не);
            }
            who.setItemSlot(EquipmentSlot.OFFHAND, кирка.copyWithCount(1));
            who.setDropChance(EquipmentSlot.OFFHAND, 0.0f);
            who.показывать(true);
        }
        this.рука = УчитсяКопать.гдеРука(who);
        who.eyes().смотреть(this.рука, false);
        McFriend.LOGGER.info("Боря: учёба кирке — достаю кирку {}", (Object)(кирка.isEmpty() ? "(кирки нет)" : кирка.getHoverName().getString()));
    }

    static ItemStack найтиКирку(BoryaEntity who) {
        ItemStack люба = ItemStack.EMPTY;
        if (КиркаХозяйки.она(who.getMainHandItem())) {
            return who.getMainHandItem();
        }
        if (who.getMainHandItem().getItem() instanceof PickaxeItem) {
            люба = who.getMainHandItem();
        }
        for (int i = 0; i < who.bag().getContainerSize(); ++i) {
            ItemStack s = who.bag().getItem(i);
            if (КиркаХозяйки.она(s)) {
                return s;
            }
            if (!люба.isEmpty() || !(s.getItem() instanceof PickaxeItem)) continue;
            люба = s;
        }
        return люба;
    }

    static Vec3 гдеРука(BoryaEntity who) {
        float угол = who.yBodyRot * ((float)Math.PI / 180);
        double вперёд = 0.55;
        double влево = 0.3;
        return new Vec3(who.getX() - (double)Mth.sin((float)угол) * вперёд + (double)Mth.cos((float)угол) * влево, who.getY() + (double)who.getBbHeight() * 0.58, who.getZ() + (double)Mth.cos((float)угол) * вперёд + (double)Mth.sin((float)угол) * влево);
    }

    @Override
    public void tick(BoryaEntity who) {
        if (this.кончил) {
            return;
        }
        if (who.tickCount - this.с > 600) {
            this.кончил = true;
            return;
        }
        who.eyes().смотреть(this.рука, false);
        if (this.шаг == Шаг.ДОСТАЁТ) {
            if (who.tickCount - this.с >= 15) {
                this.научиться(who);
            }
            return;
        }
        if (!who.bubble().моя(this)) {
            this.открытьОкно(who);
            this.кончил = true;
        }
    }

    private void научиться(BoryaEntity who) {
        Level class_19372;
        this.шаг = Шаг.ГОВОРИТ;
        if (!Кирка.умеет()) {
            if (MineProgress.показСтенки() == null || MineProgress.показУзлы() == null) {
                MineProgress.показать(List.of(), List.of("к1"));
            }
            MineProgress.плюсУровень();
            if (this.ты instanceof ServerPlayer игрок && ServerPlayNetworking.canSend(игрок, ОкноШахты.TYPE)) {
                MineProgress.ждатьПервоеКопание();
            }
        }
        this.научился = true;
        if (who.level() instanceof ServerLevel мир) {
            мир.sendParticles((ParticleOptions)ParticleTypes.HAPPY_VILLAGER, who.getX(), who.getY() + 1.0, who.getZ(), 40, 0.5, 0.9, 0.5, 0.05);
        }
        who.показалУровень();
        if (this.ты != null) {
            this.ты.displayClientMessage((Component)Component.translatable((String)"mcfriend.mine.level", (Object[])new Object[]{MineProgress.уровень()}), true);
            this.ты.playNotifySound(SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.PLAYERS, 1.0f, 1.0f);
            this.ты.playNotifySound((SoundEvent)SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.PLAYERS, 0.8f, 1.0f);
            this.ты.displayClientMessage((Component)Component.translatable((String)"mcfriend.mine.learned").withStyle(ChatFormatting.GREEN), false);
        }
        ++эффектов;
        McFriend.LOGGER.info("Боря: учёба кирке — как новый уровень: искры, звук, строка «уровень шахты {}», зелёная надпись", (Object)MineProgress.уровень());
        McFriend.LOGGER.info("Боря: учёба кирке — научился копать: «Деревянная кирка» открыта, уровень шахты {}, вместе {} мин, руды {}", MineProgress.уровень(), MineProgress.вместеВШахте() / 1200L, MineProgress.рудыУчёбы());
        if (!Remark.сказать(who, Lines.ШАХТА_НАУЧИЛСЯ, this)) {
            this.открытьОкно(who);
            this.кончил = true;
        }
    }

    private void открытьОкно(BoryaEntity who) {
        if (this.окно) {
            return;
        }
        this.окно = true;
        who.кирка().окноЖдёт = false;
        УчитсяКопать.послатьОкно(this.ты);
    }

    static void послатьОкно(Player ты) {
        ServerPlayer игрок;
        if (ты instanceof ServerPlayer && ServerPlayNetworking.canSend((ServerPlayer)(игрок = (ServerPlayer)ты), ОкноШахты.TYPE)) {
            ServerPlayNetworking.send((ServerPlayer)игрок, (CustomPacketPayload)new ОкноШахты());
            McFriend.LOGGER.info("Боря: учёба кирке — окно шахты у тебя");
        }
    }

    @Override
    public boolean done(BoryaEntity who) {
        return this.кончил;
    }

    @Override
    public void end(BoryaEntity who) {
        who.показывать(false);
        Получил.убратьИзРуки(who);
        who.инструментДля(Blocks.COAL_ORE.defaultBlockState());
        Gaze.отпустить(who, this.рука);
        if (this.научился && !this.окно) {
            who.кирка().окноЖдёт = true;
        }
        this.ты = null;
        this.рука = null;
    }

    private static enum Шаг {
        ДОСТАЁТ,
        ГОВОРИТ;

    }
}

