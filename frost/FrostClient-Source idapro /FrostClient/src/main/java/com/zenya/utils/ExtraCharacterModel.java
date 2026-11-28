package com.zenya.utils;

import com.zenya.module.modules.misc.SkinProtect.CharacterType;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

/** Baked silhouettes with player-relative attachments, no per-frame mesh allocation. */
public final class ExtraCharacterModel {
    private ExtraCharacterModel() {}
    private static String key(CharacterType type) { return "frost_extra_" + type.name(); }
    private static final CharacterType[] TYPES = {CharacterType.CROCODILO, CharacterType.LIRILI,
            CharacterType.CHIMPANZINI, CharacterType.GUSINI, CharacterType.ASSASSINO,
            CharacterType.TRIPI, CharacterType.SPEED, CharacterType.BURBALONI, CharacterType.FRIGO, CharacterType.BOBRITO,
            CharacterType.PEELY, CharacterType.FISHSTICK, CharacterType.CUDDLE_TEAM_LEADER,
            CharacterType.RAVEN, CharacterType.DRIFT};
    private static ModelPartBuilder mesh() { return ModelPartBuilder.create(); }
    public static void addParts(ModelData data) {
        var root = data.getRoot();
        for (CharacterType type : TYPES) {
            var head = mesh(); var body = mesh();
            switch (type) {
                case PEELY -> {
                    head.uv(0, 0).cuboid(-3.5f, -12.5f, -3.2f, 7f, 5f, 6.4f)
                        .uv(32, 0).cuboid(-1.1f, -16f, -.9f, 2.2f, 4f, 1.8f)
                        .uv(32, 0).cuboid(-.8f, -17.2f, -.7f, 1.6f, 1.5f, 1.4f);
                    body.uv(16, 20).cuboid(-3.6f, -1f, -2.3f, 7.2f, 13f, 4.6f);
                }
                case FISHSTICK -> {
                    head.uv(0, 0).cuboid(-4.4f, -8.8f, -4.2f, 8.8f, 8.8f, 8.4f)
                        .uv(32, 0).cuboid(-2.7f, -3.8f, -7f, 5.4f, 3f, 3f)
                        .uv(32, 0).cuboid(-3.5f, -10.3f, -3.8f, 2.3f, 2.3f, 2.3f)
                        .uv(32, 0).cuboid(1.2f, -10.3f, -3.8f, 2.3f, 2.3f, 2.3f);
                    body.uv(16, 20).cuboid(-.7f, 2f, 2f, 1.4f, 6f, 3.8f);
                }
                case CUDDLE_TEAM_LEADER -> {
                    head.uv(0, 0).cuboid(-4.6f, -9f, -4.4f, 9.2f, 9f, 8.8f)
                        .uv(32, 0).cuboid(-4.8f, -11.4f, -2.5f, 3.2f, 3.2f, 3.2f)
                        .uv(32, 0).cuboid(1.6f, -11.4f, -2.5f, 3.2f, 3.2f, 3.2f)
                        .uv(0, 20).cuboid(-2.7f, -3.8f, -6f, 5.4f, 3f, 2f);
                    body.uv(32, 0).cuboid(-3.1f, 2f, -2.5f, 6.2f, 5.5f, .8f);
                }
                case RAVEN -> {
                    head.uv(0, 0).cuboid(-4.8f, -9.6f, -4.8f, 9.6f, 3f, 9.6f)
                        .uv(32, 0).cuboid(-5.3f, -7.2f, -4.2f, 1.3f, 5.8f, 8.4f)
                        .uv(32, 0).cuboid(4f, -7.2f, -4.2f, 1.3f, 5.8f, 8.4f);
                    body.uv(16, 20).cuboid(-6f, -.5f, -2.8f, 2.3f, 4f, 5.6f)
                        .uv(16, 20).cuboid(3.7f, -.5f, -2.8f, 2.3f, 4f, 5.6f)
                        .uv(32, 0).cuboid(-4.5f, 1f, 2f, 9f, 1f, 2f);
                }
                case DRIFT -> {
                    head.uv(0, 0).cuboid(-4.3f, -8.7f, -4.5f, 8.6f, 8.7f, 9f)
                        .uv(32, 0).cuboid(-4f, -12.8f, -1.5f, 2.7f, 5f, 2.5f)
                        .uv(32, 0).cuboid(1.3f, -12.8f, -1.5f, 2.7f, 5f, 2.5f)
                        .uv(0, 20).cuboid(-2.2f, -3.4f, -6.2f, 4.4f, 2.2f, 2f);
                    body.uv(16, 20).cuboid(-4.8f, -.5f, -3f, 9.6f, 2.8f, 6f)
                        .uv(32, 0).cuboid(-4.4f, 8.5f, 2f, 8.8f, 1f, 2f);
                }
                case BURBALONI -> {
                    head.uv(0, 20).cuboid(-3.2f, -4, -6, 6.4f, 3.2f, 2.5f)
                        .uv(0, 20).cuboid(-4, -9, -1, 2, 2.5f, 2)
                        .uv(0, 20).cuboid(2, -9, -1, 2, 2.5f, 2);
                    body.uv(16, 20).cuboid(-6, 2, -4, 12, 8, 8)
                        .uv(16, 20).cuboid(-5, 0, -3.5f, 10, 2, 7)
                        .uv(16, 20).cuboid(-5, 10, -3.5f, 10, 2, 7);
                }
                case FRIGO -> {
                    head.uv(0, 20).cuboid(-2.7f, -3.6f, -7, 5.4f, 3.8f, 3.5f)
                        .uv(0, 20).cuboid(-5, -7, -1, 2, 3, 2)
                        .uv(0, 20).cuboid(3, -7, -1, 2, 3, 2);
                    body.uv(16, 20).cuboid(-5, 0, -3, 10, 12, 6)
                        .uv(32, 0).cuboid(2.8f, 1.4f, -4, .6f, 2.4f, .7f)
                        .uv(32, 0).cuboid(2.8f, 6, -4, .6f, 4, .7f)
                        .uv(32, 0).cuboid(-5, 4.4f, -3.3f, 10, .35f, .5f);
                }
                case BOBRITO -> {
                    head.uv(0, 20).cuboid(-3.2f, -3.6f, -5.8f, 6.4f, 3, 2.4f)
                        .uv(32, 8).cuboid(-1.3f, -1.5f, -6, 2.6f, 2.5f, .8f)
                        .uv(0, 32).cuboid(-6, -8.5f, -5.5f, 12, .8f, 11)
                        .uv(32, 0).cuboid(-3.7f, -11.2f, -3.2f, 7.4f, 3, 6.4f);
                    body.uv(16, 20).cuboid(-2.8f, 8, 2, 5.6f, 1.5f, 8);
                }
                case CROCODILO -> {
                    head.uv(0, 20).cuboid(-3.5f, -4, -11, 7, 3, 8)
                        .uv(32, 0).cuboid(-3.3f, -.9f, -10.5f, 6.6f, .8f, 7);
                    for (int i = 0; i < 4; i++) head.uv(32, 0).cuboid(-3.4f + i * 2, -1.6f, -10.7f, .7f, 1.2f, 1);
                    body.uv(16, 20).cuboid(-13, 3, -1, 13, 1.4f, 5)
                        .uv(16, 20).cuboid(0, 3, -1, 13, 1.4f, 5)
                        .uv(16, 20).cuboid(-1, 3, 2, 2, 5, 8);
                }
                case LIRILI -> {
                    head.uv(0, 20).cuboid(-1.2f, -3, -6.5f, 2.4f, 7, 2.5f)
                        .uv(0, 20).cuboid(-1.2f, 2.5f, -8, 2.4f, 1.5f, 2)
                        .uv(0, 20).cuboid(-7, -7, -1, 3, 6, 1.5f)
                        .uv(0, 20).cuboid(4, -7, -1, 3, 6, 1.5f);
                    body.uv(16, 20).cuboid(-6, 1, -2, 2, 8, 4)
                        .uv(16, 20).cuboid(4, 1, -2, 2, 8, 4);
                }
                case CHIMPANZINI -> {
                    head.uv(0, 20).cuboid(-3, -4.5f, -5.7f, 6, 3, 2)
                        .uv(0, 20).cuboid(-5.7f, -5.5f, -1, 2, 3, 2)
                        .uv(0, 20).cuboid(3.7f, -5.5f, -1, 2, 3, 2);
                    body.uv(16, 20).cuboid(-5, -2, -3, 2, 14, 5)
                        .uv(16, 20).cuboid(3, -2, -3, 2, 14, 5)
                        .uv(16, 20).cuboid(-2, -4, 1, 4, 5, 2);
                }
                case GUSINI -> {
                    head.uv(32, 0).cuboid(-2.4f, -3.7f, -8, 4.8f, 1.6f, 4.5f);
                    body.uv(16, 20).cuboid(-14, 3, -1, 14, 1, 6)
                        .uv(16, 20).cuboid(0, 3, -1, 14, 1, 6)
                        .uv(0, 20).cuboid(-2, -4, -2, 4, 5, 4)
                        .uv(16, 20).cuboid(-1, 4, 2, 2, 4, 7);
                }
                case ASSASSINO -> {
                    head.uv(32, 0).cuboid(4, -7, -1, 3, 1, 2)
                        .uv(32, 0).cuboid(6, -6, -1, 1, 4, 2)
                        .uv(32, 0).cuboid(4, -2, -1, 3, 1, 2)
                        .uv(16, 20).cuboid(-4.2f, -6.3f, -4.2f, 8.4f, 2, 8.4f);
                    body.uv(16, 20).cuboid(-5, 1, 2, 1, 12, 1)
                        .uv(16, 20).cuboid(4, 1, 2, 1, 12, 1);
                }
                case TRIPI -> {
                    head.uv(0, 20).cuboid(-4, -11, -1.5f, 2.5f, 4, 2)
                        .uv(0, 20).cuboid(1.5f, -11, -1.5f, 2.5f, 4, 2)
                        .uv(32, 0).cuboid(-2.8f, -2.7f, -5, 5.6f, 2, 1.3f);
                    body.uv(16, 20).cuboid(-1, 2, 2, 2, 8, 4)
                        .uv(16, 20).cuboid(-3, 8, 5, 6, 1.5f, 4);
                }
                case SPEED -> {
                    for (int i = 0; i < 12; i++) {
                        float x = -4 + (i % 4) * 2.1f, z = -3.8f + (i / 4) * 2.8f;
                        head.uv(32, 0).cuboid(x, -10.2f + (i % 3) * .5f, z, 1.5f, 3.2f, 1.5f);
                    }
                    head.uv(32, 8).cuboid(-4.3f, -2.5f, -.4f, .6f, .7f, .6f)
                        .uv(32, 8).cuboid(3.7f, -2.5f, -.4f, .6f, .7f, .6f);
                }
                default -> {}
            }
            // Small baked details add depth without allocating geometry each frame.
            if (type == CharacterType.CROCODILO || type == CharacterType.GUSINI) {
                for (int side : new int[]{-1, 1}) {
                    body.uv(16, 20).cuboid(side < 0 ? -10 : 7, 4, -1, 3, 2, 5);
                    body.uv(32, 0).cuboid(side < 0 ? -9.5f : 7.5f, 4.3f, -2, 2, 1.4f, 1);
                }
            }
            if (type == CharacterType.CROCODILO) {
                for (int ridge = 0; ridge < 4; ridge++)
                    head.uv(16, 20).cuboid(-.65f, -4.6f, -10 + ridge * 2, 1.3f, .8f, 1.3f);
            }
            if (type == CharacterType.BURBALONI || type == CharacterType.CHIMPANZINI || type == CharacterType.BOBRITO) {
                head.uv(0, 20).cuboid(-2.4f, -3, -6.4f, 4.8f, 1.8f, .8f);
                for (int side : new int[]{-1, 1})
                    head.uv(8, 9).cuboid(side < 0 ? -2.4f : 1.6f, -3.7f, -6.5f, .8f, .55f, .3f);
            }
            if (type == CharacterType.LIRILI) {
                for (int side : new int[]{-1, 1})
                    head.uv(32, 0).cuboid(side < 0 ? -3 : 2, -1.5f, -5, 1, 3, 1.2f);
            }
            if (type == CharacterType.FRIGO) {
                head.uv(0, 20).cuboid(-1.8f, -2.5f, -8, 3.6f, 2.4f, 1.5f);
                for (int vent = 0; vent < 4; vent++)
                    body.uv(32, 0).cuboid(-3.4f + vent * 1.8f, 10.5f, -3.25f, 1.1f, .5f, .35f);
            }
            if (type == CharacterType.TRIPI) for (int segment = 0; segment < 4; segment++)
                body.uv(16, 20).cuboid(-4.3f, 3 + segment * 2, -2.4f, 8.6f, .7f, .7f);
            if (type == CharacterType.ASSASSINO) {
                head.uv(32, 0).cuboid(-4.3f, -8.4f, -4.3f, 8.6f, .6f, 1);
                head.uv(32, 0).cuboid(-4.3f, -8.4f, 3.3f, 8.6f, .6f, 1);
            }
            root.getChild("head").addChild(key(type), head, ModelTransform.NONE);
            root.getChild("body").addChild(key(type), body, ModelTransform.NONE);
        }
    }
    public static void apply(PlayerEntityModel model, CharacterType type) {
        boolean extra = false;
        for (CharacterType candidate : TYPES) {
            boolean active = type == candidate; extra |= active;
            if (model.head.hasChild(key(candidate))) model.head.getChild(key(candidate)).visible = active;
            if (model.body.hasChild(key(candidate))) model.body.getChild(key(candidate)).visible = active;
        }
        if (!extra) return;
        model.hat.visible = model.jacket.visible = false;
        model.leftSleeve.visible = model.rightSleeve.visible = false;
        model.leftPants.visible = model.rightPants.visible = false;
        if (type == CharacterType.LIRILI) model.body.zScale = 1.4f;
        if (type == CharacterType.CHIMPANZINI) model.body.xScale = .85f;
        if (type == CharacterType.GUSINI) model.head.xScale = model.head.zScale = .8f;
        if (type == CharacterType.PEELY) {
            model.head.xScale = .84f; model.body.xScale = .78f;
            model.leftArm.xScale = model.rightArm.xScale = .72f;
        }
        if (type == CharacterType.FISHSTICK) model.head.xScale = model.head.zScale = 1.08f;
        if (type == CharacterType.CUDDLE_TEAM_LEADER) model.head.xScale = model.head.zScale = 1.08f;
        if (type == CharacterType.RAVEN) model.body.xScale = 1.08f;
        if (type == CharacterType.DRIFT) model.head.zScale = 1.04f;
    }
}
