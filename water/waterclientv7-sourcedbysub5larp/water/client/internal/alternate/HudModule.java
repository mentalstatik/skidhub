package water.client.internal.alternate;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.item.ItemStack;
import water.client.internal.AlternateArmorHud;
import water.client.internal.AlternateArrayListHud;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateColorUtils;
import water.client.internal.AlternateCooldownsHud;
import water.client.internal.AlternateDragManager;
import water.client.internal.AlternateHudRenderEvent;
import water.client.internal.AlternateInformationHud;
import water.client.internal.AlternateInventoryHud;
import water.client.internal.AlternateKeybindHud;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternatePotionHud;
import water.client.internal.AlternatePvpResourcesHud;
import water.client.internal.AlternateRadarHud;
import water.client.internal.AlternateScoreboardHud;
import water.client.internal.AlternateSubscribe;
import water.client.internal.AlternateTargetHud;
import water.client.internal.AlternateToggleGroupSetting;
import water.client.internal.AlternateTpsHud;
import water.client.internal.AlternateWatermarkHud;
import water.client.internal.FontRegistry;
import water.client.internal.GuiMouseScrollEvent;
import water.client.internal.ModuleInfo;
import water.client.internal.Renderer2D;
import water.client.internal.TweenAnimation;
import water.client.internal.TweenEasings;

@ModuleInfo(
    name = "Hud",
    description = "Manages HUD overlays, notification layouts, and draggable elements",
    category = AlternateModuleCategory.Client,
    bind = -1)
@Environment(EnvType.CLIENT)
public class HudModule extends AlternateModule {
  public static TweenAnimation tweenAnimation = new TweenAnimation();
  public static TweenAnimation primaryTweenAnimation = new TweenAnimation();
  public static AlternateToggleGroupSetting interfaceElementsSetting =
      new AlternateToggleGroupSetting(
          "Interface Elements",
          new AlternateBooleanSetting("Watermark", true),
          new AlternateBooleanSetting("ArrayList", true),
          new AlternateBooleanSetting("Information", true),
          new AlternateBooleanSetting("TargetHUD", true),
          new AlternateBooleanSetting("Notifications", true),
          new AlternateBooleanSetting("Keybind List", true),
          new AlternateBooleanSetting("Potion List", true),
          new AlternateBooleanSetting("Staff List", true),
          new AlternateBooleanSetting("Armor HUD", true),
          new AlternateBooleanSetting("Inventory HUD", true),
          new AlternateBooleanSetting("Cooldowns HUD", true),
          new AlternateBooleanSetting("TPS Display", true),
          new AlternateBooleanSetting("PvP Resources", true),
          new AlternateBooleanSetting("Scoreboard", true),
          new AlternateBooleanSetting("Hotbar", true),
          new AlternateBooleanSetting("Radar", true));
  public static AlternateToggleGroupSetting notificationSettingsSetting =
      new AlternateToggleGroupSetting(
          "Notification Settings",
          new AlternateBooleanSetting("Modules", true),
          new AlternateBooleanSetting("Low Health", true),
          new AlternateBooleanSetting("Low Durability", true));
  public static AlternateToggleGroupSetting blurSetting =
      new AlternateToggleGroupSetting(
          "Blur",
          new AlternateBooleanSetting("HUD", true),
          new AlternateBooleanSetting("GUI", true));
  private final List<HudModule.Notification> notifications = new ArrayList<>();
  private final List<HudModule.AnimatedItem> animatedItems = new ArrayList<>();
  private static final long s = 3000L;

  public HudModule() {
    this.addAll(interfaceElementsSetting, notificationSettingsSetting, blurSetting);
  }

  @AlternateSubscribe
  public void onScroll(GuiMouseScrollEvent guiMouseScrollEvent) {
    AspectRatioModule.ensureInitialized();
    if (this.enabled) {
      if (instance.currentScreen instanceof ChatScreen) {
        AlternateDragManager instance2 = AlternateDragManager.getINSTANCE();
        double secondaryDistance = guiMouseScrollEvent.getSecondaryDistance();
        double primaryDistance = guiMouseScrollEvent.getPrimaryDistance();
        double tertiaryDistance = guiMouseScrollEvent.getTertiaryDistance();
        if (instance2.isFinite(secondaryDistance, tertiaryDistance, primaryDistance)) {
          guiMouseScrollEvent.cancel();
        }
      }
    }
  }

  @AlternateSubscribe
  public void onRender(AlternateHudRenderEvent alternateHudRenderEvent) {
    AspectRatioModule.ensureInitialized();
    if (instance.player != null && instance.world != null) {
      Renderer2D renderer2D = alternateHudRenderEvent.getRenderer2D();
      if (renderer2D != null) {
        if (interfaceElementsSetting.isEnabled("Notifications")) {
          this.renderNotifications(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        if (interfaceElementsSetting.isEnabled("Watermark")) {
          AlternateWatermarkHud.getCurrentFps(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("Information")) {
          AlternateInformationHud.getX(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("TargetHUD")) {
          AlternateTargetHud.applyRenderer2D(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        if (interfaceElementsSetting.isEnabled("ArrayList")) {
          AlternateArrayListHud.arraylist(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("Potion List")) {
          AlternatePotionHud.potions(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        if (interfaceElementsSetting.isEnabled("Keybind List")) {
          AlternateKeybindHud.getOrDefault(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("Armor HUD")) {
          AlternateArmorHud.getWindow(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        if (interfaceElementsSetting.isEnabled("Inventory HUD")) {
          AlternateInventoryHud.getMatrices(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        if (interfaceElementsSetting.isEnabled("Cooldowns HUD")) {
          AlternateCooldownsHud.getRenderTickCounter(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("TPS Display")) {
          AlternateTpsHud.getWindow(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("PvP Resources")) {
          AlternatePvpResourcesHud.getWindow(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("Scoreboard")) {
          AlternateScoreboardHud.scoreboard(renderer2D);
        }
        if (interfaceElementsSetting.isEnabled("Radar")) {
          AlternateRadarHud.getX(renderer2D, alternateHudRenderEvent.getDrawContext());
        }
        int primaryCount = alternateHudRenderEvent.getPrimaryCount();
        int count = alternateHudRenderEvent.getCount();
        applyRenderer2D(renderer2D, count, primaryCount);
      }
    }
  }

  public void applyHudModule(String icon2, String text2, long s2) {
    HudModule.Notification notification = new HudModule.Notification(icon2, text2, s2);
    this.notifications.add(notification);
  }

  public void applyHudModule(String icon2, String text2, long duration2, int iconColor2) {
    HudModule.Notification notification =
        new HudModule.Notification(icon2, text2, duration2, iconColor2);
    this.notifications.add(notification);
  }

  public void applyHudModule(String icon2, String text2) {
    this.applyHudModule(icon2, text2, s);
  }

  public void copy(ItemStack itemStack, String text2, long duration2, int iconColor2) {
    AspectRatioModule.ensureInitialized();
    if (itemStack != null && !itemStack.isEmpty()) {
      HudModule.Notification notification =
          new HudModule.Notification("item", text2, duration2, iconColor2);
      ItemStack stack2 = itemStack.copy();
      notification.stack = stack2;
      this.notifications.add(notification);
    }
  }

  public void copy(
      ItemStack itemStack, String string2, String primaryString2, long duration2, int iconColor2) {
    AspectRatioModule.ensureInitialized();
    if (itemStack != null && !itemStack.isEmpty()) {
      String text2 =
          primaryString2 != null && !primaryString2.isEmpty()
              ? string2 + " " + primaryString2
              : string2;
      HudModule.Notification notification =
          new HudModule.Notification("item", text2, duration2, iconColor2);
      ItemStack stack2 = itemStack.copy();
      notification.stack = stack2;
      notification.string = string2;
      notification.primaryString = primaryString2;
      this.notifications.add(notification);
    }
  }

  public void renderNotifications(Renderer2D renderer2D, DrawContext drawContext) {
    AspectRatioModule.ensureInitialized();
    this.notifications.removeIf(
        notification -> {
          notification.animation.matchesState();
          AspectRatioModule.ensureInitialized();
          notification.yAnimation.matchesState();
          if (notification.matchesState()) {
            if (notification.animation.getValue() <= 0.01) {
              return true;
            }
          }
          return false;
        });
    if (!this.notifications.isEmpty()) {
      float floatValue = 0.0F;
      float floatValue2 = 0.0F;
      for (HudModule.Notification notification2 : this.notifications) {
        float amount = notification2.animation.getAmount();
        if (!(amount <= 0.01F)) {
          boolean flag;
          label133:
          {
            if (notification2.primaryString != null) {
              if (!notification2.primaryString.isEmpty()) {
                flag = true;
                break label133;
              }
            }
            flag = false;
          }
          boolean flag2 = flag;
          float floatValue3;
          if (flag2) {
            floatValue3 =
                renderer2D.computeFontObject(FontRegistry.fontObject, notification2.string, 26.0F)
                    .amount;
          } else {
            floatValue3 = 0.0F;
          }
          float floatValue4 = floatValue3;
          float floatValue5 =
              flag2
                  ? renderer2D.computeFontObject(FontRegistry.fontObject, " ", 26.0F).amount
                  : 0.0F;
          float floatValue6;
          if (flag2) {
            floatValue6 =
                renderer2D.computeFontObject(
                        FontRegistry.tertiaryFontObject, notification2.primaryString, 27.0F)
                    .amount;
          } else {
            floatValue6 = 0.0F;
          }
          float floatValue7 = floatValue6;
          float floatValue8;
          if (flag2) {
            floatValue8 = floatValue4 + floatValue5 + floatValue7;
          } else {
            floatValue8 =
                renderer2D.computeFontObject(FontRegistry.fontObject, notification2.text, 26.0F)
                    .amount;
          }
          float floatValue9 = floatValue8;
          if ((20.0F + floatValue9 + 8.0F + 30.0F + 8.0F) > floatValue) {
            floatValue = (20.0F + floatValue9 + 8.0F + 30.0F + 8.0F);
          }
          floatValue2 += 46.0F * amount;
        }
      }
      floatValue = Math.max(floatValue, 200.0F);
      floatValue2 = Math.max(floatValue2, 40.0F);
      float floatValue10 = instance.getWindow().getWidth() / 2.0F - floatValue / 2.0F;
      float floatValue11 = instance.getWindow().getHeight() / 2.0F + 140.0F;
      AlternateDragManager.DragState dragState =
          AlternateDragManager.getINSTANCE()
              .beginDrag("notifications", floatValue10, floatValue11, floatValue, floatValue2);
      float amount2 = dragState.getAmount();
      float primaryAmount = dragState.getPrimaryAmount();
      float toValue = primaryAmount;
      for (int index = this.notifications.size() - 1; index >= 0; index--) {
        HudModule.Notification notification3 = this.notifications.get(index);
        boolean flag3 = !notification3.matchesState();
        notification3.animation.isDebug(flag3 ? 1.0 : 0.0, 0.16F, TweenEasings.QUAD_OUT, false);
        float amount3 = notification3.animation.getAmount();
        if (!(amount3 <= 0.01F)) {
          boolean flag4;
          label118:
          {
            if (notification3.primaryString != null) {
              if (!notification3.primaryString.isEmpty()) {
                flag4 = true;
                break label118;
              }
            }
            flag4 = false;
          }
          boolean flag5 = flag4;
          float floatValue12;
          if (flag5) {
            floatValue12 =
                renderer2D.computeFontObject(FontRegistry.fontObject, notification3.string, 26.0F)
                    .amount;
          } else {
            floatValue12 = 0.0F;
          }
          float floatValue13 = floatValue12;
          float floatValue14 =
              flag5
                  ? renderer2D.computeFontObject(FontRegistry.fontObject, " ", 26.0F).amount
                  : 0.0F;
          float floatValue15;
          if (flag5) {
            floatValue15 =
                renderer2D.computeFontObject(
                        FontRegistry.tertiaryFontObject, notification3.primaryString, 27.0F)
                    .amount;
          } else {
            floatValue15 = 0.0F;
          }
          float floatValue16 = floatValue15;
          float floatValue17;
          if (flag5) {
            floatValue17 = floatValue13 + floatValue14 + floatValue16;
          } else {
            floatValue17 =
                renderer2D.computeFontObject(FontRegistry.fontObject, notification3.text, 26.0F)
                    .amount;
          }
          float floatValue18 = floatValue17;
          float floatValue19 = 20.0F + floatValue17 + 8.0F + 30.0F;
          float floatValue20 = amount2 + floatValue / 2.0F;
          float floatValue21 = floatValue20 - floatValue19 / 2.0F;
          notification3.yAnimation.isDebug(toValue, 0.1F, TweenEasings.QUAD_OUT, false);
          float scale2 = 0.9F + 0.1F * amount3;
          renderer2D.applyRenderer2D(floatValue21 + floatValue19 / 2.0F, toValue + 20.0F);
          renderer2D.applyRenderer2DForRenderer2D(scale2, scale2);
          renderer2D.applyRenderer2D(-(floatValue21 + floatValue19 / 2.0F), -(toValue + 20.0F));
          applyRenderer2D(
              renderer2D,
              (floatValue21 - 4.0F),
              toValue,
              (floatValue19 + 8.0F),
              40.0F,
              13.0F,
              amount3);
          renderer2D.applyRenderer2D(
              floatValue21 + 35.0F,
              toValue + 20.0F + 3.0F - 10.5F,
              2.0F,
              11.22F,
              4.0F,
              AlternateColorUtils.getColor(
                  Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1), amount3 * 0.2F));
          if (notification3.iconColor == -1) {
            AlternateColorUtils.getColor(AlternateColorUtils.getCount(), amount3);
          } else {
            AlternateColorUtils.getColor(notification3.iconColor, amount3);
          }
          if (notification3.stack != null) {
            if (!notification3.stack.isEmpty()) {
              float cx2 = floatValue21 + floatValue19 / 2.0F;
              float cy2 = toValue + 20.0F;
              float itemY2 = toValue + 20.0F + 0.5F;
              this.animatedItems.add(
                  new HudModule.AnimatedItem(
                      notification3.stack,
                      cx2,
                      cy2,
                      (floatValue21 + 4.0F + 7.0F + 11.0F),
                      itemY2,
                      scale2,
                      amount3));
            }
          }
          float floatValue23 =
              floatValue21 + floatValue19 / 2.0F + 4.0F - floatValue18 / 2.0F + 12.0F;
          float floatValue24 = toValue + 20.0F + 3.3F;
          if (flag5) {
            int color = AlternateColorUtils.getColor(-4012336, amount3);
            int iconColor = notification3.iconColor == -1 ? -1 : notification3.iconColor;
            int color2 = AlternateColorUtils.getColor(iconColor, amount3);
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                floatValue23,
                floatValue24,
                26.0F,
                notification3.string,
                color);
            renderer2D.applyRenderer2D(
                FontRegistry.tertiaryFontObject,
                (floatValue23 + floatValue13 + floatValue14),
                floatValue24,
                27.0F,
                notification3.primaryString,
                color2);
          } else {
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                floatValue23,
                floatValue24,
                26.0F,
                notification3.text,
                AlternateColorUtils.getColor(
                    Renderer2D.Drawing.getRGBAndAlternateTheme(), amount3));
          }
          renderer2D.applyRenderer2DAndApplyMatrixStack2D();
          renderer2D.applyRenderer2DForRenderer2D();
          renderer2D.applyRenderer2DAndApplyMatrixStack2D();
          toValue += 46.0F * amount3;
        }
      }
      if (drawContext != null) {
        if (!this.animatedItems.isEmpty()) {
          for (HudModule.AnimatedItem animatedItem : this.animatedItems) {
            drawContext.getMatrices().pushMatrix();
            drawContext.getMatrices().translate(animatedItem.cx(), animatedItem.cy());
            drawContext.getMatrices().scale(animatedItem.scale(), animatedItem.scale());
            drawContext.getMatrices().translate(-animatedItem.cx(), -animatedItem.cy());
            float x = 1.375F * Math.max(0.0F, animatedItem.animValue());
            drawContext.getMatrices().translate(animatedItem.itemX(), animatedItem.itemY());
            drawContext.getMatrices().scale(x, x);
            drawContext.getMatrices().translate(-8.0F, -8.0F);
            drawContext.drawItem(animatedItem.stack(), 0, 0);
            drawContext.getMatrices().popMatrix();
          }
        }
      }
      AlternateDragManager.getINSTANCE().remove(dragState);
    }
    this.animatedItems.clear();
  }

  public static void applyRenderer2D(
      Renderer2D renderer2D,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    AspectRatioModule.ensureInitialized();
    renderer2D.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        8.6F,
        0.5F,
        AlternateColorUtils.getColor((floatValue6 * 0.15F)));
    if (blurSetting.isEnabled("HUD")) {
      renderer2D.applyRenderer2DForGlRenderBackend();
      renderer2D.applyRenderer2D(
          floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
    }
    if (true) {
      renderer2D.applyRenderer2D(
          floatValue - 1.0F,
          floatValue2 - 1.0F,
          floatValue3 + 2.0F,
          floatValue4 + 2.0F,
          floatValue5,
          AlternateColorUtils.getColor(
              Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(), floatValue6 * 0.1F),
          1.0F);
    }
    renderer2D.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        AlternateColorUtils.getColor(Renderer2D.Drawing.getRGB(), floatValue6 * 0.7F));
  }

  public static void getColor(
      Renderer2D renderer2D,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    if (floatValue6 > 0.0F) {
      renderer2D.applyRenderer2D(
          floatValue - 1.0F,
          floatValue2 - 1.0F,
          floatValue3 + 2.0F,
          floatValue4 + 2.0F,
          floatValue5,
          AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(), 0.1F),
          floatValue6);
    }
    renderer2D.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        AlternateColorUtils.getColor(Renderer2D.Drawing.getRGB(), 0.7F));
  }

  private static void applyRenderer2D(Renderer2D renderer2D, int intValue, int intValue2) {
    primaryTweenAnimation.matchesState();
    boolean flag = instance.currentScreen instanceof ChatScreen;
    primaryTweenAnimation.isDebug(flag ? 1.0 : 0.0, 0.45F, TweenEasings.CIRC_OUT, false);
    float amount = primaryTweenAnimation.getAmount();
    if (!(amount <= 0.005F)) {
      float amount2 =
          renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, "LMB", 22.0F).amount;
      float amount3 =
          renderer2D.computeFontObject(FontRegistry.fontObject, " - move", 22.0F).amount;
      float amount4 =
          renderer2D.computeFontObject(FontRegistry.tertiaryFontObject, "Scroll", 22.0F).amount;
      float amount5 =
          renderer2D.computeFontObject(FontRegistry.fontObject, " - scale", 22.0F).amount;
      float floatValue =
          (intValue - ((amount2 + amount3) + 18.0F + 1.5F + 18.0F + (amount4 + amount5))) / 2.0F;
      renderer2D.applyRenderer2DForFloatValues(amount);
      int rgbForLEGACY_ANIMATION = Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
      int rgbAndAlternateTheme = Renderer2D.Drawing.getRGBAndAlternateTheme();
      int color = AlternateColorUtils.getColor(rgbAndAlternateTheme, 0.55F);
      int color2 = AlternateColorUtils.getColor(rgbForLEGACY_ANIMATION, 0.35F);
      float floatValue2 = ((intValue2 - 150.0F) + (1.0F - amount) * 14.0F) + 18.0F;
      float floatValue3 = floatValue;
      renderer2D.applyRenderer2D(
          FontRegistry.tertiaryFontObject,
          floatValue,
          floatValue2,
          22.0F,
          "LMB",
          rgbForLEGACY_ANIMATION);
      floatValue3 += amount2;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject, floatValue3, floatValue2, 22.0F, " - move", color);
      floatValue3 += amount3 + 18.0F;
      renderer2D.applyRenderer2D(
          floatValue3,
          ((intValue2 - 150.0F) + (1.0F - amount) * 14.0F) + 6.0F,
          1.5F,
          14.0F,
          1.0F,
          color2);
      floatValue3 += 19.5F;
      renderer2D.applyRenderer2D(
          FontRegistry.tertiaryFontObject,
          floatValue3,
          floatValue2,
          22.0F,
          "Scroll",
          rgbForLEGACY_ANIMATION);
      floatValue3 += amount4;
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject, floatValue3, floatValue2, 22.0F, " - scale", color);
      renderer2D.applyRenderer2DForFloatValues();
    }
  }

  @Environment(EnvType.CLIENT)
  public record AnimatedItem(
      ItemStack stack, float cx, float cy, float itemX, float itemY, float scale, float animValue) {
    public ItemStack stack() {
      return this.stack;
    }

    public float cx() {
      return this.cx;
    }

    public float cy() {
      return this.cy;
    }

    public float itemX() {
      return this.itemX;
    }

    public float itemY() {
      return this.itemY;
    }

    public float scale() {
      return this.scale;
    }

    public float animValue() {
      return this.animValue;
    }
  }

  @Environment(EnvType.CLIENT)
  public static class Notification {
    private String icon;
    private String text;
    private long createTime;
    private long duration;
    private TweenAnimation animation;
    private TweenAnimation yAnimation;
    private int iconColor;
    private ItemStack stack;
    private String string;
    private String primaryString;

    public Notification(String icon2, String text2, long duration2) {
      this.animation = new TweenAnimation();
      this.yAnimation = new TweenAnimation();
      this.iconColor = -1;
      Object value2 = null;
      this.stack = (ItemStack) value2;
      Object value3 = null;
      this.string = (String) value3;
      Object value4 = null;
      this.primaryString = (String) value4;
      this.icon = icon2;
      this.text = text2;
      this.duration = duration2;
      this.createTime = System.currentTimeMillis();
    }

    public Notification(String icon2, String text2, long duration2, int iconColor2) {
      this.animation = new TweenAnimation();
      this.yAnimation = new TweenAnimation();
      this.iconColor = -1;
      Object value2 = null;
      this.stack = (ItemStack) value2;
      Object value3 = null;
      this.string = (String) value3;
      Object value4 = null;
      this.primaryString = (String) value4;
      this.icon = icon2;
      this.text = text2;
      this.duration = duration2;
      this.createTime = System.currentTimeMillis();
      this.iconColor = iconColor2;
    }

    public boolean matchesState() {
      AspectRatioModule.ensureInitialized();
      long longValue = System.currentTimeMillis();
      longValue -= this.createTime;
      return longValue > this.duration;
    }

    public float min() {
      long longValue = System.currentTimeMillis();
      float floatValue = (float) (longValue - this.createTime);
      return Math.min(1.0F, floatValue / (float) this.duration);
    }

    public String getIcon() {
      return this.icon;
    }

    public String getText() {
      return this.text;
    }

    public long getCreateTime() {
      return this.createTime;
    }

    public long getDuration() {
      return this.duration;
    }

    public TweenAnimation getAnimation() {
      return this.animation;
    }

    public TweenAnimation getYAnimation() {
      return this.yAnimation;
    }

    public int getIconColor() {
      return this.iconColor;
    }

    public void setIcon(String icon2) {
      this.icon = icon2;
    }

    public void setText(String text2) {
      this.text = text2;
    }

    public void setCreateTime(long createTime2) {
      this.createTime = createTime2;
    }

    public void setDuration(long duration2) {
      this.duration = duration2;
    }

    public void setAnimation(TweenAnimation animation2) {
      this.animation = animation2;
    }

    public void setYAnimation(TweenAnimation yAnimation2) {
      this.yAnimation = yAnimation2;
    }

    public void setIconColor(int iconColor2) {
      this.iconColor = iconColor2;
    }

    @Override
    public boolean equals(Object value2) {
      AspectRatioModule.ensureInitialized();
      if (value2 == this) {
        return true;
      } else if (!(value2 instanceof HudModule.Notification notification)) {
        return false;
      } else {
        if (!notification.canEqual(this)) {
          return false;
        }
        if (this.getCreateTime() != notification.getCreateTime()) {
          return false;
        }
        if (this.getDuration() != notification.getDuration()) {
          return false;
        }
        if (this.getIconColor() != notification.getIconColor()) {
          return false;
        }
        String icon2 = this.getIcon();
        String icon3 = notification.getIcon();
        if (icon2 == null ? icon3 == null : icon2.equals(icon3)) {
          String text2 = this.getText();
          String text3 = notification.getText();
          if (text2 == null ? text3 == null : text2.equals(text3)) {
            TweenAnimation animation2 = this.getAnimation();
            TweenAnimation animation3 = notification.getAnimation();
            if (animation2 == null ? animation3 == null : animation2.equals(animation3)) {
              TweenAnimation yAnimation2 = this.getYAnimation();
              TweenAnimation yAnimation3 = notification.getYAnimation();
              return yAnimation2 == null ? yAnimation3 == null : yAnimation2.equals(yAnimation3);
            } else {
              return false;
            }
          } else {
            return false;
          }
        } else {
          return false;
        }
      }
    }

    protected boolean canEqual(Object value2) {
      return value2 instanceof HudModule.Notification;
    }

    @Override
    public int hashCode() {
      AspectRatioModule.ensureInitialized();
      long createTime2 = this.getCreateTime();
      int intValue = 59 + (int) (createTime2 >>> 32 ^ createTime2);
      long duration2 = this.getDuration();
      intValue = intValue * 59 + (int) (duration2 >>> 32 ^ duration2);
      intValue = intValue * 59 + this.getIconColor();
      String icon2 = this.getIcon();
      intValue = intValue * 59 + (icon2 == null ? 43 : icon2.hashCode());
      String text2 = this.getText();
      intValue = intValue * 59 + (text2 == null ? 43 : text2.hashCode());
      TweenAnimation animation2 = this.getAnimation();
      intValue = intValue * 59 + (animation2 == null ? 43 : animation2.hashCode());
      TweenAnimation yAnimation2 = this.getYAnimation();
      return intValue * 59 + (yAnimation2 == null ? 43 : yAnimation2.hashCode());
    }

    @Override
    public String toString() {
      String icon2 = this.getIcon();
      String text2 = this.getText();
      long createTime2 = this.getCreateTime();
      long duration2 = this.getDuration();
      String text3 = String.valueOf(this.getAnimation());
      String text4 = String.valueOf(this.getYAnimation());
      int iconColor2 = this.getIconColor();
      return "Hud.Notification(icon="
          + icon2
          + ", text="
          + text2
          + ", createTime="
          + createTime2
          + ", duration="
          + duration2
          + ", animation="
          + text3
          + ", yAnimation="
          + text4
          + ", iconColor="
          + iconColor2
          + ")";
    }
  }
}
