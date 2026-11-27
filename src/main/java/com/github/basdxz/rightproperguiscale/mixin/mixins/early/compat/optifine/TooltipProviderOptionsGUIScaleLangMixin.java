package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.optifine;

import net.minecraft.client.settings.GameSettings;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Pseudo
@Mixin(targets = "TooltipProviderOptions", remap = false)
public abstract class TooltipProviderOptionsGUIScaleLangMixin {

    @Redirect(
        method = "getTooltipLines(Lnet/minecraft/client/gui/GuiButton;I)[Ljava/lang/String;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/settings/GameSettings$Options;getEnumString()Ljava/lang/String;",
            remap = true),
        require = 1)
    private String guiScaleTooltip(GameSettings.Options option) {
        return option == GameSettings.Options.GUI_SCALE ? "options.rightProperGuiScale" : option.getEnumString();
    }
}
