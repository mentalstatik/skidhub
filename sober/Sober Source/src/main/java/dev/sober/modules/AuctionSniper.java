package dev.sober.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.ItemSetting;
import dev.sober.setting.Setting;
import dev.sober.setting.StringSetting;
import dev.sober.util.DonutUtils;
import dev.sober.util.InvUtil;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Identifier;

public class AuctionSniper extends Module {
   private static final String API_URL = "https://api.donutsmp.net/v1/auction/list/1";
   private final Setting<Item> item = this.add(new ItemSetting("Item", "Item to snipe (item id, e.g. elytra).", Items.AIR));
   private final Setting<String> enchantments = this.add(
      new StringSetting("Enchantments", "Enchantments the item must have, comma separated (e.g. mending, unbreaking).", "")
   );
   private final Setting<String> blacklist = this.add(
      new StringSetting("Blacklist", "Enchantments the item must not have, comma separated (e.g. binding_curse).", "")
   );
   private final Setting<String> maxPrice = this.add(new StringSetting("Max Price", "Maximum price per item, e.g. 500, 1.5k, 2m.", "1k"));
   private final Setting<AuctionSniper.Mode> mode = this.add(
      new EnumSetting<>("Mode", "Manual keeps refreshing the /ah GUI. Api polls the DonutSMP API and only opens /ah on a hit.", AuctionSniper.Mode.Manual)
   );
   private final Setting<Boolean> quickBuy = this.add(new BoolSetting("Quick Buy", "Shift-click to skip the confirm screen (Donut+ rank). Risky.", false));
   private final Setting<Integer> refreshDelay = this.add(new IntSetting("Refresh Delay", "Ticks between /ah refreshes.", 2, 0, 100))
      .visible(() -> this.mode.get() == AuctionSniper.Mode.Manual);
   private final Setting<Integer> buyDelay = this.add(new IntSetting("Buy Delay", "Ticks to wait before clicking a found item.", 2, 0, 100));
   private final Setting<String> apiKey;
   private final Setting<Integer> apiRefreshRate;
   private final Setting<Boolean> apiNotifications;
   private final Setting<Boolean> autoResell;
   private final Setting<String> resellPrice;
   private final Setting<String> webhook;
   private final HttpClient http;
   private int wait;
   private boolean readyToBuy;
   private volatile boolean apiQuerying;
   private long lastApiQuery;
   private String apiSeller;
   private int apiStep;
   private AuctionSniper.Purchase purchase;
   private boolean resellQueued;
   private int resellTimeout;

   public AuctionSniper() {
      super("Auction Sniper", "Snipes cheap items from the auction house.", Category.DONUT);
      this.group("API");
      this.apiKey = this.add(new StringSetting("Api Key", "Get it with /api in game.", "", true)).visible(() -> this.mode.get() == AuctionSniper.Mode.Api);
      this.apiRefreshRate = this.add(new IntSetting("Api Refresh Rate", "Milliseconds between API requests.", 250, 10, 5000))
         .visible(() -> this.mode.get() == AuctionSniper.Mode.Api);
      this.apiNotifications = this.add(new BoolSetting("Api Notifications", "Show API hits and errors as notifications.", true))
         .visible(() -> this.mode.get() == AuctionSniper.Mode.Api);
      this.group("Resell");
      this.autoResell = this.add(new BoolSetting("Auto Resell", "Puts sniped items back on the auction house.", false));
      this.resellPrice = this.add(new StringSetting("Resell Price", "Resell price per item.", "1k")).visible(this.autoResell::get);
      this.group("Webhook");
      this.webhook = this.add(new StringSetting("Webhook Url", "Discord webhook that gets a message for every sniped item (empty = off).", "", true));
      this.http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
   }

   @Override
   public void onEnable() {
      this.wait = 0;
      this.readyToBuy = false;
      this.apiQuerying = false;
      this.lastApiQuery = 0L;
      this.apiSeller = null;
      this.apiStep = -1;
      this.purchase = null;
      this.resellQueued = false;
      if (this.item.get() == Items.AIR) {
         this.error("Select an item first.");
         this.setEnabled(false);
      } else {
         if (DonutUtils.parsePrice(this.maxPrice.get()) < 0.0) {
            this.error("Invalid max price.");
            this.setEnabled(false);
         }
      }
   }

   @Override
   public void onTick() {
      this.trackPurchase();
      if (!this.resellQueued || !this.handleResell()) {
         if (this.wait > 0) {
            this.wait--;
         } else {
            if (this.mode.get() == AuctionSniper.Mode.Api) {
               this.tickApi();
            } else {
               this.tickManual();
            }
         }
      }
   }

   private void tickManual() {
      if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler container) {
         if (container.getRows() == 6) {
            this.handleAuctionList(container);
         } else if (container.getRows() == 3) {
            this.handleConfirm(container);
         }
      } else {
         StringBuilder query = new StringBuilder(this.item.get().getName().getString());

         for (Identifier id : enchantmentIds(this.enchantments.get())) {
            query.append(' ').append(id.getPath().replace('_', ' '));
         }

         DonutUtils.command("ah " + query);
         this.wait = 20;
      }
   }

   private void tickApi() {
      if (this.apiSeller != null) {
         if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler container) {
            this.apiStep = -1;
            if (container.getRows() == 6) {
               this.handleAuctionList(container);
            } else if (container.getRows() == 3) {
               this.handleConfirm(container);
            }
         } else {
            if (this.apiStep == -1) {
               DonutUtils.command("ah " + this.apiSeller);
               this.apiStep = 0;
            } else if (++this.apiStep > 40) {
               this.apiSeller = null;
            }
         }
      } else if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler
         && mc.currentScreen != null
         && mc.currentScreen.getTitle().getString().contains("Page")) {
         mc.player.closeHandledScreen();
         this.wait = 20;
      } else if (!this.apiQuerying) {
         long now = System.currentTimeMillis();
         if (now - this.lastApiQuery >= this.apiRefreshRate.get().intValue()) {
            this.lastApiQuery = now;
            if (this.apiKey.get().isBlank()) {
               this.error("API key is not set. Get one with /api.");
               this.setEnabled(false);
            } else {
               this.apiQuerying = true;
               String key = this.apiKey.get().trim();
               String targetId = Registries.ITEM.getId(this.item.get()).getPath();
               double limit = DonutUtils.parsePrice(this.maxPrice.get());
               this.http
                  .sendAsync(
                     HttpRequest.newBuilder(URI.create("https://api.donutsmp.net/v1/auction/list/1"))
                        .timeout(Duration.ofSeconds(10L))
                        .header("Authorization", "Bearer " + key)
                        .header("Content-Type", "application/json")
                        .POST(BodyPublishers.ofString("{\"sort\": \"recently_listed\"}"))
                        .build(),
                     BodyHandlers.ofString()
                  )
                  .whenComplete((response, throwable) -> mc.execute(() -> {
                     this.apiQuerying = false;
                     if (this.isActive()) {
                        if (throwable != null) {
                           if (this.apiNotifications.get()) {
                              this.warning("API error: %s", throwable.getMessage());
                           }
                        } else if (response.statusCode() != 200) {
                           if (this.apiNotifications.get()) {
                              this.warning("API error: %d", response.statusCode());
                           }
                        } else {
                           this.handleApiResponse((String)response.body(), targetId, limit);
                        }
                     }
                  }));
            }
         }
      }
   }

   private void handleApiResponse(String body, String targetId, double limit) {
      try {
         JsonArray results = JsonParser.parseString(body).getAsJsonObject().getAsJsonArray("result");
         if (results == null) {
            return;
         }

         for (JsonElement element : results) {
            JsonObject auction = element.getAsJsonObject();
            JsonObject auctionItem = auction.getAsJsonObject("item");
            String id = auctionItem.get("id").getAsString();
            if (!id.contains("shulker_box")) {
               String path = id.contains(":") ? id.substring(id.indexOf(58) + 1) : id;
               if (path.equals(targetId)) {
                  int count = auctionItem.has("count") ? Math.max(1, auctionItem.get("count").getAsInt()) : 1;
                  double price = auction.get("price").getAsDouble();
                  if (!(price / count > limit)) {
                     String seller = auction.getAsJsonObject("seller").get("name").getAsString();
                     if (this.apiNotifications.get()) {
                        this.info("Found %s x%d for %s from %s", path, count, DonutUtils.formatPrice(price), seller);
                     }

                     this.apiSeller = seller;
                     this.apiStep = -1;
                     return;
                  }
               }
            }
         }
      } catch (Exception e) {
         if (this.apiNotifications.get()) {
            this.warning("Could not read API response: %s", e.getMessage());
         }
      }
   }

   private void handleAuctionList(GenericContainerScreenHandler container) {
      ItemStack sortButton = container.getSlot(47).getStack();
      if (sortButton.isEmpty()) {
         this.wait = 2;
      } else if (!DonutUtils.isSortActive(sortButton, "Recently Listed")) {
         DonutUtils.click(container.syncId, 47, 1, SlotActionType.QUICK_MOVE);
         this.wait = 5;
      } else {
         for (int slot = 0; slot < 45; slot++) {
            ItemStack stack = container.getSlot(slot).getStack();
            if (stack.isOf(this.item.get()) && !DonutUtils.isShulkerBox(stack) && this.matches(stack)) {
               if (!this.readyToBuy) {
                  this.readyToBuy = true;
                  this.wait = this.buyDelay.get();
                  return;
               }

               this.readyToBuy = false;
               if (this.quickBuy.get()) {
                  this.startPurchase(stack, DonutUtils.extractPrice(stack));
                  DonutUtils.click(container.syncId, slot, 1, SlotActionType.QUICK_MOVE);
               } else {
                  DonutUtils.click(container.syncId, slot, 0, SlotActionType.PICKUP);
               }

               this.wait = 5;
               return;
            }
         }

         this.readyToBuy = false;
         if (this.apiSeller != null) {
            this.apiSeller = null;
            mc.player.closeHandledScreen();
         } else {
            DonutUtils.click(container.syncId, 49, 1, SlotActionType.QUICK_MOVE);
            this.wait = this.refreshDelay.get();
         }
      }
   }

   private void handleConfirm(GenericContainerScreenHandler container) {
      ItemStack stack = container.getSlot(13).getStack();
      if (!DonutUtils.isShulkerBox(stack) && stack.isOf(this.item.get()) && this.matches(stack)) {
         this.startPurchase(stack, DonutUtils.extractPrice(stack));
         DonutUtils.click(container.syncId, 15, 1, SlotActionType.QUICK_MOVE);
         this.wait = 20;
      } else {
         mc.player.closeHandledScreen();
         this.wait = 10;
      }

      this.apiSeller = null;
   }

   private boolean matches(ItemStack stack) {
      for (Identifier id : enchantmentIds(this.enchantments.get())) {
         if (!hasEnchantment(stack, id)) {
            return false;
         }
      }

      for (Identifier id : enchantmentIds(this.blacklist.get())) {
         if (hasEnchantment(stack, id)) {
            return false;
         }
      }

      double price = DonutUtils.extractPrice(stack);
      double limit = DonutUtils.parsePrice(this.maxPrice.get());
      return !(price < 0.0) && !(limit < 0.0) ? price / stack.getCount() <= limit : false;
   }

   private static List<Identifier> enchantmentIds(String text) {
      List<Identifier> ids = new ArrayList<>();

      for (String part : text.split(",")) {
         String name = part.trim().toLowerCase().replace(' ', '_');
         if (!name.isEmpty()) {
            Identifier id = Identifier.tryParse(name.contains(":") ? name : "minecraft:" + name);
            if (id != null) {
               ids.add(id);
            }
         }
      }

      return ids;
   }

   private static boolean hasEnchantment(ItemStack stack, Identifier id) {
      ItemEnchantmentsComponent enchants = (ItemEnchantmentsComponent)stack.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT);
      ItemEnchantmentsComponent stored = (ItemEnchantmentsComponent)stack.getOrDefault(
         DataComponentTypes.STORED_ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT
      );
      return enchants.getEnchantments().stream().anyMatch(e -> e.matchesId(id)) || stored.getEnchantments().stream().anyMatch(e -> e.matchesId(id));
   }

   private void startPurchase(ItemStack stack, double price) {
      this.purchase = new AuctionSniper.Purchase(stack.getItem(), stack.getName().getString(), stack.getCount(), price, InvUtil.count(stack.getItem()), 100);
   }

   private void trackPurchase() {
      if (this.purchase != null) {
         if (InvUtil.count(this.purchase.item) > this.purchase.countBefore) {
            this.sendWebhook(this.purchase);
            if (this.autoResell.get()) {
               this.resellQueued = true;
               this.resellTimeout = 100;
            }

            this.purchase = null;
         } else if (--this.purchase.timeout <= 0) {
            this.purchase = null;
         }
      }
   }

   private boolean handleResell() {
      if (--this.resellTimeout > 0 && !(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler)) {
         double perItem = DonutUtils.parsePrice(this.resellPrice.get());
         if (perItem < 0.0) {
            this.error("Invalid resell price.");
            this.resellQueued = false;
            return false;
         }

         int hotbar = InvUtil.findHotbar(this.item.get());
         if (hotbar == -1) {
            int main = InvUtil.findMain(this.item.get());
            if (main == -1) {
               this.resellQueued = false;
               return false;
            } else {
               InvUtil.moveToHotbar(main, mc.player.getInventory().getSelectedSlot());
               return true;
            }
         } else {
            InvUtil.select(hotbar);
            int count = mc.player.getInventory().getStack(hotbar).getCount();
            DonutUtils.command("ah sell " + (long)(perItem * count));
            this.resellQueued = false;
            this.wait = 20;
            return true;
         }
      } else {
         if (this.resellTimeout <= 0) {
            this.resellQueued = false;
         }

         return false;
      }
   }

   private void sendWebhook(AuctionSniper.Purchase p) {
      String url = this.webhook.get().trim();
      if (!url.isEmpty()) {
         JsonObject embed = new JsonObject();
         embed.addProperty("title", "Item Sniped");
         embed.addProperty("color", 16766720);
         JsonArray fields = new JsonArray();
         fields.add(field("Item", p.name + (p.count > 1 ? " x" + p.count : "")));
         fields.add(field("Price", p.price > 0.0 ? DonutUtils.formatPrice(p.price) : "Unknown"));
         embed.add("fields", fields);
         JsonArray embeds = new JsonArray();
         embeds.add(embed);
         JsonObject payload = new JsonObject();
         payload.addProperty("username", "Auction Sniper");
         payload.add("embeds", embeds);

         try {
            this.http
               .sendAsync(
                  HttpRequest.newBuilder(URI.create(url))
                     .timeout(Duration.ofSeconds(10L))
                     .header("Content-Type", "application/json")
                     .POST(BodyPublishers.ofString(payload.toString()))
                     .build(),
                  BodyHandlers.discarding()
               );
         } catch (IllegalArgumentException e) {
            this.warning("Invalid webhook URL.");
         }
      }
   }

   private static JsonObject field(String name, String value) {
      JsonObject field = new JsonObject();
      field.addProperty("name", name);
      field.addProperty("value", value);
      field.addProperty("inline", true);
      return field;
   }

   public enum Mode {
      Manual,
      Api;
   }

   private static final class Purchase {
      final Item item;
      final String name;
      final int count;
      final double price;
      final int countBefore;
      int timeout;

      Purchase(Item item, String name, int count, double price, int countBefore, int timeout) {
         this.item = item;
         this.name = name;
         this.count = count;
         this.price = price;
         this.countBefore = countBefore;
         this.timeout = timeout;
      }
   }
}
