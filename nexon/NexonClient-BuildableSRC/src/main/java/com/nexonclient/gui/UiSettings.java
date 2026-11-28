package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.util.Colors;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class UiSettings {
   private static final Path FILE = NexonClient.configDirectory().resolve("ui.properties");
   public static UiSettings.Theme theme = UiSettings.Theme.OBSIDIAN;
   public static float panelOpacity = 0.47F;
   public static float backgroundDim = 0.25F;
   public static boolean animations = true;
   public static boolean ripples = true;
   public static boolean customTitleScreen = true;
   public static boolean showLockedModules = true;
   public static boolean sounds = true;
   public static float soundVolume = 0.8F;
   public static float uiScale = 1.0F;
   public static float windowSize = 0.85F;
   public static boolean startupIntro = true;
   public static boolean tutorialSeen = false;
   public static boolean themeModules = true;
   public static boolean menuBlur = true;
   public static boolean menuGlow = true;
   public static boolean menuPixelFont = false;
   public static ClientFont.Choice font = ClientFont.Choice.MINECRAFT;
   public static boolean ambientGlow = true;
   public static boolean frostedGlass = false;
   public static float menuScale = 1.0F;
   public static boolean toggleNotifications = true;
   public static boolean notifMoved = false;
   public static float notifX = 1.0F;
   public static float notifY = 0.0F;
   public static float notifScale = 1.0F;
   private static int fromAccent;
   private static int fromPanel;
   private static int fromCard;
   private static float fade = 1.0F;
   private static boolean loaded;

   private UiSettings() {
   }

   public static boolean useCustomTitleScreen() {
      if (!loaded) {
         load();
      }

      return customTitleScreen;
   }

   public static void ensureLoaded() {
      if (!loaded) {
         load();
      }
   }

   public static void setTheme(UiSettings.Theme next) {
      if (next != theme) {
         fromAccent = Ui.ACCENT;
         fromPanel = Ui.PANEL_BASE;
         fromCard = Ui.CARD_BASE;
         fade = 0.0F;
         theme = next;
         save();
      }
   }

   public static void chooseTheme(UiSettings.Theme next) {
      ensureLoaded();
      setTheme(next);
      ThemeColors.apply(next, themeModules);
   }

   public static void setThemeModules(boolean on) {
      ensureLoaded();
      themeModules = on;
      save();
      ThemeColors.apply(theme, on);
   }

   public static void tick(float dt) {
      if (!loaded) {
         load();
      }

      fade = animations ? Ui.approach(fade, 1.0F, dt, 7.0F) : 1.0F;
      float t = Ui.easeOut(fade);
      int accent = fade >= 1.0F ? theme.accent : Colors.lerp(fromAccent, theme.accent, t);
      int panel = fade >= 1.0F ? theme.panel | 0xFF000000 : Colors.lerp(fromPanel, theme.panel | 0xFF000000, t);
      int card = fade >= 1.0F ? theme.card | 0xFF000000 : Colors.lerp(fromCard, theme.card | 0xFF000000, t);
      Ui.applyPalette(accent, panel, card, panelOpacity, backgroundDim, theme.monochrome);
   }

   public static void load() {
      loaded = true;

      try {
         if (Files.exists(FILE)) {
            Properties p = new Properties();

            try (InputStream in = Files.newInputStream(FILE)) {
               p.load(in);
            }

            backgroundDim = clamp(parse(p.getProperty("backgroundDim"), backgroundDim), 0.0F, 0.7F);
            animations = Boolean.parseBoolean(p.getProperty("animations", String.valueOf(animations)));
            ripples = Boolean.parseBoolean(p.getProperty("ripples", String.valueOf(ripples)));
            customTitleScreen = Boolean.parseBoolean(p.getProperty("customTitleScreen", String.valueOf(customTitleScreen)));
            showLockedModules = Boolean.parseBoolean(p.getProperty("showLockedModules", String.valueOf(showLockedModules)));
            sounds = Boolean.parseBoolean(p.getProperty("sounds", String.valueOf(sounds)));
            soundVolume = clamp(parse(p.getProperty("soundVolume"), soundVolume), 0.0F, 1.0F);
            windowSize = clamp(parse(p.getProperty("windowSize"), windowSize), 0.6F, 1.0F);
            startupIntro = Boolean.parseBoolean(p.getProperty("startupIntro", String.valueOf(startupIntro)));
            tutorialSeen = Boolean.parseBoolean(p.getProperty("tutorialSeen", String.valueOf(tutorialSeen)));
            themeModules = Boolean.parseBoolean(p.getProperty("themeModules", String.valueOf(themeModules)));
            menuBlur = Boolean.parseBoolean(p.getProperty("menuBlur", String.valueOf(menuBlur)));
            menuGlow = Boolean.parseBoolean(p.getProperty("menuGlow", String.valueOf(menuGlow)));
            menuPixelFont = Boolean.parseBoolean(p.getProperty("menuPixelFont", String.valueOf(menuPixelFont)));
            font = ClientFont.Choice.byName(p.getProperty("font", font.name()));
            ambientGlow = Boolean.parseBoolean(p.getProperty("ambientGlow", String.valueOf(ambientGlow)));
            frostedGlass = Boolean.parseBoolean(p.getProperty("frostedGlass", String.valueOf(frostedGlass)));
            menuScale = clamp(parse(p.getProperty("menuScale"), menuScale), 0.8F, 1.3F);
            toggleNotifications = Boolean.parseBoolean(p.getProperty("toggleNotifications", String.valueOf(toggleNotifications)));
            notifMoved = Boolean.parseBoolean(p.getProperty("notifMoved", String.valueOf(notifMoved)));
            notifX = clamp(parse(p.getProperty("notifX"), notifX), 0.0F, 1.0F);
            notifY = clamp(parse(p.getProperty("notifY"), notifY), 0.0F, 1.0F);
            notifScale = clamp(parse(p.getProperty("notifScale"), notifScale), 0.6F, 1.6F);

            try {
               theme = UiSettings.Theme.valueOf(p.getProperty("theme", theme.name()));
            } catch (IllegalArgumentException var5) {
            }
         }
      } catch (Exception var7) {
         System.out.println("[Nexon Client] Could not load ui.properties: " + var7.getMessage());
      }

      fromAccent = theme.accent;
      fromPanel = theme.panel | 0xFF000000;
      fromCard = theme.card | 0xFF000000;
      fade = 1.0F;
   }

   public static void save() {
      try {
         Properties p = new Properties();
         p.setProperty("glassOpacity", String.valueOf(panelOpacity));
         p.setProperty("backgroundDim", String.valueOf(backgroundDim));
         p.setProperty("animations", String.valueOf(animations));
         p.setProperty("ripples", String.valueOf(ripples));
         p.setProperty("customTitleScreen", String.valueOf(customTitleScreen));
         p.setProperty("showLockedModules", String.valueOf(showLockedModules));
         p.setProperty("sounds", String.valueOf(sounds));
         p.setProperty("soundVolume", String.valueOf(soundVolume));
         p.setProperty("windowSize", String.valueOf(windowSize));
         p.setProperty("startupIntro", String.valueOf(startupIntro));
         p.setProperty("tutorialSeen", String.valueOf(tutorialSeen));
         p.setProperty("theme", theme.name());
         p.setProperty("themeModules", String.valueOf(themeModules));
         p.setProperty("menuBlur", String.valueOf(menuBlur));
         p.setProperty("menuGlow", String.valueOf(menuGlow));
         p.setProperty("menuPixelFont", String.valueOf(menuPixelFont));
         p.setProperty("font", font.name());
         p.setProperty("ambientGlow", String.valueOf(ambientGlow));
         p.setProperty("frostedGlass", String.valueOf(frostedGlass));
         p.setProperty("menuScale", String.valueOf(menuScale));
         p.setProperty("toggleNotifications", String.valueOf(toggleNotifications));
         p.setProperty("notifMoved", String.valueOf(notifMoved));
         p.setProperty("notifX", String.valueOf(notifX));
         p.setProperty("notifY", String.valueOf(notifY));
         p.setProperty("notifScale", String.valueOf(notifScale));
         Files.createDirectories(FILE.getParent());

         try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, "Nexon Client look and feel");
         }
      } catch (Exception var6) {
         System.out.println("[Nexon Client] Could not save ui.properties: " + var6.getMessage());
      }
   }

   private static float parse(String value, float fallback) {
      try {
         return value == null ? fallback : Float.parseFloat(value);
      } catch (NumberFormatException var3) {
         return fallback;
      }
   }

   private static float clamp(float v, float min, float max) {
      return Math.max(min, Math.min(max, v));
   }

   public static enum Theme {
      OBSIDIAN("Obsidian", "Silver on black", -2893857, 526603, 1118742, -1643531, -8549466, true),
      OCEAN("Ocean", "Cool deep blue", -11688961, 462102, 923426, -2955009, -12613922, false),
      EMERALD("Emerald", "Fresh green", -12723068, 397067, 858644, -3278881, -14507170, false),
      CRIMSON("Crimson", "Hot red", -42390, 1181449, 1838609, -11304, -2936769, false),
      AMETHYST("Amethyst", "Royal purple", -5669889, 788500, 1380128, -1582337, -8630304, false);

      public final String label;
      public final String tagline;
      public final int accent;
      public final int panel;
      public final int card;
      public final int steelLight;
      public final int steelDark;
      public final boolean monochrome;

      private Theme(String label, String tagline, int accent, int panel, int card, int steelLight, int steelDark, boolean monochrome) {
         this.label = label;
         this.tagline = tagline;
         this.accent = accent;
         this.panel = panel;
         this.card = card;
         this.steelLight = steelLight;
         this.steelDark = steelDark;
         this.monochrome = monochrome;
      }
   }
}
