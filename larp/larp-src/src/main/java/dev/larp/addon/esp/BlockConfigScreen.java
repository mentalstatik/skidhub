package dev.larp.addon.esp;

import meteordevelopment.meteorclient.gui.GuiTheme;
import meteordevelopment.meteorclient.gui.WindowScreen;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.BlockDataSetting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.ColorSetting;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.GenericSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.Settings;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.meteorclient.utils.render.color.SettingColor;
import net.minecraft.block.Block;

class BlockConfigScreen extends WindowScreen {
   private final BlockConfig blockData;
   private final Setting<?> setting;
   private final Runnable firstChangeConsumer;

   private BlockConfigScreen(GuiTheme var1, BlockConfig var2, Setting<?> var3, Runnable var4) {
      super(var1, "Configure Block");
      this.blockData = var2;
      this.setting = var3;
      this.firstChangeConsumer = var4;
   }

   public BlockConfigScreen(GuiTheme var1, BlockConfig var2, GenericSetting<BlockConfig> var3) {
      this(var1, var2, var3, null);
   }

   public BlockConfigScreen(GuiTheme var1, BlockConfig var2, Block var3, BlockDataSetting<BlockConfig> var4) {
      this(var1, var2, var4, () -> var4.get().put(var3, var2));
   }

   @Override
   public void initWidgets() {
      Settings var1 = new Settings();
      SettingGroup var13 = var1.getDefaultGroup();
      SettingGroup var15 = var1.createGroup("Tracer");
      EnumSetting var44 = ((Builder)((Builder)((Builder)((Builder)((Builder)new Builder().name("shape-mode")).description("How the shape is rendered."))
                  .defaultValue(ShapeMode.Lines))
               .onModuleActivated(var1x -> ((Setting)var1x).set(this.blockData.shapeMode)))
            .onChanged(var1x -> {
               if (this.blockData.shapeMode != var1x) {
                  this.blockData.shapeMode = (ShapeMode)var1x;
                  this.onChanged();
               }
            }))
         .build();
      var13.add(var44);
      ColorSetting var55 = new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
         .name("line-color")
         .description("Color of lines.")
         .defaultValue(new SettingColor(0, 255, 200))
         .onModuleActivated(var1x -> var1x.get().set((Color)this.blockData.lineColor))
         .onChanged(var1x -> {
            if (!this.blockData.lineColor.equals(var1x)) {
               this.blockData.lineColor.set((Color)var1x);
               this.onChanged();
            }
         })
         .build();
      var13.add(var55);
      ColorSetting var66 = new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
         .name("side-color")
         .description("Color of sides.")
         .defaultValue(new SettingColor(0, 255, 200, 25))
         .onModuleActivated(var1x -> var1x.get().set((Color)this.blockData.sideColor))
         .onChanged(var1x -> {
            if (!this.blockData.sideColor.equals(var1x)) {
               this.blockData.sideColor.set((Color)var1x);
               this.onChanged();
            }
         })
         .build();
      var13.add(var66);
      BoolSetting var78 = new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
         .name("tracer")
         .description("If tracer line is allowed to this block.")
         .defaultValue(true)
         .onModuleActivated(var1x -> {
            Boolean var7x = this.blockData.tracer;
            var1x.set(var7x);
         })
         .onChanged(var1x -> {
            if (this.blockData.tracer != var1x) {
               this.blockData.tracer = var1x;
               this.onChanged();
            }
         })
         .build();
      var15.add(var78);
      ColorSetting var89 = new meteordevelopment.meteorclient.settings.ColorSetting.Builder()
         .name("tracer-color")
         .description("Color of tracer line.")
         .defaultValue(new SettingColor(0, 255, 200, 125))
         .onModuleActivated(var1x -> var1x.get().set((Color)this.blockData.tracerColor))
         .onChanged(var1x -> {
            if (!this.blockData.tracerColor.equals(var1x)) {
               this.blockData.tracerColor.set((Color)var1x);
               this.onChanged();
            }
         })
         .build();
      var15.add(var89);
      var1.onActivated();
      WWidget var92 = this.theme.settings(var1);
      this.add(var92).expandX();
   }

   private void onChanged() {
      if (!this.blockData.isChanged() && this.firstChangeConsumer != null) {
         this.firstChangeConsumer.run();
      }

      this.setting.onChanged();
      this.blockData.changed();
   }
}
