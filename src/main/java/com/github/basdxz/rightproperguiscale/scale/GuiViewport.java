package com.github.basdxz.rightproperguiscale.scale;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

import com.github.basdxz.rightproperguiscale.GUIScale;

public record GuiViewport(int framebufferWidth, int framebufferHeight, int scaledWidth, int scaledHeight,
    int integerScale) {

    private static GuiViewport cached;
    private static float cachedScale;
    private static int cachedSetting;
    private static boolean cachedUnicode;

    public static GuiViewport current() {
        var client = Minecraft.getMinecraft();
        float scale = GUIScale.effectiveScale(client.displayWidth, client.displayHeight);
        int setting = client.gameSettings == null ? GUIScale.vanillaValue() : client.gameSettings.guiScale;
        boolean unicode = client.gameSettings != null && client.func_152349_b();
        if (cached != null && cached.framebufferWidth == client.displayWidth
            && cached.framebufferHeight == client.displayHeight
            && cachedScale == scale
            && cachedSetting == setting
            && cachedUnicode == unicode) return cached;
        var resolution = new ScaledResolution(client, client.displayWidth, client.displayHeight);
        cachedScale = scale;
        cachedSetting = setting;
        cachedUnicode = unicode;
        cached = new GuiViewport(
            client.displayWidth,
            client.displayHeight,
            resolution.getScaledWidth(),
            resolution.getScaledHeight(),
            resolution.getScaleFactor());
        return cached;
    }

    public double mouseX(int physicalX) {
        return physicalX * (double) scaledWidth / framebufferWidth;
    }

    public double mouseY(int physicalY) {
        return physicalY * (double) scaledHeight / framebufferHeight;
    }

    public ScissorBox legacyScissor(int x, int y, int width, int height, boolean scaledOrigin) {
        double origin = scaledOrigin ? scaledHeight * (double) integerScale : framebufferHeight;
        return scissor(
            x / (double) integerScale,
            (origin - y - height) / integerScale,
            width / (double) integerScale,
            height / (double) integerScale);
    }

    public ScissorBox scissor(double x, double y, double width, double height) {
        double scaleX = framebufferWidth / (double) scaledWidth;
        double scaleY = framebufferHeight / (double) scaledHeight;
        int left = (int) Math.floor(x * scaleX);
        int right = width <= 0 ? left : (int) Math.ceil((x + width) * scaleX);
        int bottom = (int) Math.floor(framebufferHeight - (y + Math.max(0, height)) * scaleY);
        int top = height <= 0 ? bottom : (int) Math.ceil(framebufferHeight - y * scaleY);
        return new ScissorBox(left, bottom, Math.max(0, right - left), Math.max(0, top - bottom));
    }
}
