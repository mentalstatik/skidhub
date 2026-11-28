package water.client.mixin;

import net.minecraft.registry.entry.RegistryEntry.Reference;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(Reference.class)
public interface RegistryEntryReferenceMixin<T> {
  @Invoker("setValue")
  void waterclient_bindValue(T value2);
}
