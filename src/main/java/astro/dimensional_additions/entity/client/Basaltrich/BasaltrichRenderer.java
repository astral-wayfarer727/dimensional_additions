package astro.dimensional_additions.entity.client.Basaltrich;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.entity.client.ModEntityModelLayers;
import astro.dimensional_additions.entity.custom.BasaltrichEntity;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.client.render.entity.feature.SaddleFeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.HorseSaddleEntityModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class BasaltrichRenderer extends MobEntityRenderer<BasaltrichEntity, BasaltrichRenderState, BasaltrichModel> {

    private static final Identifier TEXTURE = Identifier.of(DimensionalAdditions.MOD_ID, "textures/entity/basaltrich/basaltrich.png");
    private static final Identifier COLD_TEXTURE = Identifier.of(DimensionalAdditions.MOD_ID, "textures/entity/basaltrich/basaltrich_cold.png");
    private static final Identifier SADDLED_TEXTURE = Identifier.of(DimensionalAdditions.MOD_ID, "textures/entity/basaltrich/basaltrich_saddle.png");
    private static final Identifier COLD_SADDLED_TEXTURE = Identifier.of(DimensionalAdditions.MOD_ID, "textures/entity/basaltrich/basaltrich_cold_saddle.png");

    public BasaltrichRenderer(EntityRendererFactory.Context context) {
        super(context, new BasaltrichModel(context.getPart(ModEntityModelLayers.BASALTRICH)), 0.85F);
    }

    protected float getShadowRadius(BasaltrichRenderState basaltrichRenderState) {
        float f = super.getShadowRadius(basaltrichRenderState);
        return basaltrichRenderState.baby ? f * 2.0F : f;
    }

    @Override
    public BasaltrichRenderState createRenderState() {
        return new BasaltrichRenderState();
    }

    @Override
    public void render(BasaltrichRenderState basaltrichRenderState, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState) {
        if(basaltrichRenderState.baby) {
            matrixStack.scale(0.5f, 0.5f, 0.5f);
        } else {
            matrixStack.scale(1f, 1f, 1f);
        }
        super.render(basaltrichRenderState, matrixStack, orderedRenderCommandQueue, cameraRenderState);
    }

    public void updateRenderState(BasaltrichEntity basaltrichEntity, BasaltrichRenderState basaltrichRenderState, float f) {
        super.updateRenderState(basaltrichEntity, basaltrichRenderState, f);
        basaltrichRenderState.cold = basaltrichEntity.isCold();
        basaltrichRenderState.saddleStack = basaltrichEntity.getEquippedStack(EquipmentSlot.SADDLE).copy();
        basaltrichRenderState.hasPassengers = basaltrichEntity.hasPassengers();
        basaltrichRenderState.jumpAnimationState.copyFrom(basaltrichEntity.jumpAnimationState);
        basaltrichRenderState.fallAnimationState.copyFrom(basaltrichEntity.fallAnimationState);
        basaltrichRenderState.flapProgress = MathHelper.lerp(f, basaltrichEntity.lastFlapProgress, basaltrichEntity.flapProgress);
        basaltrichRenderState.maxWingDeviation = MathHelper.lerp(f, basaltrichEntity.lastMaxWingDeviation, basaltrichEntity.maxWingDeviation);
        basaltrichRenderState.sprintAnimationState.copyFrom(basaltrichEntity.sprintAnimationState);
    }

    @Override
    public Identifier getTexture(BasaltrichRenderState basaltrichRenderState) {
        if(!(basaltrichRenderState.saddleStack == ItemStack.EMPTY) && basaltrichRenderState.cold) {
            return COLD_SADDLED_TEXTURE;
        }
        if(!(basaltrichRenderState.saddleStack == ItemStack.EMPTY)) {
            return SADDLED_TEXTURE;
        }
        if(basaltrichRenderState.cold) {
            return COLD_TEXTURE;
        }
        else {
            return TEXTURE;
        }
    }

    protected boolean isShaking(BasaltrichRenderState basaltrichRenderState) {
        return super.isShaking(basaltrichRenderState) || basaltrichRenderState.cold;
    }
}
