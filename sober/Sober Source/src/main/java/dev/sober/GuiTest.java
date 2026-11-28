package dev.sober;

import dev.sober.gui.MenuKit;
import dev.sober.gui.PanelScreen;
import dev.sober.gui.VanishAlert;
import dev.sober.module.Module;
import dev.sober.modules.AntiCheat;
import dev.sober.modules.AutoRespawn;
import dev.sober.modules.ClickGui;
import dev.sober.modules.CsPickaxe;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dev.sober.modules.Hud;
import dev.sober.modules.InventoryHud;
import dev.sober.modules.JumpCircles;
import dev.sober.modules.MediaHider;
import dev.sober.modules.RegionMap;
import dev.sober.modules.Sky;
import dev.sober.modules.SusChunk;
import dev.sober.modules.Zoom;
import dev.sober.setting.Setting;
import dev.sober.setting.lite.BooleanSetting;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.lang.reflect.Field;
import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.Entry;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.resource.DataConfiguration;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.util.Hand;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.WorldPresets;
import net.minecraft.world.level.LevelInfo;
import net.minecraft.world.rule.GameRules;

final class GuiTest {
   private static int menuTicks;
   private static int worldTicks;
   private static boolean creating;

   private GuiTest() {
   }

   static void register() {
      ClientTickEvents.END_CLIENT_TICK.register(GuiTest::tick);
   }

   private static void tick(MinecraftClient client) {
      if (client.world != null && client.player != null) {
         worldTicks++;
         if (worldTicks == 20) {
            setUp(client);
         }

         if (worldTicks > 20 && worldTicks < 90 && client.currentScreen != null) {
            client.setScreen(null);
         }

         if (worldTicks == 30) {
            double dx = 40.0 - client.player.getX();
            double dz = -30.0 - client.player.getZ();
            client.player.setYaw((float)Math.toDegrees(Math.atan2(-dx, dz)) + 25.0F);
            client.player.setPitch(-12.0F);
         }

         if (worldTicks == 90) {
            shot(client, "hud_world.png");
         }

         if (worldTicks == 95) {
            client.setScreen(MenuKit.menu());
         }

         if (worldTicks == 128) {
            shot(client, "click_gui.png");
         }

         if (worldTicks == 129 && client.currentScreen instanceof PanelScreen panel) {
            panel.openSettings(SoberClient.MODULES.get(Freecam.class));
         }

         if (worldTicks == 140) {
            shot(client, "panel_drawer.png");
         }

         if (worldTicks == 141 && client.currentScreen instanceof PanelScreen panel) {
            panel.openSettingsTab();
         }

         if (worldTicks == 152) {
            shot(client, "panel_settings.png");
         }

         if (worldTicks == 153) {
            ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
            gui.panelScale.set(125);
            gui.panelWidth.set(92);
            gui.panelHeight.set(88);
            if (client.currentScreen instanceof PanelScreen panel) {
               panel.openSettings(SoberClient.MODULES.get(Freecam.class));
            }
         }

         if (worldTicks == 158) {
            shot(client, "panel_big.png");
         }

         if (worldTicks == 160) {
            ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
            gui.panelScale.reset();
            gui.panelWidth.reset();
            gui.panelHeight.reset();
            client.setScreen(null);
            VanishAlert.watching(UUID.randomUUID(), "TestStaff", 0);
         }

         if (worldTicks == 175) {
            shot(client, "vanish_alert.png");
         }

         if (worldTicks == 200) {
            enable(Freelook.class);
         }

         if (worldTicks == 204) {
            shot(client, "freelook_enter.png");
         }

         if (worldTicks == 216) {
            shot(client, "freelook_on.png");
         }

         if (worldTicks == 240) {
            SoberClient.MODULES.get(Freelook.class).setEnabled(false);
         }

         if (worldTicks == 243) {
            shot(client, "freelook_exit.png");
         }

         if (worldTicks >= 250 && worldTicks <= 262) {
            susChunks(client);
         }

         if (worldTicks == 262) {
            shot(client, "sus_chunks.png");
         }

         if (worldTicks == 264) {
            enable(Freecam.class);
         }

         if (worldTicks == 270) {
            shot(client, "freecam_hint.png");
         }

         if (worldTicks == 271) {
            SoberClient.MODULES.get(Freecam.class).setEnabled(false);
         }

         if (worldTicks == 272) {
            SoberClient.MODULES.get(SusChunk.class).setEnabled(false);
            int slot = client.player.getInventory().getSelectedSlot();
            client.interactionManager.clickCreativeStack(new ItemStack(Items.DIAMOND_PICKAXE), 36 + slot);
            client.player.getInventory().setStack(slot, new ItemStack(Items.DIAMOND_PICKAXE));
            client.player.setPitch(10.0F);
            enable(CsPickaxe.class);
         }

         if (worldTicks == 296) {
            shot(client, "cs_pickaxe.png");
         }

         if (worldTicks == 298) {
            SoberClient.MODULES.get(CsPickaxe.class).inspectNow();
         }

         if (worldTicks == 306) {
            shot(client, "cs_inspect_1.png");
         }

         if (worldTicks == 316) {
            shot(client, "cs_inspect_2.png");
         }

         if (worldTicks == 330) {
            shot(client, "cs_inspect_3.png");
         }

         if (worldTicks == 338) {
            client.player.swingHand(Hand.MAIN_HAND);
         }

         if (worldTicks == 340) {
            shot(client, "cs_hit.png");
         }

         if (worldTicks == 345) {
            client.options.setPerspective(Perspective.THIRD_PERSON_FRONT);
         }

         if (worldTicks == 352) {
            shot(client, "cs_third.png");
         }

         if (worldTicks == 353) {
            client.options.setPerspective(Perspective.FIRST_PERSON);
         }

         if (worldTicks == 356 || worldTicks == 380) {
            client.player.getInventory().setSelectedSlot(1);
         }

         if (worldTicks == 360 || worldTicks == 384) {
            client.player.getInventory().setSelectedSlot(0);
         }

         if (worldTicks == 361) {
            shot(client, "deploy_a1.png");
         }

         if (worldTicks == 363) {
            shot(client, "deploy_a2.png");
         }

         if (worldTicks == 366) {
            shot(client, "deploy_a3.png");
         }

         if (worldTicks == 370) {
            shot(client, "deploy_a4.png");
         }

         if (worldTicks == 386) {
            shot(client, "deploy_b1.png");
         }

         if (worldTicks == 389) {
            shot(client, "deploy_b2.png");
         }

         if (worldTicks == 392) {
            client.player.setPitch(72.0F);
         }

         if (worldTicks == 394) {
            client.player.jump();
         }

         if (worldTicks == 400) {
            shot(client, "jump_circle.png");
         }

         if (worldTicks == 402) {
            client.player.setPitch(-5.0F);
            zoom(true);
         }

         if (worldTicks == 418) {
            shot(client, "zoom.png");
         }

         if (worldTicks == 419) {
            zoom(false);
         }

         if (worldTicks == 424) {
            enable(AutoRespawn.class);
            client.player.networkHandler.sendChatCommand("gamemode survival");
         }

         if (worldTicks == 430) {
            client.player.networkHandler.sendChatCommand("kill");
         }

         if (worldTicks == 434) {
            SoberClient.LOG
               .info(
                  "GUI test: dead={} screen={}",
                  client.player.isDead(),
                  client.currentScreen == null ? "none" : client.currentScreen.getClass().getSimpleName()
               );
         }

         if (worldTicks == 460) {
            SoberClient.LOG
               .info(
                  "GUI test: after Auto Respawn alive={} health={} screen={}",
                  new Object[]{
                     client.player.isAlive(),
                     client.player.getHealth(),
                     client.currentScreen == null ? "none" : client.currentScreen.getClass().getSimpleName()
                  }
               );
            shot(client, "auto_respawn.png");
         }

         if (worldTicks == 462) {
            enable(MediaHider.class);
            client.setScreen(new InventoryScreen(client.player));
         }

         if (worldTicks == 470) {
            shot(client, "media_hider.png");
         }

         if (worldTicks == 474) {
            client.scheduleStop();
         }
      } else {
         if (!creating && client.currentScreen != null && client.getOverlay() == null) {
            menuTicks++;
            if (menuTicks == 80) {
               shot(client, "start_menu.png");
            }

            if (menuTicks == 90) {
               openMultiplayer(client);
            }

            if (menuTicks == 150 && client.currentScreen instanceof MultiplayerScreen mp) {
               select(mp);
            }

            if (menuTicks == 175) {
               shot(client, "multiplayer.png");
            }

            if (menuTicks == 190) {
               creating = true;
               createWorld(client);
            }
         }
      }
   }

   private static void zoom(boolean on) {
      Zoom zoom = SoberClient.MODULES.get(Zoom.class);

      try {
         Field mode = Zoom.class.getDeclaredField("mode");
         mode.setAccessible(true);
         ((Setting)mode.get(zoom)).set(on ? Zoom.Mode.Toggle : Zoom.Mode.Hold);
         Field toggled = Zoom.class.getDeclaredField("toggled");
         toggled.setAccessible(true);
         toggled.setBoolean(zoom, on);
      } catch (ReflectiveOperationException e) {
         SoberClient.LOG.error("GUI test: could not zoom", e);
      }
   }

   private static void susChunks(MinecraftClient client) {
      SusChunk sus = SoberClient.MODULES.get(SusChunk.class);
      if (sus != null) {
         if (!sus.isActive()) {
            sus.setEnabled(true);
         }

         client.player.setPitch(35.0F);

         try {
            Field follow = SusChunk.class.getDeclaredField("followHeight");
            follow.setAccessible(true);
            ((BooleanSetting)follow.get(sus)).set(true);
            LongOpenHashSet chunks = new LongOpenHashSet();
            ChunkPos center = client.player.getChunkPos();

            for (int x = -3; x <= 3; x++) {
               for (int z = -3; z <= 3; z++) {
                  if ((x + z & 1) == 0 || Math.abs(x) + Math.abs(z) < 3) {
                     chunks.add(ChunkPos.toLong(center.x + x, center.z + z));
                  }
               }
            }

            Field primary = SusChunk.class.getDeclaredField("primary");
            primary.setAccessible(true);
            primary.set(sus, chunks);
         } catch (ReflectiveOperationException e) {
            SoberClient.LOG.error("GUI test: could not fill SusChunks", e);
         }
      }
   }

   private static void openMultiplayer(MinecraftClient client) {
      client.options.skipMultiplayerWarning = true;
      ServerList list = new ServerList(client);
      list.loadFile();
      if (list.size() == 0) {
         String[][] servers = new String[][]{
            {"DonutSMP", "127.0.0.1:25601"}, {"Hypixel", "127.0.0.1:25602"}, {"Mein SMP", "127.0.0.1:25603"}, {"Test Server", "127.0.0.1:25604"}
         };

         for (String[] s : servers) {
            list.add(new ServerInfo(s[0], s[1], ServerType.OTHER), false);
         }

         list.saveFile();
      }

      client.setScreen(new MultiplayerScreen(client.currentScreen));
   }

   private static void select(MultiplayerScreen screen) {
      try {
         Field field = MultiplayerScreen.class.getDeclaredField("serverListWidget");
         field.setAccessible(true);
         MultiplayerServerListWidget widget = (MultiplayerServerListWidget)field.get(screen);
         if (!widget.children().isEmpty()) {
            widget.setSelected((Entry)widget.children().get(0));
         }
      } catch (ReflectiveOperationException e) {
         SoberClient.LOG.error("GUI test: could not select a server", e);
      }
   }

   private static void createWorld(MinecraftClient client) {
      String name = "SoberTest" + System.currentTimeMillis() % 100000L;
      LevelInfo info = new LevelInfo(
         name, GameMode.CREATIVE, false, Difficulty.PEACEFUL, true, new GameRules(FeatureFlags.DEFAULT_ENABLED_FEATURES), DataConfiguration.SAFE_MODE
      );
      client.createIntegratedServerLoader()
         .createAndStart(name, info, GeneratorOptions.createTestWorld(), WorldPresets::createTestOptions, client.currentScreen);
   }

   private static void setUp(MinecraftClient client) {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      hud.setEnabled(true);
      hud.keystrokes.set(true);
      hud.keysBackground.set(true);
      enable(InventoryHud.class);
      enable(JumpCircles.class);
      enable(RegionMap.class);
      AntiCheat ac = SoberClient.MODULES.get(AntiCheat.class);

      try {
         Field feed = AntiCheat.class.getDeclaredField("feedUrl");
         feed.setAccessible(true);
         ((Setting)feed.get(ac)).set(System.getProperty("sober.guitest.feed", "http://127.0.0.1:8765/api.json"));
      } catch (ReflectiveOperationException e) {
         SoberClient.LOG.error("GUI test: could not set the feed", e);
      }

      ac.setEnabled(true);
      String skyMode = System.getProperty("sober.guitest.sky", "Sober");

      try {
         Sky sky = SoberClient.MODULES.get(Sky.class);
         Field mode = Sky.class.getDeclaredField("skyMode");
         mode.setAccessible(true);
         ((Setting)mode.get(sky)).set(Sky.SkyMode.valueOf(skyMode));
         sky.setEnabled(true);
      } catch (ReflectiveOperationException | IllegalArgumentException e) {
         SoberClient.LOG.error("GUI test: could not set the sky", e);
      }
   }

   private static void enable(Class<? extends Module> type) {
      Module module = SoberClient.MODULES.get(type);
      if (module != null) {
         module.setEnabled(true);
      }
   }

   private static void shot(MinecraftClient client, String name) {
      ScreenshotRecorder.saveScreenshot(
         client.runDirectory, name, client.getFramebuffer(), 1, message -> SoberClient.LOG.info("GUI test: {}", message.getString())
      );
   }
}
