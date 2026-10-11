package astro.dimensional_additions.mixin;

import astro.dimensional_additions.world.tree.DASaplingGenerator;
import net.minecraft.block.*;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FungusBlock.class)
public class FungusBlockMixin {
    @Inject(method = "grow", at = @At("HEAD"), cancellable = true)
    private void fungusSaplingGenerator(ServerWorld world, Random random, BlockPos pos, BlockState state, CallbackInfo ci) {
        SaplingGenerator saplingGenerator = null;
        if (state.isOf(Blocks.CRIMSON_FUNGUS)) {
            saplingGenerator = DASaplingGenerator.NEW_CRIMSON;
        } else if (state.isOf(Blocks.WARPED_FUNGUS)) {
            saplingGenerator = DASaplingGenerator.NEW_WARPED;
        }
        if (saplingGenerator != null) {
            saplingGenerator.generate(world, world.getChunkManager().getChunkGenerator(), pos, state, random);

            ci.cancel();
        }
    }
}