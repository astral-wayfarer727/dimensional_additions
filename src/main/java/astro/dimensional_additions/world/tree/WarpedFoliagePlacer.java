package astro.dimensional_additions.world.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.foliage.FoliagePlacerType;

public class WarpedFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<WarpedFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).apply(instance, WarpedFoliagePlacer::new));

    public WarpedFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> getType() {
        return DAFoliagePlacerTypes.WARPED_FOLIAGE_PLACER;
    }

    @Override
    protected void generate(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config,
                            int trunkHeight, TreeNode treeNode, int foliageHeight, int radius, int offset
    ) {
        BlockPos blockPos = treeNode.getCenter().up(offset);
        boolean bl = treeNode.isGiantTrunk();
        if (bl) {
            if (random.nextBoolean()){
                this.generateSquare(world, placer, random, config, blockPos, 3, -5, true);
                this.generateSquare(world, placer, random, config, blockPos, 2, -4, true);
                this.generateSquare(world, placer, random, config, blockPos, 0, -3, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 5, -2, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 5, -1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 4, 0, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 1, true);
            }
            else {
                this.generateSquare(world, placer, random, config, blockPos, 2, -5, true);
                this.generateSquare(world, placer, random, config, blockPos, 0, -4, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, -3, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 5, -2, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 4, -1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, true);
            }
        } else {
            if (offset == 1){
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -2, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -1, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, false);
            }
            if (offset == 2){
                this.generateSquare(world, placer, random, config, blockPos, 2, -4, false);
                this.generateSquare(world, placer, random, config, blockPos, 0, -3, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -2, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -1, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 0, false);
            }
            else {
                this.generateSquare(world, placer, random, config, blockPos, 3, 0, false);
            }
        }
    }

    @Override
    public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
        return 2;
    }

    @Override
    protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return MathHelper.square(dx + 0.5F) + MathHelper.square(dz + 0.5F) > radius * radius;
    }
}
