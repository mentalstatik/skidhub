package com.zenya.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * Main-thread virtual input for combat modules. It drives Minecraft's normal
 * key bindings instead of constructing or sending gameplay packets directly.
 */
public final class PvpInputManager {
    public enum MouseButton {
        ATTACK(GLFW.GLFW_MOUSE_BUTTON_LEFT),
        USE(GLFW.GLFW_MOUSE_BUTTON_RIGHT);

        private final int glfwButton;

        MouseButton(int glfwButton) {
            this.glfwButton = glfwButton;
        }
    }

    private static final Map<String, Lease> leases = new HashMap<>();
    private static final Map<String, Lease> suppressions = new HashMap<>();
    private static long tick;

    private PvpInputManager() {
    }

    public static void tick(MinecraftClient client) {
        tick++;
        // A tap created during END_CLIENT_TICK must remain pressed throughout the
        // following gameplay tick. It expires on the next start after that.
        java.util.Set<KeyBinding> expiredBindings = new java.util.HashSet<>();
        leases.entrySet().removeIf(entry -> {
            boolean expired = entry.getValue().expiresAt < tick;
            if (expired) expiredBindings.add(entry.getValue().binding);
            return expired;
        });
        suppressions.entrySet().removeIf(entry -> entry.getValue().expiresAt <= tick);
        if (client == null || client.options == null) return;
        refresh(client.options.attackKey, MouseButton.ATTACK);
        refresh(client.options.useKey, MouseButton.USE);
        for (KeyBinding hotbarKey : client.options.hotbarKeys) refresh(hotbarKey, null);
        refresh(client.options.forwardKey, null);
        refresh(client.options.backKey, null);
        refresh(client.options.leftKey, null);
        refresh(client.options.rightKey, null);
        refresh(client.options.sprintKey, null);
        refresh(client.options.sneakKey, null);
        refresh(client.options.jumpKey, null);
        // Generic leases such as the inventory key must also be released.
        for (KeyBinding binding : expiredBindings) refresh(binding, null);
        if (!com.zenya.module.modules.donut.SpawnerProtect.isOperating()) {
            com.zenya.module.modules.combat.AutoCrystal.prepareFastInputTick();
            com.zenya.module.modules.combat.AnchorMacro.prepareFastInputTick();
        }
    }

    public static void tapMouse(String owner, MouseButton button) {
        tapMouse(owner, button, 1);
    }

    public static void tapMouse(String owner, MouseButton button, int ticks) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!canUse(client) || button == null) return;
        KeyBinding binding = button == MouseButton.ATTACK ? client.options.attackKey : client.options.useKey;
        lease(owner, binding, Math.max(1, ticks), true);
    }

    /** Queues multiple normal mouse-binding presses for the next gameplay tick. */
    public static void tapMouseClicks(String owner, MouseButton button, int clicks) {
        for (int i = 0; i < Math.max(1, clicks); i++) {
            tapMouse(owner, button, 1);
        }
    }

    public static void holdMouse(String owner, MouseButton button) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!canUse(client) || button == null) return;
        lease(owner, button == MouseButton.ATTACK ? client.options.attackKey : client.options.useKey, Integer.MAX_VALUE, false);
    }

    public static void tapKey(String owner, KeyBinding binding, int ticks) {
        if (binding != null) lease(owner, binding, Math.max(1, ticks), true);
    }

    public static void holdKey(String owner, KeyBinding binding) {
        if (binding != null) lease(owner, binding, Integer.MAX_VALUE, false);
    }

    /** Temporarily releases a key binding, even when the physical key is held. */
    public static void suppressKey(String owner, KeyBinding binding, int ticks) {
        if (owner == null || owner.isBlank() || binding == null) return;
        long expiry = tick + Math.max(1, ticks);
        suppressions.put(leaseKey(owner, binding), new Lease(binding, expiry));
        binding.setPressed(false);
    }

    public static void tapHotbarSlot(String owner, int slot) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!canUse(client) || slot < 0 || slot >= client.options.hotbarKeys.length) return;
        tapKey(owner, client.options.hotbarKeys[slot], 1);
        // Vanilla handles number keys in its keyboard event path rather than by
        // polling KeyBinding.wasPressed(), so mirror that resulting selection.
        client.player.getInventory().setSelectedSlot(slot);
    }

    /** Queues a number-key event without mutating the selected slot directly. */
    public static void tapHotbarSlotEvent(String owner, int slot) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!canUse(client) || slot < 0 || slot >= client.options.hotbarKeys.length) return;
        tapKey(owner, client.options.hotbarKeys[slot], 1);
    }

    public static void release(String owner) {
        if (owner == null) return;
        String prefix = owner + '#';
        Iterator<String> keys = leases.keySet().iterator();
        while (keys.hasNext()) {
            if (keys.next().startsWith(prefix)) keys.remove();
        }
        keys = suppressions.keySet().iterator();
        while (keys.hasNext()) {
            if (keys.next().startsWith(prefix)) keys.remove();
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && client.options != null) {
            // Re-evaluate bindings without advancing the global input clock.
            // Advancing here could expire another combat module's one-tick
            // click before vanilla consumed it.
            refresh(client.options.attackKey, MouseButton.ATTACK);
            refresh(client.options.useKey, MouseButton.USE);
            for (KeyBinding hotbarKey : client.options.hotbarKeys) refresh(hotbarKey, null);
            refresh(client.options.forwardKey, null);
            refresh(client.options.backKey, null);
        refresh(client.options.leftKey, null);
        refresh(client.options.rightKey, null);
            refresh(client.options.sprintKey, null);
            refresh(client.options.sneakKey, null);
            refresh(client.options.jumpKey, null);
        }
    }

    /** Releases every virtual input whose owner starts with the supplied
     * prefix. Builder state changes use this to prevent an old walking or jump
     * lease from leaking into bridge, pillar, water or correction work. */
    public static void releasePrefix(String ownerPrefix) {
        if (ownerPrefix == null || ownerPrefix.isBlank()) return;
        java.util.Set<String> owners = new java.util.HashSet<>();
        for (String key : leases.keySet()) {
            int split=key.indexOf('#');
            String owner=split<0?key:key.substring(0,split);
            if(owner.startsWith(ownerPrefix))owners.add(owner);
        }
        for (String key : suppressions.keySet()) {
            int split=key.indexOf('#');
            String owner=split<0?key:key.substring(0,split);
            if(owner.startsWith(ownerPrefix))owners.add(owner);
        }
        owners.forEach(PvpInputManager::release);
    }

    /** Diagnostic owner list for the builder trace. */
    public static String owners(KeyBinding binding) {
        if(binding==null)return "[]";
        java.util.List<String> owners=new java.util.ArrayList<>();
        for(var entry:leases.entrySet())if(entry.getValue().binding==binding){
            int split=entry.getKey().indexOf('#');
            owners.add(split<0?entry.getKey():entry.getKey().substring(0,split));
        }
        return owners.toString();
    }

    /** Emergency input ownership without changing other modules' saved enabled settings. */
    public static void releaseOthers(String owner) {
        java.util.Set<String> others = new java.util.HashSet<>();
        for (String key : leases.keySet()) {
            String existing = key.substring(0, key.indexOf('#'));
            if (!existing.equals(owner)) others.add(existing);
        }
        for (String key : suppressions.keySet()) {
            String existing = key.substring(0, key.indexOf('#'));
            if (!existing.equals(owner)) others.add(existing);
        }
        for (String existing : others) release(existing);
    }

    public static boolean isMouseDown(MouseButton button) {
        MinecraftClient client = MinecraftClient.getInstance();
        return client != null && client.getWindow() != null && button != null
                && GLFW.glfwGetMouseButton(client.getWindow().getHandle(), button.glfwButton) == GLFW.GLFW_PRESS;
    }

    /** Returns physical or virtual state, useful for modules reacting to a normal attack press. */
    public static boolean isMouseActive(MouseButton button) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (button == null || client == null || client.options == null) return false;
        KeyBinding binding = button == MouseButton.ATTACK ? client.options.attackKey : client.options.useKey;
        return isMouseDown(button) || isHeld(binding);
    }

    public static boolean isKeyDown(int glfwKey) {
        MinecraftClient client = MinecraftClient.getInstance();
        return client != null && client.getWindow() != null
                && GLFW.glfwGetKey(client.getWindow().getHandle(), glfwKey) == GLFW.GLFW_PRESS;
    }

    private static void lease(String owner, KeyBinding binding, int duration, boolean click) {
        if (owner == null || owner.isBlank() || binding == null) return;
        String key = leaseKey(owner, binding);
        // A delayed virtual press from an owner must override that owner's
        // physical-input suppression for this binding.
        suppressions.remove(key);
        boolean inactive = !isHeld(binding);
        long expiry = duration == Integer.MAX_VALUE ? Long.MAX_VALUE : tick + duration;
        leases.merge(key, new Lease(binding, expiry), (oldLease, newLease) ->
                new Lease(binding, Math.max(oldLease.expiresAt, newLease.expiresAt)));
        // Set the binding itself so re-bound controls (for example sneak on
        // Right Shift) receive the virtual input too.
        binding.setPressed(true);
        InputUtil.Key bound = ((com.zenya.mixin.KeyBindingAccessor) binding).frost$getBoundKey();
        if (click || inactive) KeyBinding.onKeyPressed(bound);
    }

    private static void refresh(KeyBinding binding, MouseButton mouseButton) {
        if (binding == null) return;
        if (isSuppressed(binding)) {
            binding.setPressed(false);
            return;
        }
        if (isHeld(binding)) {
            binding.setPressed(true);
            return;
        }
        if (!isPhysicalDown(binding, mouseButton)) binding.setPressed(false);
    }

    private static boolean isHeld(KeyBinding binding) {
        for (Lease lease : leases.values()) {
            if (lease.binding == binding && lease.expiresAt >= tick) return true;
        }
        return false;
    }

    /** True only for an active synthetic lease. KeyboardInput uses this after
     * vanilla rebuilds PlayerInput so background/unfocused automation still
     * travels through the normal movement object instead of losing the key. */
    public static boolean isVirtuallyHeld(KeyBinding binding) {
        return binding != null && isHeld(binding) && !isSuppressed(binding);
    }

    private static boolean isSuppressed(KeyBinding binding) {
        for (Lease lease : suppressions.values()) {
            if (lease.binding == binding && lease.expiresAt >= tick) return true;
        }
        return false;
    }

    private static boolean isPhysicalDown(KeyBinding binding, MouseButton mouseButton) {
        if (mouseButton != null) return isMouseDown(mouseButton);
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.getWindow() == null) return false;
        // Read the active binding, not the factory default. This is important
        // for players who move sneak to another key (for example U).
        InputUtil.Key key = ((com.zenya.mixin.KeyBindingAccessor) binding).frost$getBoundKey();
        return key.getCategory() == InputUtil.Type.KEYSYM
                && GLFW.glfwGetKey(client.getWindow().getHandle(), key.getCode()) == GLFW.GLFW_PRESS;
    }

    private static boolean canUse(MinecraftClient client) {
        return client != null && client.player != null && client.options != null && client.currentScreen == null;
    }

    private static String leaseKey(String owner, KeyBinding binding) {
        return owner + '#' + System.identityHashCode(binding);
    }

    private record Lease(KeyBinding binding, long expiresAt) {
    }
}
