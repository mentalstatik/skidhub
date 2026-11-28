package com.zenya.utils;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

/** Additional cosmetic geometry; uses the existing wood regions of the 64x64 skin. */
public final class WoodenCharacterModel {
  private static final String FOOT = "frost_wooden_foot",
      NOSE = "frost_wooden_nose",
      CAP = "frost_wooden_cap",
      PIG_SNOUT = "frost_pig_snout",
      LEFT_EAR = "frost_pig_left_ear",
      RIGHT_EAR = "frost_pig_right_ear";

  private WoodenCharacterModel() {}

  public static void addParts(ModelData data) {
    BrainrotCharacterModel.addParts(data);
    var root = data.getRoot();
    for (String leg : new String[] {"left_leg", "right_leg"}) {
      var foot = ModelPartBuilder.create().uv(0, 20).cuboid(-2, 10, -5, 4, 2, 7);
      for (int i = 0; i < 4; i++) foot.uv(0, 20).cuboid(-2 + i, 10.5f, -5.75f, 1, 1.5f, 1.5f);
      root.getChild(leg).addChild(FOOT, foot, ModelTransform.NONE);
    }
    root.getChild("head")
        .addChild(
            CAP,
            ModelPartBuilder.create().uv(16, 20).cuboid(-4, -12, -4, 8, 4, 8),
            ModelTransform.NONE);
    root.getChild("head").addChild(PIG_SNOUT,
        ModelPartBuilder.create().uv(0, 20).cuboid(-1.5f, -3.2f, -5.1f, 3, 2, 1.6f), ModelTransform.NONE);
    root.getChild("head").addChild(LEFT_EAR,
        ModelPartBuilder.create().uv(0, 20).cuboid(3.1f, -8.5f, -1.5f, 1.7f, 4, 3), ModelTransform.rotation(0, 0, -.20f));
    root.getChild("head").addChild(RIGHT_EAR,
        ModelPartBuilder.create().uv(0, 20).cuboid(-4.8f, -8.5f, -1.5f, 1.7f, 4, 3), ModelTransform.rotation(0, 0, .20f));
    root.getChild("head")
        .addChild(
            NOSE,
            ModelPartBuilder.create().uv(20, 22).cuboid(-.75f, -3.4f, -5.2f, 1.5f, 1.8f, 1.6f),
            ModelTransform.NONE);
  }

  /** Called after vanilla pose updates, so walking, looking and item poses are retained. */
  public static void apply(PlayerEntityModel model, boolean active) {
    apply(model, active ? com.zenya.module.modules.misc.SkinProtect.CharacterType.WOODEN
        : com.zenya.module.modules.misc.SkinProtect.CharacterType.NONE);
  }

  public static void apply(PlayerEntityModel model,
      com.zenya.module.modules.misc.SkinProtect.CharacterType type) {
    BrainrotCharacterModel.apply(model, type);
    boolean active = type == com.zenya.module.modules.misc.SkinProtect.CharacterType.WOODEN
        || type == com.zenya.module.modules.misc.SkinProtect.CharacterType.CANES_EATER;
    boolean pig = type == com.zenya.module.modules.misc.SkinProtect.CharacterType.CANES_EATER;
    for (ModelPart leg : new ModelPart[] {model.leftLeg, model.rightLeg})
      if (leg.hasChild(FOOT)) {
        var foot = leg.getChild(FOOT);
        foot.visible = active;
        foot.xScale = 2;
        foot.zScale = 1.65f;
      }
    if (model.head.hasChild(NOSE)) model.head.getChild(NOSE).visible = active && !pig;
    if (model.head.hasChild(CAP)) model.head.getChild(CAP).visible = active && !pig;
    if (model.head.hasChild(PIG_SNOUT)) model.head.getChild(PIG_SNOUT).visible = pig;
    if (model.head.hasChild(LEFT_EAR)) model.head.getChild(LEFT_EAR).visible = pig;
    if (model.head.hasChild(RIGHT_EAR)) model.head.getChild(RIGHT_EAR).visible = pig;
    if (!active) return;
    model.head.xScale = pig ? 1.08f : .9f;
    model.head.yScale = 1f;
    model.head.zScale = .75f;
    model.body.xScale = pig ? 1.05f : .9f;
    model.body.zScale = pig ? 1.05f : 1.5f;
    model.rightArm.xScale = model.leftArm.xScale = pig ? .85f : .45f;
    model.rightArm.zScale = model.leftArm.zScale = pig ? .85f : .5f;
    model.rightArm.originX += .7f;
    model.leftArm.originX -= .7f;
    model.rightLeg.xScale = model.leftLeg.xScale = .5f;
    model.rightLeg.zScale = model.leftLeg.zScale = .6f;
    model.hat.visible = pig;
    model.jacket.visible = false;
    model.leftSleeve.visible = model.rightSleeve.visible = false;
    model.leftPants.visible = model.rightPants.visible = false;
  }
}
