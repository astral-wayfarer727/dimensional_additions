package astro.dimensional_additions;

import astro.dimensional_additions.blocks.ModBlocks;
import astro.dimensional_additions.blocks.ModFluids;
import astro.dimensional_additions.entity.ModEntities;
import astro.dimensional_additions.entity.client.Basaltrich.BasaltrichModel;
import astro.dimensional_additions.entity.client.Basaltrich.BasaltrichRenderer;
import astro.dimensional_additions.entity.client.ModEntityModelLayers;
import astro.dimensional_additions.particles.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.particle.AbstractSlowingParticle;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.util.Identifier;

public class DimensionalAdditionsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.putBlock(ModBlocks.WARPED_WART_CROP, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.GRIM_FIRE, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.GRIM_SCONCE, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.WALL_GRIM_SCONCE, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.GLOWSTONE_CLUSTER, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.SMALL_GLOWSTONE_BUD, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.MEDIUM_GLOWSTONE_BUD, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.LARGE_GLOWSTONE_BUD, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.ENDURTICA_SAPLING, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PURGENTA_SAPLING, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.POTTED_ENDURTICA_SAPLING, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.POTTED_PURGENTA_SAPLING, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.ENDURTICA_DOOR, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.ENDURTICA_TRAPDOOR, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PURGENTA_DOOR, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.ENDURTICA_LEAVES, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PURGENTA_LEAVES, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.ROSE_SHOOT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.TALL_ROSE_SHOOT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.ENDURTICA_ROOTS, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.VERDANT_SHOOT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.TALL_VERDANT_SHOOT, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.VERDANT_SHOOT_BLOOM, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.DRIFT_BERRY_BUSH, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.SEDUM, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.POTTED_SEDUM, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.PYGMY_CHORUS, BlockRenderLayer.CUTOUT);
        BlockRenderLayerMap.putBlock(ModBlocks.POTTED_PYGMY_CHORUS, BlockRenderLayer.CUTOUT);

        BlockRenderLayerMap.putBlock(ModBlocks.NITROGEN, BlockRenderLayer.TRANSLUCENT);
        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.NITROGEN_STILL, ModFluids.NITROGEN_FLOWING,
                new SimpleFluidRenderHandler(
                        Identifier.of("dimensional_additions:block/nitrogen"),
                        Identifier.of("dimensional_additions:block/flowing_nitrogen")
                ));
        BlockRenderLayerMap.putFluids(BlockRenderLayer.TRANSLUCENT,
                ModFluids.NITROGEN_STILL, ModFluids.NITROGEN_FLOWING);

        ParticleFactoryRegistry.getInstance().register(DAParticles.FROST_CLOUD, FrostCloudParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(DAParticles.ENDURTICA_ROSE, EndurticaRoseParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(DAParticles.PURGENTA_LEAVES, PurgentaLeavesParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(DAParticles.GRIM_FLAME, FlameParticle.Factory::new);
        ParticleFactoryRegistry.getInstance().register(DAParticles.GLOWSTONE_SPARKLE, GlowstoneSparkleParticle.Factory::new);

        //Entities
        EntityModelLayerRegistry.registerModelLayer(ModEntityModelLayers.BASALTRICH, BasaltrichModel::getTexturedModelData);
        EntityRendererRegistry.register(ModEntities.BASALTRICH, BasaltrichRenderer::new);
    }
}
