package su.catlean.api.addon;

import su.catlean.api.addon.registry.CatLeanEventBus
import su.catlean.api.addon.registry.CatLeanRegistry
public interface CatLeanApi {
   public val registry: CatLeanRegistry
   public val events: CatLeanEventBus

   public abstract fun logger(name: String): CatLeanAddonLogger {
   }
}
