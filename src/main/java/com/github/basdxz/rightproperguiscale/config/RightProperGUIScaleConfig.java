package com.github.basdxz.rightproperguiscale.config;

import com.github.basdxz.rightproperguiscale.Tags;
import com.github.basdxz.rightproperguiscale.scale.GuiScaleRange;
import com.gtnewhorizon.gtnhlib.config.Config;
import com.gtnewhorizon.gtnhlib.config.ConfigException;
import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;

@Config(modid = Tags.MODID)
public class RightProperGUIScaleConfig {

    @Config.Comment("Minimum setting of the GUI scale.")
    @Config.LangKey("config.rightproperguiscale.min")
    @Config.DefaultDouble(1D)
    @Config.RangeDouble(min = 0.1D, max = 999D)
    public static double GUI_SCALE_MIN = 1D;

    @Config.Comment("Maximum setting of the GUI scale.")
    @Config.LangKey("config.rightproperguiscale.max")
    @Config.DefaultDouble(10D)
    @Config.RangeDouble(min = 1D, max = 1000D)
    public static double GUI_SCALE_MAX = 10D;

    @Config.Comment("Step size of the GUI scale slider.")
    @Config.LangKey("config.rightproperguiscale.step")
    @Config.DefaultDouble(0.1D)
    @Config.RangeDouble(min = 0.01D, max = 1000D)
    public static double GUI_SCALE_STEP = 0.1D;

    @Config.Comment("Default GUI scale used when no scale has been saved.")
    @Config.LangKey("config.rightproperguiscale.default")
    @Config.DefaultDouble(4D)
    @Config.RangeDouble(min = 0.1D, max = 1000D)
    public static double GUI_SCALE_DEFAULT = 4D;

    @Config.Comment("Minimum logical GUI width.")
    @Config.LangKey("config.rightproperguiscale.min_scaled_width")
    @Config.DefaultInt(320)
    @Config.RangeInt(min = 80, max = 15360)
    public static int MIN_SCALED_WIDTH = 320;

    @Config.Comment("Minimum logical GUI height.")
    @Config.LangKey("config.rightproperguiscale.min_scaled_height")
    @Config.DefaultInt(240)
    @Config.RangeInt(min = 60, max = 8640)
    public static int MIN_SCALED_HEIGHT = 240;

    @Config.Ignore
    private static GuiScaleRange range = new GuiScaleRange(1F, 10F, 0.1F);
    @Config.Ignore
    private static boolean registered;

    private RightProperGUIScaleConfig() {}

    public static void register() {
        if (registered) return;
        try {
            ConfigurationManager.registerConfig(RightProperGUIScaleConfig.class);
        } catch (ConfigException exception) {
            throw new IllegalStateException("Cannot register GUI scale configuration", exception);
        }
        validate();
        registered = true;
    }

    public static void validate() {
        GUI_SCALE_MIN = finiteOrDefault(GUI_SCALE_MIN, 1D, 0.1D, 999D);
        GUI_SCALE_MAX = Math.max(GUI_SCALE_MIN + 0.01D, finiteOrDefault(GUI_SCALE_MAX, 10D, 1D, 1000D));
        GUI_SCALE_STEP = finiteOrDefault(GUI_SCALE_STEP, 0.1D, 0.01D, 1000D);
        GUI_SCALE_DEFAULT = finiteOrDefault(GUI_SCALE_DEFAULT, 4D, GUI_SCALE_MIN, GUI_SCALE_MAX);
        MIN_SCALED_WIDTH = Math.clamp(MIN_SCALED_WIDTH, 80, 15360);
        MIN_SCALED_HEIGHT = Math.clamp(MIN_SCALED_HEIGHT, 60, 8640);
        range = new GuiScaleRange((float) GUI_SCALE_MIN, (float) GUI_SCALE_MAX, (float) GUI_SCALE_STEP);
    }

    public static GuiScaleRange range() {
        return range;
    }

    private static double finiteOrDefault(double value, double fallback, double minimum, double maximum) {
        return Math.clamp(Double.isFinite(value) ? value : fallback, minimum, maximum);
    }
}
