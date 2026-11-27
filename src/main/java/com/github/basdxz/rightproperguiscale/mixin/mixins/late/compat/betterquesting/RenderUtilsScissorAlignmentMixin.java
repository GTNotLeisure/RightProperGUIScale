package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.betterquesting;

import java.util.Stack;

import org.lwjgl.util.vector.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiScissor;
import com.github.basdxz.rightproperguiscale.scale.GuiViewport;
import com.github.basdxz.rightproperguiscale.scale.ScissorState;
import com.llamalad7.mixinextras.sugar.Local;

import betterquesting.api.utils.RenderUtils;
import betterquesting.api2.client.gui.misc.IGuiRect;

@Mixin(value = RenderUtils.class, remap = false)
public abstract class RenderUtilsScissorAlignmentMixin {

    @Shadow(remap = false)
    @Final
    private static Stack<IGuiRect> scissorStack;
    @Unique
    private static ScissorState rightproperguiscale$externalScissor;

    @Inject(method = "startScissor", at = @At("HEAD"), require = 1)
    private static void saveExternalScissor(IGuiRect rect, CallbackInfo callback) {
        if (scissorStack.isEmpty()) rightproperguiscale$externalScissor = GuiScissor.capture();
    }

    @ModifyArgs(
        method = "startScissor(Lbetterquesting/api2/client/gui/misc/IGuiRect;)V",
        at = @At(value = "INVOKE", target = "Lbetterquesting/api2/client/gui/misc/GuiRectangle;<init>(IIII)V"),
        require = 1)
    private static void fractionalScissor(Args args, IGuiRect rect, @Local Matrix4f matrix) {
        double x0 = rect.getX() * matrix.m00 + matrix.m30;
        double y0 = rect.getY() * matrix.m11 + matrix.m31;
        double x1 = x0 + rect.getWidth() * matrix.m00;
        double y1 = y0 + rect.getHeight() * matrix.m11;
        var box = GuiViewport.current()
            .scissor(Math.min(x0, x1), Math.min(y0, y1), Math.abs(x1 - x0), Math.abs(y1 - y0));
        box = rightproperguiscale$externalScissor.constrain(box);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }

    @Inject(method = "endScissor", at = @At("RETURN"), require = 1)
    private static void restoreExternalScissor(CallbackInfo callback) {
        if (scissorStack.isEmpty()) {
            rightproperguiscale$externalScissor.restore();
            rightproperguiscale$externalScissor = null;
        }
    }
}
