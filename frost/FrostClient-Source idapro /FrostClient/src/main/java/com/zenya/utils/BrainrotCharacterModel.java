package com.zenya.utils;

import com.zenya.module.modules.misc.SkinProtect.CharacterType;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

/** Small, baked cosmetic meshes. Every part inherits the normal player's animation and lighting. */
public final class BrainrotCharacterModel {
  private static final String LEAVES = "frost_patapim_leaves", NOSE = "frost_patapim_nose",
      ROOT = "frost_patapim_root", SHOULDER = "frost_patapim_shoulder",
      FIN = "frost_shark_fin", MUZZLE = "frost_shark_muzzle", SHOE = "frost_shark_shoe",
      THIRD = "frost_shark_third_leg", HANDLE = "frost_cup_handle", RIM = "frost_cup_rim",
      TUTU = "frost_cup_tutu";

  private BrainrotCharacterModel() {}

  public static void addParts(ModelData data) {
    ExtraCharacterModel.addParts(data);
    var root = data.getRoot();
    var head = root.getChild("head");
    head.addChild(LEAVES, ModelPartBuilder.create()
        .uv(32, 0).cuboid(-2.5f, -12, -2, 5, 2, 4)
        .uv(32, 0).cuboid(-4, -10.5f, -3, 8, 3, 6)
        .uv(32, 0).cuboid(-6, -9, -2.5f, 4, 4, 5)
        .uv(32, 0).cuboid(2, -9, -2.5f, 4, 4, 5)
        .uv(32, 0).cuboid(-3, -8, 2, 6, 6, 3), ModelTransform.NONE);
    head.addChild(NOSE, ModelPartBuilder.create()
        .uv(0, 20).cuboid(-1.3f, -4.8f, -7.4f, 2.6f, 4.8f, 3.8f)
        .uv(0, 20).cuboid(-3.5f, -6.5f, -4.5f, 7, 1, 1), ModelTransform.NONE);
    for (String leg : new String[] {"left_leg", "right_leg"}) {
      var foot = ModelPartBuilder.create().uv(0, 20).cuboid(-3, 9.5f, -5.5f, 6, 2.5f, 8);
      for (int toe = 0; toe < 4; toe++)
        foot.uv(0, 20).cuboid(-3 + toe * 1.5f, 10.3f, -6.2f, 1.4f, 1.7f, 1.8f);
      root.getChild(leg).addChild(ROOT, foot, ModelTransform.NONE);
      root.getChild(leg).addChild(SHOE, ModelPartBuilder.create()
          .uv(32, 0).cuboid(-2.4f, 8.8f, -4.3f, 4.8f, 2.2f, 7)
          .uv(32, 7).cuboid(-2.5f, 11, -4.4f, 5, 1, 7.2f), ModelTransform.NONE);
    }
    for (String arm : new String[] {"left_arm", "right_arm"})
      root.getChild(arm).addChild(SHOULDER, ModelPartBuilder.create().uv(32, 0)
          .cuboid(-2.5f, -2.8f, -2.5f, 5, 3, 5), ModelTransform.NONE);
    head.addChild(MUZZLE, ModelPartBuilder.create().uv(8, 8)
        .cuboid(-2.8f, -3.8f, -6.8f, 5.6f, 2, 1.2f).uv(8, 8)
        .cuboid(-3.6f, -4.1f, -6, 7.2f, 3.2f, 2.2f), ModelTransform.NONE);
    root.getChild("body").addChild(FIN, ModelPartBuilder.create()
        .uv(16, 20).cuboid(-.8f, 1, 2, 1.6f, 7, 3)
        .uv(16, 20).cuboid(-.6f, 2, 4, 1.2f, 4, 2)
        .uv(16, 20).cuboid(-.4f, 3, 6, .8f, 2, 1.8f), ModelTransform.NONE);
    root.getChild("body").addChild(THIRD, ModelPartBuilder.create()
        .uv(0, 20).cuboid(-1.5f, 0, -1, 3, 9, 3)
        .uv(32, 0).cuboid(-2.4f, 8.8f, -3, 4.8f, 2.2f, 7)
        .uv(32, 7).cuboid(-2.5f, 11, -3.1f, 5, 1, 7.2f), ModelTransform.origin(0, 12, 4));
    head.addChild(HANDLE, ModelPartBuilder.create()
        .uv(32, 0).cuboid(3.8f, -6.5f, -1, 3.4f, 1.3f, 2)
        .uv(32, 0).cuboid(5.9f, -5.2f, -1, 1.3f, 3.4f, 2)
        .uv(32, 0).cuboid(3.8f, -1.8f, -1, 3.4f, 1.3f, 2), ModelTransform.NONE);
    head.addChild(RIM, ModelPartBuilder.create()
        .uv(32, 0).cuboid(-4.4f, -8.5f, -4.4f, 8.8f, 1, 1)
        .uv(32, 0).cuboid(-4.4f, -8.5f, 3.4f, 8.8f, 1, 1)
        .uv(32, 0).cuboid(-4.4f, -8.5f, -3.4f, 1, 1, 6.8f)
        .uv(32, 0).cuboid(3.4f, -8.5f, -3.4f, 1, 1, 6.8f), ModelTransform.NONE);
    root.getChild("body").addChild(TUTU, ModelPartBuilder.create()
        .uv(0, 32).cuboid(-4.5f, 6.8f, -3.5f, 9, 1, 7)
        .uv(0, 32).cuboid(-5, 7.5f, -4, 10, 1.5f, 8)
        .uv(0, 32).cuboid(-6.5f, 9, -4, 13, 1.5f, 8)
        .uv(0, 32).cuboid(-5, 9, -5.5f, 10, 1.5f, 11), ModelTransform.NONE);
  }

  private static void visible(ModelPart parent, String child, boolean show) {
    if (parent.hasChild(child)) parent.getChild(child).visible = show;
  }

  public static void apply(PlayerEntityModel model, CharacterType type) {
    ExtraCharacterModel.apply(model, type);
    boolean tree = type == CharacterType.PATAPIM, shark = type == CharacterType.TRALALERO,
        cup = type == CharacterType.CAPPUCCINA;
    visible(model.head, LEAVES, tree); visible(model.head, NOSE, tree);
    visible(model.head, MUZZLE, shark); visible(model.body, FIN, shark);
    visible(model.body, THIRD, shark); visible(model.head, HANDLE, cup);
    visible(model.head, RIM, cup); visible(model.body, TUTU, cup);
    for (ModelPart arm : new ModelPart[] {model.leftArm, model.rightArm}) visible(arm, SHOULDER, tree);
    for (ModelPart leg : new ModelPart[] {model.leftLeg, model.rightLeg}) {
      visible(leg, ROOT, tree); visible(leg, SHOE, shark);
    }
    if (!(tree || shark || cup)) return;
    model.hat.visible = model.jacket.visible = false;
    model.leftSleeve.visible = model.rightSleeve.visible = false;
    model.leftPants.visible = model.rightPants.visible = false;
    model.body.xScale = tree ? .9f : cup ? .72f : 1.05f;
    model.body.zScale = tree ? 1.35f : cup ? .85f : 1.2f;
    model.head.xScale = cup ? 1.05f : 1;
    model.head.zScale = shark ? 1.1f : 1;
    model.leftArm.xScale = model.rightArm.xScale = tree ? .55f : cup ? .6f : .85f;
    model.leftArm.zScale = model.rightArm.zScale = tree ? .65f : cup ? .65f : 1;
    model.leftLeg.xScale = model.rightLeg.xScale = tree ? .7f : cup ? .55f : 1;
    model.leftLeg.zScale = model.rightLeg.zScale = tree ? .7f : cup ? .65f : 1;
    // Compensate for thin root limbs so Patapim retains its characteristic oversized feet.
    if (tree) for (ModelPart leg : new ModelPart[] {model.leftLeg, model.rightLeg}) {
      // Cosmetic parts are optional on alternate player-model renderers and
      // compatibility mods. Never let a missing part crash world rendering.
      if (leg.hasChild(ROOT)) {
        leg.getChild(ROOT).xScale = 1.7f;
        leg.getChild(ROOT).zScale = 1.65f;
      }
    }
    if (shark && model.body.hasChild(THIRD))
      model.body.getChild(THIRD).pitch = (model.leftLeg.pitch + model.rightLeg.pitch) * .25f;
  }
}
