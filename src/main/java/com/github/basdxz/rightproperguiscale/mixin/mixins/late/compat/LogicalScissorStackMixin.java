package com.github.basdxz.rightproperguiscale.mixin.mixins.late.compat;

import java.util.Stack;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.github.basdxz.rightproperguiscale.scale.GuiScissor;
import com.github.basdxz.rightproperguiscale.scale.GuiViewport;
import com.github.basdxz.rightproperguiscale.scale.ScissorState;

@Pseudo
@Mixin(
    targets = { "codechicken.nei.scroll.GuiHelper", "com.gtnewhorizons.modularui.api.drawable.GuiHelper" },
    remap = false)
public abstract class LogicalScissorStackMixin {

    @Shadow(remap = false)
    @Final
    private static Stack<int[]> scissorFrameStack;
    @Unique
    private static ScissorState rightproperguiscale$externalScissor;

    @Inject(method = "pushScissorFrame", at = @At("HEAD"), require = 1)
    private static void saveExternalScissor(int x, int y, int width, int height, CallbackInfo callback) {
        if (scissorFrameStack.isEmpty()) rightproperguiscale$externalScissor = GuiScissor.capture();
    }

    @Inject(method = "pushScissorFrame", at = @At("RETURN"), require = 1)
    private static void intersectLogicalBounds(int x, int y, int width, int height, CallbackInfo callback) {
        var viewport = GuiViewport.current();
        int size = scissorFrameStack.size();
        int[] parent = size > 1 ? scissorFrameStack.get(size - 2)
            : new int[] { 0, 0, viewport.scaledWidth(), viewport.scaledHeight() };
        // NEI has already transformed the argument slots into screen coordinates here.
        int left = Math.max(x, parent[0]);
        int top = Math.max(y, parent[1]);
        int right = Math.min(x + Math.max(0, width), parent[0] + parent[2]);
        int bottom = Math.min(y + Math.max(0, height), parent[1] + parent[3]);
        int[] current = scissorFrameStack.peek();
        current[0] = left;
        current[1] = top;
        current[2] = Math.max(0, right - left);
        current[3] = Math.max(0, bottom - top);
        rightproperguiscale$externalScissor.constrain(viewport.scissor(current[0], current[1], current[2], current[3]))
            .apply();
    }

    @Inject(method = "popScissorFrame", at = @At("RETURN"), require = 1)
    private static void restoreExternalScissor(CallbackInfo callback) {
        if (scissorFrameStack.isEmpty()) {
            rightproperguiscale$externalScissor.restore();
            rightproperguiscale$externalScissor = null;
        } else {
            int[] current = scissorFrameStack.peek();
            rightproperguiscale$externalScissor.constrain(
                GuiViewport.current()
                    .scissor(current[0], current[1], current[2], current[3]))
                .apply();
        }
    }
}
