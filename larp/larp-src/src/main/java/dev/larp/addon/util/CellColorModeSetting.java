package dev.larp.addon.util;

import dev.larp.addon.hud.RegionMap;
import java.util.function.Consumer;
import meteordevelopment.meteorclient.settings.EnumSetting;
import meteordevelopment.meteorclient.settings.IVisible;

public class CellColorModeSetting extends EnumSetting<CellColorMode> {
   public CellColorModeSetting(RegionMap var1, String var2, String var3, CellColorMode var4, Consumer var5, Consumer var6, IVisible var7) {
      super(var2, var3, var4, var5, var6, var7);
   }

   protected CellColorMode parseImpl(String var1) {
      return CellColorMode.parse(var1);
   }
}
