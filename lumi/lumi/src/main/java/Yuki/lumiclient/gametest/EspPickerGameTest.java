package Yuki.lumiclient.gametest;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.gui.ClickGuiScreen;
import Yuki.lumiclient.gui.IconPickerScreen;
import Yuki.lumiclient.module.ModuleManager;
import Yuki.lumiclient.module.impl.BlockEntityEspModule;
import Yuki.lumiclient.render.BlockEspRenderer;
import Yuki.lumiclient.render.StorageEspRenderer;
import Yuki.lumiclient.settings.IconListSetting;
import java.util.function.Function;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;

public class EspPickerGameTest implements FabricClientGameTest {
   public void runTest(ClientGameTestContext context) {
      TestSingleplayerContext world = context.worldBuilder().create();

      try {
         world.getClientWorld().waitForChunksRender();
         context.runOnClient((mc) -> mc.options.pauseOnLostFocus = false);
         context.getInput().resizeWindow(1600, 900);
         context.waitTicks(2);
         TestServerContext server = world.getServer();
         context.runOnClient((mc) -> {
            ModuleManager m = LumiClient.modules();
            require(m.blockEntityEsp != null, "BlockEntityESP registered");
            require(m.storageEsp != null, "StorageESP registered");
            require(m.blockEntityEsp.blockEntities.size() > 15, "BlockEntityESP seeded its type list");
            require(m.storageEsp.containers.size() == 8, "StorageESP seeded its 8 container groups");
         });
         server.runCommand("fill -8 0 -2 8 0 12 minecraft:stone");
         server.runCommand("setblock 0 1 5 minecraft:chest");
         server.runCommand("setblock 2 1 5 minecraft:trapped_chest");
         server.runCommand("setblock 4 1 5 minecraft:ender_chest");
         server.runCommand("setblock -2 1 5 minecraft:barrel");
         server.runCommand("setblock -4 1 5 minecraft:shulker_box");
         server.runCommand("setblock 6 1 5 minecraft:furnace");
         server.runCommand("setblock -6 1 5 minecraft:hopper");
         server.runCommand("setblock 0 1 8 minecraft:spawner");
         server.runCommand("setblock 2 1 8 minecraft:oak_sign");
         server.runCommand("summon minecraft:zombie 3 1 8 {NoAI:1b}");
         server.runCommand("tp @a 0 3 -2 0 18");
         context.waitTicks(20);
         context.runOnClient((mc) -> {
            BlockEntityEspModule be = LumiClient.modules().blockEntityEsp;
            be.mode.set("Full");
            be.setEnabled(false);
            be.setEnabled(true);
         });
         context.waitTicks(6);
         context.runOnClient((mc) -> {
            int n = LumiClient.modules().blockEntityEsp.cachedCount();
            require(n >= 6, "BlockEntityESP cached block entities on enable, got " + n);
         });
         context.takeScreenshot("be-esp-boxes");
         context.runOnClient((mc) -> LumiClient.modules().blockEntityEsp.tracers.set(true));
         context.waitTicks(3);
         context.takeScreenshot("be-esp-tracers");
         server.runCommand("setblock 6 1 8 minecraft:diamond_ore");
         context.runOnClient((mc) -> {
            ModuleManager m = LumiClient.modules();
            m.storageEsp.setEnabled(false);
            m.storageEsp.setEnabled(true);
            m.blockEsp.setEnabled(false);
            m.blockEsp.setEnabled(true);
         });
         context.waitTicks(30);
         context.runOnClient((mc) -> {
            int s = StorageEspRenderer.cachedCount();
            int b = BlockEspRenderer.cachedCount();
            require(s >= 6, "StorageESP incremental scan found containers, got " + s);
            require(b >= 1, "BlockESP incremental scan found the diamond ore, got " + b);
         });
         context.takeScreenshot("storage-blockesp-incremental");
         context.runOnClient((mc) -> {
            LumiClient.modules().storageEsp.setEnabled(false);
            LumiClient.modules().blockEsp.setEnabled(false);
         });
         context.runOnClient((mc) -> {
            LumiClient.modules().blockEntityEsp.clear();
            require(LumiClient.modules().blockEntityEsp.cachedCount() == 0, "cache cleared");
         });
         server.runCommand("tp @a 3000 -60 3000");
         context.waitTicks(40);
         server.runCommand("tp @a 0 3 -2 0 18");
         context.waitTicks(50);
         context.runOnClient((mc) -> {
            int n = LumiClient.modules().blockEntityEsp.cachedCount();
            require(n >= 6, "raw chunk packet refilled BlockEntityESP cache, got " + n);
         });
         context.takeScreenshot("be-esp-after-reload");
         context.runOnClient((mc) -> {
            ClickGuiScreen.state().setExpanded("Block Entity Debug@RENDER", true);
            mc.setScreen(new ClickGuiScreen());
         });
         context.waitTicks(3);
         context.takeScreenshot("be-esp-settings");
         openPicker(context, (mc) -> LumiClient.modules().blockEntityEsp.blockEntities);
         context.takeScreenshot("be-esp-picker-grid");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof IconPickerScreen p) {
               p.debugSetSearch("chest");
            }

         });
         context.waitTicks(4);
         context.takeScreenshot("be-esp-picker-search");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof IconPickerScreen p) {
               p.debugSetSearch("");
            }

         });
         context.waitTicks(4);
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof IconPickerScreen p) {
               p.debugOpenColor(0);
            }

         });
         context.waitTicks(4);
         context.takeScreenshot("be-esp-picker-color");
         context.runOnClient((mc) -> mc.setScreen(new ClickGuiScreen()));
         context.waitTicks(2);
         openPicker(context, (mc) -> LumiClient.modules().storageEsp.containers);
         context.takeScreenshot("storage-esp-picker-grid");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof IconPickerScreen var2) {
               ;
            }

         });
         context.waitTicks(4);
         context.runOnClient((mc) -> mc.setScreen((Screen)null));
         context.waitTicks(2);
      } catch (Throwable var6) {
         if (world != null) {
            try {
               world.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (world != null) {
         world.close();
      }

   }

   private static void openPicker(ClientGameTestContext context, Function<MinecraftClient, IconListSetting> pick) {
      context.runOnClient((mc) -> {
         Screen patt0$temp = mc.currentScreen;
         if (patt0$temp instanceof ClickGuiScreen cg) {
            cg.openIconPicker((IconListSetting)pick.apply(mc));
         }

      });
      context.waitForScreen(IconPickerScreen.class);
      context.waitTicks(6);
   }

   private static void require(boolean condition, String what) {
      if (!condition) {
         throw new AssertionError("FAILED: " + what);
      }
   }
}
