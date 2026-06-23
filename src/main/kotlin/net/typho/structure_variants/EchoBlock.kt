package net.typho.structure_variants

import com.mojang.serialization.MapCodec
import net.minecraft.sounds.SoundSource
import net.minecraft.world.entity.projectile.Projectile
import net.minecraft.world.level.Level
import net.minecraft.world.level.block.AmethystBlock
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.BlockHitResult

open class EchoBlock(props: Properties) : AmethystBlock(props) {
    companion object {
        @JvmField
        val CODEC = simpleCodec(::EchoBlock)
    }

    override fun codec(): MapCodec<out EchoBlock> {
        return CODEC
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