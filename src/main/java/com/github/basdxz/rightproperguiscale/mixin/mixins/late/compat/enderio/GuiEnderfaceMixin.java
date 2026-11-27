package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.enderio;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = "crazypants.enderio.enderface.GuiEnderface", remap = false)
public abstract class GuiEnderfaceMixin {

    @ModifyArgs(
        method = "updateCamera",
        at = @At(value = "INVOKE", target = "Lcom/enderio/core/common/vecmath/Camera;setViewport(IIII)V"),
        require = 1)
    private void fractionalCameraOrigin(Args args) {
        var viewport = GuiViewport.current();
        int x = args.get(0);
        int y = args.get(1);
        args.set(
            0,
            (int) Math
                .round(x * (double) viewport.framebufferWidth() / viewport.integerScale() / viewport.scaledWidth()));
        args.set(
            1,
            (int) Math
                .round(y * (double) viewport.framebufferHeight() / viewport.integerScale() / viewport.scaledHeight()));
    }
}
