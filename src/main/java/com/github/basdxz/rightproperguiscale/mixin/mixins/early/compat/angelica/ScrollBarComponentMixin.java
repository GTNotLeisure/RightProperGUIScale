package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.components.ScrollBarComponent;
import me.flashyreese.mods.reeses_sodium_options.client.gui.frame.components.ScrollBarComponent.Mode;
import me.jellysquid.mods.sodium.client.util.Dim2i;

@Mixin(value = ScrollBarComponent.class, remap = false)
public abstract class ScrollBarComponentMixin {

    @Shadow(remap = false)
    @Final
    protected Dim2i dim;
    @Shadow(remap = false)
    @Final
    private Mode mode;
    @Shadow(remap = false)
    @Final
    private int frameLength;
    @Shadow(remap = false)
    @Final
    private int viewPortLength;
    @Shadow(remap = false)
    @Final
    private int maxScrollBarOffset;
    @Shadow(remap = false)
    private int offset;
    @Shadow(remap = false)
    private boolean isDragging;
    @Shadow(remap = false)
    private Dim2i scrollThumb;
    @Unique
    private double rightproperguiscale$grabOffset;

    @Shadow(remap = false)
    public abstract void setOffset(int value);

    @Inject(method = "updateThumbPosition", at = @At("HEAD"), cancellable = true, require = 1)
    private void alignThumbWithTrack(CallbackInfo callback) {
        int length = Math.max(0, (mode == Mode.VERTICAL ? dim.getHeight() : dim.getWidth()) - 4);
        int thumbLength = Math.clamp(
            (int) Math.round(length * Math.min(1D, viewPortLength / (double) Math.max(1, frameLength))),
            Math.min(4, length),
            length);
        int travel = length - thumbLength;
        int position = maxScrollBarOffset <= 0 ? 0 : (int) Math.round(offset * (double) travel / maxScrollBarOffset);
        scrollThumb = new Dim2i(
            dim.getOriginX() + 2 + (mode == Mode.HORIZONTAL ? position : 0),
            dim.getOriginY() + 2 + (mode == Mode.VERTICAL ? position : 0),
            mode == Mode.HORIZONTAL ? thumbLength : Math.max(0, dim.getWidth() - 4),
            mode == Mode.VERTICAL ? thumbLength : Math.max(0, dim.getHeight() - 4));
        callback.cancel();
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true, require = 1)
    private void captureThumb(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> callback) {
        isDragging = button == 0 && dim.containsCursor(mouseX, mouseY);
        if (isDragging) {
            double pointer = mode == Mode.VERTICAL ? mouseY : mouseX;
            int start = mode == Mode.VERTICAL ? scrollThumb.getOriginY() : scrollThumb.getOriginX();
            int length = mode == Mode.VERTICAL ? scrollThumb.getHeight() : scrollThumb.getWidth();
            rightproperguiscale$grabOffset = scrollThumb.containsCursor(mouseX, mouseY) ? pointer - start : length / 2D;
            rightproperguiscale$moveThumb(pointer);
        }
        callback.setReturnValue(isDragging);
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true, require = 1)
    private void dragWithinTrack(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> callback) {
        if (isDragging && button == 0) rightproperguiscale$moveThumb(mode == Mode.VERTICAL ? mouseY : mouseX);
        callback.setReturnValue(isDragging && button == 0);
    }

    @Unique
    private void rightproperguiscale$moveThumb(double pointer) {
        int origin = mode == Mode.VERTICAL ? dim.getOriginY() : dim.getOriginX();
        int length = mode == Mode.VERTICAL ? dim.getHeight() : dim.getWidth();
        int thumbLength = mode == Mode.VERTICAL ? scrollThumb.getHeight() : scrollThumb.getWidth();
        int travel = Math.max(0, length - 4 - thumbLength);
        double fraction = travel == 0 ? 0D
            : Math.clamp((pointer - rightproperguiscale$grabOffset - origin - 2D) / travel, 0D, 1D);
        int next = (int) Math.round(fraction * Math.max(0, maxScrollBarOffset));
        if (next != offset) setOffset(next);
    }
}
