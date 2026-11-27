package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.gtnewhorizons.angelica.compat.mojang.Element;

import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.AbstractFrame;
import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.ScrollableFrame;
import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.components.ScrollBarComponent;
import me.jellysquid.mods.sodium.client.util.Dim2i;

@Mixin(value = ScrollableFrame.class, remap = false)
public abstract class ScrollableFrameMixin extends AbstractFrame {

    @Shadow(remap = false)
    @Final
    protected AbstractFrame frame;
    @Shadow(remap = false)
    private Dim2i viewPortDimension;
    @Shadow(remap = false)
    private ScrollBarComponent verticalScrollBar;
    @Shadow(remap = false)
    private ScrollBarComponent horizontalScrollBar;

    public ScrollableFrameMixin(Dim2i dim, boolean renderOutline) {
        super(dim, renderOutline);
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true, require = 1)
    private void clickVisibleContent(double mouseX, double mouseY, int button,
        CallbackInfoReturnable<Boolean> callback) {
        Element target = null;
        if (horizontalScrollBar != null && horizontalScrollBar.mouseClicked(mouseX, mouseY, button)) {
            target = horizontalScrollBar;
        } else if (verticalScrollBar != null && verticalScrollBar.mouseClicked(mouseX, mouseY, button)) {
            target = verticalScrollBar;
        } else {
            var viewport = viewPortDimension == null ? dim : viewPortDimension;
            if (viewport.containsCursor(mouseX, mouseY) && frame.mouseClicked(mouseX, mouseY, button)) target = frame;
        }
        if (target != null) {
            setFocused(target);
            if (button == 0) setDragging(true);
        }
        callback.setReturnValue(target != null);
    }

    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true, require = 1)
    private void scrollVisibleContent(double mouseX, double mouseY, double amount,
        CallbackInfoReturnable<Boolean> callback) {
        if (!dim.containsCursor(mouseX, mouseY)) {
            callback.setReturnValue(false);
            return;
        }
        var viewport = viewPortDimension == null ? dim : viewPortDimension;
        boolean handled = viewport.containsCursor(mouseX, mouseY) && frame.mouseScrolled(mouseX, mouseY, amount);
        if (!handled && verticalScrollBar != null) handled = verticalScrollBar.mouseScrolled(mouseX, mouseY, amount);
        if (!handled && horizontalScrollBar != null)
            handled = horizontalScrollBar.mouseScrolled(mouseX, mouseY, amount);
        callback.setReturnValue(handled);
    }
}
