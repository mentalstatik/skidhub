package dev.celeste.gui.model;

import org.lwjgl.glfw.GLFW;

import java.util.List;

/** The Click GUI's auditable catalog of implemented, vanilla-flow modules. */
public final class GuiCatalog {
    private static final List<GuiModule> MODULES = List.of(
        // Sword (12)
        new GuiModule("Sword Aura", "Targets nearby players with sword attacks", CelestePage.SWORD, false,
            slider("Range", "Beyond 3 blocks only plays an early swing", 3.1, 2, 6, .1),
              mode("Mode", "Targeting behavior", "Locked", "Locked", "Flick"),
            slider("FOV", "Maximum attack field of view", 60, 10, 180, 5),
            toggle("Only criticals", "Wait for a vanilla critical-hit window", false), bind()),
        new GuiModule("Auto Sword", "Selects the best sword for scheduled attacks", CelestePage.SWORD, false,
            toggle("Prefer axe", "Use an axe while a shield is raised", true),
            slider("Swap delay", "Ticks between weapon policy changes", 1, 0, 10, 1), silentSwap()),
        new GuiModule("Shield Break", "Atomically uses an axe against raised shields", CelestePage.SWORD, false,
            silentSwap()),
        new GuiModule("Trigger", "Attacks when the crosshair has a valid target", CelestePage.SWORD, false,
            slider("Cooldown", "Minimum vanilla attack strength", .9, .1, 1, .05)),
        new GuiModule("TBOT", "Automatically attacks when crosshair has a valid target", CelestePage.SWORD, false,
            bind(),
            slider("Range", "Maximum target distance", 4.5, 0.5, 12, 0.1),
            slider("FOV", "Maximum field of view", 60.0, 1.0, 180.0, 1.0),
            slider("Cooldown", "Minimum attack cooldown", 0.1, 0.0, 2.0, 0.05),
            toggle("Ignore Friendlies", "Do not attack friends", true),
            toggle("Ignore Invisible", "Do not attack invisible players", true),
            toggle("Ignore Creatives", "Do not attack creative players", true),
            toggle("Ignore Spectators", "Do not attack spectator players", true),
            toggle("Random Delay", "Enable random delay variation", false),
            slider("Delay Variance", "Maximum delay variance in seconds", 0.05, 0.0, 0.5, 0.01),
            toggle("Auto Swing", "Automatically swing after attack", true),
            toggle("Silent Swap", "Silently swap weapons when needed", true)),
        new GuiModule("Aim Assist", "Smoothly guides silent aim toward valid targets", CelestePage.SWORD, false,
            slider("Range", "Maximum target distance", 4.5, 2, 6, .1),
            slider("FOV", "Maximum aim field of view", 90, 10, 180, 5),
            slider("Speed", "Maximum turn per tick", 18, 1, 90, 1),
            toggle("Weapons only", "Require a combat weapon", true),
            toggle("Stop on target", "Stop adjusting over the target hitbox", true)),
        new GuiModule("W Tap", "Briefly resets forward input after a hit", CelestePage.SWORD, false,
            slider("Duration ticks", "Forward release duration", 1, 1, 4, 1),
            toggle("Ground only", "Only reset while grounded", true)),
        new GuiModule("S Tap", "Briefly adds backward input after a hit", CelestePage.SWORD, false,
            slider("Duration ticks", "Backward tap duration", 1, 1, 4, 1),
            toggle("Ground only", "Only tap while grounded", true)),
        new GuiModule("Jump Reset", "Schedules one vanilla jump after knockback", CelestePage.SWORD, false,
            slider("Chance", "Chance to perform a reset", 100, 0, 100, 1),
            slider("Delay ticks", "Ticks before the jump", 0, 0, 3, 1)),
        new GuiModule("Anti Miss", "Suppresses empty attack clicks", CelestePage.SWORD, false,
            toggle("Protect blocks", "Do not suppress mining clicks", true)),
        new GuiModule("Breach Swap", "Uses a Breach mace for valid attacks", CelestePage.SWORD, false,
            toggle("Ground only", "Swap only while grounded", true),
            toggle("Sword only", "Require a sword in the visible hand", true), silentSwap()),
        new GuiModule("Totem Hit", "Uses a sword for one attack while a totem is held", CelestePage.SWORD, false,
            slider("Range", "Maximum target distance", 3.25, 2, 4.5, .05), silentSwap()),
        new GuiModule("Lunge Swap", "Jabs with a Lunge weapon while Action is held", CelestePage.SWORD, false,
            slider("Range", "Maximum jab distance", 3.35, 2, 4.5, .05),
            toggle("Ground only", "Require a grounded jab", false),
            slider("Swap back delay", "Ticks before a visible swap restores", 1, 1, 20, 1),
            slider("Cooldown", "Ticks after each jab", 0, 0, 40, 1),
            actionKey(GLFW.GLFW_KEY_G), silentSwap()),

        // Mace / survival combat (12)
        new GuiModule("Mace Aura", "Chooses mace hits during valid attack windows", CelestePage.MACE, false,
            slider("Range", "Beyond 3 blocks only plays an early swing", 3, 2, 6, .1),
            slider("FOV", "Maximum silent aim field of view", 60, 10, 180, 5),
            mode("Mode", "When to perform silent aim", "Mace only", "Mace only", "Weapon only", "All items"),
            mode("Target", "Target selection order", "Distance", "Distance", "Health", "Angle"),
            toggle("Fall check", "Require a valid smash-attack fall", true),
            toggle("Auto stun slam", "Wait for smash window in weapon mode", false)),
        new GuiModule("Wind Charge", "Uses wind charges once per physical use press", CelestePage.MACE, false,
            silentSwap(),
            slider("Delay", "Ticks between charge actions", 2, 0, 10, 1)),
        new GuiModule("Mace Swap", "Atomically uses a mace for valid aura hits", CelestePage.MACE, false,
            silentSwap()),
        new GuiModule("Smash Guide", "Shows the live vanilla mace-smash estimate", CelestePage.MACE, false,
            toggle("Show height", "Include fall distance in the HUD", true)),
        new GuiModule("Auto Pot", "Throws a useful splash potion at low health", CelestePage.MACE, false,
            slider("Health", "Health threshold", 10, 2, 20, .5),
            slider("Delay", "Ticks between attempts", 10, 1, 40, 1), silentSwap()),
        new GuiModule("Throw Pot", "Throws configured potions on an action key", CelestePage.MACE, false,
            slider("Health", "Optional maximum health", 20, 2, 20, .5),
            slider("Count", "Maximum potions per action", 1, 1, 3, 1),
            slider("Delay", "Ticks between throws", 4, 1, 20, 1),
            actionKey(GLFW.GLFW_KEY_UNKNOWN), silentSwap()),
        new GuiModule("Auto Totem", "Moves a totem to the offhand through vanilla slots", CelestePage.MACE, false,
            slider("Delay", "Ticks between inventory actions", 3, 1, 20, 1),
            toggle("Replace offhand", "Allow replacing the current offhand", false)),
        new GuiModule("Auto Extinguish", "Places water when burning", CelestePage.MACE, false,
            slider("Delay", "Ticks between bucket actions", 2, 0, 20, 1),
            toggle("Pick up", "Collect placed water afterward", true), silentSwap()),
        new GuiModule("Auto Double Hand", "Moves a totem to main hand in danger", CelestePage.MACE, false,
            slider("Health", "Health threshold", 8, 1, 20, .5),
            toggle("Falling", "Also respond to dangerous falls", true),
            slider("Fall distance", "Dangerous fall threshold", 8, 3, 30, 1)),
        new GuiModule("Elytra Swap", "Equips or removes an elytra through vanilla inventory clicks", CelestePage.MACE, false,
            silentSwap()),
        new GuiModule("ReBuff Notifier", "Warns before important effects expire", CelestePage.MACE, false,
            toggle("Sound", "Play an alert sound", true),
            toggle("Action bar", "Show the warning above the hotbar", true)),
        new GuiModule("Hover Totem", "Moves a hovered totem with a guarded click", CelestePage.MACE, false,
            slider("Delay", "Ticks the cursor must remain stable", 3, 1, 20, 1),
            toggle("Replace offhand", "Allow replacing the current offhand", false)),

        // Crystal / placement and inventory utilities (11)
        new GuiModule("Auto Crystal", "Crosshair crystal place and break helper", CelestePage.CRYSTAL, false,
            slider("Place range", "User cap within vanilla block reach", 4.5, 2, 4.5, .1),
            slider("Break range", "User cap within held-item attack reach", 3, 2, 3, .1),
            slider("Min damage", "Required predicted target damage", 6, 0, 20, .5),
            slider("Place delay", "Ticks between placements", 2, 0, 20, 1),
            slider("Break delay", "Ticks between breaks", 2, 0, 20, 1),
            toggle("Damage tick", "Pause while the target is still hurt", true),
            toggle("Stop on kill", "Stop the current sequence when its target dies", true),
            toggle("Auto obsidian", "Place one safe base before a crystal", false),
            toggle("Anti suicide", "Reject lethal self-damage", true), silentSwap()),
        new GuiModule("Surround", "Places defensive blocks around your feet", CelestePage.CRYSTAL, false,
            mode("Blocks", "Preferred hotbar block", "Obsidian", "Obsidian", "Ender Chest"),
            slider("Range", "Maximum support-face reach", 4.5, 2, 4.5, .1),
            slider("Delay", "Ticks between placements", 2, 1, 10, 1), silentSwap()),
        new GuiModule("Anchor", "Crosshair respawn-anchor combat helper", CelestePage.CRYSTAL, false,
            slider("Enemy range", "Maximum target distance", 5, 2, 8, .5),
            toggle("Safe health", "Pause at unsafe health", true), silentSwap()),
        new GuiModule("Damage Render", "Displays passive crosshair crystal estimates", CelestePage.CRYSTAL, false,
            mode("Style", "Damage-label presentation", "Compact", "Compact", "Detailed")),
        new GuiModule("Key Crystal", "Runs one safe crystal sequence on a key", CelestePage.CRYSTAL, false,
            actionKey(GLFW.GLFW_KEY_C), slider("Delay", "Ticks between stages", 2, 0, 10, 1),
            toggle("Anti suicide", "Reject lethal self-damage", true), silentSwap()),
        new GuiModule("Key Anchor", "Runs one anchor sequence on a key", CelestePage.CRYSTAL, false,
            actionKey(GLFW.GLFW_KEY_V), slider("Delay", "Ticks between stages", 2, 0, 10, 1),
            toggle("Anti suicide", "Reject unsafe actions", true), silentSwap()),
        new GuiModule("Auto Web", "Places cobwebs on an action key", CelestePage.CRYSTAL, false,
            actionKey(GLFW.GLFW_KEY_B), slider("Count", "Maximum placements", 1, 1, 3, 1),
            slider("Delay", "Ticks between placements", 2, 1, 10, 1), silentSwap()),
        new GuiModule("Auto Drain", "Collects nearby source water with a bucket", CelestePage.CRYSTAL, false,
            slider("Delay", "Ticks between collection attempts", 4, 1, 20, 1), silentSwap()),
        new GuiModule("Auto Refill", "Refills hotbar stacks through vanilla inventory clicks", CelestePage.CRYSTAL, false,
            slider("Delay", "Ticks between clicks", 3, 1, 20, 1),
            mode("Mode", "Items eligible for refill", "Combat", "Potions", "Combat")),
        new GuiModule("Fast Place", "Repeats one vanilla use click while use is held", CelestePage.CRYSTAL, false,
            slider("Delay", "Ticks between repeated use clicks", 1, 0, 4, 1),
            toggle("Blocks only", "Only repeat while holding a block item", true)),
        new GuiModule("Fast EXP", "Repeats vanilla use clicks while holding experience bottles", CelestePage.CRYSTAL, false,
            slider("Delay", "Ticks between repeated use clicks", 0, 0, 4, 1)),
        // Movement / player helpers (11)
        new GuiModule("Sprint", "Keeps vanilla forward sprint input active", CelestePage.MOVEMENT, false),
        new GuiModule("Safe Walk", "Uses vanilla sneak input before a ledge", CelestePage.MOVEMENT, false,
            slider("Look ahead", "Distance beyond the leading foot", .15, .05, .4, .05),
            toggle("Require blocks", "Only protect while holding a block", false)),
        new GuiModule("Elytra", "Applies a silent elytra travel pitch", CelestePage.MOVEMENT, false,
            slider("Pitch", "Preferred travel pitch", -2, -45, 45, 1)),
        new GuiModule("Auto Head Hitter", "Jumps under a low solid ceiling", CelestePage.MOVEMENT, false,
            slider("Delay", "Ticks between jumps", 5, 0, 20, 1)),
        new GuiModule("Auto Firework", "Uses a firework on use-key press while gliding", CelestePage.MOVEMENT, false,
            slider("Delay", "Ticks between rockets", 4, 2, 20, 1), silentSwap()),
        new GuiModule("Auto Tool", "Selects the fastest durable hotbar tool", CelestePage.MOVEMENT, false,
            slider("Min durability", "Minimum remaining durability", 10, 0, 100, 1),
            slider("Restore delay", "Visible-swap restore delay in ticks", 1, 0, 10, 1), silentSwap()),
        new GuiModule("Keep Sprint", "Preserves sprint momentum after attacks", CelestePage.MOVEMENT, false),
        new GuiModule("Auto MLG", "Places water before a dangerous landing", CelestePage.MOVEMENT, false,
            slider("Fall distance", "Minimum fall distance", 6, 3, 30, 1),
            toggle("Ignore windcharge", "Skip when windcharge blocks fall damage", true),
            toggle("Pick up", "Collect placed water afterward", true), silentSwap()),
        new GuiModule("Web Breaker", "Uses water to escape a cobweb", CelestePage.MOVEMENT, false,
            toggle("Pick up", "Collect placed water afterward", true), silentSwap()),
        new GuiModule("Cover Up", "Places two cobwebs around your position", CelestePage.MOVEMENT, false,
            slider("Delay", "Ticks between placements", 2, 1, 10, 1), silentSwap()),
        new GuiModule("Trap Save", "Warns about nearby redstone trap blocks", CelestePage.MOVEMENT, false,
            slider("Range", "Warning scan radius", 5, 2, 8, 1)),

        // Visuals (10)
        new GuiModule("Entity ESP", "Draws real player bounding boxes", CelestePage.VISUALS, false,
            slider("Range", "Maximum player render distance", 64, 8, 128, 4),
            slider("Opacity", "Box and line opacity", .75, .1, 1, .05)),
        new GuiModule("Hole ESP", "Shows bedrock and obsidian combat holes", CelestePage.VISUALS, false,
            slider("Range", "Incremental scan radius", 8, 4, 16, 1),
            toggle("Obsidian", "Render obsidian holes", true), toggle("Bedrock", "Render bedrock holes", true)),
        new GuiModule("Fullbright", "Non-mutating brightness presentation", CelestePage.VISUALS, false,
            mode("Mode", "Brightness technique", "Gamma", "Gamma", "Night Vision")),
        new GuiModule("Trajectories", "Predicts held projectile paths", CelestePage.VISUALS, false,
            toggle("Pearls", "Predict thrown pearls", true), toggle("Bows", "Predict bow shots", true),
            toggle("Landing", "Mark the predicted landing", true), slider("Steps", "Simulation budget", 80, 40, 160, 10)),
        new GuiModule("Ore ESP", "Incrementally highlights nearby ores", CelestePage.VISUALS, false,
            slider("Range", "Incremental scan radius", 16, 4, 32, 1),
            toggle("Diamond", "Show diamond ore", true), toggle("Emerald", "Show emerald ore", true),
            toggle("Gold", "Show gold ore", true), toggle("Iron", "Show iron ore", true),
            toggle("Ancient Debris", "Show ancient debris", true), toggle("Copper", "Show copper ore", true),
            toggle("Redstone", "Show redstone ore", true), toggle("Lapis", "Show lapis ore", true),
            toggle("Coal", "Show coal ore", true), toggle("Nether Gold", "Show nether gold ore", false),
            toggle("Quartz", "Show nether quartz ore", false)),
        new GuiModule("Arrow ESP", "Points toward nearby players", CelestePage.VISUALS, false,
            slider("Range", "Maximum render distance", 64, 16, 128, 4),
            slider("Opacity", "Indicator opacity", .8, .1, 1, .05),
            mode("Arrow Style", "Arrow style", "Default", "Default", "Arrow 2", "Arrow 3"),
            slider("Red", "Red color value", 255, 0, 255, 1),
            slider("Green", "Green color value", 79, 0, 255, 1),
            slider("Blue", "Blue color value", 163, 0, 255, 1)),
        new GuiModule("Item ESP", "Highlights dropped item entities", CelestePage.VISUALS, false,
            slider("Range", "Maximum render distance", 64, 8, 128, 4),
            slider("Opacity", "Box opacity", .75, .1, 1, .05)),
        new GuiModule("Target ESP", "Highlights your current combat target", CelestePage.VISUALS, false,
            slider("Range", "Maximum target distance", 64, 8, 128, 4),
            slider("Opacity", "Highlight opacity", .8, .1, 1, .05)),
        new GuiModule("Swing Speed", "Adjusts first-person swing presentation", CelestePage.VISUALS, false,
            slider("Speed", "Visible swing duration", 6, 1, 20, 1)),
        new GuiModule("See Rotations", "Shows server rotations in third-person view and disables aim quantization", CelestePage.VISUALS, false),
        new GuiModule("FPS Counter", "Toggles the FPS counter HUD widget", CelestePage.VISUALS, false),
        new GuiModule("Watermark", "Displays the Celeste watermark", CelestePage.VISUALS, false),
        new GuiModule("Array List", "Shows a list of nearby players", CelestePage.VISUALS, false)
        );
    private GuiCatalog() { }
    public static List<GuiModule> modules() { return MODULES; }

    private static GuiSetting.Toggle toggle(String label, String description, boolean value) {
        return new GuiSetting.Toggle(label, description, value);
    }
    private static GuiSetting.Toggle silentSwap() {
        return toggle("Silent swap", "On: server only. Off: visible vanilla swap", true);
    }
    private static GuiSetting.Slider slider(String label, String description, double value, double min, double max, double step) {
        return new GuiSetting.Slider(label, description, value, min, max, step);
    }
    private static GuiSetting.Mode mode(String label, String description, String selected, String... values) {
        return new GuiSetting.Mode(label, description, List.of(values), selected);
    }
    private static GuiSetting.Keybind bind() {
        return new GuiSetting.Keybind("Bind", "Toggle this module", GLFW.GLFW_KEY_UNKNOWN);
    }
    private static GuiSetting.Keybind actionKey(int key) {
        return new GuiSetting.Keybind("Action", "Perform this module's action", key);
    }
    private static GuiSetting[] actionKey(int key, GuiSetting... rest) {
        GuiSetting[] settings = new GuiSetting[rest.length + 1];
        settings[0] = actionKey(key);
        System.arraycopy(rest, 0, settings, 1, rest.length);
        return settings;
    }
}


