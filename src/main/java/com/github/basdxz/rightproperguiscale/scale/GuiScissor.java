package com.github.basdxz.rightproperguiscale.scale;

import java.nio.IntBuffer;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class GuiScissor {

    private static final IntBuffer SCISSOR_BUFFER = BufferUtils.createIntBuffer(16);

    private GuiScissor() {}

    public static ScissorState capture() {
        boolean enabled = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        SCISSOR_BUFFER.clear();
        GL11.glGetInteger(GL11.GL_SCISSOR_BOX, SCISSOR_BUFFER);
        var box = new ScissorBox(
            SCISSOR_BUFFER.get(0),
            SCISSOR_BUFFER.get(1),
            SCISSOR_BUFFER.get(2),
            SCISSOR_BUFFER.get(3));
        return new ScissorState(enabled, box);
    }

    public static void withScissor(int x, int y, int width, int height, Runnable action) {
        var previous = capture();
        var box = previous.constrain(
            GuiViewport.current()
                .scissor(x, y, width, height));
        GL11.glEnable(GL11.GL_SCISSOR_TEST);
        box.apply();
        try {
            action.run();
        } finally {
            previous.restore();
        }
    }
}
