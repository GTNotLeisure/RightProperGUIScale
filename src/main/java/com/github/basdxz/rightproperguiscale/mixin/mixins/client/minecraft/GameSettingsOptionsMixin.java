package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.settings.GameSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.basdxz.rightproperguiscale.config.RightProperGUIScaleConfig;

/** Exposes a fractional slider without modifying final enum fields through reflection. */
@Mixin(GameSettings.Options.class)
public abstract class GameSettingsOptionsMixin {

    @Inject(method = "getEnumFloat", at = @At("HEAD"), cancellable = true, require = 1)
    private void guiScaleSlider(CallbackInfoReturnable<Boolean> callback) {
        if ((Object) this == GameSettings.Options.GUI_SCALE) {
            callback.setReturnValue(true);
        }
    }

    @Inject(method = "getValueMax", at = @At("HEAD"), cancellable = true, require = 1)
    private void guiScaleMaximum(CallbackInfoReturnable<Float> callback) {
        if ((Object) this == GameSettings.Options.GUI_SCALE) {
            callback.setReturnValue(
                RightProperGUIScaleConfig.range()
                    .maximum());
        }
    }

    @Inject(method = "normalizeValue", at = @At("HEAD"), cancellable = true, require = 1)
    private void normalizeGuiScale(float value, CallbackInfoReturnable<Float> callback) {
        if ((Object) this == GameSettings.Options.GUI_SCALE) {
            var range = RightProperGUIScaleConfig.range();
            callback.setReturnValue((range.clamp(value) - range.minimum()) / (range.maximum() - range.minimum()));
        }
    }

    @Inject(method = "denormalizeValue", at = @At("HEAD"), cancellable = true, require = 1)
    private void denormalizeGuiScale(float value, CallbackInfoReturnable<Float> callback) {
        if ((Object) this == GameSettings.Options.GUI_SCALE) {
            var range = RightProperGUIScaleConfig.range();
            callback.setReturnValue(
                range.fromTick(
                    range.toTick(range.clamp(range.minimum() + value * (range.maximum() - range.minimum())))));
        }
    }
}
