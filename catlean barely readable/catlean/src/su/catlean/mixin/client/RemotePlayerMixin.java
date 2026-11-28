package su.catlean.mixin.client;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import su.catlean.interfaces.Resolvable;

@Mixin({RemotePlayer.class})
public class RemotePlayerMixin extends AbstractClientPlayer implements Resolvable {
   @Unique
   private Vec3 cachePosition = Vec3.ZERO;

   public RemotePlayerMixin(ClientLevel var1, GameProfile var2) {
      super(var1, var2);
   }

   @Override
   public void savePosition(Vec3 var1) {
      this.cachePosition = var1;
   }

   @Override
   public Vec3 getSavedPosition() {
      return this.cachePosition;
   }
}
