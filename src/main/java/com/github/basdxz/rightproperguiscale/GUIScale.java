package com.github.basdxz.rightproperguiscale;

import java.text.DecimalFormat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

import com.github.basdxz.rightproperguiscale.command.GUIScaleCommand;
import com.github.basdxz.rightproperguiscale.config.RightProperGUIScaleConfig;
import com.github.basdxz.rightproperguiscale.scale.GuiScaleRange;
import com.github.basdxz.rightproperguiscale.util.Util;

public class GUIScale {

    private static final DecimalFormat FLOAT_FORMAT = new DecimalFormat();
    private static boolean initialized;
    private static GuiScaleRange formatRange;
    private static float value = (float) RightProperGUIScaleConfig.GUI_SCALE_DEFAULT;
    private static float preview = value;
    private static int vanillaValue = vanillaGuiScaleSetting(value);

    private GUIScale() {}

    public static void init() {
        if (!initialized) {
            GUIScaleCommand.register();
            initialized = true;
        }
    }

    public static float value() {
        return value;
    }

    public static int vanillaValue() {
        return vanillaValue;
    }

    public static void configure() {
        RightProperGUIScaleConfig.validate();
        preview = RightProperGUIScaleConfig.range()
            .clamp(value);
        apply();
    }

    public static String sliderLabel() {
        var client = Minecraft.getMinecraft();
        return I18n.format(GameSettings.Options.GUI_SCALE.getEnumString()) + ": "
            + format(preview)
            + "x ("
            + format(effectiveScale(client.displayWidth, client.displayHeight))
            + "x)";
    }

    public static String format(float scale) {
        var range = RightProperGUIScaleConfig.range();
        if (formatRange != range) {
            int digits = range.fractionDigits();
            FLOAT_FORMAT.setMinimumFractionDigits(digits);
            FLOAT_FORMAT.setMaximumFractionDigits(digits);
            formatRange = range;
        }
        return FLOAT_FORMAT.format(scale);
    }

    public static float effectiveScale(int width, int height) {
        return RightProperGUIScaleConfig.range()
            .effectiveScale(
                value,
                width,
                height,
                RightProperGUIScaleConfig.MIN_SCALED_WIDTH,
                RightProperGUIScaleConfig.MIN_SCALED_HEIGHT);
    }

    public static void set(float scale) {
        setTemp(scale);
        update();
    }

    public static void load(float scale) {
        var range = RightProperGUIScaleConfig.range();
        float requested = scale == 0F ? range.maximum() : scale;
        preview = range
            .clamp(Float.isFinite(requested) ? requested : (float) RightProperGUIScaleConfig.GUI_SCALE_DEFAULT);
        value = preview;
        vanillaValue = vanillaGuiScaleSetting(value);
    }

    public static void setTemp(float scale) {
        preview = RightProperGUIScaleConfig.range()
            .clamp(scale);
    }

    public static void update() {
        if (value != preview) apply();
    }

    private static void apply() {
        value = preview;
        vanillaValue = vanillaGuiScaleSetting(value);
        var settings = Minecraft.getMinecraft().gameSettings;
        if (settings != null) settings.guiScale = vanillaValue;
        resize();
    }

    private static void resize() {
        var client = Minecraft.getMinecraft();
        if (client.currentScreen != null) {
            var resolution = Util.newScaledResolution();
            client.currentScreen
                .setWorldAndResolution(client, resolution.getScaledWidth(), resolution.getScaledHeight());
        }
    }

    private static int vanillaGuiScaleSetting(float scale) {
        return scale > 3F ? 0 : Math.max(1, (int) Math.ceil(scale));
    }

    public static void save() {
        Minecraft.getMinecraft().gameSettings.saveOptions();
    }
}
