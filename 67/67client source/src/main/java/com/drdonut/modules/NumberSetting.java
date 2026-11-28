package com.drdonut.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.DoubleFunction;

public class NumberSetting extends Setting<Double> {

    private final double min;

    private final double max;

    private final double step;

    private final String suffix;

    private DoubleFunction<String> labelFormatter;

    public NumberSetting(String name, String description, double defaultValue, double min, double max, double step) {
        this(name, description, defaultValue, min, max, step, "");
    }

    public NumberSetting(String name, String description, double defaultValue, double min, double max, double step, String suffix) {
        super(name, description, defaultValue);
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix;
    }

    public double getMin() {
        return this.min;
    }

    public double getMax() {
        return this.max;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public float getFloat() {
        return this.get().floatValue();
    }

    public int getInt() {
        return (int) Math.round(this.get());
    }

    public double getNormalized() {
        return (this.get() - this.min) / (this.max - this.min);
    }

    public void setNormalized(double normalized) {
        this.set(this.min + (this.max - this.min) * Math.clamp(normalized, 0.0, 1.0));
    }

    public void set(Double input) {
        double rounded = Math.round(input / this.step) * this.step;
        rounded = Math.round(rounded * 1000000.0) / 1000000.0;
        super.set(Math.clamp(rounded, this.min, this.max));
    }

    public NumberSetting withLabel(DoubleFunction<String> formatter) {
        this.labelFormatter = formatter;
        return this;
    }

    public String formatValue() {
        if (this.labelFormatter != null) {
            return this.labelFormatter.apply(this.get());
        }
        double current = this.get();
        String formatted;
        if (this.step >= 1.0 && current == Math.floor(current)) {
            formatted = Long.toString((long) current);
        } else {
            formatted = String.valueOf(Math.round(current * 100.0) / 100.0);
            if (formatted.endsWith(".0")) {
                formatted = formatted.substring(0, formatted.length() - 2);
            }
        }
        return formatted + this.suffix;
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            this.set(json.getAsDouble());
        }
    }
}
