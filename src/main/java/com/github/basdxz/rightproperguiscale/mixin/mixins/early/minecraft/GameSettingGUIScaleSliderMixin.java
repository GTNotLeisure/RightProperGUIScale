package com.github.basdxz.rightproperguiscale.mixin.mixins.early.minecraft;

import net.minecraft.client.settings.GameSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GameSettings.class)
public abstract class GameSettingGUIScaleSliderMixin {

    @Shadow
    public int guiScale;

    @Inject(
        method = "getKeyBinding(Lnet/minecraft/client/settings/GameSettings$Options;)Ljava/lang/String;",
        at = @At(value = "HEAD"),
        cancellable = true,
        require = 1)
    private void guiScaleLabel(GameSettings.Options option, CallbackInfoReturnable<String> cir) {
        if (option == GameSettings.Options.GUI_SCALE) returnGUIScaleSliderLabel(cir);
    }

    private void returnGUIScaleSliderLabel(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(GUIScale.sliderLabel());
        cir.cancel();
    }

    @Inject(
        method = "setOptionFloatValue(Lnet/minecraft/client/settings/GameSettings$Options;F)V",
        at = @At(value = "HEAD"),
        cancellable = true,
        require = 1)
    private void setGuiScaleValue(GameSettings.Options option, float value, CallbackInfo ci) {
        if (option == GameSettings.Options.GUI_SCALE) setTempGUIScale(value, ci);
    }

    private void setTempGUIScale(float guiScale, CallbackInfo ci) {
        GUIScale.setTemp(guiScale);
        ci.cancel();
    }

    @Inject(
        method = "getOptionFloatValue(Lnet/minecraft/client/settings/GameSettings$Options;)F",
        at = @At(value = "HEAD"),
        cancellable = true,
        require = 1)
    private void getGuiScaleValue(GameSettings.Options option, CallbackInfoReturnable<Float> cir) {
        if (option == GameSettings.Options.GUI_SCALE) returnGUIScale(cir);
    }

    private void returnGUIScale(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(GUIScale.value());
        cir.cancel();
    }
}
