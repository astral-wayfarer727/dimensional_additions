package astro.dimensional_additions.world.tree;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

public class WarpedFungusTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<WarpedFungusTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).apply(instance,
            WarpedFungusTrunkPlacer::new)
    );

    public WarpedFungusTrunkPlacer(int i, int j, int k) {
        super(i, j, k);
    }


    @Override
    protected TrunkPlacerType<?> getType() {
        return DATrunkPlacerTypes.WARPED_FUNGUS_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.TreeNode> generate(
            TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config
    ) {
        BlockPos blockPos = startPos.down();
        setToDirt(world, replacer, random, blockPos, config);
        setToDirt(world, replacer, random, blockPos.east(), config);
        setToDirt(world, replacer, random, blockPos.south(), config);
        setToDirt(world, replacer, random, blockPos.south().east(), config);
        BlockPos.Mutable mutable = new BlockPos.Mutable();
        Function<BlockState, BlockState> x = state -> state.withIfExists(PillarBlock.AXIS, Direction.Axis.X);
        Function<BlockState, BlockState> z = state -> state.withIfExists(PillarBlock.AXIS, Direction.Axis.Z);

        for (int i = 0; i < height; i++) {
            this.setLog(world, replacer, random, mutable, config, startPos, 0, i, 0);
            this.setLog(world, replacer, random, mutable, config, startPos, 1, i, 0);
            this.setLog(world, replacer, random, mutable, config, startPos, 1, i, 1);
            this.setLog(world, replacer, random, mutable, config, startPos, 0, i, 1);
        }

        BlockPos topNW = startPos.up(height - 1);
        BlockPos topNE = topNW.east();
        BlockPos topSW = topNW.south();
        BlockPos topSE = topNE.south();

        int branchLength = 3;

        for (int b = 1; b <= branchLength; b++) {
            getAndSetState(world, replacer, random, topNW.north(b), config, z);
            getAndSetState(world, replacer, random, topNE.north(b), config, z);
        }
        for (int b = 1; b <= branchLength; b++) {
            getAndSetState(world, replacer, random, topSW.south(b), config, z);
            getAndSetState(world, replacer, random, topSE.south(b), config, z);
        }
        for (int b = 1; b <= branchLength; b++) {
            getAndSetState(world, replacer, random, topNW.west(b), config, x);
            getAndSetState(world, replacer, random, topSW.west(b), config, x);
        }
        for (int b = 1; b <= branchLength; b++) {
            getAndSetState(world, replacer, random, topNE.east(b), config, x);
            getAndSetState(world, replacer, random, topSE.east(b), config, x);
        }

        return ImmutableList.of(new FoliagePlacer.TreeNode(startPos.up(height), 0, true));
    }

    private void setLog(
            TestableWorld world,
            BiConsumer<BlockPos, BlockState> replacer,
            Random random,
            BlockPos.Mutable tmpPos,
            TreeFeatureConfig config,
            BlockPos startPos,
            int dx,
            int dy,
            int dz
    ) {
        tmpPos.set(startPos, dx, dy, dz);
        this.trySetState(world, replacer, random, tmpPos, config);
    }
}
