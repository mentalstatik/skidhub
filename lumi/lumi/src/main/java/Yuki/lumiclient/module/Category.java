package Yuki.lumiclient.module;

public enum Category {
   COMBAT("Combat", "visuals"),
   MISC("Misc", "misc"),
   RENDER("Render", "render"),
   VISUALS("Visuals", "visuals"),
   CLIENT("Client", "hud");

   private final String displayName;
   private final String iconId;

   private Category(String displayName, String iconId) {
      this.displayName = displayName;
      this.iconId = iconId;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getIconId() {
      return this.iconId;
   }

   private static Category[] $values() {
      return new Category[]{COMBAT, MISC, RENDER, VISUALS, CLIENT};
   }

   // $FF: synthetic method
   private static Category[] $values$() {
      return new Category[]{COMBAT, MISC, RENDER, VISUALS, CLIENT};
   }
}
