package su.catlean.api.addon.registry;

import su.catlean.Category
import su.catlean.SubCategory
import su.catlean.api.addon.feature.AddonAuraRotation
import su.catlean.api.addon.feature.AddonCommand
import su.catlean.api.addon.feature.AddonModule
import su.catlean.api.addon.feature.AddonWidget
public interface CatLeanRegistry {
   public abstract fun registerCategory(category: Category) {
   }

   public abstract fun registerModule(module: AddonModule) {
   }

   public abstract fun registerCommand(command: AddonCommand) {
   }

   public abstract fun registerWidget(widget: AddonWidget) {
   }

   public abstract fun registerAuraRotation(rotation: AddonAuraRotation) {
   }

   public abstract fun category(id: String): Category? {
   }

   public abstract fun subCategory(id: String): SubCategory? {
   }
}
