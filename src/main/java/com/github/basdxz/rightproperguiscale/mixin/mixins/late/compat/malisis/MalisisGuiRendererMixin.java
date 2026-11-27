package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.malisis;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = "net.malisis.core.client.gui.GuiRenderer", remap = false)
public abstract class MalisisGuiRendererMixin {

    @Shadow(remap = false)
    private boolean ignoreScale;

    @ModifyArgs(
        method = "startClipping",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScissor(IIII)V"),
        require = 1)
    private void fractionalScissor(Args args) {
        if (ignoreScale) return;
        var box = GuiViewport.current()
            .legacyScissor(args.get(0), args.get(1), args.get(2), args.get(3), false);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }

    @ModifyArgs(
        method = "prepare",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScalef(FFF)V"),
        require = 1)
    private void physicalPixelCoordinates(Args args) {
        var viewport = GuiViewport.current();
        args.set(0, viewport.scaledWidth() / (float) viewport.framebufferWidth());
        args.set(1, viewport.scaledHeight() / (float) viewport.framebufferHeight());
    }
}
