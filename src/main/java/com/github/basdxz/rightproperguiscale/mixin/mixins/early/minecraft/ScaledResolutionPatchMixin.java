package com.github.basdxz.rightproperguiscale.mixin.mixins.early.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(ScaledResolution.class)
public abstract class ScaledResolutionPatchMixin {

    @Shadow
    private int scaleFactor;
    @Shadow
    private int scaledWidth;
    @Shadow
    private int scaledHeight;
    @Shadow
    private double scaledWidthD;
    @Shadow
    private double scaledHeightD;

    @Inject(method = "<init>(Lnet/minecraft/client/Minecraft;II)V", at = @At("RETURN"), require = 1)
    private void applyFractionalScale(Minecraft client, int width, int height, CallbackInfo callback) {
        if (client.gameSettings != null && client.gameSettings.guiScale != GUIScale.vanillaValue()) {
            return;
        }
        float actualScale = GUIScale.effectiveScale(width, height);
        scaleFactor = Math.max(Math.round(actualScale), 1);
        scaledWidth = (int) Math.ceil(width / (double) actualScale);
        scaledHeight = (int) Math.ceil(height / (double) actualScale);
        scaledWidthD = scaledWidth;
        scaledHeightD = scaledHeight;
    }

}
