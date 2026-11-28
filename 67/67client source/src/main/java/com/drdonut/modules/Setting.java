package com.drdonut.modules;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public abstract class Setting<T> {

    private final String name;

    private final String description;

    protected T value;

    protected final T defaultValue;

    private BooleanSupplier visibilityCondition = () -> true;

    protected Setting(String name, String description, T initialValue) {
        this.name = name;
        this.description = description;
        this.value = initialValue;
        this.defaultValue = initialValue;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public T get() {
        return this.value;
    }

    public void set(T newValue) {
        this.value = newValue;
    }

    public void reset() {
        this.value = this.defaultValue;
    }

    public void visibleWhen(BooleanSupplier condition) {
        this.visibilityCondition = condition;
    }

    public boolean isVisible() {
        return this.visibilityCondition.getAsBoolean();
    }

    public abstract JsonElement toJson();

    public abstract void fromJson(JsonElement json);
}
