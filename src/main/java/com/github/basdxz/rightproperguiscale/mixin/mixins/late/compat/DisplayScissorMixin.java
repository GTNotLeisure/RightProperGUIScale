package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(
    targets = { "codechicken.nei.scroll.GuiHelper", "appeng.client.gui.implementations.GuiStorageReshuffle",
        "com.enderio.core.client.gui.widget.GuiScrollableList", "detrav.gui.DetravScannerGUI",
        "shedar.mods.ic2.nuclearcontrol.gui.controls.GuiHowlerAlarmListBox",
        "shedar.mods.ic2.nuclearcontrol.gui.controls.GuiScrollableList", "mrtjp.core.gui.ClipNode",
        "lumien.randomthings.Client.GUI.Elements.GuiSlotPlayerList",
        "com.gtnewhorizon.structurelib.gui.GuiScrollableList", "mcp.mobius.waila.overlay.EntityIconRenderer",
        "com.hfstudio.guidenh.guide.render.VanillaRenderContext", "com.hfstudio.guidenh.guide.internal.GuideScreen",
        "com.hfstudio.guidenh.guide.internal.GuideScreenContextMenu",
        "com.hfstudio.guidenh.guide.internal.editor.autocomplete.ui.AutocompletePopup",
        "com.hfstudio.guidenh.guide.internal.editor.guide.GuideScreenEditorContextMenu",
        "com.hfstudio.guidenh.guide.internal.home.HomePageController",
        "com.hfstudio.guidenh.guide.internal.screen.GuideNavBar",
        "com.hfstudio.guidenh.guide.scene.GuidebookLevelRenderer",
        "com.hfstudio.guidenh.integration.neicustomdiagram.NeiCustomDiagramBridge" },
    remap = false)
public abstract class DisplayScissorMixin {

    @ModifyArgs(
        method = "*",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScissor(IIII)V"),
        require = 1)
    private static void fractionalScissor(Args args) {
        var box = GuiViewport.current()
            .legacyScissor(args.get(0), args.get(1), args.get(2), args.get(3), false);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
