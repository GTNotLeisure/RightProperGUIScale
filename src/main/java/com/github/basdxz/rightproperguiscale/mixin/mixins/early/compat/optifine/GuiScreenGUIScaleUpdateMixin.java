package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.optifine;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiVideoSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GuiScreen.class)
public abstract class GuiScreenGUIScaleUpdateMixin {

    @Inject(method = "mouseMovedOrUp(III)V", at = @At("RETURN"), require = 1)
    private void applyVideoSettingsScale(int mouseX, int mouseY, int button, CallbackInfo callback) {
        if ((Object) this instanceof GuiVideoSettings && button >= 0) {
            GUIScale.update();
        }
    }
}
