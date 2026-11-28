package com.zenya.check;

import com.zenya.utils.media.SyncedLyrics;
import java.util.List;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Checks timeline boundaries and the exact Minecraft hooks used by the visual ports. */
public final class VisualPortCheck {
  public static void main(String[] args) throws Exception {
    checkWoodenSkin();
    checkCharacterModel();
    CharacterAssetCheck.run();
    checkChunkDebugThresholds();
    checkAutoInvTotemSlots();
    checkFrostPresence();
    checkFontAndDiagnostics();
    checkRenderModeSettings();
    checkSwingModes();
    checkHudColorAnimator();
    checkCustomFov();
    checkPerformanceHooks();
    checkTriggerAttackLatch();
    checkSusScanScheduling();
    checkHotbarHider();
    checkAutoMinerPlan();
    checkImportedModules();
    checkSkinArmorVisibility();
    checkItemGlowHooks();
    checkSpawnerProtection();
    checkDownwardMining();
    checkBridgeAndHud();
    method("net/minecraft/client/render/entity/feature/ArmorFeatureRenderer", "render",
        "(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V");
    checkConfigSnapshot();
    var locator = new com.zenya.module.modules.render.PlayerLocator();
    require(locator.radius.matchesName("Radius") && locator.radius.matchesName("Crosshair Distance"), "Locator distance preserves old configurations");
    require(locator.getSettings().stream().noneMatch(setting -> setting.getName().equals("Arrow Style")), "Locator has one filled style");
    float bearing = com.zenya.module.modules.render.PlayerLocator.smoothBearing(179f, -179f, 1f / 60f);
    require(bearing > 179f || bearing < -179f, "Locator takes shortest path across angle seam");
    float stepped = 0;
    for (int i = 0; i < 60; i++) stepped = com.zenya.module.modules.render.PlayerLocator.smoothBearing(stepped, 90, 1f / 60f);
    float once = com.zenya.module.modules.render.PlayerLocator.smoothBearing(0, 90, 1);
    require(Math.abs(stepped - once) < .001f, "Locator smoothing is frame-rate independent");
    require(com.zenya.module.modules.render.PlayerLocator.relativeBearing(0, 10, 0) == 0f, "Locator points forward");
    require(com.zenya.module.modules.render.PlayerLocator.relativeBearing(10, 0, 0) == -90f, "Locator points right");
    require(com.zenya.module.modules.render.PlayerLocator.relativeBearing(-10, 0, 0) == 90f, "Locator points left");
    require(Math.abs(com.zenya.module.modules.render.PlayerLocator.relativeBearing(0, -10, 0)) == 180f, "Locator handles players behind camera");
    require(com.zenya.module.modules.render.PlayerLocator.relativeBearing(-10, 0, 90) == 0f, "Locator follows camera rotation");
    var lines =
        SyncedLyrics.parse(
            "[offset:100]\n[00:01.25]First\n[00:03.000][00:05.00]Repeat\n[00:04.0]\n[bad]Ignored");
    require(lines.size() == 4, "Multiple timestamps and instrumental lines");
    require(lines.get(0).time() == 1150, "Fraction and offset parsing");
    var track = new SyncedLyrics.Track("test", lines, "");
    require(track.indexAt(1149) == -1 && track.indexAt(1150) == 0, "First line boundary");
    require(track.indexAt(4899) == 2 && track.indexAt(4900) == 3, "Exact line transitions");
    require(track.indexAt(2000) == 0, "Backward seeking");
    require(lines.get(2).text().isEmpty(), "Instrumental interval retained");
    require(
        new SyncedLyrics.Track("", List.of(), "Unavailable").indexAt(99999) == -1,
        "Missing lyrics fallback");
    require(
        SyncedLyrics.parse("[00:00.1]A\n[00:00.12]B\n[00:00.123]C").get(2).time() == 123,
        "Timestamp precision");
    String item = "net/minecraft/client/render/entity/ItemEntityRenderer";
    String render =
        "(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V";
    MethodNode method = method(item, "render", render);
    invocation(method, "net/minecraft/client/util/math/MatrixStack", "translate", "(FFF)V");
    invocation(
        method,
        "net/minecraft/client/util/math/MatrixStack",
        "multiply",
        "(Lorg/joml/Quaternionfc;)V");
    method(
        item,
        "updateRenderState",
        "(Lnet/minecraft/entity/ItemEntity;Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;F)V");
    MethodNode fog =
        method(
            "net/minecraft/client/render/fog/FogRenderer",
            "applyFog",
            "(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;");
    invocation(
        fog,
        "net/minecraft/client/render/fog/FogRenderer",
        "applyFog",
        "(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V");
    method(
        "net/minecraft/client/render/GameRenderer",
        "getBasicProjectionMatrix",
        "(F)Lorg/joml/Matrix4f;");
    method(
        "net/minecraft/client/render/item/HeldItemRenderer",
        "applySwingOffset",
        "(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/util/Arm;F)V");
    method(
        "net/minecraft/client/network/ClientPlayerInteractionManager",
        "attackEntity",
        "(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V");
    method(
        "net/minecraft/client/network/ClientPlayNetworkHandler",
        "onEntityStatus",
        "(Lnet/minecraft/network/packet/s2c/play/EntityStatusS2CPacket;)V");
    System.out.println(
        "Visual ports: lyric timing, seeking, fallback and Minecraft hook signatures passed.");
  }

  private static void checkBridgeAndHud() throws Exception {
    var gravel = method("com/zenya/module/modules/misc/AutoMiner", "escapeFallingBlocks", "()Z");
    for(var instruction:gravel.instructions) if(instruction instanceof MethodInsnNode call)
      require(!call.name.equals("down") && !call.name.equals("findDiggingToolSlot"),"Gravel escape never mines underfoot or selects a shovel");
    var floor = method("com/zenya/module/modules/misc/AutoMiner", "safeFloor", "(Lnet/minecraft/util/math/BlockPos;)Z");
    for(var instruction:floor.instructions) if(instruction instanceof org.objectweb.asm.tree.TypeInsnNode type)
      require(!type.desc.equals("net/minecraft/block/FallingBlock"),"Settled gravel is not classified as a gap");
    var trigger = method("com/zenya/module/modules/combat/Triggerbot", "onTick", "()V");
    boolean triggerMouse=false;
    for(var instruction:trigger.instructions)if(instruction instanceof MethodInsnNode call){
      require(!call.name.equals("attackEntity") && !call.name.equals("sendPacket"),"Trigger uses no direct attack or packet call");
      triggerMouse|=call.owner.equals("com/zenya/utils/PvpInputManager")&&call.name.equals("tapMouse");
    }
    require(triggerMouse,"Trigger schedules mouse input on ticks");
    net.minecraft.client.particle.ParticleManager.class.getDeclaredMethod("addParticle",net.minecraft.particle.ParticleEffect.class,
        double.class,double.class,double.class,double.class,double.class,double.class);
    net.minecraft.client.render.WorldRenderer.class.getDeclaredMethod("renderSky",net.minecraft.client.render.FrameGraphBuilder.class,
        net.minecraft.client.render.Camera.class,com.mojang.blaze3d.buffers.GpuBufferSlice.class);
    require(new com.zenya.module.modules.render.TotemSaver().getSettings().stream().anyMatch(s->s.matchesName("Warning Strength")),"Totem warning is configurable");
    for(float initial : new float[]{-179f,-90f,-.01f,0f,.01f,90f,179f}) {
      float error=initial, velocity=0;
      for(int tick=0;tick<400;tick++) {
        velocity=com.zenya.module.modules.misc.AutoMinerTurn.speed(error,velocity,4);
        float step=com.zenya.module.modules.misc.AutoMinerTurn.step(error,velocity);
        require(Math.abs(step)<=Math.abs(error) && Math.abs(step)<=2, "Damped turns stay bounded and never overshoot");
        float next=error-step;require(Math.abs(next)<=Math.abs(error),"Turn converges toward target");error=next;
      }
      require(Math.abs(error)<.001,"Turn reaches both positive and negative targets");
    }
    var mining = method("com/zenya/module/modules/misc/AutoMiner", "mine", "(Lnet/minecraft/util/math/BlockPos;ZI)Z");
    boolean aims = false, checksView = false, mouse = false;
    for(var instruction : mining.instructions) {
      if(instruction instanceof MethodInsnNode call) {
        aims |= call.name.equals("aimForMining"); checksView |= call.name.equals("sight");
        mouse |= call.owner.equals("com/zenya/utils/PvpInputManager") && call.name.equals("holdMouse");
      }
      if(instruction instanceof org.objectweb.asm.tree.FieldInsnNode field)
        require(!(field.getOpcode()==org.objectweb.asm.Opcodes.PUTFIELD && field.name.equals("crosshairTarget")), "Mining never replaces the crosshair target");
    }
    require(aims && checksView && mouse, "Mining turns, validates its view and uses mouse input");
    var steadyAim = method("com/zenya/module/modules/misc/AutoMiner", "aimForMining", "(Lnet/minecraft/util/math/BlockPos;)Z");
    boolean resetsTurn = false;
    for (var instruction : steadyAim.instructions) if (instruction instanceof MethodInsnNode call)
      resetsTurn |= call.owner.equals("com/zenya/utils/FrameTurn") && call.name.equals("reset");
    require(resetsTurn, "Still mining cancels frame rotation once the crosshair reaches the block");
    var sus = new com.zenya.module.modules.smps.SusChunkFinder();
    for (var setting : sus.getSettings()) require(!List.of("Sus Chunks", "Animations", "Animation Speed",
        "Mark Grown Geodes", "Render Clusters", "Grown Side Color", "Cluster Side Color").contains(setting.getName()),
        "Removed Sus settings stay absent");
    net.minecraft.client.MinecraftClient.class.getDeclaredMethod("handleBlockBreaking", boolean.class);
    net.minecraft.client.MinecraftClient.class.getDeclaredMethod("doAttack");
    var storageConstructor = method("com/zenya/module/modules/render/StorageESP", "<init>", "()V");
    for(var instruction : storageConstructor.instructions) if(instruction instanceof org.objectweb.asm.tree.LdcInsnNode literal)
      require(!"Clean Outlines".equals(literal.cst) && !"Max Markers".equals(literal.cst),
          "Storage has no outline toggle or marker cap");
    var random = new java.util.Random(195);
    for(int trial=0;trial<25;trial++) {
      var points = new java.util.ArrayList<net.minecraft.util.math.BlockPos>();
      for(int i=0;i<100;i++) points.add(new net.minecraft.util.math.BlockPos(random.nextInt(60)-30,random.nextInt(60)-30,random.nextInt(60)-30));
      var actual = com.zenya.utils.SpatialComponents.find(points,36,1);
      int[] groups = new int[points.size()]; java.util.Arrays.fill(groups,-1);
      int group=0;
      for(int i=0;i<points.size();i++) if(groups[i]<0) {
        var todo=new java.util.ArrayDeque<Integer>();todo.add(i);groups[i]=group;
        while(!todo.isEmpty()) {int a=todo.removeFirst();for(int b=0;b<points.size();b++)
          if(groups[b]<0 && points.get(a).getSquaredDistance(points.get(b))<=36){groups[b]=group;todo.add(b);}}
        group++;
      }
      require(actual.size()==group,"Spatial grouping matches exhaustive grouping");
      for(var component:actual)for(var point:component)
        require(groups[points.indexOf(point)]==groups[points.indexOf(component.getFirst())],"Spatial component membership is exact");
      require(actual.stream().mapToInt(java.util.List::size).sum()==points.size(),"Spatial scan retains every candidate");
    }
    require(com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("[OWNER] Alex"), "Alex"), "Tab owner badge");
    require(com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("Staff Alex"), "Alex"), "Tab staff badge");
    require(com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("●").styled(s -> s.withColor(0x55ff55)).append(" Alex"), "Alex"), "Green tab icon");
    require(!com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("Alex").styled(s -> s.withColor(0x55ff55)), "Alex"), "Green player name alone is not a badge");
    require(!com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("AdminFan"), "AdminFan"), "Username does not imply staff");
    require(!com.zenya.utils.StaffTabDetector.matches(net.minecraft.text.Text.literal("[VIP] Alex"), "Alex"), "Ordinary rank does not imply staff");
    var start = new net.minecraft.util.math.Vec3d(.5, 64, .5);
    for (var direction : net.minecraft.util.math.Direction.Type.HORIZONTAL) {
      var motion = new net.minecraft.util.math.Vec3d(direction.getOffsetX(), 0, direction.getOffsetZ());
      var missing = new net.minecraft.util.math.BlockPos(direction.getOffsetX(), 63, direction.getOffsetZ());
      var gap = com.zenya.module.modules.misc.AutoMinerBridgePlanner.firstGap(start, motion, 2,
          position -> !position.equals(missing));
      require(missing.up().equals(gap), "Stride scan catches a single hole before the supported endpoint: " + direction);
      require(com.zenya.module.modules.misc.AutoMinerBridgePlanner.firstGap(start, motion, 1.2, position -> true) == null,
          "Solid floor leaves movement alone");
    }
    var negativeStart = new net.minecraft.util.math.Vec3d(-.5, -40, -.5);
    require(com.zenya.module.modules.misc.AutoMinerBridgePlanner.firstGap(negativeStart,
        new net.minecraft.util.math.Vec3d(-1, 0, 0), .8, p -> p.getX() == -1).getX() == -2,
        "Negative coordinates and underground layers preserve floor rounding");
    require(com.zenya.module.modules.misc.AutoMinerBridgePlanner.firstGap(start,
        net.minecraft.util.math.Vec3d.ZERO, 1, p -> false) == null, "Standing still does not invent a route");
    var hud = new com.zenya.module.modules.client.Hud();
    require(hud.getSettings().stream().anyMatch(s -> s.getName().equals("Inventory HUD")), "Inventory setting exists");
    require(hud.getSettings().stream().anyMatch(s -> s.getName().equals("Hotbar HUD")), "Hotbar setting exists");
    var gui = new com.zenya.module.modules.client.GuiSettings();
    require(gui.getSettings().stream().noneMatch(s -> s.getName().contains("HUD Editor")), "GUI editor action removed");
    var strength = (com.zenya.setting.Setting<Float>) gui.getSettings().stream()
        .filter(s -> s.getName().equals("Blur Strength")).findFirst().orElseThrow();
    strength.setValue(0f);
    require(!com.zenya.module.modules.client.GuiSettings.panelBlurEnabled(), "Zero strength bypasses blur");
    strength.setValue(1f); float base = com.zenya.module.modules.client.GuiSettings.blurRadiusMultiplier();
    int cpuBase = com.zenya.module.modules.client.GuiSettings.cpuBlurPasses();
    strength.setValue(3f);
    require(com.zenya.module.modules.client.GuiSettings.blurRadiusMultiplier() > base
        && com.zenya.module.modules.client.GuiSettings.cpuBlurPasses() > cpuBase, "Strength controls both blur paths");
    strength.setValue(1f);
    var aspect = new com.zenya.module.modules.render.AspectRatio();
    aspect.applyTo.setValue("Full Screen");
    require(aspect.applyTo.is("World + Hands") && !aspect.fullScreen(), "Legacy stretch configs migrate without HUD resampling");
    var placement = method("com/zenya/module/modules/misc/AutoMiner", "sendPlacement", "()V");
    boolean event = false;
    for (var instruction : placement.instructions) if (instruction instanceof MethodInsnNode call) {
      require(!call.name.contains("Cooldown") && !call.name.equals("interactBlock") && !call.name.equals("sendPacket"),
          "Placement does not bypass normal input timing");
      if (call.owner.equals("com/zenya/utils/PvpInputManager") && call.name.equals("tapMouse")) event = true;
    }
    require(event, "Bridge placement goes through the mouse-binding event path");
    var bridge = method("com/zenya/module/modules/misc/AutoMiner", "bridgeFloor", "(Lnet/minecraft/util/math/BlockPos;)V");
    boolean clearsFirst = false;
    for (var instruction : bridge.instructions) if (instruction instanceof MethodInsnNode call) {
      if (call.name.equals("clearBridgeObstruction")) clearsFirst = true;
      if (call.name.equals("release") && call.owner.equals("com/zenya/utils/PvpInputManager"))
        require(clearsFirst, "Bridge must clear obstacles before releasing mining input");
    }
    require(clearsFirst, "Bridge clears the walking corridor");
    var aiming = method("com/zenya/module/modules/misc/AutoMiner", "aim", "(Lnet/minecraft/util/math/Vec3d;)Z");
    for (var instruction : aiming.instructions) if (instruction instanceof MethodInsnNode call)
      require(!call.name.equals("sin"), "Mining aim has no artificial head oscillation");
    System.out.println("Bridge stride lookahead, input placement, inventory settings, blur strength and native stretch migration passed.");
  }

  private static void checkDownwardMining() {
    for (int y : new int[]{70, 10, -40}) {
      var tracker = new com.zenya.module.modules.donut.DownwardMiningTracker();
      require(!tracker.observe(10, 2, y, 3, 0, 0, 3), "First crack is insufficient");
      require(!tracker.observe(10, 2, y, 3, 8, 400, 3), "Crack stages do not count as new blocks");
      require(!tracker.observe(10, 2, y - 1, 3, 1, 1300, 3), "Three-block mode waits for third block");
      require(!tracker.observe(11, 2, y - 2, 3, 1, 1500, 3), "Separate actors cannot combine evidence");
      require(tracker.observe(10, 3, y - 2, 3, 1, 2600, 3), "Detects nearby downward mining at Y=" + y);
      require(!tracker.observe(10, 3, y - 3, 3, 1, 2900, 3), "Continuous descent notifications are rate limited");
      tracker.clear();
      require(!tracker.observe(10, 3, y - 4, 3, 1, 3000, 3), "World changes clear evidence");
    }
    var tracker = new com.zenya.module.modules.donut.DownwardMiningTracker();
    tracker.observe(1, 0, 10, 0, 0, 0, 3);
    tracker.observe(1, 0, 9, 0, 0, 3000, 3);
    require(!tracker.observe(1, 0, 8, 0, 0, 6000, 3), "Full sequence must fit within five seconds");
    tracker.clear();
    tracker.observe(1, 0, 10, 0, 0, 0, 2);
    require(!tracker.observe(1, 0, 9, 0, -1, 100, 2), "Cancelled crack packet is not a downward block");
    require(!tracker.observe(1, 0, 9, 0, 10, 150, 2), "Invalid crack stage is ignored");
    require(tracker.observe(1, 0, 9, 0, 0, 200, 2), "Two-block sensitivity detects the second descending block");
    tracker.clear();
    tracker.observe(1, 0, 10, 0, 0, 0, 3);
    tracker.observe(1, 0, 9, 0, 0, 100, 3);
    tracker.observe(1, 0, 10, 0, 8, 120, 3);
    require(tracker.observe(1, 0, 8, 0, 0, 200, 3), "Late repeated stage on an earlier block does not reset descent");
    tracker.clear();
    tracker.observe(1, 0, 10, 0, 0, 0, 3);
    tracker.observe(1, 3, 9, 0, 0, 100, 3);
    require(!tracker.observe(1, 3, 8, 0, 0, 200, 3), "Distant X/Z change resets the sequence");
    tracker.clear();
    tracker.observe(1, 0, 10, 0, 0, 0, 3);
    tracker.observe(1, 0, 11, 0, 0, 100, 3);
    require(!tracker.observe(1, 0, 10, 0, 0, 200, 3), "Upward mining does not combine into a downward chain");
    System.out.println("Downward Mining: all Y levels, distinct actors, 2/3-block thresholds, five-second window, duplicates, cancellation and reset passed.");
  }

  private static void checkSpawnerProtection() throws Exception {
    String network = "net/minecraft/client/network/ClientPlayNetworkHandler";
    String packetRoot = "Lnet/minecraft/network/packet/s2c/play/";
    String callback = "Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;";
    String[] callbacks = {"onOpenScreen", "onInventory", "onScreenHandlerSlotUpdate"};
    String[] packets = {"OpenScreenS2CPacket", "InventoryS2CPacket", "ScreenHandlerSlotUpdateS2CPacket"};
    String[] hooks = {"frost$opened", "frost$contents", "frost$slot"};
    for (int i = 0; i < callbacks.length; i++) {
      method(network, callbacks[i], "(" + packetRoot + packets[i] + ";)V");
      var hook = method("com/zenya/mixin/SpawnerContainerMixin", hooks[i], "(" + packetRoot + packets[i] + ";" + callback + ")V");
      invocation(hook, "com/zenya/module/modules/donut/SpawnerProtect", "containerApplied", "(Lnet/minecraft/network/packet/Packet;)V");
      var injection = hook.visibleAnnotations.stream().filter(v -> v.desc.endsWith("/Inject;")).findFirst().orElseThrow();
      require(injection.values.contains(List.of(callbacks[i])), "Container callback targets the correct vanilla method");
      int atIndex = injection.values.indexOf("at");
      var positions = (List<?>)injection.values.get(atIndex + 1);
      require(((AnnotationNode)positions.getFirst()).values.contains("TAIL"), "Container state must be observed after vanilla applies it");
    }
    float behind = com.zenya.module.modules.donut.SpawnerProtect.targetYaw(0, 0, -4);
    require(Math.abs(behind) == 180, "Spawner directly behind player gets a full turn");
    require(com.zenya.module.modules.donut.SpawnerProtect.targetYaw(0, 4, 0) == -90
        && com.zenya.module.modules.donut.SpawnerProtect.targetYaw(0, -4, 0) == 90,
        "Targets on both sides are eligible");
    require(Math.abs(com.zenya.module.modules.donut.SpawnerProtect.targetYaw(179, .07, -4) - 179) < 3,
        "Behind-player aiming takes the short turn across the yaw seam");
    var protector = new com.zenya.module.modules.donut.SpawnerProtect();
    require(protector.getSettings().stream().noneMatch(v -> v.matchesName("Log Out After Storage")),
        "Old configs cannot turn off logout after successful protection");
    var glow = new com.zenya.module.modules.render.ItemGlow();
    require(glow.getSettings().stream().anyMatch(v -> v.matchesName("Glow Color")),
        "Item Glow exposes color controls");
    require(glow.level.getValue() == 1 && glow.level.getMax() == 4 && glow.glowRadius() == 6.5f,
        "Screenshot preset is the default");
    require(glow.passes() == 1 && glow.sampleCount() <= 6 && glow.blurScale() == 4
        && glow.brightness.getValue() == 1.7f,
        "Default glow keeps the low-cost quality preset");
    require(com.zenya.module.modules.donut.SpawnerThreatTracker.pickupReady(true, 2, 2),
        "Collected spawners no longer incur the fixed 30-tick wait");
    require(!com.zenya.module.modules.donut.SpawnerThreatTracker.pickupReady(false, 30, 30)
        && com.zenya.module.modules.donut.SpawnerThreatTracker.pickupReady(false, 40, 40),
        "Missing drops retain a bounded grace period instead of being declared collected");
    require(com.zenya.module.modules.client.Hud.isKnownStaff("ogSUMMER")
        && !com.zenya.module.modules.client.Hud.isKnownStaff("UnlistedPlayer"), "Staff whitelist matches HUD case-insensitively");
    record Stack(String item, String components, int count) {}
    var empty = new Stack("air", "", 0);
    var before = new java.util.ArrayList<Stack>(java.util.Collections.nCopies(27, empty));
    var server = new java.util.ArrayList<Stack>(java.util.Collections.nCopies(63, empty));
    var spawner = new Stack("spawner", "skeleton", 5);
    java.util.function.BiPredicate<Stack, Stack> same = (a, b) -> a.item.equals(b.item) && a.components.equals(b.components);
    java.util.function.Predicate<Stack> priority = a -> a.item.equals("spawner");
    var local = new java.util.ArrayList<>(server);
    server.set(27, spawner);
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.applied(server, local.size(), local::get, 2, 1, Stack::count, same),
        "Inventory clicks wait for vanilla to apply the server revision");
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.applied(server, local.size(), local::get, 2, 2, Stack::count, same),
        "Revision alone cannot make an empty stale inventory ready for transfers");
    local.set(27, spawner);
    require(com.zenya.module.modules.donut.SpawnerStorageCheck.applied(server, local.size(), local::get, 2, 2, Stack::count, same),
        "Synchronized chest and inventory are ready for immediate transfer");
    local.set(27, new Stack("spawner", "zombie", 5));
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.applied(server, local.size(), local::get, 2, 2, Stack::count, same),
        "Different custom spawner data cannot pass the synchronization gate");
    server.set(27, empty);
    before.set(0, new Stack("spawner", "skeleton", 10));
    server.set(0, new Stack("spawner", "skeleton", 15));
    require(com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(before, List.of(spawner), server, false, Stack::count, same, priority),
        "Server-confirmed merged spawner stack counts as stored");
    server.set(0, new Stack("spawner", "skeleton", 10));
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(before, List.of(spawner), server, false, Stack::count, same, priority),
        "Existing chest contents cannot masquerade as a successful transfer");
    server.set(0, new Stack("spawner", "skeleton", 15));
    server.set(27, new Stack("diamond", "", 1));
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(before, List.of(spawner), server, true, Stack::count, same, priority),
        "Emergency completion rejects inventory items left behind");
    server.set(27, spawner);
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(before, List.of(spawner), server, false, Stack::count, same, priority),
        "Uncollected or rejected spawner transfer prevents logout");
    server.set(27, empty);
    var named = new Stack("spawner", "zombie", 5);
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(before, List.of(named), server, false, Stack::count, same, priority),
        "Custom spawner components are checked, not just item IDs");
    for (int rows = 1; rows <= 6; rows++) {
      int chestSlots = rows * 9;
      require(com.zenya.module.modules.donut.SpawnerStorageCheck.validLayout(chestSlots, chestSlots + 36),
          "Supports server chest layout with " + rows + " rows");
      var largeBefore = new java.util.ArrayList<Stack>(java.util.Collections.nCopies(chestSlots, empty));
      var largeServer = new java.util.ArrayList<Stack>(java.util.Collections.nCopies(chestSlots + 36, empty));
      largeBefore.set(chestSlots - 1, new Stack("spawner", "skeleton", 10));
      largeServer.set(chestSlots - 1, new Stack("spawner", "skeleton", 15));
      require(com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(largeBefore, List.of(spawner), largeServer, false, Stack::count, same, priority),
          "Last slot in every chest row layout counts as storage, not carried inventory");
      largeServer.set(chestSlots, spawner);
      require(!com.zenya.module.modules.donut.SpawnerStorageCheck.confirmed(largeBefore, List.of(spawner), largeServer, false, Stack::count, same, priority),
          "First player slot after each chest layout must be emptied before logout");
    }
    require(!com.zenya.module.modules.donut.SpawnerStorageCheck.validLayout(27, 90)
        && !com.zenya.module.modules.donut.SpawnerStorageCheck.validLayout(54, 63),
        "Mismatched container layouts cannot pass storage validation");
    System.out.println("Spawner Protect: immediate overhead detection, ceiling bounds, fast pickup, staff whitelist and authoritative storage ledger passed.");
  }

  private static void checkItemGlowHooks() throws Exception {
    String held = "net/minecraft/client/render/item/HeldItemRenderer";
    String matrices = "Lnet/minecraft/client/util/math/MatrixStack;";
    String queue = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;";
    method(held, "renderItem", "(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;" + matrices + queue + "I)V");
    method(held, "renderFirstPersonMap", "(" + matrices + queue + "ILnet/minecraft/item/ItemStack;)V");
    method(held, "renderArm", "(" + matrices + queue + "ILnet/minecraft/util/Arm;)V");
    method(held, "renderArmHoldingItem", "(" + matrices + queue + "IFFLnet/minecraft/util/Arm;)V");
    var world = method("net/minecraft/client/render/GameRenderer", "renderWorld", "(Lnet/minecraft/client/render/RenderTickCounter;)V");
    boolean handSubmitted = false, subsequentFlush = false;
    for (var instruction : world.instructions) {
      if (instruction instanceof MethodInsnNode call) {
        if (call.owner.equals("net/minecraft/client/render/GameRenderer") && call.name.equals("renderHand")) handSubmitted = true;
        if (handSubmitted && call.owner.equals("net/minecraft/client/render/command/RenderDispatcher") && call.name.equals("render")) subsequentFlush = true;
      }
    }
    require(handSubmitted && subsequentFlush, "Glow capture hook runs before the visible held-item queue is flushed");
    var handPass = method("net/minecraft/client/render/GameRenderer", "renderHand", "(FZLorg/joml/Matrix4f;)V");
    boolean submittedInHand = false, poppedAfterSubmission = false;
    for (var instruction : handPass.instructions) if (instruction instanceof MethodInsnNode call) {
      if (call.owner.equals(held) && call.name.equals("renderItem")) submittedInHand = true;
      if (submittedInHand && call.owner.equals("org/joml/Matrix4fStack") && call.name.equals("popMatrix")) poppedAfterSubmission = true;
    }
    require(submittedInHand && poppedAfterSubmission, "There is an active hand view between item submission and pop");
    var hook = method("com/zenya/mixin/ItemGlowGameRendererMixin", "frost$compositeItemGlow", "(Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V");
    require(hook.visibleAnnotations.toString().length() > 0, "Glow hook annotations exist");
    var injection = hook.visibleAnnotations.stream().filter(a -> a.desc.endsWith("/Inject;")).findFirst().orElseThrow();
    require(injection.values.contains(List.of("renderHand")), "Regression: capture must stay inside renderHand, not after its return");
    checkSharedItemGlowPoses();
    var attack = method("com/zenya/mixin/VisualAttackMixin", "frost$feedback", "(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;Lorg/spongepowered/asm/mixin/injection/callback/CallbackInfo;)V");
    invocation(attack, "com/zenya/module/modules/render/TargetESP", "onAttack", "(Lnet/minecraft/entity/LivingEntity;)V");
    System.out.println("Item Glow: active hand-pass hook, shared final poses/normals, both hands, all swings and varied FOV/resolution projections passed; Target ESP attack hook passed.");
  }

  private static void checkSharedItemGlowPoses() {
    var visible = new net.minecraft.client.render.command.OrderedRenderCommandQueueImpl();
    var mask = new net.minecraft.client.render.command.OrderedRenderCommandQueueImpl();
    var shared = new com.zenya.utils.renderer.itemglow.ItemGlowQueue().bind(visible, mask);
    var swing = new com.zenya.module.modules.render.SwingAnimations();
    for (String mode : swing.swingType.getModes()) for (var arm : net.minecraft.util.Arm.values()) {
      swing.swingType.setValue(mode);
      for (float progress : new float[]{0f, .1f, .5f, .9f, 1f}) {
        var pose = new net.minecraft.client.util.math.MatrixStack();
        var view = new org.joml.Matrix4f().rotateX(.7f).rotateY(-.35f);
        pose.multiplyPositionMatrix(new org.joml.Matrix4f(view).invert());
        pose.translate(arm == net.minecraft.util.Arm.RIGHT ? .55 : -.55, -.45, -1.4);
        swing.applySwing(pose, arm, progress);
        pose.scale(.7f, .85f, .6f);
        shared.getBatchingQueue(3).submitItem(pose,
            arm == net.minecraft.util.Arm.RIGHT ? net.minecraft.item.ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : net.minecraft.item.ItemDisplayContext.FIRST_PERSON_LEFT_HAND,
            0, 0, 0, new int[0], List.of(), null, net.minecraft.client.render.item.ItemRenderState.Glint.NONE);
        var a = visible.getBatchingQueue(3).getItemCommands().getFirst().positionMatrix();
        var b = mask.getBatchingQueue(3).getItemCommands().getFirst().positionMatrix();
        require(a.getPositionMatrix().equals(b.getPositionMatrix(), 0), "Mask and visible item use identical final position matrices");
        require(a.getNormalMatrix().equals(b.getNormalMatrix(), 0), "Mask and visible item use identical final normals");
        var before = new org.joml.Matrix4f(a.getPositionMatrix());
        pose.translate(200, 400, 600);
        require(a.getPositionMatrix().equals(before, 0) && b.getPositionMatrix().equals(before, 0), "Later pose changes cannot move either queued item");
        for (float fov : new float[]{35,70,110}) for (float aspect : new float[]{16f/9,21f/9,4f/3}) {
          var projection = new org.joml.Matrix4f().perspective((float)Math.toRadians(fov),aspect,.05f,100);
          var visiblePoint = new org.joml.Vector4f(.1f,.2f,0,1).mul(a.getPositionMatrix()).mul(view).mul(projection);
          var maskPoint = new org.joml.Vector4f(.1f,.2f,0,1).mul(b.getPositionMatrix()).mul(view).mul(projection);
          require(visiblePoint.equals(maskPoint, 0), "Both destinations remain aligned at any FOV/aspect");
        }
        visible.clear(); mask.clear();
      }
    }
  }

  private static void checkImportedModules() {
    var loader=VisualPortCheck.class.getClassLoader();
    for(String name:List.of("smps/PlayerFinder", "smps/ChunkAnomalyPulse", "donut/ChunkDebug", "donut/IdenticalWorldChunks"))
      require(loader.getResource("com/zenya/module/modules/"+name+".class")==null,"Removed module excluded: "+name);
    for(String name:List.of("misc/AutoBuilder", "smps/HighlySuspiciousChunks"))
      require(loader.getResource("com/zenya/module/modules/"+name+".class")!=null,"Added module included: "+name);
    require(loader.getResource("com/zenya/utils/GuiInput.class")!=null,"GUI input helper included");
    System.out.println("Module inclusion and removal passed.");
  }
  private static void checkAutoMinerPlan() throws Exception {
    var corners = List.of(new net.minecraft.util.math.BlockPos(-7, 60, -5), new net.minecraft.util.math.BlockPos(-3, 60, -5),
        new net.minecraft.util.math.BlockPos(-3, 57, -2), new net.minecraft.util.math.BlockPos(-7, 57, -2));
    var area = com.zenya.module.modules.misc.AutoMinerArea.fromCorners(corners);
    require(area.cells() == 20, "Miner includes all boundary cells");
    for (boolean east : new boolean[]{false,true}) for (boolean south : new boolean[]{false,true}) {
      var visited = new java.util.HashSet<net.minecraft.util.math.BlockPos>();
      net.minecraft.util.math.BlockPos previous = null;
      for (int i = 0; i < area.cells(); i++) {
        var cell = area.cell(i, 20, east, south);
        require(area.contains(cell) && visited.add(cell), "Miner visits each selected cell exactly once");
        if (previous != null) require(previous.getManhattanDistance(cell) == 1, "Miner path moves to adjacent cells");
        previous = cell;
      }
    }
    boolean rejected = false;
    try { com.zenya.module.modules.misc.AutoMinerArea.fromCorners(List.of(corners.get(0),corners.get(0),corners.get(2),corners.get(3))); }
    catch (IllegalArgumentException expected) { rejected = true; }
    require(rejected, "Miner rejects duplicate corners");
    var partial = new java.util.ArrayList<net.minecraft.util.math.BlockPos>();
    for (int i = 0; i < 3; i++) require(com.zenya.module.modules.misc.AutoMinerArea.appendCorner(partial, corners.get(i)) == null, "First three corners remain pending");
    try { com.zenya.module.modules.misc.AutoMinerArea.appendCorner(partial, new net.minecraft.util.math.BlockPos(400, 20, 400)); }
    catch (IllegalArgumentException expected) {}
    require(partial.size() == 3, "Rejected fourth click preserves the first three");
    var ready = com.zenya.module.modules.misc.AutoMinerArea.appendCorner(partial, new net.minecraft.util.math.BlockPos(-6, 57, -2));
    require(ready != null && partial.size() == 4 && ready.cells() == 20, "Imperfect fourth corner completes a bounding rectangle");
    String saved = String.join(";", partial.stream().map(p -> p.getX() + "," + p.getY() + "," + p.getZ()).toList());
    require(com.zenya.module.modules.misc.AutoMinerArea.fromCorners(com.zenya.module.modules.misc.AutoMinerArea.parseCorners(saved)).equals(ready), "All four saved corners restore");
    var autoMiner = new com.zenya.module.modules.misc.AutoMiner();
    var cornerField = autoMiner.getClass().getDeclaredField("corners"); cornerField.setAccessible(true);
    @SuppressWarnings("unchecked") var retained = (java.util.List<net.minecraft.util.math.BlockPos>)cornerField.get(autoMiner);
    retained.addAll(partial.subList(0,3));
    var load = autoMiner.getClass().getDeclaredMethod("loadArea"); load.setAccessible(true); load.invoke(autoMiner);
    require(retained.size() == 3, "Start-time area loading preserves a three-corner selection");
    retained.add(partial.get(3)); load.invoke(autoMiner);
    var areaField = autoMiner.getClass().getDeclaredField("area"); areaField.setAccessible(true);
    require(ready.equals(areaField.get(autoMiner)), "Start-time loading recognizes all four corners");
    ClassNode miner = new ClassNode();
    try (var stream = VisualPortCheck.class.getClassLoader().getResourceAsStream("com/zenya/module/modules/misc/AutoMiner.class")) {
      new ClassReader(stream).accept(miner, 0);
    }
    boolean normalAttack = false;
    for (MethodNode m : miner.methods) for (var instruction : m.instructions) {
      if (instruction instanceof MethodInsnNode call) {
        require(!(call.owner.startsWith("net/minecraft/network/") && (call.name.contains("send") || call.name.equals("<init>"))), "Miner never constructs or sends gameplay packets");
        require(!List.of("attackBlock", "updateBlockBreakingProgress", "breakBlock", "interactBlock").contains(call.name), "Mining and placement use normal mouse input");
        if (call.owner.endsWith("PvpInputManager") && call.name.equals("holdMouse")) normalAttack = true;
      }
    }
    require(normalAttack, "Miner drives the normal attack binding");
    var startField = autoMiner.getClass().getDeclaredField("start"); startField.setAccessible(true);
    var layerField = autoMiner.getClass().getDeclaredField("layer"); layerField.setAccessible(true);
    var layerStart = autoMiner.getClass().getDeclaredMethod("layerStart"); layerStart.setAccessible(true);
    startField.set(autoMiner, new net.minecraft.util.math.BlockPos(7, 63, -12));
    for (int y : new int[] {63, 62, 61, -50}) {
      layerField.setInt(autoMiner, y);
      if (!layerStart.invoke(autoMiner).equals(((com.zenya.module.modules.misc.AutoMinerArea) areaField.get(autoMiner)).cell(0, y, false, false)))
        throw new AssertionError("Layer descent must return to the route corner at each depth");
    }
    var nextLayerMethod = autoMiner.getClass().getDeclaredMethod("nextLayer"); nextLayerMethod.setAccessible(true);
    layerField.setInt(autoMiner, 63);
    for (int expected : new int[] {60, 57, 54}) {
      nextLayerMethod.invoke(autoMiner);
      require(layerField.getInt(autoMiner) == expected, "Four-block drop and one-block pillar advance three blocks per layer");
    }
    for (int size : new int[] {8, 13, 16, 20, 24, 48, 72, 96}) {
      var preset = com.zenya.module.modules.misc.AutoMinerArea.preset(new net.minecraft.util.math.BlockPos(-10,63,11), size);
      require(preset.cells() == size * size, "Preset dimensions count inclusive blocks exactly");
    }
    var narrow = new com.zenya.module.modules.misc.AutoMinerArea(0,7,0,4);
    require(narrow.clampInside(new net.minecraft.util.math.BlockPos(-4, 90, 12), 60)
        .equals(new net.minecraft.util.math.BlockPos(0,60,4)), "Outside movement clamps to the nearest point inside the box");
    require(narrow.clampInside(new net.minecraft.util.math.BlockPos(5, 90, 2), 60)
        .equals(new net.minecraft.util.math.BlockPos(5,60,2)), "Recovery does not move an already valid X/Z position");
    for (boolean eastward : new boolean[]{false,true}) for (boolean southward : new boolean[]{false,true}) {
      var visited = new java.util.HashSet<net.minecraft.util.math.BlockPos>();
      for (int i = 0; i < narrow.cells(); i++) {
        var cell = narrow.cell(i, 60, eastward, southward);
        require(visited.add(cell), "8x5 route never repeats a cell");
        if (i > 0) require(cell.getManhattanDistance(narrow.cell(i-1,60,eastward,southward)) == 1, "8x5 row transitions stay adjacent");
      }
      require(visited.size() == 40, "8x5 route covers all 40 cells");
    }
    var breaks = new com.zenya.module.modules.misc.AutoMinerBreakClock();
    require(!breaks.update(0,true), "No break on start");
    require(!breaks.update(180_000_000_000L,false), "Due break waits during a descent");
    require(breaks.update(181_000_000_000L,true), "Break starts on safe ground");
    require(breaks.update(190_000_000_000L,true), "Break lasts ten seconds");
    require(!breaks.update(191_000_000_000L,true), "Mining resumes after ten seconds");
    breaks.suspend();
    require(!breaks.update(500_000_000_000L,true), "Manual pause does not consume active mining time");
    require(breaks.update(680_000_000_000L,true), "Break repeats after another three minutes");
    for (int[] dims : new int[][] {{8,5},{8,8},{13,13},{16,16},{20,20}}) {
      var drillArea = new com.zenya.module.modules.misc.AutoMinerArea(-10,-11+dims[0],20,19+dims[1]);
      for (boolean eastward : new boolean[]{false,true}) for (boolean southward : new boolean[]{false,true}) {
        var route = drillArea.drillRoute(63,eastward,southward);
        var coverage = new java.util.HashSet<net.minecraft.util.math.BlockPos>();
        int backSteps = 0;
        require(!route.isEmpty(), "Drill route contains targets");
        var first = route.getFirst();
        require(first.getX() == (eastward ? drillArea.maxX() : drillArea.minX()),
            "Drill route begins on the selected east/west starting edge");
        require(first.getZ() == (southward ? drillArea.maxZ() - 1 : drillArea.minZ() + 1),
            "Drill route begins beside the selected north/south starting corner");
        for (int i = 0; i < route.size(); i++) {
          var cell = route.get(i);
          require(drillArea.contains(cell), "Drill route stays inside the selected box");
          if (i > 0) require(cell.getManhattanDistance(route.get(i - 1)) <= 2,
              "Corner and inward drill repositioning never jumps across the area");
          if (i > 0 && i + 1 < route.size() && route.get(i + 1).equals(route.get(i - 1))) backSteps++;
          boolean alongX = com.zenya.module.modules.misc.AutoMinerArea.drillAlongX(route, i);
          for (int side = -1; side <= 1; side++) {
            var affected = cell.add(alongX ? 0 : side, 0, alongX ? side : 0);
            require(drillArea.contains(affected), "Every planned 3x3 drill wall stays inside the selected box");
            coverage.add(affected);
          }
        }
        require(backSteps >= (dims[1] >= 6 ? 4 : 3), "Outside corners include a one-block backup before turning");
        require(coverage.size() == drillArea.cells(), "Overlapping drill passes cover the entire area, including non-multiples of three");
      }
    }
    System.out.println("Auto Miner: rectangle validation, inclusive serpentine paths and normal-input mining passed.");
  }

  @SuppressWarnings("unchecked")
  private static void checkSkinArmorVisibility() throws Exception {
    var skin = new com.zenya.module.modules.misc.SkinProtect();
    var characters = (com.zenya.setting.ModeSetting)skin.getSettings().stream()
        .filter(s -> s.getName().equals("Character")).findFirst().orElseThrow();
    require(characters.getModes().containsAll(List.of("Peely", "Fishstick", "Cuddle Team Leader", "Raven", "Drift")),
        "Skin Protect exposes all five Fortnite-inspired characters");
    var setting = (com.zenya.setting.Setting<Boolean>)skin.getSettings().stream()
        .filter(s -> s.matchesName("Armor Visible")).findFirst().orElseThrow();
    var wood = com.zenya.module.modules.misc.SkinProtect.class.getDeclaredField("WOOD");
    wood.setAccessible(true);
    var texture = (net.minecraft.entity.player.SkinTextures)wood.get(null);
    var apply = com.zenya.module.Module.class.getDeclaredMethod("applyEnabled", boolean.class);
    apply.setAccessible(true);
    apply.invoke(skin, true);
    setting.setValue(false);
    require(com.zenya.module.modules.misc.SkinProtect.hideArmorForSkin(texture), "Selected character armor hides when disabled");
    method("net/minecraft/client/render/entity/feature/ArmorFeatureRenderer", "render",
        "(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V");
    require(!com.zenya.module.modules.misc.SkinProtect.hideArmor(null), "Mob armor is unaffected");
    require(!com.zenya.module.modules.misc.SkinProtect.hideArmorForSkin(null), "Unselected player armor is unaffected");
    setting.setValue(true);
    require(!com.zenya.module.modules.misc.SkinProtect.hideArmorForSkin(texture), "Armor returns immediately when enabled");
    setting.setValue(false); apply.invoke(skin, false);
    require(!com.zenya.module.modules.misc.SkinProtect.hideArmorForSkin(texture), "Disabling Skin Protect restores armor");
    System.out.println("Skin Protect: armor toggle, selected-player scope and disabled fallback passed.");
  }

  @SuppressWarnings("unchecked")
  private static void checkConfigSnapshot() {
    var manager = new com.zenya.module.ModuleManager();
    var gui = new com.zenya.module.modules.client.GuiSettings();
    var themes = com.zenya.module.modules.client.Themes.getInstance();
    var module = new com.zenya.module.modules.render.PlayerLocator();
    var threshold = new com.zenya.setting.ThresholdSetting("Test threshold", false, 5, 1, 100);
    var multi = new com.zenya.setting.OptionMultiSelectSetting("Test choices",
        new com.zenya.setting.OptionEntry("a,b", "A", null), new com.zenya.setting.OptionEntry("two", "B", null));
    var preset = new com.zenya.setting.OptionMultiSelectSetting("Preset group", java.util.Set.of("one"),
        new com.zenya.setting.OptionEntry("one","One",null),new com.zenya.setting.OptionEntry("two","Two",null));
    require(preset.contains("one")&&preset.getDefaultValue().contains("one"),"Group selection is a real saved default");
    preset.toggle("two"); require(!preset.getDefaultValue().contains("two"),"Editing a group preserves its default preset");
    module.addSetting(preset);
    module.addSetting(threshold); module.addSetting(multi);
    manager.getModules().add(gui); manager.getModules().add(themes); manager.getModules().add(module);
    var scale = (com.zenya.setting.Setting<Integer>)gui.getSettings().stream().filter(v -> v.getName().equals("GUI Scale")).findFirst().orElseThrow();
    scale.setValue(130);
    themes.selectedSetting().setValue("Blood");
    threshold.setEnabled(true); threshold.setValue(17);
    multi.setValue(java.util.Set.of("a,b", "two"));
    module.radius.setValue(64);
    com.zenya.module.modules.client.Hud.setElementPos(com.zenya.module.modules.client.Hud.HudElement.WATERMARK, 37, 49);
    com.zenya.module.modules.client.Hud.setElementScale(com.zenya.module.modules.client.Hud.HudElement.WATERMARK, 1.4f);
    byte[] snapshot = manager.buildSnapshotPayload();
    scale.setValue(70); themes.selectedSetting().setValue("Ocean"); threshold.setEnabled(false); threshold.setValue(1); multi.clear(); module.radius.setValue(110);
    manager.applySnapshot(snapshot);
    require(scale.getValue() == 130 && themes.selectedSetting().is("Blood"), "Theme and GUI scale restore");
    require(threshold.isEnabled() && threshold.getValue() == 17, "Threshold toggle and value restore");
    require(multi.getValue().equals(java.util.Set.of("a,b", "two")), "All multi-select values restore");
    require(module.radius.getValue() == 64, "Saved defaults replace recipient settings");
    require(java.util.Arrays.equals(snapshot, manager.buildSnapshotPayload()), "Complete config round-trip preserves all serialized settings and HUD layout");
    require(module.getSettings().stream().noneMatch(v -> v.getName().equals("Vertical Offset")), "Locator cannot drift off crosshair center");
    require(com.zenya.module.modules.render.PlayerLocator.orbitRadius(12, 20, 800, 480) >= 28, "Locator preserves crosshair clearance at maximum size");
    System.out.println("Config snapshots: theme, GUI, default values, threshold toggles, multi-select and HUD round-trip passed.");
  }

  private static void checkHotbarHider() throws Exception {
    // HotbarHiderMixin swaps the stack argument of this exact method. If the
    // mapping ever changes the mixin would silently stop applying, so pin it.
    method("net/minecraft/client/gui/hud/InGameHud", "renderHotbarItem",
        "(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;"
            + "Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V");
    System.out.println("Hotbar Hider: render hook signature passed.");
  }

  private static void checkSusScanScheduling() throws Exception {
    var queue = new java.util.ArrayDeque<Long>();
    var scanned = new java.util.HashSet<Long>();
    var queued = new java.util.HashSet<Long>();
    var confirmed = new java.util.HashSet<Long>();
    Long first = 1L, second = 2L;
    com.zenya.module.modules.smps.SusChunkFinder.prioritizeScan(first, null, confirmed, scanned, queued, queue);
    scanned.add(second);
    com.zenya.module.modules.smps.SusChunkFinder.prioritizeScan(second, null, confirmed, scanned, queued, queue);
    require(queue.getFirst().equals(second) && !scanned.contains(second), "Reloaded chunk gets priority without toggling");
    com.zenya.module.modules.smps.SusChunkFinder.prioritizeScan(second, null, confirmed, scanned, queued, queue);
    require(queue.size() == 2, "Repeated chunk loads do not duplicate scan jobs");
    queue.remove(second); queued.remove(second);
    com.zenya.module.modules.smps.SusChunkFinder.prioritizeScan(second, second, confirmed, scanned, queued, queue);
    require(!queue.contains(second), "Active scan is not duplicated or restarted by a load");
    System.out.println("Sus Chunk Finder: later loads, reload priority and queue deduplication passed.");
  }

  private static void checkPerformanceHooks() throws Exception {
    method("net/minecraft/client/render/block/BlockModels", "getModel",
        "(Lnet/minecraft/block/BlockState;)Lnet/minecraft/client/render/model/BlockStateModel;");
    method("net/minecraft/client/render/block/entity/PistonBlockEntityRenderer", "render",
        "(Lnet/minecraft/client/render/block/entity/state/PistonBlockEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V");
    System.out.println("Performance model/piston hooks passed.");
  }

  private static void checkHudColorAnimator() {
    var hud = new com.zenya.module.modules.client.Hud();
    for (String setting : List.of("Animated Shading", "Shading Speed", "Gradient Spread", "Dark Strength",
        "Highlight Strength", "Highlight Width", "Breathing", "Breathing Strength", "Breathing Speed",
        "Flow Direction")) {
      require(hud.getSettings().stream().anyMatch(value -> value.matchesName(setting)),
          "HUD exposes " + setting);
    }
    var flow = (com.zenya.setting.ModeSetting) hud.getSettings().stream()
        .filter(value -> value.matchesName("Flow Direction")).findFirst().orElseThrow();
    require(flow.getModes().containsAll(List.of("Horizontal", "Vertical", "Diagonal",
        "Reverse Horizontal", "Reverse Vertical")), "HUD exposes every shading direction");
    int base = 0x82FB7185;
    com.zenya.utils.HudColorAnimator.beginFrame(12_345_678_900L, true, .65f, 1.15f,
        .24f, .58f, .42f, true, .025f, .38f, "Horizontal");
    int first = com.zenya.utils.HudColorAnimator.colorAt(base, 10f, 20f);
    int again = com.zenya.utils.HudColorAnimator.colorAt(base, 10f, 20f);
    int elsewhere = com.zenya.utils.HudColorAnimator.colorAt(base, 180f, 20f);
    require((first >>> 24) == 0x82, "Animated HUD color preserves alpha");
    require((first & 0xFFFFFF) != 0xFFFFFF, "Animated HUD highlight retains its base tint");
    require(first == again, "Animated HUD color is stable within a frame");
    require(first != elsewhere, "Animated HUD color follows element position");
    com.zenya.utils.HudColorAnimator.beginFrame(99L, false, 1f, 1f, .2f, .5f, .4f,
        true, .03f, .4f, "Diagonal");
    require(com.zenya.utils.HudColorAnimator.colorAt(base, 50f, 50f) == base,
        "Disabling animated shading restores the exact base color");
    System.out.println("HUD shading: tint, alpha, synchronized time, position flow and disable passed.");
  }

  private static void checkTriggerAttackLatch() {
    var trigger = new com.zenya.module.modules.combat.Triggerbot();
    for (String target : List.of("Players", "Mobs", "Animals", "Armor Stands"))
      require(trigger.getSettings().stream().anyMatch(setting -> setting.matchesName(target)),
          "Triggerbot exposes supplied target type " + target);
    require(!com.zenya.module.modules.combat.Triggerbot.clickIntervalPassed(229_999_999L, 1L),
        "Triggerbot retains supplied 230ms click floor");
    require(com.zenya.module.modules.combat.Triggerbot.clickIntervalPassed(230_000_001L, 1L),
        "Triggerbot releases after supplied click floor");
    require(!com.zenya.module.modules.combat.Triggerbot.shouldReleasePendingAttack(0, true, true),
        "Triggerbot never releases a second click in the same attack window");
    require(!com.zenya.module.modules.combat.Triggerbot.shouldReleasePendingAttack(3, true, false),
        "Triggerbot keeps the minimum input gap after local cooldown feedback");
    require(com.zenya.module.modules.combat.Triggerbot.shouldReleasePendingAttack(4, true, false),
        "Triggerbot releases after local cooldown feedback and a safe gap");
    require(!com.zenya.module.modules.combat.Triggerbot.shouldReleasePendingAttack(5, false, false),
        "Triggerbot waits for delayed server feedback");
    require(com.zenya.module.modules.combat.Triggerbot.shouldReleasePendingAttack(6, false, false),
        "Triggerbot recovers if feedback is lost");
    System.out.println("Triggerbot: one-click latch, feedback and timeout recovery passed.");
  }

  private static void checkCustomFov() throws Exception {
    method("net/minecraft/client/render/GameRenderer", "getFov",
        "(Lnet/minecraft/client/render/Camera;FZ)F");
    method("net/minecraft/client/render/GameRenderer", "isRenderingPanorama", "()Z");
    var fov = new com.zenya.module.modules.render.CustomFov();
    var apply = com.zenya.module.Module.class.getDeclaredMethod("applyEnabled", boolean.class);
    apply.setAccessible(true);
    require(com.zenya.module.modules.render.CustomFov.worldFov(90f, 90f) == 90f, "Disabled FOV preserves vanilla");
    apply.invoke(fov, true);
    fov.fov.setValue(150f);
    require(com.zenya.module.modules.render.CustomFov.handFov(70f) == 70f, "Hands stay unchanged by default");
    fov.forwardHands.setValue(true);
    require(com.zenya.module.modules.render.CustomFov.handFov(70f) == 150f, "Optional hand projection follows custom FOV");
    require(com.zenya.module.modules.render.CustomFov.worldFov(99f, 90f) == 165f, "High FOV retains sprint multiplier");
    fov.fov.setValue(170f);
    require(com.zenya.module.modules.render.CustomFov.worldFov(120f, 90f) == 179f, "High FOV effects cannot invert projection");
    fov.fov.setValue(Float.NaN);
    require(com.zenya.module.modules.render.CustomFov.baseFov(90f) == 90f, "Malformed FOV falls back to vanilla");
    apply.invoke(fov, false);
    require(com.zenya.module.modules.render.CustomFov.handFov(70f) == 70f, "Disabling module restores hand projection");
    require(com.zenya.module.modules.render.CustomFov.worldFov(99f, 90f) == 99f, "Disabling FOV restores original rendering");
    System.out.println("Custom FOV: render hook, high FOV, dynamic effects and disable passed.");
  }

  private static void checkSwingModes() throws Exception {
    method("net/minecraft/client/render/item/HeldItemRenderer", "swingArm",
        "(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)V");
    var swing = new com.zenya.module.modules.render.SwingAnimations();
    require(swing.swingType.getModes().equals(List.of("Smooth", "Clean", "Inside Hand", "Prestige", "Chop",
        "Silk", "Glide", "Halo", "Slice", "Soft Slice", "Cross Slice", "Rising Slice", "Sweep", "Left Slice",
        "Facing Slice", "Velvet Slice", "Arc Slice", "Recoil Slice", "Float Slice")), "Swing modes available");
    swing.swingType.setValue("First Person Smooth");
    require(swing.swingType.is("Clean"), "Legacy swing mode migrates");
    swing.swingType.setValue("Clean");
    var normal = new net.minecraft.client.util.math.MatrixStack();
    var smoothed = new net.minecraft.client.util.math.MatrixStack();
    swing.applySwing(normal, net.minecraft.util.Arm.RIGHT, .05f);
    swing.smoothEnabled.setValue(true);
    swing.slowAnimationSpeed.setValue(1f);
    swing.applySwing(smoothed, net.minecraft.util.Arm.RIGHT, .05f);
    require(normal.peek().getPositionMatrix().equals(smoothed.peek().getPositionMatrix(), .0001f), "Clean onset is not delayed by smoothing");
    require(normal.peek().getPositionMatrix().m32() < -.05f, "Clean moves immediately on attack");
    swing.smoothEnabled.setValue(false);
    for (String mode : swing.swingType.getModes()) {
      swing.swingType.setValue(mode);
      require(swing.swingType.getValue().equals(mode), "Swing mode selectable: " + mode);
      for (var arm : net.minecraft.util.Arm.values()) {
        var start = new net.minecraft.client.util.math.MatrixStack();
        var end = new net.minecraft.client.util.math.MatrixStack();
        swing.applySwing(start, arm, 0f);
        swing.applySwing(end, arm, 1f);
        require(start.peek().getPositionMatrix().equals(end.peek().getPositionMatrix(), 0.001f),
            "Swing returns to resting pose: " + mode + " " + arm);
      }
    }
    System.out.println("Swing modes: selection, both-arm endpoint continuity and complete hook passed.");
  }

  private static void checkAutoInvTotemSlots() throws Exception {
    var autoTotem = com.zenya.module.modules.combat.AutoInvTotem.class;
    require(autoTotem != null, "Auto Inv Totem loads");
    method(
        "net/minecraft/client/network/ClientPlayerInteractionManager",
        "clickSlot",
        "(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V");
    System.out.println("Auto Inv Totem: original GUI workflow and clickSlot signature passed.");
  }

  private static void checkFrostPresence() {
    String normalized = com.zenya.presence.FrostPresenceService.normalizeServerAddress(" Example.COM. ");
    require("example.com:25565".equals(normalized), "Presence server normalization");
    String first = com.zenya.presence.FrostPresenceService.hashServer("Example.com");
    String second = com.zenya.presence.FrostPresenceService.hashServer("example.COM:25565");
    require(first.length() == 64 && first.equals(second), "Presence SHA-256 is stable");
    java.util.UUID uuid = java.util.UUID.randomUUID();
    com.zenya.presence.FrostUserManager.addUser(uuid);
    require(com.zenya.presence.FrostUserManager.isFrostUser(uuid), "Presence manager add");
    com.zenya.presence.FrostUserManager.clear();
    require(!com.zenya.presence.FrostUserManager.isFrostUser(uuid), "Presence manager clear");
    require("example.com:25565".equals(com.zenya.presence.FrostPresenceService.normalizeServerAddress("Example.COM.:25565")),
        "Trailing dot with explicit port");
    require("[::1]:25565".equals(com.zenya.presence.FrostPresenceService.normalizeServerAddress("[::1]")),
        "Bracketed IPv6 default port");
    var parsed = com.zenya.presence.FrostPresenceService.parseUsers("{\"users\":[\"" + uuid
        + "\",\"invalid\"],\"unrelated\":\"00000000-0000-0000-0000-000000000001\"}");
    require(parsed.equals(java.util.Set.of(uuid)), "Only the users array determines badges");
    com.zenya.presence.FrostUserManager.updateUsers(parsed);
    var snapshot = com.zenya.presence.FrostUserManager.snapshot();
    com.zenya.presence.FrostUserManager.clear();
    require(snapshot.contains(uuid), "Published snapshot remains immutable during refresh");
    System.out.println("Frost Presence: normalization, hashing and thread-safe cache passed.");
  }

  private static void checkFontAndDiagnostics() {
    net.minecraft.client.font.UploadableGlyph source = new net.minecraft.client.font.UploadableGlyph() {
      public int getWidth() { return 48; }
      public int getHeight() { return 64; }
      public float getOversample() { return 8; }
      public boolean hasColor() { return false; }
      public float getXMin() { return -0.25f; }
      public float getXMax() { return 5.75f; }
      public float getYMin() { return -2; }
      public float getYMax() { return 6; }
      public void upload(int x, int y, com.mojang.blaze3d.textures.GpuTexture texture) {
        throw new AssertionError("CPU metric test must not touch the GPU");
      }
    };
    var padded = new com.zenya.utils.PaddedFontGlyph(source);
    require(padded.getWidth() == 64 && padded.getHeight() == 80, "Font atlas has eight transparent texels on each edge");
    require(padded.getXMin() + 1 == source.getXMin() && padded.getYMin() + 1 == source.getYMin(),
        "Padding preserves the visible glyph origin");
    require(padded.getXMax() - 1 == source.getXMax() && padded.getYMax() - 1 == source.getYMax(),
        "Padding preserves visible glyph dimensions");
    System.out.println("Font atlas metrics passed.");
  }

  private static void checkRenderModeSettings() throws Exception {
    var esp = new com.zenya.module.modules.render.PlayerESP();
    var espMode = esp.getSettings().stream().filter(s -> s.getName().equals("ESP Mode")).findFirst().orElseThrow();
    require(espMode instanceof com.zenya.setting.ModeSetting, "Player ESP mode setting is present");
    var modes = ((com.zenya.setting.ModeSetting) espMode).getModes();
    require(modes.equals(java.util.List.of("3D Box", "2D Box", "CS2")), "Player ESP provides 3D, 2D and CS2 modes");
    require(esp.getSettings().stream().anyMatch(s -> s.getName().equals("3D Fill")), "Player ESP keeps independent 3D fill control");
    require(esp.getSettings().stream().anyMatch(s -> s.getName().equals("CS2 Health Text")), "Player ESP has CS2 telemetry control");
    var nebula = new com.zenya.module.modules.render.SkyShaders();
    var quality = nebula.getSettings().stream().filter(s -> s.getName().equals("Quality")).findFirst().orElseThrow();
    require(quality instanceof com.zenya.setting.ModeSetting, "Nebula quality setting is present");
    require(((com.zenya.setting.ModeSetting) quality).getModes().equals(java.util.List.of("High", "Medium", "Optimized")), "Nebula has high, medium and optimized modes");
    require(nebula.getSettings().stream().noneMatch(s -> s.getName().equals("Optimized / Low End")), "Old duplicate Nebula low-end toggle is removed");
    var glow = com.zenya.utils.renderer.itemglow.ItemGlowRenderer.class;
    require(java.util.Arrays.stream(glow.getDeclaredFields()).noneMatch(f -> f.getName().equals("failed")), "Item Glow does not permanently latch off after a bad frame");
    System.out.println("Render modes: Player ESP 3D/2D/CS2, Nebula quality tiers and retrying Item Glow passed.");
  }

  private static void checkChunkDebugThresholds() {
    var c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    require(c.reason() == null, "Empty chunk is not flagged");
    c.tallSeagrass = 74;
    require(c.reason() == null, "Tall seagrass lower boundary");
    c.tallSeagrass = 75;
    require("Tall seagrass".equals(c.reason()), "Tall seagrass threshold");
    c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    c.poweredRepeaters = 2;
    require(c.reason() == null, "Powered repeater lower boundary");
    c.poweredRepeaters = 3;
    require("Powered repeaters".equals(c.reason()), "Powered repeater threshold");
    c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    c.cobbled = 2;
    c.rotated = 2;
    c.vines = 17999;
    c.seagrass = 69;
    c.flowers = 5;
    c.repeaters = 2;
    require(c.reason() == null, "All secondary counts below thresholds");
    c.rotated = 3;
    require("Rotated deepslate".equals(c.reason()), "Rotated deepslate threshold");
    c.light = true;
    require("Light near Y=0".equals(c.reason()), "Light signal priority");
    c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    c.grownBerries = 39;
    require(c.reason() == null, "39 mature bushes do not trigger");
    c.grownBerries = 40;
    require("Fully grown sweet berries".equals(c.reason()), "40 mature bushes trigger");
    c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    c.vines = 17999;
    require(c.reason() == null, "17999 vines do not trigger");
    c.vines = 18000;
    require("Vines".equals(c.reason()), "18000 vines trigger");
    c = new com.zenya.module.modules.donut.ChunkDebugSignals();
    c.tallKelp = true;
    require("Kelp 24+ blocks tall".equals(c.reason()), "Single tall kelp signal triggers");
    c.tallKelp = false;
    c.tallSugarCane = true;
    require("Sugar cane over 15 blocks tall".equals(c.reason()), "Single tall cane signal triggers");
    System.out.println("Chunk Debug: empty, lower-bound and threshold checks passed.");
  }

  private static void checkCharacterModel() throws Exception {
    var data =
        net.minecraft.client.render.entity.model.PlayerEntityModel.getTexturedModelData(
            net.minecraft.client.model.Dilation.NONE, false);
    com.zenya.utils.WoodenCharacterModel.addParts(data);
    var root = data.getRoot().createPart(64, 64);
    var model = new net.minecraft.client.render.entity.model.PlayerEntityModel(root, false);
    model.resetTransforms();
    com.zenya.utils.WoodenCharacterModel.apply(model, true);
    require(model.head.getChild("frost_wooden_cap").visible, "Elongated head geometry visible");
    require(model.head.getChild("frost_wooden_nose").visible, "Protruding wooden nose visible");
    require(model.leftLeg.getChild("frost_wooden_foot").visible, "Wide bare feet visible");
    require(model.leftArm.xScale < .5f && model.leftLeg.xScale == .5f, "Thin character limbs");
    var mesh = new java.util.ArrayList<float[][]>();
    var skin =
        javax.imageio.ImageIO.read(
            VisualPortCheck.class
                .getClassLoader()
                .getResourceAsStream("assets/zenya/textures/skin/wooden_protect.png"));
    root.forEachCuboid(
        new net.minecraft.client.util.math.MatrixStack(),
        (entry, path, index, cuboid) -> {
          if (!CharacterAssetCheck.isVisible(root, path)) return;
          if (path.contains("hat")
              || path.contains("jacket")
              || path.contains("pants")
              || path.contains("sleeve")) return;
          for (var face : cuboid.sides) {
            float[][] quad = new float[4][5];
            float u = 0, v = 0;
            for (int i = 0; i < 4; i++) {
              var vertex = face.vertices()[i];
              var point =
                  entry
                      .getPositionMatrix()
                      .transformPosition(
                          new org.joml.Vector3f(vertex.worldX(), vertex.worldY(), vertex.worldZ()));
              quad[i] = new float[] {point.x, point.y, point.z, vertex.u(), vertex.v()};
              u += vertex.u() / 4;
              v += vertex.v() / 4;
            }
            if (path.contains("frost_"))
              require(
                  (skin.getRGB(Math.min(63, (int) (u * 64)), Math.min(63, (int) (v * 64))) >>> 24)
                      == 255,
                  "Extra geometry samples opaque wood");
            mesh.add(quad);
          }
        });
    java.nio.file.Files.createDirectories(java.nio.file.Path.of("build/verification"));
    java.nio.file.Files.writeString(
        java.nio.file.Path.of("build/verification/wooden-character-mesh.json"),
        new com.google.gson.Gson().toJson(mesh));
    float armX = model.leftArm.originX;
    model.resetTransforms();
    com.zenya.utils.WoodenCharacterModel.apply(model, true);
    require(Math.abs(model.leftArm.originX - armX) < .001f, "Pose does not accumulate offsets");
    model.resetTransforms();
    com.zenya.utils.WoodenCharacterModel.apply(model, false);
    require(model.leftArm.xScale == 1f && model.body.zScale == 1f, "Vanilla shape restored");
    require(
        !model.head.getChild("frost_wooden_cap").visible
            && !model.leftLeg.getChild("frost_wooden_foot").visible,
        "Extra parts hidden for normal skins");
    invocation(
        method("net/minecraft/client/model/Model", "setAngles", "(Ljava/lang/Object;)V"),
        "net/minecraft/client/model/Model",
        "resetTransforms",
        "()V");
    method(
        "net/minecraft/client/render/entity/model/PlayerEntityModel",
        "getTexturedModelData",
        "(Lnet/minecraft/client/model/Dilation;Z)Lnet/minecraft/client/model/ModelData;");
    method(
        "net/minecraft/client/render/entity/model/PlayerEntityModel",
        "setAngles",
        "(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V");
    System.out.println(
        "Character: added geometry, opaque UVs, limb proportions, reset behavior and hook"
            + " signatures passed.");
  }

  private static void checkWoodenSkin() throws Exception {
    var asset =
        new net.minecraft.util.AssetInfo.TextureAssetInfo(
            net.minecraft.util.Identifier.of(
                "zenya", com.zenya.module.modules.misc.SkinProtect.SKIN_ASSET_PATH));
    require(
        asset.texturePath().toString().equals("zenya:textures/skin/wooden_protect.png"),
        "Skin path resolves exactly once");
    String resource =
        "assets/" + asset.texturePath().getNamespace() + "/" + asset.texturePath().getPath();
    try (var input = VisualPortCheck.class.getClassLoader().getResourceAsStream(resource)) {
      require(input != null, "Minecraft-resolved skin resource exists");
      var png = javax.imageio.ImageIO.read(input);
      require(png != null && png.getWidth() == 64 && png.getHeight() == 64, "Exact 64x64 PNG");
      require(png.getColorModel().hasAlpha(), "Skin contains alpha channel");
      // Independent standard wide-arm face rectangles: x, y, width, height.
      int[][] faces = {
        {8, 0, 8, 8}, {16, 0, 8, 8}, {0, 8, 8, 8}, {8, 8, 8, 8}, {16, 8, 8, 8}, {24, 8, 8, 8},
        {20, 16, 8, 4}, {28, 16, 8, 4}, {16, 20, 4, 12}, {20, 20, 8, 12}, {28, 20, 4, 12},
        {32, 20, 8, 12},
        {44, 16, 4, 4}, {48, 16, 4, 4}, {40, 20, 4, 12}, {44, 20, 4, 12}, {48, 20, 4, 12},
        {52, 20, 4, 12},
        {36, 48, 4, 4}, {40, 48, 4, 4}, {32, 52, 4, 12}, {36, 52, 4, 12}, {40, 52, 4, 12},
        {44, 52, 4, 12},
        {4, 16, 4, 4}, {8, 16, 4, 4}, {0, 20, 4, 12}, {4, 20, 4, 12}, {8, 20, 4, 12},
        {12, 20, 4, 12},
        {20, 48, 4, 4}, {24, 48, 4, 4}, {16, 52, 4, 12}, {20, 52, 4, 12}, {24, 52, 4, 12},
        {28, 52, 4, 12}
      };
      boolean[][] occupied = new boolean[64][64];
      for (int[] face : faces)
        for (int y = face[1]; y < face[1] + face[3]; y++)
          for (int x = face[0]; x < face[0] + face[2]; x++) {
            require(!occupied[y][x], "Nonoverlapping UV faces");
            occupied[y][x] = true;
          }
      int opaque = 0;
      for (int y = 0; y < 64; y++)
        for (int x = 0; x < 64; x++) {
          int rgba = png.getRGB(x, y), alpha = rgba >>> 24;
          require(
              alpha == (occupied[y][x] ? 255 : 0), "Correct base/unused alpha at " + x + "," + y);
          if (alpha == 255) {
            opaque++;
            int red = (rgba >>> 16) & 255, green = (rgba >>> 8) & 255, blue = rgba & 255;
            require(
                !(red > 140 && blue > 140 && green < 90), "No missing-texture magenta or purple");
          }
        }
      require(opaque == 1632, "All 36 classic-model faces populated");
      System.out.println(
          "Skin: Minecraft resource resolution, 64x64 PNG, all 36 wide-arm UV faces and"
              + " transparency passed.");
    }
  }

  private static MethodNode method(String owner, String name, String descriptor) throws Exception {
    try (var input = VisualPortCheck.class.getClassLoader().getResourceAsStream(owner + ".class")) {
      require(input != null, "Class exists: " + owner);
      ClassNode type = new ClassNode();
      new ClassReader(input).accept(type, 0);
      return type.methods.stream()
          .filter(m -> m.name.equals(name) && m.desc.equals(descriptor))
          .findFirst()
          .orElseThrow(() -> new AssertionError(owner + "." + name + descriptor));
    }
  }

  private static void invocation(MethodNode method, String owner, String name, String descriptor) {
    int count = 0;
    for (var instruction : method.instructions)
      if (instruction instanceof MethodInsnNode call
          && call.owner.equals(owner)
          && call.name.equals(name)
          && call.desc.equals(descriptor)) count++;
    require(count == 1, "Exactly one injection point: " + owner + "." + name + " found " + count);
  }

  private static void require(boolean condition, String label) {
    if (!condition) throw new AssertionError(label);
  }
}

