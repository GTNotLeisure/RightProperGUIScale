package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.settings.GameSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GameSettings.class)
public abstract class GameSettingsInitGUIScaleMixin {

    @Shadow
    public int guiScale;

    @Inject(
        method = { "<init>()V", "<init>(Lnet/minecraft/client/Minecraft;Ljava/io/File;)V" },
        at = @At(value = "RETURN"),
        require = 1)
    private void appendConstructor(CallbackInfo ci) {
        initGUIScale();
    }

    private void initGUIScale() {
        guiScale = GUIScale.vanillaValue();
    }
}
