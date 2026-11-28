package Yuki.lumiclient.gametest;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.gui.ClickGuiScreen;
import Yuki.lumiclient.module.impl.FakeRolesModule;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestServerContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.text.Text;

public class FakeRolesGameTest implements FabricClientGameTest {
   public void runTest(ClientGameTestContext context) {
      TestSingleplayerContext world = context.worldBuilder().create();

      try {
         world.getClientWorld().waitForChunksRender();
         context.runOnClient((mc) -> mc.options.pauseOnLostFocus = false);
         context.getInput().resizeWindow(1280, 720);
         context.waitTicks(2);
         TestServerContext server = world.getServer();
         context.runOnClient((mc) -> require(LumiClient.modules().fakeRoles != null, "FakeRoles registered"));
         context.runOnClient((mc) -> {
            FakeRolesModule fr = LumiClient.modules().fakeRoles;
            fr.setEnabled(true);
            String me = mc.player.getGameProfile().name();
            fr.role.set("SR.MOD");
            String srmod = fr.decorateChat(Text.literal(me + ": gg")).getString();
            require(srmod.equals("[SR.MOD] " + me + ": gg"), "SR.MOD chat, got: " + srmod);
            fr.role.set("MEDIA");
            require(fr.decorateChat(Text.literal(me + ": gg")).getString().startsWith("[MEDIA] "), "MEDIA chat tag");
            fr.role.set("SR.ADMIN");
            require(fr.decorateChat(Text.literal(me + ": gg")).getString().startsWith("[SR.ADMIN] "), "SR.ADMIN chat tag");
            fr.role.set("MEDIA");
            require(fr.decorateChat(Text.literal("<" + me + "> hi")).getString().equals("<[MEDIA] " + me + "> hi"), "tag spliced right before a mid-line name");
            require(fr.decorateTab(Text.literal(me), me).getString().equals("[MEDIA] " + me), "tab decorated for self");
            require(fr.decorateTab(Text.literal("Notch"), "Notch").getString().equals("Notch"), "tab NOT decorated for others");
            fr.role.set("None");
            require(fr.decorateChat(Text.literal(me + ": gg")).getString().equals(me + ": gg"), "None role adds nothing");
         });
         context.runOnClient((mc) -> {
            FakeRolesModule fr = LumiClient.modules().fakeRoles;
            String me = mc.player.getGameProfile().name();
            fr.role.set("SR.MOD");
            mc.inGameHud.getChatHud().addMessage(Text.literal(me + ": sr.mod flex"));
            fr.role.set("MEDIA");
            mc.inGameHud.getChatHud().addMessage(Text.literal(me + ": media flex"));
            fr.role.set("SR.ADMIN");
            mc.inGameHud.getChatHud().addMessage(Text.literal(me + ": sr.admin flex"));
         });
         context.waitTicks(4);
         context.takeScreenshot("fakeroles-chat-all-roles");
         server.runCommand("scoreboard objectives add tabinfo dummy {\"text\":\"Players\"}");
         server.runCommand("scoreboard objectives modify tabinfo numberformat blank");
         server.runCommand("scoreboard objectives setdisplay list tabinfo");
         context.waitTicks(3);
         shootTab(context, "SR.MOD", "fakeroles-tab-srmod-green");
         shootTab(context, "MEDIA", "fakeroles-tab-media-pink");
         shootTab(context, "SR.ADMIN", "fakeroles-tab-sradmin-red");
         context.runOnClient((mc) -> mc.options.playerListKey.setPressed(false));
         context.runOnClient((mc) -> {
            LumiClient.modules().fakeRoles.role.set("MEDIA");
            ClickGuiScreen.state().setExpanded("FakeRoles@MISC", true);
         });
         context.getInput().pressKey(344);
         context.waitForScreen(ClickGuiScreen.class);
         context.waitTicks(8);
         context.takeScreenshot("fakeroles-settings-panel");
         context.runOnClient((mc) -> ClickGuiScreen.state().setExpanded("FakeRoles@MISC", false));
         context.getInput().pressKey(344);
         context.waitForScreen((Class)null);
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

   private static void shootTab(ClientGameTestContext context, String role, String shot) {
      context.runOnClient((mc) -> {
         FakeRolesModule fr = LumiClient.modules().fakeRoles;
         fr.role.set(role);
         fr.setEnabled(true);
         mc.options.playerListKey.setPressed(true);
      });
      context.waitTicks(3);
      context.takeScreenshot(shot);
   }

   private static void require(boolean condition, String what) {
      if (!condition) {
         throw new AssertionError("FAILED: " + what);
      }
   }
}
