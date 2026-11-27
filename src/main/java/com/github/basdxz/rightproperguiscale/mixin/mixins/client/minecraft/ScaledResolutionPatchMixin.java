package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;
import com.github.basdxz.rightproperguiscale.mixin.interfaces.client.minecraft.IScaledResolutionMixin;

@Mixin(ScaledResolution.class)
public abstract class ScaledResolutionPatchMixin implements IScaledResolutionMixin {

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
    @Unique
    private float rightproperguiscale$scaleFactor;

    @Inject(method = "<init>(Lnet/minecraft/client/Minecraft;II)V", at = @At("RETURN"), require = 1)
    private void applyFractionalScale(Minecraft client, int width, int height, CallbackInfo callback) {
        rightproperguiscale$scaleFactor = GUIScale.effectiveScale(width, height);
        scaleFactor = Math.max(Math.round(rightproperguiscale$scaleFactor), 1);
        scaledWidth = (int) Math.ceil(width / (double) rightproperguiscale$scaleFactor);
        scaledHeight = (int) Math.ceil(height / (double) rightproperguiscale$scaleFactor);
        scaledWidthD = scaledWidth;
        scaledHeightD = scaledHeight;
    }

    @Override
    public float scaleFactor() {
        return rightproperguiscale$scaleFactor;
    }

    @Override
    public int scaledWidth() {
        return scaledWidth;
    }

    @Override
    public int scaledHeight() {
        return scaledHeight;
    }
}
