package dev.larp.addon.esp;

import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.WidgetScreen;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BlockDataSetting;
import meteordevelopment.meteorclient.settings.GenericSetting;
import meteordevelopment.meteorclient.settings.IBlockData;
import meteordevelopment.meteorclient.settings.IGeneric;
import meteordevelopment.meteorclient.utils.misc.IChangeable;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.block.Block;
import net.minecraft.nbt.NbtCompound;

public class BlockConfig implements IBlockData<BlockConfig>, IGeneric<BlockConfig>, IChangeable {
   public ShapeMode shapeMode;
   public SettingColor lineColor;
   public SettingColor sideColor;
   public boolean tracer;
   public SettingColor tracerColor;
   private boolean changed;

   public BlockConfig(ShapeMode var1, SettingColor var2, SettingColor var3, boolean var4, SettingColor var5) {
      this.shapeMode = var1;
      this.lineColor = var2;
      this.sideColor = var3;
      this.tracer = var4;
      this.tracerColor = var5;
   }

   public BlockConfig set(BlockConfig var1) {
      this.shapeMode = var1.shapeMode;
      this.lineColor.set((Color)var1.lineColor);
      this.sideColor.set((Color)var1.sideColor);
      boolean var22 = var1.tracer;
      this.tracer = var22;
      this.tracerColor.set((Color)var1.tracerColor);
      boolean var26 = var1.changed;
      this.changed = var26;
      return this;
   }

   public BlockConfig copy() {
      ShapeMode var7 = this.shapeMode;
      SettingColor var3 = new SettingColor(this.lineColor);
      SettingColor var8 = new SettingColor(this.sideColor);
      boolean var11 = this.tracer;
      SettingColor var13 = new SettingColor(this.tracerColor);
      return new BlockConfig(var7, var3, var8, var11, var13);
   }

   public void changed() {
      this.changed = true;
   }

   @Override
   public WidgetScreen createScreen(GuiTheme var1, GenericSetting<BlockConfig> var2) {
      return new BlockConfigScreen(var1, this, var2);
   }

   @Override
   public WidgetScreen createScreen(GuiTheme var1, Block var2, BlockDataSetting<BlockConfig> var3) {
      return new BlockConfigScreen(var1, this, var2, var3);
   }

   @Override
   public boolean isChanged() {
      return this.changed;
   }

   public void tickRainbow() {
      this.lineColor.update();
      this.sideColor.update();
      this.tracerColor.update();
   }

   public BlockConfig fromTag(NbtCompound var1) {
      ShapeMode var20 = ShapeMode.valueOf(var1.getString("shapeMode", ""));
      this.shapeMode = var20;
      this.lineColor.fromTag(var1.getCompoundOrEmpty("lineColor"));
      this.sideColor.fromTag(var1.getCompoundOrEmpty("sideColor"));
      boolean var26 = var1.getBoolean("tracer", false);
      this.tracer = var26;
      this.tracerColor.fromTag(var1.getCompoundOrEmpty("tracerColor"));
      boolean var30 = var1.getBoolean("changed", false);
      this.changed = var30;
      return this;
   }

   @Override
   public NbtCompound toTag() {
      NbtCompound var1 = new NbtCompound();
      String var30 = this.shapeMode.name();
      var1.putString("shapeMode", var30);
      NbtCompound var34 = this.lineColor.toTag();
      var1.put("lineColor", var34);
      NbtCompound var38 = this.sideColor.toTag();
      var1.put("sideColor", var38);
      boolean var41 = this.tracer;
      var1.putBoolean("tracer", var41);
      NbtCompound var45 = this.tracerColor.toTag();
      var1.put("tracerColor", var45);
      boolean var48 = this.changed;
      var1.putBoolean("changed", var48);
      return var1;
   }
}
