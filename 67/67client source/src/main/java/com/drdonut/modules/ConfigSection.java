package com.drdonut.modules;

import com.google.gson.JsonObject;
import java.util.function.Consumer;
import java.util.function.Supplier;

public record ConfigSection(Supplier<JsonObject> saveSupplier, Consumer<JsonObject> loadConsumer) {

    public Supplier<JsonObject> save() {
        return this.saveSupplier;
    }

    public Consumer<JsonObject> load() {
        return this.loadConsumer;
    }
}
