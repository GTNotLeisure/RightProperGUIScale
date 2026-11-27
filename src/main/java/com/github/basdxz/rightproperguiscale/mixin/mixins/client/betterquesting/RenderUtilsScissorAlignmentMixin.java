package com.github.basdxz.rightproperguiscale.mixin.mixins.client.betterquesting;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

import org.lwjgl.util.vector.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.mixin.interfaces.client.minecraft.IScaledResolutionMixin;
import com.llamalad7.mixinextras.sugar.Local;

import betterquesting.api.utils.RenderUtils;
import betterquesting.api2.client.gui.misc.IGuiRect;

@Mixin(value = RenderUtils.class, remap = false)
public abstract class RenderUtilsScissorAlignmentMixin {

    @ModifyArgs(
        method = "startScissor(Lbetterquesting/api2/client/gui/misc/IGuiRect;)V",
        at = @At(value = "INVOKE", target = "Lbetterquesting/api2/client/gui/misc/GuiRectangle;<init>(IIII)V"),
        require = 1)
    private static void fractionalScissor(Args args, IGuiRect rect, @Local ScaledResolution resolution,
        @Local Matrix4f matrix) {
        float scale = ((IScaledResolutionMixin) resolution).scaleFactor();
        int x = Math.round((rect.getX() * matrix.m00 + matrix.m30) * scale);
        int y = Math.round(
            Minecraft.getMinecraft().displayHeight
                - ((rect.getY() + rect.getHeight()) * matrix.m11 + matrix.m31) * scale);
        int width = Math.max(0, Math.round(rect.getWidth() * matrix.m00 * scale));
        int height = Math.max(0, Math.round(rect.getHeight() * matrix.m11 * scale));
        args.setAll(x, y, width, height);
    }
}
