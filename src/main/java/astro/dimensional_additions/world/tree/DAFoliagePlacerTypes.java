package astro.dimensional_additions.world.tree;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.mixin.FoliagePlacerTypeInvoker;
import net.minecraft.world.gen.foliage.FoliagePlacerType;

public class DAFoliagePlacerTypes {

    public static final FoliagePlacerType<?> PURGENTA_FOLIAGE_PLACER = FoliagePlacerTypeInvoker.callRegister(DimensionalAdditions.MOD_ID + ":purgenta_foliage_placer",
            PurgentaFoliagePlacer.CODEC);
    public static final FoliagePlacerType<?> CRIMSON_FOLIAGE_PLACER = FoliagePlacerTypeInvoker.callRegister(DimensionalAdditions.MOD_ID + ":crimson_foliage_placer",
            CrimsonFoliagePlacer.CODEC);
    public static final FoliagePlacerType<?> WARPED_FOLIAGE_PLACER = FoliagePlacerTypeInvoker.callRegister(DimensionalAdditions.MOD_ID + ":warped_foliage_placer",
            WarpedFoliagePlacer.CODEC);

    public static void registerFoliagePlacerTypes() {
        DimensionalAdditions.LOGGER.info("Registering Foliage Placers for " + DimensionalAdditions.MOD_ID);
    }
}
