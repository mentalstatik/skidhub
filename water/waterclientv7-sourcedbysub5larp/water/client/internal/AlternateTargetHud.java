package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.ItemStack;
import water.client.internal.alternate.LegitAuraModule;
import water.client.internal.alternate.PopChamsModule;

@Environment(EnvType.CLIENT)
public class AlternateTargetHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private static float amount = 0.0F;
  private static float primaryAmount = 0.0F;
  private static float secondaryAmount = 0.0F;
  private static float tertiaryAmount = 0.0F;
  private static float quaternaryAmount = 0.0F;
  private static String string;
  private static float health = -1.0F;
  private static long updatedAtMillis = 0L;
  public static TweenAnimation tweenAnimation = new TweenAnimation();
  private static final List<AlternateTargetHud.TargetState> TARGET_STATES = new ArrayList<>();
  private static final List<AlternateTargetHud.SkinDraw> SKIN_DRAWS = new ArrayList<>();

  public static void applyRenderer2D(Renderer2D renderer2D, DrawContext drawContext) {
    UnicodeFontCompatibility unicodeFontCompatibility = new UnicodeFontCompatibility(instance);
    AlternateRadarHud.ensureInitialized();
    LivingEntity livingEntity = LegitAuraModule.getLivingEntity();
    boolean flag = instance.currentScreen instanceof ChatScreen;
    boolean flag2 = false;
    if (livingEntity != null) {
      flag2 = true;
    } else if (flag && instance.player != null) {
      livingEntity = instance.player;
      flag2 = true;
    }
    tweenAnimation.matchesState();
    tweenAnimation.isDebug(flag2 ? 1.0 : 0.0, 0.8F, TweenEasings.ELASTIC_OUT);
    float amount2 = tweenAnimation.getAmount();
    if (amount2 <= 0.001F) {
      amount = 0.0F;
      primaryAmount = 0.0F;
      tertiaryAmount = 0.0F;
      secondaryAmount = 0.0F;
      quaternaryAmount = 0.0F;
      Object value2 = null;
      string = (String) value2;
    } else {
      Entity entity2 = livingEntity;
      getHealth(entity2);
      float floatValue = 0.0F;
      if (livingEntity != null) {
        Entity entity3 = livingEntity;
        String text = getName(entity3);
        floatValue =
            renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text, 17.0F).amount;
      }
      float floatValue2 = Math.max(150.0F, 52.0F + floatValue + 14.0F);
      float floatValue3 = (unicodeFontCompatibility.getWidth() - floatValue2) / 2.0F;
      float floatValue4 = (unicodeFontCompatibility.getHeight() - 56.0F) / 2.0F;
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("targetHUD", floatValue3, floatValue4, floatValue2, 56.0F);
      float amount3 = dragState.getAmount();
      float floatValue5 = dragState.getPrimaryAmount() + (20.0F - 20.0F * amount2);
      water.client.internal.alternate.HudModule.applyRenderer2D(
          renderer2D, amount3, floatValue5, floatValue2, 56.0F, 14.0F, amount2);
      renderer2D.applyRenderer2DForFloatValues(amount2);
      int color2 =
          AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), 0.9F);
      int color3 =
          AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(2, 1), 0.25F);
      renderer2D.applyRenderer2D(
          amount3, floatValue5 + 6.0F, 2.5F, 44.0F, 1.25F, color2, color2, color3, color3);
      renderer2D.applyRenderer2DForFloatValues();
      if (livingEntity instanceof PlayerEntity get) {
        float quaternaryAmount2 = dragState.getQuaternaryAmount();
        getUuid(
            renderer2D,
            drawContext,
            get,
            amount3,
            floatValue5,
            floatValue2,
            amount2,
            quaternaryAmount2);
      } else if (livingEntity instanceof LivingEntity livingEntity4) {
        getMaxHealth(renderer2D, livingEntity4, amount3, floatValue5, floatValue2, amount2);
      }
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
  }

  private static void getHealth(Entity entity2) {
    AlternateRadarHud.ensureInitialized();
    String string2 = entity2 == null ? null : entity2.getUuid().toString();
    if (!Objects.equals(string2, string)) {
      string = string2;
      updatedAtMillis = 0L;
      if (entity2 instanceof LivingEntity livingEntity) {
        float floatValue = Math.min(livingEntity.getHealth() / livingEntity.getMaxHealth(), 1.0F);
        health = livingEntity.getHealth();
        amount = (floatValue * 200.0F);
        tertiaryAmount = amount;
        secondaryAmount = amount;
        quaternaryAmount = amount;
      } else {
        health = -1.0F;
      }
    }
  }

  private static String getName(Entity entity2) {
    AlternateRadarHud.ensureInitialized();
    return entity2 instanceof CreeperEntity ? "Sad Creeper" : entity2.getName().getString();
  }

  private static void applyRenderer2D(
      Renderer2D renderer2D,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      boolean flag,
      float floatValue6,
      float floatValue7) {
    int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
    AlternateRadarHud.ensureInitialized();
    renderer2D.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        7.0F,
        3.5F,
        AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBAndAlternateTheme(), 0.1F));
    float floatValue8 = Math.min(floatValue4, 1.0F) * floatValue3;
    Math.min(flag ? quaternaryAmount : secondaryAmount, floatValue3);
    primaryAmount =
        FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
            primaryAmount, Math.min(floatValue5, 1.0F) * floatValue3, 0.3F);
    float floatValue9 = Math.min(primaryAmount, floatValue3 - floatValue8);
    float floatValue10;
    if (flag) {
      tertiaryAmount =
          FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
              tertiaryAmount, floatValue8, 0.35F);
      if (floatValue8 > quaternaryAmount) {
        quaternaryAmount = floatValue8;
      } else {
        quaternaryAmount =
            FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
                quaternaryAmount, floatValue8, 0.02F);
      }
      floatValue8 = tertiaryAmount;
      floatValue10 = quaternaryAmount;
    } else {
      amount = FrameInterpolation.getCurrentFpsWithAmountAmountAmount(amount, floatValue8, 0.35F);
      if (floatValue8 > secondaryAmount) {
        secondaryAmount = floatValue8;
      } else {
        secondaryAmount =
            FrameInterpolation.getCurrentFpsWithAmountAmountAmount(
                secondaryAmount, floatValue8, 0.02F);
      }
      floatValue8 = amount;
      floatValue10 = secondaryAmount;
    }
    if (floatValue10 > floatValue8 + 0.5F) {
      renderer2D.applyRenderer2D(
          floatValue + floatValue8,
          floatValue2,
          floatValue10 - floatValue8,
          7.0F,
          3.5F,
          AlternateColorUtils.getColor(-47289, 0.85F * floatValue7));
    }
    if (floatValue8 > 0.5F) {
      renderer2D.applyRenderer2D(
          (int) Math.floor(floatValue),
          (int) Math.floor(floatValue2 - 1.0F),
          (int) Math.ceil(floatValue8),
          (int) Math.ceil(9.0));
      int colorAndRound = AlternateColorUtils.getColorAndRound(rgbForLEGACY_ANIMATION, 1.35F);
      int colorAndRound2 = AlternateColorUtils.getColorAndRound(rgbForLEGACY_ANIMATION, 0.75F);
      renderer2D.applyRenderer2D(
          floatValue, floatValue2, floatValue3, colorAndRound, colorAndRound2);
      renderer2D.applyRenderer2DForClipAreas();
    }
    if (floatValue9 > 0.5F) {
      renderer2D.applyRenderer2D(
          floatValue + floatValue8,
          floatValue2,
          floatValue9,
          7.0F,
          3.5F,
          AlternateColorUtils.getColor(-601270, 0.9F * floatValue7));
    }
    if (floatValue6 > 0.01F) {
      renderer2D.applyRenderer2D(
          floatValue,
          floatValue2,
          floatValue3,
          7.0F,
          3.5F,
          AlternateColorUtils.getColor(-1, 0.45F * floatValue6 * floatValue7));
    }
  }

  private static float max(LivingEntity livingEntity) {
    AlternateRadarHud.ensureInitialized();
    float health2 = livingEntity.getHealth();
    if (health >= 0.0F && health2 < health - 0.01F) {
      updatedAtMillis = System.currentTimeMillis();
    }
    health = health2;
    return Math.max(0.0F, 1.0F - (float) (System.currentTimeMillis() - updatedAtMillis) / 320.0F);
  }

  private static int computeCount(float floatValue) {
    AlternateRadarHud.ensureInitialized();
    if (floatValue < 0.3F) {
      return -43691;
    } else {
      return floatValue < 0.6F ? -14003 : -1;
    }
  }

  private static void getUuid(
      Renderer2D renderer2D,
      DrawContext drawContext,
      PlayerEntity get,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    AlternateRadarHud.ensureInitialized();
    SkinTextures skin2 = null;
    if (instance.getNetworkHandler() != null) {
      PlayerListEntry playerListEntry =
          instance.getNetworkHandler().getPlayerListEntry(get.getUuid());
      if (playerListEntry != null) {
        skin2 = playerListEntry.getSkinTextures();
      }
    }
    if (skin2 == null) {
      skin2 = DefaultSkinHelper.getSkinTextures(get.getUuid());
    }
    if (drawContext != null && skin2 != null) {
      float floatValue6 = (float) Math.max(1.0, instance.getWindow().getScaleFactor());
      int size2 = Math.max(1, Math.round(34.0F * floatValue5 / floatValue6));
      SKIN_DRAWS.add(
          new AlternateTargetHud.SkinDraw(
              skin2,
              Math.round((floatValue + 10.0F * floatValue5) / floatValue6),
              Math.round(
                  ((floatValue2 - (20.0F - 20.0F * floatValue4))
                          + (floatValue2 + 10.0F - (floatValue2 - (20.0F - 20.0F * floatValue4)))
                              * floatValue5)
                      / floatValue6),
              size2,
              Renderer2D.Drawing.computeCountWithCountCount(-1, Math.round(floatValue4 * 255.0F))));
    }
    int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
    renderer2D.applyRenderer2DForFloatValues(floatValue4);
    renderer2D.applyRenderer2D(
        floatValue + 8.0F,
        floatValue2 + 8.0F,
        38.0F,
        38.0F,
        9.0F,
        AlternateColorUtils.getColor(rgbForLEGACY_ANIMATION, 0.65F),
        1.3F);
    renderer2D.applyRenderer2DForFloatValues();
    float floatValue7 = floatValue + 52.0F;
    float floatValue8 = floatValue3 - 60.0F;
    LivingEntity livingEntity = get;
    float floatValue9 = max(livingEntity);
    float maxHealth = get.getMaxHealth();
    float health2 = get.getHealth();
    float absorptionAmount = get.getAbsorptionAmount();
    renderer2D.applyRenderer2DForFloatValues(floatValue4);
    int intValue = 0;
    PopChamsModule popChamsModule =
        ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null
            ? ClientBootstrap.INSTANCE.manager.get(PopChamsModule.class)
            : null;
    if (popChamsModule != null
        && popChamsModule.enabled
        && PopChamsModule.targetHudBadgeSetting.isEnabled()
        && get != instance.player) {
      intValue = PopChamsModule.computeCount(get.getUuid());
    }
    float floatValue10 = 0.0F;
    if (intValue > 0) {
      String text = "×" + intValue;
      floatValue10 =
          renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text, 11.0F).amount + 12.0F;
      renderer2D.applyRenderer2D(
          floatValue7 + floatValue8 - floatValue10,
          floatValue2 + 9.0F,
          floatValue10,
          15.0F,
          7.5F,
          AlternateColorUtils.getColor(-2078648, 0.3F));
      renderer2D.applyRenderer2D(
          floatValue7 + floatValue8 - floatValue10,
          floatValue2 + 9.0F,
          floatValue10,
          15.0F,
          7.5F,
          AlternateColorUtils.getColor(-38037, 0.45F),
          1.0F);
      renderer2D.applyRenderer2D(
          FontRegistry.tertiaryFontObject,
          floatValue7 + floatValue8 - floatValue10 + 6.0F,
          floatValue2 + 13.5F,
          11.0F,
          text,
          -8739);
    }
    String string2 = get.getName().getString();
    renderer2D.applyRenderer2D(
        (int) Math.floor(floatValue7),
        (int) Math.floor(floatValue2),
        (int) Math.ceil(floatValue8 - floatValue10 - 4.0F),
        (int) Math.ceil(56.0));
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject, floatValue7, floatValue2 + 12.0F, 17.0F, string2, -1);
    renderer2D.applyRenderer2DForClipAreas();
    float floatValue11 = maxHealth > 0.0F ? health2 / maxHealth : 0.0F;
    String text2 = String.format("%.1f", health2 + absorptionAmount);
    float amount2 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text2, 16.0F).amount;
    float floatValue12 = floatValue2 + 33.0F;
    renderer2D.applyRenderer2D(
        FontRegistry.fontObject,
        floatValue7,
        floatValue12,
        11.0F,
        getAppend(get),
        AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBAndText2(), 0.85F));
    float floatValue13 = floatValue7 + floatValue8 - amount2;
    floatValue12 = floatValue2 + 31.0F;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue13,
        floatValue12,
        16.0F,
        text2,
        computeCount(floatValue11));
    floatValue13 = floatValue2 + 46.0F;
    float floatValue14 = maxHealth > 0.0F ? absorptionAmount / maxHealth : 0.0F;
    Renderer2D renderer2D2 = renderer2D;
    applyRenderer2D(
        renderer2D,
        floatValue7,
        floatValue13,
        floatValue8,
        floatValue11,
        floatValue14,
        false,
        floatValue9,
        floatValue4);
    renderer2D.applyRenderer2DForFloatValues();
    renderer2D2 = renderer2D;
    getArmor(renderer2D, get, floatValue, floatValue2, floatValue3, floatValue4, floatValue5);
  }

  private static String getAppend(PlayerEntity get) {
    AlternateRadarHud.ensureInitialized();
    StringBuilder builder = new StringBuilder();
    if (instance.getNetworkHandler() != null) {
      PlayerListEntry playerListEntry =
          instance.getNetworkHandler().getPlayerListEntry(get.getUuid());
      if (playerListEntry != null) {
        builder.append(playerListEntry.getLatency()).append(" ms");
      }
    }
    if (instance.player != null && get != instance.player) {
      if (builder.length() > 0) {
        builder.append("  ·  ");
      }
      builder.append(String.format("%.1f m", instance.player.distanceTo(get)));
    }
    return builder.length() == 0 ? " " : builder.toString();
  }

  private static void getMaxHealth(
      Renderer2D renderer2D,
      LivingEntity livingEntity,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
    renderer2D.applyRenderer2DForFloatValues(floatValue4);
    AlternateRadarHud.ensureInitialized();
    renderer2D.applyRenderer2D(
        floatValue + 8.0F,
        floatValue2 + 8.0F,
        38.0F,
        38.0F,
        9.0F,
        AlternateColorUtils.getColor(rgbForLEGACY_ANIMATION, 0.14F));
    renderer2D.applyRenderer2D(
        floatValue + 8.0F,
        floatValue2 + 8.0F,
        38.0F,
        38.0F,
        9.0F,
        AlternateColorUtils.getColor(rgbForLEGACY_ANIMATION, 0.45F),
        1.0F);
    renderer2D.applyRenderer2DForFloatValues();
    float floatValue5 = floatValue + 52.0F;
    float floatValue6 = floatValue3 - 60.0F;
    float floatValue7 = max(livingEntity);
    float floatValue8 =
        livingEntity.getMaxHealth() > 0.0F
            ? livingEntity.getHealth() / livingEntity.getMaxHealth()
            : 0.0F;
    renderer2D.applyRenderer2DForFloatValues(floatValue4);
    Entity entity2 = livingEntity;
    String text = getName(entity2);
    renderer2D.applyRenderer2D(
        (int) Math.floor(floatValue5),
        (int) Math.floor(floatValue2),
        (int) Math.ceil(floatValue6),
        (int) Math.ceil(56.0));
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject, floatValue5, floatValue2 + 12.0F, 17.0F, text, -1);
    renderer2D.applyRenderer2DForClipAreas();
    String text2 = String.format("%.1f", livingEntity.getHealth());
    float amount2 =
        renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, text2, 16.0F).amount;
    renderer2D.applyRenderer2D(
        FontRegistry.fontObject,
        floatValue5,
        floatValue2 + 33.0F,
        11.0F,
        "Health",
        AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBAndText2(), 0.85F));
    float floatValue9 = floatValue5 + floatValue6 - amount2;
    renderer2D.applyRenderer2D(
        FontRegistry.tertiaryFontObject,
        floatValue9,
        (floatValue2 + 31.0F),
        16.0F,
        text2,
        computeCount(floatValue8));
    floatValue9 = floatValue2 + 46.0F;
    applyRenderer2D(
        renderer2D,
        floatValue5,
        floatValue9,
        floatValue6,
        floatValue8,
        0.0F,
        true,
        floatValue7,
        floatValue4);
    renderer2D.applyRenderer2DForFloatValues();
  }

  private static void getArmor(
      Renderer2D renderer2D,
      PlayerEntity entity2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    AlternateRadarHud.ensureInitialized();
    if (entity2.getArmor() > 0) {
      EquipmentSlot[] equipmentSlotArray =
          new EquipmentSlot[] {
            EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET
          };
      for (int index = 0; index < 4; index++) {
        float floatValue6 = (floatValue + floatValue3 - 22.0F) - index * 18.0F;
        ItemStack equippedStack = entity2.getEquippedStack(equipmentSlotArray[index]);
        if (!equippedStack.isEmpty()) {
          float scaleFactor = instance.getWindow().getScaleFactor();
          TARGET_STATES.add(
              new AlternateTargetHud.TargetState(
                  entity2,
                  equippedStack,
                  (floatValue + ((floatValue6 + 0.5F) - floatValue) * floatValue5) / scaleFactor,
                  (floatValue2
                          + (((floatValue2 - 20.0F - ((1.0F - floatValue4) * 20.0F)) + 0.5F)
                                  - floatValue2)
                              * floatValue5)
                      / scaleFactor,
                  index,
                  (0.5F * floatValue5)));
          renderer2D.applyRenderer2DForFloatValues(floatValue4);
          if (equippedStack.isDamageable()) {
            float floatValue7 =
                1.0F - (float) equippedStack.getDamage() / equippedStack.getMaxDamage();
            int color2 = AlternateColorUtils.getColor(-2078648, -11214710, (double) floatValue7);
            renderer2D.applyRenderer2D(
                floatValue6 + 2.5F,
                (floatValue2 - 20.0F - ((1.0F - floatValue4) * 20.0F)) + 19.0F,
                11.0F * Math.max(floatValue7, 0.05F),
                2.0F,
                1.0F,
                AlternateColorUtils.getColor(color2, 0.95F));
          }
          renderer2D.applyRenderer2DForFloatValues();
        }
      }
    }
  }

  public static void getMatrices(DrawContext context) {
    AlternateRadarHud.ensureInitialized();
    if (!SKIN_DRAWS.isEmpty()) {
      for (AlternateTargetHud.SkinDraw skinDraw : SKIN_DRAWS) {
        PlayerSkinDrawer.draw(
            context,
            skinDraw.skin(),
            skinDraw.x(),
            skinDraw.y(),
            skinDraw.size(),
            skinDraw.color());
      }
      SKIN_DRAWS.clear();
    }
    if (!TARGET_STATES.isEmpty()) {
      for (AlternateTargetHud.TargetState targetState : TARGET_STATES) {
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(targetState.offsetX, targetState.offsetY);
        context.getMatrices().scale(targetState.nativeScale, targetState.nativeScale);
        context.drawItem(targetState.entity, targetState.stack, -4, -4, targetState.seed);
        context.getMatrices().popMatrix();
      }
      TARGET_STATES.clear();
    }
  }

  static {
    Object value2 = null;
    string = (String) value2;
  }

  private record SkinDraw(SkinTextures skin, int x, int y, int size, int color) {
    public SkinTextures skin() {
      return this.skin;
    }

    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int size() {
      return this.size;
    }

    public int color() {
      return this.color;
    }
  }

  @Environment(EnvType.CLIENT)
  private static class TargetState {
    PlayerEntity entity;
    ItemStack stack;
    float offsetX;
    float offsetY;
    int seed;
    float nativeScale;

    TargetState(
        PlayerEntity entity2,
        ItemStack stack2,
        float offsetX2,
        float offsetY2,
        int seed2,
        float nativeScale2) {
      this.entity = entity2;
      this.stack = stack2;
      this.offsetX = offsetX2;
      this.offsetY = offsetY2;
      this.seed = seed2;
      this.nativeScale = nativeScale2;
    }
  }
}
