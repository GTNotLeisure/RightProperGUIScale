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
        double intervals = (maximum - (double) minimum) / step;
        double nearest = Math.rint(intervals);
        double tolerance = 4D * (Math.ulp(minimum) + Math.ulp(maximum) + Math.abs(nearest) * Math.ulp(step)) / step;
        return Math.max(1, (int) (Math.abs(intervals - nearest) <= tolerance ? nearest : Math.ceil(intervals)));
    }

    public float fromTick(int tick) {
        int count = tickCount();
        if (tick >= count) return maximum;
        return (float) Math.min(maximum, minimum + Math.max(0, tick) * (double) step);
    }

    public int toTick(float scale) {
        float clamped = clamp(scale);
        int count = tickCount();
        int tick = Math.clamp(Math.round((clamped - minimum) / step), 0, count - 1);
        return maximum - clamped < Math.abs(fromTick(tick) - clamped) ? count : tick;
    }

    public int fractionDigits() {
        return Math.max(0, Math.max(decimalPlaces(maximum), Math.max(decimalPlaces(minimum), decimalPlaces(step))));
    }

    private static BigDecimal decimal(float value) {
        return new BigDecimal(Float.toString(value));
    }

    private static int decimalPlaces(float value) {
        return decimal(value).stripTrailingZeros()
            .scale();
    }

    public float effectiveScale(float requested, int width, int height, int minimumWidth, int minimumHeight) {
        float limit = Math.max(1F, Math.min(width / (float) minimumWidth, height / (float) minimumHeight));
        return Math.min(clamp(requested), limit);
    }
}
