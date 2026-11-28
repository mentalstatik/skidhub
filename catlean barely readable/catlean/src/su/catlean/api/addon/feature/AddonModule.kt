package su.catlean.api.addon.feature;

public abstract class AddonModule {
   public final val id: String
   public final val categoryId: String
   public final val aliases: List<String>
   public final val settings: AddonSettings

   open fun AddonModule(var1: java.lang.String, var2: java.lang.String, var3: MutableList<java.lang.String>) {
      this.id = var1;
      this.categoryId = var2;
      this.aliases = var3;
      this.settings = new AddonSettings();
   }

   protected fun setting(id: String, defaultValue: Boolean): AddonSetting<Boolean> {
      return this.settings.boolean(var1, var2);
   }

   protected fun setting(id: String, defaultValue: Int, range: IntRange): AddonSetting<Int> {
      return this.settings.int(var1, var2, var3);
   }

   protected fun setting(id: String, defaultValue: Float, range: ClosedFloatingPointRange<Float>): AddonSetting<Float> {
      return this.settings.float(var1, var2, var3);
   }

   protected fun setting(id: String, defaultValue: String): AddonSetting<String> {
      return this.settings.string(var1, var2);
   }

   protected fun <E : Enum<E>> setting(id: String, defaultValue: E): AddonSetting<E> {
      return this.settings.enum(var1, var2);
   }

   public open fun onEnable() {
   }

   public open fun onDisable() {
   }

   public open fun onPlayerUpdate() {
   }
}
