package dev.sober.module;

import dev.sober.render.Render3D;
import dev.sober.setting.Setting;
import dev.sober.util.Chat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;

public abstract class Module {
   protected static MinecraftClient mc = MinecraftClient.getInstance();
   public final String name;
   public final String description;
   public final Category category;
   private final List<Setting<?>> settings = new ArrayList<>();
   private String currentGroup = "General";
   private boolean enabled;
   private int key = -1;
   private long enabledAt;

   public static void bindClient() {
      if (mc == null) {
         mc = MinecraftClient.getInstance();
      }
   }

   protected Module(String name, String description, Category category) {
      this.name = name;
      this.description = description;
      this.category = category;
   }

   protected void group(String name) {
      this.currentGroup = name;
   }

   protected <T> Setting<T> add(Setting<T> setting) {
      setting.setGroup(this.currentGroup);
      this.settings.add(setting);
      return setting;
   }

   public List<Setting<?>> getSettings() {
      return Collections.unmodifiableList(this.settings);
   }

   public boolean isActive() {
      return this.enabled;
   }

   public void toggle() {
      this.setEnabled(!this.enabled);
   }

   public void setEnabled(boolean enabled) {
      if (this.enabled != enabled) {
         this.enabled = enabled;
         if (enabled) {
            this.enabledAt = System.currentTimeMillis();
            this.onEnable();
         } else {
            this.onDisable();
         }
      }
   }

   public float fadeIn() {
      float t = Math.min(1.0F, (float)(System.currentTimeMillis() - this.enabledAt) / 600.0F);
      float f = 1.0F - t;
      return 1.0F - f * f * f;
   }

   public void setEnabledSilently(boolean enabled) {
      this.enabled = enabled;
   }

   public int getKey() {
      return this.key;
   }

   public void setKey(int key) {
      this.key = key;
   }

   public String getInfoString() {
      return null;
   }

   public boolean showInHud() {
      return true;
   }

   public boolean bindable() {
      return true;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void onTick() {
   }

   public void onRender(Render3D renderer) {
   }

   public void onChunkLoad(WorldChunk chunk) {
   }

   public void onBlockUpdate(BlockPos pos, BlockState oldState, BlockState newState) {
   }

   public void onGameLeft() {
   }

   public boolean onEntitySpawn(EntitySpawnS2CPacket packet) {
      return false;
   }

   protected void info(String message, Object... args) {
      Chat.info(this.name, String.format(message, args));
   }

   protected void warning(String message, Object... args) {
      Chat.warning(this.name, String.format(message, args));
   }

   protected void error(String message, Object... args) {
      Chat.error(this.name, String.format(message, args));
   }
}
