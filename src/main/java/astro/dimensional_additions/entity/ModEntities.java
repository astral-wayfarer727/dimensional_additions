package astro.dimensional_additions.entity;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.entity.custom.BasaltrichEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;


public class ModEntities {

    public static final EntityType<BasaltrichEntity> BASALTRICH = Registry.register(Registries.ENTITY_TYPE, Identifier.of(DimensionalAdditions.MOD_ID, "basaltrich"),
            EntityType.Builder.create(BasaltrichEntity::new, SpawnGroup.CREATURE).dimensions(0.975F, 1.925F).eyeHeight(1.920F).build(RegistryKey.of(RegistryKeys.ENTITY_TYPE,
                    Identifier.of(DimensionalAdditions.MOD_ID, "basaltrich"))));

    public static void registerModEntities() {
        DimensionalAdditions.LOGGER.info("Registering Mod Entities for " + DimensionalAdditions.MOD_ID);
    }
}
