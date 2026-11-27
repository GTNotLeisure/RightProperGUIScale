package com.github.basdxz.rightproperguiscale.mixin.mixins.early.minecraft;

import net.minecraft.client.LoadingScreenRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Unique
@Mixin(LoadingScreenRenderer.class)
public abstract class LoadingScreenRendererSizeMixin {

    @Shadow
    private Minecraft mc;

    @Redirect(
        method = "func_73722_d(Ljava/lang/String;)V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glOrtho(DDDDDD)V", remap = false, ordinal = 0),
        require = 1)
    private void fixCenteredText(double left, double right, double bottom, double top, double zNear, double zFar) {
        GL11.glOrtho(left, mc.displayWidth, mc.displayHeight, top, zNear, zFar);
    }

    @Redirect(
        method = "setLoadingProgress(I)V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/shader/Framebuffer;framebufferRender(II)V",
            ordinal = 0),
        require = 1)
    private void fixFrameBufferRender(Framebuffer instance, int width, int height) {
        instance.framebufferRender(mc.displayWidth, mc.displayHeight);
    }
}
