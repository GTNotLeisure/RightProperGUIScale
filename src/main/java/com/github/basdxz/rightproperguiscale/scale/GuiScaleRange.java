package com.github.basdxz.rightproperguiscale.scale;

import java.math.BigDecimal;

public record GuiScaleRange(float minimum, float maximum, float step) {

    public GuiScaleRange {
        if (!Float.isFinite(minimum) || !Float.isFinite(maximum)
            || !Float.isFinite(step)
            || minimum <= 0
            || maximum <= minimum
            || step <= 0) {
            throw new IllegalArgumentException("GUI scale requires finite, positive, ordered bounds and step");
        }
    }

    public float clamp(float value) {
        if (!Float.isFinite(value)) {
            throw new IllegalArgumentException("GUI scale must be finite");
        }
        return Math.clamp(value, minimum, maximum);
    }

    public int tickCount() {
        return Math.max(1, (int) Math.ceil((maximum - minimum) / (double) step));
    }

    public float fromTick(int tick) {
        return (float) Math.min(maximum, minimum + Math.clamp(tick, 0, tickCount()) * (double) step);
    }

    public int toTick(float scale) {
        return Math.clamp(Math.round((clamp(scale) - minimum) / step), 0, tickCount());
    }

    public int fractionDigits() {
        return Math.max(0, Math.max(decimalPlaces(minimum), decimalPlaces(step)));
    }

    private static int decimalPlaces(float value) {
        return new BigDecimal(Float.toString(value)).stripTrailingZeros()
            .scale();
    }

    public float effectiveScale(float requested, int width, int height, int minimumWidth, int minimumHeight) {
        float limit = Math.max(1F, Math.min(width / (float) minimumWidth, height / (float) minimumHeight));
        return Math.min(clamp(requested), limit);
    }
}
