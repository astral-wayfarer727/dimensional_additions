package astro.dimensional_additions.mixin;

import astro.dimensional_additions.entity.custom.BasaltrichEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.mob.AbstractPiglinEntity;
import net.minecraft.entity.mob.BlazeEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.WitherSkeletonEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.world.LocalDifficulty;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WitherSkeletonEntity.class)
public class WitherSkeletonMixin extends HostileEntity {
    protected WitherSkeletonMixin(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
    }

    //Makes Wither Skeletons hunt Basaltrichs so they can't be taken into fortresses... These guys were way too overpowered for Fortress looting
    @Inject(method = "initGoals", at = @At("TAIL"))
    private void modifyGoals(CallbackInfo ci) {
        this.targetSelector.add(4, new ActiveTargetGoal(this, BasaltrichEntity.class, true));
    }
}
