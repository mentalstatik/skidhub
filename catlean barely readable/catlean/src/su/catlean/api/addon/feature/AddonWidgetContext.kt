package su.catlean.api.addon.feature;

public interface AddonWidgetContext {
   public abstract fun drawSingleLine(text: String) {
   }

   public abstract fun setBounds(width: Float, height: Float) {
   }
}
