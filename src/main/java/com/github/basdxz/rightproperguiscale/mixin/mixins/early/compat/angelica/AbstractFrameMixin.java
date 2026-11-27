package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.scale.GuiScissor;
import com.gtnewhorizons.angelica.compat.mojang.ParentElement;

import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.AbstractFrame;

@Mixin(value = AbstractFrame.class, remap = false)
public abstract class AbstractFrameMixin implements ParentElement {

    @Inject(method = "applyScissor", at = @At("HEAD"), cancellable = true, require = 1)
    private void fractionalScissor(int x, int y, int width, int height, Runnable action, CallbackInfo callback) {
        GuiScissor.withScissor(x, y, width, height, action);
        callback.cancel();
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            setDragging(false);
            var focused = getFocused();
            if (focused != null) focused.mouseReleased(mouseX, mouseY, button);
        }
        // Allow subclasses to release scrollbars that are outside their child lists.
        return false;
    }
}
