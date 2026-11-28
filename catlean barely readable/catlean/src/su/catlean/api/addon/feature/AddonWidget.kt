package su.catlean.api.addon.feature;

public abstract class AddonWidget {
   public final val id: String
   public final val settings: AddonSettings

   open fun AddonWidget(var1: java.lang.String) {
      this.id = var1;
      this.settings = new AddonSettings();
   }

   public abstract fun render(context: AddonWidgetContext) {
   }

   public open fun update() {
   }
}
