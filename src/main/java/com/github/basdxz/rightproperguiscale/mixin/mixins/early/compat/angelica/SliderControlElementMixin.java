package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import me.jellysquid.mods.sodium.client.gui.options.Option;
import me.jellysquid.mods.sodium.client.gui.options.control.element.SodiumControlElement;
import me.jellysquid.mods.sodium.client.util.Dim2i;

@Mixin(
    targets = "me.jellysquid.mods.sodium.client.gui.options.control.element.SodiumControlElementFactory$SliderControlElement",
    remap = false)
public abstract class SliderControlElementMixin extends SodiumControlElement<Integer> {

    public SliderControlElementMixin(Option<Integer> option, Dim2i dim) {
        super(option, dim);
    }

    @Shadow(remap = false)
    protected abstract void setValueFromMouse(double mouseX);

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true, require = 1)
    private void dragToTrackEnds(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> callback) {
        if (button == 0 && option.isAvailable()) {
            setValueFromMouse(mouseX);
            callback.setReturnValue(true);
        }
    }
}
