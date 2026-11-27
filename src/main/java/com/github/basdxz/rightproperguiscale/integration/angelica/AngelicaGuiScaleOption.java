package com.github.basdxz.rightproperguiscale.integration.angelica;

import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

import com.github.basdxz.rightproperguiscale.GUIScale;
import com.github.basdxz.rightproperguiscale.config.RightProperGUIScaleConfig;

import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.control.SliderControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;

public class AngelicaGuiScaleOption {

    private AngelicaGuiScaleOption() {}

    public static OptionImpl<GameSettings, Integer> create(OptionStorage<GameSettings> storage) {
        var range = RightProperGUIScaleConfig.range();
        return OptionImpl.createBuilder(int.class, storage)
            .setName(I18n.format("options.guiScale"))
            .setTooltip(I18n.format("options.rightproperguiscale.tooltip"))
            .setControl(
                option -> new SliderControl(
                    option,
                    0,
                    range.tickCount(),
                    1,
                    tick -> GUIScale.format(range.fromTick(tick)) + "x"))
            .setBinding(
                (settings, tick) -> GUIScale.set(range.fromTick(tick), false),
                settings -> range.toTick(GUIScale.value()))
            .build();
    }
}
