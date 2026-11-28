package com.drdonut.modules;

import com.drdonut.license.ProtectedContent;
import com.drdonut.module.AimAssistCompute;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AimAssist extends Module {

    private static final Logger logger;

    public final NumberSetting range = this.addSetting(new NumberSetting("Range", "Assist any target within this distance", 4.0, 1.0, 8.0, 0.5, "m"));

    public final NumberSetting speed = this.addSetting(new NumberSetting("Speed", "How fast the aim is pulled (higher = snappier)", 4.0, 1.0, 10.0, 1.0));

    public final NumberSetting smoothness = this.addSetting(new NumberSetting("Smoothness", "How eased / human the pull is (higher = smoother)", 6.0, 1.0, 10.0, 1.0));

    public final ModeSetting targetPart = this.addSetting(new ModeSetting("Target", "Which part of the target to aim at", "Body", "Head", "Body", "Feet", "Nearest"));

    public final NumberSetting fov = this.addSetting(new NumberSetting("FOV", "Only assist within this facing cone (180 = all around)", 180.0, 10.0, 180.0, 5.0, "°"));

    public final BoolSetting vertical = this.addSetting(new BoolSetting("Vertical", "Also correct pitch (up/down), not just yaw", true));

    public final BoolSetting players = this.addSetting(new BoolSetting("Players", "Target other players", true));

    public final BoolSetting hostiles = this.addSetting(new BoolSetting("Hostiles", "Target hostile mobs", false));

    public final BoolSetting passives = this.addSetting(new BoolSetting("Passive", "Target passive mobs", false));

    public final BoolSetting invisibles = this.addSetting(new BoolSetting("Invisibles", "Also target invisible entities", false));

    public final BoolSetting wallCheck = this.addSetting(new BoolSetting("Wall Check", "Only assist targets you can actually see", false));

    public final BoolSetting alwaysActive = this.addSetting(new BoolSetting("Always Active", "Assist all the time — off = only while attacking (holding left-click)", true));

    public final BoolSetting stickyTarget = this.addSetting(new BoolSetting("Sticky Target", "Keep one target until it leaves range", true));

    private final AimAssistCompute compute;

    public AimAssist() {
        super("AimAssist", "Legit aim assist — smoothly pulls toward targets in range", Category.COMBAT);
        this.compute = ProtectedContent.load(AimAssistCompute.class, "com.drdonut.secured.AimAssistLogic", logger);
    }

    @Override
    public void onTick() {
    }

    @Override
    protected void onDisable() {
        if (this.compute != null) {
            this.compute.reset();
        }
    }

    public double[] computePixels(double deltaTime, double previousX, double previousY) {
        return this.compute == null ? null : this.compute.computePixels(this, deltaTime, previousX, previousY);
    }

    static {
        logger = LoggerFactory.getLogger("67Client/AimAssist");
    }
}
