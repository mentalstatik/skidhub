package su.catlean.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

public final class d9 {
   private d9() {
   }

   @NotNull
   public final KSerializer L() {
      return this.q();
   }

   private final KSerializer q() {
      return (KSerializer)md.V().getValue();
   }

   public d9(DefaultConstructorMarker var1) {
      this();
   }
}
