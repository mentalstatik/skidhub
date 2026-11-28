package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.gui.Theme;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.AccessoryMesh;
import dev.sober.render.Color;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;

public class CustomAccessories extends Module {
   private static final RenderLayer LAYER = RenderLayers.entityCutoutNoCull(Identifier.of("sober", "textures/models/white.png"));
   private static final int FULL_BRIGHT = 15728880;
   private final Setting<Boolean> wings = this.add(
      new BoolSetting("Sober Wings", "Black wings with purple joints and glowing feather tips on your back.", true)
   );
   private final Setting<Boolean> crown = this.add(new BoolSetting("Crown", "A purple crown with glowing gems on your head.", true));
   private final Setting<Color> crownColor = this.add(
         new ColorSetting("Crown Color", "Color of the crown. Pick any color on the wheel.", new Color(196, 181, 253, 255))
      )
      .visible(this.crown::get);
   private final Setting<Integer> wingSize = this.add(new IntSetting("Wing Size", "Size of the wings in percent.", 100, 60, 140));
   private final Setting<Boolean> animate = this.add(new BoolSetting("Wing Animation", "The wings breathe slowly up and down.", true));
   private final Setting<CustomAccessories.GemColor> gemMode = this.add(
      new EnumSetting<>(
         "Gem Color", "Theme uses your accent color for the gems and feather tips. Custom uses your own color.", CustomAccessories.GemColor.Theme
      )
   );
   private final Setting<Color> gemColor = this.add(new ColorSetting("Custom Gem Color", "Color of the gems and feather tips.", new Color(167, 139, 250, 255)))
      .visible(() -> this.gemMode.get() == CustomAccessories.GemColor.Custom);
   private final AccessoryMesh mesh = new AccessoryMesh();
   private final Map<Integer, CustomAccessories.Baked[]> wingCache = new HashMap<>();
   private CustomAccessories.Baked crownMesh;
   private float bakedSize = -1.0F;
   private int bakedAccent;
   private int crownAccent;
   private int crownMetal;

   public CustomAccessories() {
      super(
         "Custom Accessories",
         "The Sober Wings and a crown on your player. While you wear an elytra the normal elytra shows instead of the wings. Only you can see them.",
         Category.VISUALS
      );
   }

   private static CustomAccessories instance() {
      return SoberClient.MODULES.get(CustomAccessories.class);
   }

   private static boolean self(EntityRenderState state) {
      return state instanceof PlayerEntityRenderState player && mc.player != null && player.id == mc.player.getId() && !player.invisible && !player.spectator;
   }

   private static boolean wearsElytra(PlayerEntityRenderState state) {
      return state.equippedChestStack != null && state.equippedChestStack.contains(DataComponentTypes.GLIDER);
   }

   public static void render(
      PlayerEntityModel model,
      PlayerEntityRenderState state,
      MatrixStack matrices,
      OrderedRenderCommandQueue queue,
      int light,
      float limbAngle,
      float limbDistance
   ) {
      CustomAccessories module = instance();
      if (module != null && module.isActive() && !state.invisible && !state.spectator) {
         boolean me = self(state);
         if (me) {
            boolean showWings = module.wings.get() && !wearsElytra(state);
            int accent = module.gemMode.get() == CustomAccessories.GemColor.Custom ? 0xFF000000 | module.gemColor.get().packed() : 0xFF000000 | Theme.accent();
            if (showWings) {
               float raw = state.isGliding ? Math.max(0.0F, Math.min(1.0F, (-state.leftWingRoll - 0.2618F) / 1.309F)) : 0.0F;
               int step = Math.round(raw * 40.0F);
               float spread = step / 40.0F;
               float size = module.wingSize.get().intValue() / 100.0F;
               if (size != module.bakedSize || accent != module.bakedAccent) {
                  module.wingCache.clear();
                  module.bakedSize = size;
                  module.bakedAccent = accent;
               }

               CustomAccessories.Baked[] pair = module.wingCache
                  .computeIfAbsent(
                     step,
                     key -> new CustomAccessories.Baked[]{
                        CustomAccessories.Baked.of(module.mesh.reset(), mesh -> mesh.wing(new Matrix4f(), 1, spread, 0.0F, size, accent)),
                        CustomAccessories.Baked.of(module.mesh.reset(), mesh -> mesh.wing(new Matrix4f(), -1, spread, 0.0F, size, accent))
                     }
                  );
               float flap = module.animate.get() ? (float)Math.sin(state.age * 0.09F) * 0.05F * (1.0F - spread) : 0.0F;
               matrices.push();
               model.body.applyTransform(matrices);
               matrices.scale(0.0625F, 0.0625F, 0.0625F);

               for (int side = 1; side >= -1; side -= 2) {
                  matrices.push();
                  matrices.translate(side * 1.6F, 2.4F, 2.3F);
                  matrices.multiply(new Quaternionf().rotationY(-flap * side));
                  matrices.translate(-side * 1.6F, -2.4F, -2.3F);
                  pair[side == 1 ? 0 : 1].submit(matrices, queue, light);
                  matrices.pop();
               }

               matrices.pop();
            }

            if (me && module.crown.get()) {
               int metal = 0xFF000000 | module.crownColor.get().packed() & 16777215;
               if (module.crownMesh == null || module.crownAccent != accent || module.crownMetal != metal) {
                  module.crownMesh = CustomAccessories.Baked.of(new AccessoryMesh(), mesh -> mesh.crown(new Matrix4f(), accent, metal));
                  module.crownAccent = accent;
                  module.crownMetal = metal;
               }

               matrices.push();
               model.head.applyTransform(matrices);
               matrices.scale(0.0625F, 0.0625F, 0.0625F);
               module.crownMesh.submit(matrices, queue, light);
               matrices.pop();
            }
         }
      }
   }

   @Override
   public boolean showInHud() {
      return false;
   }

   private record Baked(float[] positions, float[] normals, int[] colors, boolean[] glow, int quads) {
      static CustomAccessories.Baked of(AccessoryMesh mesh, Consumer<AccessoryMesh> build) {
         build.accept(mesh);
         int quads = mesh.quads;
         return new CustomAccessories.Baked(
            Arrays.copyOf(mesh.positions, quads * 12),
            Arrays.copyOf(mesh.normals, quads * 3),
            Arrays.copyOf(mesh.colors, quads),
            Arrays.copyOf(mesh.glow, quads),
            quads
         );
      }

      void submit(MatrixStack matrices, OrderedRenderCommandQueue queue, int light) {
         queue.submitCustom(
            matrices,
            CustomAccessories.LAYER,
            (entry, consumer) -> {
               for (int q = 0; q < this.quads; q++) {
                  int packed = this.glow[q] ? 15728880 : light;
                  float nx = this.normals[q * 3];
                  float ny = this.normals[q * 3 + 1];
                  float nz = this.normals[q * 3 + 2];

                  for (int k = 0; k < 4; k++) {
                     int o = q * 12 + k * 3;
                     consumer.vertex(entry, this.positions[o], this.positions[o + 1], this.positions[o + 2])
                        .color(this.colors[q])
                        .texture(0.5F, 0.5F)
                        .overlay(OverlayTexture.DEFAULT_UV)
                        .light(packed)
                        .normal(entry, nx, ny, nz);
                  }
               }
            }
         );
      }
   }

   public enum GemColor {
      Theme,
      Custom;
   }
}
