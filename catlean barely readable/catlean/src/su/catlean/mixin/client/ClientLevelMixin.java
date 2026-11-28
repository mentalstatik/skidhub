package su.catlean.mixin.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.world.AfterEntityRemove;
import su.catlean.event.events.world.AfterEntitySpawn;
import su.catlean.event.events.world.EntityRemove;
import su.catlean.event.events.world.EntitySpawn;
import su.catlean.mixin.accessors.ClientLevelAccessor;

@Mixin({ClientLevel.class})
public class ClientLevelMixin {
   public ClientLevelMixin() {
   }

   @Inject(
      method = {"addEntity"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void addEntityHook(Entity var1, CallbackInfo var2) {
      if (EntitySpawn.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"addEntity"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void addEntityHookPost(Entity var1, CallbackInfo var2) {
      if (AfterEntitySpawn.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"removeEntity"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void removeEntityHook(int var1, RemovalReason var2, CallbackInfo var3) {
      ClientLevel clientlevel = (ClientLevel)this;
      if (clientlevel != null && EntityRemove.INSTANCE.call((Entity)((ClientLevelAccessor)clientlevel).iGetEntityLookup().getEntityGetter().get(var1))) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"removeEntity"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void removeEntityHookPost(int var1, RemovalReason var2, CallbackInfo var3) {
      ClientLevel clientlevel = (ClientLevel)this;
      if (clientlevel != null && AfterEntityRemove.INSTANCE.call((Entity)((ClientLevelAccessor)clientlevel).iGetEntityLookup().getEntityGetter().get(var1))) {
         var3.cancel();
      }
   }
}
