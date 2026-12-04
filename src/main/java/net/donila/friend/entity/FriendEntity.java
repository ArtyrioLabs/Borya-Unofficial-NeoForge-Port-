/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.SimpleContainer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.goal.FloatGoal
 *  net.minecraft.world.entity.ai.goal.Goal
 *  net.minecraft.world.entity.ai.goal.LookAtPlayerGoal
 *  net.minecraft.world.entity.ai.goal.PanicGoal
 *  net.minecraft.world.entity.ai.goal.RandomLookAroundGoal
 *  net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.ai.goal.WrappedGoal
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.core.HolderLookup.Provider
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.network.protocol.common.custom.CustomPacketPayload
 */
package net.donila.friend.entity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.donila.friend.McFriend;
import net.donila.friend.debug.PathReport;
import net.donila.friend.entity.MineGoal;
import net.donila.friend.entity.PickUpGoal;
import net.donila.friend.entity.SearchGoal;
import net.donila.friend.mind.Mind;
import net.donila.friend.mind.Prompt;
import net.donila.friend.mind.Settings;
import net.donila.friend.perception.Descriptions;
import net.donila.friend.perception.Eyes;
import net.donila.friend.compat.fabric.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class FriendEntity
extends PathfinderMob {
    private static final int LOOK_INTERVAL = 5;
    private final Set<Block> known = new HashSet<Block>();
    private final Mind mind = new Mind();
    private int sinceLastLook = 0;
    private boolean staying = false;
    private final SimpleContainer bag = new SimpleContainer(27);
    private boolean lookRequested = false;
    private BlockPos miningTarget;
    private final Set<BlockPos> spotted = new HashSet<BlockPos>();
    private static final double FORGET_DISTANCE = 24.0;
    private final Set<BlockPos> shelved = new HashSet<BlockPos>();
    private static final int RECHECK_PER_LOOK = 3;
    private static final int SWING_DURATION = 6;
    private Vec3 lastSpot;
    private int stillTicks;
    private int stuckReports;
    private static final int REPORT_INTERVAL = 10;
    private static final double REPORT_RANGE = 64.0;
    private int sinceReport;
    private static final String SEP = System.lineSeparator() + "  ";
    private int sinceExplain;
    private String lastExplained = "";

    public FriendEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setCanPickUpLoot(true);
    }

    protected void registerGoals() {
        this.goalSelector.addGoal(0, (Goal)new FloatGoal((Mob)this));
        this.goalSelector.addGoal(1, (Goal)new PanicGoal((PathfinderMob)this, 1.5));
        this.goalSelector.addGoal(2, (Goal)new PickUpGoal(this));
        this.goalSelector.addGoal(3, (Goal)new MineGoal(this));
        this.goalSelector.addGoal(4, (Goal)new SearchGoal(this){

            @Override
            public boolean canUse() {
                return !FriendEntity.this.staying && super.canUse();
            }
        });
        this.goalSelector.addGoal(5, (Goal)new WaterAvoidingRandomStrollGoal(this, 1.0){

            public boolean canUse() {
                return !FriendEntity.this.staying && !FriendEntity.this.isWorking() && super.canUse();
            }
        });
        this.goalSelector.addGoal(6, (Goal)new LookAtPlayerGoal((Mob)this, Player.class, 8.0f));
        this.goalSelector.addGoal(7, (Goal)new RandomLookAroundGoal((Mob)this));
    }

    protected InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!this.level().isClientSide()) {
            ItemStack offered = player.getItemInHand(hand);
            if (MineGoal.isPickaxe(offered)) {
                ItemStack had = this.getItemBySlot(EquipmentSlot.MAINHAND);
                this.setItemSlot(EquipmentSlot.MAINHAND, offered.copyWithCount(1));
                offered.shrink(1);
                if (!had.isEmpty()) {
                    this.spawnAtLocation(had);
                }
                player.sendSystemMessage((Component)Component.literal((String)"<Друг> Дай сюда. Я попробую этой штукой."));
                return InteractionResult.SUCCESS;
            }
            this.staying = !this.staying;
            this.getNavigation().stop();
            player.sendSystemMessage((Component)Component.literal((String)(this.staying ? "<Друг> Хорошо, стою здесь." : "<Друг> Ладно, пойду побродить.")));
        }
        return InteractionResult.sidedSuccess((boolean)this.level().isClientSide());
    }

    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    public void tick() {
        super.tick();
        if (this.swinging) {
            ++this.swingTime;
            if (this.swingTime >= 6) {
                this.swingTime = 0;
                this.swinging = false;
            }
        } else {
            this.swingTime = 0;
        }
        this.attackAnim = (float)this.swingTime / 6.0f;
    }

    private void watchForFreeze() {
        Vec3 here = this.position();
        this.stillTicks = this.lastSpot != null && here.distanceToSqr(this.lastSpot) < 0.01 ? ++this.stillTicks : 0;
        this.lastSpot = here;
        if (this.stillTicks < 60 || this.stillTicks % 60 != 0 || this.stuckReports > 12) {
            return;
        }
        ++this.stuckReports;
        StringBuilder running = new StringBuilder();
        for (WrappedGoal w : this.goalSelector.getAvailableGoals()) {
            if (!w.isRunning()) continue;
            running.append(w.getGoal().getClass().getSimpleName()).append('(').append(w.getPriority()).append(") ");
        }
        String mine = this.miningTarget == null ? "нет" : this.miningTarget.toShortString() + " дист=" + String.format("%.1f", this.getEyePosition().distanceTo(Vec3.atCenterOf((Vec3i)this.miningTarget))) + " путь=" + this.canWalkTo(this.miningTarget);
        McFriend.LOGGER.info("ЗАЛИП {}с | цели: {}| руда: {} | навигация: done={} stuck={} цель={} | отложено={}", this.stillTicks / 20, running, mine, this.getNavigation().isDone(), this.getNavigation().isStuck(), this.getNavigation().getTargetPos(), this.shelved.size());
    }

    private void reportPaths() {
        if (!Settings.get().showPaths || ++this.sinceReport < 10) {
            return;
        }
        this.sinceReport = 0;
        Level class_19372 = this.level();
        if (!(class_19372 instanceof ServerLevel)) {
            return;
        }
        ServerLevel server = (ServerLevel)class_19372;
        BlockPos nearestBad = null;
        double best = Double.MAX_VALUE;
        for (BlockPos pos : this.shelved) {
            double d = this.distanceToSqr(Vec3.atCenterOf((Vec3i)pos));
            if (!(d < best)) continue;
            best = d;
            nearestBad = pos;
        }
        Path deadEnd = nearestBad == null ? null : this.getNavigation().createPath(nearestBad, 0);
        Path walking = this.getNavigation().getPath();
        ArrayList<BlockPos> rejected = new ArrayList<BlockPos>(this.shelved);
        ArrayList<BlockPos> queued = new ArrayList<BlockPos>();
        for (BlockPos pos : this.spotted) {
            if (this.shelved.contains(pos) || pos.equals((Object)this.miningTarget)) continue;
            queued.add(pos);
        }
        PathReport report = new PathReport(this.getId(), PathReport.pointsOf(walking), walking == null ? 0 : walking.getNextNodeIndex(), PathReport.pointsOf(deadEnd), this.miningTarget, rejected, queued);
        for (ServerPlayer player : server.players()) {
            if (!(player.distanceToSqr((Entity)this) < 4096.0)) continue;
            ServerPlayNetworking.send((ServerPlayer)player, (CustomPacketPayload)report);
        }
    }

    protected void customServerAiStep() {
        super.customServerAiStep();
        this.watchForFreeze();
        this.reportPaths();
        Player nearby = this.level().getNearestPlayer((Entity)this, Settings.get().hearingRange);
        String answer = this.mind.take();
        if (answer != null && nearby != null) {
            this.speak(nearby, answer);
        }
        if (++this.sinceLastLook < 5 && !this.lookRequested) {
            return;
        }
        this.sinceLastLook = 0;
        this.lookRequested = false;
        Eyes.Sighting fresh = null;
        List<Eyes.Sighting> seen = Eyes.look(this);
        for (Eyes.Sighting sighting : seen) {
            this.spotted.add(sighting.pos());
            if (this.known.contains(sighting.block()) || fresh != null && !(sighting.distance() < fresh.distance())) continue;
            fresh = sighting;
        }
        this.miningTarget = this.pickMiningTarget();
        this.explain(seen, this.miningTarget);
        if (fresh == null || nearby == null || this.mind.isThinking()) {
            return;
        }
        if (!Settings.get().enabled) {
            return;
        }
        this.known.add(fresh.block());
        boolean bright = this.level().getMaxLocalRawBrightness(this.blockPosition()) >= 8;
        String situation = Prompt.noticed(fresh, bright);
        if (!this.mind.ask(nearby.getName().getString(), null, situation)) {
            this.speak(nearby, "Слушай, тут " + Descriptions.of(fresh.block()) + ". Что это?");
        }
    }

    public boolean wantsToPickUp(ItemStack stack) {
        return this.bag.canAddItem(stack);
    }

    public void collect(ItemEntity item) {
        this.pickUpItem(item);
    }

    protected void pickUpItem(ItemEntity item) {
        ItemStack stack = item.getItem();
        ItemStack left = this.bag.addItem(stack.copy());
        if (left.getCount() == stack.getCount()) {
            return;
        }
        this.onItemPickup(item);
        this.take((Entity)item, stack.getCount() - left.getCount());
        this.playSound(SoundEvents.ITEM_PICKUP, 0.2f, 1.6f);
        if (left.isEmpty()) {
            item.discard();
        } else {
            item.setItem(left);
        }
    }

    public SimpleContainer getBag() {
        return this.bag;
    }

    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.put("Bag", (Tag)this.bag.createTag((HolderLookup.Provider)this.registryAccess()));
    }

    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.bag.fromTag(tag.getList("Bag", 10), (HolderLookup.Provider)this.registryAccess());
    }

    public void requestLook() {
        this.lookRequested = true;
    }

    public boolean isWorking() {
        return this.hasPickaxe();
    }

    public boolean hasPickaxe() {
        return MineGoal.isPickaxe(this.getItemBySlot(EquipmentSlot.MAINHAND));
    }

    public BlockPos getMiningTarget() {
        return this.miningTarget;
    }

    private BlockPos pickMiningTarget() {
        this.spotted.removeIf(pos -> !Eyes.isOre(this.level().getBlockState(pos)) || this.distanceToSqr(Vec3.atCenterOf((Vec3i)pos)) > 576.0);
        this.shelved.retainAll(this.spotted);
        ArrayList<BlockPos> candidates = new ArrayList<BlockPos>(this.spotted);
        candidates.sort(Comparator.comparingDouble(p -> this.distanceToSqr(Vec3.atCenterOf((Vec3i)p))));
        int rechecked = 0;
        for (BlockPos pos2 : candidates) {
            if (this.shelved.contains(pos2)) {
                if (rechecked >= 3) continue;
                ++rechecked;
                if (!this.canWalkTo(pos2)) continue;
                this.shelved.remove(pos2);
            }
            return pos2;
        }
        return null;
    }

    public Set<BlockPos> getSpotted() {
        return this.spotted;
    }

    public boolean isShelved(BlockPos pos) {
        return this.shelved.contains(pos);
    }

    public void forgetMiningTarget(BlockPos pos) {
        if (pos != null) {
            this.shelved.add(pos.immutable());
        }
        this.miningTarget = null;
    }

    public void onMined(BlockPos pos) {
        this.shelved.remove(pos);
        this.spotted.remove(pos);
        this.miningTarget = null;
    }

    public boolean canWalkTo(BlockPos pos) {
        if (this.getEyePosition().distanceTo(Vec3.atCenterOf((Vec3i)pos)) <= 3.2) {
            return true;
        }
        Path path = this.getNavigation().createPath(pos, 1);
        return path != null && path.canReach();
    }

    private void explain(List<Eyes.Sighting> seen, BlockPos chosen) {
        if (!Settings.get().explain || ++this.sinceExplain < 20) {
            return;
        }
        this.sinceExplain = 0;
        if (seen.isEmpty()) {
            this.lastExplained = "";
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (!this.hasPickaxe()) {
            sb.append("нет кирки — не копает вообще. ");
        }
        for (Eyes.Sighting s : seen) {
            String name = BuiltInRegistries.BLOCK.getKey(s.block()).getPath();
            sb.append(SEP).append(name).append(' ').append(s.pos().toShortString()).append(" в ").append(String.format("%.1f", s.distance())).append(" бл — ");
            if (this.shelved.contains(s.pos())) {
                sb.append("ОТЛОЖЕНА: дороги не было, жду появления");
                continue;
            }
            if (!this.canWalkTo(s.pos())) {
                sb.append("НЕ ДОЙТИ: путь не строится");
                continue;
            }
            if (s.pos().equals((Object)chosen)) {
                sb.append("ЦЕЛЬ — иду копать");
                continue;
            }
            sb.append("годна, но есть ближе");
        }
        String text = sb.toString();
        if (text.equals(this.lastExplained)) {
            return;
        }
        this.lastExplained = text;
        McFriend.LOGGER.info("ВИЖУ РУДУ: {}", (Object)text);
    }

    private void speak(Player listener, String line) {
        listener.sendSystemMessage((Component)Component.literal((String)("<Друг> " + line)));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.25);
    }
}

