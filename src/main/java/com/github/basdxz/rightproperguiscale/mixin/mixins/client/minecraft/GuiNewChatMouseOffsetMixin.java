package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.util.MathHelper;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GuiNewChat.class)
public abstract class GuiNewChatMouseOffsetMixin {

    @Shadow
    @Final
    private Minecraft mc;

    @Redirect(
        method = "func_146236_a(II)Lnet/minecraft/util/IChatComponent;",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/MathHelper;floor_float(F)I", ordinal = 0),
        require = 1)
    private int fractionalMouseX(float original, int mouseX, int mouseY) {
        float scale = GUIScale.effectiveScale(mc.displayWidth, mc.displayHeight);
        return MathHelper.floor_float((mouseX / scale - 3F) / mc.gameSettings.chatScale);
    }

    @Redirect(
        method = "func_146236_a(II)Lnet/minecraft/util/IChatComponent;",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/MathHelper;floor_float(F)I", ordinal = 1),
        require = 1)
    private int fractionalMouseY(float original, int mouseX, int mouseY) {
        float scale = GUIScale.effectiveScale(mc.displayWidth, mc.displayHeight);
        return MathHelper.floor_float((mouseY / scale - 27F) / mc.gameSettings.chatScale);
    }
}
