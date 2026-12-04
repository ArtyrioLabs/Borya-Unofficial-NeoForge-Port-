/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.BasePressurePlateBlock
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.ButtonBlock
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.FallingBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Direction.Axis
 *  net.minecraft.core.Direction.AxisDirection
 *  net.minecraft.core.Direction.Plane
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.level.block.InfestedBlock
 *  net.minecraft.world.level.block.LeverBlock
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.block.CampfireBlock
 */
package net.donila.friend.move;

import net.donila.friend.move.Moves;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.InfestedBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.block.CampfireBlock;

public final class Terrain {
    private static final double FULL = 0.99;
    private static final double SHALLOW = 0.4;
    private static final double SIDEWAYS = 0.05;
    public static final int FALLING_STACK = 32;
    public static final double SLIPPERY = 0.61;
    private static final int CLIMB_COLUMN = 64;
    private static final int RANK_PLATE = 0;
    private static final int RANK_LEVER = 1;
    private static final int RANK_BUTTON = 2;
    private static final int RANK_NONE = 3;

    private Terrain() {
    }

    public static boolean passable(BlockGetter level, BlockPos pos) {
        return Terrain.passable(level, pos, level.getBlockState(pos));
    }

    public static boolean passable(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.isAir()) {
            return true;
        }
        if (state.is(BlockTags.CLIMBABLE)) {
            return true;
        }
        if (Terrain.burning(level, pos) || Terrain.hurts(state)) {
            return false;
        }
        if (Terrain.litCampfire(state)) {
            return false;
        }
        if (state.is(Blocks.STONE_PRESSURE_PLATE) && Terrain.tntBelow(level, pos)) {
            return false;
        }
        if (!Terrain.wet(level, pos) && !state.getFluidState().isEmpty()) {
            return false;
        }
        if (Terrain.openableDoor(state)) {
            return true;
        }
        if (Terrain.openableGate(state)) {
            return true;
        }
        return Terrain.top(level, pos, state) < 0.99;
    }

    public static boolean fits(BlockGetter level, BlockPos feet, double height) {
        return Terrain.fits(level, feet, height, level.getBlockState(feet));
    }

    public static boolean fits(BlockGetter level, BlockPos feet, double height, BlockState state) {
        if (Terrain.litCampfire(state)) {
            return false;
        }
        return Terrain.enters(level, feet, Terrain.footHeight(level, feet, state) + height, state);
    }

    public static boolean litCampfire(BlockState state) {
        return state.getBlock() instanceof CampfireBlock && (Boolean)state.getValue((Property)CampfireBlock.LIT) != false;
    }

    public static boolean enters(BlockGetter level, BlockPos feet, double head) {
        return Terrain.enters(level, feet, head, level.getBlockState(feet));
    }

    public static boolean enters(BlockGetter level, BlockPos feet, double head, BlockState feetState) {
        if (!Terrain.passable(level, feet, feetState)) {
            return false;
        }
        int y = feet.getY() + 1;
        while ((double)y < head) {
            BlockPos cell = new BlockPos(feet.getX(), y, feet.getZ());
            BlockState state = level.getBlockState(cell);
            if (Terrain.hurts(state) || Terrain.burning(level, cell)) {
                return false;
            }
            if (!Terrain.wet(level, cell) && !state.getFluidState().isEmpty()) {
                return false;
            }
            if (!Terrain.openableDoor(state) && !state.is(BlockTags.CLIMBABLE) && Terrain.bottom(level, cell, state) < head - (double)y) {
                return false;
            }
            ++y;
        }
        return true;
    }

    public static double footHeight(BlockGetter level, BlockPos feet) {
        return Terrain.footHeight(level, feet, level.getBlockState(feet));
    }

    public static double footHeight(BlockGetter level, BlockPos feet, BlockState state) {
        double inside = Terrain.top(level, feet, state);
        if (inside > 0.0 && inside < 0.99) {
            return (double)feet.getY() + inside;
        }
        double under = Terrain.top(level, feet.below());
        if (under > 1.0) {
            return (double)feet.getY() + (under - 1.0);
        }
        return feet.getY();
    }

    public static boolean supported(BlockGetter level, BlockPos feet) {
        return Terrain.supported(level, feet, level.getBlockState(feet));
    }

    public static boolean unknown(BlockState state) {
        return state.is(Blocks.BARRIER);
    }

    public static boolean supported(BlockGetter level, BlockPos feet, BlockState state) {
        if (Terrain.holds(level, feet, state) && Terrain.top(level, feet, state) < 0.99) {
            return !Terrain.drowned(level, feet, state);
        }
        return Terrain.holds(level, feet.below()) && Terrain.top(level, feet.below()) >= 0.99;
    }

    private static boolean drowned(BlockGetter level, BlockPos feet, BlockState state) {
        BlockPos above = feet.above();
        FluidState water = level.getFluidState(above);
        if (!water.is(FluidTags.WATER)) {
            return false;
        }
        return 1.0 + (double)water.getHeight(level, above) - Terrain.top(level, feet, state) > 0.4;
    }

    private static boolean holds(BlockGetter level, BlockPos pos) {
        return Terrain.holds(level, pos, level.getBlockState(pos));
    }

    private static boolean holds(BlockGetter level, BlockPos pos, BlockState state) {
        if (Terrain.unknown(state)) {
            return false;
        }
        if (state.isAir() || Terrain.hurts(state) || Terrain.burns(state)) {
            return false;
        }
        if (!Terrain.wet(level, pos) && !state.getFluidState().isEmpty()) {
            return false;
        }
        if (state.is(BlockTags.CLIMBABLE)) {
            return false;
        }
        return Terrain.top(level, pos, state) > 0.0;
    }

    public static boolean clearBand(BlockGetter level, BlockPos column, double low, double high) {
        for (int y = (int)Math.floor(low); y <= (int)Math.floor(high); ++y) {
            if (!Terrain.intrudes(level, new BlockPos(column.getX(), y, column.getZ()), low, high)) continue;
            return false;
        }
        return true;
    }

    public static boolean intrudes(BlockGetter level, BlockPos cell, double low, double high) {
        BlockState state = level.getBlockState(cell);
        if (state.isAir()) {
            return false;
        }
        if (Terrain.hurts(state) || Terrain.burning(level, cell)) {
            return true;
        }
        if (!Terrain.wet(level, cell) && !state.getFluidState().isEmpty()) {
            return true;
        }
        if (state.is(BlockTags.CLIMBABLE)) {
            return false;
        }
        return (double)cell.getY() + Terrain.bottom(level, cell, state) < high && (double)cell.getY() + Terrain.top(level, cell, state) > low;
    }

    public static BlockPos footing(BlockGetter level, BlockPos pos, double height) {
        for (int drop = 0; drop <= 2; ++drop) {
            BlockPos cell = pos.below(drop);
            if (!Terrain.standable(level, cell, height)) continue;
            return cell;
        }
        return pos;
    }

    public static boolean standable(BlockGetter level, BlockPos feet, double height) {
        return Terrain.standable(level, feet, height, level.getBlockState(feet));
    }

    public static boolean standable(BlockGetter level, BlockPos feet, double height, BlockState state) {
        if (Terrain.climbable(state) && !Terrain.hanging(level, feet)) {
            return Terrain.fits(level, feet, height, state);
        }
        if (Terrain.wet(state)) {
            if (!Terrain.wet(level, feet.above())) {
                return Terrain.fits(level, feet, height, state);
            }
            return Moves.ВОДА_ЧИНИТЬ && Terrain.подСтруёй(level, feet, state) && Terrain.fits(level, feet, height, state);
        }
        return Terrain.fits(level, feet, height, state) && Terrain.supported(level, feet, state);
    }

    public static boolean подСтруёй(BlockGetter level, BlockPos feet, BlockState state) {
        FluidState тут = state.getFluidState();
        if (!тут.is(FluidTags.WATER) || тут.isSource()) {
            return false;
        }
        FluidState над = level.getFluidState(feet.above());
        if (!над.is(FluidTags.WATER) || над.isSource()) {
            return false;
        }
        BlockPos низ = feet.below();
        BlockState пол = level.getBlockState(низ);
        return !Terrain.wet(пол) && Terrain.holds(level, низ, пол) && Terrain.top(level, низ, пол) >= 0.99;
    }

    public static boolean wet(BlockGetter level, BlockPos pos) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }

    public static boolean wet(BlockState state) {
        return state.getFluidState().is(FluidTags.WATER);
    }

    public static boolean flowing(BlockGetter level, BlockPos pos) {
        Vec3 flow = Terrain.sweep(level, pos);
        return flow.x * flow.x + flow.z * flow.z > 0.0025000000000000005;
    }

    public static Vec3 sweep(BlockGetter level, BlockPos pos) {
        FluidState fluid = level.getFluidState(pos);
        if (!fluid.is(FluidTags.WATER) || fluid.isSource()) {
            return Vec3.ZERO;
        }
        Vec3 flow = fluid.getFlow(level, pos);
        return new Vec3(flow.x, 0.0, flow.z);
    }

    public static boolean burning(BlockGetter level, BlockPos pos) {
        return level.getFluidState(pos).is(FluidTags.LAVA);
    }

    public static boolean surface(BlockGetter level, BlockPos pos) {
        return Terrain.wet(level, pos) && !Terrain.wet(level, pos.above());
    }

    public static boolean pocket(BlockGetter level, BlockPos feet) {
        if (!(level.getBlockState(feet).getBlock() instanceof DoorBlock)) {
            return false;
        }
        if (Terrain.wet(level, feet.above(2))) {
            return true;
        }
        int around = 0;
        for (Direction side : Direction.Plane.HORIZONTAL) {
            if (!Terrain.wet(level, feet.relative(side))) continue;
            ++around;
        }
        return around >= 3;
    }

    public static boolean natural(BlockState state) {
        return state.is(BlockTags.DIRT) || state.is(BlockTags.SAND) || state.is(BlockTags.BASE_STONE_OVERWORLD) || state.is(BlockTags.BASE_STONE_NETHER) || state.is(BlockTags.LEAVES) || state.is(BlockTags.SNOW) || state.is(Blocks.GRAVEL) || state.is(Blocks.CLAY);
    }

    public static boolean leaky(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.is(Blocks.ICE) || state.getBlock() instanceof InfestedBlock) {
            return true;
        }
        if (Terrain.sides(level, pos)) {
            return true;
        }
        BlockPos up = pos.above();
        for (int i = 0; i < 32 && level.getBlockState(up).getBlock() instanceof FallingBlock; ++i) {
            if (Terrain.sides(level, up)) {
                return true;
            }
            up = up.above();
        }
        if (level.getBlockState(up).getBlock() instanceof DoorBlock) {
            BlockPos top = up.above();
            return Terrain.sides(level, up) || Terrain.sides(level, top) || Terrain.leaks(level, top.above(), true);
        }
        return Terrain.leaks(level, up, true);
    }

    private static boolean sides(BlockGetter level, BlockPos pos) {
        return Terrain.leaks(level, pos.east(), false) || Terrain.leaks(level, pos.west(), false) || Terrain.leaks(level, pos.south(), false) || Terrain.leaks(level, pos.north(), false);
    }

    private static boolean leaks(BlockGetter level, BlockPos pos, boolean above) {
        BlockState state = level.getBlockState(pos);
        if (!above && state.getBlock() instanceof FallingBlock && FallingBlock.isFree((BlockState)level.getBlockState(pos.below()))) {
            return true;
        }
        FluidState fluid = state.getFluidState();
        if (fluid.isEmpty()) {
            return false;
        }
        if (above || fluid.isSource()) {
            return true;
        }
        return level.getFluidState(pos.below()).isEmpty();
    }

    public static boolean climbable(BlockGetter level, BlockPos pos) {
        return Terrain.climbable(level.getBlockState(pos));
    }

    public static boolean slippery(BlockGetter level, BlockPos feet) {
        return (double)level.getBlockState(feet.below()).getBlock().getFriction() > 0.61;
    }

    public static boolean climbable(BlockState state) {
        return state.is(BlockTags.CLIMBABLE);
    }

    public static boolean climbTop(BlockGetter level, BlockPos pos) {
        return Terrain.climbSafe(level, pos) && !Terrain.climbable(level, pos.above());
    }

    public static boolean climbFoot(BlockGetter level, BlockPos pos) {
        return Terrain.climbSafe(level, pos) && !Terrain.climbable(level, pos.below());
    }

    public static boolean climbSafe(BlockGetter level, BlockPos pos) {
        return Terrain.climbable(level, pos) && !Terrain.hanging(level, pos);
    }

    public static boolean hanging(BlockGetter level, BlockPos pos) {
        BlockPos foot = pos;
        for (int i = 0; i < 64 && Terrain.climbable(level, foot.below()); ++i) {
            foot = foot.below();
        }
        for (int depth = 0; depth <= 3; ++depth) {
            BlockPos feet = foot.below(depth);
            BlockState state = level.getBlockState(feet);
            if (!Terrain.wet(state) && !Terrain.supported(level, feet, state)) continue;
            return false;
        }
        return true;
    }

    public static BlockPos support(BlockGetter level, BlockPos feet) {
        return Terrain.holds(level, feet) ? feet : feet.below();
    }

    public static double edgeHeight(BlockGetter level, BlockPos pos, Direction from) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return 0.0;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        if (shape.isEmpty()) {
            return 0.0;
        }
        double highest = 0.0;
        boolean reaches = false;
        for (AABB box : shape.toAabbs()) {
            if (!Terrain.touches(box, from)) continue;
            reaches = true;
            highest = Math.max(highest, box.maxY);
        }
        return reaches ? highest : shape.max(Direction.Axis.Y);
    }

    public static double supportReach(BlockGetter level, BlockPos pos, double ux, double uz, double top) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return 0.0;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        if (shape.isEmpty()) {
            return 0.0;
        }
        double furthest = 0.0;
        for (AABB box : shape.toAabbs()) {
            if (box.maxY < top - 1.0E-4) continue;
            double x = (ux > 0.0 ? box.maxX : box.minX) - 0.5;
            double z = (uz > 0.0 ? box.maxZ : box.minZ) - 0.5;
            furthest = Math.max(furthest, x * ux + z * uz);
        }
        return furthest;
    }

    public static double footingReach(BlockGetter level, BlockPos feet, double ux, double uz) {
        BlockPos stands = Terrain.support(level, feet);
        double top = Terrain.footHeight(level, feet) - (double)stands.getY();
        return Terrain.supportReach(level, stands, ux, uz, top);
    }

    public static double supportReach(BlockGetter level, BlockPos pos, double ux, double uz) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return 0.0;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        return shape.isEmpty() ? 0.0 : Terrain.supportReach(level, pos, ux, uz, shape.max(Direction.Axis.Y));
    }

    private static boolean touches(AABB box, Direction side) {
        double edge = 1.0E-4;
        return switch (side) {
            case Direction.NORTH -> {
                if (box.minZ <= edge) {
                    yield true;
                }
                yield false;
            }
            case Direction.SOUTH -> {
                if (box.maxZ >= 1.0 - edge) {
                    yield true;
                }
                yield false;
            }
            case Direction.WEST -> {
                if (box.minX <= edge) {
                    yield true;
                }
                yield false;
            }
            case Direction.EAST -> {
                if (box.maxX >= 1.0 - edge) {
                    yield true;
                }
                yield false;
            }
            default -> true;
        };
    }

    static double top(BlockGetter level, BlockPos pos) {
        return Terrain.top(level, pos, level.getBlockState(pos));
    }

    private static double top(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.isAir()) {
            return 0.0;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        return shape.isEmpty() ? 0.0 : shape.max(Direction.Axis.Y);
    }

    private static double bottom(BlockGetter level, BlockPos pos, BlockState state) {
        if (state.isAir()) {
            return Double.MAX_VALUE;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        return shape.isEmpty() ? Double.MAX_VALUE : shape.min(Direction.Axis.Y);
    }

    public static boolean openableDoor(BlockState state) {
        return state.getBlock() instanceof DoorBlock && DoorBlock.isWoodenDoor((BlockState)state);
    }

    public static boolean door(BlockGetter level, BlockPos pos) {
        return level.getBlockState(pos).getBlock() instanceof DoorBlock;
    }

    public static boolean openableGate(BlockState state) {
        return state.getBlock() instanceof FenceGateBlock;
    }

    public static boolean shutGate(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return Terrain.openableGate(state) && (Boolean)state.getValue((Property)FenceGateBlock.OPEN) == false;
    }

    public static BlockPos mechPos(BlockGetter level, BlockPos door, BlockPos from) {
        if (!Terrain.door(level, door)) {
            return null;
        }
        BlockPos found = null;
        int best = 3;
        for (int dy = 0; dy <= 1; ++dy) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    int rank;
                    BlockPos cell;
                    if (dx == 0 && dz == 0 || !Terrain.onSide(cell = door.offset(dx, dy, dz), from) || (rank = Terrain.rank(level.getBlockState(cell))) == 0 && !cell.equals((Object)from) || rank >= best) continue;
                    best = rank;
                    found = cell;
                }
            }
        }
        return found;
    }

    private static int rank(BlockState state) {
        if (state.getBlock() instanceof BasePressurePlateBlock) {
            return 0;
        }
        if (state.getBlock() instanceof LeverBlock) {
            return 1;
        }
        if (state.getBlock() instanceof ButtonBlock) {
            return 2;
        }
        return 3;
    }

    public static boolean tntBelow(BlockGetter level, BlockPos plate) {
        for (int dy = 1; dy <= 3; ++dy) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    if (!level.getBlockState(plate.offset(dx, -dy, dz)).is(Blocks.TNT)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean plate(BlockState state) {
        return state.getBlock() instanceof BasePressurePlateBlock;
    }

    private static boolean onSide(BlockPos mech, BlockPos from) {
        int dy = mech.getY() - from.getY();
        return Math.abs(mech.getX() - from.getX()) <= 1 && Math.abs(mech.getZ() - from.getZ()) <= 1 && dy >= 0 && dy <= 1;
    }

    public static boolean mechNear(BlockGetter level, BlockPos door) {
        if (!Terrain.door(level, door)) {
            return false;
        }
        for (int dy = 0; dy <= 1; ++dy) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    if (dx == 0 && dz == 0 || !Terrain.mechanism(level.getBlockState(door.offset(dx, dy, dz)))) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean mechanism(BlockState state) {
        return state.getBlock() instanceof BasePressurePlateBlock || state.getBlock() instanceof ButtonBlock || state.getBlock() instanceof LeverBlock;
    }

    public static BlockPos doorTwin(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof DoorBlock)) {
            return null;
        }
        return state.getValue((Property)DoorBlock.HALF) == DoubleBlockHalf.LOWER ? pos.above() : pos.below();
    }

    public static boolean shut(BlockState state) {
        return state.getBlock() instanceof DoorBlock && (Boolean)state.getValue((Property)DoorBlock.OPEN) == false;
    }

    public static boolean doorBars(BlockGetter level, BlockPos cell, Direction side, boolean entering, double width) {
        BlockState state = level.getBlockState(cell);
        if (!(state.getBlock() instanceof DoorBlock)) {
            return false;
        }
        VoxelShape shape = state.getCollisionShape(level, cell);
        if (shape.isEmpty()) {
            return false;
        }
        double half = width / 2.0;
        Direction.Axis aside = side.getClockWise().getAxis();
        if (shape.max(aside) <= 0.5 - half || shape.min(aside) >= 0.5 + half) {
            return false;
        }
        Direction.Axis along = side.getAxis();
        boolean forward = side.getAxisDirection() == Direction.AxisDirection.POSITIVE;
        boolean low = entering == forward;
        double from = low ? 0.0 : 0.5 - half;
        double to = low ? 0.5 + half : 1.0;
        return shape.max(along) > from && shape.min(along) < to;
    }

    public static boolean narrow(BlockGetter level, BlockPos pos) {
        double deep;
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        if (shape.isEmpty()) {
            return false;
        }
        double wide = shape.max(Direction.Axis.X) - shape.min(Direction.Axis.X);
        return Math.min(wide, deep = shape.max(Direction.Axis.Z) - shape.min(Direction.Axis.Z)) < 0.5;
    }

    public static boolean uneven(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return false;
        }
        VoxelShape shape = state.getCollisionShape(level, pos);
        if (shape.isEmpty()) {
            return false;
        }
        double high = shape.max(Direction.Axis.Y);
        for (AABB part : shape.toAabbs()) {
            if (!(part.maxY < high - 1.0E-6)) continue;
            return true;
        }
        return false;
    }

    private static boolean hurts(BlockState state) {
        return state.is(Blocks.COBWEB) || state.is(Blocks.BIG_DRIPLEAF) || state.is(Blocks.SWEET_BERRY_BUSH) || state.is(Blocks.POWDER_SNOW) || state.is(Blocks.FIRE) || state.is(Blocks.SOUL_FIRE) || state.is(Blocks.END_PORTAL) || state.is(Blocks.NETHER_PORTAL) || state.is(Blocks.BUBBLE_COLUMN) || state.is(Blocks.POINTED_DRIPSTONE);
    }

    public static boolean ранит(BlockGetter level, BlockPos cell) {
        BlockState state = level.getBlockState(cell);
        return !state.isAir() && (Terrain.hurts(state) || Terrain.burning(level, cell));
    }

    private static boolean burns(BlockState state) {
        return state.is(Blocks.MAGMA_BLOCK) || state.is(Blocks.CAMPFIRE) || state.is(Blocks.SOUL_CAMPFIRE) || state.is(Blocks.CACTUS) || state.is(Blocks.HONEY_BLOCK);
    }
}

