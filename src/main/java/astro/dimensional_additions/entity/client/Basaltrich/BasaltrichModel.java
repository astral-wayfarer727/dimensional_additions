package astro.dimensional_additions.entity.client.Basaltrich;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.animation.Animation;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.util.math.MathHelper;

import java.util.Set;

// Made with Blockbench 5.2.1
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports

@Environment(EnvType.CLIENT)
public class BasaltrichModel extends EntityModel<BasaltrichRenderState> {
	private final ModelPart root;
	private final ModelPart right_leg;
	private final ModelPart torso;
	private final ModelPart neck;
	private final ModelPart bottom_left_feathers;
	private final ModelPart bottom_right_feathers;
	private final ModelPart top_left_feathers;
	private final ModelPart top_right_feathers;
	private final ModelPart left_wing;
	private final ModelPart right_wing;
	private final ModelPart left_leg;

	private final Animation jumpAnimation;
	private final Animation fallAnimation;
	private final Animation sprintAnimation;

	public BasaltrichModel(ModelPart root) {
		super(root);
		this.root = root.getChild("root");
		this.right_leg = this.root.getChild("right_leg");
		this.torso = this.root.getChild("torso");
		this.neck = this.root.getChild("neck");
		this.bottom_left_feathers = this.neck.getChild("bottom_left_feathers");
		this.bottom_right_feathers = this.neck.getChild("bottom_right_feathers");
		this.top_left_feathers = this.neck.getChild("top_left_feathers");
		this.top_right_feathers = this.neck.getChild("top_right_feathers");
		this.left_wing = this.root.getChild("left_wing");
		this.right_wing = this.root.getChild("right_wing");
		this.left_leg = this.root.getChild("left_leg");

		this.jumpAnimation = BasaltrichAnimations.JUMP.createAnimation(root);
		this.fallAnimation = BasaltrichAnimations.FALL.createAnimation(root);
		this.sprintAnimation = BasaltrichAnimations.SPRINT.createAnimation(root);
	}

	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData root = modelPartData.addChild("root", ModelPartBuilder.create(), ModelTransform.origin(0.0F, 24.0F, 0.0F));

		ModelPartData right_leg = root.addChild("right_leg", ModelPartBuilder.create().uv(24, 74).mirrored().cuboid(-2.5F, 15.0F, -3.0F, 5.0F, 4.0F, 8.0F, new Dilation(0.0F)).mirrored(false)
				.uv(0, 87).mirrored().cuboid(-0.5F, 17.0F, 5.0F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F)).mirrored(false)
				.uv(24, 86).mirrored().cuboid(-1.5F, 16.0F, -6.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(-5.1F, -19.0F, -1.0F));

		ModelPartData rcalf_r1 = right_leg.addChild("rcalf_r1", ModelPartBuilder.create().uv(68, 37).mirrored().cuboid(-1.0F, -3.0F, -13.0F, 4.0F, 3.0F, 11.0F, new Dilation(0.0F)).mirrored(false)
				.uv(82, 51).mirrored().cuboid(-1.0F, -8.0F, -2.0F, 4.0F, 8.0F, 4.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-1.0F, 9.25F, 10.5F, 0.7854F, 0.0F, 0.0F));

		ModelPartData rthigh1_r1 = right_leg.addChild("rthigh1_r1", ModelPartBuilder.create().uv(0, 72).mirrored().cuboid(-1.0F, -8.0F, -1.0F, 6.0F, 9.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-2.0F, 5.0F, 2.0F, 0.7854F, 0.0F, 0.0F));

		ModelPartData torso = root.addChild("torso", ModelPartBuilder.create().uv(0, 0).cuboid(-7.0F, -13.0F, -10.0F, 14.0F, 10.0F, 20.0F, new Dilation(0.0F))
				.uv(0, 55).cuboid(-5.0F, -3.0F, -10.0F, 10.0F, 3.0F, 14.0F, new Dilation(0.0F))
				.uv(0, 30).cuboid(-7.0F, -13.0F, -10.0F, 14.0F, 5.0F, 20.0F, new Dilation(0.5F))
				.uv(70, 74).cuboid(-4.0F, -15.0F, 18.0F, 8.0F, 2.0F, 5.0F, new Dilation(0.0F))
				.uv(48, 55).cuboid(-4.0F, -15.0F, 9.0F, 8.0F, 10.0F, 9.0F, new Dilation(0.0F))
				.uv(48, 30).cuboid(-4.0F, -16.5F, -8.0F, 8.0F, 3.0F, 2.0F, new Dilation(0.0F))
				.uv(48, 30).cuboid(-4.0F, -16.5F, 6.0F, 8.0F, 3.0F, 2.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -16.0F, 0.0F));

		ModelPartData neck = root.addChild("neck", ModelPartBuilder.create().uv(68, 0).cuboid(-2.5F, -2.5F, -11.0F, 5.0F, 5.0F, 12.0F, new Dilation(0.0F))
				.uv(50, 74).cuboid(-2.5F, -14.5F, -11.0F, 5.0F, 12.0F, 5.0F, new Dilation(0.0F))
				.uv(36, 86).cuboid(-1.5F, -10.5F, -14.0F, 3.0F, 1.0F, 3.0F, new Dilation(0.0F))
				.uv(82, 63).cuboid(-2.0F, -11.5F, -16.0F, 4.0F, 1.0F, 5.0F, new Dilation(0.0F))
				.uv(68, 51).cuboid(-2.5F, -14.5F, -12.0F, 5.0F, 3.0F, 1.0F, new Dilation(0.0F)), ModelTransform.origin(0.0F, -21.5F, -8.0F));

		ModelPartData bottom_left_feathers = neck.addChild("bottom_left_feathers", ModelPartBuilder.create().uv(70, 81).cuboid(0.0F, 0.0F, -3.0F, 5.0F, 0.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, -13.5F, -7.5F, 0.0F, 0.0F, 1.1345F));

		ModelPartData bottom_right_feathers = neck.addChild("bottom_right_feathers", ModelPartBuilder.create().uv(70, 81).mirrored().cuboid(-5.0F, 0.0F, -3.0F, 5.0F, 0.0F, 6.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-2.5F, -13.5F, -7.5F, 0.0F, 0.0F, -1.1345F));

		ModelPartData top_left_feathers = neck.addChild("top_left_feathers", ModelPartBuilder.create().uv(82, 69).cuboid(0.0F, 0.0F, -3.0F, 4.0F, 0.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(2.5F, -14.5F, -8.0F, 0.0F, 0.0F, 0.8727F));

		ModelPartData top_right_feathers = neck.addChild("top_right_feathers", ModelPartBuilder.create().uv(82, 69).mirrored().cuboid(-4.0F, 0.0F, -3.0F, 4.0F, 0.0F, 5.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.of(-2.5F, -14.5F, -8.0F, 0.0F, 0.0F, -0.8727F));

		ModelPartData left_wing = root.addChild("left_wing", ModelPartBuilder.create().uv(68, 17).cuboid(-1.0F, 0.0F, -6.0F, 2.0F, 8.0F, 12.0F, new Dilation(0.0F)), ModelTransform.origin(8.0F, -27.0F, -3.0F));

		ModelPartData right_wing = root.addChild("right_wing", ModelPartBuilder.create().uv(68, 17).mirrored().cuboid(-1.0F, 0.0F, -6.0F, 2.0F, 8.0F, 12.0F, new Dilation(0.0F)).mirrored(false), ModelTransform.origin(-8.0F, -27.0F, -3.0F));

		ModelPartData left_leg = root.addChild("left_leg", ModelPartBuilder.create().uv(24, 74).cuboid(-2.5F, 15.0F, -3.0F, 5.0F, 4.0F, 8.0F, new Dilation(0.0F))
				.uv(0, 87).cuboid(-0.5F, 17.0F, 5.0F, 1.0F, 2.0F, 2.0F, new Dilation(0.0F))
				.uv(24, 86).cuboid(-1.5F, 16.0F, -6.0F, 3.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.origin(5.1F, -19.0F, -1.0F));

		ModelPartData lcalf_r1 = left_leg.addChild("lcalf_r1", ModelPartBuilder.create().uv(68, 37).cuboid(-3.0F, -3.0F, -13.0F, 4.0F, 3.0F, 11.0F, new Dilation(0.0F))
				.uv(82, 51).cuboid(-3.0F, -8.0F, -2.0F, 4.0F, 8.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 9.25F, 10.5F, 0.7854F, 0.0F, 0.0F));

		ModelPartData lthigh1_r1 = left_leg.addChild("lthigh1_r1", ModelPartBuilder.create().uv(0, 72).cuboid(-5.0F, -8.0F, -1.0F, 6.0F, 9.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(2.0F, 5.0F, 2.0F, 0.7854F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}

	@Override
	public void setAngles(BasaltrichRenderState basaltrichRenderState) {
		this.getRootPart().traverse().forEach(ModelPart::resetTransform);

		super.setAngles(basaltrichRenderState);
		this.setHeadAngles(basaltrichRenderState.relativeHeadYaw, basaltrichRenderState.pitch);

		if (!((basaltrichRenderState.jumpAnimationState).isRunning()) && !((basaltrichRenderState.fallAnimationState).isRunning())){
			float g = basaltrichRenderState.limbSwingAmplitude;
			float h = basaltrichRenderState.limbSwingAnimationProgress;
			this.right_leg.pitch = -1.25F * MathHelper.wrap(h, 8.0F) * g;
			this.left_leg.pitch = 1.25F * MathHelper.wrap(h, 8.0F) * g;
			this.right_leg.yaw = 0.0F;
			this.left_leg.yaw = 0.0F;
		}

		float f = (MathHelper.sin(basaltrichRenderState.flapProgress) + 1.0F) * basaltrichRenderState.maxWingDeviation;
		this.right_wing.roll = f;
		this.left_wing.roll = -f;

		this.bottom_right_feathers.roll = this.bottom_right_feathers.roll + 0.075F * MathHelper.sin(basaltrichRenderState.age * 1.0F * 0.190F);
		this.bottom_left_feathers.roll = this.bottom_left_feathers.roll + 0.075F * MathHelper.sin(basaltrichRenderState.age * 1.0F * 0.210F);
		this.top_left_feathers.roll = this.top_left_feathers.roll + 0.1F * MathHelper.sin(basaltrichRenderState.age * 1.0F * 0.290F);
		this.top_right_feathers.roll = this.top_right_feathers.roll + 0.1F * MathHelper.sin(basaltrichRenderState.age * 1.0F * 0.310F);

		this.jumpAnimation.apply(basaltrichRenderState.jumpAnimationState, basaltrichRenderState.age);
		this.fallAnimation.apply(basaltrichRenderState.fallAnimationState, basaltrichRenderState.age);
		this.sprintAnimation.apply(basaltrichRenderState.sprintAnimationState, basaltrichRenderState.age);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -45.0F, 45.0F);
		headPitch = MathHelper.clamp(headPitch, -35.0F, 45.0F);

		this.neck.yaw = headYaw * (float) (Math.PI / 180.0);
		this.neck.pitch = headPitch * (float) (Math.PI / 180.0);
	}
}