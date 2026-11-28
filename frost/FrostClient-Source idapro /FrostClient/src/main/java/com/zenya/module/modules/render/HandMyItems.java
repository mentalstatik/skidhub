package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;

/** Mercury-inspired first-person item positioning, adapted to Frost's mapped renderer. */
public final class HandMyItems extends Module {
    private static HandMyItems INSTANCE;
    private final Setting<Float> scale = new Setting<>("Scale", 1f, .55f, 1.55f);
    private final Setting<Float> x = new Setting<>("Horizontal", 0f, -.65f, .65f);
    private final Setting<Float> y = new Setting<>("Vertical", 0f, -.65f, .65f);
    private final Setting<Float> z = new Setting<>("Depth", 0f, -.8f, .45f);
    private final Setting<Float> motion = new Setting<>("Motion", .12f, 0f, .5f);

    public HandMyItems() {
        super("Hand My Items", Category.VISUAL);
        INSTANCE = this;
        setDescription("Changes the position, size, and motion of first-person items and hands.");
        addSetting(scale); addSetting(x); addSetting(y); addSetting(z); addSetting(motion);
    }

    public static void apply(MatrixStack matrices, Arm arm, float swing, float equip) {
        HandMyItems module = INSTANCE;
        if (module == null || !module.isEnabled()) return;
        float side = arm == Arm.RIGHT ? 1f : -1f;
        float wave = (float)Math.sin(swing * Math.PI) * module.motion.getValue();
        matrices.translate(module.x.getValue() * side + wave * side,
                module.y.getValue() - equip * .08f, module.z.getValue());
        float scale = module.scale.getValue();
        matrices.scale(scale, scale, scale);
    }
}
