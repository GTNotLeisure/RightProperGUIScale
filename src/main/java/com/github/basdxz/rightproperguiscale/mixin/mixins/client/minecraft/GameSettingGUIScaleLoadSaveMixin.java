package com.github.basdxz.rightproperguiscale.mixin.mixins.client.minecraft;

import net.minecraft.client.settings.GameSettings;

import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

import com.github.basdxz.rightproperguiscale.GUIScale;

@Mixin(GameSettings.class)
public abstract class GameSettingGUIScaleLoadSaveMixin {

    @Redirect(
        method = "loadOptions()V",
        slice = @Slice(
            from = @At(
                value = "FIELD",
                opcode = Opcodes.PUTFIELD,
                target = "Lnet/minecraft/client/settings/GameSettings;renderDistanceChunks:I"),
            to = @At(
                value = "FIELD",
                opcode = Opcodes.PUTFIELD,
                target = "Lnet/minecraft/client/settings/GameSettings;guiScale:I")),
        at = @At(value = "INVOKE", target = "Ljava/lang/Integer;parseInt(Ljava/lang/String;)I"),
        require = 1)
    private int loadGuiScale(String guiScale) {
        setGUIScaleFromOptionsFile(guiScale);
        return loadedGUIScale();
    }

    private void setGUIScaleFromOptionsFile(String guiScale) {
        GUIScale.load(parseGUIScaleFromOptionsFile(guiScale));
    }

    private float parseGUIScaleFromOptionsFile(String guiScale) {
        return Float.parseFloat(guiScale);
    }

    private int loadedGUIScale() {
        return GUIScale.vanillaValue();
    }

    @Redirect(
        method = "saveOptions()V",
        slice = @Slice(
            from = @At(
                value = "FIELD",
                opcode = Opcodes.GETFIELD,
                target = "Lnet/minecraft/client/settings/GameSettings;guiScale:I"),
            to = @At(
                value = "FIELD",
                opcode = Opcodes.GETFIELD,
                target = "Lnet/minecraft/client/settings/GameSettings;particleSetting:I")),
        at = @At(value = "INVOKE", target = "Ljava/lang/StringBuilder;append(I)Ljava/lang/StringBuilder;"),
        require = 1)
    private StringBuilder saveGuiScale(StringBuilder instance, int minecraftGuiScale) {
        return appendGuiScaleToOptionsFile(instance);
    }

    private StringBuilder appendGuiScaleToOptionsFile(StringBuilder optionsFileStringBuilder) {
        return optionsFileStringBuilder.append(GUIScale.value());
    }
}
