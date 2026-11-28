package com.drdonut.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import org.lwjgl.glfw.GLFW;

public class KeybindSetting extends Setting<Integer> {

    public static final int UNBOUND;

    public KeybindSetting(String name, String description, int defaultKey) {
        super(name, description, defaultKey);
    }

    public boolean isBound() {
        return this.get() != -1;
    }

    public boolean matches(int keyCode) {
        return this.isBound() && this.get() == keyCode;
    }

    public String keyName() {
        int keyCode = this.get();
        if (keyCode == -1) {
            return "None";
        }
        if (keyCode >= 0 && keyCode <= 7) {
            return switch(keyCode) {
                case 0 ->
                    "LMB";
                case 1 ->
                    "RMB";
                case 2 ->
                    "MMB";
                default ->
                    "MB" + (keyCode + 1);
            };
        } else {
            String keyName = GLFW.glfwGetKeyName(keyCode, 0);
            if (keyName != null) {
                return keyName.toUpperCase();
            }
            return switch(keyCode) {
                case 32 ->
                    "SPACE";
                case 257 ->
                    "ENTER";
                case 258 ->
                    "TAB";
                case 259 ->
                    "BACK";
                case 260 ->
                    "INSERT";
                case 261 ->
                    "DELETE";
                case 262 ->
                    "RIGHT";
                case 263 ->
                    "LEFT";
                case 264 ->
                    "DOWN";
                case 265 ->
                    "UP";
                case 266 ->
                    "PGUP";
                case 267 ->
                    "PGDN";
                case 268 ->
                    "HOME";
                case 269 ->
                    "END";
                case 280 ->
                    "CAPS";
                case 340 ->
                    "LSHIFT";
                case 341 ->
                    "LCTRL";
                case 342 ->
                    "LALT";
                case 344 ->
                    "RSHIFT";
                case 345 ->
                    "RCTRL";
                case 346 ->
                    "RALT";
                default ->
                    keyCode >= 290 && keyCode <= 314 ? "F" + (keyCode - 290 + 1) : "KEY" + keyCode;
            };
        }
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            this.value = json.getAsInt();
        }
    }

    static {
        UNBOUND = -1;
    }
}
