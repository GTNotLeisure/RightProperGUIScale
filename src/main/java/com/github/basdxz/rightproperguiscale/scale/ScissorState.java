package com.github.basdxz.rightproperguiscale.scale;

import org.lwjgl.opengl.GL11;

public record ScissorState(boolean enabled, ScissorBox box) {

    public ScissorBox constrain(ScissorBox requested) {
        return enabled ? requested.intersect(box) : requested;
    }

    public void restore() {
        box.apply();
        if (enabled) {
            GL11.glEnable(GL11.GL_SCISSOR_TEST);
        } else {
            GL11.glDisable(GL11.GL_SCISSOR_TEST);
        }
    }
}
