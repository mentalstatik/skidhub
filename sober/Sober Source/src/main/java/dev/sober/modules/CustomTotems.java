package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.module.Presets;
import dev.sober.setting.Setting;
import dev.sober.setting.StringSetting;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

public class CustomTotems extends Module implements Presets {
   private static final Identifier VANILLA = Identifier.ofVanilla("totem_of_undying");
   private static final CustomTotems.Style[] STYLES = new CustomTotems.Style[]{
      new CustomTotems.Style("shadow", "Shadow", 2894892),
      new CustomTotems.Style("frost_ghost", "Frost Ghost", 11392734),
      new CustomTotems.Style("xkisses_pink_blue", "Xkisses Pink Blue", 11315886),
      new CustomTotems.Style("blue_eyes", "Blue Eyes", 11765331),
      new CustomTotems.Style("stone_statue", "Stone Statue", 5461335),
      new CustomTotems.Style("mini", "Mini", 12355404),
      new CustomTotems.Style("violet_eyes", "Violet Eyes", 11895378),
      new CustomTotems.Style("red_eyes", "Red Eyes", 12091975),
      new CustomTotems.Style("gentleman", "Gentleman", 7759177),
      new CustomTotems.Style("void", "Void", 3947580),
      new CustomTotems.Style("silver", "Silver", 8289918),
      new CustomTotems.Style("ember", "Ember", 12289097),
      new CustomTotems.Style("steve", "Steve", 8294020),
      new CustomTotems.Style("pale_emerald", "Pale Emerald", 12757349),
      new CustomTotems.Style("classic_dusk", "Classic Dusk", 11764809),
      new CustomTotems.Style("classic_ash", "Classic Ash", 11830345),
      new CustomTotems.Style("slime", "Slime", 4567138),
      new CustomTotems.Style("amethyst_blob", "Amethyst Blob", 6303649),
      new CustomTotems.Style("nightshade", "Nightshade", 3351115),
      new CustomTotems.Style("ice", "Ice", 6458291),
      new CustomTotems.Style("blaze", "Blaze", 10571550),
      new CustomTotems.Style("lime", "Lime", 5211691),
      new CustomTotems.Style("ender", "Ender", 2298932),
      new CustomTotems.Style("rose", "Rose", 10173012),
      new CustomTotems.Style("aqua", "Aqua", 2648975),
      new CustomTotems.Style("coral", "Coral", 10376013),
      new CustomTotems.Style("pearl", "Pearl", 8226705),
      new CustomTotems.Style("emerald", "Emerald", 3376987),
      new CustomTotems.Style("lavender", "Lavender", 7689377),
      new CustomTotems.Style("ruby", "Ruby", 9514812),
      new CustomTotems.Style("sapphire", "Sapphire", 4086177),
      new CustomTotems.Style("gold", "Gold", 11175226),
      new CustomTotems.Style("mint", "Mint", 5742984),
      new CustomTotems.Style("bubblegum", "Bubblegum", 11887515),
      new CustomTotems.Style("demon_eyes", "Demon Eyes", 2497569),
      new CustomTotems.Style("snow", "Snow", 12306646),
      new CustomTotems.Style("neon_lime", "Neon Lime", 7708982),
      new CustomTotems.Style("copper", "Copper", 8870454),
      new CustomTotems.Style("salmon", "Salmon", 10580586),
      new CustomTotems.Style("navy", "Navy", 2240871),
      new CustomTotems.Style("crimson", "Crimson", 7804704),
      new CustomTotems.Style("lilac", "Lilac", 8944296),
      new CustomTotems.Style("peach", "Peach", 11627095),
      new CustomTotems.Style("teal", "Teal", 3508103),
      new CustomTotems.Style("jade", "Jade", 4882009),
      new CustomTotems.Style("ghost", "Ghost", 14475235),
      new CustomTotems.Style("sakura", "Sakura", 11958668),
      new CustomTotems.Style("sky", "Sky", 6193818),
      new CustomTotems.Style("inferno", "Inferno", 9455135),
      new CustomTotems.Style("magenta", "Magenta", 7548564),
      new CustomTotems.Style("glacier", "Glacier", 5336237),
      new CustomTotems.Style("zombie", "Zombie", 5992321),
      new CustomTotems.Style("frost", "Frost", 5212073),
      new CustomTotems.Style("cherry", "Cherry", 13588334),
      new CustomTotems.Style("snowman", "Snowman", 12697532),
      new CustomTotems.Style("antlers", "Antlers", 9657216),
      new CustomTotems.Style("gray_figure", "Gray Figure", 9473429),
      new CustomTotems.Style("royal_violet", "Royal Violet", 11896911),
      new CustomTotems.Style("purple_gaze", "Purple Gaze", 12223570),
      new CustomTotems.Style("marble", "Marble", 10855845),
      new CustomTotems.Style("pale_watcher", "Pale Watcher", 12631228),
      new CustomTotems.Style("shade", "Shade", 4079166),
      new CustomTotems.Style("santa", "Santa", 10900553),
      new CustomTotems.Style("pink_gaze", "Pink Gaze", 12091986),
      new CustomTotems.Style("green_gaze", "Green Gaze", 13080397),
      new CustomTotems.Style("statue", "Statue", 5789784),
      new CustomTotems.Style("batman", "Batman", 5789256),
      new CustomTotems.Style("demon", "Demon", 6163225),
      new CustomTotems.Style("redstone", "Redstone", 7738649),
      new CustomTotems.Style("mint_gaze", "Mint Gaze", 12161870),
      new CustomTotems.Style("rose_gaze", "Rose Gaze", 12223311),
      new CustomTotems.Style("cat", "Cat", 8221806),
      new CustomTotems.Style("pink_figure", "Pink Figure", 14455482),
      new CustomTotems.Style("hellspawn", "Hellspawn", 6166560),
      new CustomTotems.Style("sunset", "Sunset", 11961421),
      new CustomTotems.Style("dark_figure", "Dark Figure", 5460819),
      new CustomTotems.Style("orchid", "Orchid", 12158287),
      new CustomTotems.Style("classic_hd", "Classic HD", 12290901),
      new CustomTotems.Style("crystal", "Crystal", 9995220),
      new CustomTotems.Style("purple_hd", "Purple HD", 8743851),
      new CustomTotems.Style("pink_ghost", "Pink Ghost", 12564160),
      new CustomTotems.Style("tiny", "Tiny", 12159315),
      new CustomTotems.Style("honey", "Honey", 12422484),
      new CustomTotems.Style("skull", "Skull", 7237230),
      new CustomTotems.Style("polar", "Polar", 11318720),
      new CustomTotems.Style("emerald_gaze", "Emerald Gaze", 11767136),
      new CustomTotems.Style("monkey", "Monkey", 9129000),
      new CustomTotems.Style("ocean_gaze", "Ocean Gaze", 11831378),
      new CustomTotems.Style("pocket", "Pocket", 12159567),
      new CustomTotems.Style("lilac_figure", "Lilac Figure", 8488609),
      new CustomTotems.Style("bright_hd", "Bright HD", 12225875),
      new CustomTotems.Style("blush", "Blush", 12225360),
      new CustomTotems.Style("robot", "Robot", 5461335),
      new CustomTotems.Style("pink_robot", "Pink Robot", 6906982),
      new CustomTotems.Style("dark_statue", "Dark Statue", 6184285),
      new CustomTotems.Style("spirit", "Spirit", 12829121),
      new CustomTotems.Style("wisp", "Wisp", 9605778)
   };
   private static volatile CustomTotems instance;
   public final Setting<String> style = this.add(new StringSetting("Style", "", "", true)).visible(() -> false);
   private final ItemStack[] icons = new ItemStack[STYLES.length + 1];
   private String cachedName;
   private Identifier cachedModel;

   public CustomTotems() {
      super("Custom Totems", "Swaps the totem of undying for one of many totem styles, in your hand, your inventory and when a totem pops.", Category.VISUALS);
      instance = this;
   }

   private static Identifier modelOf(String id) {
      return Identifier.of("sober", "totem/" + id);
   }

   private Identifier current() {
      String name = this.style.get();
      if (!name.equals(this.cachedName)) {
         this.cachedName = name;
         this.cachedModel = null;

         for (CustomTotems.Style s : STYLES) {
            if (s.id().equals(name)) {
               this.cachedModel = modelOf(s.id());
            }
         }
      }

      return this.cachedModel;
   }

   public static Identifier model(ItemStack stack, Identifier model) {
      CustomTotems module = instance;
      if (module != null && module.isActive() && VANILLA.equals(model) && stack.isOf(Items.TOTEM_OF_UNDYING)) {
         Identifier chosen = module.current();
         return chosen == null ? model : chosen;
      } else {
         return model;
      }
   }

   @Override
   public int presetCount() {
      return STYLES.length + 1;
   }

   @Override
   public String presetName(int index) {
      return index == 0 ? "Default" : STYLES[index - 1].title();
   }

   @Override
   public int presetColor(int index) {
      return index == 0 ? -2054070 : 0xFF000000 | STYLES[index - 1].color();
   }

   @Override
   public boolean presetActive(int index) {
      String name = this.style.get();
      return index == 0 ? name.isEmpty() || this.current() == null : STYLES[index - 1].id().equals(name);
   }

   @Override
   public void selectPreset(int index) {
      this.style.set(index == 0 ? "" : STYLES[index - 1].id());
      if (index > 0 && !this.isActive()) {
         this.setEnabled(true);
      }
   }

   @Override
   public String presetDescription() {
      return "Shows this totem in your hand, in your inventory and in the pop animation.";
   }

   @Override
   public ItemStack presetIcon(int index) {
      if (index >= 0 && index < this.icons.length) {
         if (this.icons[index] == null) {
            ItemStack stack = new ItemStack(Items.TOTEM_OF_UNDYING);
            if (index > 0) {
               stack.set(DataComponentTypes.ITEM_MODEL, modelOf(STYLES[index - 1].id()));
            }

            this.icons[index] = stack;
         }

         return this.icons[index];
      } else {
         return ItemStack.EMPTY;
      }
   }

   @Override
   public boolean showInHud() {
      return false;
   }

   @Override
   public boolean bindable() {
      return false;
   }

   private record Style(String id, String title, int color) {
   }
}
