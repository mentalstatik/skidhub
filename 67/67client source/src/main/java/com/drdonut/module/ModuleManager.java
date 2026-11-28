package com.drdonut.module;

import com.drdonut.license.LicenseGuard;
import com.drdonut.modules.AimAssist;
import com.drdonut.modules.AnchorMacro;
import com.drdonut.modules.Animations;
import com.drdonut.modules.ArmorTrimHider;
import com.drdonut.modules.AutoClicker;
import com.drdonut.modules.AutoCrystal;
import com.drdonut.modules.AutoInventoryTotem;
import com.drdonut.modules.AutoTotem;
import com.drdonut.modules.AutoTpa;
import com.drdonut.modules.AutoWalk;
import com.drdonut.modules.BlockEntityEsp;
import com.drdonut.modules.BlockEsp;
import com.drdonut.modules.BlockOutline;
import com.drdonut.modules.BoolSetting;
import com.drdonut.modules.ChatMacro;
import com.drdonut.modules.ChunkFinder;
import com.drdonut.modules.ClickGui;
import com.drdonut.modules.ClusterEsp;
import com.drdonut.modules.CoordSnapper;
import com.drdonut.modules.CreamyKeys;
import com.drdonut.modules.CustomAccessories;
import com.drdonut.modules.CustomCrosshair;
import com.drdonut.modules.CustomFov;
import com.drdonut.modules.CustomGlint;
import com.drdonut.modules.DebugHoleEsp;
import com.drdonut.modules.DoubleAnchor;
import com.drdonut.modules.ElytraSwap;
import com.drdonut.modules.FakePay;
import com.drdonut.modules.FakeStats;
import com.drdonut.modules.FastUse;
import com.drdonut.modules.FreeLook;
import com.drdonut.modules.Freecam;
import com.drdonut.modules.Fullbright;
import com.drdonut.modules.GambleRigger;
import com.drdonut.modules.HitBox;
import com.drdonut.modules.HitParticles;
import com.drdonut.modules.HoverTotem;
import com.drdonut.modules.HudRenderer;
import com.drdonut.modules.JumpCircles;
import com.drdonut.modules.MaceBomber;
import com.drdonut.modules.MaceSwap;
import com.drdonut.modules.MobEsp;
import com.drdonut.modules.MotionBlur;
import com.drdonut.modules.NameProtect;
import com.drdonut.modules.NameTags;
import com.drdonut.modules.PlaceholderModule;
import com.drdonut.modules.PlayerEsp;
import com.drdonut.modules.RegionMap;
import com.drdonut.modules.Setting;
import com.drdonut.modules.ShieldBreaker;
import com.drdonut.modules.SkinProtect;
import com.drdonut.modules.SpawnerNametags;
import com.drdonut.modules.SpawnerProtect;
import com.drdonut.modules.Spotify;
import com.drdonut.modules.StaffList;
import com.drdonut.modules.StorageEsp;
import com.drdonut.modules.SusChunkFinder;
import com.drdonut.modules.Triggerbot;
import com.drdonut.modules.WeatherNotifier;
import com.drdonut.modules.Zoom;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    private final Map<Category, List<Module>> byCategory = new LinkedHashMap<>();

    public final ClickGui clickGui;

    public final HudRenderer hud;

    public final Spotify spotify;

    public final BlockOutline blockOutline;

    public final SusChunkFinder susChunkFinder;

    public Fullbright fullbright;

    public AutoWalk autoWalk;

    public WeatherNotifier weatherNotifier;

    public Animations animations;

    @Deprecated
    public Animations swingSpeed;

    public StorageEsp storageEsp;

    public BlockEsp blockEsp;

    public AutoTotem autoTotem;

    public MaceSwap maceSwap;

    public AnchorMacro anchorMacro;

    public AutoCrystal autoCrystal;

    public HitBox hitBox;

    public ElytraSwap elytraSwap;

    public HoverTotem hoverTotem;

    public ShieldBreaker shieldBreaker;

    public Triggerbot triggerbot;

    public AimAssist aimAssist;

    public DoubleAnchor doubleAnchor;

    public MaceBomber maceBomber;

    public NameProtect nameProtect;

    public SkinProtect skinProtect;

    public NameTags nameTags;

    public FastUse fastUse;

    public AutoInventoryTotem autoInventoryTotem;

    public PlayerEsp playerEsp;

    public MobEsp mobEsp;

    public BlockEntityEsp blockEntityEsp;

    public SpawnerNametags spawnerNametags;

    public DebugHoleEsp debugHoleEsp;

    public Freecam freecam;

    public AutoTpa autoTpa;

    public JumpCircles jumpCircles;

    public CustomCrosshair customCrosshair;

    public Zoom zoom;

    public CustomFov customFov;

    public HitParticles hitParticles;

    public MotionBlur motionBlur;

    public CustomGlint customGlint;

    public CustomAccessories customAccessories;

    public ChunkFinder chunkFinder;

    public FreeLook freeLook;

    public AutoClicker autoClicker;

    public CoordSnapper coordSnapper;

    public RegionMap regionMap;

    public ChatMacro chatMacro;

    public FakePay fakePay;

    public FakeStats fakeStats;

    public StaffList staffList;

    public ArmorTrimHider armorTrimHider;

    public SpawnerProtect spawnerProtect;

    public GambleRigger gambleRigger;

    public CreamyKeys creamyKeys;

    public ClusterEsp clusterEsp;

    private Runnable openGuiAction = () -> {
    };

    private BiConsumer<Module, Boolean> toggleListener = (module, enabled) -> {
    };

    private int licenseHeartbeatTicks;

    public ModuleManager() {
        LicenseGuard.requireSession(103);
        for (Category category : Category.values()) {
            this.byCategory.put(category, new ArrayList<>());
        }
        this.susChunkFinder = new SusChunkFinder();
        this.registerPlaceholders();
        this.register(this.blockOutline = new BlockOutline());
        this.register(this.hitParticles = new HitParticles());
        this.register(this.customAccessories = new CustomAccessories());
        this.register(this.motionBlur = new MotionBlur());
        this.register(this.hud = new HudRenderer());
        this.register(this.spotify = new Spotify());
        this.register(this.chatMacro = new ChatMacro());
        this.registerPlaceholder("ConfigShare", "Import/export configs via codes", Category.CLIENT, new BoolSetting("Include HUD Layout", "Share HUD positions too", true));
        this.register(this.animations = new Animations());
        this.swingSpeed = this.animations;
        this.register(this.jumpCircles = new JumpCircles());
        this.register(this.creamyKeys = new CreamyKeys());
        this.register(this.clickGui = new ClickGui());
        LicenseGuard.requireSession(103);
    }

    private void registerPlaceholders() {
        this.register(this.autoTotem = new AutoTotem());
        this.register(this.autoCrystal = new AutoCrystal());
        this.register(this.anchorMacro = new AnchorMacro());
        this.register(this.doubleAnchor = new DoubleAnchor());
        this.register(this.autoInventoryTotem = new AutoInventoryTotem());
        this.register(this.aimAssist = new AimAssist());
        this.register(this.maceSwap = new MaceSwap());
        this.register(this.hitBox = new HitBox());
        this.register(this.elytraSwap = new ElytraSwap());
        this.register(this.hoverTotem = new HoverTotem());
        this.register(this.shieldBreaker = new ShieldBreaker());
        this.register(this.triggerbot = new Triggerbot());
        this.register(this.maceBomber = new MaceBomber());
        this.register(this.skinProtect = new SkinProtect());
        this.register(this.nameProtect = new NameProtect());
        this.register(this.freecam = new Freecam());
        this.register(this.autoTpa = new AutoTpa());
        this.register(this.autoClicker = new AutoClicker());
        this.register(this.fastUse = new FastUse());
        this.register(this.nameTags = new NameTags());
        this.register(this.fakePay = new FakePay());
        this.register(this.weatherNotifier = new WeatherNotifier());
        this.register(this.fakeStats = new FakeStats());
        this.register(this.armorTrimHider = new ArmorTrimHider());
        this.register(this.customCrosshair = new CustomCrosshair());
        this.register(this.staffList = new StaffList());
        this.register(this.customGlint = new CustomGlint());
        this.register(this.customFov = new CustomFov());
        this.register(this.coordSnapper = new CoordSnapper());
        this.register(this.autoWalk = new AutoWalk());
        this.register(this.zoom = new Zoom());
        this.register(this.freeLook = new FreeLook());
        this.register(this.spawnerProtect = new SpawnerProtect());
        this.register(this.gambleRigger = new GambleRigger());
        this.register(this.blockEsp = new BlockEsp());
        this.register(this.storageEsp = new StorageEsp());
        this.register(this.blockEntityEsp = new BlockEntityEsp());
        this.register(this.debugHoleEsp = new DebugHoleEsp());
        this.register(this.fullbright = new Fullbright());
        this.register(this.playerEsp = new PlayerEsp());
        this.register(this.mobEsp = new MobEsp());
        this.register(this.spawnerNametags = new SpawnerNametags());
        this.register(this.clusterEsp = new ClusterEsp());
        this.register(this.susChunkFinder);
        this.register(this.chunkFinder = new ChunkFinder());
        this.register(this.regionMap = new RegionMap());
    }

    private void registerPlaceholder(String name, String description, Category category, Setting<?>... settings) {
        this.register(new PlaceholderModule(name, description, category, settings));
    }

    public void register(Module module) {
        this.modules.add(module);
        this.byCategory.get(module.getCategory()).add(module);
        module.setToggleCallback(this::notifyToggle);
    }

    public List<Module> all() {
        return this.modules;
    }

    public List<Module> inCategory(Category category) {
        return this.byCategory.get(category);
    }

    public void setOpenGuiAction(Runnable action) {
        this.openGuiAction = action;
    }

    public void setToggleListener(BiConsumer<Module, Boolean> listener) {
        this.toggleListener = listener;
    }

    public void notifyToggle(Module module, boolean enabled) {
        this.toggleListener.accept(module, enabled);
    }

    public boolean onKeyPressed(int keyCode) {
        if (this.clickGui.getKeybind().matches(keyCode)) {
            this.openGuiAction.run();
            return true;
        }
        boolean handled = false;
        for (Module module : this.modules) {
            if (module != this.clickGui && module.getKeybind().matches(keyCode)) {
                module.toggle();
                handled = true;
            }
        }
        for (Module module : this.modules) {
            if (module.isEnabled() && module.onKeyPress(keyCode)) {
                handled = true;
            }
        }
        return handled;
    }

    public void onTick() {
        if (++this.licenseHeartbeatTicks >= 127) {
            this.licenseHeartbeatTicks = 0;
            LicenseGuard.requireSession(181);
        }
        for (Module module : this.modules) {
            if (module.isEnabled() && module.getCategory() != Category.COMBAT) {
                module.onTick();
            }
        }
    }

    public void onCombatTick() {
        for (Module module : this.modules) {
            if (module.isEnabled() && module.getCategory() == Category.COMBAT) {
                module.onTick();
            }
        }
    }
}
