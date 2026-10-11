package astro.dimensional_additions.mixin;

import astro.dimensional_additions.blocks.ModBlocks;
import astro.dimensional_additions.tags.DATags;
import net.minecraft.block.AbstractFireBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractFireBlock.class)
public class AbstractFireBlockMixin {
    @Inject(method = "getState", at = @At("HEAD"), cancellable = true)
    private static void grimFire(BlockView world, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockPos downPos = pos.down();
        BlockState stateBelow = world.getBlockState(downPos);

        if (stateBelow.isIn(DATags.Blocks.GRIM_FIRE_BASE_BLOCKS)) {
            cir.setReturnValue(ModBlocks.GRIM_FIRE.getDefaultState());
        }
    }
}
