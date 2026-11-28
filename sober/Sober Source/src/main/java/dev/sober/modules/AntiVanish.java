package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.chat.ModuleChat;
import dev.sober.event.EventHandler;
import dev.sober.event.impl.PacketReceiveNettyEvent;
import dev.sober.event.impl.PacketSendEvent;
import dev.sober.event.impl.TickEvent;
import dev.sober.gui.VanishAlert;
import dev.sober.module.BusModule;
import dev.sober.module.ModuleCategory;
import dev.sober.util.CompletionChannel;
import dev.sober.util.DonutStaff;
import dev.sober.util.NameFilter;
import dev.sober.util.ShardTracker;
import dev.sober.util.antivanish.AntiVanishHeuristics;
import dev.sober.util.antivanish.AntiVanishText;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Action;
import net.minecraft.registry.Registries;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public final class AntiVanish extends BusModule {
   private static final MinecraftClient MC = MinecraftClient.getInstance();
   private static final String PROBE_COMMAND = "msg";
   private static final int PROBE_CYCLE_TICKS = 100;
   private static final int PROBE_GAP_TICKS = 10;
   private static final long PROBE_TIMEOUT_MS = 5000L;
   private static final double SENSOR_RANGE = 64.0;
   private static final long SIGNAL_WINDOW_MS = 15000L;
   private static final long DETECTION_TTL_MS = 20000L;
   private static final long CRITICAL_COOLDOWN_MS = 12000L;
   private static final long ANNOUNCE_COOLDOWN_MS = 1500L;
   private static final long ANNOUNCE_WINDOW_MS = 4000L;
   private static final int MAX_ANNOUNCE_PER_WINDOW = 6;
   private static final int MAX_OBSERVATIONS_PER_TICK = 512;
   private static final int CRITICAL_SCORE = 35;
   private static final long SELF_PLACE_TTL_MS = 6000L;
   private static final long CONTAINER_SELF_GRACE_MS = 2500L;
   private static final long SPELL_SETTLE_MS = 1000L;
   private static final long RECENT_MESSAGE_TTL_MS = 8000L;
   private static final long TRUSTED_LISTED_MS = 1500L;
   private final ConcurrentLinkedQueue<AntiVanish.Observation> observations = new ConcurrentLinkedQueue<>();
   private final Map<UUID, AntiVanish.KnownPlayer> knownPlayers = new HashMap<>();
   private final Map<String, AntiVanish.Detection> detections = new LinkedHashMap<>();
   private final Map<String, Long> signalCooldowns = new HashMap<>();
   private final Map<String, Long> announceCooldowns = new HashMap<>();
   private final Deque<Long> announceTimes = new ArrayDeque<>();
   private final Map<Long, Long> selfPlacedBlocks = new ConcurrentHashMap<>();
   private final Map<UUID, Long> confirmedDepartures = new HashMap<>();
   private final Map<Long, Long> automatedMechanisms = new HashMap<>();
   private final Map<String, Deque<Long>> weakParticleBursts = new HashMap<>();
   private final Deque<AntiVanish.Signal> signals = new ArrayDeque<>();
   private final Deque<AntiVanish.ExplosionEvent> recentExplosions = new ArrayDeque<>();
   private final Deque<AntiVanish.PendingVanish> pendingVanishes = new ArrayDeque<>();
   private final Map<String, AntiVanish.HiddenSpell> hiddenSpells = new LinkedHashMap<>();
   private final Deque<AntiVanish.RecentMessage> recentMessages = new ArrayDeque<>();
   private boolean serverSendsLeaveMessages;
   private final ArrayDeque<String> probeQueue = new ArrayDeque<>();
   private final Map<Integer, AntiVanish.Probe> probesInFlight = new HashMap<>();
   private final List<String> probeHits = new ArrayList<>();
   private int lastProbeTick;
   private final Map<UUID, Long> listedSinceMs = new HashMap<>();
   private final ShardTracker shard = new ShardTracker();
   private int tickCounter;
   private volatile long lastLocalActionMs;
   private long lastContainerActivityMs;
   private long lastCriticalMs;
   private long criticalUntilMs;
   private String criticalWatcher = "";
   private final Set<UUID> pendingChimes = new HashSet<>();
   private UUID ghostId;
   private String ghostName;

   public AntiVanish() {
      super("anti-vanish", "Anti Vanish", "Detects vanished players.", ModuleCategory.DONUT);
      this.usesNotifications();
   }

   @Override
   public void onEnable() {
      this.resetRuntime();
      if (MC.player != null && MC.world != null) {
         this.trackListedPlayers();
      }
   }

   @Override
   public void onDisable() {
      this.resetRuntime();
   }

   @EventHandler
   public void onTick(TickEvent event) {
      if (MC.player != null && MC.world != null && MC.getNetworkHandler() != null) {
         if (this.shard.moved(MC)) {
            this.resetRuntime();
         }

         this.playPendingChime();
         this.tickCounter++;
         if (MC.player.currentScreenHandler != MC.player.playerScreenHandler) {
            this.lastContainerActivityMs = System.currentTimeMillis();
         }

         this.drainObservations();
         this.processPendingVanishes();
         this.stepStaffProbes();
         if (this.tickCounter % 10 == 0) {
            this.trackListedPlayers();
            this.reviewSpells();
         }

         if (this.tickCounter % 5 == 0) {
            this.scanInvisiblePlayers();
         }

         this.pruneState();
      } else {
         this.resetRuntime();
      }
   }

   @EventHandler
   public void onPacketSend(PacketSendEvent event) {
      this.handleOutbound(event.packet);
   }

   private void handleOutbound(Packet<?> packet) {
      if (packet != null) {
         if (packet instanceof PlayerInteractBlockC2SPacket useOn) {
            this.lastLocalActionMs = System.currentTimeMillis();
            if (useOn.getBlockHitResult() != null && useOn.getBlockHitResult().getBlockPos() != null) {
               long until = System.currentTimeMillis() + 6000L;
               BlockPos hit = useOn.getBlockHitResult().getBlockPos();
               BlockPos adjacent = hit.offset(useOn.getBlockHitResult().getSide());
               this.selfPlacedBlocks.put(hit.asLong(), until);
               this.selfPlacedBlocks.put(adjacent.asLong(), until);
               String itemPath = "";
               if (MC.player != null && useOn.getHand() != null) {
                  Identifier itemId = Registries.ITEM.getId(MC.player.getStackInHand(useOn.getHand()).getItem());
                  itemPath = AntiVanishHeuristics.path(itemId == null ? "" : itemId.toString());
               }

               markSelfMultiBlockFootprint(hit, itemPath, this.selfPlacedBlocks, until);
               markSelfMultiBlockFootprint(adjacent, itemPath, this.selfPlacedBlocks, until);
            }
         } else {
            if (packet instanceof PlayerActionC2SPacket
               || packet instanceof PlayerInteractItemC2SPacket
               || packet instanceof PlayerInteractEntityC2SPacket
               || packet instanceof HandSwingC2SPacket) {
               this.lastLocalActionMs = System.currentTimeMillis();
            }
         }
      }
   }

   static void markSelfMultiBlockFootprint(BlockPos pos, String path, Map<Long, Long> targets, long until) {
      if (pos != null && targets != null) {
         targets.put(pos.asLong(), until);
         String id = path == null ? "" : path;
         boolean vertical = id.endsWith("_door") && !id.endsWith("trapdoor")
            || id.contains("sunflower")
            || id.contains("lilac")
            || id.contains("rose_bush")
            || id.contains("peony")
            || id.contains("tall_grass")
            || id.contains("large_fern")
            || id.contains("pitcher_plant");
         if (vertical) {
            targets.put(pos.up().asLong(), until);
            targets.put(pos.down().asLong(), until);
         }

         if (id.endsWith("_bed")) {
            targets.put(pos.add(1, 0, 0).asLong(), until);
            targets.put(pos.add(-1, 0, 0).asLong(), until);
            targets.put(pos.add(0, 0, 1).asLong(), until);
            targets.put(pos.add(0, 0, -1).asLong(), until);
         }
      }
   }

   @EventHandler
   public void onPacketReceiveNetty(PacketReceiveNettyEvent event) {
      if (this.handleInbound(event.packet)) {
         event.setCancelled(true);
      }
   }

   private boolean handleInbound(Packet<?> packet) {
      if (packet instanceof BundleS2CPacket bundle) {
         for (Packet<?> part : bundle.getPackets()) {
            this.handleInbound(part);
         }

         return false;
      } else {
         if (packet instanceof PlayerRemoveS2CPacket remove) {
            if (remove.profileIds().size() < 4) {
               for (UUID id : remove.profileIds()) {
                  this.observations.offer(AntiVanish.Observation.tabRemove(id));
               }
            }
         } else if (packet instanceof PlayerListS2CPacket info) {
            if (info.getActions().contains(Action.UPDATE_LISTED)) {
               int unlisted = 0;

               for (net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry entry : info.getEntries()) {
                  if (entry != null && !entry.listed()) {
                     unlisted++;
                  }
               }

               if (unlisted > 0 && unlisted < 4) {
                  for (net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry entry : info.getEntries()) {
                     if (entry != null && !entry.listed()) {
                        this.observations.offer(AntiVanish.Observation.tabHide(entry.profileId()));
                     }
                  }
               }
            }

            if (info.getActions().contains(Action.UPDATE_GAME_MODE)) {
               this.queueGamemodeUpdates(info);
            }
         } else if (packet instanceof GameMessageS2CPacket chat) {
            String text = chat.content() == null ? "" : chat.content().getString();
            if (!text.isBlank()) {
               this.observations.offer(AntiVanish.Observation.systemChat(text));
            }

            String departedName = departedPlayerName(chat.content());
            if (!departedName.isBlank()) {
               this.observations.offer(AntiVanish.Observation.playerLeft(departedName));
            }
         } else if (packet instanceof EntityTrackerUpdateS2CPacket metadata) {
            this.observations.offer(AntiVanish.Observation.entityMetadata(metadata.id()));
         } else if (packet instanceof ExplosionS2CPacket explosion) {
            this.observations.offer(AntiVanish.Observation.explosion(explosion.center(), explosion.radius()));
         } else if (packet instanceof PlaySoundFromEntityS2CPacket sound) {
            this.observations.offer(AntiVanish.Observation.entitySound(sound.getEntityId(), soundId(((SoundEvent)sound.getSound().value()).id())));
         } else if (packet instanceof ParticleS2CPacket particles) {
            Identifier id = Registries.PARTICLE_TYPE.getId(particles.getParameters().getType());
            this.observations
               .offer(
                  AntiVanish.Observation.position(
                     AntiVanish.ObservationType.PARTICLE, particles.getX(), particles.getY(), particles.getZ(), id == null ? "" : id.toString()
                  )
               );
         } else if (packet instanceof PlaySoundS2CPacket sound) {
            this.onSoundPacket(sound);
         }

         return false;
      }
   }

   private void onSoundPacket(PlaySoundS2CPacket packet) {
      if (packet != null && packet.getSound() != null && packet.getSound().value() != null) {
         String id = soundId(((SoundEvent)packet.getSound().value()).id());
         this.observations.offer(AntiVanish.Observation.position(AntiVanish.ObservationType.POSITIONAL_SOUND, packet.getX(), packet.getY(), packet.getZ(), id));
      }
   }

   public static boolean shouldShowHud() {
      AntiVanish module = instance();
      return module != null && module.isEnabled() && module.hasHudContent();
   }

   private boolean hasHudContent() {
      long now = System.currentTimeMillis();
      if (now < this.criticalUntilMs) {
         return true;
      }

      for (AntiVanish.Detection detection : this.detections.values()) {
         if (detection.expiresAt > now && detectionWorthShowing(detection)) {
            return true;
         }
      }

      return false;
   }

   private static boolean detectionWorthShowing(AntiVanish.Detection detection) {
      if (detection == null) {
         return false;
      }

      String name = detection.name == null ? "" : detection.name.trim();
      return !name.isBlank() && !"Unknown".equalsIgnoreCase(name) && !"You".equalsIgnoreCase(name) && !"CRITICAL".equalsIgnoreCase(name);
   }

   public static String hudTag(AntiVanish.HudEntry entry) {
      if (entry == null) {
         return "WATCH";
      } else if ("CRITICAL".equalsIgnoreCase(entry.name())) {
         return "ALERT";
      } else {
         String lower = entry.reason() == null ? "" : entry.reason().toLowerCase(Locale.ROOT);
         if (lower.startsWith("vanish event")) {
            return "VANISH";
         } else if (lower.startsWith("invisible entity")) {
            return "INVIS";
         } else if (lower.startsWith("suspicious sound")) {
            return "SOUND";
         } else {
            return lower.startsWith("ghost particle") ? "PARTICLE" : "WATCH";
         }
      }
   }

   public static String hudValue(AntiVanish.HudEntry entry) {
      if (entry == null) {
         return "Staff";
      }

      if ("CRITICAL".equalsIgnoreCase(entry.name())) {
         return shortName(entry.reason());
      }

      String name = entry.name() == null ? "" : entry.name().trim();
      return !name.isBlank() && !"Unknown".equalsIgnoreCase(name) && !"You".equalsIgnoreCase(name) ? shortName(name) : "Staff";
   }

   private static String shortName(String name) {
      String shown = name == null ? "" : NameFilter.apply(name.trim());
      return shown.length() <= 16 ? shown : shown.substring(0, 16);
   }

   public static List<AntiVanish.HudEntry> hudEntries() {
      AntiVanish module = instance();
      return module != null && shouldShowHud() ? module.hudSnapshot() : List.of();
   }

   private static AntiVanish instance() {
      return SoberClient.MODULES.get(AntiVanish.class);
   }

   private void drainObservations() {
      AntiVanish.Observation observation;
      for (int i = 0; i < 512 && (observation = this.observations.poll()) != null; i++) {
         this.processObservation(observation);
      }

      while (this.observations.size() > 4096) {
         this.observations.poll();
      }
   }

   private void processObservation(AntiVanish.Observation observation) {
      switch (observation.type) {
         case TAB_REMOVE:
            this.handleTabRemoval(observation.profileId);
            break;
         case TAB_HIDE:
            this.handleTabHidden(observation.profileId);
            break;
         case PLAYER_LEFT:
            this.serverSendsLeaveMessages = true;
            this.confirmDeparture(observation.detail);
            break;
         case SYSTEM_CHAT:
            this.cacheRecentMessage(observation.detail);
            break;
         case ENTITY_METADATA:
            this.inspectInvisibleEntity(observation.entityId);
            break;
         case POSITIONAL_SOUND:
            this.inspectPositionalSound(observation);
            break;
         case ENTITY_SOUND:
            this.inspectEntitySound(observation);
            break;
         case PARTICLE:
            this.inspectParticle(observation);
            break;
         case EXPLOSION:
            this.rememberExplosion(observation);
            break;
         case GAMEMODE:
            this.announceGamemode(observation.profileId, observation.detail);
      }
   }

   private void trackListedPlayers() {
      if (MC.getNetworkHandler() != null) {
         long now = System.currentTimeMillis();

         for (PlayerListEntry info : MC.getNetworkHandler().getListedPlayerListEntries()) {
            if (info != null && info.getProfile() != null && info.getProfile().id() != null) {
               UUID uuid = info.getProfile().id();
               if (MC.player == null || !MC.player.getUuid().equals(uuid)) {
                  this.listedSinceMs.putIfAbsent(uuid, now);
                  String name = info.getProfile().name();
                  if (name != null && !this.knownPlayers.containsKey(uuid)) {
                     this.knownPlayers.put(uuid, new AntiVanish.KnownPlayer(uuid, name));
                  }

                  if (name != null && !this.hiddenSpells.isEmpty()) {
                     this.endSpell(name, false, 1000L);
                  }
               }
            }
         }

         if (this.listedSinceMs.size() > 1024 || this.knownPlayers.size() > 1024) {
            Set<UUID> connected = new HashSet<>();

            for (PlayerListEntry info : MC.getNetworkHandler().getPlayerList()) {
               if (info != null && info.getProfile() != null) {
                  connected.add(info.getProfile().id());
               }
            }

            this.listedSinceMs.keySet().retainAll(connected);
            this.knownPlayers.keySet().retainAll(connected);
         }
      }
   }

   private boolean trustedListed(UUID uuid) {
      Long since = uuid == null ? null : this.listedSinceMs.get(uuid);
      return since != null && System.currentTimeMillis() - since >= 1500L;
   }

   private boolean credibleSubject(UUID uuid, String name) {
      return uuid != null && AntiVanishText.isUsername(name) && DonutStaff.isStaffName(name) && this.trustedListed(uuid);
   }

   private void handleTabRemoval(UUID uuid) {
      if (uuid != null && !MC.player.getUuid().equals(uuid)) {
         String name = this.knownName(uuid);
         if (this.credibleSubject(uuid, name) && AntiVanishText.isPlausiblePlayerName(name)) {
            this.pendingVanishes.removeIf(pending -> pending.uuid.equals(uuid));
            this.pendingVanishes.addLast(new AntiVanish.PendingVanish(uuid, name, this.tickCounter + 20));
         }
      }
   }

   private void handleTabHidden(UUID uuid) {
      if (uuid != null && !MC.player.getUuid().equals(uuid)) {
         AntiVanish.KnownPlayer known = this.knownPlayers.get(uuid);
         String name = known != null && known.name != null ? known.name : this.knownName(uuid);
         if (this.credibleSubject(uuid, name) && AntiVanishText.isPlausiblePlayerName(name)) {
            if (!this.recentMessageNames(name)) {
               this.reportHidden(uuid, name, false, "Vanish Event: hidden from TAB", "hidden from TAB", 100);
            }
         }
      }
   }

   private String knownName(UUID uuid) {
      AntiVanish.KnownPlayer known = this.knownPlayers.get(uuid);
      if (known != null && known.name != null && !known.name.isBlank()) {
         return known.name;
      }

      PlayerListEntry info;
      return MC.getNetworkHandler() != null && (info = MC.getNetworkHandler().getPlayerListEntry(uuid)) != null && info.getProfile() != null
         ? info.getProfile().name()
         : null;
   }

   private UUID knownUuid(String name) {
      for (AntiVanish.KnownPlayer known : this.knownPlayers.values()) {
         if (known.name.equalsIgnoreCase(name)) {
            return known.uuid;
         }
      }

      return null;
   }

   private void confirmDeparture(String displayedName) {
      long now = System.currentTimeMillis();

      for (AntiVanish.KnownPlayer known : this.knownPlayers.values()) {
         if (AntiVanishText.containsPlayerName(displayedName, known.name)) {
            this.confirmedDepartures.put(known.uuid, now + 5000L);
            this.pendingVanishes.removeIf(pending -> pending.uuid.equals(known.uuid));
            this.hiddenSpells.remove(spellKey(known.name));
            AntiVanish.Detection detection = this.detections.get(known.uuid.toString());
            if (detection != null && tabDepartureReason(detection.reason)) {
               this.detections.remove(known.uuid.toString());
            }

            this.signals
               .removeIf(
                  signal -> signal.type == AntiVanish.SignalType.VANISH && signal.subject.equalsIgnoreCase(known.name) && tabDepartureReason(signal.reason)
               );
         }
      }
   }

   private void processPendingVanishes() {
      while (!this.pendingVanishes.isEmpty() && this.pendingVanishes.peekFirst().dueTick <= this.tickCounter) {
         AntiVanish.PendingVanish pending = this.pendingVanishes.removeFirst();
         if (MC.getNetworkHandler().getPlayerListEntry(pending.uuid) == null) {
            long now = System.currentTimeMillis();
            if (this.confirmedDepartures.getOrDefault(pending.uuid, 0L) <= now) {
               if (this.recentMessageNames(pending.name)) {
                  this.serverSendsLeaveMessages = true;
               } else {
                  PlayerEntity remaining = MC.world.getPlayerByUuid(pending.uuid);
                  if (remaining != null && !remaining.isRemoved()) {
                     this.reportHidden(pending.uuid, pending.name, false, "Vanish Event: entity remained", "off TAB, still nearby", 100);
                  } else {
                     String reason = "Vanish Event: silent TAB disappearance";
                     int score = silentTabRemovalScore(this.serverSendsLeaveMessages);
                     if (this.serverSendsLeaveMessages) {
                        this.reportHidden(pending.uuid, pending.name, false, reason, "left TAB silently", score);
                     } else {
                        AntiVanish.RegionProof proof = this.regionProof(pending.uuid);
                        if (proof != null) {
                           this.signals.addLast(new AntiVanish.Signal(AntiVanish.SignalType.VANISH, pending.name, proof, reason, score, now));
                           this.evaluateCritical();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static int silentTabRemovalScore(boolean serverSendsLeaveMessages) {
      return serverSendsLeaveMessages ? 100 : 30;
   }

   static boolean tabDepartureReason(String reason) {
      if (reason == null) {
         return false;
      }

      String lower = reason.toLowerCase(Locale.ROOT);
      return lower.startsWith("vanish event:") && (lower.contains("tab") || lower.contains("entity remained") || lower.contains("no leave packet"));
   }

   private void cacheRecentMessage(String text) {
      if (text != null && !text.isBlank()) {
         long now = System.currentTimeMillis();
         this.recentMessages.addLast(new AntiVanish.RecentMessage(text, now));

         while (!this.recentMessages.isEmpty() && (now - this.recentMessages.peekFirst().atMs > 8000L || this.recentMessages.size() > 64)) {
            this.recentMessages.removeFirst();
         }
      }
   }

   private boolean recentMessageNames(String name) {
      if (name != null && !name.isBlank()) {
         long now = System.currentTimeMillis();

         for (AntiVanish.RecentMessage message : this.recentMessages) {
            if (now - message.atMs <= 8000L && AntiVanishText.looksLikeLeaveMessage(message.text, name)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void stepStaffProbes() {
      long now = System.currentTimeMillis();
      Iterator<Entry<Integer, AntiVanish.Probe>> it = this.probesInFlight.entrySet().iterator();

      while (it.hasNext()) {
         Entry<Integer, AntiVanish.Probe> entry = it.next();
         List<String> names = CompletionChannel.INSTANCE.poll(entry.getKey());
         if (names != null || now - entry.getValue().atMs() >= 5000L) {
            CompletionChannel.INSTANCE.forget(entry.getKey());
            it.remove();
            if (names != null && suggests(names, entry.getValue().name())) {
               this.probeHits.add(entry.getValue().name());
            }
         }
      }

      boolean idle = this.probeQueue.isEmpty() && this.probesInFlight.isEmpty();
      if (idle && !this.probeHits.isEmpty()) {
         this.reportProbeHits();
      }

      if (idle && this.tickCounter % 100 == 0) {
         this.queueStaffProbes();
      }

      if (!this.probeQueue.isEmpty() && this.tickCounter - this.lastProbeTick >= 10) {
         String name = this.probeQueue.pollFirst();
         this.lastProbeTick = this.tickCounter;
         int key = CompletionChannel.INSTANCE.fire(this, "msg " + name, CompletionChannel.Form.SLASH);
         if (key >= 0) {
            this.probesInFlight.put(key, new AntiVanish.Probe(name, now));
         }
      }
   }

   private void queueStaffProbes() {
      if (MC.getNetworkHandler() != null && MC.player != null) {
         Set<String> tabNames = this.tabNames();
         String self = MC.player.getName().getString();

         for (String name : DonutStaff.DONUT_STAFF) {
            if (!name.equalsIgnoreCase(self) && !tabNames.contains(name.toLowerCase(Locale.ROOT))) {
               this.probeQueue.addLast(name);
            }
         }
      }
   }

   private static boolean suggests(List<String> names, String name) {
      String wanted = CompletionChannel.core(name);

      for (String suggestion : names) {
         if (CompletionChannel.core(suggestion).equals(wanted)) {
            return true;
         }
      }

      return false;
   }

   private void reportProbeHits() {
      List<String> hits = new ArrayList<>(this.probeHits);
      this.probeHits.clear();
      if (MC.getNetworkHandler() != null && MC.player != null) {
         Set<String> tabNames = this.tabNames();
         List<String> hidden = new ArrayList<>();

         for (String name : hits) {
            if (AntiVanishText.isPlausiblePlayerName(name) && !tabNames.contains(name.toLowerCase(Locale.ROOT)) && !this.recentMessageNames(name)) {
               hidden.add(name);
            }
         }

         if (!hidden.isEmpty() && hidden.size() <= 3) {
            for (String name : hidden) {
               this.reportHidden(this.knownUuid(name), name, false, "Vanish Event: hidden but targetable", "off TAB, still targetable", 90);
            }
         }
      }
   }

   private Set<String> tabNames() {
      Set<String> names = new HashSet<>();

      for (PlayerListEntry info : MC.getNetworkHandler().getPlayerList()) {
         if (info != null && info.getProfile() != null && info.getProfile().name() != null) {
            names.add(info.getProfile().name().toLowerCase(Locale.ROOT));
         }
      }

      return names;
   }

   private static String departedPlayerName(Text component) {
      if (component != null && component.getContent() instanceof TranslatableTextContent translated && "multiplayer.player.left".equals(translated.getKey())) {
         Object[] args = translated.getArgs();
         if (args.length != 0 && args[0] != null) {
            return args[0] instanceof Text name ? name.getString() : String.valueOf(args[0]);
         } else {
            return "";
         }
      } else {
         return "";
      }
   }

   private void reportHidden(UUID uuid, String name, boolean spectator, String reason, String detail, int score) {
      this.upsertDetection(detectionKey(uuid, name), name, reason, score, System.currentTimeMillis() + 20000L);
      AntiVanish.HiddenSpell spell = this.hiddenSpells.get(spellKey(name));
      if (spell == null || spell.spectator != spectator) {
         this.hiddenSpells.put(spellKey(name), new AntiVanish.HiddenSpell(uuid, name, spectator, detail, this.regionProof(uuid), this.tickCounter));
      }
   }

   private void reviewSpells() {
      Iterator<AntiVanish.HiddenSpell> it = this.hiddenSpells.values().iterator();

      while (it.hasNext()) {
         AntiVanish.HiddenSpell spell = it.next();
         if (spell.spectator && MC.getNetworkHandler().getPlayerListEntry(spell.uuid) == null) {
            it.remove();
         } else if (!spell.watched && spell.sinceTick < this.tickCounter) {
            AntiVanish.RegionProof proof = this.regionProof(spell.uuid);
            if (proof == null && !spell.told) {
               proof = spell.proof;
            }

            if (proof != null) {
               spell.told = true;
               spell.watched = true;
               this.watchingYou(spell.name, proof);
            } else if (!spell.told) {
               spell.told = true;
               this.news(spell.name, spell.how(), spell.detail);
            }
         }
      }
   }

   private boolean endSpell(String name, boolean spectator, long settleMs) {
      AntiVanish.HiddenSpell spell = this.hiddenSpells.get(spellKey(name));
      if (spell != null && spell.spectator == spectator && System.currentTimeMillis() - spell.sinceMs >= settleMs) {
         this.hiddenSpells.remove(spellKey(name));
         this.detections.remove(detectionKey(spell.uuid, spell.name));
         if (spell.told) {
            this.news(spell.name, ModuleChat.body().text("is ").good("visible again").build(), "");
         }

         return true;
      } else {
         return false;
      }
   }

   private AntiVanish.RegionProof regionProof(UUID uuid) {
      if (uuid == null) {
         return null;
      } else {
         PlayerEntity body = MC.world.getPlayerByUuid(uuid);
         if (body != null && body != MC.player) {
            return new AntiVanish.RegionProof(uuid, Math.round(body.distanceTo(MC.player)));
         } else {
            return DonutStaff.isInYourRegion(uuid) ? new AntiVanish.RegionProof(uuid, -1) : null;
         }
      }
   }

   private static String spellKey(String name) {
      return name.toLowerCase(Locale.ROOT);
   }

   private static String detectionKey(UUID uuid, String name) {
      return uuid != null ? uuid.toString() : name;
   }

   private void scanInvisiblePlayers() {
      double rangeSq = this.sensorRangeSq();

      for (PlayerEntity player : MC.world.getPlayers()) {
         if (player != null && player != MC.player && player.isInvisible() && !(player.squaredDistanceTo(MC.player) > rangeSq) && this.realPlayer(player)) {
            this.triggerSensor(AntiVanish.SignalType.INVISIBLE, player, "Invisible Entity: metadata flag", 35, 5000L);
         }
      }
   }

   private void inspectInvisibleEntity(int entityId) {
      if (MC.world.getEntityById(entityId) instanceof PlayerEntity player && player != MC.player && player.isInvisible()) {
         if (!(player.squaredDistanceTo(MC.player) > this.sensorRangeSq())) {
            if (this.realPlayer(player)) {
               this.triggerSensor(AntiVanish.SignalType.INVISIBLE, player, "Invisible Entity: metadata flag", 35, 5000L);
            }
         }
      }
   }

   private boolean realPlayer(PlayerEntity player) {
      return this.credibleSubject(player.getUuid(), profileName(player));
   }

   private static String profileName(PlayerEntity player) {
      return player.getGameProfile() == null ? player.getName().getString() : player.getGameProfile().name();
   }

   private void inspectPositionalSound(AntiVanish.Observation observation) {
      if (AntiVanishHeuristics.suspiciousSound(observation.detail)) {
         Vec3d source = observation.position();
         long now = System.currentTimeMillis();
         if (this.nearPlayer(source)
            && !this.hasVisibleCause(source)
            && !this.isExplosionRelated(source)
            && !this.isPoweredMechanism(source, observation.detail)
            && now - this.lastLocalActionMs >= 1000L
            && !this.recentlySelfPlaced(source)
            && !this.villagerToggledDoor(observation.detail, source)
            && (!this.selfContainerActive() || !isContainerSignal(observation.detail))) {
            this.triggerSensor(AntiVanish.SignalType.SOUND, this.locatedSubject(source), "Suspicious Sound: " + shortId(observation.detail), 14, 3000L);
         }
      }
   }

   private void inspectEntitySound(AntiVanish.Observation observation) {
      if (AntiVanishHeuristics.suspiciousSound(observation.detail)) {
         if (MC.world.getEntityById(observation.entityId) instanceof PlayerEntity player
            && player != MC.player
            && player.isInvisible()
            && player.squaredDistanceTo(MC.player) <= this.sensorRangeSq()
            && this.realPlayer(player)) {
            this.triggerSensor(AntiVanish.SignalType.SOUND, player, "Suspicious Sound: invisible source", 16, 3000L);
         }
      }
   }

   private void inspectParticle(AntiVanish.Observation observation) {
      if (AntiVanishHeuristics.suspiciousParticle(observation.detail)) {
         Vec3d source = observation.position();
         long now = System.currentTimeMillis();
         if (this.nearPlayer(source)
            && !this.hasVisibleCause(source)
            && !this.isExplosionRelated(source)
            && now - this.lastLocalActionMs >= 900L
            && !this.hasAmbientParticleSource(source, observation.detail)) {
            String particle = shortId(observation.detail);
            if (!particle.equals("block") && !particle.contains("smoke") || !this.nearSelf(source, 6.25)) {
               if (!particle.equals("block") && !particle.contains("smoke") || this.particleBurstReady(particle, now)) {
                  this.triggerSensor(AntiVanish.SignalType.PARTICLE, this.locatedSubject(source), "Ghost Particle: " + shortId(observation.detail), 16, 3000L);
               }
            }
         }
      }
   }

   private boolean villagerToggledDoor(String blockId, Vec3d source) {
      String path = AntiVanishHeuristics.path(blockId);
      boolean doorLike = path.contains("door") && !path.contains("trapdoor") || path.contains("fence_gate");
      if (doorLike && source != null && MC.world != null) {
         for (Entity entity : MC.world.getEntities()) {
            if (entity.getType() == EntityType.VILLAGER && entity.getEntityPos().squaredDistanceTo(source) <= 9.0) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean recentlySelfPlaced(Vec3d source) {
      if (source == null) {
         return false;
      }

      Long until = this.selfPlacedBlocks.get(BlockPos.ofFloored(source).asLong());
      return until != null && until > System.currentTimeMillis();
   }

   private void rememberExplosion(AntiVanish.Observation observation) {
      long now = System.currentTimeMillis();
      this.recentExplosions.addLast(new AntiVanish.ExplosionEvent(observation.position(), Math.max(2.0, parseDouble(observation.detail, 4.0) + 4.0), now));

      while (this.recentExplosions.size() > 8) {
         this.recentExplosions.removeFirst();
      }
   }

   private boolean particleBurstReady(String particle, long now) {
      Deque<Long> burst = this.weakParticleBursts.computeIfAbsent(particle, ignored -> new ArrayDeque<>());
      burst.addLast(now);

      while (!burst.isEmpty() && now - burst.peekFirst() > 2000L) {
         burst.removeFirst();
      }

      if (burst.size() < 2) {
         return false;
      }

      burst.clear();
      return true;
   }

   private void triggerSensor(AntiVanish.SignalType type, String where, String reason, int weight, long cooldownMs) {
      this.addSignal(type, where, null, reason, weight, cooldownMs);
   }

   private void triggerSensor(AntiVanish.SignalType type, PlayerEntity player, String reason, int weight, long cooldownMs) {
      this.addSignal(type, profileName(player), this.regionProof(player.getUuid()), reason, weight, cooldownMs);
   }

   private void addSignal(AntiVanish.SignalType type, String subject, AntiVanish.RegionProof proof, String reason, int weight, long cooldownMs) {
      long now = System.currentTimeMillis();
      String cooldownKey = type.name() + "|" + subject.toLowerCase(Locale.ROOT);
      long last = this.signalCooldowns.getOrDefault(cooldownKey, 0L);
      if (now - last >= cooldownMs) {
         this.signalCooldowns.put(cooldownKey, now);
         this.signals.addLast(new AntiVanish.Signal(type, subject, proof, reason, weight, now));
         this.upsertDetection("signal:" + cooldownKey, subject, reason, weight, now + 20000L);
         this.announceTrigger(cooldownKey, subject, proof != null, reason);
         this.evaluateCritical();
      }
   }

   private void evaluateCritical() {
      long now = System.currentTimeMillis();
      this.pruneSignals(now);
      EnumMap<AntiVanish.SignalType, Integer> strongest = new EnumMap<>(AntiVanish.SignalType.class);
      AntiVanish.Signal watcher = null;

      for (AntiVanish.Signal signal : this.signals) {
         strongest.merge(signal.type, signal.weight, Math::max);
         if (signal.proof != null) {
            watcher = signal;
         }
      }

      int score = strongest.values().stream().mapToInt(Integer::intValue).sum();
      if (watcher != null && strongest.size() >= 2 && score >= 35) {
         if (now - this.lastCriticalMs >= 12000L) {
            this.watchingYou(watcher.subject, watcher.proof);
         }
      }
   }

   private void watchingYou(String name, AntiVanish.RegionProof proof) {
      long now = System.currentTimeMillis();
      this.lastCriticalMs = now;
      this.criticalUntilMs = now + 7000L;
      this.criticalWatcher = name;
      this.pendingChimes.add(proof.id());
      this.ghostId = proof.id();
      this.ghostName = name;
   }

   private void playPendingChime() {
      if (!this.pendingChimes.isEmpty()) {
         boolean sirenCovers = this.pendingChimes.stream().allMatch(DonutStaff::alarmedRecently);
         this.pendingChimes.clear();
         if (!sirenCovers) {
            if (MC.getSoundManager() != null) {
               MC.getSoundManager().play(PositionedSoundInstance.master(SoundEvents.ENTITY_ELDER_GUARDIAN_CURSE, 1.0F, 1.0F));
            }

            VanishAlert.watching(this.ghostId, this.ghostName, 0);
         }
      }
   }

   private void news(String name, Text what, String detail) {
      ModuleChat.Body line = ModuleChat.body().name(NameFilter.apply(name)).text(" ").append(what);
      if (!detail.isEmpty()) {
         line.text(" (" + detail + ")");
      }

      ModuleChat.send(this, line);
   }

   private void queueGamemodeUpdates(PlayerListS2CPacket info) {
      if (!info.getActions().contains(Action.ADD_PLAYER)) {
         for (net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry entry : info.getEntries()) {
            if (entry != null && entry.gameMode() != null && entry.profileId() != null) {
               this.observations.offer(AntiVanish.Observation.gamemode(entry.profileId(), entry.gameMode().getId()));
            }
         }
      }
   }

   private void announceGamemode(UUID uuid, String gameMode) {
      if (uuid != null && (MC.player == null || !MC.player.getUuid().equals(uuid))) {
         AntiVanish.KnownPlayer known = this.knownPlayers.get(uuid);
         if (known != null && DonutStaff.isStaffName(known.name)) {
            if (GameMode.SPECTATOR.getId().equals(gameMode)) {
               if (this.credibleSubject(uuid, known.name)) {
                  this.reportHidden(uuid, known.name, true, "Vanish Event: switched to spectator", "", 100);
                  return;
               }
            } else if (this.endSpell(known.name, true, 0L)) {
               return;
            }

            ModuleChat.send(this, DonutStaff.switchedTo(ModuleChat.body().name(NameFilter.apply(known.name)).text(" "), gameMode));
         }
      }
   }

   private void announceTrigger(String eventKey, String subject, boolean named, String reason) {
      long now = System.currentTimeMillis();
      Long last = this.announceCooldowns.get(eventKey);
      if (last == null || now - last >= 1500L) {
         while (!this.announceTimes.isEmpty() && now - this.announceTimes.peekFirst() > 4000L) {
            this.announceTimes.removeFirst();
         }

         if (this.announceTimes.size() < 6) {
            this.announceCooldowns.put(eventKey, now);
            this.announceTimes.addLast(now);
            int colon = reason.indexOf(": ");
            ModuleChat.Body line = colon < 0
               ? ModuleChat.body().warn(reason)
               : ModuleChat.body().warn(reason.substring(0, colon)).text(reason.substring(colon));
            boolean located = subject != null && !subject.isBlank() && !"Unknown".equalsIgnoreCase(subject) && !"CRITICAL".equalsIgnoreCase(subject);
            if (located) {
               line.text(" (");
               if (named) {
                  line.name(NameFilter.apply(subject));
               } else {
                  line.value(subject);
               }

               line.text(")");
            }

            ModuleChat.send(this, line);
         }
      }
   }

   private void upsertDetection(String key, String name, String reason, int score, long expiresAt) {
      AntiVanish.Detection existing = this.detections.get(key);
      if (existing == null) {
         this.detections.put(key, new AntiVanish.Detection(name, reason, score, expiresAt));
      } else {
         existing.name = name;
         existing.expiresAt = Math.max(existing.expiresAt, expiresAt);
         if (score >= existing.score) {
            existing.reason = reason;
            existing.score = score;
         }
      }
   }

   private List<AntiVanish.HudEntry> hudSnapshot() {
      long now = System.currentTimeMillis();
      List<AntiVanish.HudEntry> out = new ArrayList<>();
      if (now < this.criticalUntilMs) {
         out.add(new AntiVanish.HudEntry("CRITICAL", this.criticalWatcher));
      }

      Set<String> seenRows = new HashSet<>();
      this.detections
         .values()
         .stream()
         .filter(detection -> detection.expiresAt > now)
         .filter(AntiVanish::detectionWorthShowing)
         .sorted(
            Comparator.<AntiVanish.Detection>comparingInt(detection -> detection.score)
               .reversed()
               .thenComparing(detection -> detection.name, String.CASE_INSENSITIVE_ORDER)
         )
         .map(detection -> new AntiVanish.HudEntry(detection.name, detection.reason))
         .filter(entry -> seenRows.add(hudTag(entry) + "\u0000" + hudValue(entry)))
         .limit(4L)
         .forEach(out::add);
      return List.copyOf(out);
   }

   private void pruneState() {
      long now = System.currentTimeMillis();
      this.detections.entrySet().removeIf(entry -> entry.getValue().expiresAt <= now);
      this.signalCooldowns.entrySet().removeIf(entry -> now - entry.getValue() > 60000L);
      this.announceCooldowns.entrySet().removeIf(entry -> now - entry.getValue() > 60000L);
      this.selfPlacedBlocks.entrySet().removeIf(entry -> entry.getValue() <= now);
      this.confirmedDepartures.entrySet().removeIf(entry -> entry.getValue() <= now);
      this.automatedMechanisms.entrySet().removeIf(entry -> entry.getValue() <= now);
      this.weakParticleBursts.values().removeIf(burst -> {
         while (!burst.isEmpty() && now - burst.peekFirst() > 2000L) {
            burst.removeFirst();
         }

         return burst.isEmpty();
      });

      while (!this.recentExplosions.isEmpty() && now - this.recentExplosions.peekFirst().timeMs > 3000L) {
         this.recentExplosions.removeFirst();
      }

      this.pruneSignals(now);
   }

   private void pruneSignals(long now) {
      while (!this.signals.isEmpty() && now - this.signals.peekFirst().timeMs > 15000L) {
         this.signals.removeFirst();
      }
   }

   private boolean nearPlayer(Vec3d source) {
      return source != null && source.squaredDistanceTo(MC.player.getEntityPos()) <= this.sensorRangeSq();
   }

   private boolean nearSelf(Vec3d source, double maxDistSq) {
      return source != null && MC.player != null && source.squaredDistanceTo(MC.player.getEntityPos()) < maxDistSq;
   }

   private boolean selfContainerActive() {
      return System.currentTimeMillis() - this.lastContainerActivityMs < 2500L;
   }

   private static boolean isContainerSignal(String id) {
      String path = AntiVanishHeuristics.path(id);
      return path.contains("chest") || path.contains("barrel") || path.contains("shulker");
   }

   private String locatedSubject(Vec3d source) {
      if (source != null && MC.player != null) {
         Vec3d me = MC.player.getEntityPos();
         double dx = source.x - me.x;
         double dy = source.y - me.y;
         double dz = source.z - me.z;
         long dist = Math.round(Math.sqrt(dx * dx + dy * dy + dz * dz));
         String dir = compass(dx, dz);
         return dir.isEmpty() ? dist + "m" : dist + "m " + dir;
      } else {
         return "nearby";
      }
   }

   private static String compass(double dx, double dz) {
      String ns = dz < -1.0 ? "N" : (dz > 1.0 ? "S" : "");
      String ew = dx > 1.0 ? "E" : (dx < -1.0 ? "W" : "");
      return ns + ew;
   }

   private boolean hasVisibleCause(Vec3d source) {
      if (source == null) {
         return true;
      }

      for (Entity entity : MC.world.getEntities()) {
         if (entity != MC.player) {
            boolean cause = entity instanceof PlayerEntity player
               ? !player.isInvisible() && entity.getEntityPos().squaredDistanceTo(source) <= 16.0
               : entity instanceof ProjectileEntity && entity.getEntityPos().squaredDistanceTo(source) <= 16.0;
            if (cause) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isExplosionRelated(Vec3d source) {
      if (source == null) {
         return false;
      }

      long now = System.currentTimeMillis();

      while (!this.recentExplosions.isEmpty() && now - this.recentExplosions.peekFirst().timeMs > 3000L) {
         this.recentExplosions.removeFirst();
      }

      for (AntiVanish.ExplosionEvent explosion : this.recentExplosions) {
         if (explosion.center.squaredDistanceTo(source) <= explosion.radius * explosion.radius) {
            return true;
         }
      }

      return false;
   }

   private boolean hasAmbientParticleSource(Vec3d source, String particleId) {
      if (source != null && shortId(particleId).contains("smoke")) {
         BlockPos center = BlockPos.ofFloored(source);

         for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
               for (int dz = -2; dz <= 2; dz++) {
                  BlockPos pos = center.add(dx, dy, dz);
                  Identifier id = Registries.BLOCK.getId(MC.world.getBlockState(pos).getBlock());
                  String path = shortId(id == null ? "" : id.toString());
                  if (path.contains("campfire")
                     || path.contains("furnace")
                     || path.contains("smoker")
                     || path.contains("torch")
                     || path.contains("fire")
                     || path.contains("candle")
                     || path.contains("respawn_anchor")) {
                     return true;
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean isPoweredMechanism(Vec3d source, String soundId) {
      String path = shortId(soundId);
      if (!path.contains("door") && !path.contains("trapdoor")) {
         return false;
      }

      BlockPos center = BlockPos.ofFloored(source);
      long now = System.currentTimeMillis();

      for (int dy = -1; dy <= 1; dy++) {
         BlockPos pos = center.add(0, dy, 0);
         BlockState state = MC.world.getBlockState(pos);
         long key = pos.asLong();
         boolean powered = state.contains(Properties.POWERED) && (Boolean)state.get(Properties.POWERED);
         if (powered || MC.world.isReceivingRedstonePower(pos)) {
            this.automatedMechanisms.put(key, now + 5000L);
            return true;
         }

         if (this.automatedMechanisms.getOrDefault(key, 0L) > now) {
            return true;
         }
      }

      return false;
   }

   private double sensorRangeSq() {
      return 4096.0;
   }

   private static double parseDouble(String value, double fallback) {
      try {
         return Double.parseDouble(value);
      } catch (Exception ignored) {
         return fallback;
      }
   }

   private static String soundId(Identifier id) {
      return id == null ? "" : id.toString();
   }

   private static String shortId(String id) {
      return AntiVanishHeuristics.path(id);
   }

   private void resetRuntime() {
      this.observations.clear();
      this.knownPlayers.clear();
      this.detections.clear();
      this.signalCooldowns.clear();
      this.announceCooldowns.clear();
      this.announceTimes.clear();
      this.selfPlacedBlocks.clear();
      this.confirmedDepartures.clear();
      this.automatedMechanisms.clear();
      this.weakParticleBursts.clear();
      this.signals.clear();
      this.recentExplosions.clear();
      this.pendingVanishes.clear();
      this.hiddenSpells.clear();
      this.shard.clear();
      this.tickCounter = 0;
      this.lastLocalActionMs = 0L;
      this.lastContainerActivityMs = 0L;
      this.lastCriticalMs = 0L;
      this.criticalUntilMs = 0L;
      this.criticalWatcher = "";
      this.pendingChimes.clear();
      this.ghostId = null;
      this.ghostName = null;
      this.recentMessages.clear();
      this.listedSinceMs.clear();
      this.serverSendsLeaveMessages = false;
      this.probeQueue.clear();
      this.probesInFlight.clear();
      this.probeHits.clear();
      this.lastProbeTick = 0;
      CompletionChannel.INSTANCE.clear(this);
   }

   private static final class Detection {
      String name;
      String reason;
      int score;
      long expiresAt;

      Detection(String name, String reason, int score, long expiresAt) {
         this.name = name;
         this.reason = reason;
         this.score = score;
         this.expiresAt = expiresAt;
      }
   }

   private record ExplosionEvent(Vec3d center, double radius, long timeMs) {
   }

   private static final class HiddenSpell {
      final UUID uuid;
      final String name;
      final boolean spectator;
      final String detail;
      final AntiVanish.RegionProof proof;
      final int sinceTick;
      final long sinceMs = System.currentTimeMillis();
      boolean told;
      boolean watched;

      HiddenSpell(UUID uuid, String name, boolean spectator, String detail, AntiVanish.RegionProof proof, int sinceTick) {
         this.uuid = uuid;
         this.name = name;
         this.spectator = spectator;
         this.detail = detail;
         this.proof = proof;
         this.sinceTick = sinceTick;
      }

      Text how() {
         return this.spectator ? DonutStaff.switchedTo(ModuleChat.body(), GameMode.SPECTATOR.getId()).build() : ModuleChat.body().danger("vanished").build();
      }
   }

   public record HudEntry(String name, String reason) {
   }

   private record KnownPlayer(UUID uuid, String name) {
   }

   private record Observation(AntiVanish.ObservationType type, UUID profileId, int entityId, double x, double y, double z, String detail) {
      static AntiVanish.Observation tabRemove(UUID id) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.TAB_REMOVE, id, -1, 0.0, 0.0, 0.0, "");
      }

      static AntiVanish.Observation tabHide(UUID id) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.TAB_HIDE, id, -1, 0.0, 0.0, 0.0, "");
      }

      static AntiVanish.Observation gamemode(UUID id, String mode) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.GAMEMODE, id, -1, 0.0, 0.0, 0.0, mode);
      }

      static AntiVanish.Observation playerLeft(String name) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.PLAYER_LEFT, null, -1, 0.0, 0.0, 0.0, name);
      }

      static AntiVanish.Observation systemChat(String text) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.SYSTEM_CHAT, null, -1, 0.0, 0.0, 0.0, text);
      }

      static AntiVanish.Observation entityMetadata(int id) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.ENTITY_METADATA, null, id, 0.0, 0.0, 0.0, "");
      }

      static AntiVanish.Observation explosion(Vec3d center, float radius) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.EXPLOSION, null, -1, center.x, center.y, center.z, Float.toString(radius));
      }

      static AntiVanish.Observation entitySound(int id, String sound) {
         return new AntiVanish.Observation(AntiVanish.ObservationType.ENTITY_SOUND, null, id, 0.0, 0.0, 0.0, sound);
      }

      static AntiVanish.Observation position(AntiVanish.ObservationType type, double x, double y, double z, String detail) {
         return new AntiVanish.Observation(type, null, -1, x, y, z, detail);
      }

      Vec3d position() {
         return new Vec3d(this.x, this.y, this.z);
      }
   }

   private enum ObservationType {
      TAB_REMOVE,
      TAB_HIDE,
      PLAYER_LEFT,
      SYSTEM_CHAT,
      ENTITY_METADATA,
      POSITIONAL_SOUND,
      ENTITY_SOUND,
      PARTICLE,
      EXPLOSION,
      GAMEMODE;
   }

   private record PendingVanish(UUID uuid, String name, int dueTick) {
   }

   private record Probe(String name, long atMs) {
   }

   private record RecentMessage(String text, long atMs) {
   }

   private record RegionProof(UUID id, int distance) {
   }

   private record Signal(AntiVanish.SignalType type, String subject, AntiVanish.RegionProof proof, String reason, int weight, long timeMs) {
   }

   private enum SignalType {
      VANISH,
      INVISIBLE,
      PARTICLE,
      SOUND;
   }
}
