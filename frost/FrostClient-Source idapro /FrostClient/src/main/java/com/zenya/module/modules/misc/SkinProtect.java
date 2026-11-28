package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import java.util.UUID;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo;
import net.minecraft.util.Identifier;

/** Detailed local character skins; account and server profile data are never modified. */
public final class SkinProtect extends Module {
  public enum CharacterType { WOODEN, CANES_EATER, PATAPIM, TRALALERO, CAPPUCCINA,
    CROCODILO, LIRILI, CHIMPANZINI, GUSINI, ASSASSINO, TRIPI, SPEED, BURBALONI, FRIGO, BOBRITO,
    PEELY, FISHSTICK, CUDDLE_TEAM_LEADER, RAVEN, DRIFT, NONE }
  public static SkinProtect INSTANCE;
  public static final String SKIN_ASSET_PATH = "skin/wooden_protect";
  private static final SkinTextures WOOD = skin(SKIN_ASSET_PATH);
  private static final SkinTextures CANES = skin("skin/canes_eater");
  private static final SkinTextures PATAPIM = skin("skin/brr_brr_patapim");
  private static final SkinTextures TRALALERO = skin("skin/tralalero_tralala");
  private static final SkinTextures CAPPUCCINA = skin("skin/ballerina_cappuccina");
  private static final java.util.Map<String, CharacterType> EXTRA_TYPES = java.util.Map.ofEntries(
      java.util.Map.entry("Bombardiro Crocodilo", CharacterType.CROCODILO), java.util.Map.entry("Lirili Larila", CharacterType.LIRILI),
      java.util.Map.entry("Chimpanzini Bananini", CharacterType.CHIMPANZINI), java.util.Map.entry("Bombombini Gusini", CharacterType.GUSINI),
      java.util.Map.entry("Cappuccino Assassino", CharacterType.ASSASSINO), java.util.Map.entry("Trippi Troppi", CharacterType.TRIPI),
      java.util.Map.entry("IShowSpeed", CharacterType.SPEED), java.util.Map.entry("Burbaloni Luliloli", CharacterType.BURBALONI),
      java.util.Map.entry("Frigo Camelo", CharacterType.FRIGO), java.util.Map.entry("Bobrito Bandito", CharacterType.BOBRITO),
      java.util.Map.entry("Peely", CharacterType.PEELY), java.util.Map.entry("Fishstick", CharacterType.FISHSTICK),
      java.util.Map.entry("Cuddle Team Leader", CharacterType.CUDDLE_TEAM_LEADER), java.util.Map.entry("Raven", CharacterType.RAVEN),
      java.util.Map.entry("Drift", CharacterType.DRIFT));
  private static final java.util.Map<CharacterType, SkinTextures> EXTRA_SKINS = new java.util.EnumMap<>(CharacterType.class);
  static { for (CharacterType type : EXTRA_TYPES.values()) EXTRA_SKINS.put(type, skin("skin/" + type.name().toLowerCase(java.util.Locale.ROOT))); }
  private final ModeSetting character =
      new ModeSetting("Character", "Tung Tung Sahur", "Tung Tung Sahur", "Canes Eater",
          "Brr Brr Patapim", "Tralalero Tralala", "Ballerina Cappuccina",
          "Bombardiro Crocodilo", "Lirili Larila", "Chimpanzini Bananini", "Bombombini Gusini",
          "Cappuccino Assassino", "Trippi Troppi", "IShowSpeed",
          "Burbaloni Luliloli", "Frigo Camelo", "Bobrito Bandito",
          "Peely", "Fishstick", "Cuddle Team Leader", "Raven", "Drift");
  private final ModeSetting players = new ModeSetting("Players", "Self", "Self", "Everyone");
  private final Setting<Boolean> armor = new Setting<>("Visible Armor", true) {
    @Override public boolean matchesName(String name) {
      return super.matchesName(name) || "Armor Visible".equalsIgnoreCase(name) || "Show Armor".equalsIgnoreCase(name);
    }
  };

  public SkinProtect() {
    super("Skin Protect", Category.VISUAL);
    INSTANCE = this;
    addSetting(character);
    addSetting(players);
    addSetting(armor);
    setDescription("Twenty detailed 3D character skins, including five Fortnite-inspired presets. Local player scope and optional armor.");
  }

  private static SkinTextures skin(String path) {
    return new SkinTextures(
        new AssetInfo.TextureAssetInfo(Identifier.of("zenya", path)),
        null, null, PlayerSkinType.WIDE, false);
  }

  public static CharacterType characterType(SkinTextures skin) {
    if (skin == null) return CharacterType.NONE;
    if (skin.body().texturePath().equals(WOOD.body().texturePath())) return CharacterType.WOODEN;
    if (skin.body().texturePath().equals(CANES.body().texturePath())) return CharacterType.CANES_EATER;
    if (skin.body().texturePath().equals(PATAPIM.body().texturePath())) return CharacterType.PATAPIM;
    if (skin.body().texturePath().equals(TRALALERO.body().texturePath())) return CharacterType.TRALALERO;
    if (skin.body().texturePath().equals(CAPPUCCINA.body().texturePath())) return CharacterType.CAPPUCCINA;
    for (var entry : EXTRA_SKINS.entrySet())
      if (skin.body().texturePath().equals(entry.getValue().body().texturePath())) return entry.getKey();
    return CharacterType.NONE;
  }

  public static boolean usesCharacterModel(SkinTextures skin) {
    return INSTANCE != null && INSTANCE.isEnabled() && characterType(skin) != CharacterType.NONE;
  }

  public static boolean hideArmor(net.minecraft.client.render.entity.state.BipedEntityRenderState state) {
    if (armorVisible() || !(state instanceof net.minecraft.client.render.entity.state.PlayerEntityRenderState player)) return false;
    if (characterType(player.skinTextures) != CharacterType.NONE) return true;
    // The player render state can retain the previous skin for one frame after a
    // setting change. Resolve its entity id as a reliable scope fallback.
    if (INSTANCE != null && mc.world != null
        && mc.world.getEntityById(player.id) instanceof net.minecraft.entity.player.PlayerEntity entity) {
      return INSTANCE.appliesTo(entity.getUuid());
    }
    return false;
  }

  public static boolean hideArmorForSkin(SkinTextures skin) {
    return !armorVisible() && usesCharacterModel(skin);
  }

  public static boolean armorVisible() {
    return INSTANCE == null || !INSTANCE.isEnabled() || INSTANCE.armor.getValue();
  }

  public static SkinTextures getOverrideSkin(UUID uuid) {
    SkinProtect module = INSTANCE;
    if (module == null || !module.appliesTo(uuid)) return null;
    CharacterType extra = EXTRA_TYPES.get(module.character.getValue());
    if (extra != null) return EXTRA_SKINS.get(extra);
    return switch (module.character.getValue()) {
      case "Canes Eater" -> CANES;
      case "Brr Brr Patapim" -> PATAPIM;
      case "Tralalero Tralala" -> TRALALERO;
      case "Ballerina Cappuccina" -> CAPPUCCINA;
      default -> WOOD;
    };
  }

  private boolean appliesTo(UUID uuid) {
    if (!isEnabled() || uuid == null) return false;
    UUID own = mc.player != null ? mc.player.getUuid()
        : mc.getSession() != null ? mc.getSession().getUuidOrNull() : null;
    return players.is("Everyone") || uuid.equals(own);
  }
}
