package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.social.Friends;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import org.lwjgl.glfw.GLFW;

public class FriendsModule extends Module {
   private static FriendsModule instance;
   public final BooleanSetting middleClick = this.addSetting(new BooleanSetting("Middle-click to add/remove", true));
   public final BooleanSetting tabFirst = this.addSetting(new BooleanSetting("Friends first in TAB", true));
   public final BooleanSetting protect = this.addSetting(
      new BooleanSetting("Don't hit friends", "You can't hit friends (and Kill Aura & co. ignore them) unless they hit you first.", true)
   );
   public final SliderSetting fightBack = this.addSetting(new SliderSetting("Fight back for", 5.0F, 60.0F, 20.0F, 1.0F, "s"));
   public final StringSetting name = this.addSetting(new StringSetting("Name", "Type a player name, then Add or Remove.", ""));
   public final ButtonSetting add = this.addSetting(new ButtonSetting("Add", "Adds the name above as a friend.", () -> this.addTyped(true)));
   public final ButtonSetting remove = this.addSetting(new ButtonSetting("Remove", "Removes the name above from your friends.", () -> this.addTyped(false)));
   public final ButtonSetting show = this.addSetting(new ButtonSetting("Show friends", "Lists your friends in chat.", this::showList));
   private boolean middleWasDown;

   public FriendsModule() {
      super("Friends", "MISC", "Friends list: first in TAB, and protected from your hits until they attack you.");
      instance = this;
      this.fightBack.visibleWhen(this.protect::get);
   }

   public static FriendsModule get() {
      return instance;
   }

   public static boolean tabFirstActive() {
      FriendsModule m = instance;
      return m != null && m.isEnabled() && m.tabFirst.get();
   }

   @Override
   public void onTick() {
      super.onTick();
      this.add.poll();
      this.remove.poll();
      this.show.poll();
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         Friends.watchDamage(mc.player, (long)(this.fightBack.getFloat() * 1000.0F));
         boolean middle = mc.currentScreen == null && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), 2) == 1;
         if (middle
            && !this.middleWasDown
            && this.middleClick.get()
            && mc.crosshairTarget instanceof EntityHitResult eh
            && mc.crosshairTarget.getType() == Type.ENTITY
            && eh.getEntity() instanceof PlayerEntity target) {
            String n = Friends.nameOf(target);
            boolean now = Friends.toggle(n);
            notify(now ? "Friend added" : "Friend removed", n);
         }

         this.middleWasDown = middle;
      }
   }

   private void addTyped(boolean adding) {
      String n = Friends.clean(this.name.get());
      if (n == null) {
         notify("Friends", "Type a valid player name first.");
      } else {
         if (adding) {
            notify(Friends.add(n) ? "Friend added" : "Already a friend", n);
         } else {
            notify(Friends.remove(n) ? "Friend removed" : "Not on your list", n);
         }

         this.name.setValue("");
      }
   }

   private void showList() {
      List<String> all = Friends.list();
      MinecraftClient mc = MinecraftClient.getInstance();
      String text = all.isEmpty() ? "No friends yet. Middle-click a player to add them." : all.size() + " friends: " + String.join(", ", all);
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      } else {
         notify("Friends", text);
      }
   }

   private static void notify(String title, String body) {
      Notifications.push(title, body, Icons.Type.USER, -12131429);
   }
}
