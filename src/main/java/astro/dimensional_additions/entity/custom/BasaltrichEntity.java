package astro.dimensional_additions.entity.custom;

import astro.dimensional_additions.DimensionalAdditions;
import astro.dimensional_additions.tags.DATags;
import com.google.common.collect.Sets;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.goal.*;
import net.minecraft.entity.ai.pathing.*;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PiglinBruteEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.entity.passive.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.LootTables;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.*;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.*;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.Set;

import static astro.dimensional_additions.entity.ModEntities.BASALTRICH;

public class BasaltrichEntity extends AbstractHorseEntity {
    private static final Identifier COLD_MODIFIER_ID = Identifier.of(DimensionalAdditions.MOD_ID, "cold");
    private static final EntityAttributeModifier COLD_MODIFIER = new EntityAttributeModifier(
            COLD_MODIFIER_ID, -0.34F, EntityAttributeModifier.Operation.ADD_MULTIPLIED_BASE
    );
    private static final TrackedData<Boolean> COLD = DataTracker.registerData(BasaltrichEntity.class, TrackedDataHandlerRegistry.BOOLEAN);
    public final AnimationState jumpAnimationState = new AnimationState();
    public final AnimationState fallAnimationState = new AnimationState();
    public final AnimationState sprintAnimationState = new AnimationState();
    public float flapProgress;
    public float maxWingDeviation;
    public float lastMaxWingDeviation;
    public float lastFlapProgress;
    public float flapSpeed = 1.0F;
    private float field_28639 = 1.0F;
    protected boolean jumping;
    @Nullable
    private TemptGoal temptGoal;

    private void tickController(World world) {
        if (this.getFirstPassenger() instanceof PlayerEntity playerEntity) {
            boolean bl = playerEntity.hasStatusEffect(StatusEffects.FIRE_RESISTANCE);
            boolean bl2 = world.getTime() % 40L == 0L;
            if (!bl || bl2) {
                playerEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 200, 0, true, true, true));
            }
        }
    }

    private static final EntityDimensions BABY_BASE_DIMENSIONS = BASALTRICH
            .getDimensions()
            .withAttachments(EntityAttachments.builder().add(EntityAttachmentType.PASSENGER, 0.0F, BASALTRICH.getHeight() + 0.075F, -0.075F))
            .scaled(0.5F);

    public BasaltrichEntity(EntityType<? extends AbstractHorseEntity> entityType, World world) {
        super(entityType, world);
        this.intersectionChecked = true;
        this.setPathfindingPenalty(PathNodeType.WATER, -1.0F);
        this.setPathfindingPenalty(PathNodeType.LAVA, 0.0F);
        this.setPathfindingPenalty(PathNodeType.DANGER_FIRE, 0.0F);
        this.setPathfindingPenalty(PathNodeType.DAMAGE_FIRE, 0.0F);
    }

    @Override
    public EntityDimensions getBaseDimensions(EntityPose pose) {
        return this.isBaby() ? BABY_BASE_DIMENSIONS : super.getBaseDimensions(pose);
    }

    @Override
    public void tickMovement() {
        super.tickMovement();
        this.lastFlapProgress = this.flapProgress;
        this.lastMaxWingDeviation = this.maxWingDeviation;
        this.maxWingDeviation = this.maxWingDeviation + (this.isOnGround() ? -1.0F : 4.0F) * 0.3F;
        this.maxWingDeviation = MathHelper.clamp(this.maxWingDeviation, 0.0F, 1.0F);
        if (!this.isOnGround() && this.flapSpeed < 1.35F) {
            this.flapSpeed = 1.35F;
        }

        this.flapSpeed *= 0.9F;
        Vec3d vec3d = this.getVelocity();
        if (!this.isOnGround() && vec3d.y < 0.0) {
            this.setVelocity(vec3d.multiply(1.0, 0.65, 1.0));
        }

        this.flapProgress = this.flapProgress + this.flapSpeed * 2.0F;
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.isAiDisabled()) {
            BlockState blockState = this.getEntityWorld().getBlockState(this.getBlockPos());
            BlockState blockState2 = this.getLandingBlockState();
            boolean bl = blockState.isIn(BlockTags.STRIDER_WARM_BLOCKS) || blockState2.isIn(BlockTags.STRIDER_WARM_BLOCKS) || this.getEntityWorld().getRegistryKey() == World.NETHER || this.getFluidHeight(FluidTags.LAVA) > 0.0;
            boolean bl2 = this.getVehicle() instanceof BasaltrichEntity basaltrichEntity && basaltrichEntity.isCold();
            this.setCold(!bl || bl2);
        }

        if (!this.isOnGround()) {
            this.getAttributeValue(EntityAttributes.MOVEMENT_SPEED);
        }

        if (!this.getEntityWorld().isClient()) {
            this.tickController(this.getEntityWorld());
        }

        if (this.getEntityWorld().isClient()) {
            setupAnimationStates();
        }

        if (this.isBeingTempted() && this.random.nextInt(140) == 0) {
            this.playSound(SoundEvents.ENTITY_STRIDER_HAPPY);
        } else if (this.isPanicking() && this.random.nextInt(60) == 0) {
            this.playSound(SoundEvents.ENTITY_STRIDER_RETREAT);
        }

        this.updateFloating();
    }

    @Override
    public void setJumpStrength(int strength) {
        if (this.hasSaddleEquipped()) {
            if (strength < 0) {
                strength = 0;
            } else {
                this.jumping = true;
            }

            this.jumpStrength = this.clampJumpStrength(strength);
        }
    }

    @Override
    public boolean canJump() {
        return this.hasSaddleEquipped() && !this.isCold();
    }

    @Override
    public void startJumping(int height) {
        this.jumping = true;
        this.playJumpSound();
    }

    @Override
    public Vec3d getLeashOffset() {
        return new Vec3d(0.0, 0.6F * this.getStandingEyeHeight(), this.getWidth() * 0.4F);
    }

    @Override
    public boolean isPushedByFluids() {
        return false;
    }



    //Cold State
    @Override
    protected void initDataTracker(DataTracker.Builder builder) {
        super.initDataTracker(builder);
        builder.add(COLD, false);
    }

    public void setCold(boolean cold) {
        this.dataTracker.set(COLD, cold);
        EntityAttributeInstance entityAttributeInstance = this.getAttributeInstance(EntityAttributes.MOVEMENT_SPEED);
        if (entityAttributeInstance != null) {
            if (cold) {
                entityAttributeInstance.updateModifier(COLD_MODIFIER);
            } else {
                entityAttributeInstance.removeModifier(COLD_MODIFIER_ID);
            }
        }
    }

    public boolean isCold() {
        return this.dataTracker.get(COLD);
    }



    //Animation
    public boolean isRiderSprinting() {
        if (this.getControllingPassenger() instanceof PlayerEntity player) {
            return player.isSprinting();
        }
        return false;
    }

    private void setupAnimationStates() {
        if (this.getEntityWorld().isClient()) {
            if (this.isOnGround() && this.isRiderSprinting()) {
                this.sprintAnimationState.startIfNotRunning(this.age);
            }
            if (!this.isRiderSprinting() || !this.isOnGround()) {
                this.sprintAnimationState.stop();
            }
            if (this.jumping) {
                this.jumpAnimationState.startIfNotRunning(this.age);
            }
            if (this.isOnGround() && this.jumpAnimationState.isRunning()) {
                this.jumpAnimationState.stop();
            }
            if (this.getVelocity().y < -0.1 && !this.isOnGround()) {
                this.jumpAnimationState.stop();
                this.fallAnimationState.startIfNotRunning(this.age);
            } else {
                this.fallAnimationState.stop();
            }
        }
    }

    @Override
    protected boolean isFlappingWings() {
        return this.speed > this.field_28639;
    }

    @Override
    protected void addFlapEffects() {
        this.field_28639 = this.speed + this.maxWingDeviation / 2.0F;
    }



    //Attributes and Goals

    @Override
    protected void initGoals() {
        this.goalSelector.add(1, new EscapeDangerGoal(this, 1.65));
        this.goalSelector.add(1, new HorseBondWithPlayerGoal(this, 1.2));
        this.goalSelector.add(2, new AnimalMateGoal(this, 1.15));
        this.temptGoal = new TemptGoal(this, 1.4, stack -> stack.isIn(DATags.Items.BASALTRICH_FOOD), false);
        this.goalSelector.add(3, this.temptGoal);
        this.goalSelector.add(3, new FleeEntityGoal(this, WitherSkeletonEntity.class, 12.0F, 1.65, 2.0));
        this.goalSelector.add(3, new FleeEntityGoal(this, PiglinBruteEntity.class, 12.0F, 1.65, 2.0));
        this.goalSelector.add(4, new FollowParentGoal(this, 1.15));
        this.goalSelector.add(5, new GoBackToLavaGoal(this, 1.0));
        this.goalSelector.add(7, new WanderAroundGoal(this, 1.0, 60));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 8.0F));
        this.goalSelector.add(8, new LookAroundGoal(this));
        this.goalSelector.add(9, new LookAtEntityGoal(this, BasaltrichEntity.class, 8.0F));
    }

    public static DefaultAttributeContainer.Builder createBasaltrichAttributes() {
        return MobEntity.createMobAttributes()
                .add(EntityAttributes.MAX_HEALTH, 20.0)
                .add(EntityAttributes.TEMPT_RANGE, 16.0)
                .add(EntityAttributes.STEP_HEIGHT, 1.6)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.17F)
                .add(EntityAttributes.JUMP_STRENGTH, 1.0F)
                .add(EntityAttributes.FALL_DAMAGE_MULTIPLIER, 0.0F);
    }

    @Override
    public boolean isFireImmune() {
        return true;
    }

    @Override
    public boolean hurtByWater() {
        return true;
    }

    @Override
    public boolean isOnFire() {
        return false;
    }



    //Feeding
    public ActionResult interactHorse(PlayerEntity player, ItemStack stack) {
        boolean bl = this.receiveFood(player, stack);
        if (bl) {
            stack.decrementUnlessCreative(1, player);
        }

        return !bl && !this.getEntityWorld().isClient() ? ActionResult.PASS : ActionResult.SUCCESS_SERVER;
    }

    protected boolean receiveFood(PlayerEntity player, ItemStack item) {
        boolean bl = false;
        float f = 0.0F;
        int i = 0;
        int j = 0;
        if (item.isOf(Items.CRIMSON_FUNGUS)) {
            f = 2.0F;
            i = 20;
            j = 3;
        } else if (item.isOf(Items.WARPED_FUNGUS)) {
            f = 2.0F;
            i = 20;
            j = 3;
        } else if (item.isOf(Items.SHROOMLIGHT)) {
            f = 4.0F;
            i = 60;
            j = 5;
            if (!this.getEntityWorld().isClient() && this.getBreedingAge() == 0 && !this.isInLove()) {
                bl = true;
                this.lovePlayer(player);
            }
        }

        if (this.getHealth() < this.getMaxHealth() && f > 0.0F) {
            this.heal(f);
            bl = true;
        }

        if (this.isBaby() && i > 0) {
            this.getEntityWorld()
                    .addParticleClient(ParticleTypes.HAPPY_VILLAGER, this.getParticleX(1.0), this.getRandomBodyY() + 0.5, this.getParticleZ(1.0), 0.0, 0.0, 0.0);
            if (!this.getEntityWorld().isClient()) {
                this.growUp(i);
                bl = true;
            }
        }

        if (j > 0 && (bl || !this.isTame()) && this.getTemper() < this.getMaxTemper() && !this.getEntityWorld().isClient()) {
            this.addTemper(j);
            bl = true;
        }

        if (bl) {
            this.emitGameEvent(GameEvent.EAT);
        }

        return bl;
    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {
        boolean bl = !this.isBaby() && this.isTame() && player.shouldCancelInteraction();
        if (!this.hasPassengers() && !bl) {
            ItemStack itemStack = player.getStackInHand(hand);
            if (!itemStack.isEmpty()) {
                if (this.isBreedingItem(itemStack)) {
                    return this.interactHorse(player, itemStack);
                }

                if (!this.isTame()) {
                    this.playAngrySound();
                    return ActionResult.SUCCESS;
                }
            }

        }
        return super.interactMob(player, hand);
    }



    //Breeding
    private boolean isBeingTempted() {
        return this.temptGoal != null && this.temptGoal.isActive();
    }

    @Override
    public boolean isBreedingItem(ItemStack stack) {
        return stack.isOf(Items.SHROOMLIGHT);
    }

    @Nullable
    @Override
    //Can birth a Strider as a genetic mutation so they still exist
    public PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        if (this.random.nextFloat() < 0.1f) {
            return EntityType.STRIDER.create(world, SpawnReason.BREEDING);
        }
        else return BASALTRICH.create(world, SpawnReason.BREEDING);
    }

    protected boolean canBreed() {
        return !this.hasPassengers() && !this.hasVehicle() && !this.isBaby() && this.getHealth() >= this.getMaxHealth() && this.isInLove();
    }

    @Override
    public boolean canBreedWith(AnimalEntity other) {
        return other != this && other instanceof BasaltrichEntity basaltrichEntity && this.canBreed() && basaltrichEntity.canBreed();
    }



    //Mount Logic
    @Override
    protected boolean canAddPassenger(Entity passenger) {
        return !this.hasPassengers() && !this.isSubmergedIn(FluidTags.LAVA);
    }

    @Override
    public Vec3d updatePassengerForDismount(LivingEntity passenger) {
        Vec3d[] vec3ds = new Vec3d[]{
                getPassengerDismountOffset(this.getWidth(), passenger.getWidth(), passenger.getYaw()),
                getPassengerDismountOffset(this.getWidth(), passenger.getWidth(), passenger.getYaw() - 22.5F),
                getPassengerDismountOffset(this.getWidth(), passenger.getWidth(), passenger.getYaw() + 22.5F),
                getPassengerDismountOffset(this.getWidth(), passenger.getWidth(), passenger.getYaw() - 45.0F),
                getPassengerDismountOffset(this.getWidth(), passenger.getWidth(), passenger.getYaw() + 45.0F)
        };
        Set<BlockPos> set = Sets.newLinkedHashSet();
        double d = this.getBoundingBox().maxY;
        double e = this.getBoundingBox().minY - 0.5;
        BlockPos.Mutable mutable = new BlockPos.Mutable();

        for (Vec3d vec3d : vec3ds) {
            mutable.set(this.getX() + vec3d.x, d, this.getZ() + vec3d.z);

            for (double f = d; f > e; f--) {
                set.add(mutable.toImmutable());
                mutable.move(Direction.DOWN);
            }
        }

        for (BlockPos blockPos : set) {
            if (!this.getEntityWorld().getFluidState(blockPos).isIn(FluidTags.LAVA)) {
                double g = this.getEntityWorld().getDismountHeight(blockPos);
                if (Dismounting.canDismountInBlock(g)) {
                    Vec3d vec3d2 = Vec3d.ofCenter(blockPos, g);

                    for (EntityPose entityPose : passenger.getPoses()) {
                        Box box = passenger.getBoundingBox(entityPose);
                        if (Dismounting.canPlaceEntityAt(this.getEntityWorld(), passenger, box.offset(vec3d2))) {
                            passenger.setPose(entityPose);
                            return vec3d2;
                        }
                    }
                }
            }
        }

        return new Vec3d(this.getX(), this.getBoundingBox().maxY, this.getZ());
    }

    @Override
    protected Vec3d getPassengerAttachmentPos(Entity passenger, EntityDimensions dimensions, float scaleFactor) {
        return super.getPassengerAttachmentPos(passenger, dimensions, scaleFactor)
                .add(
                        new Vec3d(0.0, -0.2, -0.15 * scaleFactor)
                                .rotateY(-this.getYaw() * (float) (Math.PI / 180.0))
                );
    }

    @Override
    public boolean canSprintAsVehicle() {
        return !this.isCold();
    }

    @Override
    protected void jump(float strength, Vec3d movementInput) {
        double d = this.getJumpVelocity();
        this.addVelocityInternal(
                this.getRotationVector()
                        .multiply(1.0, 0.0, 1.0)
                        .normalize()
                        .multiply(10.0F * strength * this.getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * this.getVelocityMultiplier())
                        .add(0.0, 1.25F * strength * d, 0.0)
        );
        this.velocityDirty = true;
    }

    @Override
    protected float getSaddledSpeed(PlayerEntity controllingPlayer) {
        if (!this.isOnGround()) {
            return 0.4F;
        }
        else  {
            float f = controllingPlayer.isSprinting() && this.getJumpCooldown() == 0 ? 0.075F : 0.0F;
            return (float) this.getAttributeValue(EntityAttributes.MOVEMENT_SPEED) * (this.isCold() ? 0.35F : 1.0F) + f;
        }
    }



    //Pathfinding and Physics
    @Override
    protected EntityNavigation createNavigation(World world) {
        return new Navigation(this, world);
    }

    @Override
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        if (!isBeingTempted() && world.getBlockState(pos).getFluidState().isIn(FluidTags.LAVA)) {
            return 10.0F;
        } else {
            return this.isInLava() ? Float.NEGATIVE_INFINITY : 0.0F;
        }
    }

    @Override
    public boolean canWalkOnFluid(FluidState state) {
        return state.isIn(FluidTags.LAVA);
    }

    @Override
    public void fall(double heightDifference, boolean onGround, BlockState state, BlockPos landedPosition) {
        if (this.isInLava()) {
            this.onLanding();
        } else {
            super.fall(heightDifference, onGround, state, landedPosition);
        }
    }

    private void updateFloating() {
        if (this.isInLava()) {
            ShapeContext shapeContext = ShapeContext.of(this);
            if (shapeContext.isAbove(FluidBlock.COLLISION_SHAPE, this.getBlockPos(), true) && !this.getEntityWorld().getFluidState(this.getBlockPos().up()).isIn(FluidTags.LAVA)) {
                this.setOnGround(true);
            } else {
                this.setVelocity(this.getVelocity().multiply(0.5F).add(0.0F, 0.075, 0.0F));
            }
        }
    }

    static class GoBackToLavaGoal extends MoveToTargetPosGoal {
        private final BasaltrichEntity basaltrich;

        GoBackToLavaGoal(BasaltrichEntity basaltrich, double speed) {
            super(basaltrich, speed, 8, 2);
            this.basaltrich = basaltrich;
        }

        public BlockPos getTargetPos() {
            return this.targetPos;
        }

        public boolean shouldContinue() {
            return !this.basaltrich.isInLava() && this.isTargetPos(this.basaltrich.getEntityWorld(), this.targetPos);
        }

        public boolean canStart() {
            return !this.basaltrich.isInLava() && super.canStart();
        }

        public boolean shouldResetPath() {
            return this.tryingTime % 20 == 0;
        }

        protected boolean isTargetPos(WorldView world, BlockPos pos) {
            return world.getBlockState(pos).isOf(Blocks.LAVA) && world.getBlockState(pos.up()).canPathfindThrough(NavigationType.LAND);
        }
    }

    static class Navigation extends MobNavigation {
        Navigation(BasaltrichEntity entity, World world) {
            super(entity, world);
        }

        protected boolean canWalkOnPath(PathNodeType pathType) {
            return pathType == PathNodeType.LAVA || pathType == PathNodeType.DAMAGE_FIRE || pathType == PathNodeType.DANGER_FIRE || super.canWalkOnPath(pathType);
        }

        public boolean isValidPosition(BlockPos pos) {
            return this.world.getBlockState(pos).isOf(Blocks.LAVA) || super.isValidPosition(pos);
        }
    }



    //Sounds
    @Nullable
    @Override
    protected SoundEvent getAmbientSound() {
        return !this.isPanicking() && !this.isBeingTempted() ? SoundEvents.ENTITY_STRIDER_AMBIENT : null;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_STRIDER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_STRIDER_DEATH;
    }

    @Override
    protected SoundEvent getEatSound() {
        return SoundEvents.ENTITY_STRIDER_EAT;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state) {
        this.playSound(this.isInLava() ? SoundEvents.ENTITY_STRIDER_STEP_LAVA : SoundEvents.ENTITY_STRIDER_STEP, 1.0F, 1.0F);
    }

    @Override
    protected RegistryEntry<SoundEvent> getEquipSound(EquipmentSlot slot, ItemStack stack, EquippableComponent equippableComponent) {
        return slot == EquipmentSlot.SADDLE ? SoundEvents.ENTITY_STRIDER_SADDLE : super.getEquipSound(slot, stack, equippableComponent);
    }

    @Override
    protected float calculateNextStepSoundDistance() {
        return this.distanceTraveled + 1.2F;
    }



    //Spawning
    public static boolean canSpawn(EntityType<BasaltrichEntity> type, WorldAccess world, SpawnReason spawnReason, BlockPos pos, Random random) {
        BlockPos.Mutable mutable = pos.mutableCopy();
        do {
            mutable.move(Direction.UP);
        } while (world.getFluidState(mutable).isIn(FluidTags.LAVA));

        return world.getBlockState(mutable).isAir();
    }

    @Override
    public boolean canSpawn(WorldView world) {
        return world.doesNotIntersectEntities(this);
    }
}
