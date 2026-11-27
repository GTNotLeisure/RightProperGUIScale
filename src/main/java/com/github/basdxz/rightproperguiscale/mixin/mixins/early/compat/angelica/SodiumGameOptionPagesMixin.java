package com.github.basdxz.rightproperguiscale.mixin.mixins.early.compat.angelica;

import net.minecraft.client.resources.I18n;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.github.basdxz.rightproperguiscale.integration.angelica.AngelicaGuiScaleOption;
import com.google.common.collect.ImmutableList;

import me.jellysquid.mods.sodium.client.gui.SodiumGameOptionPages;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.storage.MinecraftOptionsStorage;

@Mixin(value = SodiumGameOptionPages.class, remap = false)
public abstract class SodiumGameOptionPagesMixin {

    @Inject(method = "general", at = @At("RETURN"), cancellable = true, require = 1)
    private static void replaceGuiScaleOption(CallbackInfoReturnable<OptionPage> callback) {
        var page = callback.getReturnValue();
        var groups = ImmutableList.<OptionGroup>builder();
        String guiScaleName = I18n.format("options.guiScale");
        for (var group : page.getGroups()) {
            var replacement = OptionGroup.createBuilder();
            for (var option : group.getOptions()) {
                replacement.add(
                    guiScaleName.equals(option.getName()) ? AngelicaGuiScaleOption.create(new MinecraftOptionsStorage())
                        : option);
            }
            groups.add(replacement.build());
        }
        callback.setReturnValue(new OptionPage(page.getName(), groups.build()));
    }
}
