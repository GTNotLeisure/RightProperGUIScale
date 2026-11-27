package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.enderio;

import java.awt.Rectangle;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

@Pseudo
@Mixin(targets = "crazypants.enderio.gui.IoConfigRenderer", remap = false)
public abstract class IoConfigRendererMixin {

    @ModifyArgs(
        method = "drawScreen",
        at = @At(value = "INVOKE", target = "Lcrazypants/enderio/gui/IoConfigRenderer;updateCamera(FIIII)Z"),
        require = 1)
    private void fractionalCameraViewport(Args args) {
        var box = GuiViewport.current()
            .legacyScissor(args.get(1), args.get(2), args.get(3), args.get(4), true);
        args.set(1, box.x());
        args.set(2, box.y());
        args.set(3, box.width());
        args.set(4, box.height());
    }

    @ModifyExpressionValue(
        method = "renderOverlay",
        at = @At(
            value = "INVOKE",
            target = "Lcom/enderio/core/common/vecmath/Camera;getViewport()Ljava/awt/Rectangle;"),
        require = 1)
    private Rectangle logicalOverlayViewport(Rectangle original) {
        var viewport = GuiViewport.current();
        double scaleX = viewport.scaledWidth() * (double) viewport.integerScale() / viewport.framebufferWidth();
        double scaleY = viewport.scaledHeight() * (double) viewport.integerScale() / viewport.framebufferHeight();
        return new Rectangle(
            (int) Math.round(original.x * scaleX),
            (int) Math.round(original.y * scaleY),
            (int) Math.round(original.width * scaleX),
            (int) Math.round(original.height * scaleY));
    }
}
