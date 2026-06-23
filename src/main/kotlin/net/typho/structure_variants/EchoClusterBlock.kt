package net.typho.structure_variants

import com.mojang.serialization.Codec
import com.mojang.serialization.MapCodec
import com.mojang.serialization.codecs.RecordCodecBuilder
import net.minecraft.sounds.SoundSource
import net.minecraft.world.entity.projectile.Projectile
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.AmethystClusterBlock
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

open class EchoClusterBlock(
    @JvmField
    val height: Float,
    @JvmField
    val width: Float,
    props: Properties
) : AmethystClusterBlock(height, width, props) {
    companion object {
        @JvmField
        val CODEC: MapCodec<EchoClusterBlock> = RecordCodecBuilder.mapCodec {
            it.group(
                Codec.FLOAT.fieldOf("height").forGetter { it.height },
                Codec.FLOAT.fieldOf("width").forGetter { it.width },
                propertiesCodec()
            ).apply(it, ::EchoClusterBlock)
        }
    }

    @Suppress("UNCHECKED_CAST")
    override fun codec(): MapCodec<AmethystClusterBlock> {
        return CODEC as MapCodec<AmethystClusterBlock>
    }

    override fun onProjectileHit(level: Level, state: BlockState, hitResult: BlockHitResult, projectile: Projectile) {
        if (!level.isClientSide) {
            //? if <1.21.11 {
            level.playSound(null, hitResult.blockPos, StructureVariants.ECHO_BLOCK_HIT, SoundSource.BLOCKS, 1f, 0.5f + level.random.nextFloat() * 1.2f)
            //? }

            level.playSound(null, hitResult.blockPos, StructureVariants.ECHO_BLOCK_CHIME, SoundSource.BLOCKS, 1f, 0.5f + level.random.nextFloat() * 1.2f)
        }
    }
}