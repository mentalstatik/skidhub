package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.knife.InspectClip;
import dev.sober.render.knife.KnifeMaterial;
import dev.sober.render.knife.KnifeSkin;
import dev.sober.render.knife.SlashTrail;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.KeySetting;
import dev.sober.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class CsPickaxe extends Module {
   private static final int IDLE = 0;
   private static final int INSPECT = 1;
   private static final int DEPLOY = 2;
   private static final float EASE_OUT_SECONDS = 0.15F;
   private final KeySetting inspectKey = (KeySetting)this.<Integer>add(
      new KeySetting("Inspect Key", "Plays the CS inspect while you hold a pickaxe. Hold it to keep the knife spinning. Right click removes it.", () -> null)
   );
   private final Setting<CsPickaxe.Knife> knife = this.add(
      new EnumSetting<>(
         "Knife Skin", "Butterfly flips its two handles, Karambit spins on its finger ring, Katana is drawn from its scabbard.", CsPickaxe.Knife.Butterfly
      )
   );
   private final Setting<CsPickaxe.Material> material = this.add(
      new EnumSetting<>(
         "Material", "Colours of the knife. Auto follows the pickaxe: diamond, netherite, iron, gold, copper, stone or wood.", CsPickaxe.Material.Auto
      )
   );
   private final Setting<Integer> size = this.add(new IntSetting("Knife Size", "Size of the knife in percent.", 85, 50, 200));
   private final Setting<Integer> speed = this.add(new IntSetting("Speed", "Speed of the inspect and deploy in percent.", 100, 50, 200));
   private final Setting<Boolean> deploy = this.add(new BoolSetting("Deploy Animation", "The knife spins into your hand when you switch to a pickaxe.", true));
   private final Setting<Boolean> slashTrail = this.add(new BoolSetting("Slash Trail", "A glowing trail behind the blade when you hit or swing fast.", true));
   private final Setting<Integer> trailLength = this.add(new IntSetting("Trail Length", "How long the trail stays, in hundredths of a second.", 14, 5, 35))
      .visible(this.slashTrail::get);
   private final Setting<Boolean> sparkles = this.add(new BoolSetting("Blade Sparkle", "A small star flashes at the tip at the end of the inspect.", true));
   private final Setting<Boolean> sneakSkips = this.add(new BoolSetting("Sneak Skips Inspect", "No inspect while you sneak.", true));
   private final Setting<Boolean> thirdPerson = this.add(new BoolSetting("Third Person", "Shows the knife in third person too.", true));
   private final Setting<Integer> offsetX = this.add(
      new IntSetting("Offset X", "Moves the knife left or right in first person. 0 is where Anubis puts it.", 0, -60, 60)
   );
   private final Setting<Integer> offsetY = this.add(
      new IntSetting("Offset Y", "Moves the knife up or down in first person. 0 is where Anubis puts it.", 0, -60, 60)
   );
   private final Setting<Integer> offsetZ = this.add(new IntSetting("Offset Z", "Moves the knife closer or further away in first person.", 0, -60, 60));
   private final Setting<Integer> sizeVersion = this.add(new IntSetting("Size Version", "", 0, 0, 100)).visible(() -> false);
   private int mode = 0;
   private InspectClip clip;
   private KnifeSkin clipKnife;
   private long startedAt;
   private float seconds;
   private boolean easingOut;
   private long easeStartedAt;
   private float easeFrom;
   private Item item;
   private int heldSlot = -1;
   private Item heldItem;
   private boolean keyDown;
   private final float[] state = new float[16];
   private final float[] trailSample = new float[12];
   private final SlashTrail[] trails = new SlashTrail[]{new SlashTrail(), new SlashTrail()};
   private final Matrix4f base = new Matrix4f();
   private final Matrix4f baseInverse = new Matrix4f();
   private final Matrix3f baseNormal = new Matrix3f();
   private boolean baseKnown;

   public CsPickaxe() {
      super(
         "CsPickaxe",
         "Your pickaxes become a CS knife with the CS inspect, deploy and hit animations. Press the inspect key (F) while holding a pickaxe.",
         Category.VISUALS
      );
      this.inspectKey.bind(70);
   }

   public boolean migrate() {
      if (this.sizeVersion.get() >= 1) {
         return false;
      }

      if (this.size.get() == 100) {
         this.size.set(85);
      }

      this.sizeVersion.set(1);
      return true;
   }

   private static CsPickaxe active() {
      CsPickaxe module = SoberClient.MODULES.get(CsPickaxe.class);
      return module != null && module.isActive() ? module : null;
   }

   private KnifeSkin skin() {
      return KnifeSkin.of(this.knife.get().name());
   }

   @Override
   public void onEnable() {
      this.mode = 0;
      this.heldItem = null;
      this.clearTrails();
   }

   @Override
   public void onDisable() {
      this.mode = 0;
      this.clearTrails();
      this.baseKnown = false;
   }

   private void clearTrails() {
      for (SlashTrail trail : this.trails) {
         trail.clear();
      }
   }

   private static boolean matches(ItemStack stack) {
      return !stack.isEmpty() && stack.isIn(ItemTags.PICKAXES);
   }

   private KnifeMaterial knifeMaterial(ItemStack stack) {
      return this.material.get() == CsPickaxe.Material.Auto ? KnifeMaterial.of(stack) : KnifeMaterial.named(this.material.get().name());
   }

   public static boolean instantSwap(ItemStack held) {
      CsPickaxe module = active();
      if (module != null && module.deploy.get() && matches(held)) {
         ClientPlayerEntity player = MinecraftClient.getInstance().player;
         if (player == null) {
            return false;
         }

         boolean switched = player.getInventory().getSelectedSlot() != module.heldSlot || !held.isOf(module.heldItem);
         return switched || module.mode == 2 && !module.easingOut;
      } else {
         return false;
      }
   }

   public static boolean blocks(int key) {
      CsPickaxe module = active();
      if (module != null && key >= 0 && module.inspectKey.get() == key) {
         MinecraftClient client = MinecraftClient.getInstance();
         ClientPlayerEntity player = client.player;
         return player != null && client.currentScreen == null && matches(player.getMainHandStack()) && (!module.sneakSkips.get() || !player.isSneaking());
      } else {
         return false;
      }
   }

   @Override
   public void onTick() {
      ClientPlayerEntity player = mc.player;
      if (player == null) {
         this.mode = 0;
         this.heldItem = null;
      } else {
         boolean down = this.inspectKey.isPressed();
         if (down && !this.keyDown) {
            this.pressed(player);
         }

         this.keyDown = down;
         ItemStack held = player.getMainHandStack();
         int selected = player.getInventory().getSelectedSlot();
         if (selected != this.heldSlot || !held.isOf(this.heldItem)) {
            this.heldSlot = selected;
            this.heldItem = held.getItem();
            if (this.deploy.get() && matches(held)) {
               this.start(2, held);
            } else if (this.mode != 0 && !this.easingOut) {
               this.easeOut();
            }
         } else if (this.mode != 0 && !this.easingOut) {
            if (player.handSwinging) {
               this.mode = 0;
            } else if (player.isUsingItem()) {
               this.easeOut();
            } else if (this.loopedProgress(System.nanoTime()) >= 1.0F) {
               this.mode = 0;
            }
         }
      }
   }

   public void inspectNow() {
      if (mc.player != null) {
         this.pressed(mc.player);
      }
   }

   private void pressed(ClientPlayerEntity player) {
      if (mc.currentScreen == null && !player.isSpectator()) {
         if (!this.sneakSkips.get() || !player.isSneaking()) {
            ItemStack held = player.getMainHandStack();
            if (matches(held) && !player.isUsingItem()) {
               this.start(1, held);
            }
         }
      }
   }

   private void start(int next, ItemStack held) {
      KnifeSkin skin = this.skin();
      this.clip = next == 2 ? skin.deploy : skin.inspect;
      this.clipKnife = skin;
      this.mode = next;
      this.seconds = this.clip.seconds;
      this.easingOut = false;
      this.startedAt = System.nanoTime();
      this.item = held.getItem();
   }

   private void easeOut() {
      long now = System.nanoTime();
      this.easeFrom = Math.min(this.progress(now), 1.0F);
      this.easeStartedAt = now;
      this.easingOut = true;
   }

   private float progress(long now) {
      return (float)(now - this.startedAt) / 1.0E9F / (this.seconds / (this.speed.get().intValue() / 100.0F));
   }

   private float loopedProgress(long now) {
      float progress = this.progress(now);
      if (this.mode == 1 && this.clip.loops() && !(progress < this.clip.loopExit) && this.inspectKey.isPressed()) {
         float duration = this.seconds / (this.speed.get().intValue() / 100.0F);
         long cycle = (long)((this.clip.loopExit - this.clip.loopEnter) * duration * 1.0E9F);
         if (cycle <= 0L) {
            return progress;
         }

         long over = (long)((progress - this.clip.loopExit) * duration * 1.0E9F);
         this.startedAt += (over / cycle + 1L) * cycle;
         return this.progress(now);
      } else {
         return progress;
      }
   }

   private float animate(ItemStack stack, KnifeSkin skin, long now) {
      if (this.mode == 0 || !stack.isOf(this.item)) {
         return 0.0F;
      }

      if (skin != this.clipKnife) {
         this.mode = 0;
         return 0.0F;
      }

      float weight = 1.0F;
      float progress;
      if (this.easingOut) {
         float t = (float)(now - this.easeStartedAt) / 1.0E9F / 0.15F;
         if (t >= 1.0F) {
            this.mode = 0;
            return 0.0F;
         }

         progress = this.easeFrom;
         weight = 1.0F - t * t * (3.0F - 2.0F * t);
      } else {
         progress = this.loopedProgress(now);
         if (progress >= 1.0F) {
            this.mode = 0;
            return 0.0F;
         }
      }

      this.clip.sample(progress, this.state);
      return weight;
   }

   public static void handsBegin(MatrixStack pose) {
      CsPickaxe module = active();
      if (module != null) {
         module.base.set(pose.peek().getPositionMatrix());
         module.base.invert(module.baseInverse);
         module.baseNormal.set(pose.peek().getNormalMatrix());
         module.baseKnown = true;
      }
   }

   public static boolean renderFirstPerson(
      LivingEntity holder, ItemStack stack, ItemDisplayContext context, MatrixStack pose, OrderedRenderCommandQueue queue, int light
   ) {
      CsPickaxe module = active();
      if (module == null || !matches(stack)) {
         return false;
      } else {
         return context != ItemDisplayContext.FIRST_PERSON_RIGHT_HAND && context != ItemDisplayContext.FIRST_PERSON_LEFT_HAND
            ? false
            : module.drawFirstPerson(holder, stack, context, pose, queue, light);
      }
   }

   private boolean drawFirstPerson(
      LivingEntity holder, ItemStack stack, ItemDisplayContext context, MatrixStack pose, OrderedRenderCommandQueue queue, int light
   ) {
      int side = context == ItemDisplayContext.FIRST_PERSON_LEFT_HAND ? -1 : 1;
      Arm mainArm = holder instanceof PlayerEntity player ? player.getMainArm() : Arm.RIGHT;
      boolean mainHand = mainArm == Arm.RIGHT == side > 0;
      KnifeSkin skin = this.skin();
      long now = System.nanoTime();
      float weight = mainHand ? this.animate(stack, skin, now) : 0.0F;
      float[] at = weight > 0.0F ? this.state : KnifeSkin.REST;
      boolean trailing = mainHand && this.slashTrail.get() && this.baseKnown;
      if (mainHand && !trailing) {
         this.clearTrails();
      }

      KnifeMaterial knifeMaterial = this.knifeMaterial(stack);
      pose.push();
      pose.translate(this.offsetX.get().intValue() / 100.0F * side, this.offsetY.get().intValue() / 100.0F, this.offsetZ.get().intValue() / 100.0F);
      if (side < 0) {
         pose.scale(-1.0F, 1.0F, 1.0F);
      }

      skin.draw(
         pose,
         at,
         weight,
         this.size.get().intValue() / 100.0F,
         KnifeSkin.sink(queue, light, knifeMaterial, stack.hasGlint()),
         trailing ? this.trailSample : null
      );
      pose.pop();
      if (trailing) {
         int streaks = skin.streakCount();
         Vector3f p = new Vector3f();

         for (int s = 0; s < this.trails.length; s++) {
            if (s >= streaks) {
               this.trails[s].clear();
            } else {
               for (int i = s * 6; i < s * 6 + 6; i += 3) {
                  this.baseInverse.transformPosition(this.trailSample[i], this.trailSample[i + 1], this.trailSample[i + 2], p);
                  this.trailSample[i] = p.x;
                  this.trailSample[i + 1] = p.y;
                  this.trailSample[i + 2] = p.z;
               }

               this.trails[s].add(now, this.trailSample, s * 6);
            }
         }

         float flash = this.sparkles.get() && weight > 0.0F ? skin.sparkle(at, weight) : 0.0F;
         long lifetime = this.trailLength.get().intValue() * 10000000L;
         boolean showing = flash > 0.0F;

         for (int s = 0; s < streaks && !showing; s++) {
            showing = !this.trails[s].isEmpty(now, lifetime);
         }

         if (showing) {
            skin.glow(queue, this.base, this.baseNormal, this.trails, now, lifetime, knifeMaterial.glow(), flash, this.trailSample);
         }
      }

      return true;
   }

   public static boolean renderThirdPerson(ItemStack stack, boolean left, MatrixStack pose, OrderedRenderCommandQueue queue, int light) {
      CsPickaxe module = active();
      if (module != null && module.thirdPerson.get() && matches(stack)) {
         float side = left ? -1.0F : 1.0F;
         pose.push();
         pose.translate(0.0F, 0.25F, 0.03125F);
         pose.multiply(new Quaternionf().rotationXYZ(0.0F, (float)Math.toRadians(-90.0F * side), (float)Math.toRadians(55.0F * side)));
         pose.scale(0.85F, 0.85F, 0.85F);
         pose.translate(-0.5F, -0.5F, -0.5F);
         pose.translate(0.36F, 0.36F, 0.5F);
         pose.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(45.0F));
         module.skin().drawHeld(pose, module.size.get().intValue() / 100.0F, KnifeSkin.sink(queue, light, module.knifeMaterial(stack), stack.hasGlint()));
         pose.pop();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public String getInfoString() {
      return this.knife.get().name();
   }

   public enum Knife {
      Butterfly,
      Karambit,
      Katana;
   }

   public enum Material {
      Auto,
      Diamond,
      Netherite,
      Iron,
      Golden,
      Copper,
      Stone,
      Wooden;
   }
}
