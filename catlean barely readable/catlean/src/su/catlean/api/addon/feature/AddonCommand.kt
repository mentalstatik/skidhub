package su.catlean.api.addon.feature;

public abstract class AddonCommand {
   public final val name: String

   open fun AddonCommand(var1: java.lang.String) {
      this.name = var1;
   }

   public abstract fun execute(context: AddonCommandContext): Int {
   }
}
