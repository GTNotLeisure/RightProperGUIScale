package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.settings.GameSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GuiOptionSlider.class)
public abstract class GuiOptionSliderMixin {

    @Shadow
    private GameSettings.Options field_146133_q;

    @Inject(method = "mouseReleased", at = @At("RETURN"), require = 1)
    private void applyGuiScale(int mouseX, int mouseY, CallbackInfo callback) {
        if (field_146133_q == GameSettings.Options.GUI_SCALE) {
            GUIScale.update();
        }
    }
}
