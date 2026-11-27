package com.github.basdxz.rightproperguiscale.mixin.mixins.early.minecraft;

import net.minecraft.client.gui.GuiEnchantment;

import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Mixin(GuiEnchantment.class)
public abstract class GuiEnchantmentBookAlignmentMixin {

    @Redirect(
        method = "drawGuiContainerBackgroundLayer(FII)V",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glViewport(IIII)V", remap = false, ordinal = 0),
        require = 1)
    private void fixBookViewport(int x, int y, int width, int height) {
        var viewport = GuiViewport.current();
        var box = viewport.scissor((viewport.scaledWidth() - 320) / 2, (viewport.scaledHeight() - 240) / 2, 320, 240);
        GL11.glViewport(box.x(), box.y(), box.width(), box.height());
    }
}
