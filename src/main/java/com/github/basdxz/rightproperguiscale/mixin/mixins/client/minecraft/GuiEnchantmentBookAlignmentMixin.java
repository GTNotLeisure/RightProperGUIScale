package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import static com.github.basdxz.rightproperguiscale.util.Util.newIScaledResolutionMixin;

import net.minecraft.client.gui.GuiEnchantment;
import net.minecraft.util.MathHelper;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.github.basdxz.rightproperguiscale.mixin.interfaces.client.minecraft.IScaledResolutionMixin;

@Mixin(GuiEnchantment.class)
public abstract class GuiEnchantmentBookAlignmentMixin {

    private static final int BOOK_RENDER_WIDTH = 320;
    private static final int BOOK_RENDER_HEIGHT = 240;

    @Redirect(
        method = "drawGuiContainerBackgroundLayer(FII)V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glViewport(IIII)V", remap = false, ordinal = 0),
        require = 1)
    private void fixBookViewport(int xPos, int yPos, int width, int height) {
        setBookViewport();
    }

    private void setBookViewport() {
        var scaledResolution = newIScaledResolutionMixin();
        GL11.glViewport(
            bookViewportXPos(scaledResolution),
            bookViewportYPos(scaledResolution),
            bookViewportWidth(scaledResolution),
            bookViewportHeight(scaledResolution));
    }

    private int bookViewportXPos(IScaledResolutionMixin scaledResolution) {
        return MathHelper.ceiling_double_int(
            (scaledResolution.scaledWidth() - BOOK_RENDER_WIDTH) / 2F * scaledResolution.scaleFactor());
    }

    private int bookViewportYPos(IScaledResolutionMixin scaledResolution) {
        return MathHelper.ceiling_double_int(
            (scaledResolution.scaledHeight() - BOOK_RENDER_HEIGHT) / 2F * scaledResolution.scaleFactor());
    }

    private int bookViewportWidth(IScaledResolutionMixin scaledResolution) {
        return MathHelper.ceiling_float_int(BOOK_RENDER_WIDTH * scaledResolution.scaleFactor());
    }

    private int bookViewportHeight(IScaledResolutionMixin scaledResolution) {
        return MathHelper.ceiling_float_int(BOOK_RENDER_HEIGHT * scaledResolution.scaleFactor());
    }
}
