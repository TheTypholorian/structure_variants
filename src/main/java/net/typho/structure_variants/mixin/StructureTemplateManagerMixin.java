package net.typho.structure_variants.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;
import net.typho.structure_variants.StructureTemplateExtension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(StructureTemplateManager.class)
public class StructureTemplateManagerMixin {
    @Inject(
            method = "getOrCreate",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
            )
    )
    private void getOrCreate(
            Identifier id,
            CallbackInfoReturnable<StructureTemplate> cir,
            @Local StructureTemplate template
    ) {
        StructureTemplateManager manager = (StructureTemplateManager) (Object) this;
        ((StructureTemplateExtension) template).setStructure_templates$delegateGetter(manager::get);
        ((StructureTemplateExtension) template).setStructure_templates$id(id);
    }

    @Inject(
            method = "tryLoad",
            at = @At(
                    value = "INVOKE",
                    target = "Ljava/util/Optional;isPresent()Z"
            )
    )
    private void tryLoad(
            Identifier id,
            CallbackInfoReturnable<StructureTemplate> cir,
            @Local Optional<StructureTemplate> template
    ) {
        StructureTemplateManager manager = (StructureTemplateManager) (Object) this;

        template.ifPresent(template1 -> {
            ((StructureTemplateExtension) template1).setStructure_templates$delegateGetter(manager::get);
            ((StructureTemplateExtension) template1).setStructure_templates$id(id);
        });
    }
}
