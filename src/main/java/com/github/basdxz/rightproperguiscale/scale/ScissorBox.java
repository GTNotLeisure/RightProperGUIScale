package com.github.basdxz.rightproperguiscale.scale;

import org.lwjgl.opengl.GL11;

public record ScissorBox(int x, int y, int width, int height) {

    public ScissorBox intersect(ScissorBox other) {
        int left = Math.max(x, other.x);
        int bottom = Math.max(y, other.y);
        int right = Math.min(x + width, other.x + other.width);
        int top = Math.min(y + height, other.y + other.height);
        return new ScissorBox(left, bottom, Math.max(0, right - left), Math.max(0, top - bottom));
    }

    public void apply() {
        GL11.glScissor(x, y, width, height);
    }
}
