package com.nexonclient.modules.visuals;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

public class FakeMediaModule extends Module {
   public static final Identifier FONT = Identifier.of("nexonclient", "media");
   public static final String ICON = "\ue900";
   private static final Style ICON_STYLE = Style.EMPTY.withFont(new Font(FONT)).withColor(Formatting.WHITE);
   private static FakeMediaModule instance;
   public final StringSetting name = this.addSetting(new StringSetting("Name", "Shown with the camera instead of your own name. Empty keeps your name.", ""));

   public FakeMediaModule() {
      super("Fake Media", "VISUALS", "Wear the media camera above your head, under a name you choose. Only you see it.");
      instance = this;
   }

   public static boolean active() {
      return instance != null && instance.isEnabled();
   }

   public static Text iconText() {
      return Text.literal("\ue900").setStyle(ICON_STYLE);
   }

   public static String customName() {
      String n = instance == null ? null : instance.name.get();
      return n == null ? "" : n.trim();
   }

   public static Text decorate(Text name) {
      String custom = customName();
      return badge((Text)(custom.isEmpty() ? name : Text.literal(custom)));
   }

   public static Text badge(Text name) {
      return Text.empty().append(iconText()).append(name);
   }
}
