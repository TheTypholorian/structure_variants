package net.typho.structure_variants

import com.mojang.serialization.MapCodec
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.server.level.ServerLevel
import net.minecraft.util.RandomSource
import net.minecraft.world.level.block.AmethystClusterBlock
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.state.BlockState

open class BuddingEchoBlock(props: Properties) : EchoBlock(props) {
    companion object {
        @JvmField
        val CODEC = simpleCodec(::BuddingEchoBlock)

        @JvmStatic
        fun canGrowIn(state: BlockState) = state.isAir || (state.`is`(Blocks.WATER) && state.fluidState.amount == 8)
    }

    override fun codec(): MapCodec<out BuddingEchoBlock> {
        return CODEC
    }

    override fun randomTick(state: BlockState, level: ServerLevel, pos: BlockPos, random: RandomSource) {
        if (random.nextInt(5) == 0) {
            val dir = Direction.entries[random.nextInt(6)]
            val offPos = pos.relative(dir)
            val offState = level.getBlockState(offPos)
            var block: Block? = null

            if (canGrowIn(state)) {
                block = StructureVariants.SMALL_ECHO_BUD.get()
            }

            if (offState.getValue(AmethystClusterBlock.FACING) == dir) {
                when {
                    offState.`is`(StructureVariants.SMALL_ECHO_BUD.get()) -> block = StructureVariants.MEDIUM_ECHO_BUD.get()
                    offState.`is`(StructureVariants.MEDIUM_ECHO_BUD.get()) -> block = StructureVariants.LARGE_ECHO_BUD.get()
                    offState.`is`(StructureVariants.LARGE_ECHO_BUD.get()) -> block = StructureVariants.ECHO_CLUSTER.get()
                }
            }

            if (block != null) {
                level.setBlock(
                    offPos,
                    block.defaultBlockState()
                        .setValue(AmethystClusterBlock.FACING, dir)
                        .setValue(AmethystClusterBlock.WATERLOGGED, state.`is`(Blocks.WATER)),
                    UPDATE_ALL
                )
            }
        }
    }
}