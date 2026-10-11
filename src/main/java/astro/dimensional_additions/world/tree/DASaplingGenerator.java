package astro.dimensional_additions.world.tree;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.world.DAConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;

import java.util.Optional;

public class DASaplingGenerator {
    public static final SaplingGenerator NEW_CRIMSON = new SaplingGenerator(
            DimensionalAdditions.MOD_ID + ":new_crimson",
            0.05F,
            Optional.of(DAConfiguredFeatures.LARGE_CRIMSON_KEY),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.CRIMSON_FUNGUS_PLANTED),
            Optional.of(DAConfiguredFeatures.SMALL_CRIMSON_KEY),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_WARPED = new SaplingGenerator(
            DimensionalAdditions.MOD_ID + ":new_warped",
            0.05F,
            Optional.of(DAConfiguredFeatures.LARGE_WARPED_KEY),
            Optional.empty(),
            Optional.of(TreeConfiguredFeatures.WARPED_FUNGUS_PLANTED),
            Optional.of(DAConfiguredFeatures.SMALL_WARPED_KEY),
            Optional.empty(),
            Optional.empty()
    );

    public static final SaplingGenerator ENDURTICA = new SaplingGenerator(
            DimensionalAdditions.MOD_ID + ":endurtica",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(DAConfiguredFeatures.ENDURTICA_KEY),
            Optional.of(DAConfiguredFeatures.ENDURTICA_RARE_KEY),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator PURGENTA = new SaplingGenerator(
            DimensionalAdditions.MOD_ID + ":purgenta",
            0.1F,
            Optional.of(DAConfiguredFeatures.PURGENTA_KEY),
            Optional.of(DAConfiguredFeatures.PURGENTA_RARE_KEY),
            Optional.of(DAConfiguredFeatures.SMALL_PURGENTA_KEY),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
}
