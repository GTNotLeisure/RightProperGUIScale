package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat.etfuturum;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = "ganymedes01.etfuturum.client.gui.inventory.GuiEnchantment", remap = false)
public abstract class EtFuturumEnchantmentMixin {

    @ModifyArgs(
        method = { "drawGuiContainerBackgroundLayer", "func_146976_a" },
        at = @At(
            value = "INVOKE",
            target = "Lganymedes01/etfuturum/client/OpenGLHelper;viewport(IIII)V",
            ordinal = 0,
            remap = false),
        require = 1)
    private void fractionalBookViewport(Args args) {
        var viewport = GuiViewport.current();
        var box = viewport.scissor((viewport.scaledWidth() - 320) / 2, (viewport.scaledHeight() - 240) / 2, 320, 240);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
