package astro.dimensional_additions.world.tree;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.mixin.TrunkPlacerTypeInvoker;
import net.minecraft.world.gen.trunk.TrunkPlacerType;

public class DATrunkPlacerTypes {
    public static final TrunkPlacerType<?> CRIMSON_FUNGUS_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(DimensionalAdditions.MOD_ID + ":crimson_fungus_trunk_placer",
            CrimsonFungusTrunkPlacer.CODEC);
    public static final TrunkPlacerType<?> WARPED_FUNGUS_TRUNK_PLACER = TrunkPlacerTypeInvoker.callRegister(DimensionalAdditions.MOD_ID + ":warped_fungus_trunk_placer",
            WarpedFungusTrunkPlacer.CODEC);

    public static void registerTrunkPlacerTypes() {
        DimensionalAdditions.LOGGER.info("Registering Trunk Placers for " + DimensionalAdditions.MOD_ID);
    }
}
