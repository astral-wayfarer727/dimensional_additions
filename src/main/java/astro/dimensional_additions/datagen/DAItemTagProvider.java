package astro.dimensional_additions.datagen;

import astro.dimensional_additions.blocks.ModBlocks;
import astro.dimensional_additions.items.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;

import java.util.concurrent.CompletableFuture;

public class DAItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public DAItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup registries) {
        valueLookupBuilder(ItemTags.SIGNS)
                .add(ModItems.PURGENTA_SIGN)
                .add(ModItems.ENDURTICA_SIGN);
        valueLookupBuilder(ItemTags.HANGING_SIGNS)
                .add(ModItems.PURGENTA_HANGING_SIGN)
                .add(ModItems.ENDURTICA_HANGING_SIGN);

        valueLookupBuilder(ItemTags.WOODEN_SHELVES)
                .add(Item.fromBlock(ModBlocks.PURGENTA_SHELF))
                .add(Item.fromBlock(ModBlocks.ENDURTICA_SHELF));
    }
}
