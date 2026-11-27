package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import net.coderbot.iris.gui.GuiUtil;
import net.minecraft.client.gui.FontRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.scale.GuiScissor;

@Mixin(value = GuiUtil.class, remap = false)
public abstract class IrisGuiUtilMixin {

    @Inject(method = "drawScrollingText", at = @At("HEAD"), cancellable = true, require = 1)
    private static void fractionalScissor(FontRenderer font, String text, int centerX, int minX, int maxX, int minY,
        int maxY, int color, CallbackInfo callback) {
        int overflow = font.getStringWidth(text) - (maxX - minX);
        if (overflow <= 0) return;
        double time = System.currentTimeMillis() / 1000D;
        double period = Math.max(overflow * 0.5D, 3D);
        double progress = Math.sin(Math.PI / 2D * Math.cos(Math.PI * 2D * time / period)) / 2D + 0.5D;
        int scroll = (int) (progress * overflow);
        int textY = (minY + maxY - font.FONT_HEIGHT) / 2 + 1;
        GuiScissor.withScissor(
            minX,
            minY,
            maxX - minX,
            maxY - minY,
            () -> font.drawStringWithShadow(text, minX - scroll, textY, color));
        callback.cancel();
    }
}
