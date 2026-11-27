package com.github.basdxz.rightproperguiscale.mixin;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    GUI_SCALE(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins(
            "minecraft.MinecraftGUIScaleConfigLoading",
            "minecraft.GameSettingsInitGUIScaleMixin",
            "minecraft.GameSettingGUIScaleSliderMixin",
            "minecraft.GameSettingGUIScaleLoadSaveMixin",
            "minecraft.GameSettingsOptionsMixin",
            "minecraft.GuiOptionSliderMixin",
            "minecraft.ScaledResolutionPatchMixin",
            "minecraft.GuiEnchantmentBookAlignmentMixin",
            "minecraft.LoadingScreenRendererSizeMixin",
            "minecraft.GuiNewChatMouseOffsetMixin")),
    VANILLA_LOADING_SCREEN(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins("minecraft.MinecraftLoadingScreenSizeMixin")
        .addExcludedMod(TargetedMod.BETTER_LOADING_SCREEN)),
    OPTIFINE(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins(
            "compat.optifine.GuiScreenGUIScaleUpdateMixin",
            "compat.optifine.TooltipProviderOptionsGUIScaleLangMixin")
        .addRequiredMod(TargetedMod.OPTIFINE)),
    ANGELICA(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins(
            "compat.angelica.SodiumGameOptionPagesMixin",
            "compat.angelica.AbstractFrameMixin",
            "compat.angelica.ReeseSodiumVideoOptionsScreenMixin",
            "compat.angelica.ScrollableFrameMixin",
            "compat.angelica.ScrollBarComponentMixin",
            "compat.angelica.SliderControlElementMixin",
            "compat.angelica.IrisGuiUtilMixin")
        .addRequiredMod(TargetedMod.ANGELICA)),
    LEGACY_GUI_COORDINATES(new MixinBuilder().setPhase(Phase.LATE)
        .addClientMixins(
            "compat.DisplayScissorMixin",
            "compat.ComputedScissorMixin",
            "compat.LogicalScissorStackMixin",
            "compat.ScaledScissorMixin",
            "compat.DisplayViewportMixin",
            "compat.etfuturum.EtFuturumEnchantmentMixin",
            "compat.malisis.MalisisGuiRendererMixin",
            "compat.enderio.IoConfigRendererMixin",
            "compat.enderio.GuiEnderfaceMixin")),
    GUIDE_NH(new MixinBuilder().setPhase(Phase.LATE)
        .addClientMixins("compat.guidenh.DisplayScaleMixin", "compat.guidenh.GuidebookViewportMixin")
        .addRequiredMod(TargetedMod.GUIDE_NH)),
    BETTER_QUESTING(new MixinBuilder().setPhase(Phase.LATE)
        .addClientMixins("compat.betterquesting.RenderUtilsScissorAlignmentMixin")
        .addRequiredMod(TargetedMod.BETTER_QUESTING));

    private final MixinBuilder builder;

    Mixins(MixinBuilder builder) {
        this.builder = builder;
    }

    @Override
    public MixinBuilder getBuilder() {
        return builder;
    }
}
