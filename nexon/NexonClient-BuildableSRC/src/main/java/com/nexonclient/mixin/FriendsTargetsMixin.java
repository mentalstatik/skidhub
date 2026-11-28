package com.nexonclient.mixin;

import com.nexonclient.combat.Targets;
import com.nexonclient.social.Friends;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {Targets.class},
   remap = false
)
public class FriendsTargetsMixin {
   @Inject(
      method = {"find"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private static void nexon$noFriends(Targets.Filter f, String sortBy, CallbackInfoReturnable<List<LivingEntity>> cir) {
      List<LivingEntity> in = cir.getReturnValue();
      if (in != null && !in.isEmpty()) {
         List<LivingEntity> out = new ArrayList<>(in.size());

         for (LivingEntity e : in) {
            if (!Friends.protects(e)) {
               out.add(e);
            }
         }

         if (out.size() != in.size()) {
            cir.setReturnValue(out);
         }
      }
   }
}
