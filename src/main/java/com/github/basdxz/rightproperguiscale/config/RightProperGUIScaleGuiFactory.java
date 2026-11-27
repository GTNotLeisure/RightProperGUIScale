package com.github.basdxz.rightproperguiscale.config;

import java.util.Collections;
import java.util.Set;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;

import cpw.mods.fml.client.IModGuiFactory;

public class RightProperGUIScaleGuiFactory implements IModGuiFactory {

    @Override
    public void initialize(Minecraft client) {}

    @Override
    public Class<? extends GuiScreen> mainConfigGuiClass() {
        return RightProperGUIScaleGuiConfig.class;
    }

    @Override
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return Collections.emptySet();
    }

    @Override
    public RuntimeOptionGuiHandler getHandlerFor(RuntimeOptionCategoryElement element) {
        return null;
    }
}
