package com.zenya.check;

import com.zenya.module.modules.misc.SkinProtect.CharacterType;
import com.zenya.utils.WoodenCharacterModel;
import java.nio.file.*;
import java.util.*;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;

/** Validates actual baked visible geometry/UVs and exports meshes for a visual review. */
public final class CharacterAssetCheck {
  public static void run() throws Exception {
    String[] assets = {"brr_brr_patapim", "tralalero_tralala", "ballerina_cappuccina",
        "crocodilo", "lirili", "chimpanzini", "gusini", "assassino", "tripi", "speed", "burbaloni", "frigo", "bobrito",
        "peely", "fishstick", "cuddle_team_leader", "raven", "drift"};
    CharacterType[] types = {CharacterType.PATAPIM, CharacterType.TRALALERO, CharacterType.CAPPUCCINA,
        CharacterType.CROCODILO, CharacterType.LIRILI, CharacterType.CHIMPANZINI, CharacterType.GUSINI,
        CharacterType.ASSASSINO, CharacterType.TRIPI, CharacterType.SPEED, CharacterType.BURBALONI, CharacterType.FRIGO, CharacterType.BOBRITO,
        CharacterType.PEELY, CharacterType.FISHSTICK, CharacterType.CUDDLE_TEAM_LEADER, CharacterType.RAVEN, CharacterType.DRIFT};
    var data = PlayerEntityModel.getTexturedModelData(Dilation.NONE, false);
    WoodenCharacterModel.addParts(data);
    var root = data.getRoot().createPart(64, 64);
    var model = new PlayerEntityModel(root, false);
    Files.createDirectories(Path.of("build/verification"));
    for (int i = 0; i < types.length; i++) {
      var input = CharacterAssetCheck.class.getClassLoader().getResourceAsStream(
          "assets/zenya/textures/skin/" + assets[i] + ".png");
      require(input != null, "Character texture exists");
      java.awt.image.BufferedImage skin;
      try (input) { skin = javax.imageio.ImageIO.read(input); }
      require(skin.getWidth() == 64 && skin.getHeight() == 64, "Exact player UV dimensions");
      model.resetTransforms();
      WoodenCharacterModel.apply(model, types[i]);
      var mesh = new ArrayList<float[][]>();
      root.forEachCuboid(new net.minecraft.client.util.math.MatrixStack(), (entry, path, index, cuboid) -> {
        if (!isVisible(root, path)) return;
        for (var face : cuboid.sides) {
          float[][] quad = new float[4][5];
          float u = 0, v = 0;
          for (int j = 0; j < 4; j++) {
            var vertex = face.vertices()[j];
            require(vertex.u() >= 0 && vertex.u() <= 1 && vertex.v() >= 0 && vertex.v() <= 1,
                "UV inside atlas: " + path);
            var point = entry.getPositionMatrix().transformPosition(
                new org.joml.Vector3f(vertex.worldX(), vertex.worldY(), vertex.worldZ()));
            quad[j] = new float[] {point.x, point.y, point.z, vertex.u(), vertex.v()};
            u += vertex.u() / 4; v += vertex.v() / 4;
          }
          require((skin.getRGB(Math.min(63, (int)(u * 64)), Math.min(63, (int)(v * 64))) >>> 24) == 255,
              "Visible geometry samples opaque texture: " + path);
          mesh.add(quad);
        }
      });
      require(mesh.size() > 36, "Character adds distinct 3D geometry");
      Files.writeString(Path.of("build/verification/" + assets[i] + "-mesh.json"), new com.google.gson.Gson().toJson(mesh));
    }
    model.resetTransforms();
    WoodenCharacterModel.apply(model, CharacterType.NONE);
    for (CharacterType type : types) {
      String key = "frost_extra_" + type.name();
      require(!model.head.hasChild(key) || !model.head.getChild(key).visible, "Head attachment resets: " + type);
      require(!model.body.hasChild(key) || !model.body.getChild(key).visible, "Body attachment resets: " + type);
    }
    require(!model.head.getChild("frost_patapim_leaves").visible
        && !model.head.getChild("frost_cup_handle").visible
        && !model.body.getChild("frost_shark_fin").visible, "Switching back hides every character mesh");
    for (String font : new String[] {"outfit", "dm_sans", "sora", "space_grotesk"}) {
      for (String weight : new String[] {"regular", "medium", "semibold"}) {
        try (var input = CharacterAssetCheck.class.getClassLoader().getResourceAsStream(
            "assets/zenya/font/" + font + "-" + weight + ".ttf")) {
          require(input != null, "Bundled font exists");
          var face = java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, input);
          require(face.canDisplayUpTo("Frost 0123456789 ABC xyz") == -1, "Font covers UI characters");
        }
      }
    }
    for (String family : new String[]{"urbanist", "nunito_sans", "onest", "figtree"}) {
      try (var input = CharacterAssetCheck.class.getClassLoader().getResourceAsStream("assets/zenya/font/" + family + ".ttf")) {
        require(input != null, "Additional font bundled");
        require(java.awt.Font.createFont(java.awt.Font.TRUETYPE_FONT, input).canDisplayUpTo("Frost 0123456789 ABC xyz") == -1,
            "Additional font covers interface labels");
      }
    }
    System.out.println("Eighteen character meshes: UVs, opaque materials and resets; six added font families passed.");
  }

  static boolean isVisible(ModelPart root, String path) {
    ModelPart part = root;
    for (String name : path.split("/")) {
      if (name.isEmpty()) continue;
      if (!part.hasChild(name)) continue;
      part = part.getChild(name);
      if (!part.visible) return false;
    }
    return true;
  }
  private static void require(boolean condition, String label) {
    if (!condition) throw new AssertionError(label);
  }
}
