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
    public static final Identifier PURGENTA = Identifier.of(DimensionalAdditions.MOD_ID, "purgenta");
    public static final Identifier ENDURTICA = Identifier.of(DimensionalAdditions.MOD_ID, "endurtica");

    public static Item register(String name, Function<Item.Settings, Item> itemFactory, Item.Settings settings) {
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, name));
        Item item = itemFactory.apply(settings.registryKey(itemKey));
        Registry.register(Registries.ITEM, itemKey, item);
        return item;
    }

    //Wood Related (no boats to match the Nether Wood, although maybe in the future have End Wood Boats that can float in Nitrogen? Too complicated for me rn tho)
    public static final SignItem PURGENTA_SIGN = new SignItem(
            ModBlocks.PURGENTA_SIGN,
            ModBlocks.PURGENTA_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, "purgenta_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final SignItem ENDURTICA_SIGN = new SignItem(
            ModBlocks.ENDURTICA_SIGN,
            ModBlocks.ENDURTICA_WALL_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, "endurtica_sign")))
                    .useBlockPrefixedTranslationKey());

    public static final HangingSignItem PURGENTA_HANGING_SIGN = new HangingSignItem(
            ModBlocks.PURGENTA_HANGING_SIGN,
            ModBlocks.PURGENTA_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, "purgenta_hanging_sign")))
                    .useBlockPrefixedTranslationKey());
    public static final HangingSignItem ENDURTICA_HANGING_SIGN = new HangingSignItem(
            ModBlocks.ENDURTICA_HANGING_SIGN,
            ModBlocks.ENDURTICA_WALL_HANGING_SIGN,
            new Item.Settings().maxCount(16)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(DimensionalAdditions.MOD_ID, "endurtica_hanging_sign")))
                    .useBlockPrefixedTranslationKey());

    //Simple Items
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

        Registry.register(
                Registries.ITEM,
                Identifier.of(DimensionalAdditions.MOD_ID, "purgenta_sign"),
                PURGENTA_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(DimensionalAdditions.MOD_ID, "endurtica_sign"),
                ENDURTICA_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(DimensionalAdditions.MOD_ID, "purgenta_hanging_sign"),
                PURGENTA_HANGING_SIGN
        );
        Registry.register(
                Registries.ITEM,
                Identifier.of(DimensionalAdditions.MOD_ID, "endurtica_hanging_sign"),
                ENDURTICA_HANGING_SIGN
        );

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.addAfter(Items.GLOW_BERRIES, ModItems.DRIFT_BERRY);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Items.NETHER_WART, ModItems.WARPED_WART);
            entries.addAfter(Items.SWEET_BERRIES, ModItems.DRIFT_BERRY);
        });

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {
            entries.addAfter(Items.REDSTONE_TORCH, ModItems.GRIM_SCONCE);
            entries.addAfter(Items.WARPED_HANGING_SIGN, ModItems.PURGENTA_SIGN, ModItems.PURGENTA_HANGING_SIGN);
            entries.addAfter(ModItems.PURGENTA_HANGING_SIGN, ModItems.ENDURTICA_SIGN, ModItems.ENDURTICA_HANGING_SIGN);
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
