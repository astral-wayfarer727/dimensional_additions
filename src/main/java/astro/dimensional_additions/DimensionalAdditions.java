package astro.dimensional_additions;

import astro.dimensional_additions.blocks.ModBlocks;
import astro.dimensional_additions.blocks.ModFluids;
import astro.dimensional_additions.entity.ModEntities;
import astro.dimensional_additions.entity.custom.BasaltrichEntity;
import astro.dimensional_additions.items.ModItems;
import astro.dimensional_additions.particles.DAParticles;
import astro.dimensional_additions.potion.DAPotions;
import astro.dimensional_additions.world.DAFeatureGeneration;
import astro.dimensional_additions.world.gen.DAEntitySpawns;
import astro.dimensional_additions.world.gen.DAWorldGeneration;
import astro.dimensional_additions.world.tree.DAFoliagePlacerTypes;
import astro.dimensional_additions.world.tree.DATrunkPlacerTypes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.block.Blocks;
import net.minecraft.block.LeavesBlock;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DimensionalAdditions implements ModInitializer {
	public static final String MOD_ID = "dimensional_additions";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModBlocks.registerBlocks();
		ModItems.registerItems();
		ModFluids.registerFluids();
		ModEntities.registerModEntities();
		DAPotions.registerPotions();
		DAParticles.registerParticles();
		DAFeatureGeneration.generatePlacedFeatures();
		DAWorldGeneration.generateDAWorldGen();
		DAEntitySpawns.addSpawns();
		DAFoliagePlacerTypes.registerFoliagePlacerTypes();
		DATrunkPlacerTypes.registerTrunkPlacerTypes();

		FabricDefaultAttributeRegistry.register(ModEntities.BASALTRICH, BasaltrichEntity.createBasaltrichAttributes());

		StrippableBlockRegistry.register(ModBlocks.PURGENTA_LOG, ModBlocks.STRIPPED_PURGENTA_LOG);
		StrippableBlockRegistry.register(ModBlocks.PURGENTA_WOOD, ModBlocks.STRIPPED_PURGENTA_WOOD);
		StrippableBlockRegistry.register(ModBlocks.ENDURTICA_LOG, ModBlocks.STRIPPED_ENDURTICA_LOG);
		StrippableBlockRegistry.register(ModBlocks.ENDURTICA_WOOD, ModBlocks.STRIPPED_ENDURTICA_WOOD);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_WOOD, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ENDURTICA_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ENDURTICA_WOOD, 5, 5);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_PLANKS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_STAIRS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_SLAB, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_FENCE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_FENCE_GATE, 5, 20);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ENDURTICA_LEAVES, 30, 60);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.FLOWERING_ENDURTICA_LEAVES, 30, 60);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_WOOD, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_PURGENTA_LOG, 5, 5);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_PURGENTA_WOOD, 5, 5);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_PLANKS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_STAIRS, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_SLAB, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_FENCE, 5, 20);
		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_FENCE_GATE, 5, 20);

		FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PURGENTA_LEAVES, 30, 60);

		CompostingChanceRegistry.INSTANCE.add(ModItems.DRIFT_BERRY, 0.25F);

		FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
			builder.registerPotionRecipe(Potions.AWKWARD, ModItems.DRIFT_BERRY, DAPotions.LOW_GRAVITY);
			builder.registerPotionRecipe(DAPotions.LOW_GRAVITY, Items.REDSTONE, DAPotions.LONG_LOW_GRAVITY);
			builder.registerPotionRecipe(DAPotions.LOW_GRAVITY, Items.GLOWSTONE_DUST, DAPotions.STRONG_LOW_GRAVITY);

			builder.registerPotionRecipe(DAPotions.LOW_GRAVITY, Items.FERMENTED_SPIDER_EYE, DAPotions.HIGH_GRAVITY);
			builder.registerPotionRecipe(DAPotions.LONG_LOW_GRAVITY, Items.FERMENTED_SPIDER_EYE, DAPotions.LONG_HIGH_GRAVITY);
			builder.registerPotionRecipe(DAPotions.STRONG_LOW_GRAVITY, Items.FERMENTED_SPIDER_EYE, DAPotions.STRONG_HIGH_GRAVITY);

			builder.registerPotionRecipe(Potions.AWKWARD, Item.fromBlock(ModBlocks.SEDUM), DAPotions.RESISTANCE);
			builder.registerPotionRecipe(DAPotions.RESISTANCE, Items.REDSTONE, DAPotions.LONG_RESISTANCE);
			builder.registerPotionRecipe(DAPotions.RESISTANCE, Items.GLOWSTONE_DUST, DAPotions.STRONG_RESISTANCE);

			builder.registerPotionRecipe(DAPotions.RESISTANCE, Items.FERMENTED_SPIDER_EYE, Potions.WEAKNESS);
			builder.registerPotionRecipe(DAPotions.LONG_RESISTANCE, Items.FERMENTED_SPIDER_EYE, Potions.LONG_WEAKNESS);

			for (RegistryEntry<Potion> entry : Registries.POTION.getIndexedEntries()) {

				// Skip the water bottle itself to prevent a loop or redundant recipes
				if (entry.matchesKey(Potions.WATER.getKey().orElseThrow())) {
					continue;
				}

				// Dynamically register a recipe turning the given potion back to water
				builder.registerPotionRecipe(entry, ModItems.WARPED_WART, Potions.WATER);
			}
		});

		UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
			var blockState = world.getBlockState(hitResult.getBlockPos());
			var heldItem = player.getStackInHand(hand);

			if (heldItem.isOf(Items.BONE_MEAL) && blockState.isOf(ModBlocks.CRIMSON_CAP)) {

				if (!world.isClient()) {
					world.setBlockState(hitResult.getBlockPos(), ModBlocks.CRIMSON_BUDDING_SHROOMLIGHT.getDefaultState().with(LeavesBlock.PERSISTENT, true));

					world.syncWorldEvent(2005, hitResult.getBlockPos(), 0);
					world.playSound(null, hitResult.getBlockPos(), SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);

					if (!player.getAbilities().creativeMode) {
						heldItem.decrement(1);
					}
				}
				return ActionResult.SUCCESS;
			}
			if (heldItem.isOf(Items.BONE_MEAL) && blockState.isOf(ModBlocks.WARPED_CAP)) {

				if (!world.isClient()) {
					world.setBlockState(hitResult.getBlockPos(), ModBlocks.WARPED_BUDDING_SHROOMLIGHT.getDefaultState().with(LeavesBlock.PERSISTENT, true));

					world.syncWorldEvent(2005, hitResult.getBlockPos(), 0);
					world.playSound(null, hitResult.getBlockPos(), SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);

					if (!player.getAbilities().creativeMode) {
						heldItem.decrement(1);
					}
				}
				return ActionResult.SUCCESS;
			}
			if (heldItem.isOf(Items.BONE_MEAL) && (blockState.isOf(ModBlocks.CRIMSON_BUDDING_SHROOMLIGHT)) || (blockState.isOf(ModBlocks.WARPED_BUDDING_SHROOMLIGHT))) {

				if (!world.isClient()) {
					world.setBlockState(hitResult.getBlockPos(), Blocks.SHROOMLIGHT.getDefaultState());

					world.syncWorldEvent(2005, hitResult.getBlockPos(), 0);
					world.playSound(null, hitResult.getBlockPos(), SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS, 1.0F, 1.0F);

					if (!player.getAbilities().creativeMode) {
						heldItem.decrement(1);
					}
				}
				return ActionResult.SUCCESS;
			}
			return ActionResult.PASS;
		});
	}
}