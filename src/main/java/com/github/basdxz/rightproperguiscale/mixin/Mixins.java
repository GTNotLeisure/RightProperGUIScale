package com.github.basdxz.rightproperguiscale.mixin;

import com.gtnewhorizon.gtnhmixins.builders.IMixins;
import com.gtnewhorizon.gtnhmixins.builders.MixinBuilder;

public enum Mixins implements IMixins {

    GUI_SCALE(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins(
            "client.minecraft.MinecraftGUIScaleConfigLoading",
            "client.minecraft.GameSettingsInitGUIScaleMixin",
            "client.minecraft.GameSettingGUIScaleSliderMixin",
            "client.minecraft.GameSettingGUIScaleLoadSaveMixin",
            "client.minecraft.GameSettingsOptionsMixin",
            "client.minecraft.GuiOptionSliderMixin",
            "client.minecraft.ScaledResolutionPatchMixin",
            "client.minecraft.GuiEnchantmentBookAlignmentMixin",
            "client.minecraft.LoadingScreenRendererSizeMixin",
            "client.minecraft.GuiNewChatMouseOffsetMixin")),
    VANILLA_LOADING_SCREEN(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins("client.minecraft.MinecraftLoadingScreenSizeMixin")
        .addExcludedMod(TargetedMod.BETTER_LOADING_SCREEN)),
    OPTIFINE(new MixinBuilder().setPhase(Phase.EARLY)
        .addClientMixins(
            "client.optifine.GuiScreenGUIScaleUpdateMixin",
            "client.optifine.TooltipProviderOptionsGUIScaleLangMixin")
        .addRequiredMod(TargetedMod.OPTIFINE)),
    ANGELICA(new MixinBuilder().setPhase(Phase.LATE)
        .addClientMixins("client.angelica.SodiumGameOptionPagesMixin")
        .addRequiredMod(TargetedMod.ANGELICA)),
    BETTER_QUESTING(new MixinBuilder().setPhase(Phase.LATE)
        .addClientMixins("client.betterquesting.RenderUtilsScissorAlignmentMixin")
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
