package astro.dimensional_additions.items;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.blocks.ModBlocks;
import astro.dimensional_additions.blocks.ModFluids;
import astro.dimensional_additions.entity.ModEntities;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;

import java.util.function.Function;

import static net.minecraft.item.Items.BUCKET;

public class ModItems {
    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    public static Item WARPED_WART = register("warped_wart", createBlockItemWithUniqueName(ModBlocks.WARPED_WART_CROP), new Item.Settings());
    public static Item GRIM_SCONCE = register("grim_sconce_item", (properties) -> new VerticallyAttachableBlockItem(ModBlocks.GRIM_SCONCE, ModBlocks.WALL_GRIM_SCONCE, Direction.DOWN,
            properties), new Item.Settings());
    public static Item DRIFT_BERRY = register("drift_berry",
            createBlockItemWithUniqueName(ModBlocks.DRIFT_BERRY_BUSH), new Item.Settings().food(DAFoodComponents.DRIFT_BERRY, DAConsumableComponents.DRIFT_BERRY));
    public static Item NITROGEN_BUCKET = register("nitrogen_bucket",
            settings -> new BucketItem(ModFluids.NITROGEN_STILL, settings), new Item.Settings().recipeRemainder(BUCKET).maxCount(1));
    public static Item ONYX = register("onyx", Item::new, new Item.Settings());
    public static Item GRIMSLAG_PEBBLE = register("grimslag_pebble", Item::new, new Item.Settings());

    public static Item BASALTRICH_SPAWN_EGG = register("basaltrich_spawn_egg", SpawnEggItem::new, new Item.Settings().spawnEgg(ModEntities.BASALTRICH));

    private static Function<Item.Settings, Item> createBlockItemWithUniqueName(Block block) {
        return settings -> new BlockItem(block, settings.useItemPrefixedTranslationKey());
    }

    public static void registerItems() {
        DimensionalAdditions.LOGGER.info("Registering items for " + DimensionalAdditions.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.addAfter(Items.GLOW_BERRIES, ModItems.DRIFT_BERRY);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Items.NETHER_WART, ModItems.WARPED_WART);
            entries.addAfter(Items.SWEET_BERRIES, ModItems.DRIFT_BERRY);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.addAfter(Items.REDSTONE_TORCH, ModItems.GRIM_SCONCE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.addAfter(Items.NETHER_WART, ModItems.WARPED_WART);
            entries.addAfter(Items.GOLDEN_CARROT, ModItems.DRIFT_BERRY);
            entries.addAfter(Items.QUARTZ, ModItems.ONYX);
            entries.addBefore(Items.POPPED_CHORUS_FRUIT, ModItems.GRIMSLAG_PEBBLE);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.addAfter(Items.LAVA_BUCKET, ModItems.NITROGEN_BUCKET);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.SPAWN_EGGS).register(entries -> {
            entries.addBefore(Items.STRIDER_SPAWN_EGG, ModItems.BASALTRICH_SPAWN_EGG);
        });
    }
}
