# Right Proper GUI Scale
![image](https://user-images.githubusercontent.com/5740991/181659835-dc6a916c-9753-4dfb-9aad-459fbd9755eb.png)

Right Proper GUI Scale is a comprehensive GUI Scale modification for Minecraft 1.7.10, developed using Forge and Mixin.

## Features
-   Intuitive GUI Scale slider for seamless adjustments
-   Configurable limits and step size for the slider
-   In-game command for a more convenient way to change the GUI Scale
-   Fractional GUI scale controls in Angelica
-   Compatibility paths for OptiFine, SmoothFont, BetterLoadingScreen and GTNH BetterQuesting

## Releases
- Available on [Modrinth](https://modrinth.com/mod/rightproperguiscale)!

## Dependencies
- [GTNHLib 0.11.58+](https://github.com/GTNewHorizons/GTNHLib)
- [UniMixins 0.3.1+](https://github.com/LegacyModdingMC/UniMixins)

FalsePatternLib is no longer required. Angelica and BetterQuesting are optional; the adapters target Angelica 2.2.46 and BetterQuesting 3.8.94-GTNH.

## Building

Use JDK 25 and run `./gradlew assemble spotlessCheck -x test`. GTNHConvention and JVM Downgrader produce Java 8 bytecode with Java 17/21/25 multi-release entries. No unit tests are included or executed.

Use `/guiscale <number>` or the video settings slider to change the scale. The requested value is saved in `options.txt`; limits and step size are configured in the GTNHLib mod configuration screen.

## Mentions
- [FalsePattern](https://github.com/FalsePattern): FalsePatternLib and help debugging mixins
- [Houston](https://github.com/Houstonruss): the artwork, testing and mod request
- [huihiuhuai](https://github.com/huihiuhuai): Chinese translation from [PR #9](https://github.com/basdxz/RightProperGUIScale/pull/9)
