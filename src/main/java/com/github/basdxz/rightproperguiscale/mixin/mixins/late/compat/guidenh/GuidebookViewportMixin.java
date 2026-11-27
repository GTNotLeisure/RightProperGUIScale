package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.guidenh;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = "com.hfstudio.guidenh.guide.scene.GuidebookLevelRenderer", remap = false)
public abstract class GuidebookViewportMixin {

    @ModifyArgs(
        method = "render*",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glViewport(IIII)V"),
        require = 1,
        allow = 1)
    private void fractionalViewport(Args args) {
        var box = GuiViewport.current()
            .legacyScissor(args.get(0), args.get(1), args.get(2), args.get(3), false);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
