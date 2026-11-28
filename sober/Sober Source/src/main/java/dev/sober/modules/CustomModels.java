package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.gui.Notifications;
import dev.sober.gui.Theme;
import dev.sober.model.ModelIcon;
import dev.sober.model.ModelLibrary;
import dev.sober.model.ModelManager;
import dev.sober.model.ModelMesh;
import dev.sober.model.SpriteModel;
import dev.sober.model.WaterIcon;
import dev.sober.model.WaterModels;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.module.Presets;
import dev.sober.render.Color;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.Setting;
import dev.sober.setting.StringSetting;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Quaternionf;

public class CustomModels extends Module implements Presets {
   private static final RenderLayer LAYER = RenderLayers.entityCutoutNoCull(Identifier.of("sober", "textures/models/white.png"));
   public final Setting<String> model;
   public final Setting<String> lastModel;
   public final Setting<CustomModels.Replace> replace;
   public final ItemSetting item;
   public final Setting<Integer> size;
   public final Setting<Boolean> flip;
   public final Setting<Boolean> firstPerson;
   public final Setting<Boolean> thirdPerson;
   public final Setting<Boolean> inventoryIcon;
   public final Setting<Color> waterColor;
   public final Setting<Boolean> waterGlow;
   public final Setting<Integer> offsetX;
   public final Setting<Integer> offsetY;
   public final Setting<Integer> offsetZ;
   public final Setting<CustomModels.ColorMode> colorMode;
   public final Setting<Boolean> shine;
   public final Setting<Color> headColor;
   public final Setting<Color> handleColor;
   public final Setting<Integer> headSize;
   public final Setting<Boolean> openFolder;
   public final Setting<Boolean> reload;

   public CustomModels() {
      super("Custom Models", "Swaps pickaxes or any item for your own 3D models or item packs like Fortnite Pack and Watery.", Category.VISUALS);
      this.group("Model");
      this.model = this.add(new StringSetting("Model", "", "", true)).visible(() -> false);
      this.lastModel = this.add(new StringSetting("Last Model", "", "", true)).visible(() -> false);
      this.replace = this.add(
         new EnumSetting<>("Replace", "Which items get the model: all pickaxes, one item of your choice, or both.", CustomModels.Replace.Pickaxes)
      );
      this.item = (ItemSetting)this.add(
            new ItemSetting("Item", "Item that gets the model. Click and type its name, for example netherite_sword.", Items.DIAMOND_PICKAXE)
         )
         .visible(() -> this.replace.get() != CustomModels.Replace.Pickaxes);
      this.size = this.add(new IntSetting("Size", "Size of the model in percent.", 75, 30, 200));
      this.flip = this.add(new BoolSetting("Flip", "Mirrors the model if the head points the wrong way.", false));
      this.firstPerson = this.add(new BoolSetting("First Person", "Shows the model in your hand.", true));
      this.thirdPerson = this.add(new BoolSetting("Third Person", "Shows the model on players in third person.", true));
      this.inventoryIcon = this.add(new BoolSetting("Inventory Icon", "Shows the model as the item icon in your hotbar and inventories.", true));
      this.group("Watery");
      this.waterColor = this.add(
            new ColorSetting("Watery Color", "Color of the Watery Sword, Pickaxe, Shovel, Trident and Totem.", new Color(40, 110, 255, 255))
         )
         .visible(() -> ModelManager.isWatery(this.model.get()));
      this.waterGlow = this.add(new BoolSetting("Watery Glow", "A soft glowing rim around the Watery items.", true))
         .visible(() -> ModelManager.isWatery(this.model.get()));
      this.group("Position");
      this.offsetX = this.add(new IntSetting("Offset X", "Moves the model left or right in first person.", 0, -60, 60));
      this.offsetY = this.add(new IntSetting("Offset Y", "Moves the model up or down in first person.", 0, -60, 60));
      this.offsetZ = this.add(new IntSetting("Offset Z", "Moves the model closer or further away in first person.", 0, -60, 60));
      this.group("Colors");
      this.colorMode = this.add(
         new EnumSetting<>(
            "Color Mode",
            "FNCS look, two colors for head and handle, one color, your sky, rainbow, or the colors stored in the model.",
            CustomModels.ColorMode.FNCS
         )
      );
      this.shine = this.add(new BoolSetting("Shine", "A metallic shine runs over the model.", true));
      this.headColor = this.add(new ColorSetting("Head Color", "Color of the pickaxe head.", new Color(232, 64, 76, 255)))
         .visible(() -> this.colorMode.get() == CustomModels.ColorMode.TwoTone || this.colorMode.get() == CustomModels.ColorMode.Single);
      this.handleColor = this.add(new ColorSetting("Handle Color", "Color of the handle.", new Color(244, 244, 250, 255)))
         .visible(() -> this.colorMode.get() == CustomModels.ColorMode.TwoTone);
      this.headSize = this.add(new IntSetting("Head Size", "How much of the model counts as the head, in percent.", 35, 5, 95))
         .visible(() -> this.colorMode.get() == CustomModels.ColorMode.TwoTone || this.colorMode.get() == CustomModels.ColorMode.Sky);
      this.group("Files");
      this.openFolder = this.add(new BoolSetting("Open Folder", "Opens config/sober/models. Put .stl or .obj files there.", false));
      this.openFolder.onChanged(v -> {
         if (v) {
            Util.getOperatingSystem().open(ModelManager.folder().toFile());
            this.openFolder.set(false);
         }
      });
      this.reload = this.add(new BoolSetting("Reload Models", "Loads the model files again.", false));
      this.reload.onChanged(v -> {
         if (v) {
            ModelManager.reload();
            Notifications.push("Custom Models", ModelManager.files().size() + " models found.", Notifications.Type.SUCCESS);
            this.reload.set(false);
         }
      });
   }

   @Override
   public void onEnable() {
      if (this.model.get().isEmpty() && !this.lastModel.get().isEmpty()) {
         this.model.set(this.lastModel.get());
      }
   }

   @Override
   public void onDisable() {
      this.lastModel.set(this.model.get());
      this.model.set("");
   }

   private ModelMesh mesh() {
      return ModelManager.get(this.model.get());
   }

   private static String itemId(ItemStack stack) {
      return Registries.ITEM.getId(stack.getItem()).getPath();
   }

   private SpriteModel sprite(ItemStack stack) {
      String name = this.model.get();
      if (ModelManager.isPack(name)) {
         return ModelManager.packSprite(name, itemId(stack));
      } else {
         return ModelManager.isSprite(name) ? ModelManager.sprite(name) : null;
      }
   }

   public boolean matches(ItemStack stack) {
      if (stack.isEmpty() || this.model.get().isEmpty()) {
         return false;
      }

      if (ModelManager.isPack(this.model.get())) {
         return ModelManager.packHas(this.model.get(), itemId(stack));
      }

      return switch ((CustomModels.Replace)this.replace.get()) {
         case Pickaxes -> stack.isIn(ItemTags.PICKAXES);
         case Item -> stack.isOf(this.item.get());
         case Both -> stack.isIn(ItemTags.PICKAXES) || stack.isOf(this.item.get());
      };
   }

   private boolean renderWater(ItemStack stack, boolean first, boolean left, boolean throwing, MatrixStack matrices, OrderedRenderCommandQueue queue, int light) {
      WaterModels.Kind kind = WaterModels.kind(itemId(stack));
      if (kind != null && WaterModels.ready()) {
         boolean totem = kind == WaterModels.Kind.TOTEM;
         float s = this.size.get().intValue() / 75.0F;
         matrices.push();
         if (kind == WaterModels.Kind.TRIDENT) {
            if (first) {
               matrices.translate(this.offsetX.get().intValue() / 100.0F, this.offsetY.get().intValue() / 100.0F, this.offsetZ.get().intValue() / 100.0F);
               if (left) {
                  vanilla(matrices, true, 13.0F, 17.0F, 1.0F, 0.0F, 90.0F, -25.0F);
               } else {
                  vanilla(matrices, false, -3.0F, 17.0F, 1.0F, 0.0F, -90.0F, 25.0F);
               }
            } else if (throwing) {
               vanilla(matrices, left, 8.0F, -17.0F, left ? -7.0F : 9.0F, 0.0F, 90.0F, 180.0F);
            } else {
               vanilla(matrices, left, left ? 3.0F : 11.0F, 17.0F, left ? 12.0F : -2.0F, 0.0F, 60.0F, 0.0F);
            }

            float k = 1.41F * s;
            matrices.translate(0.0F, -1.6875F + k * 0.035F, 0.0F);
            matrices.scale(k, k, k);
            matrices.multiply(new Quaternionf().rotationZ((float)Math.toRadians(45.0)));
            matrices.translate(-0.02F, -0.02F, -0.5F);
         } else if (first) {
            matrices.translate(this.offsetX.get().intValue() / 100.0F, this.offsetY.get().intValue() / 100.0F, this.offsetZ.get().intValue() / 100.0F);
            if (totem) {
               pose(matrices, left, -2.6F, 4.0F, -2.1F, 0.0F, -62.0F, 0.0F, 0.41F * s);
            } else {
               pose(matrices, left, -3.2F, 4.1F, -2.1F, 0.0F, 125.0F, 43.0F, (kind == WaterModels.Kind.TRIDENT ? 0.4F : 0.44F) * s);
            }
         } else if (totem) {
            pose(matrices, left, 0.0F, 3.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.55F * s);
         } else {
            pose(matrices, left, 0.0F, 4.0F, 0.5F, 0.0F, -90.0F, 55.0F, 0.85F * s);
         }

         int color = 0xFF000000 | this.waterColor.get().packed() & 16777215;
         WaterModels.render(matrices, queue, kind, color, light, this.waterGlow.get());
         matrices.pop();
         return true;
      } else {
         return false;
      }
   }

   private static void vanilla(MatrixStack matrices, boolean left, float tx, float ty, float tz, float rx, float ry, float rz) {
      if (left) {
         tx = -tx;
         ry = -ry;
         rz = -rz;
      }

      matrices.translate(tx / 16.0F, ty / 16.0F, tz / 16.0F);
      matrices.multiply(new Quaternionf().rotationXYZ((float)Math.toRadians(rx), (float)Math.toRadians(ry), (float)Math.toRadians(rz)));
      matrices.translate(-0.5F, -0.5F, -0.5F);
   }

   private static void pose(MatrixStack matrices, boolean left, float tx, float ty, float tz, float rx, float ry, float rz, float scale) {
      matrices.translate((left ? -tx : tx) / 16.0F, ty / 16.0F, tz / 16.0F);
      matrices.multiply(
         new Quaternionf().rotationXYZ((float)Math.toRadians(rx), (float)Math.toRadians(left ? -ry : ry), (float)Math.toRadians(left ? -rz : rz))
      );
      matrices.scale(scale, scale, scale);
      matrices.translate(-0.5F, -0.5F, -0.5F);
   }

   public boolean render(ItemStack stack, ItemDisplayContext context, MatrixStack matrices, OrderedRenderCommandQueue queue, int light) {
      return this.render(stack, context, matrices, queue, light, false);
   }

   public boolean render(ItemStack stack, ItemDisplayContext context, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, boolean throwing) {
      boolean first = context == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND;
      boolean third = context == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
      if (!first && !third) {
         return false;
      }

      boolean leftHand = context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
      if (first && this.firstPerson.get() || third && this.thirdPerson.get()) {
         if (!this.matches(stack)) {
            return false;
         }

         if (ModelManager.isWatery(this.model.get())) {
            return this.renderWater(stack, first, leftHand, throwing, matrices, queue, light);
         }

         SpriteModel sprite = this.sprite(stack);
         ModelMesh mesh = sprite == null ? this.mesh() : null;
         if (sprite == null && mesh == null) {
            return false;
         }

         boolean left = context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || context == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
         matrices.push();
         if (first) {
            matrices.translate(this.offsetX.get().intValue() / 100.0F, this.offsetY.get().intValue() / 100.0F, this.offsetZ.get().intValue() / 100.0F);
         }

         if (first) {
            display(matrices, left, 1.13F, 3.2F, 1.13F, -90.0F, 25.0F, 0.68F);
         } else {
            display(matrices, left, 0.0F, 4.0F, 0.5F, -90.0F, 55.0F, 0.85F);
         }

         float s = this.size.get().intValue() / 100.0F;
         matrices.translate(0.5F, 0.5F, 0.5F);
         matrices.scale(this.flip.get() ? -s : s, s, s);
         matrices.translate(-0.5F, -0.5F, -0.5F);
         if (sprite != null) {
            queue.submitCustom(
               matrices,
               RenderLayers.entityCutoutNoCull(sprite.texture),
               (entry, consumer) -> {
                  float[] p = sprite.positions;
                  float[] uv = sprite.uvs;
                  float[] n = sprite.normals;
                  int[] c = sprite.colors;

                  for (int q = 0; q < sprite.quads; q++) {
                     for (int k = 0; k < 4; k++) {
                        int v = q * 4 + k;
                        consumer.vertex(entry, p[v * 3], p[v * 3 + 1], p[v * 3 + 2])
                           .color(c[q])
                           .texture(uv[v * 2], uv[v * 2 + 1])
                           .overlay(OverlayTexture.DEFAULT_UV)
                           .light(light)
                           .normal(entry, n[v * 3], n[v * 3 + 1], n[v * 3 + 2]);
                     }
                  }
               }
            );
            matrices.pop();
            return true;
         } else {
            int[] colors = this.colors(mesh, this.shine.get());
            queue.submitCustom(
               matrices,
               LAYER,
               (entry, consumer) -> {
                  float[] p = mesh.positions;
                  float[] n = mesh.normals;

                  for (int t = 0; t < mesh.triangles; t++) {
                     float nx = n[t * 3];
                     float ny = n[t * 3 + 1];
                     float nz = n[t * 3 + 2];

                     for (int k = 0; k < 4; k++) {
                        int v = t * 3 + Math.min(k, 2);
                        consumer.vertex(entry, p[v * 3], p[v * 3 + 1], p[v * 3 + 2])
                           .color(colors[v])
                           .texture(0.5F, 0.5F)
                           .overlay(OverlayTexture.DEFAULT_UV)
                           .light(light)
                           .normal(entry, nx, ny, nz);
                     }
                  }
               }
            );
            matrices.pop();
            return true;
         }
      } else {
         return false;
      }
   }

   private static void display(MatrixStack matrices, boolean left, float tx, float ty, float tz, float ry, float rz, float scale) {
      matrices.translate((left ? -tx : tx) / 16.0F, ty / 16.0F, tz / 16.0F);
      matrices.multiply(new Quaternionf().rotationXYZ(0.0F, (float)Math.toRadians(ry), (float)Math.toRadians(rz)));
      matrices.scale(scale, scale, scale);
      matrices.translate(-0.5F, -0.5F, -0.5F);
   }

   public Identifier icon(ItemStack stack) {
      if (!this.inventoryIcon.get() || !this.matches(stack)) {
         return null;
      }

      if (ModelManager.isWatery(this.model.get())) {
         WaterModels.Kind kind = WaterModels.kind(itemId(stack));
         return kind == null ? null : WaterIcon.get(kind, this.waterColor.get().packed() & 16777215);
      }

      SpriteModel sprite = this.sprite(stack);
      if (sprite != null) {
         return sprite.icon;
      }

      if (!ModelManager.isPack(this.model.get()) && !ModelManager.isSprite(this.model.get())) {
         ModelMesh mesh = this.mesh();
         if (mesh == null) {
            return null;
         }

         boolean animated = this.colorMode.get() == CustomModels.ColorMode.Rainbow || this.colorMode.get() == CustomModels.ColorMode.Sky;
         int key = Objects.hash(
            this.model.get(),
            this.colorMode.get(),
            this.headColor.get().packed(),
            this.handleColor.get().packed(),
            this.headSize.get(),
            this.flip.get(),
            animated ? System.currentTimeMillis() / 400L : 0L
         );
         return ModelIcon.get(mesh, () -> this.colors(mesh, false), this.flip.get(), key);
      } else {
         return null;
      }
   }

   private int[] colors(ModelMesh mesh, boolean withShine) {
      int[] colors = new int[mesh.triangles * 3];
      CustomModels.ColorMode mode = this.colorMode.get();
      boolean colored = mesh.hasColors();
      if (mode == CustomModels.ColorMode.Model && !colored) {
         mode = CustomModels.ColorMode.TwoTone;
      }

      if (mode == CustomModels.ColorMode.FNCS && colored) {
         mode = CustomModels.ColorMode.Model;
      }

      float split = 1.0F - this.headSize.get().intValue() / 100.0F;
      double time = System.currentTimeMillis() / 1000.0;
      int head = this.headColor.get().packed() & 16777215;
      int handle = this.handleColor.get().packed() & 16777215;
      if (mode == CustomModels.ColorMode.Sky) {
         int sky = SoberClient.MODULES.get(Sky.class).accentColor();
         head = sky >= 0 ? sky : Theme.accent() & 16777215;
         handle = mix(head, 2105384, 0.55F);
      }

      for (int v = 0; v < colors.length; v++) {
         float along = mesh.along[v];

         int rgb = switch (mode) {
            case Single -> head;
            default -> mix(handle, head, smooth((along - split) / 0.04F + 0.5F));
            case Rainbow -> Color.fromHsv((float)((along * 0.6 + time * 0.25) % 1.0), 0.75F, 1.0F, 255).packed() & 16777215;
            case Model -> mesh.colors[v / 3] == -1 ? head : mesh.colors[v / 3];
            case FNCS -> fncs(mesh, v, along, split);
         };
         if (withShine) {
            float band = (float)(time * 0.45 % 1.6) - 0.3F;
            float glow = 1.0F - Math.min(1.0F, Math.abs(along - band) / 0.07F);
            if (glow > 0.0F) {
               rgb = mix(rgb, 16777215, glow * 0.55F);
            }
         }

         colors[v] = 0xFF000000 | rgb;
      }

      return colors;
   }

   private static int fncs(ModelMesh mesh, int v, float along, float split) {
      int t = v / 3;
      float nz = Math.abs(mesh.normals[t * 3 + 2]);
      float raised = Math.abs(mesh.positions[v * 3 + 2] - 0.5F) / mesh.depth;
      if (!(along > split)) {
         if (along < 0.045F) {
            return 14692414;
         }

         if (along < 0.075F) {
            return 15909466;
         }

         float stripe = nz < 0.55F ? 0.35F : 0.0F;
         return mix(mix(12605486, 15768158, along / Math.max(0.01F, split)), 16769224, stripe);
      } else {
         boolean frame = nz < 0.55F || raised > 0.72F;
         return frame ? mix(15328494, 16103624, 0.25F + 0.25F * (1.0F - nz)) : mix(13116988, 15222874, along);
      }
   }

   private static float smooth(float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      return t * t * (3.0F - 2.0F * t);
   }

   private static int mix(int a, int b, float t) {
      int ar = a >> 16 & 0xFF;
      int ag = a >> 8 & 0xFF;
      int ab = a & 0xFF;
      int br = b >> 16 & 0xFF;
      int bg = b >> 8 & 0xFF;
      int bb = b & 0xFF;
      return (int)(ar + (br - ar) * t) << 16 | (int)(ag + (bg - ag) * t) << 8 | (int)(ab + (bb - ab) * t);
   }

   @Override
   public int presetCount() {
      return 1 + ModelManager.files().size();
   }

   @Override
   public String presetName(int index) {
      if (index == 0) {
         return "None";
      }

      List<String> files = ModelManager.files();
      return index - 1 < files.size() ? ModelManager.title(files.get(index - 1)) : "";
   }

   @Override
   public int presetColor(int index) {
      if (index == 0) {
         return -9801856;
      }

      List<String> files = ModelManager.files();
      if (index - 1 < files.size() && ModelManager.isWatery(files.get(index - 1))) {
         return 0xFF000000 | this.waterColor.get().packed() & 16777215;
      }

      int swatch = index - 1 < files.size() ? ModelLibrary.swatch(files.get(index - 1)) : -1;
      return 0xFF000000 | (swatch >= 0 ? swatch : this.headColor.get().packed() & 16777215);
   }

   @Override
   public boolean presetActive(int index) {
      if (index == 0) {
         return this.model.get().isEmpty();
      }

      List<String> files = ModelManager.files();
      return index - 1 < files.size() && files.get(index - 1).equals(this.model.get());
   }

   @Override
   public void selectPreset(int index) {
      if (index == 0) {
         this.model.set("");
      } else {
         List<String> files = ModelManager.files();
         if (index - 1 < files.size()) {
            String file = files.get(index - 1);
            this.model.set(file);
            if (!this.isActive()) {
               this.setEnabled(true);
            }

            if (!ModelManager.isPack(file) && !ModelManager.isSprite(file)) {
               if (ModelManager.get(file) == null) {
                  Notifications.push("Custom Models", "Could not load " + file + ": " + ModelManager.error(file), Notifications.Type.ERROR);
               }
            }
         }
      }
   }

   @Override
   public String presetDescription() {
      return "Uses this model. Folders are item packs: every item gets the picture with its name, for example diamond_pickaxe.png. Watery turns swords, pickaxes, shovels, tridents and totems into deep blue water glass. Your own .stl, .obj or .png files go into config/sober/models.";
   }

   @Override
   public boolean showInHud() {
      return false;
   }

   @Override
   public boolean bindable() {
      return false;
   }

   public enum ColorMode {
      TwoTone,
      Single,
      Sky,
      Rainbow,
      Model,
      FNCS;
   }

   public enum Replace {
      Pickaxes,
      Item,
      Both;
   }
}
