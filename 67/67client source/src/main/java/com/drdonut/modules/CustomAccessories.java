package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class CustomAccessories extends Module {

    public final ColorSetting color = this.addSetting(new ColorSetting("Color", "Base tint for every accessory", -49508));

    public final BoolSetting rainbow = this.addSetting(new BoolSetting("Rainbow", "Cycle every accessory through the rainbow", false));

    public final NumberSetting glow = this.addSetting(new NumberSetting("Glow", "Soft outer-halo intensity", 70.0, 0.0, 100.0, 5.0, "%"));

    public final BoolSetting firstPerson = this.addSetting(new BoolSetting("First Person", "Also show your accessories in first-person view", false));

    public final BoolSetting cape = this.addSetting(new BoolSetting("Cape", "A flowing cloth cape down your back", true));

    public final ModeSetting capeStyle = this.addSetting(new ModeSetting("Cape Style", "Cape look", "67", "67", "Wave", "Grid", "Solid"));

    public final BoolSetting capePhysics = this.addSetting(new BoolSetting("Cape Physics", "Sway & billow with your movement", true));

    public final BoolSetting trail = this.addSetting(new BoolSetting("Trail", "A glowing trail left behind as you move", true));

    public final ModeSetting trailStyle = this.addSetting(new ModeSetting("Trail Style", "Trail look", "Ribbon", "Ribbon", "Sparkle", "Echo"));

    public final NumberSetting trailLength = this.addSetting(new NumberSetting("Trail Length", "How long the trail lingers", 1.2, 0.2, 4.0, 0.1, "s"));

    public final BoolSetting aura = this.addSetting(new BoolSetting("Aura", "An orbiting aura around your feet", false));

    public final ModeSetting auraStyle = this.addSetting(new ModeSetting("Aura Style", "Aura look", "Orbit", "Orbit", "Ring"));

    public final BoolSetting crown = this.addSetting(new BoolSetting("Crown", "A floating, spinning 67 above your head", false));

    private final Deque<TrailNode> trailNodes = new ArrayDeque<>();

    private static final int MAX_TRAIL;

    public CustomAccessories() {
        super("CustomAccessories", "Client-side cosmetics — cape, trail, aura & crown", Category.VISUALS);
        this.capeStyle.visibleWhen(this.cape::get);
        this.capePhysics.visibleWhen(this.cape::get);
        this.trailStyle.visibleWhen(this.trail::get);
        this.trailLength.visibleWhen(this.trail::get);
        this.auraStyle.visibleWhen(this.aura::get);
    }

    public Deque<TrailNode> trailNodes() {
        return this.trailNodes;
    }

    @Override
    public void onTick() {
        if (!this.trail.get()) {
            if (!this.trailNodes.isEmpty()) {
                this.trailNodes.clear();
            }
        } else {
            ClientPlayerEntity player = MinecraftClient.getInstance().player;
            if (player != null) {
                double x = player.getX();
                double y = player.getY() + player.getHeight() * 0.5;
                double z = player.getZ();
                this.trailNodes.addLast(new TrailNode(x, y, z, System.nanoTime()));
                long timestamp = System.nanoTime() - (long) (Math.max(0.2F, this.trailLength.getFloat()) * 1.4E9);
                while (!this.trailNodes.isEmpty() && this.trailNodes.peekFirst().createdAtNanos < timestamp) {
                    this.trailNodes.removeFirst();
                }
                while (this.trailNodes.size() > 256) {
                    this.trailNodes.removeFirst();
                }
            }
        }
    }

    @Override
    protected void onDisable() {
        this.clear();
    }

    public void clear() {
        this.trailNodes.clear();
    }

    public int currentRgb() {
        if (this.rainbow.get()) {
            float hue = (float) (System.currentTimeMillis() % 4000L) / 4000.0F * 360.0F;
            return ArgbColorMath.hsvToRgb(hue, 0.8F, 1.0F) & 16777215;
        } else {
            return this.color.get() & 16777215;
        }
    }

    public float glowStrength() {
        return this.glow.getFloat() / 100.0F;
    }

    static {
        MAX_TRAIL = 256;
    }
}
