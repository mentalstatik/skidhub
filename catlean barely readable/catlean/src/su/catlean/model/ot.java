package su.catlean.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class ot {
   private ot() {
   }

   @NotNull
   public final KSerializer a() {
      return this.q();
   }

   private final KSerializer q() {
      return (KSerializer)sw.T().getValue();
   }

   public ot(DefaultConstructorMarker var1) {
      this();
   }
}
