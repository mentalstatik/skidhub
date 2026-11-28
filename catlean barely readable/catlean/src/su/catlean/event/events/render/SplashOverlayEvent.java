package su.catlean.event.events.render;

import java.util.Optional;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.server.packs.resources.ReloadInstance;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SplashOverlayEvent extends Event {
   @NotNull
   public static final SplashOverlayEvent INSTANCE = new SplashOverlayEvent();
   private static boolean reloading;
   private static float progress;
   private static long reloadCompleteTime = -1L;
   private static long reloadStartTime = -1L;
   @Nullable
   private static ReloadInstance reload;
   @Nullable
   private static Consumer<Optional<Throwable>> exceptionHandler;
   @Nullable
   private static GuiGraphicsExtractor context;

   private SplashOverlayEvent() {
   }

   public final boolean getReloading() {
      return reloading;
   }

   public final void setReloading(boolean var1) {
      reloading = var1;
   }

   public final float getProgress() {
      return progress;
   }

   public final void setProgress(float var1) {
      progress = var1;
   }

   public final long getReloadCompleteTime() {
      return reloadCompleteTime;
   }

   public final void setReloadCompleteTime(long var1) {
      reloadCompleteTime = var1;
   }

   public final long getReloadStartTime() {
      return reloadStartTime;
   }

   public final void setReloadStartTime(long var1) {
      reloadStartTime = var1;
   }

   @Nullable
   public final ReloadInstance getReload() {
      return reload;
   }

   public final void setReload(@Nullable ReloadInstance var1) {
      reload = var1;
   }

   @Nullable
   public final Consumer<Optional<Throwable>> getExceptionHandler() {
      return exceptionHandler;
   }

   public final void setExceptionHandler(@Nullable Consumer<Optional<Throwable>> var1) {
      exceptionHandler = var1;
   }

   @Nullable
   public final GuiGraphicsExtractor getContext() {
      return context;
   }

   public final void setContext(@Nullable GuiGraphicsExtractor var1) {
      context = var1;
   }

   public final boolean call(
      @NotNull GuiGraphicsExtractor var1,
      boolean var2,
      float var3,
      long var4,
      long var6,
      @Nullable ReloadInstance var8,
      @Nullable Consumer<Optional<Throwable>> var9
   ) {
      Intrinsics.checkNotNullParameter(var1, "context");
      context = var1;
      reloading = var2;
      progress = var3;
      reloadCompleteTime = var4;
      reloadStartTime = var6;
      reload = var8;
      exceptionHandler = var9;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
