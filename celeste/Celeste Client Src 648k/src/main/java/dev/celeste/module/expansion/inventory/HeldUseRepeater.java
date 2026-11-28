package dev.celeste.module.expansion.inventory;

import dev.celeste.action.ActionScheduler;
import dev.celeste.action.GameplayFoundation;
import dev.celeste.mixin.expansion.inventory.MinecraftClientUseInvoker;
import dev.celeste.mixin.module.KeyBindingAccessor;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.rotation.MoveFixMode;
import dev.celeste.rotation.Rotation;
import dev.celeste.rotation.RotationManager;
import dev.celeste.rotation.RotationTask;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;

/**
 * Replaces vanilla's held-use repeat with at most one invocation of the same
 * private {@code MinecraftClient#doItemUse} path per eligible client tick.
 */
abstract class HeldUseRepeater implements ModuleFeature {
    private static final UseInputLease USE_INPUT = new UseInputLease();

    private long lastInvocationTick = Long.MIN_VALUE / 2L;

    protected abstract int priority();

    protected abstract boolean eligible(ModuleContext context);

    protected abstract int delayTicks(ModuleContext context);

    @Override
    public final void onEnable(ModuleContext context) {
        lastInvocationTick = Long.MIN_VALUE / 2L;
    }

    @Override
    public final void onStartTick(ModuleContext context) {
        MinecraftClient client = context.client();
        if (!canOwnUse(context)) {
            USE_INPUT.release(this, client);
            RotationManager.getInstance().release(this);
            return;
        }

        long tick = ActionScheduler.getInstance().tickNumber();

        // Claim the physical hold before rotations resolve and before the
        // scheduler checks for a competing vanilla input. Draining this queue
        // prevents handleInputEvents from issuing a second click later this tick.
        if (!USE_INPUT.acquire(this, priority(), tick, client)) {
            ActionScheduler.getInstance().cancel(this);
            RotationManager.getInstance().release(this);
            return;
        }

        int delay = Math.max(0, Math.min(4, delayTicks(context)));
        int interval = Math.max(1, delay);
        if (tick - lastInvocationTick < interval) {
            return;
        }

        RotationManager.getInstance().submit(RotationTask.builder(this,
                new Rotation(client.player.getYaw(), client.player.getPitch()))
            .priority(priority())
            .lifetimeTicks(1)
            .smoothing(180.0F, 180.0F)
            .sensitivityQuantized(false)
            .moveFix(MoveFixMode.STRICT)
            .build());

        ActionScheduler.getInstance().submit(this, priority(),
            actionClient -> invokeOneVanillaUse(context, actionClient, interval));
    }

    @Override
    public final void onDisable(ModuleContext context) {
        release(context.client());
    }

    @Override
    public final void onWorldChanged(ModuleContext context) {
        release(context.client());
        lastInvocationTick = Long.MIN_VALUE / 2L;
    }

    private void invokeOneVanillaUse(ModuleContext context, MinecraftClient client, int interval) {
        long tick = ActionScheduler.getInstance().tickNumber();
        if (!context.module().enabled()
            || tick - lastInvocationTick < interval
            || !canOwnUse(context)
            || !USE_INPUT.owns(this)
            || !RotationManager.getInstance().isOwnedBy(this)) {
            return;
        }

        // One call is one normal client click: block/entity interaction,
        // interactItem fallback, swing/equip reset, and the ordinary cooldown.
        ((MinecraftClientUseInvoker) (Object) client).celeste$invokeDoItemUse();
        lastInvocationTick = tick;
    }

    private boolean canOwnUse(ModuleContext context) {
        MinecraftClient client = context.client();
        return client.player != null
            && client.world != null
            && client.interactionManager != null
            && client.currentScreen == null
            && client.isWindowFocused()
            && client.player.isAlive()
            && !client.player.hasVehicle()
            && !client.player.isSpectator()
            && !client.player.isUsingItem()
            && !client.interactionManager.isBreakingBlock()
            && UseInputLease.physicalDown(client)
            && eligible(context);
    }

    private void release(MinecraftClient client) {
        USE_INPUT.release(this, client);
        GameplayFoundation.releaseOwner(this);
    }

    /** Exclusive because Fast Place and Fast EXP may both qualify for one hold. */
    private static final class UseInputLease {
        private Object owner;
        private int ownerPriority;
        private long leaseTick = Long.MIN_VALUE;

        boolean acquire(Object candidate, int priority, long tick, MinecraftClient client) {
            if (leaseTick != tick) {
                Object previous = owner;
                owner = candidate;
                ownerPriority = priority;
                leaseTick = tick;
                if (previous != null && previous != candidate) {
                    preempt(previous);
                }
            } else if (owner != candidate) {
                if (owner != null && !beats(candidate, priority, owner, ownerPriority)) {
                    return false;
                }
                Object previous = owner;
                owner = candidate;
                ownerPriority = priority;
                if (previous != null) {
                    preempt(previous);
                }
            }

            KeyBinding use = client.options.useKey;
            use.setPressed(false);
            while (use.wasPressed()) {
                // The scheduler represents this physical click exactly once.
            }
            return true;
        }

        void release(Object releasingOwner, MinecraftClient client) {
            if (owner != releasingOwner) {
                return;
            }
            owner = null;
            ownerPriority = Integer.MIN_VALUE;
            if (client == null || client.options == null) {
                return;
            }
            client.options.useKey.setPressed(physicalDown(client));
        }

        boolean owns(Object candidate) {
            return owner == candidate;
        }

        private static boolean beats(Object candidate, int candidatePriority,
                                     Object current, int currentPriority) {
            if (candidatePriority != currentPriority) {
                return candidatePriority > currentPriority;
            }
            return stableId(candidate).compareTo(stableId(current)) < 0;
        }

        private static String stableId(Object candidate) {
            return candidate instanceof ModuleFeature feature
                ? feature.name()
                : candidate.getClass().getName();
        }

        private static void preempt(Object previous) {
            ActionScheduler.getInstance().cancel(previous);
            RotationManager.getInstance().release(previous);
        }

        static boolean physicalDown(MinecraftClient client) {
            if (client == null || client.options == null) {
                return false;
            }
            KeyBinding binding = client.options.useKey;
            Window window = client.getWindow();
            if (window == null) {
                return false;
            }
            InputUtil.Key key = ((KeyBindingAccessor) (Object) binding).celeste$getBoundKey();
            if (key.getCode() < 0) {
                return false;
            }
            if (key.getCategory() == InputUtil.Type.MOUSE) {
                return GLFW.glfwGetMouseButton(window.getHandle(), key.getCode()) == GLFW.GLFW_PRESS;
            }
            if (key.getCategory() == InputUtil.Type.KEYSYM) {
                return InputUtil.isKeyPressed(window, key.getCode());
            }
            return false;
        }
    }
}
