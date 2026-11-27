package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(
    targets = { "com.gtnewhorizons.modularui.api.drawable.GuiHelper", "mcp.mobius.opis.gui.widgets.LayoutCropping",
        "mcp.mobius.waila.gui.widgets.LayoutCropping", "serverutils.lib.gui.GuiHelper$Scissor",
        "com.gtnewhorizon.structurelib.GuiEditRegistryConfig$EntriesList",
        "com.creativemd.creativecore.common.gui.controls.GuiScrollBox",
        "com.hfstudio.guidenh.guide.internal.editor.SceneEditorScreen",
        "com.hfstudio.guidenh.guide.internal.editor.gui.SceneEditorMultilineTextArea" },
    remap = false)
public abstract class ScaledScissorMixin {

    @ModifyArgs(
        method = "*",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScissor(IIII)V"),
        require = 1)
    private static void fractionalScissor(Args args) {
        var box = GuiViewport.current()
            .legacyScissor(args.get(0), args.get(1), args.get(2), args.get(3), true);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
