package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.guidenh;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = "com.hfstudio.guidenh.guide.internal.util.DisplayScale", remap = false)
public abstract class DisplayScaleMixin {

    @Shadow(remap = false)
    public static int cachedGuiScale;
    @Unique
    private static GuiViewport rightproperguiscale$cachedViewport;

    @Inject(method = "refreshIfNeeded", at = @At("HEAD"), require = 1)
    private static void invalidateFractionalScale(CallbackInfo callback) {
        var viewport = GuiViewport.current();
        if (rightproperguiscale$cachedViewport != viewport) {
            cachedGuiScale = -1;
            rightproperguiscale$cachedViewport = viewport;
        }
    }
}
