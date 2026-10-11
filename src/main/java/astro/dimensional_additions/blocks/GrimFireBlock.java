package astro.dimensional_additions.blocks;

import astro.dimensional_additions.tags.DATags;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.*;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.ScheduledTickView;

public class GrimFireBlock extends AbstractFireBlock {
    public static final MapCodec<GrimFireBlock> CODEC = createCodec(GrimFireBlock::new);

    @Override
    public MapCodec<GrimFireBlock> getCodec() {
        return CODEC;
    }

    public GrimFireBlock(AbstractBlock.Settings settings) {
        super(settings, 3.0F);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(
            BlockState state,
            WorldView world,
            ScheduledTickView tickView,
            BlockPos pos,
            Direction direction,
            BlockPos neighborPos,
            BlockState neighborState,
            Random random
    ) {
        return this.canPlaceAt(state, world, pos) ? this.getDefaultState() : Blocks.AIR.getDefaultState();
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return isGrimBase(world.getBlockState(pos.down()));
    }

    public static boolean isGrimBase(BlockState state) {
        return state.isIn(DATags.Blocks.GRIM_FIRE_BASE_BLOCKS);
    }

    @Override
    protected boolean isFlammable(BlockState state) {
        return true;
    }
}
