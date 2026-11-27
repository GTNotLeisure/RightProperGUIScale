package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import static com.github.basdxz.rightproperguiscale.util.Util.framebufferRender;
import static com.github.basdxz.rightproperguiscale.util.Util.toIScaledResolutionMixin;

import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.shader.Framebuffer;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.github.basdxz.rightproperguiscale.mixin.interfaces.client.minecraft.IScaledResolutionMixin;

@Unique
@Mixin(LoadingScreenRenderer.class)
public abstract class LoadingScreenRendererSizeMixin {

    @Shadow
    private ScaledResolution field_146587_f;
    @Shadow
    private Minecraft mc;

    @Redirect(
        method = "func_73722_d(Ljava/lang/String;)V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glOrtho(DDDDDD)V", remap = false, ordinal = 0),
        require = 1)
    private void fixCenteredText(double left, double right, double bottom, double top, double zNear, double zFar) {
        setOrtho(toIScaledResolutionMixin(field_146587_f), left, top, zNear, zFar);
    }

    private void setOrtho(IScaledResolutionMixin scaledResolution, double left, double top, double zNear, double zFar) {
        GL11.glOrtho(left, rightOrtho(scaledResolution), bottomOrtho(scaledResolution), top, zNear, zFar);
    }

    private float rightOrtho(IScaledResolutionMixin scaledResolution) {
        return scaledResolution.scaledWidth() * scaledResolution.scaleFactor();
    }

    private float bottomOrtho(IScaledResolutionMixin scaledResolution) {
        return scaledResolution.scaledHeight() * scaledResolution.scaleFactor();
    }

    @Redirect(
        method = "setLoadingProgress(I)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/shader/Framebuffer;framebufferRender(II)V",
            ordinal = 0),
        require = 1)
    private void fixFrameBufferRender(Framebuffer instance, int width, int height) {
        framebufferRender(instance);
    }
}
