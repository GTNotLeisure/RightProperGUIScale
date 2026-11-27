package com.github.basdxz.rightproperguiscale.config;

import net.minecraft.client.gui.GuiScreen;

import com.github.basdxz.rightproperguiscale.GUIScale;
import com.github.basdxz.rightproperguiscale.Tags;
import com.gtnewhorizon.gtnhlib.config.ConfigException;
import com.gtnewhorizon.gtnhlib.config.ConfigurationManager;
import com.gtnewhorizon.gtnhlib.config.SimpleGuiConfig;

public class RightProperGUIScaleGuiConfig extends SimpleGuiConfig {

    public RightProperGUIScaleGuiConfig(GuiScreen parent) throws ConfigException {
        super(parent, Tags.MODID, Tags.MODNAME, RightProperGUIScaleConfig.class);
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        GUIScale.configure();
        ConfigurationManager.save(RightProperGUIScaleConfig.class);
    }
}
