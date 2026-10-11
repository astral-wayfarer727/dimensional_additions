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

public class CrimsonFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<CrimsonFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> fillFoliagePlacerFields(instance).apply(instance, CrimsonFoliagePlacer::new));

    public CrimsonFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> getType() {
        return DAFoliagePlacerTypes.CRIMSON_FOLIAGE_PLACER;
    }

    @Override
    protected void generate(TestableWorld world, FoliagePlacer.BlockPlacer placer, Random random, TreeFeatureConfig config,
                            int trunkHeight, FoliagePlacer.TreeNode treeNode, int foliageHeight, int radius, int offset
    ) {
        BlockPos blockPos = treeNode.getCenter().up(offset);
        boolean bl = treeNode.isGiantTrunk();
        if (bl) {
            if (random.nextBoolean()){
                this.generateSquare(world, placer, random, config, blockPos, 2, -7, true);
                this.generateSquare(world, placer, random, config, blockPos, 0, -6, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 4, -5, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -4, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -3, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -2, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 2, true);
            }
            else {
                this.generateSquare(world, placer, random, config, blockPos, 2, -8, true);
                this.generateSquare(world, placer, random, config, blockPos, 0, -7, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 4, -6, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 4, -5, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -4, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -3, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -2, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 1, true);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 2, true);
            }
        } else {
            if (offset == 1){
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -4, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -3, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -2, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -1, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 1, false);
            }
            if (offset == 2){
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -5, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 3, -4, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -3, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -2, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -1, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, 0, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 1, false);
            }
            else {
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -3, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -2, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 2, -1, false);
                this.generateSquare(world, placer, random, config, blockPos, radius + 1, 0, false);
            }
        }
    }

    @Override
    public int getRandomHeight(Random random, int trunkHeight, TreeFeatureConfig config) {
        return 4;
    }

    @Override
    protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return MathHelper.square(dx + 0.5F) + MathHelper.square(dz + 0.5F) > radius * radius;
    }
}
