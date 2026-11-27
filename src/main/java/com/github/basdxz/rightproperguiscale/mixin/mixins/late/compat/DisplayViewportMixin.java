package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(targets = { "vazkii.akashictome.client.GuiTome", "thaumcraft.client.gui.GuiGolem" }, remap = false)
public abstract class DisplayViewportMixin {

    @ModifyArgs(
        method = "*",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glViewport(IIII)V", ordinal = 0),
        require = 1)
    private static void fractionalViewport(Args args) {
        var box = GuiViewport.current()
            .legacyScissor(args.get(0), args.get(1), args.get(2), args.get(3), true);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
