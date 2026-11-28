package dev.sober.util;

import dev.sober.gui.RegionMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;

public final class ShardTracker {
   private static final int OFF_MAP = Integer.MIN_VALUE;
   private ClientWorld level;
   private ClientPlayerEntity self;
   private String brand;
   private int region = Integer.MIN_VALUE;

   public boolean moved(MinecraftClient mc) {
      ClientWorld nowLevel = mc.world;
      ClientPlayerEntity nowSelf = mc.player;
      if (nowLevel != null && nowSelf != null) {
         ClientPlayNetworkHandler connection = mc.getNetworkHandler();
         String nowBrand = connection == null ? null : connection.getBrand();
         int nowRegion = region(nowLevel, nowSelf);
         boolean moved = this.level != null
            && (
               nowLevel != this.level
                  || nowSelf != this.self && !this.self.isDead()
                  || nowRegion != this.region
                  || nowBrand != null && this.brand != null && !nowBrand.equals(this.brand)
            );
         this.level = nowLevel;
         this.self = nowSelf;
         this.brand = nowBrand;
         this.region = nowRegion;
         return moved;
      } else {
         this.clear();
         return false;
      }
   }

   public void clear() {
      this.level = null;
      this.self = null;
      this.brand = null;
      this.region = Integer.MIN_VALUE;
   }

   private static int region(ClientWorld level, ClientPlayerEntity self) {
      if (level.getRegistryKey() == World.OVERWORLD && DonutUtils.onDonut()) {
         RegionMap.Region region = RegionMap.at(self.getX(), self.getZ());
         return region == null ? Integer.MIN_VALUE : region.row() * 1000 + region.col();
      } else {
         return Integer.MIN_VALUE;
      }
   }
}
