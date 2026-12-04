package astro.dimensional_additions.entity.client.Basaltrich;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.AnimationState;
import net.minecraft.item.ItemStack;

@Environment(EnvType.CLIENT)
public class BasaltrichRenderState extends LivingEntityRenderState {
    public ItemStack saddleStack = ItemStack.EMPTY;
    public boolean cold;
    public boolean hasPassengers;
    public float flapProgress;
    public float maxWingDeviation;

    public final AnimationState jumpAnimationState = new AnimationState();
    public final AnimationState fallAnimationState = new AnimationState();
    public final AnimationState sprintAnimationState = new AnimationState();
}
