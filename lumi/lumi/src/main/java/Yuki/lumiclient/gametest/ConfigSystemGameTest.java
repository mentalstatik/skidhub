package Yuki.lumiclient.gametest;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.config.ConfigStore;
import Yuki.lumiclient.gui.ClickGuiScreen;
import Yuki.lumiclient.module.Modules;
import Yuki.lumiclient.module.impl.FullbrightModule;
import Yuki.lumiclient.theme.Theme;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.gui.screen.Screen;

public class ConfigSystemGameTest implements FabricClientGameTest {
   public void runTest(ClientGameTestContext context) {
      TestSingleplayerContext world = context.worldBuilder().create();

      try {
         world.getClientWorld().waitForChunksRender();
         context.runOnClient((mc) -> mc.options.pauseOnLostFocus = false);
         context.getInput().resizeWindow(1600, 900);
         context.waitTicks(2);
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            clearDir(store.directory());
            store.loadAll();

            for(int i = 0; i < 5; ++i) {
               assertThat(!store.slot(i).filled(), "slot " + i + " must start empty");
            }

         });
         String[] exported = new String[]{null};
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            selectTheme("Blue");
            FullbrightModule fullbright = LumiClient.modules().fullbright;
            Modules.SusChunkFinderModule finder = LumiClient.modules().susChunkFinder;
            fullbright.setEnabled(true);
            fullbright.getKeybind().set(71);
            finder.sensitivity.set((double)7.0F);
            assertThat(store.save(0), "save(0) must succeed");
            assertThat(store.slot(0).filled(), "slot 0 must be filled after save");
            assertThat(Files.exists(store.directory().resolve("slot1.json"), new LinkOption[0]), "slot1.json must exist on disk after save");
            assertThat(store.rename(0, "PvP"), "rename(0) must succeed");
            assertThat(store.slot(0).name().equals("PvP"), "slot 0 name must be PvP");
         });
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            selectTheme("Pink");
            LumiClient.modules().fullbright.setEnabled(false);
            LumiClient.modules().fullbright.getKeybind().set(KeybindNone());
            LumiClient.modules().susChunkFinder.sensitivity.set((double)1.0F);
            assertThat(store.activate(0), "activate(0) must succeed");
            assertThat(LumiClient.modules().fullbright.isEnabled(), "activate must re-enable Fullbright");
            assertThat((Integer)LumiClient.modules().fullbright.getKeybind().get() == 71, "activate must restore the keybind");
            boolean var10000 = Math.abs(LumiClient.modules().susChunkFinder.sensitivity.getFloat() - 7.0F) < 0.001F;
            float var10001 = LumiClient.modules().susChunkFinder.sensitivity.getFloat();
            assertThat(var10000, "activate must restore the slider value, got " + var10001);
            assertThat(LumiClient.themes().current().getName().equals("Blue"), "activate must restore the Blue theme");
            assertThat(store.activeIndex() == 0, "slot 0 must be marked active");
         });
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            String json = store.export(0);
            assertThat(json != null, "export(0) must return a string");
            JsonObject parsed = JsonParser.parseString(json).getAsJsonObject();
            assertThat("lumi-client-config".equals(parsed.get("format").getAsString()), "export must carry the format tag");
            assertThat(parsed.get("version").getAsInt() == 1, "export must carry the version");
            assertThat(parsed.has("state") && parsed.getAsJsonObject("state").has("modules"), "export must embed the full state snapshot");
            exported[0] = json;
         });
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            ConfigStore.ImportResult bad = store.importInto(1, "{ this is not json ]");
            assertThat(!bad.ok(), "corrupt import must fail");
            assertThat(!store.slot(1).filled(), "failed import must leave slot 1 empty");
            ConfigStore.ImportResult notConfig = store.importInto(1, "{\"hello\":\"world\"}");
            assertThat(!notConfig.ok(), "non-config JSON must fail import");
            assertThat(!store.slot(1).filled(), "slot 1 must still be empty");
            ConfigStore.ImportResult tooNew = store.importInto(1, "{\"format\":\"lumi-client-config\",\"version\":2,\"state\":{\"modules\":{}}}");
            assertThat(!tooNew.ok(), "a newer-version config must be refused");
         });
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            ConfigStore.ImportResult good = store.importInto(2, exported[0]);
            assertThat(good.ok(), "valid import must succeed: " + good.message());
            assertThat(store.slot(2).filled(), "slot 2 must be filled after import");
            assertThat(store.slot(2).name().equals("PvP"), "imported slot must carry the exported name, got " + store.slot(2).name());
            store.rename(2, "Legit");
         });
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            store.save(3);
            store.rename(3, "Building");
         });
         context.getInput().pressKey(344);
         context.waitForScreen(ClickGuiScreen.class);
         context.waitTicks(8);
         context.takeScreenshot("config-01-menu-with-fidget");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof ClickGuiScreen cg) {
               cg.configPanel().open();
            }

         });
         context.waitTicks(8);
         context.takeScreenshot("config-02-panel-slots");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof ClickGuiScreen cg) {
               cg.configPanel().debugBeginRename(1);
            }

         });
         context.waitTicks(6);
         context.takeScreenshot("config-03-rename-field");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof ClickGuiScreen cg) {
               cg.configPanel().debugConfirmOverwrite(3);
            }

         });
         context.waitTicks(6);
         context.takeScreenshot("config-04-overwrite-confirm");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof ClickGuiScreen cg) {
               cg.configPanel().debugConfirmDelete(2);
            }

         });
         context.waitTicks(6);
         context.takeScreenshot("config-05-delete-confirm");
         context.runOnClient((mc) -> {
            Screen patt0$temp = mc.currentScreen;
            if (patt0$temp instanceof ClickGuiScreen cg) {
               cg.configPanel().close();
            }

         });
         context.getInput().pressKey(344);
         context.waitForScreen((Class)null);
         context.runOnClient((mc) -> {
            ConfigStore store = LumiClient.configStore();
            assertThat(store.slot(3).filled(), "slot 3 must be filled before delete");
            assertThat(store.delete(3), "delete(3) must succeed");
            assertThat(!store.slot(3).filled(), "slot 3 must be empty after delete");
            assertThat(!Files.exists(store.directory().resolve("slot4.json"), new LinkOption[0]), "slot4.json must be gone after delete");
            boolean var10000 = store.slot(3).name().equals(ConfigStore.defaultName(3));
            String var10001 = store.slot(3).name();
            assertThat(var10000, "deleted slot name must reset to default, got " + var10001);
            assertThat(store.activeIndex() == 0, "slot 0 must still be active before its delete");
            assertThat(store.delete(0), "delete(0) must succeed");
            assertThat(store.activeIndex() == -1, "deleting the active slot must clear active");
            assertThat(!store.slot(0).filled(), "slot 0 must be empty after delete");
         });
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

   private static int KeybindNone() {
      return -1;
   }

   private static void selectTheme(String name) {
      for(Theme t : LumiClient.themes().getThemes()) {
         if (t.getName().equals(name)) {
            LumiClient.themes().select(t);
            return;
         }
      }

   }

   private static void clearDir(Path dir) {
      try {
         if (Files.exists(dir, new LinkOption[0])) {
            DirectoryStream<Path> stream = Files.newDirectoryStream(dir);

            try {
               for(Path p : stream) {
                  Files.deleteIfExists(p);
               }
            } catch (Throwable var5) {
               if (stream != null) {
                  try {
                     stream.close();
                  } catch (Throwable var4) {
                     var5.addSuppressed(var4);
                  }
               }

               throw var5;
            }

            if (stream != null) {
               stream.close();
            }
         }

      } catch (Exception e) {
         throw new RuntimeException("Failed to clear config test dir", e);
      }
   }

   private static void assertThat(boolean condition, String message) {
      if (!condition) {
         throw new AssertionError(message);
      }
   }
}
