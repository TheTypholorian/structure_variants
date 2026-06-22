package net.typho.structure_variants

import net.minecraft.resources.Identifier
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate
import java.util.Optional
import java.util.function.Function

interface StructureTemplateExtension {
    var `structure_templates$delegateGetter`: Function<Identifier, Optional<StructureTemplate>>?
    var `structure_templates$id`: Identifier?
}