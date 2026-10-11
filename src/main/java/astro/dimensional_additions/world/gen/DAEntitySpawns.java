package astro.dimensional_additions.world.gen;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.entity.ModEntities;
import astro.dimensional_additions.entity.custom.BasaltrichEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.util.Identifier;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class DAEntitySpawns {
    public static void addSpawns()  {
        BiomeModifications.create(Identifier.of(DimensionalAdditions.MOD_ID, "replace_strider_spawns")).add(ModificationPhase.REMOVALS,
                BiomeSelectors.includeByKey(BiomeKeys.NETHER_WASTES, BiomeKeys.SOUL_SAND_VALLEY, BiomeKeys.CRIMSON_FOREST, BiomeKeys.WARPED_FOREST, BiomeKeys.BASALT_DELTAS),
                context -> context.getSpawnSettings().removeSpawnsOfEntityType(EntityType.STRIDER));

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(BiomeKeys.NETHER_WASTES, BiomeKeys.SOUL_SAND_VALLEY, BiomeKeys.CRIMSON_FOREST, BiomeKeys.WARPED_FOREST, BiomeKeys.BASALT_DELTAS),
                SpawnGroup.CREATURE, ModEntities.BASALTRICH, 30, 1, 2);

        SpawnRestriction.register(ModEntities.BASALTRICH, SpawnLocationTypes.IN_LAVA, Heightmap.Type.OCEAN_FLOOR_WG, BasaltrichEntity::canSpawn);
    }
}
