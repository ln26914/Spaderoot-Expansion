package net.spade;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;

public class TillableBlock extends Block {
    private final boolean coarse;

    public TillableBlock(Properties props, boolean coarse) {
        super(props);
        this.coarse = coarse;
    }

    @Override
    public BlockState getToolModifiedState(BlockState state, UseOnContext ctx, ToolAction action, boolean simulate) {
        if (action == ToolActions.HOE_TILL && ctx.getClickedFace() != Direction.DOWN
                && ctx.getLevel().getBlockState(ctx.getClickedPos().above()).isAir()) {
            return (coarse ? ModBlocks.END_DIRT : ModBlocks.END_FARMLAND).get().defaultBlockState();
        }
        return super.getToolModifiedState(state, ctx, action, simulate);
    }
}
