package net.typho.structure_variants.mixin.sculk;

import net.minecraft.world.level.block.SculkBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(SculkBlock.class)
public class SculkBlockMixin {
    @ModifyArg(
            method = "<init>",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/DropExperienceBlock;<init>(Lnet/minecraft/util/valueproviders/IntProvider;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V"
            ),
            index = 1
    )
    private static BlockBehaviour.Properties init(BlockBehaviour.Properties properties) {
        return properties.isValidSpawn((state, world, pos, type) -> false);
    }
}
