package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import com.github.basdxz.rightproperguiscale.scale.GuiViewport;

@Pseudo
@Mixin(
    targets = { "lumien.randomthings.Client.RenderUtils", "com.gitlab.cdagaming.unilib.utils.gui.RenderUtils" },
    remap = false)
public abstract class ComputedScissorMixin {

    @ModifyArgs(
        method = "*",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glScissor(IIII)V"),
        require = 1)
    private static void fractionalScissor(Args args) {
        var client = Minecraft.getMinecraft();
        int requested = client.gameSettings.guiScale;
        int limit = requested == 0 ? 1000 : requested;
        int scale = 1;
        while (scale < limit && client.displayWidth / (scale + 1) >= 320 && client.displayHeight / (scale + 1) >= 240)
            scale++;
        int x = args.get(0);
        int y = args.get(1);
        int width = args.get(2);
        int height = args.get(3);
        var box = GuiViewport.current()
            .scissor(
                x / (double) scale,
                (client.displayHeight - (double) y - height) / scale,
                width / (double) scale,
                height / (double) scale);
        args.setAll(box.x(), box.y(), box.width(), box.height());
    }
}
