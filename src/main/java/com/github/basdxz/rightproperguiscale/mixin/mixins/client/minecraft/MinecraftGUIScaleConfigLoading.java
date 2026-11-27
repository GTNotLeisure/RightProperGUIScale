package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.config.RightProperGUIScaleConfig;

@Mixin(Minecraft.class)
public abstract class MinecraftGUIScaleConfigLoading {

    @Inject(method = "startGame()V", at = @At(value = "HEAD"), require = 1)
    private void loadGUIScaleConfig(CallbackInfo ci) {
        RightProperGUIScaleConfig.register();
    }
}
