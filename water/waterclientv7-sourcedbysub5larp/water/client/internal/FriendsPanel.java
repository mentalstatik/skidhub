package water.client.internal;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureModule;
import water.client.module.features.FriendsModule;

public final class FriendsPanel {
  private final float secondaryAmount = 590.0F;

  private final float primaryAmount = 900.0F;

  private static final Pattern PATTERN = Pattern.compile("[A-Za-z0-9_]{1,16}");
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private String string = "";
  private String getString = "";
  private String message = "";
  private String get = "";
  private String primaryString = "";
  private float amount;
  private float waterclient_chatAnimDisplacement;
  private float nativeScale;

  public boolean isEnabled() {
    return this.enabled;
  }

  public void isEnabledAndInitialize() {
    this.enabled = true;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.message = "";
    FriendsModule.isEnabledForFriendsModule();
    LocalDataRepository.initialize();
    LocalDataRepository.initializeForLocalDataRepository();
    FeatureModule.ensureInitialized();
  }

  public void getParent() {
    if (this.enabled) {
      this.enabled = false;
      this.primaryEnabled = this.tertiaryEnabled = this.quaternaryEnabled = false;
      LocalDataRepository.primaryInitialize();
      GuiStateStore.getParent();
    }
  }

  public void getGUI_THEME_STATE(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    if (this.enabled) {
      LocalDataRepository.ensureInitialized();
      if (!"".isEmpty()) {
        this.message = "";
      }
      GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
      int alpha = guiTheme.getAlpha();
      int count = guiTheme.computeCount();
      this.nativeScale =
          Math.min(1.0F, Math.min((floatValue - 28.0F) / 900.0F, (floatValue2 - 28.0F) / 590.0F));
      this.amount = (floatValue - 900.0F * this.nativeScale) / 2.0F;
      this.waterclient_chatAnimDisplacement = (floatValue2 - 590.0F * this.nativeScale) / 2.0F;
      guiRenderer.applyGuiRenderer(0.0F, 0.0F, floatValue, floatValue2, 0.0F, -2080374784);
      guiRenderer.getMatrices();
      guiRenderer.getMatrices(this.amount, this.waterclient_chatAnimDisplacement);
      guiRenderer.getMatrices(this.nativeScale);
      guiRenderer.applyGuiRenderer(8.0F, 10.0F, 884.0F, 576.0F, 34.0F, 30.0F, -1342177280);
      guiRenderer.panelGlass(0.0F, 0.0F, 900.0F, 590.0F, 26.0F, 0.94F, 22.0F, -267250664);
      guiRenderer.rectOutline(
          0.0F, 0.0F, 900.0F, 590.0F, 26.0F, 1.0F, GuiColorMath.clamp(alpha, 0.38F));
      guiRenderer.applyGuiRenderer(
          30.0F, 12.0F, 260.0F, 54.0F, 35.0F, 24.0F, GuiColorMath.clamp(alpha, 0.18F));
      guiRenderer.text("WATER  /  SOCIAL", 28.0F, 27.0F, 10.5F, count);
      guiRenderer.text("Friends Hub", 28.0F, 55.0F, 27.0F, -526344);
      this.applyGuiRenderer(
          guiRenderer,
          248.0F,
          22.0F,
          94.0F,
          28.0F,
          LocalDataRepository.getList().size() + " requests",
          LocalDataRepository.getList().isEmpty() ? -14276305 : GuiColorMath.clamp(alpha, 0.25F),
          LocalDataRepository.getList().isEmpty() ? -7630952 : count);
      this.applyGuiRenderer(guiRenderer, 842.0F, "+", count);
      this.applyGuiRenderer(guiRenderer, 874.0F, "×", -4736318);
      guiRenderer.line(0.0F, 76.0F, 900.0F, 76.0F, 1.0F, 419430399);
      guiRenderer.applyGuiRenderer(342.0F, 76.0F, 1.0F, 514.0F, 0.0F, 553648127);
      this.applyFriendsPanel(guiRenderer, alpha, count);
      if (this.secondaryEnabled) {
        this.matches(guiRenderer, alpha, count);
      } else {
        this.applyFriendsPanelForGet(guiRenderer, alpha, count);
      }
      guiRenderer.getMatricesForBooleanValues();
    }
  }

  private void applyFriendsPanel(GuiRenderer guiRenderer, int intValue, int intValue2) {
    guiRenderer.applyGuiRenderer(22.0F, 94.0F, 298.0F, 40.0F, 12.0F, -1256514012);
    guiRenderer.rectOutline(
        22.0F,
        94.0F,
        298.0F,
        40.0F,
        12.0F,
        1.0F,
        this.primaryEnabled ? GuiColorMath.clamp(intValue, 0.75F) : 419430399);
    guiRenderer.text("⌕", 38.0F, 114.0F, 18.0F, this.primaryEnabled ? intValue2 : -9143931);
    String message2 =
        this.string.isEmpty()
            ? (this.primaryEnabled ? "|" : "Search friends")
            : this.string + (this.primaryEnabled ? "|" : "");
    guiRenderer.matchesState(
        message2, 62.0F, 114.0F, 13.0F, this.string.isEmpty() ? -8946554 : -1184014, 240.0F);
    float floatValue = 158.0F;
    var list = LocalDataRepository.getList();
    if (!list.isEmpty()) {
      guiRenderer.text("INCOMING REQUESTS", 24.0F, 158.0F, 10.0F, -8551795);
      for (int index = 0; index < Math.min(2, list.size()); index++) {
        String c = list.get(index);
        float y = 171.0F + index * 58;
        this.clamp(guiRenderer, 20.0F, y, 304.0F, 52.0F, false, intValue);
        float floatValue2 = y + 26.0F;
        this.getGUI_THEME_STATE(guiRenderer, 47.0F, floatValue2, intValue);
        guiRenderer.text(c, 72.0F, y + 20.0F, 13.5F, -657930);
        guiRenderer.text("wants to connect", 72.0F, y + 37.0F, 10.0F, -8946554);
        floatValue2 = y + 11.0F;
        int intValue3 = GuiColorMath.clamp(intValue, 0.9F);
        this.applyGuiRenderer(guiRenderer, 228.0F, floatValue2, 46.0F, "✓", intValue3, -15724268);
        floatValue2 = y + 11.0F;
        this.applyGuiRenderer(guiRenderer, 279.0F, floatValue2, 37.0F, "×", -13618374, -4670525);
      }
      floatValue = 171.0F + (Math.min(2, list.size()) * 58 + 16);
    }
    List list2 = this.filteredFriends();
    guiRenderer.text("YOUR FRIENDS  ·  " + list2.size(), 24.0F, floatValue, 10.0F, -8551795);
    floatValue += 14.0F;
    if (list2.isEmpty()) {
      guiRenderer.applyGuiRenderer(
          170.0F, floatValue + 70.0F, 30.0F, GuiColorMath.clamp(intValue, 0.13F));
      guiRenderer.text(
          "WA",
          170.0F - guiRenderer.matchesState("WA", 12.0F) / 2.0F,
          floatValue + 70.0F,
          12.0F,
          intValue2);
      this.matchesState(
          guiRenderer, "Your list is quiet", 170.0F, floatValue + 116.0F, 15.0F, -1249551);
      this.matchesState(
          guiRenderer, "Add a player to get started", 170.0F, floatValue + 137.0F, 11.0F, -8946554);
    } else {
      for (int index2 = 0; index2 < Math.min(7, list2.size()); index2++) {
        String get2 = (String) list2.get(index2);
        float y4 = floatValue + index2 * 55;
        boolean flag = get2.equalsIgnoreCase(this.get);
        LocalDataRepository.matchesState();
        this.clamp(guiRenderer, 20.0F, y4, 304.0F, 49.0F, flag, intValue);
        this.getGUI_THEME_STATE(guiRenderer, 48.0F, (y4 + 24.5F), intValue);
        guiRenderer.applyGuiRenderer(59.0F, y4 + 36.0F, 4.0F, -10130828);
        guiRenderer.matchesState(
            FriendsModule.isBlank(get2), 75.0F, y4 + 19.0F, 13.5F, flag ? -1 : -1710101, 200.0F);
        guiRenderer.text("Offline", 75.0F, y4 + 35.0F, 10.0F, -8946554);
        if (flag) {
          guiRenderer.applyGuiRenderer(316.0F, y4 + 10.0F, 3.0F, 29.0F, 2.0F, intValue2);
        }
      }
    }
  }

  private void applyFriendsPanelForGet(GuiRenderer guiRenderer, int intValue, int intValue2) {
    if (!this.get.isEmpty() && FriendsModule.isEnabledForINSTANCE(this.get)) {
      LocalDataRepository.matchesState();
      guiRenderer.text("FRIEND PROFILE", 374.0F, 111.0F, 10.0F, -8551795);
      guiRenderer.applyGuiRenderer(368.0F, 128.0F, 504.0F, 146.0F, 18.0F, -1524949468);
      guiRenderer.rectOutline(368.0F, 128.0F, 504.0F, 146.0F, 18.0F, 1.0F, 419430399);
      this.getGUI_THEME_STATE(guiRenderer, intValue);
      guiRenderer.matchesState(
          FriendsModule.isBlank(this.get), 475.0F, 162.0F, 22.0F, -526344, 245.0F);
      guiRenderer.text("@" + this.get, 475.0F, 184.0F, 11.0F, -8025452);
      this.applyGuiRenderer(
          guiRenderer, 475.0F, 201.0F, 72.0F, 25.0F, "●  Offline", 641614411, -7696488);
      this.applyGuiRendererWithGuiRendererAmountAmount(
          guiRenderer, 718.0F, 158.0F, 128.0F, 34.0F, "Remove friend", -13621974, -34686);
      guiRenderer.text("PRIVATE NICKNAME", 380.0F, 300.0F, 10.0F, -8551795);
      guiRenderer.applyGuiRenderer(368.0F, 312.0F, 355.0F, 38.0F, 11.0F, -1256514012);
      guiRenderer.rectOutline(
          368.0F,
          312.0F,
          355.0F,
          38.0F,
          11.0F,
          1.0F,
          this.quaternaryEnabled ? GuiColorMath.clamp(intValue, 0.8F) : 419430399);
      String text = this.primaryString + (this.quaternaryEnabled ? "|" : "");
      guiRenderer.matchesState(
          text.isEmpty() ? "Optional alias" : text,
          384.0F,
          331.0F,
          12.5F,
          text.isEmpty() ? -9407104 : -1184014,
          320.0F);
      this.applyGuiRendererWithGuiRendererAmountAmount(
          guiRenderer,
          733.0F,
          312.0F,
          65.0F,
          38.0F,
          "Save",
          GuiColorMath.clamp(intValue, 0.92F),
          -15724268);
      this.applyGuiRendererWithGuiRendererAmountAmount(
          guiRenderer, 806.0F, 312.0F, 66.0F, 38.0F, "Clear", -14013133, -3288874);
      this.matchesState(guiRenderer, intValue, intValue2, 380.0F);
    } else {
      this.applyGuiRenderer(guiRenderer, intValue, intValue2);
      this.matchesState(guiRenderer, intValue, intValue2, 332.0F);
    }
  }

  private void applyGuiRenderer(GuiRenderer guiRenderer, int intValue, int intValue2) {
    guiRenderer.applyGuiRenderer(368.0F, 102.0F, 504.0F, 196.0F, 20.0F, -1524949468);
    guiRenderer.rectOutline(368.0F, 102.0F, 504.0F, 196.0F, 20.0F, 1.0F, 419430399);
    guiRenderer.applyGuiRenderer(
        548.0F, 130.0F, 144.0F, 90.0F, 34.0F, 22.0F, GuiColorMath.clamp(intValue, 0.16F));
    guiRenderer.applyGuiRenderer(620.0F, 159.0F, 35.0F, GuiColorMath.clamp(intValue, 0.15F));
    guiRenderer.applyGuiRenderer(620.0F, 159.0F, 25.0F, GuiColorMath.clamp(intValue, 0.22F));
    this.matchesState(guiRenderer, "WA", 620.0F, 159.0F, 12.0F, intValue2);
    this.matchesState(guiRenderer, "Build your circle", 620.0F, 212.0F, 22.0F, -526344);
    this.matchesState(
        guiRenderer,
        "Connect with other Water players and see when they are online.",
        620.0F,
        238.0F,
        11.5F,
        -7630694);
    this.applyGuiRendererWithGuiRendererAmountAmount(
        guiRenderer,
        548.0F,
        256.0F,
        144.0F,
        34.0F,
        "+  Add friend",
        GuiColorMath.clamp(intValue, 0.92F),
        -15658474);
  }

  private void matchesState(
      GuiRenderer guiRenderer, int intValue, int intValue2, float floatValue) {
    guiRenderer.text("FRIEND PROTECTION", 374.0F, floatValue, 10.0F, -8551795);
    float y = floatValue + 14.0F;
    boolean flag = FriendsModule.matchesStateForAntiAttackSetting();
    this.getGUI_THEME_STATE(
        guiRenderer,
        368.0F,
        y,
        158.0F,
        "Shield",
        "Anti Attack",
        "Blocks direct hits",
        flag,
        intValue);
    flag = FriendsModule.matchesState();
    this.getGUI_THEME_STATE(
        guiRenderer, 538.0F, y, 158.0F, "Aim", "Anti Trigger", "Skips friends", flag, intValue);
    flag = FriendsModule.matchesStateForEspColorSetting();
    this.getGUI_THEME_STATE(
        guiRenderer,
        708.0F,
        y,
        164.0F,
        "ESP",
        "Friend Highlight",
        "Accent outline",
        flag,
        intValue);
    guiRenderer.applyGuiRenderer(368.0F, y + 112.0F, 504.0F, 54.0F, 14.0F, -1894048220);
    guiRenderer.applyGuiRenderer(393.0F, y + 139.0F, 12.0F, GuiColorMath.clamp(intValue, 0.15F));
    this.matchesState(guiRenderer, "i", 393.0F, y + 139.0F, 10.0F, intValue2);
    guiRenderer.text("Nicknames stay private on this client.", 414.0F, y + 133.0F, 11.5F, -2039066);
    guiRenderer.text(
        "Protection applies only to accepted friends.", 414.0F, y + 149.0F, 10.0F, -8946554);
  }

  private void getGUI_THEME_STATE(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      String c,
      String c2,
      String c3,
      boolean flag,
      int intValue) {
    guiRenderer.applyGuiRenderer(
        x, y, floatValue, 98.0F, 15.0F, flag ? GuiColorMath.clamp(intValue, 0.12F) : -1843716572);
    guiRenderer.rectOutline(
        x,
        y,
        floatValue,
        98.0F,
        15.0F,
        1.0F,
        flag ? GuiColorMath.clamp(intValue, 0.42F) : 385875967);
    guiRenderer.text(
        c,
        x + 14.0F,
        y + 22.0F,
        10.0F,
        flag ? GuiStateStore.getGUI_THEME_STATE().getGuiTheme().computeCount() : -8946554);
    guiRenderer.text(c2, x + 14.0F, y + 47.0F, 13.0F, -986637);
    guiRenderer.text(c3, x + 14.0F, y + 64.0F, 9.5F, -8946554);
    this.applyGuiRenderer(guiRenderer, (x + floatValue - 49.0F), (y + 13.0F), flag, intValue);
  }

  private void matches(GuiRenderer guiRenderer, int intValue, int intValue2) {
    guiRenderer.text("ADD A FRIEND", 374.0F, 111.0F, 10.0F, -8551795);
    guiRenderer.text("Find your teammate", 374.0F, 147.0F, 25.0F, -526344);
    guiRenderer.text(
        "Send a request using their exact Minecraft username.", 374.0F, 171.0F, 11.5F, -8157038);
    guiRenderer.applyGuiRenderer(368.0F, 198.0F, 504.0F, 50.0F, 14.0F, -1256514012);
    guiRenderer.rectOutline(
        368.0F,
        198.0F,
        504.0F,
        50.0F,
        14.0F,
        1.0F,
        this.tertiaryEnabled ? GuiColorMath.clamp(intValue, 0.85F) : 419430399);
    String message2 =
        this.getString.isEmpty()
            ? (this.tertiaryEnabled ? "|" : "Minecraft username")
            : this.getString + (this.tertiaryEnabled ? "|" : "");
    guiRenderer.matchesState(
        message2, 386.0F, 223.0F, 14.0F, this.getString.isEmpty() ? -9407104 : -986637, 460.0F);
    boolean flag =
        PATTERN.matcher(this.getString).matches()
            && !FriendsModule.isEnabledForINSTANCE(this.getString);
    this.applyGuiRendererWithGuiRendererAmountAmount(
        guiRenderer,
        368.0F,
        262.0F,
        504.0F,
        42.0F,
        "Send friend request",
        flag ? GuiColorMath.clamp(intValue, 0.94F) : -14078926,
        flag ? -15724268 : -8946554);
    if (!this.message.isEmpty()) {
      guiRenderer.matchesState(
          this.message,
          378.0F,
          326.0F,
          11.0F,
          !this.message.toLowerCase(Locale.ROOT).contains("fail")
                  && !this.message.toLowerCase(Locale.ROOT).contains("not")
              ? intValue2
              : -35714,
          480.0F);
    }
    var listForLocalDataRepository = LocalDataRepository.getListForLocalDataRepository();
    guiRenderer.text(
        "PENDING REQUESTS  ·  " + listForLocalDataRepository.size(),
        374.0F,
        364.0F,
        10.0F,
        -8551795);
    for (int index = 0; index < Math.min(3, listForLocalDataRepository.size()); index++) {
      float y = 379 + index * 58;
      this.clamp(guiRenderer, 368.0F, y, 504.0F, 50.0F, false, intValue);
      this.getGUI_THEME_STATE(guiRenderer, 394.0F, (y + 25.0F), intValue);
      guiRenderer.text(listForLocalDataRepository.get(index), 420.0F, y + 20.0F, 13.0F, -986637);
      guiRenderer.text("Waiting for acceptance", 420.0F, y + 36.0F, 10.0F, -8946554);
      this.applyGuiRenderer(
          guiRenderer, 782.0F, y + 13.0F, 72.0F, 24.0F, "Pending", 587202559, -6775386);
    }
  }

  private List filteredFriends() {
    if (this.string.isBlank()) {
      return FriendsModule.isBlank();
    }
    String text = this.string.toLowerCase(Locale.ROOT);
    var stream = FriendsModule.isBlank().stream();
    return stream
        .filter(
            text2 ->
                text2.toLowerCase(Locale.ROOT).contains(text)
                    || FriendsModule.isBlank(text2).toLowerCase(Locale.ROOT).contains(text))
        .toList();
  }

  private void clamp(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      boolean flag,
      int intValue) {
    guiRenderer.applyGuiRenderer(
        x,
        y,
        floatValue,
        floatValue2,
        13.0F,
        flag ? GuiColorMath.clamp(intValue, 0.13F) : -1894114014);
    guiRenderer.rectOutline(
        x,
        y,
        floatValue,
        floatValue2,
        13.0F,
        1.0F,
        flag ? GuiColorMath.clamp(intValue, 0.5F) : 318767103);
  }

  private void getGUI_THEME_STATE(
      GuiRenderer guiRenderer, float floatValue, float floatValue2, int intValue) {
    guiRenderer.applyGuiRenderer(
        floatValue, floatValue2, 17.0F, GuiColorMath.clamp(intValue, 0.18F));
    this.matchesState(
        guiRenderer,
        "WA",
        floatValue,
        floatValue2,
        8.5F,
        GuiStateStore.getGUI_THEME_STATE().getGuiTheme().computeCount());
  }

  private void getGUI_THEME_STATE(GuiRenderer guiRenderer, int intValue) {
    guiRenderer.applyGuiRenderer(
        391.0F, 146.0F, 64.0F, 64.0F, 30.0F, 16.0F, GuiColorMath.clamp(intValue, 0.2F));
    guiRenderer.applyGuiRenderer(423.0F, 178.0F, 32.0F, GuiColorMath.clamp(intValue, 0.2F));
    this.matchesState(
        guiRenderer,
        "WA",
        423.0F,
        178.0F,
        12.0F,
        GuiStateStore.getGUI_THEME_STATE().getGuiTheme().computeCount());
  }

  private void applyGuiRenderer(
      GuiRenderer guiRenderer, float x, float y, boolean flag, int intValue) {
    guiRenderer.applyGuiRenderer(
        x, y, 36.0F, 21.0F, 11.0F, flag ? GuiColorMath.clamp(intValue, 0.9F) : -13091772);
    guiRenderer.applyGuiRenderer(flag ? x + 25.0F : x + 11.0F, y + 10.5F, 8.0F, -526344);
  }

  private void applyGuiRenderer(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      String c,
      int intValue,
      int intValue2) {
    guiRenderer.applyGuiRenderer(x, y, floatValue, floatValue2, floatValue2 / 2.0F, intValue);
    this.matchesState(
        guiRenderer, c, x + floatValue / 2.0F, y + floatValue2 / 2.0F, 10.0F, intValue2);
  }

  private void applyGuiRenderer(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      String c,
      int intValue,
      int intValue2) {
    guiRenderer.applyGuiRenderer(x, y, floatValue, 29.0F, 9.0F, intValue);
    this.matchesState(guiRenderer, c, x + floatValue / 2.0F, y + 14.5F, 12.0F, intValue2);
  }

  private void applyGuiRenderer(GuiRenderer guiRenderer, float floatValue, String c, int intValue) {
    guiRenderer.applyGuiRenderer(floatValue, 38.0F, 17.0F, -14078926);
    this.matchesState(guiRenderer, c, floatValue, 38.0F, 16.0F, intValue);
  }

  private void applyGuiRendererWithGuiRendererAmountAmount(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      String c,
      int intValue,
      int intValue2) {
    guiRenderer.applyGuiRenderer(x, y, floatValue, floatValue2, 11.0F, intValue);
    this.matchesState(
        guiRenderer, c, x + floatValue / 2.0F, y + floatValue2 / 2.0F, 12.0F, intValue2);
  }

  private void matchesState(
      GuiRenderer guiRenderer,
      String c,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue) {
    guiRenderer.text(
        c,
        floatValue - guiRenderer.matchesState(c, floatValue3) / 2.0F,
        floatValue2,
        floatValue3,
        intValue);
  }

  public void getParent(float floatValue, float floatValue2, int intValue) {
    if (intValue == 0) {
      float floatValue3 = (floatValue - this.amount) / this.nativeScale;
      float floatValue4 = (floatValue2 - this.waterclient_chatAnimDisplacement) / this.nativeScale;
      if (!matchesAmount(floatValue3, floatValue4, 0.0F, 0.0F, 900.0F, 590.0F)) {
        this.getParent();
      } else {
        if (matchesAmount(floatValue3, floatValue4, 856.0F, 18.0F, 36.0F, 40.0F)) {
          this.getParent();
        } else {
          if (matchesAmount(floatValue3, floatValue4, 824.0F, 18.0F, 36.0F, 40.0F)) {
            this.secondaryEnabled = true;
            this.tertiaryEnabled = true;
            this.getString = "";
            this.message = "";
          } else {
            if (matchesAmount(floatValue3, floatValue4, 22.0F, 94.0F, 298.0F, 40.0F)) {
              this.primaryEnabled = true;
              this.tertiaryEnabled = this.quaternaryEnabled = false;
            } else {
              if (this.secondaryEnabled) {
                if (matchesAmount(floatValue3, floatValue4, 368.0F, 198.0F, 504.0F, 50.0F)) {
                  this.tertiaryEnabled = true;
                  this.primaryEnabled = false;
                  return;
                }
                if (matchesAmount(floatValue3, floatValue4, 368.0F, 262.0F, 504.0F, 42.0F)) {
                  this.matches();
                  return;
                }
              } else {
                if (this.get.isEmpty() || !FriendsModule.isEnabledForINSTANCE(this.get)) {
                  if (matchesAmount(floatValue3, floatValue4, 548.0F, 256.0F, 144.0F, 34.0F)) {
                    this.secondaryEnabled = true;
                    this.tertiaryEnabled = true;
                    return;
                  }
                }
                if (!this.get.isEmpty()) {
                  if (matchesAmount(floatValue3, floatValue4, 718.0F, 158.0F, 128.0F, 34.0F)) {
                    LocalDataRepository.quaternaryInitialize();
                    this.get = "";
                    return;
                  }
                }
                if (!this.get.isEmpty()) {
                  if (matchesAmount(floatValue3, floatValue4, 368.0F, 312.0F, 355.0F, 38.0F)) {
                    this.quaternaryEnabled = true;
                    this.tertiaryEnabled = this.primaryEnabled = false;
                    return;
                  }
                }
                if (!this.get.isEmpty()) {
                  if (matchesAmount(floatValue3, floatValue4, 733.0F, 312.0F, 65.0F, 38.0F)) {
                    FriendsModule.isBlank(this.get, this.primaryString);
                    this.quaternaryEnabled = false;
                    return;
                  }
                }
                if (!this.get.isEmpty()) {
                  if (matchesAmount(floatValue3, floatValue4, 806.0F, 312.0F, 66.0F, 38.0F)) {
                    this.primaryString = "";
                    FriendsModule.isBlank(this.get, "");
                    this.quaternaryEnabled = false;
                    return;
                  }
                }
                float floatValue5 = this.get.isEmpty() ? 346.0F : 394.0F;
                if (matchesAmount(floatValue3, floatValue4, 368.0F, floatValue5, 158.0F, 98.0F)) {
                  FriendsModule.setValue();
                  return;
                }
                if (matchesAmount(floatValue3, floatValue4, 538.0F, floatValue5, 158.0F, 98.0F)) {
                  FriendsModule.setValueForAntiTriggerbotSetting();
                  return;
                }
                if (matchesAmount(floatValue3, floatValue4, 708.0F, floatValue5, 164.0F, 98.0F)) {
                  FriendsModule.setValueForEspColorSetting();
                  return;
                }
              }
              float floatValue6 = 158.0F;
              var list = LocalDataRepository.getList();
              if (!list.isEmpty()) {
                for (int index = 0; index < Math.min(2, list.size()); index++) {
                  float floatValue7 = 171.0F + index * 58;
                  if (matchesAmount(
                      floatValue3, floatValue4, 228.0F, (floatValue7 + 11.0F), 46.0F, 29.0F)) {
                    String text = list.get(index);
                    LocalDataRepository.tertiaryInitialize();
                    return;
                  }
                  if (matchesAmount(
                      floatValue3, floatValue4, 279.0F, (floatValue7 + 11.0F), 37.0F, 29.0F)) {
                    String text2 = list.get(index);
                    LocalDataRepository.tertiaryInitialize();
                    return;
                  }
                }
                floatValue6 = 171.0F + (Math.min(2, list.size()) * 58 + 16);
              }
              floatValue6 += 14.0F;
              List list2 = this.filteredFriends();
              for (int index2 = 0; index2 < Math.min(7, list2.size()); index2++) {
                float floatValue8 = floatValue6 + index2 * 55;
                if (matchesAmount(floatValue3, floatValue4, 20.0F, floatValue8, 304.0F, 49.0F)) {
                  this.get = (String) list2.get(index2);
                  this.primaryString = FriendsModule.computeString(this.get);
                  this.secondaryEnabled = false;
                  LocalDataRepository.primaryInitialize();
                  return;
                }
              }
            }
          }
        }
      }
    }
  }

  public void getParent(int intValue) {
    if (intValue == 256) {
      if (this.secondaryEnabled) {
        this.secondaryEnabled = false;
        this.tertiaryEnabled = false;
      } else {
        this.getParent();
      }
    } else if (intValue != 257 && intValue != 335) {
      if (intValue == 259) {
        if (this.tertiaryEnabled && !this.getString.isEmpty()) {
          this.getString = this.getString.substring(0, this.getString.length() - 1);
        } else if (this.primaryEnabled && !this.string.isEmpty()) {
          this.string = this.string.substring(0, this.string.length() - 1);
        } else if (this.quaternaryEnabled && !this.primaryString.isEmpty()) {
          this.primaryString = this.primaryString.substring(0, this.primaryString.length() - 1);
        }
      }
      long handle = MinecraftClient.getInstance().getWindow().getHandle();
      if ((GLFW.glfwGetKey(handle, 341) == 1 || GLFW.glfwGetKey(handle, 345) == 1)
          && intValue == 86) {
        String clipboard = MinecraftClient.getInstance().keyboard.getClipboard();
        if (this.tertiaryEnabled) {
          this.getString = clipboard.replaceAll("[^A-Za-z0-9_]", "");
          if (this.getString.length() > 16) {
            this.getString = this.getString.substring(0, 16);
          }
        } else if (this.primaryEnabled) {
          this.string = clipboard.substring(0, Math.min(32, clipboard.length()));
        } else if (this.quaternaryEnabled) {
          clipboard = clipboard.replaceAll("[\\r\\n=]", "");
          this.primaryString = clipboard.substring(0, Math.min(24, clipboard.length()));
        }
      }
    } else {
      if (this.tertiaryEnabled) {
        this.matches();
      }
    }
  }

  public void isISOControl(int intValue) {
    if (!Character.isISOControl(intValue)) {
      if (!this.tertiaryEnabled
          || this.getString.length() >= 16
          || !Character.isLetterOrDigit(intValue) && intValue != 95) {
        if (this.primaryEnabled && this.string.length() < 32) {
          this.string = this.string + Character.toString(intValue);
        } else if (this.quaternaryEnabled && this.primaryString.length() < 24 && intValue != 61) {
          this.primaryString = this.primaryString + Character.toString(intValue);
        }
      } else {
        this.getString = this.getString + Character.toString(intValue);
      }
    }
  }

  private void matches() {
    String get2 = this.getString.trim();
    if (!PATTERN.matcher(get2).matches()) {
      this.message = "Use 1-16 letters, numbers or _";
    } else if (FriendsModule.isEnabledForINSTANCE(get2)) {
      this.message = "Already friends with " + get2;
    } else if (LocalDataRepository.getListForLocalDataRepository().stream()
        .anyMatch(get2::equalsIgnoreCase)) {
      this.message = "Request already pending";
    } else {
      LocalDataRepository.secondaryInitialize();
      this.message = "Sending request...";
      this.getString = "";
      this.tertiaryEnabled = false;
    }
  }

  private static boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue >= floatValue3
        && floatValue2 >= floatValue4
        && floatValue <= floatValue3 + floatValue5
        && floatValue2 <= floatValue4 + floatValue6;
  }
}
