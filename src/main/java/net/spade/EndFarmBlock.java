package net.spade;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.FarmlandWaterManager;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.IPlantable;
import net.minecraftforge.common.PlantType;

/** Vanilla farmland turns into vanilla dirt, so those paths are replaced here. */
public class EndFarmBlock extends FarmBlock {
    public EndFarmBlock(Properties props) {
        super(props);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        return defaultBlockState().canSurvive(ctx.getLevel(), ctx.getClickedPos())
                ? defaultBlockState() : ModBlocks.END_DIRT.get().defaultBlockState();
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) revert(state, level, pos);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        int moisture = state.getValue(MOISTURE);
        if (hasWater(state, level, pos) || level.isRainingAt(pos.above())) {
            if (moisture < 7) level.setBlock(pos, state.setValue(MOISTURE, 7), 2);
        } else if (moisture > 0) {
            level.setBlock(pos, state.setValue(MOISTURE, moisture - 1), 2);
        } else {
            BlockState above = level.getBlockState(pos.above());
            boolean planted = above.getBlock() instanceof IPlantable plant
                    && state.canSustainPlant(level, pos, Direction.UP, plant);
            if (!planted) revert(state, level, pos);
        }
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, float distance) {
        if (!level.isClientSide && ForgeHooks.onFarmlandTrample(level, pos,
                ModBlocks.END_DIRT.get().defaultBlockState(), distance, entity)) {
            revert(state, level, pos);
        }
        entity.causeFallDamage(distance, 1.0F, entity.damageSources().fall());
    }

    @Override
    public boolean canSustainPlant(BlockState state, BlockGetter level, BlockPos pos, Direction facing, IPlantable plant) {
        return plant.getPlantType(level, pos.relative(facing)) == PlantType.CROP
                || super.canSustainPlant(state, level, pos, facing, plant);
    }

    @Override
    public boolean isFertile(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getValue(MOISTURE) > 0;
    }

    private static void revert(BlockState state, Level level, BlockPos pos) {
        level.setBlockAndUpdate(pos, pushEntitiesUp(state, ModBlocks.END_DIRT.get().defaultBlockState(), level, pos));
    }

    private static boolean hasWater(BlockState state, LevelReader level, BlockPos pos) {
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-4, 0, -4), pos.offset(4, 1, 4))) {
            if (state.canBeHydrated(level, pos, level.getFluidState(p), p)) return true;
        }
        return FarmlandWaterManager.hasBlockWaterTicket(level, pos);
    }
}
