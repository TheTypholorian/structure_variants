package net.typho.structure_variants

import net.fabricmc.api.ModInitializer
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.sounds.SoundEvent
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.SoundType
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.material.MapColor
import java.util.function.Supplier

//? fabric {
object StructureVariants : ModInitializer {
    override fun onInitialize() {
    }
//? }

    @JvmStatic
    fun id(path: String): Identifier = Identifier.of("structure_variants", path)

    @JvmStatic
    fun <B : Block> block(path: String, init: (BlockBehaviour.Properties) -> B, properties: BlockBehaviour.Properties): Supplier<B> {
        //? fabric {
        val block = Registry.register(
            BuiltInRegistries.BLOCK,
            id(path),
            init(
                properties
                    //? if >1.21.1 {
                    .setId(ResourceKey.create(Registries.BLOCK, id(path)))
                    //? }
            )
        )
        return Supplier { block }
        //? }
    }

    @JvmStatic
    fun sound(path: String): SoundEvent {
        return Registry.register(
            BuiltInRegistries.SOUND_EVENT,
            id(path),
            SoundEvent.createVariableRangeEvent(id(path))
        )
    }

    @JvmField
    val ECHO_BLOCK_BREAK: SoundEvent = sound("block.echo_block.break")
    @JvmField
    val ECHO_BLOCK_CHIME: SoundEvent = sound("block.echo_block.chime")
    @JvmField
    val ECHO_BLOCK_FALL: SoundEvent = sound("block.echo_block.fall")
    @JvmField
    val ECHO_BLOCK_HIT: SoundEvent = sound("block.echo_block.hit")
    @JvmField
    val ECHO_BLOCK_PLACE: SoundEvent = sound("block.echo_block.place")
    @JvmField
    val ECHO_BLOCK_STEP: SoundEvent = sound("block.echo_block.step")
    @JvmField
    val ECHO_CLUSTER_BREAK: SoundEvent = sound("block.echo_cluster.break")
    @JvmField
    val ECHO_CLUSTER_FALL: SoundEvent = sound("block.echo_cluster.fall")
    @JvmField
    val ECHO_CLUSTER_HIT: SoundEvent = sound("block.echo_cluster.hit")
    @JvmField
    val ECHO_CLUSTER_PLACE: SoundEvent = sound("block.echo_cluster.place")
    @JvmField
    val ECHO_CLUSTER_STEP: SoundEvent = sound("block.echo_cluster.step")

    @JvmField
    val ECHO_SOUNDS = SoundType(
        1f,
        1f,
        ECHO_BLOCK_BREAK,
        ECHO_BLOCK_STEP,
        ECHO_BLOCK_PLACE,
        ECHO_BLOCK_HIT,
        ECHO_BLOCK_FALL
    )
    @JvmField
    val ECHO_CLUSTER_SOUNDS = SoundType(
        1f,
        1f,
        ECHO_CLUSTER_BREAK,
        ECHO_CLUSTER_STEP,
        ECHO_CLUSTER_PLACE,
        ECHO_CLUSTER_HIT,
        ECHO_CLUSTER_FALL
    )

    @JvmField
    val ECHO_BLOCK = block(
        "echo_block",
        ::EchoBlock,
        BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_BLOCK)
            .sound(ECHO_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
    @JvmField
    val BUDDING_ECHO = block(
        "budding_echo",
        ::BuddingEchoBlock,
        BlockBehaviour.Properties.ofFullCopy(Blocks.BUDDING_AMETHYST)
            .sound(ECHO_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
    @JvmField
    val ECHO_CLUSTER = block(
        "echo_cluster",
        { EchoClusterBlock(7f, 3f, it) },
        BlockBehaviour.Properties.ofFullCopy(Blocks.AMETHYST_CLUSTER)
            .sound(ECHO_CLUSTER_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
    @JvmField
    val LARGE_ECHO_BUD = block(
        "large_echo_bud",
        { EchoClusterBlock(5f, 3f, it) },
        BlockBehaviour.Properties.ofFullCopy(Blocks.LARGE_AMETHYST_BUD)
            .sound(ECHO_CLUSTER_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
    @JvmField
    val MEDIUM_ECHO_BUD = block(
        "medium_echo_bud",
        { EchoClusterBlock(4f, 3f, it) },
        BlockBehaviour.Properties.ofFullCopy(Blocks.MEDIUM_AMETHYST_BUD)
            .sound(ECHO_CLUSTER_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
    @JvmField
    val SMALL_ECHO_BUD = block(
        "small_echo_bud",
        { EchoClusterBlock(3f, 4f, it) },
        BlockBehaviour.Properties.ofFullCopy(Blocks.SMALL_AMETHYST_BUD)
            .sound(ECHO_CLUSTER_SOUNDS)
            .mapColor(MapColor.WARPED_STEM)
    )
}