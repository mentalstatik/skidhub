package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.world.biome.Biome;

/** A client-side visibility filter used by Frost's render mixins. */
public final class NoRender extends Module {
    public static NoRender INSTANCE;
    private final Setting<Boolean> weather = new Setting<>("Weather", false);
    private final Setting<Boolean> weatherSounds = new Setting<>("Weather Sounds", false);
    private final Setting<Boolean> lightning = new Setting<>("Lightning", false);
    private final Setting<Boolean> fog = new Setting<>("Fog", false);
    private final Setting<Boolean> fireOverlay = new Setting<>("Fire Overlay", false);
    private final Setting<Boolean> liquidOverlay = new Setting<>("Liquid Overlay", false);
    private final Setting<Boolean> inWallOverlay = new Setting<>("In Wall Overlay", false);
    private final Setting<Boolean> totemAnimation = new Setting<>("Totem Animation", false);
    private final Setting<Boolean> vignette = new Setting<>("Vignette", false);
    private final Setting<Boolean> portal = new Setting<>("Portal Overlay", false);
    private final Setting<Boolean> nausea = new Setting<>("Nausea", false);
    private final Setting<Boolean> pumpkin = new Setting<>("Pumpkin Overlay", false);
    private final Setting<Boolean> powderedSnow = new Setting<>("Powdered Snow Overlay", false);
    private final Setting<Boolean> nametags = new Setting<>("Nametags", false);
    private final Setting<Boolean> glowing = new Setting<>("Glowing", false);
    private final Setting<Boolean> invisibleEntities = new Setting<>("Show Invisible Entities", false);
    private final Setting<Boolean> items = new Setting<>("Items", false);
    private final Setting<Boolean> projectiles = new Setting<>("Projectiles", false);
    private final Setting<Boolean> potionIcons = new Setting<>("Potion Icons", false);
    private final Setting<Boolean> crosshair = new Setting<>("Crosshair", false);
    private final Setting<Boolean> bossBar = new Setting<>("Boss Bar", false);
    private final Setting<Boolean> scoreboard = new Setting<>("Scoreboard", false);
    private final Setting<Boolean> title = new Setting<>("Titles", false);
    private final Setting<Boolean> heldItemName = new Setting<>("Held Item Name", false);

    public NoRender() {
        super("No Render", Category.VISUAL);
        INSTANCE = this;
        setDescription("Hides selected client-side overlays, weather, entities, and HUD elements.");
        for (Setting<?> setting : new Setting<?>[]{weather, weatherSounds, lightning, fog, fireOverlay,
                liquidOverlay, inWallOverlay, totemAnimation, vignette, portal, nausea, pumpkin,
                powderedSnow, nametags, glowing, invisibleEntities, items, projectiles, potionIcons,
                crosshair, bossBar, scoreboard, title, heldItemName}) addSetting(setting);
    }
    private static boolean enabled(Setting<Boolean> setting) { return INSTANCE != null && INSTANCE.isEnabled() && setting.getValue(); }
    private static Setting<Boolean> setting(java.util.function.Function<NoRender, Setting<Boolean>> getter) { return INSTANCE == null ? DUMMY : getter.apply(INSTANCE); }
    public static boolean isActive() { return INSTANCE != null && INSTANCE.isEnabled(); }
    public static boolean hideFog() { return enabled(setting(m -> m.fog)); }
    public static boolean hideBlindness() { return false; }
    public static boolean hideFireOverlay() { return enabled(setting(m -> m.fireOverlay)); }
    public static boolean hideWaterOverlay() { return hideLiquidOverlay(); }
    public static boolean shouldCancelWeatherParticle() { return hideAllPrecipitation(); }
    public static boolean hideShadows() { return false; }
    public static boolean hideFireSmoke() { return false; }
    public static boolean hideVignette() { return enabled(setting(m -> m.vignette)); }
    public static boolean hidePumpkin() { return hidePumpkinOverlay(); }
    public static boolean hidePortalMultiplier() { return hidePortalOverlay(); }
    public static boolean hideLightning() { return enabled(setting(m -> m.lightning)); }
    public static boolean hideItemActivationEffects() { return hideTotemAnimation(); }
    public static boolean hideElderGuardian() { return false; }
    public static boolean hideRainGradient() { return hideAllPrecipitation(); }
    public static boolean hideThunder() { return hideLightning(); }
    public static boolean shouldCancelWeatherSound(SoundEvent sound) { return enabled(setting(m -> m.weatherSounds)); }
    public static boolean hideAllPrecipitation() { return enabled(setting(m -> m.weather)); }
    public static boolean hideTotemAnimation() { return enabled(setting(m -> m.totemAnimation)); }
    public static boolean hideNametags() { return enabled(setting(m -> m.nametags)); }
    public static boolean hideLightningFlash() { return hideLightning(); }
    public static boolean hideNoRenderEntity(Entity entity) { return isActive() && ((entity instanceof ItemEntity && INSTANCE.items.getValue()) || (entity instanceof ProjectileEntity && INSTANCE.projectiles.getValue())); }
    public static boolean showInvisibleEntities() { return enabled(setting(m -> m.invisibleEntities)); }
    public static boolean hideGlowing() { return enabled(setting(m -> m.glowing)); }
    public static boolean hidePotionIcons() { return enabled(setting(m -> m.potionIcons)); }
    public static boolean hideCrosshair() { return enabled(setting(m -> m.crosshair)); }
    public static boolean hideBossBar() { return enabled(setting(m -> m.bossBar)); }
    public static boolean hideScoreboard() { return enabled(setting(m -> m.scoreboard)); }
    public static boolean hideTitle() { return enabled(setting(m -> m.title)); }
    public static boolean hideHeldItemName() { return enabled(setting(m -> m.heldItemName)); }
    public static boolean hideSpyglassOverlay() { return false; }
    public static boolean hidePortalOverlay() { return enabled(setting(m -> m.portal)); }
    public static boolean hideNausea() { return enabled(setting(m -> m.nausea)); }
    public static boolean hidePumpkinOverlay() { return enabled(setting(m -> m.pumpkin)); }
    public static boolean hidePowderedSnowOverlay() { return enabled(setting(m -> m.powderedSnow)); }
    public static boolean hideInWallOverlay() { return enabled(setting(m -> m.inWallOverlay)); }
    public static boolean hideLiquidOverlay() { return enabled(setting(m -> m.liquidOverlay)); }
    public static Biome.Precipitation filterPrecipitation(Biome.Precipitation precipitation) { return hideAllPrecipitation() ? Biome.Precipitation.NONE : precipitation; }
    public static BlockState filterBlockState(BlockState state) { return PerformanceMode.filter(state); }
    private static final Setting<Boolean> DUMMY = new Setting<>("", false);
}
