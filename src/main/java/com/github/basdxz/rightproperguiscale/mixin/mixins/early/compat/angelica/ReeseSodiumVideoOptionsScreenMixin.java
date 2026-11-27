package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import java.util.List;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.GUIScale;
import com.github.basdxz.rightproperguiscale.scale.GuiViewport;
import com.gtnewhorizons.angelica.client.gui.ScrollableGuiScreen;
import com.gtnewhorizons.angelica.compat.mojang.Element;

import me.flashyreese.mods.reeses_sodium_options.client.gui.ReeseSodiumVideoOptionsScreen;

@Mixin(value = ReeseSodiumVideoOptionsScreen.class, remap = false)
public abstract class ReeseSodiumVideoOptionsScreenMixin extends ScrollableGuiScreen {

    @Shadow(remap = false)
    @Final
    private List<Element> children;

    @Shadow(remap = false)
    private Element focused;

    @Inject(method = "initGui", at = @At("HEAD"), require = 1, remap = true)
    private void clearPreviousWidgets(CallbackInfo callback) {
        for (var child : children) child.mouseReleased(0, 0, 0);
        children.clear();
        focused = null;
    }

    @Inject(method = "applyChanges", at = @At("RETURN"), require = 1)
    private void refreshAfterApplyingOptions(CallbackInfo callback) {
        var viewport = GuiViewport.current();
        if (width != viewport.scaledWidth() || height != viewport.scaledHeight()) GUIScale.refreshScreen();
    }

    @Override
    protected void mouseMovedOrUp(int mouseX, int mouseY, int button) {
        super.mouseMovedOrUp(mouseX, mouseY, button);
        if (button >= 0) {
            for (var child : children) child.mouseReleased(mouseX, mouseY, button);
        }
    }
}
