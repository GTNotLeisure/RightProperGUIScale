package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import static com.github.basdxz.rightproperguiscale.util.Util.framebufferRender;

import net.minecraft.client.Minecraft;
import net.minecraft.client.shader.Framebuffer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Unique
@Mixin(Minecraft.class)
public abstract class MinecraftLoadingScreenSizeMixin {

    @Shadow
    public int displayWidth;
    @Shadow
    public int displayHeight;

    @Redirect(
        method = "loadScreen()V",
        at = @At(
            value = "INVOKE",
            target = "net/minecraft/client/shader/Framebuffer.bindFramebuffer (Z)V",
            ordinal = 0),
        require = 1)
    private void fixNewFramebuffer(Framebuffer instance, boolean setViewport) {
        resetFramebuffer(instance, setViewport);
    }

    private void resetFramebuffer(Framebuffer framebuffer, boolean setViewport) {
        framebuffer.createBindFramebuffer(displayWidth, displayHeight);
        framebuffer.bindFramebuffer(setViewport);
    }

    @Redirect(
        method = "loadScreen()V",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/shader/Framebuffer;framebufferRender(II)V",
            ordinal = 0),
        require = 1)
    private void fixFramebufferRender(Framebuffer instance, int width, int height) {
        framebufferRender(instance);
    }
}
