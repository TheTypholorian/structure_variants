package net.typho.structure_variants.mixin.sculk;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockState;
import net.typho.structure_variants.StructureVariants;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SculkVeinBlock.class)
public class SculkVeinBlockMixin {
    @WrapOperation(
            method = "onDischarged",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;is(Lnet/minecraft/world/level/block/Block;)Z",
                    ordinal = 1
            )
    )
    private boolean isSculk(BlockState instance, Block block, Operation<Boolean> original) {
        return original.call(instance, block) || original.call(instance, StructureVariants.ECHO_BLOCK.get()) || original.call(instance, StructureVariants.BUDDING_ECHO.get());
    }

    @ModifyVariable(
            method = "attemptPlaceSculk",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/LevelAccessor;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"
            ),
            ordinal = 2
    )
    private BlockState attemptPlaceSculk(
            BlockState defaultSculk,
            @Local(ordinal = 1) BlockState supportState
    ) {
        if (supportState.is(Blocks.AMETHYST_BLOCK)) {
            return StructureVariants.ECHO_BLOCK.get().defaultBlockState();
        } else if (supportState.is(Blocks.BUDDING_AMETHYST)) {
            return StructureVariants.BUDDING_ECHO.get().defaultBlockState();
        } else {
            return defaultSculk;
        }
    }
}
