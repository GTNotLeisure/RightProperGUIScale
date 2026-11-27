package com.github.basdxz.rightproperguiscale.mixin;

import com.gtnewhorizon.gtnhmixins.builders.ITargetMod;
import com.gtnewhorizon.gtnhmixins.builders.TargetModBuilder;

public enum TargetedMod implements ITargetMod {

    OPTIFINE("optifine.OptiFineClassTransformer"),
    SMOOTH_FONT("bre.smoothfont.asm.CorePlugin", "smoothfont"),
    BETTER_LOADING_SCREEN("alexiil.mods.load.coremod.LoadingScreenLoadPlugin", "betterloadingscreen"),
    ANGELICA("com.gtnewhorizons.angelica.loading.AngelicaTweaker", "angelica"),
    GUIDE_NH(null, "guidenh"),
    BETTER_QUESTING(null, "betterquesting");

    private final TargetModBuilder builder;

    TargetedMod(String targetClass) {
        builder = new TargetModBuilder().setTargetClass(targetClass);
    }

    TargetedMod(String coreModClass, String modId) {
        builder = new TargetModBuilder().setCoreModClass(coreModClass)
            .setModId(modId);
    }

    @Override
    public TargetModBuilder getBuilder() {
        return builder;
    }
}
