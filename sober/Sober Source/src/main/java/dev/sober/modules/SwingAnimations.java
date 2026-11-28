package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class SwingAnimations extends Module {
   public final Setting<SwingAnimations.Style> style = this.add(new EnumSetting<>("Style", "How your item swings.", SwingAnimations.Style.Smooth));
   public final Setting<Integer> speed = this.add(new IntSetting("Swing Speed", "Swing speed in percent. Lower is slower and smoother.", 70, 25, 200));
   public final Setting<Integer> strength = this.add(new IntSetting("Strength", "How big the swing is, in percent.", 100, 20, 200));
   public final Setting<Boolean> noEquip = this.add(new BoolSetting("No Equip Dip", "Items don't dip down when you switch or hit.", true));
   public final Setting<Integer> scale;
   public final Setting<Integer> offsetX;
   public final Setting<Integer> offsetY;
   public final Setting<Integer> offsetZ;

   public SwingAnimations() {
      super("Swing Animations", "Custom swing animations, swing speed and item position.", Category.VISUALS);
      this.group("Item");
      this.scale = this.add(new IntSetting("Scale", "Size of the held item in percent.", 100, 40, 160));
      this.offsetX = this.add(new IntSetting("Offset X", "Moves the item left or right.", 0, -60, 60));
      this.offsetY = this.add(new IntSetting("Offset Y", "Moves the item up or down.", 0, -60, 60));
      this.offsetZ = this.add(new IntSetting("Offset Z", "Moves the item closer or further away.", 0, -60, 60));
   }

   public int duration(int vanilla) {
      return Math.max(1, Math.round(vanilla * 100.0F / this.speed.get().intValue()));
   }

   public void offset(MatrixStack matrices) {
      matrices.translate(this.offsetX.get().intValue() * 0.01F, this.offsetY.get().intValue() * 0.01F, this.offsetZ.get().intValue() * 0.01F);
      float s = this.scale.get().intValue() / 100.0F;
      if (s != 1.0F) {
         matrices.scale(s, s, s);
      }
   }

   public boolean swing(MatrixStack matrices, float progress, int side) {
      SwingAnimations.Style current = this.style.get();
      if (current == SwingAnimations.Style.Vanilla) {
         return false;
      }

      float k = this.strength.get().intValue() / 100.0F;
      float root = MathHelper.sin(MathHelper.sqrt(progress) * (float) Math.PI);
      float sine = MathHelper.sin(progress * (float) Math.PI);
      float eased = MathHelper.sin(progress * progress * (float) Math.PI);
      switch (current) {
         case Smooth:
            matrices.translate(side * -0.25F * root * k, 0.12F * MathHelper.sin(MathHelper.sqrt(progress) * (float) (Math.PI * 2)) * k, -0.12F * sine * k);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * (45.0F - 14.0F * eased * k)));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * root * -14.0F * k));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(root * -58.0F * k));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * -45.0F));
            break;
         case Slide:
            matrices.translate(side * 0.05F, 0.08F * k, -0.04F);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * 45.0F));
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * root * -10.0F * k));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(root * -35.0F * k));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * -45.0F));
            matrices.translate(0.0F, -0.25F * root * k, 0.0F);
            break;
         case Stab:
            matrices.translate(side * -0.08F * root * k, 0.04F * root * k, -0.45F * root * k);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-18.0F * root * k));
            break;
         case Spin:
            matrices.translate(side * -0.1F * root * k, 0.05F * root * k, -0.1F * sine * k);
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * -360.0F * progress));
            break;
         case Swirl:
            matrices.translate(side * -0.15F * root * k, 0.08F * root * k, -0.1F * sine * k);
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * -360.0F * progress));
            break;
         case Chop:
            matrices.translate(0.0F, 0.18F * root * k, -0.08F * sine * k);
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-95.0F * root * k));
            break;
         default:
            return false;
      }

      return true;
   }

   @Override
   public String getInfoString() {
      return this.style.get().name();
   }

   public enum Style {
      Vanilla,
      Smooth,
      Slide,
      Stab,
      Spin,
      Swirl,
      Chop;
   }
}
