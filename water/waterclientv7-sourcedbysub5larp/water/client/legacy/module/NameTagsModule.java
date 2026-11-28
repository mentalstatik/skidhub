package water.client.legacy.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.TextVisitFactory;
import net.minecraft.util.Formatting;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import water.client.internal.BooleanSetting;
import water.client.internal.DragCoordinates;
import water.client.internal.Draggable;
import water.client.internal.GlStateSnapshot;
import water.client.internal.GuiRenderEvent;
import water.client.internal.GuiTransforms;
import water.client.internal.KeyBindManager;
import water.client.internal.MsdfFontData;
import water.client.internal.MsdfFontMetrics;
import water.client.internal.MsdfFonts;
import water.client.internal.NumberSetting;
import water.client.internal.PlayerHealth;
import water.client.internal.Render2D;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.internal.UnderHand2D;
import water.client.internal.UnderHandRenderEvent;
import water.client.internal.WorldRenderEvent;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class NameTagsModule extends LegacyModule {
  private static final boolean annotationPresent =
      NameTagsModule.class.isAnnotationPresent(Draggable.class);
  private static final StyleSpriteSource STYLE_SPRITE_SOURCE = StyleSpriteSource.DEFAULT;
  private static NameTagsModule INSTANCE;
  private final SeparatorSetting displaySetting =
      this.getRunnable(new SeparatorSetting("Отображение"));
  private final BooleanSetting healthSetting =
      this.getRunnable(
          new BooleanSetting("Здоровье", "Показывать здоровье игрока рядом с именем.", true));
  private final BooleanSetting selfSetting =
      this.getRunnable(
          new BooleanSetting("Себя", "Также отображать свою табличку от третьего лица.", false));
  private final NumberSetting scaleSetting =
      this.getRunnable(
          new NumberSetting("Масштаб", "Общий размер табличек.")
              .computeAmount(0.5F, 2.0F)
              .setValue(1.0F));
  private final List<NameTagsModule.LabelLayout> labelLayouts = new ArrayList<>();
  private final Map<Integer, NameTagsModule.CachedLabel> cachedLabelsByInteger = new HashMap<>();
  private final Vector4f vector4F = new Vector4f();
  private long updatedAtMillis;
  private long timestamp;
  private boolean enabled;
  private static final Pattern PATTERN =
      Pattern.compile("[<\\[({‹〈«＜][\\s]*empty[\\s]*[>\\])}›〉»＞]", 2);
  private boolean primaryEnabled;

  public NameTagsModule() {
    super(
        "NameTags",
        "Рисует таблички с именами только над видимыми игроками.",
        LegacyCategory.VISUALS);
    this.updatedAtMillis = System.currentTimeMillis();
    this.timestamp = 1L;
    INSTANCE = this;
  }

  private static String substring(String text2) {
    int index = 0;
    while (index < text2.length() && Character.isWhitespace(text2.charAt(index))) {
      index++;
    }
    return text2.substring(index);
  }

  private static String substringWithString(String text2) {
    int length = text2.length();
    while (length > 0 && Character.isWhitespace(text2.charAt(length - 1))) {
      length--;
    }
    return text2.substring(0, length);
  }

  private Text computeText(PlayerEntity playerEntity) {
    Text text2 = matchesString(playerEntity);
    this.enabled = (text2 != null);
    return text2 != null ? text2 : Text.literal("NPC");
  }

  public static NameTagsModule getINSTANCEForINSTANCE() {
    NameTagsModule instance = LegacyModuleManager.getINSTANCE().isInstance(NameTagsModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private boolean canPerspective(PlayerEntity playerEntity) {
    if (playerEntity == this.instance.player) {
      return this.selfSetting.getValue() && !this.instance.options.getPerspective().isFirstPerson();
    } else {
      return playerEntity.isAlive()
          && !playerEntity.isRemoved()
          && playerEntity.getHealth() > 0.0F
          && !playerEntity.isInvisible();
    }
  }

  @Subscribe
  private void onHud(GuiRenderEvent guiRenderEvent) {
    boolean primaryEnabled2 = this.primaryEnabled;
    this.primaryEnabled = false;
    if (!annotationPresent || !primaryEnabled2) {
      if (!this.labelLayouts.isEmpty()) {
        DrawContext drawContext = guiRenderEvent.getDrawContext();
        for (NameTagsModule.LabelLayout labelLayout : this.labelLayouts) {
          boolean flag = !matchesLabelLayout(labelLayout);
          if (flag) {
            float x2 = labelLayout.x + labelLayout.width * 0.5F;
            float y2 = labelLayout.y + labelLayout.height * 0.5F;
            drawContext.getMatrices().pushMatrix();
            drawContext.getMatrices().translate(x2, y2);
            drawContext.getMatrices().scale(labelLayout.nativeScale, labelLayout.nativeScale);
            drawContext.getMatrices().translate(-x2, -y2);
          }
          Render2D.getBatchedBlurRenderer(drawContext);
          NameTagsModule nameTagsModule = this;
          this.computeCount(labelLayout);
          Render2D.flush();
          Render2D.getBatchedBlurRenderer(drawContext);
          nameTagsModule = this;
          this.getMatrices(drawContext, labelLayout);
          Render2D.flush();
          if (flag) {
            drawContext.getMatrices().popMatrix();
          }
        }
        return;
      }
    }
  }

  @Override
  protected void onDisable() {
    this.labelLayouts.clear();
    this.cachedLabelsByInteger.clear();
  }

  private boolean canId(PlayerEntity entity, float floatValue, long timestamp2) {
    NameTagsModule.CachedLabel cachedLabel = this.cachedLabelsByInteger.get(entity.getId());
    if (cachedLabel == null) {
      cachedLabel = new NameTagsModule.CachedLabel();
      this.cachedLabelsByInteger.put(entity.getId(), cachedLabel);
    }
    if (timestamp2 - cachedLabel.timestamp >= 150L) {
      cachedLabel.enabled = this.canCameraPosVec(entity, floatValue);
      cachedLabel.timestamp = timestamp2;
    }
    cachedLabel.primaryTimestamp = timestamp2;
    float floatValue2 = cachedLabel.enabled ? 1.0F : -1.0F;
    cachedLabel.quinaryAmount =
        MathHelper.clamp(
            cachedLabel.quinaryAmount + floatValue2 * ((float) this.timestamp / 150.0F),
            0.0F,
            1.0F);
    float floatValue3;
    cachedLabel.quaternaryAmount =
        floatValue3 =
            cachedLabel.quinaryAmount
                * cachedLabel.quinaryAmount
                * (3.0F - 2.0F * cachedLabel.quinaryAmount);
    cachedLabel.tertiaryAmount = 0.85F + 0.14999998F * floatValue3;
    return cachedLabel.enabled;
  }

  public static boolean canINSTANCE(PlayerEntity entity) {
    NameTagsModule nameTagsModule = getINSTANCEForINSTANCE();
    if (nameTagsModule == null || !nameTagsModule.isEnabled() || entity == null) {
      return false;
    }
    if (nameTagsModule.instance.player == null) {
      return false;
    }
    return !nameTagsModule.canPerspective(entity)
        ? false
        : nameTagsModule.instance.player.squaredDistanceTo(entity) <= 4096.0;
  }

  public static boolean canX(Entity entity) {
    if (entity instanceof PlayerEntity playerEntity) {
      return canINSTANCE(playerEntity);
    } else {
      NameTagsModule nameTagsModule = getINSTANCEForINSTANCE();
      if (nameTagsModule != null && nameTagsModule.isEnabled() && entity != null) {
        if (nameTagsModule.instance.player != null && nameTagsModule.instance.world != null) {
          double x2 = entity.getX();
          double y2 = entity.getY();
          double z = entity.getZ();
          for (PlayerEntity entity2 : nameTagsModule.instance.world.getPlayers()) {
            double doubleValue;
            double doubleValue2;
            double doubleValue3;
            if (nameTagsModule.canPerspective(entity2)
                && !(nameTagsModule.instance.player.squaredDistanceTo(entity2) > 4096.0)
                && !((doubleValue3 = x2 - entity2.getX()) * doubleValue3
                        + (doubleValue2 = z - entity2.getZ()) * doubleValue2
                    > 2.25)
                && y2 >= (doubleValue = entity2.getY() + entity2.getHeight()) - 1.0
                && y2 <= doubleValue + 7.0) {
              return true;
            }
          }
          return false;
        } else {
          return false;
        }
      } else {
        return false;
      }
    }
  }

  private void getString(NameTagsModule.CachedLabel cachedLabel, Text text2, int count2) {
    String string2 = text2.getString();
    String msdfFont2 = text2.toString();
    long updatedAtMillis2 = System.currentTimeMillis();
    if (cachedLabel.textRuns == null
        || cachedLabel.count != count2
        || !msdfFont2.equals(cachedLabel.msdfFont)
        || updatedAtMillis2 - cachedLabel.updatedAtMillis >= 500L) {
      cachedLabel.msdfFont = msdfFont2;
      cachedLabel.count = count2;
      cachedLabel.updatedAtMillis = updatedAtMillis2;
      List list = parseRuns(text2, string2);
      List blank = this.isBlank(list, count2);
      float amount2 = 0.0F;
      for (NameTagsModule.TextRun textRun :
          (java.lang.Iterable<NameTagsModule.TextRun>) (java.lang.Iterable<?>) blank) {
        amount2 += textRun.width;
      }
      cachedLabel.textRuns = blank;
      cachedLabel.amount = amount2;
    }
  }

  private static String computeString(float value) {
    return Integer.toString(MathHelper.ceil(value));
  }

  private void updateMsdfFontString(
      NameTagsModule.CachedLabel cachedLabel, String msdfFont2, int intValue, int intValue2) {
    if ((intValue << 16 | intValue2) != cachedLabel.primaryCount
        || !msdfFont2.equals(cachedLabel.msdfFontString)) {
      cachedLabel.msdfFontString = msdfFont2;
      cachedLabel.primaryCount = (intValue << 16 | intValue2);
      cachedLabel.primaryAmount = Render2D.width("heart", "A", intValue2);
      cachedLabel.secondaryAmount = Render2D.width("montserrat-medium", msdfFont2, intValue);
    }
  }

  private static String containsKey(
      MsdfFontData msdfFontData, StyleSpriteSource styleSpriteSource2, int intValue) {
    if (msdfFontData != null
        && (styleSpriteSource2 == null || styleSpriteSource2.equals(STYLE_SPRITE_SOURCE))
        && !msdfFontData.containsKey(intValue)) {
      String string2 = MsdfFontMetrics.computeString(intValue);
      if (string2 == null) {
        return null;
      }
      int intValue2 = 0;
      while (intValue2 < string2.length()) {
        int intValue3 = string2.codePointAt(intValue2);
        if (!Character.isWhitespace(intValue3) && !msdfFontData.containsKey(intValue3)) {
          return null;
        }
        intValue2 += Character.charCount(intValue3);
      }
      return string2;
    } else {
      return null;
    }
  }

  private void getMatrices(DrawContext drawContext, NameTagsModule.LabelLayout labelLayout) {
    float floatValue = labelLayout.y + labelLayout.quaternaryCount;
    float floatValue2 = floatValue - labelLayout.octonaryCount;
    if (labelLayout.enabled) {
      float floatValue3 = labelLayout.x + labelLayout.tertiaryCount;
      float count2 = labelLayout.count;
      float tertiaryAmount2 = labelLayout.tertiaryAmount;
      int colorTopLeft = computeCount(tertiaryAmount2);
      float tertiaryAmount3 = labelLayout.tertiaryAmount;
      int colorTopRight = computeCountWithAmount(tertiaryAmount3);
      float tertiaryAmount4 = labelLayout.tertiaryAmount;
      int colorBottomRight = computeCountWithAmount(tertiaryAmount4);
      float tertiaryAmount5 = labelLayout.tertiaryAmount;
      Render2D.applyRender2D(
          "waterclient",
          "x",
          floatValue3,
          (floatValue2 + 1.0F),
          count2,
          colorTopLeft,
          colorTopRight,
          colorBottomRight,
          computeCount(tertiaryAmount5));
    }
    float x2 = labelLayout.x + labelLayout.tertiaryCount + labelLayout.quaternaryAmount;
    for (NameTagsModule.TextRun textRun : labelLayout.textRuns) {
      int count3 = GlStateSnapshot.computeCount(textRun.color, labelLayout.tertiaryAmount);
      if (textRun.kind == 0) {
        boolean flag = "waterclient".equals(textRun.msdfFont);
        Render2D.applyRender2D(
            textRun.msdfFont,
            textRun.text,
            x2 + (flag ? 2.0F : 0.0F),
            floatValue2 + (flag ? 1.0F : 0.0F),
            labelLayout.count,
            count3);
      } else {
        label38:
        {
          float windowForGuiTransforms = GuiTransforms.getWindowForGuiTransforms();
          drawContext.getMatrices().pushMatrix();
          drawContext.getMatrices().scale(windowForGuiTransforms, windowForGuiTransforms);
          drawContext.getMatrices().translate(x2, floatValue2 + 1.0F);
          Matrix3x2fStack matrices = drawContext.getMatrices();
          matrices.scale(textRun.nativeScale, textRun.nativeScale);
          if (textRun.nativeFont != null) {
            if (!textRun.nativeFont.equals(STYLE_SPRITE_SOURCE)) {
              TextRenderer textRenderer = this.instance.textRenderer;
              MutableText mutableText = Text.literal(textRun.text);
              drawContext.drawText(
                  textRenderer,
                  mutableText.setStyle(Style.EMPTY.withFont(textRun.nativeFont)),
                  0,
                  0,
                  count3,
                  false);
              break label38;
            }
          }
          drawContext.drawText(this.instance.textRenderer, textRun.text, 0, 0, count3, false);
        }
        drawContext.getMatrices().popMatrix();
      }
      x2 += textRun.width;
    }
    if (labelLayout.icon != null) {
      float floatValue4 =
          labelLayout.x
              + labelLayout.tertiaryCount
              + labelLayout.quaternaryAmount
              + labelLayout.amount
              + labelLayout.senaryCount;
      Render2D.applyRender2D(
          "heart",
          "A",
          floatValue4,
          floatValue + labelLayout.octonaryCount,
          labelLayout.secondaryCount,
          GlStateSnapshot.computeCount(-42386, labelLayout.tertiaryAmount));
      Render2D.applyRender2D(
          "montserrat-medium",
          labelLayout.icon,
          floatValue4 + (labelLayout.primaryAmount + labelLayout.quinaryCount),
          floatValue,
          labelLayout.primaryCount,
          GlStateSnapshot.computeCount(-5196096, labelLayout.tertiaryAmount));
    }
  }

  private boolean canCameraPosVec(PlayerEntity entity, float tickProgress) {
    Vec3d cameraPosVec = this.instance.player.getCameraPosVec(tickProgress);
    Vec3d cameraPosVec2 = entity.getCameraPosVec(tickProgress);
    NameTagsModule nameTagsModule = this;
    Vec3d vec3d2 = cameraPosVec;
    Vec3d end = cameraPosVec2;
    Vec3d start = cameraPosVec;
    if (nameTagsModule.canType(start, end, entity)) {
      return true;
    }
    Vec3d vec3d3 = entity.getLerpedPos(tickProgress).add(0.0, entity.getHeight() * 0.5, 0.0);
    nameTagsModule = this;
    vec3d2 = cameraPosVec;
    cameraPosVec2 = vec3d3;
    return this.canType(cameraPosVec, vec3d3, entity);
  }

  private static Text firstReadableLine(Text text2) {
    if (text2 == null) {
      return null;
    }
    ArrayList arrayList = new ArrayList();
    MutableText[] mutableTextArray = new MutableText[] {Text.empty()};
    text2.visit(
        (style, text3) -> {
          int intValue = 0;
          for (int index = 0; index < text3.length(); index++) {
            if (text3.charAt(index) == '\n') {
              String string2 = text3.substring(intValue, index);
              if (!string2.isEmpty()) {
                mutableTextArray[0].append(Text.literal(string2).setStyle(style));
              }
              arrayList.add(mutableTextArray[0]);
              mutableTextArray[0] = Text.empty();
              intValue = index + 1;
            }
          }
          String string3 = text3.substring(intValue);
          if (!string3.isEmpty()) {
            mutableTextArray[0].append(Text.literal(string3).setStyle(style));
          }
          return Optional.empty();
        },
        Style.EMPTY);
    arrayList.add(mutableTextArray[0]);
    for (MutableText mutableText :
        (java.lang.Iterable<MutableText>) (java.lang.Iterable<?>) arrayList) {
      Text text4 = mutableText;
      if (!canString(text4)) {
        return mutableText;
      }
    }
    return null;
  }

  private static Text empty(Text text2, String text3) {
    MutableText mutableText = Text.empty();
    if (text2 != null && !text2.getString().isEmpty()) {
      mutableText.append(text2.copy());
      if (!text2.getString().endsWith(" ")) {
        mutableText.append(Text.literal(" "));
      }
    }
    mutableText.append(Text.literal(trim(text3)).formatted(Formatting.WHITE));
    return mutableText;
  }

  public static Text matchesString(PlayerEntity playerEntity) {
    Text displayName = matchesStringWithPlayerEntity(playerEntity);
    return playerEntity == MinecraftClient.getInstance().player
        ? StreamerModeModule.isEnabled(displayName)
        : displayName;
  }

  public static int getINSTANCE(float[] floatValues) {
    NameTagsModule nameTagsModule = getINSTANCEForINSTANCE();
    if (floatValues != null
        && floatValues.length >= 4
        && nameTagsModule != null
        && nameTagsModule.isEnabled()) {
      if (nameTagsModule.primaryEnabled) {
        int index = 0;
        for (NameTagsModule.LabelLayout labelLayout : nameTagsModule.labelLayouts) {
          if (!(labelLayout.tertiaryAmount <= 0.01F) && index * 4 + 3 < floatValues.length) {
            float floatValue = matchesLabelLayout(labelLayout) ? 1.0F : labelLayout.nativeScale;
            float floatValue2 = labelLayout.x + labelLayout.width * 0.5F;
            float floatValue3 = labelLayout.y + labelLayout.height * 0.5F;
            int index2 = index * 4;
            float x2 = labelLayout.x;
            floatValues[index2] =
                computeAmountWithAmountAmountAmount(floatValue2, x2, floatValue) - 2.0F;
            float y2 = labelLayout.y;
            floatValues[(index2 + 1)] = computeAmount(floatValue3, y2, floatValue) - 2.0F;
            floatValues[index2 + 2] = labelLayout.width * floatValue + 4.0F;
            floatValues[index2 + 3] = labelLayout.height * floatValue + 4.0F;
            index++;
          }
        }
        return index;
      }
    }
    return 0;
  }

  private static boolean matchesString(String text2) {
    if (text2 == null) {
      return true;
    }
    String text3 = text2.replaceAll("(?i)§[0-9a-fk-or]", "");
    String text4 = text3.trim();
    if ((text3 = trim(text4)).isEmpty()) {
      return true;
    }
    String text5 =
        text3.replaceAll("^[\\p{P}\\p{S}\\s]+", "").replaceAll("[\\p{P}\\p{S}\\s]+$", "");
    return text5.isEmpty() || text5.equalsIgnoreCase("empty");
  }

  private static boolean canString(Text text2) {
    if (text2 != null) {
      String string2 = text2.getString();
      if (!matchesString(string2)) {
        return false;
      }
    }
    return true;
  }

  private void computeCount(NameTagsModule.LabelLayout labelLayout) {
    Render2D.applyRender2DWithAmountAmountAmount(
        labelLayout.x,
        labelLayout.y,
        labelLayout.width,
        labelLayout.height,
        labelLayout.septenaryCount,
        GlStateSnapshot.computeCount(-1778384896, labelLayout.tertiaryAmount));
  }

  private List isBlank(List list, int intValue) {
    ArrayList arrayList = new ArrayList();
    MsdfFontData blank = MsdfFonts.isBlank("montserrat-semibold");
    float nativeScale2 = Math.max(1.0F, Math.round(intValue / 7.5F));
    for (NameTagsModule.LabelStyle labelStyle :
        (java.lang.Iterable<NameTagsModule.LabelStyle>) (java.lang.Iterable<?>) list) {
      if (labelStyle.getPrimaryString() != null) {
        float width2 =
            Render2D.width(labelStyle.getPrimaryString(), labelStyle.getString(), intValue);
        arrayList.add(
            new NameTagsModule.TextRun(
                0,
                labelStyle.getString(),
                labelStyle.getPrimaryString(),
                null,
                labelStyle.getCount(),
                width2,
                1.0F));
      } else {
        String string2 = labelStyle.getString();
        int intValue2 = 0;
        while (intValue2 < string2.length()) {
          int intValue3 = intValue2;
          StyleSpriteSource styleSpriteSource2 = labelStyle.getStyleSpriteSource();
          int intValue4 = string2.codePointAt(intValue2);
          MsdfFontData msdfFontData = blank;
          boolean flag = isWhitespace(styleSpriteSource2, blank, intValue4);
          while (intValue2 < string2.length()) {
            styleSpriteSource2 = labelStyle.getStyleSpriteSource();
            int intValue5 = string2.codePointAt(intValue2);
            msdfFontData = blank;
            MsdfFontData msdfFontData3 = blank;
            StyleSpriteSource styleSpriteSource6 = styleSpriteSource2;
            if (isWhitespace(styleSpriteSource6, msdfFontData3, intValue5) != flag) {
              break;
            }
            intValue2 += Character.charCount(string2.codePointAt(intValue2));
          }
          String text2 = string2.substring(intValue3, intValue2);
          if (flag) {
            arrayList.add(
                new NameTagsModule.TextRun(
                    0,
                    text2,
                    "montserrat-semibold",
                    null,
                    labelStyle.getCount(),
                    Render2D.width("montserrat-semibold", text2, intValue),
                    1.0F));
          } else {
            StyleSpriteSource styleSpriteSource7 = labelStyle.getStyleSpriteSource();
            int count2 = labelStyle.getCount();
            StyleSpriteSource styleSpriteSource8 = labelStyle.getStyleSpriteSource();
            arrayList.add(
                new NameTagsModule.TextRun(
                    1,
                    text2,
                    null,
                    styleSpriteSource7,
                    count2,
                    this.getWidth(text2, styleSpriteSource8) * nativeScale2,
                    nativeScale2));
          }
        }
      }
    }
    return arrayList;
  }

  private int getWidth(String string2, StyleSpriteSource font) {
    return font != null && !font.equals(STYLE_SPRITE_SOURCE)
        ? this.instance.textRenderer.getWidth(
            Text.literal(string2).setStyle(Style.EMPTY.withFont(font)))
        : this.instance.textRenderer.getWidth(string2);
  }

  public static String isBlank(int intValue, boolean flag) {
    String text2 = isBlankWithCountEnabled(intValue, flag);
    MsdfFontData blank = MsdfFonts.isBlank("montserrat-semibold");
    if (blank == null) {
      return text2;
    }
    int intValue2 = 0;
    while (intValue2 < text2.length()) {
      int intValue3 = text2.codePointAt(intValue2);
      if (!Character.isWhitespace(intValue3) && !blank.containsKey(intValue3)) {
        return "";
      }
      intValue2 += Character.charCount(intValue3);
    }
    return text2;
  }

  private static Text matchesStringWithPlayerEntity(PlayerEntity playerEntity) {
    Text text2;
    if (playerEntity.getScoreboardTeam() instanceof Team team) {
      text2 = team.getPrefix();
    } else {
      text2 = null;
    }
    Text text3;
    boolean flag;
    label45:
    {
      text3 = text2;
      if (text3 != null) {
        String string2 = text3.getString();
        if (!matchesString(string2)) {
          flag = true;
          break label45;
        }
      }
      flag = false;
    }
    boolean flag2 = flag;
    String string3 = playerEntity.getName().getString();
    if (!matchesString(string3)) {
      Text text4 = flag2 ? text3 : null;
      return empty(text4, string3);
    } else if (flag2) {
      return text3.copy();
    } else {
      Text text5 = getY(playerEntity);
      if (text5 != null) {
        return text5;
      } else {
        Text customName = playerEntity.getCustomName();
        if (!canString(customName)) {
          return customName.copy();
        } else {
          String text6 = playerEntity.getGameProfile().name();
          if (!matchesString(text6)) {
            Object value = null;
            Text text7 = (Text) value;
            return empty(text7, text6);
          } else {
            String nameForScoreboard = playerEntity.getNameForScoreboard();
            if (!matchesString(nameForScoreboard)) {
              Object value2 = null;
              Text text8 = (Text) value2;
              return empty(text8, nameForScoreboard);
            } else {
              return null;
            }
          }
        }
      }
    }
  }

  public static String isBlankWithCountEnabled(int intValue, boolean flag) {
    MsdfFontData blank = MsdfFonts.isBlank("montserrat-semibold");
    StyleSpriteSource styleSpriteSource2 = STYLE_SPRITE_SOURCE;
    String text2 = containsKey(blank, styleSpriteSource2, intValue);
    return text2 != null
        ? text2
        : new String(Character.toChars(flag ? Character.toUpperCase(intValue) : intValue));
  }

  private void computeCount(
      UnderHand2D underHand2D, NameTagsModule.LabelLayout labelLayout, float floatValue) {
    float floatValue2 = labelLayout.x + labelLayout.width * 0.5F;
    float floatValue3 = labelLayout.y + labelLayout.height * 0.5F;
    float x2 = labelLayout.x;
    float x3 = computeAmountWithAmountAmountAmount(floatValue2, x2, floatValue);
    float y2 = labelLayout.y;
    underHand2D.updateBufferBuilder(
        x3,
        computeAmount(floatValue3, y2, floatValue),
        labelLayout.width * floatValue,
        labelLayout.height * floatValue,
        labelLayout.septenaryCount * floatValue,
        GlStateSnapshot.computeCount(-1778384896, labelLayout.tertiaryAmount));
    float floatValue4 = labelLayout.y + labelLayout.quaternaryCount;
    float floatValue5 = floatValue4 - labelLayout.octonaryCount;
    if (labelLayout.enabled) {
      float floatValue6 = labelLayout.x + labelLayout.tertiaryCount;
      float floatValue8 = computeAmountWithAmountAmountAmount(floatValue2, floatValue6, floatValue);
      float floatValue9 = floatValue5 + 1.0F;
      floatValue6 = computeAmount(floatValue3, floatValue9, floatValue);
      floatValue9 = labelLayout.count * floatValue;
      float tertiaryAmount2 = labelLayout.tertiaryAmount;
      int argb = computeCount(tertiaryAmount2);
      float tertiaryAmount3 = labelLayout.tertiaryAmount;
      int argb2 = computeCountWithAmount(tertiaryAmount3);
      float tertiaryAmount4 = labelLayout.tertiaryAmount;
      int argb3 = computeCountWithAmount(tertiaryAmount4);
      float tertiaryAmount5 = labelLayout.tertiaryAmount;
      underHand2D.msdfText(
          "waterclient",
          "x",
          floatValue8,
          floatValue6,
          floatValue9,
          argb,
          argb2,
          argb3,
          computeCount(tertiaryAmount5));
    }
    float floatValue11 = labelLayout.x + labelLayout.tertiaryCount + labelLayout.quaternaryAmount;
    for (NameTagsModule.TextRun textRun : labelLayout.textRuns) {
      int count2 = GlStateSnapshot.computeCount(textRun.color, labelLayout.tertiaryAmount);
      if (textRun.kind == 0) {
        boolean flag = "waterclient".equals(textRun.msdfFont);
        String msdfFont2 = textRun.msdfFont;
        String text2 = textRun.text;
        float floatValue12 = floatValue11 + (flag ? 2.0F : 0.0F);
        float floatValue13 =
            computeAmountWithAmountAmountAmount(floatValue2, floatValue12, floatValue);
        underHand2D.applyUnderHand2D(
            msdfFont2,
            text2,
            floatValue13,
            computeAmount(floatValue3, (floatValue5 + (flag ? 1.0F : 0.0F)), floatValue),
            labelLayout.count * floatValue,
            count2);
      } else {
        MutableText mutableText;
        label38:
        {
          if (textRun.nativeFont != null) {
            if (!textRun.nativeFont.equals(STYLE_SPRITE_SOURCE)) {
              mutableText = Text.literal(textRun.text);
              mutableText = mutableText.setStyle(Style.EMPTY.withFont(textRun.nativeFont));
              break label38;
            }
          }
          mutableText = Text.literal(textRun.text);
        }
        float x4 = computeAmountWithAmountAmountAmount(floatValue2, floatValue11, floatValue);
        float y3 = computeAmount(floatValue3, (floatValue5 + 1.0F), floatValue);
        underHand2D.getWindow(mutableText, x4, y3, textRun.nativeScale * floatValue, count2);
      }
      floatValue11 += textRun.width;
    }
    if (labelLayout.icon != null) {
      float floatValue15 =
          labelLayout.x
              + labelLayout.tertiaryCount
              + labelLayout.quaternaryAmount
              + labelLayout.amount
              + labelLayout.senaryCount;
      float floatValue16 =
          computeAmountWithAmountAmountAmount(floatValue2, floatValue15, floatValue);
      float floatValue17 = floatValue4 + labelLayout.octonaryCount;
      underHand2D.applyUnderHand2D(
          "heart",
          "A",
          floatValue16,
          computeAmount(floatValue3, floatValue17, floatValue),
          labelLayout.secondaryCount * floatValue,
          GlStateSnapshot.computeCount(-42386, labelLayout.tertiaryAmount));
      String icon2 = labelLayout.icon;
      float floatValue18 = floatValue15 + (labelLayout.primaryAmount + labelLayout.quinaryCount);
      floatValue16 = computeAmountWithAmountAmountAmount(floatValue2, floatValue18, floatValue);
      underHand2D.applyUnderHand2D(
          "montserrat-medium",
          icon2,
          floatValue16,
          computeAmount(floatValue3, floatValue4, floatValue),
          labelLayout.primaryCount * floatValue,
          GlStateSnapshot.computeCount(-5196096, labelLayout.tertiaryAmount));
    }
  }

  @Subscribe
  private void onUnderHand(UnderHandRenderEvent underHandRenderEvent) {
    if (annotationPresent) {
      if (!this.labelLayouts.isEmpty()) {
        this.primaryEnabled = true;
        UnderHand2D instance = underHandRenderEvent.getINSTANCE();
        for (NameTagsModule.LabelLayout labelLayout : this.labelLayouts) {
          float floatValue = matchesLabelLayout(labelLayout) ? 1.0F : labelLayout.nativeScale;
          this.computeCount(instance, labelLayout, floatValue);
          instance.clearForUnderHand2D();
        }
        return;
      }
    }
  }

  private static String trim(String text2) {
    return PATTERN.matcher(text2).replaceAll("").trim();
  }

  private static Text getY(PlayerEntity playerEntity) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.world == null) {
      return null;
    }
    Text text2 = null;
    double NEGATIVE_INFINITY = Double.NEGATIVE_INFINITY;
    double doubleValue = playerEntity.getY() + playerEntity.getHeight();
    for (Entity entity : instance.world.getEntities()) {
      if (entity != playerEntity && !(entity instanceof PlayerEntity)) {
        double doubleValue2 = entity.getX() - playerEntity.getX();
        double doubleValue3 = entity.getZ() - playerEntity.getZ();
        double y2 = entity.getY();
        if (!(doubleValue2 * doubleValue2 + doubleValue3 * doubleValue3 > 2.25)
            && !(y2 < doubleValue - 1.0)
            && !(y2 > doubleValue + 7.0)) {
          Text text3;
          if (entity instanceof TextDisplayEntity textDisplayEntity) {
            text3 = textDisplayEntity.getText();
          } else {
            text3 = entity.getCustomName();
          }
          Text text5 = firstReadableLine(text3);
          if (text5 != null && y2 > NEGATIVE_INFINITY) {
            text2 = text5;
            NEGATIVE_INFINITY = y2;
          }
        }
      }
    }
    return text2;
  }

  private static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    return floatValue + (floatValue2 - floatValue) * floatValue3;
  }

  private static float computeAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return floatValue + (floatValue2 - floatValue) * floatValue3;
  }

  private void pruneCache(long longValue) {
    if (!this.cachedLabelsByInteger.isEmpty()) {
      var collection = this.cachedLabelsByInteger.values();
      long longValue2 = longValue;
      collection.removeIf(cachedLabel -> longValue2 - cachedLabel.primaryTimestamp > 1000L);
    }
  }

  private static int max(float floatValue) {
    return Math.max(1, Math.round(floatValue));
  }

  private static List parseRuns(Text text2, String text3) {
    ArrayList arrayList = new ArrayList();
    MsdfFontData blank = MsdfFonts.isBlank("montserrat-semibold");
    boolean flag = text3.codePoints().anyMatch(MsdfFontMetrics::matchesCount);
    StringBuilder builder = new StringBuilder();
    int[] intValues = new int[] {-1};
    StyleSpriteSource[] styleSpriteSourceArray = new StyleSpriteSource[] {STYLE_SPRITE_SOURCE};
    text2.visit(
        (style, text4) -> {
          TextVisitFactory.visitFormatted(
              text4,
              style,
              (intValue, var7xx, intValue2) -> {
                int var12xx =
                    var7xx.getColor() != null ? 0xFF000000 | var7xx.getColor().getRgb() : -1;
                StyleSpriteSource styleSpriteSource2 = STYLE_SPRITE_SOURCE;
                if (intValue2 == 9889) {
                  if (!builder.isEmpty()) {
                    arrayList.add(
                        new NameTagsModule.LabelStyle(
                            builder.toString(), intValues[0], styleSpriteSourceArray[0]));
                    builder.setLength(0);
                  }
                  arrayList.add(
                      new NameTagsModule.LabelStyle(
                          "L", var12xx, STYLE_SPRITE_SOURCE, "waterclient"));
                  return true;
                } else {
                  if ((var12xx != intValues[0]
                          || !styleSpriteSource2.equals(styleSpriteSourceArray[0]))
                      && !builder.isEmpty()) {
                    arrayList.add(
                        new NameTagsModule.LabelStyle(
                            builder.toString(), intValues[0], styleSpriteSourceArray[0]));
                    builder.setLength(0);
                  }
                  intValues[0] = var12xx;
                  styleSpriteSourceArray[0] = styleSpriteSource2;
                  String text5 = containsKey(blank, styleSpriteSource2, intValue2);
                  if (text5 != null) {
                    builder.append(text5);
                  } else if (flag) {
                    builder.appendCodePoint(Character.toUpperCase(intValue2));
                  } else {
                    builder.appendCodePoint(intValue2);
                  }
                  return true;
                }
              });
          return Optional.empty();
        },
        Style.EMPTY);
    if (!builder.isEmpty()) {
      arrayList.add(
          new NameTagsModule.LabelStyle(
              builder.toString(), intValues[0], styleSpriteSourceArray[0]));
    }
    List list = arrayList;
    remove(list);
    if (arrayList.isEmpty()) {
      arrayList.add(new NameTagsModule.LabelStyle(text3, -1, STYLE_SPRITE_SOURCE));
    }
    return arrayList;
  }

  private static int computeCount(float floatValue) {
    return GlStateSnapshot.computeCount(-7695373, floatValue);
  }

  private static boolean matchesLabelLayout(NameTagsModule.LabelLayout labelLayout) {
    return Math.abs(labelLayout.nativeScale - 1.0F) < 0.001F;
  }

  public static boolean matchesStringWithString(String text2) {
    return text2 != null && text2.codePoints().anyMatch(MsdfFontMetrics::matchesCount);
  }

  private boolean canType(Vec3d start, Vec3d end, PlayerEntity entity) {
    BlockHitResult blockHitResult =
        this.instance.world.raycast(
            new RaycastContext(start, end, ShapeType.VISUAL, FluidHandling.NONE, entity));
    return blockHitResult == null || blockHitResult.getType() == Type.MISS;
  }

  private static int computeCountWithAmount(float floatValue) {
    return GlStateSnapshot.computeCount(-4938241, floatValue);
  }

  private static void remove(List list) {
    while (!list.isEmpty()) {
      NameTagsModule.LabelStyle labelStyle = (NameTagsModule.LabelStyle) list.get(0);
      if (isBlank(labelStyle)) {
        list.remove(0);
        continue;
      }
      break;
    }
    while (!list.isEmpty()) {
      NameTagsModule.LabelStyle labelStyle2 = (NameTagsModule.LabelStyle) list.get(list.size() - 1);
      if (!isBlank(labelStyle2)) {
        break;
      }
      list.remove(list.size() - 1);
    }
    if (!list.isEmpty()) {
      NameTagsModule.LabelStyle labelStyle3 = (NameTagsModule.LabelStyle) list.get(0);
      if (canStyleSpriteSource(labelStyle3)) {
        String string2 = labelStyle3.getString();
        String text2;
        if (!(text2 = substring(string2)).equals(labelStyle3.getString())) {
          list.set(
              0,
              new NameTagsModule.LabelStyle(
                  text2,
                  labelStyle3.getCount(),
                  labelStyle3.getStyleSpriteSource(),
                  labelStyle3.getPrimaryString()));
        }
      }
      int intValue;
      NameTagsModule.LabelStyle labelStyle4;
      NameTagsModule.LabelStyle labelStyle5 =
          labelStyle4 = (NameTagsModule.LabelStyle) list.get(intValue = list.size() - 1);
      if (canStyleSpriteSource(labelStyle5)) {
        String string3 = labelStyle4.getString();
        String text3;
        if (!(text3 = substringWithString(string3)).equals(labelStyle4.getString())) {
          list.set(
              intValue,
              new NameTagsModule.LabelStyle(
                  text3,
                  labelStyle4.getCount(),
                  labelStyle4.getStyleSpriteSource(),
                  labelStyle4.getPrimaryString()));
        }
      }
      while (!list.isEmpty()) {
        NameTagsModule.LabelStyle labelStyle6 = (NameTagsModule.LabelStyle) list.get(0);
        if (!isBlank(labelStyle6)) {
          break;
        }
        list.remove(0);
      }
      while (!list.isEmpty()) {
        NameTagsModule.LabelStyle labelStyle7 =
            (NameTagsModule.LabelStyle) list.get(list.size() - 1);
        if (!isBlank(labelStyle7)) {
          break;
        }
        list.remove(list.size() - 1);
      }
    }
  }

  private static boolean isBlank(NameTagsModule.LabelStyle labelStyle) {
    if (labelStyle.getPrimaryString() != null) {
      return false;
    } else {
      return labelStyle.getStyleSpriteSource() != null
              && !labelStyle.getStyleSpriteSource().equals(STYLE_SPRITE_SOURCE)
          ? labelStyle.getString().isEmpty()
          : labelStyle.getString().isBlank();
    }
  }

  private static boolean isWhitespace(
      StyleSpriteSource styleSpriteSource2, MsdfFontData msdfFontData, int intValue) {
    if (styleSpriteSource2 != null && !styleSpriteSource2.equals(STYLE_SPRITE_SOURCE)) {
      return false;
    } else {
      return intValue != 32 && !Character.isWhitespace(intValue)
          ? msdfFontData != null && msdfFontData.containsKey(intValue)
          : true;
    }
  }

  private static boolean canStyleSpriteSource(NameTagsModule.LabelStyle labelStyle) {
    return labelStyle.getPrimaryString() == null
        && (labelStyle.getStyleSpriteSource() == null
            || labelStyle.getStyleSpriteSource().equals(STYLE_SPRITE_SOURCE));
  }

  private Vector4f getTransform(
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Vec3d vec3d,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    Vector4f v =
        this.vector4F.set(
            (float) (doubleValue - vec3d.x),
            (float) (doubleValue2 - vec3d.y),
            (float) (doubleValue3 - vec3d.z),
            1.0F);
    matrix4f.transform(v);
    matrix4f2.transform(v);
    return v.w <= 1.0E-4F ? null : v;
  }

  @Subscribe
  private void onWorldRender(WorldRenderEvent worldRenderEvent) {
    this.labelLayouts.clear();
    if (this.instance.player != null && this.instance.world != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      this.timestamp = Math.max(1L, Math.min(updatedAtMillis2 - this.updatedAtMillis, 100L));
      this.updatedAtMillis = updatedAtMillis2;
      float amount2 = worldRenderEvent.getAmount();
      Vec3d vec3d =
          worldRenderEvent.getCamera() == null
              ? this.instance.gameRenderer.getCamera().getCameraPos()
              : worldRenderEvent.getCamera().getCameraPos();
      float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
      float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
      Matrix4f matrix4F = worldRenderEvent.getMatrix4F();
      Matrix4f primaryMatrix4F = worldRenderEvent.getPrimaryMatrix4F();
      boolean value = this.healthSetting.getValue();
      boolean instanceForInTagsSetting = GlobalsModule.isInstanceForInTagsSetting();
      float value2 = this.scaleSetting.getFloat();
      int count2 = max((7.0F * value2));
      int primaryCount2 = max((6.0F * value2));
      int secondaryCount2 = max((6.0F * value2));
      int tertiaryCount2 = Math.round(3.0F * value2);
      int quaternaryCount2 = Math.round(2.0F * value2);
      int quinaryCount2 = Math.round(2.0F * value2);
      int senaryCount2 = Math.round(3.0F * value2);
      int septenaryCount2 = Math.round(4.0F * value2);
      int octonaryCount2 = Math.max(1, Math.round(value2));
      for (PlayerEntity entity : this.instance.world.getPlayers()) {
        NameTagsModule nameTagsModule = this;
        if (nameTagsModule.canPerspective(entity)
            && !(this.instance.player.squaredDistanceTo(entity) > 4096.0)) {
          nameTagsModule = this;
          boolean flag = this.canId(entity, amount2, updatedAtMillis2);
          NameTagsModule.CachedLabel cachedLabel = this.cachedLabelsByInteger.get(entity.getId());
          float tertiaryAmount2 = cachedLabel == null ? 0.0F : cachedLabel.quaternaryAmount;
          if (!(tertiaryAmount2 <= 0.01F) || flag) {
            Vec3d lerpedPos = entity.getLerpedPos(amount2);
            double doubleValue = lerpedPos.y + entity.getHeight() + 0.35;
            double z = lerpedPos.z;
            double x2 = lerpedPos.x;
            nameTagsModule = this;
            Vector4f transform =
                this.getTransform(matrix4F, primaryMatrix4F, vec3d, x2, doubleValue, z);
            if (transform != null) {
              float floatValue =
                  (transform.x / transform.w * 0.5F + 0.5F) * windowAndFramebufferWidth;
              float floatValue2 =
                  (1.0F - (transform.y / transform.w * 0.5F + 0.5F)) * windowAndFramebufferHeight;
              if (!Float.isNaN(floatValue) && !Float.isNaN(floatValue2)) {
                nameTagsModule = this;
                Text text2 = this.computeText(entity);
                if (this.enabled) {
                  cachedLabel.text = text2;
                } else {
                  if (cachedLabel.text == null) {
                    continue;
                  }
                  text2 = cachedLabel.text;
                }
                nameTagsModule = this;
                this.getString(cachedLabel, text2, count2);
                String text4;
                if (value) {
                  float health = PlayerHealth.getHealth(entity);
                  text4 = computeString(health);
                } else {
                  text4 = null;
                }
                String msdfFont2 = text4;
                float primaryAmount2 = 0.0F;
                float secondaryAmount2 = 0.0F;
                if (msdfFont2 != null) {
                  nameTagsModule = this;
                  this.updateMsdfFontString(cachedLabel, msdfFont2, primaryCount2, secondaryCount2);
                  primaryAmount2 = cachedLabel.primaryAmount;
                  secondaryAmount2 = cachedLabel.secondaryAmount;
                }
                NameTagsModule.LabelLayout labelLayout = new NameTagsModule.LabelLayout();
                labelLayout.textRuns = cachedLabel.textRuns;
                labelLayout.amount = cachedLabel.amount;
                labelLayout.icon = msdfFont2;
                labelLayout.primaryAmount = primaryAmount2;
                labelLayout.secondaryAmount = secondaryAmount2;
                labelLayout.count = count2;
                labelLayout.primaryCount = primaryCount2;
                labelLayout.secondaryCount = secondaryCount2;
                labelLayout.tertiaryCount = tertiaryCount2;
                labelLayout.quaternaryCount = quaternaryCount2;
                labelLayout.quinaryCount = quinaryCount2;
                labelLayout.senaryCount = senaryCount2;
                labelLayout.septenaryCount = septenaryCount2;
                labelLayout.octonaryCount = octonaryCount2;
                labelLayout.tertiaryAmount = tertiaryAmount2;
                labelLayout.nativeScale = cachedLabel.tertiaryAmount;
                if (instanceForInTagsSetting) {
                  KeyBindManager INSTANCE2 = KeyBindManager.INSTANCE;
                  entity.getGameProfile().name();
                  INSTANCE2.matchesStateForKeyBindManager();
                }
                labelLayout.enabled = false;
                labelLayout.quaternaryAmount = 0.0F;
                float floatValue3 =
                    msdfFont2 == null ? 0.0F : primaryAmount2 + quinaryCount2 + secondaryAmount2;
                labelLayout.width =
                    tertiaryCount2 * 2.0F
                        + 0.0F
                        + cachedLabel.amount
                        + (msdfFont2 == null ? 0.0F : senaryCount2)
                        + floatValue3;
                labelLayout.height = count2 + quaternaryCount2 * 2.0F;
                labelLayout.x = floatValue - labelLayout.width * 0.5F;
                labelLayout.y = floatValue2 - labelLayout.height;
                labelLayout.quinaryAmount = transform.w;
                this.labelLayouts.add(labelLayout);
              }
            }
          }
        }
      }
      this.labelLayouts.sort(
          (labelLayout2, labelLayout3) ->
              Float.compare(labelLayout3.quinaryAmount, labelLayout2.quinaryAmount));
      this.pruneCache(updatedAtMillis2);
    }
  }

  public static final class CachedLabel {
    public List<NameTagsModule.TextRun> textRuns;
    public float amount;
    public float primaryAmount;
    public float secondaryAmount;
    public float tertiaryAmount;
    public float quaternaryAmount;
    public float quinaryAmount;
    public long timestamp;
    public long primaryTimestamp;
    public long updatedAtMillis;
    public boolean enabled;
    public int count;
    public int primaryCount;
    public String msdfFont;
    public String msdfFontString;
    public Text text;
  }

  public static final class LabelLayout {
    public List<NameTagsModule.TextRun> textRuns;
    public float amount;
    public String icon;
    public float primaryAmount;
    public float secondaryAmount;
    public int count;
    public int primaryCount;
    public int secondaryCount;
    public int tertiaryCount;
    public int quaternaryCount;
    public int quinaryCount;
    public int senaryCount;
    public int septenaryCount;
    public int octonaryCount;
    public float tertiaryAmount;
    public float nativeScale;
    public boolean enabled;
    public float quaternaryAmount;
    public float width;
    public float height;
    public float x;
    public float y;
    public float quinaryAmount;
  }

  public static final class LabelStyle {
    private final String string;
    private final int count;
    private final StyleSpriteSource styleSpriteSource;
    private final String primaryString;

    public LabelStyle(
        String string2, int count2, StyleSpriteSource styleSpriteSource2, String primaryString2) {
      this.string = string2;
      this.count = count2;
      this.styleSpriteSource = styleSpriteSource2;
      this.primaryString = primaryString2;
    }

    public LabelStyle(String text2, int intValue, StyleSpriteSource styleSpriteSource2) {
      this(text2, intValue, styleSpriteSource2, null);
    }

    public LabelStyle(String text2, int intValue) {
      this(text2, intValue, NameTagsModule.STYLE_SPRITE_SOURCE, null);
    }

    public String getString() {
      return this.string;
    }

    public int getCount() {
      return this.count;
    }

    public String getPrimaryString() {
      return this.primaryString;
    }

    public StyleSpriteSource getStyleSpriteSource() {
      return this.styleSpriteSource;
    }
  }

  public record TextRun(
      int kind,
      String text,
      String msdfFont,
      StyleSpriteSource nativeFont,
      int color,
      float width,
      float nativeScale) {
    public int kind() {
      return this.kind;
    }

    public String text() {
      return this.text;
    }

    public String msdfFont() {
      return this.msdfFont;
    }

    public StyleSpriteSource nativeFont() {
      return this.nativeFont;
    }

    public int color() {
      return this.color;
    }

    public float width() {
      return this.width;
    }

    public float nativeScale() {
      return this.nativeScale;
    }
  }
}
