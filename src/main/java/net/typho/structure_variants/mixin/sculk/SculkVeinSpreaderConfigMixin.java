package net.typho.structure_variants.mixin.sculk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.typho.structure_variants.StructureVariants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net.minecraft.world.level.block.SculkVeinBlock$SculkVeinSpreaderConfig")
public class SculkVeinSpreaderConfigMixin {
    @SuppressWarnings("deprecation")
    @Redirect(
            method = "stateCanBeReplaced",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;canBeReplaced()Z"
            )
    )
    private boolean isReplaceable(BlockState instance) {
        return !instance.blocksMotion();
    }

    @WrapOperation(
            method = "stateCanBeReplaced",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/world/level/block/Block;)Z",
                    ordinal = 0
            )
    )
    private boolean isSculk(BlockState instance, Block block, Operation<Boolean> original) {
        return original.call(instance, block) || original.call(instance, StructureVariants.ECHO_BLOCK.get()) || original.call(instance, StructureVariants.BUDDING_ECHO.get());
    }
}
