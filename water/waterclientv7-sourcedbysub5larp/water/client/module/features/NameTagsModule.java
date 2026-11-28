package water.client.module.features;

import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import water.client.internal.Immediate2D;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.WorldToScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class NameTagsModule extends FeatureModule {
  public static NameTagsModule INSTANCE;
  private static final Identifier hudHeartFullIdentifier = Identifier.ofVanilla("hud/heart/full");
  private final SettingValue<Boolean> selfSetting = new SettingValue<>("Self", true);
  private final SettingValue<Boolean> healthSetting = new SettingValue<>("Health", true);
  private final SettingValue<Boolean> droppedItemsSetting =
      new SettingValue<>("Dropped Items", true);
  private final SettingValue<Boolean> itemCountSetting = new SettingValue<>("Item Count", true);
  private final SettingValue<Boolean> ignoreFriendsSetting =
      new SettingValue<>("Ignore Friends", false);
  private final SettingValue<Double> scaleSetting = new SettingValue<>("Scale", 1.0, 0.5, 2.0);
  private final SettingValue<Double> rangeSetting = new SettingValue<>("Range", 64.0, 8.0, 128.0);
  private final WorldToScreen.ScreenBounds screenBounds = new WorldToScreen.ScreenBounds();

  public NameTagsModule() {
    super("NameTags", FeatureCategory.MISC);
    INSTANCE = this;
    this.addSetting(this.selfSetting);
    this.addSetting(this.healthSetting);
    this.addSetting(this.droppedItemsSetting);
    this.addSetting(this.itemCountSetting);
    this.addSetting(this.ignoreFriendsSetting);
    this.addSetting(this.scaleSetting);
    this.addSetting(this.rangeSetting);
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null
        && INSTANCE.isEnabled()
        && instance.player != null
        && instance.world != null;
  }

  private static boolean matchesState() {
    return instance.currentScreen instanceof LegacyClickGuiScreen;
  }

  public boolean isEnabled(LivingEntity livingEntity) {
    if (!(livingEntity instanceof PlayerEntity playerEntity && livingEntity.isAlive())) {
      return false;
    } else {
      if (playerEntity == instance.player) {
        return this.selfSetting.getValue()
            && (!instance.options.getPerspective().isFirstPerson()
                || FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled());
      }
      if (!playerEntity.isInvisibleTo(instance.player)) {
        if (!this.ignoreFriendsSetting.getValue()
            || !FriendsModule.isEnabledForINSTANCE(playerEntity.getName().getString())) {
          return true;
        }
      }
      return false;
    }
  }

  public boolean matchesState(LivingEntity livingEntity, double doubleValue) {
    if (!instance.options.hudHidden && !matchesState() && this.isEnabled(livingEntity)) {
      double value = this.rangeSetting.getValue();
      if (doubleValue <= value * this.rangeSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static void renderHud(DrawContext drawContext, float floatValue) {
    boolean flag = isEnabledForINSTANCE();
    if ((flag || FriendsModule.isEnabledForINSTANCE())
        && instance.player != null
        && instance.world != null
        && !instance.options.hudHidden
        && !matchesState()) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        NameTagsModule nameTagsModule = INSTANCE;
        if (nameTagsModule != null) {
          double value = nameTagsModule.rangeSetting.getValue();
          double doubleValue = value * nameTagsModule.rangeSetting.getValue();
          ArrayList arrayList = new ArrayList();
          for (PlayerEntity playerEntity : instance.world.getPlayers()) {
            boolean enabled = FriendsModule.isEnabled(playerEntity.getName().getString());
            if ((enabled || flag && nameTagsModule.isEnabled(playerEntity))
                && playerEntity.squaredDistanceTo(methods) <= doubleValue) {
              arrayList.add(playerEntity);
            }
          }
          if (flag) {
            if (nameTagsModule.droppedItemsSetting.getValue()) {
              ArrayList<ItemEntity> arrayList2 = new ArrayList<>();
              for (Entity entity : instance.world.getEntities()) {
                if (entity instanceof ItemEntity itemEntity
                    && itemEntity.isAlive()
                    && !itemEntity.getStack().isEmpty()
                    && itemEntity.squaredDistanceTo(methods) <= doubleValue) {
                  arrayList2.add(itemEntity);
                }
              }
              arrayList2.sort(
                  Comparator.comparingDouble(
                      itemEntity2 -> itemEntity2.squaredDistanceTo(methods)));
              arrayList.addAll(arrayList2.subList(0, Math.min(128, arrayList2.size())));
            }
          }
          arrayList.sort(
              Comparator.<Entity>comparingDouble(entity2 -> entity2.squaredDistanceTo(methods))
                  .reversed());
          for (Entity entity3 : (java.lang.Iterable<Entity>) (java.lang.Iterable<?>) arrayList) {
            if (nameTagsModule.canLerp(entity3, floatValue)) {
              Matrix3x2fStack matrices = drawContext.getMatrices();
              matrices.pushMatrix();
              float x = (float) nameTagsModule.screenBounds.x;
              matrices.translate(x, (float) nameTagsModule.screenBounds.y);
              float x2 = nameTagsModule.scaleSetting.getValue().floatValue();
              matrices.scale(x2, x2);
              if (entity3 instanceof PlayerEntity playerEntity2) {
                if (FriendsModule.isEnabled(playerEntity2.getName().getString())) {
                  nameTagsModule.getName(drawContext, playerEntity2);
                } else {
                  nameTagsModule.getWidth(drawContext, playerEntity2);
                }
              } else if (entity3 instanceof ItemEntity itemEntity3) {
                ItemStack stack = itemEntity3.getStack();
                nameTagsModule.getCount(drawContext, stack);
              }
              matrices.popMatrix();
            }
          }
        }
      }
    }
  }

  private boolean canLerp(Entity entity, float delta) {
    double doubleValue = MathHelper.lerp(delta, entity.lastRenderX, entity.getX());
    double doubleValue2 =
        MathHelper.lerp(delta, entity.lastRenderY, entity.getY()) + entity.getHeight() + 0.22;
    double doubleValue3 = MathHelper.lerp(delta, entity.lastRenderZ, entity.getZ());
    if (WorldToScreen.canWindow(
        WorldToScreen.matMatrix4F,
        WorldToScreen.mat,
        doubleValue,
        doubleValue2,
        doubleValue3,
        this.screenBounds)) {
      if (this.screenBounds.enabled) {
        if (this.screenBounds.distance > 0.0) {
          if (this.screenBounds.z >= 0.0) {
            if (this.screenBounds.z <= 1.0) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }

  private static String replaceAll(String text) {
    String text2 = text.replaceAll("\\u00a7.", "");
    return instance.textRenderer.getWidth(text2) <= 150
        ? text2
        : instance.textRenderer.trimToWidth(text2, 141) + "...";
  }

  private static void applyImmediate2D(DrawContext drawContext, int intValue, int intValue2) {
    float floatValue = -intValue / 2.0F;
    float floatValue2 = -intValue2;
    float floatValue3 = intValue;
    float floatValue4 = intValue2;
    Immediate2D.drawRoundedRect(
        drawContext, floatValue, floatValue2, floatValue3, floatValue4, 5.0F, -1408232934);
    floatValue = -intValue / 2.0F;
    floatValue2 = -intValue2;
    floatValue3 = intValue;
    float floatValue8 = intValue2;
    Immediate2D.drawOutline(
        drawContext, floatValue, floatValue2, floatValue3, floatValue8, 5.0F, 0.6F, 855638015);
  }

  private void getWidth(DrawContext drawContext, PlayerEntity playerEntity) {
    String string = playerEntity.getName().getString();
    String text = replaceAll(string);
    String text2 =
        Integer.toString(
            MathHelper.ceil(
                Math.max(0.0F, playerEntity.getHealth())
                    + Math.max(0.0F, playerEntity.getAbsorptionAmount())));
    int width = instance.textRenderer.getWidth(text);
    int intValue = this.healthSetting.getValue() ? 13 + instance.textRenderer.getWidth(text2) : 0;
    applyImmediate2D(drawContext, (10 + width + intValue), 17);
    int x = -(10 + width + intValue) / 2 + 5;
    drawContext.drawText(instance.textRenderer, text, x, -12, -1, false);
    if (this.healthSetting.getValue()) {
      drawContext.drawGuiTexture(
          RenderPipelines.GUI_TEXTURED, hudHeartFullIdentifier, (x + width + 4), -12, 9, 9);
      drawContext.drawText(
          instance.textRenderer, text2, (x + width + 4) + 11, -12, -1710101, false);
    }
  }

  private void getName(DrawContext drawContext, PlayerEntity playerEntity) {
    String blank = FriendsModule.isBlank(playerEntity.getName().getString());
    String text = replaceAll(blank);
    int intValue = Math.max(72, instance.textRenderer.getWidth(text) + 24);
    float floatValue = -intValue / 2.0F;
    float floatValue2 = intValue;
    Immediate2D.drawRoundedRect(
        drawContext, floatValue, -20.0F, floatValue2, 20.0F, 10.0F, -434365410);
    float floatValue3 = -intValue / 2.0F;
    float floatValue4 = intValue;
    Immediate2D.drawOutline(
        drawContext, floatValue3, -20.0F, floatValue4, 20.0F, 10.0F, 0.75F, 1157627903);
    drawContext.drawText(instance.textRenderer, text, -intValue / 2 + 12, -14, -1, false);
  }

  private void getCount(DrawContext drawContext, ItemStack item) {
    String string = item.getName().getString();
    String text = replaceAll(string);
    if (this.itemCountSetting.getValue() && item.getCount() > 1) {
      text = text + " x" + item.getCount();
    }
    int intValue = 26 + instance.textRenderer.getWidth(text);
    applyImmediate2D(drawContext, intValue, 20);
    int x = -intValue / 2 + 4;
    drawContext.drawItem(item, x, -18);
    drawContext.drawText(instance.textRenderer, text, x + 19, -14, -1, false);
  }
}
