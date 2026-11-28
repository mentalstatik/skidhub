package su.catlean.api.addon;

public interface CatLeanAddonLogger {
   public abstract fun info(message: String) {
   }

   public abstract fun warn(message: String) {
   }

   public abstract fun error(message: String) {
   }

   public abstract fun error(message: String, throwable: Throwable) {
   }
}
