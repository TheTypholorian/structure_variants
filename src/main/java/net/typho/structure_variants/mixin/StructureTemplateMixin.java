package net.typho.structure_variants.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.typho.structure_variants.StructureTemplateExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;
import java.util.function.Function;

@Mixin(StructureTemplate.class)
public class StructureTemplateMixin implements StructureTemplateExtension {
    @Unique
    private Function<Identifier, Optional<StructureTemplate>> structure_templates$delegateGetter = null;
    @Unique
    private Identifier structure_templates$id = null;

    @Override
    @Nullable
    public Function<Identifier, Optional<StructureTemplate>> getStructure_templates$delegateGetter() {
        return structure_templates$delegateGetter;
    }

    @Override
    public void setStructure_templates$delegateGetter(@Nullable Function<Identifier, Optional<StructureTemplate>> getter) {
        structure_templates$delegateGetter = getter;
    }

    @Override
    @Nullable
    public Identifier getStructure_templates$id() {
        return structure_templates$id;
    }

    @Override
    public void setStructure_templates$id(@Nullable Identifier identifier) {
        structure_templates$id = identifier;
    }

    @Inject(
            method = "placeInWorld",
            at = @At("HEAD"),
            cancellable = true
    )
    private void placeInWorld(ServerLevelAccessor level, BlockPos offset, BlockPos pos, StructurePlaceSettings settings, RandomSource random, int flags, CallbackInfoReturnable<Boolean> cir) {
        if (settings.getBoundingBox() != null) {
            Holder<Biome> biome = level.getBiome(settings.getBoundingBox().getCenter());
            Identifier delegateId = Identifier.of("structure_variants", biome.unwrapKey().orElseThrow().identifier().getPath() + "/" + structure_templates$id.getPath());
            System.err.println("Looking for " + delegateId);
            Optional<StructureTemplate> delegate = structure_templates$delegateGetter.apply(delegateId);
            System.err.println("Got " + delegate);
            delegate.ifPresent(structureTemplate -> cir.setReturnValue(structureTemplate.placeInWorld(level, offset, pos, settings, random, flags)));
        } else {
            System.err.println("No bounding box");
        }
    }
}
