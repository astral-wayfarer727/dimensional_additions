package astro.dimensional_additions.datagen;

import astro.dimensional_additions.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class DABlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public DABlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(BlockTags.STANDING_SIGNS)
                .add(ModBlocks.PURGENTA_SIGN)
                .add(ModBlocks.ENDURTICA_SIGN);

        valueLookupBuilder(BlockTags.WALL_SIGNS)
                .add(ModBlocks.PURGENTA_WALL_SIGN)
                .add(ModBlocks.ENDURTICA_WALL_SIGN);

        valueLookupBuilder(BlockTags.CEILING_HANGING_SIGNS)
                .add(ModBlocks.PURGENTA_HANGING_SIGN)
                .add(ModBlocks.ENDURTICA_HANGING_SIGN);

        valueLookupBuilder(BlockTags.WALL_HANGING_SIGNS)
                .add(ModBlocks.PURGENTA_WALL_HANGING_SIGN)
                .add(ModBlocks.ENDURTICA_WALL_HANGING_SIGN);

        valueLookupBuilder(BlockTags.WOODEN_SHELVES)
                .add(ModBlocks.PURGENTA_SHELF)
                .add(ModBlocks.ENDURTICA_SHELF);
    }
}
