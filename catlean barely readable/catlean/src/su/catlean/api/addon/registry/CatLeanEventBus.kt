package su.catlean.api.addon.registry;

public interface CatLeanEventBus {
   public abstract fun subscribe(listener: Any) {
   }

   public abstract fun unsubscribe(listener: Any) {
   }

   public abstract fun post(event: Any) {
   }
}
