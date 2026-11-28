package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import water.client.module.FeatureCategory;
import water.client.module.features.FriendsModule;

public final class AutoLogModule extends KeyActivatedModule {
  private long updatedAtMillis;
  private long updatedAtMillisTimestamp;
  private long primaryUpdatedAtMillis;
  private float amount;
  private int count;
  private int primaryCount;
  private String address;
  private int port;
  private String name;
  private boolean enabled;
  private long timestamp;

  public AutoLogModule() {
    super("AutoLog", FeatureCategory.MISC);
    this.amount = -1.0F;
    this.count = -1;
    this.primaryCount = -1;
    this.enabled = false;
    this.timestamp = 0L;
  }

  @Override
  public void onActivationKeyPressed() {
    if (instance.player != null && instance.world != null) {
      this.getCurrentServerEntry();
      this.getNetworkHandler();
      this.enabled = true;
      this.timestamp = (System.currentTimeMillis() + 3000L);
    }
  }

  @Override
  public void onEnable() {
    this.updatedAtMillis = 0L;
    this.updatedAtMillisTimestamp = 0L;
    this.primaryUpdatedAtMillis = 0L;
    this.amount = this.getHealth();
    this.count = this.getLastAttackedTime();
    this.primaryCount = this.getLastAttackTime();
    if (instance.player != null && instance.world != null) {
      if (!this.isSpectator()) {
        if (!this.canLastAttacker()) {
          if (!this.canScoreboard()) {
            return;
          }
        }
      }
      long updatedAtMillis2 = System.currentTimeMillis();
      this.updateUpdatedAtMillis(updatedAtMillis2);
    }
  }

  @Override
  public void onTick() {
    if (this.enabled && instance.player == null && instance.world == null) {
      if (System.currentTimeMillis() >= this.timestamp && this.address != null) {
        this.enabled = false;
        this.applyAutoLogModule();
      }
    } else if (instance.player != null && instance.world != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      float health = this.getHealth();
      boolean flag = this.amount >= 0.0F && health + 0.001F < this.amount;
      this.amount = health;
      if (instance.player.hurtTime > 0 || flag || this.canLastAttackedTime()) {
        this.updatedAtMillis = updatedAtMillis2;
      }
      boolean flag2 = this.canScoreboard();
      if (flag2) {
        this.primaryUpdatedAtMillis = updatedAtMillis2;
      }
      if (instance.options.attackKey.isPressed()
          && instance.crosshairTarget != null
          && instance.crosshairTarget.getType() == Type.ENTITY
          && instance.crosshairTarget instanceof EntityHitResult entityHitResult
          && entityHitResult.getEntity() instanceof PlayerEntity playerEntity
          && playerEntity != instance.player) {
        this.updatedAtMillisTimestamp = updatedAtMillis2;
      }
      if (this.canLastAttackTime()) {
        this.updatedAtMillisTimestamp = updatedAtMillis2;
      }
      if (!this.matchesState(updatedAtMillis2, flag2)) {
        for (PlayerEntity playerEntity2 : instance.world.getPlayers()) {
          if (playerEntity2 != instance.player
              && !playerEntity2.isSpectator()
              && (!FriendsModule.matchesStateForAutoLogSetting()
                  || !FriendsModule.isEnabledForINSTANCE(playerEntity2.getName().getString()))) {
            if (instance.getNetworkHandler() != null
                && instance.getNetworkHandler().getConnection() != null) {
              this.getCurrentServerEntry();
              instance
                  .getNetworkHandler()
                  .getConnection()
                  .disconnect(
                      Text.literal(
                          "[AutoLog] Player detected: " + playerEntity2.getName().getString()));
              this.toggle();
            }
            return;
          }
        }
      }
    }
  }

  private void getCurrentServerEntry() {
    if (instance.getCurrentServerEntry() != null) {
      ServerInfo currentServerEntry = instance.getCurrentServerEntry();
      ServerAddress serverAddress = ServerAddress.parse(currentServerEntry.address);
      this.address = serverAddress.getAddress();
      this.port = serverAddress.getPort();
      this.name = currentServerEntry.name;
    }
  }

  private void getNetworkHandler() {
    if (instance.getNetworkHandler() != null
        && instance.getNetworkHandler().getConnection() != null) {
      instance
          .getNetworkHandler()
          .getConnection()
          .disconnect(Text.literal("[AutoLog] Manual leave"));
    }
  }

  private void applyAutoLogModule() {
    if (this.address != null) {
      ServerInfo serverInfo;
      String name2;
      if (this.name != null) {
        name2 = this.name;
      } else {
        name2 = this.address;
      }
      serverInfo = new ServerInfo(name2, this.address + ":" + this.port, ServerType.OTHER);
      ConnectScreen.connect(
          new MultiplayerScreen(new TitleScreen()),
          instance,
          ServerAddress.parse(serverInfo.address),
          serverInfo,
          false,
          null);
    }
  }

  private boolean matchesState(long longValue, boolean flag) {
    if (!flag) {
      if (!this.canLastAttacker()) {
        if (longValue - this.primaryUpdatedAtMillis >= 1500L) {
          if (this.updatedAtMillis <= 0L) {
            if (this.updatedAtMillisTimestamp <= 0L) {
              return false;
            }
          }
          long longValue2 = Math.max(this.updatedAtMillis, this.updatedAtMillisTimestamp);
          return longValue - longValue2 < 20000L;
        }
      }
    }
    return true;
  }

  private boolean isSpectator() {
    if (instance.player != null && instance.world != null) {
      if (instance.player.hurtTime <= 0) {
        if (!this.canLastAttacker()) {
          if (instance.crosshairTarget != null
              && instance.crosshairTarget.getType() == Type.ENTITY
              && instance.crosshairTarget instanceof EntityHitResult entityHitResult
              && entityHitResult.getEntity() instanceof PlayerEntity playerEntity
              && playerEntity != instance.player
              && !playerEntity.isSpectator()) {
            return true;
          }
          for (PlayerEntity entity : instance.world.getPlayers()) {
            if (entity != instance.player
                && !entity.isSpectator()
                && instance.player.squaredDistanceTo(entity) <= 64.0) {
              return true;
            }
          }
          return false;
        }
      }
      return true;
    } else {
      return false;
    }
  }

  private void updateUpdatedAtMillis(long updatedAtMillis2) {
    this.updatedAtMillis = updatedAtMillis2;
    this.updatedAtMillisTimestamp = updatedAtMillis2;
    this.primaryUpdatedAtMillis = updatedAtMillis2;
  }

  private boolean canLastAttacker() {
    if (!this.canLastAttackerForPlayer()) {
      if (!this.canAttacking()) {
        return false;
      }
    }
    return true;
  }

  private boolean canLastAttackedTime() {
    int lastAttackedTime = this.getLastAttackedTime();
    if (lastAttackedTime > 0) {
      if (lastAttackedTime != this.count) {
        this.count = lastAttackedTime;
        return this.canLastAttackerForPlayer();
      }
    }
    return false;
  }

  private boolean canLastAttackTime() {
    int lastAttackTime = this.getLastAttackTime();
    if (lastAttackTime > 0) {
      if (lastAttackTime != this.primaryCount) {
        this.primaryCount = lastAttackTime;
        return this.canAttacking();
      }
    }
    return false;
  }

  private boolean canLastAttackerForPlayer() {
    if (instance.player == null) {
      return false;
    } else if (instance.player.getLastAttacker() instanceof PlayerEntity playerEntity
        && playerEntity != instance.player
        && !playerEntity.isSpectator()) {
      int lastAttackedTime = instance.player.getLastAttackedTime();
      return this.matchesCount(lastAttackedTime);
    } else {
      return false;
    }
  }

  private boolean canAttacking() {
    if (instance.player == null) {
      return false;
    } else if (instance.player.getAttacking() instanceof PlayerEntity playerEntity
        && playerEntity != instance.player
        && !playerEntity.isSpectator()) {
      int lastAttackTime = instance.player.getLastAttackTime();
      return this.matchesCount(lastAttackTime);
    } else {
      return false;
    }
  }

  private boolean matchesCount(int intValue) {
    if (instance.player != null && intValue > 0) {
      int intValue2 = instance.player.age - intValue;
      return intValue2 >= 0 && intValue2 < 400;
    } else {
      return false;
    }
  }

  private int getLastAttackedTime() {
    return instance.player != null ? instance.player.getLastAttackedTime() : -1;
  }

  private int getLastAttackTime() {
    return instance.player != null ? instance.player.getLastAttackTime() : -1;
  }

  private boolean canScoreboard() {
    if (instance.world != null) {
      Scoreboard scoreboard = instance.world.getScoreboard();
      if (this.canName(scoreboard)) {
        return true;
      }
    }
    Set set = Collections.newSetFromMap(new IdentityHashMap());
    if (instance.inGameHud != null) {
      InGameHud inGameHud = instance.inGameHud;
      if (this.canString(inGameHud, 0, set)) {
        return true;
      }
    }
    return false;
  }

  private boolean canName(Scoreboard scoreboard) {
    if (scoreboard == null) {
      return false;
    }
    var iterator = scoreboard.getObjectives().iterator();
    Text text;
    AutoLogModule autoLogModule;
    do {
      if (!iterator.hasNext()) {
        for (ScoreboardDisplaySlot slot : ScoreboardDisplaySlot.values()) {
          ScoreboardObjective objectiveForSlot = scoreboard.getObjectiveForSlot(slot);
          if (objectiveForSlot != null) {
            String name2 = objectiveForSlot.getName();
            String text2 = name2;
            autoLogModule = this;
            if (autoLogModule.matchesString(text2)) {
              return true;
            }
            Text displayName = objectiveForSlot.getDisplayName();
            autoLogModule = this;
            if (autoLogModule.canString(displayName)) {
              return true;
            }
            for (ScoreboardEntry scoreboardEntry :
                scoreboard.getScoreboardEntries(objectiveForSlot)) {
              name2 = scoreboardEntry.owner();
              String text3 = name2;
              autoLogModule = this;
              if (!autoLogModule.matchesString(text3)) {
                Text text4 = scoreboardEntry.name();
                autoLogModule = this;
                if (!autoLogModule.canString(text4)) {
                  Text text5 = scoreboardEntry.display();
                  autoLogModule = this;
                  if (!autoLogModule.canString(text5)) {
                    Team scoreHolderTeam = scoreboard.getScoreHolderTeam(scoreboardEntry.owner());
                    autoLogModule = this;
                    if (autoLogModule.canName(scoreHolderTeam)) {
                      return true;
                    }
                    continue;
                  }
                }
              }
              return true;
            }
          }
        }
        for (Team team : scoreboard.getTeams()) {
          autoLogModule = this;
          if (autoLogModule.canName(team)) {
            return true;
          }
        }
        return false;
      }
      ScoreboardObjective scoreboardObjective = iterator.next();
      String name3 = scoreboardObjective.getName();
      autoLogModule = this;
      if (autoLogModule.matchesString(name3)) {
        break;
      }
      Text displayName2 = scoreboardObjective.getDisplayName();
      autoLogModule = this;
      text = displayName2;
    } while (!autoLogModule.canString(text));
    return true;
  }

  private boolean canName(Team team) {
    if (team != null) {
      String name2 = team.getName();
      AutoLogModule autoLogModule = this;
      if (autoLogModule.matchesString(name2)) {
        return true;
      }
      Text displayName = team.getDisplayName();
      autoLogModule = this;
      if (autoLogModule.canString(displayName)) {
        return true;
      }
      Text prefix = team.getPrefix();
      autoLogModule = this;
      if (autoLogModule.canString(prefix)) {
        return true;
      }
      Text suffix = team.getSuffix();
      autoLogModule = this;
      if (autoLogModule.canString(suffix)) {
        return true;
      }
    }
    return false;
  }

  private boolean canString(Object value, int intValue, Set set) {
    if (value == null || intValue > 4) {
      return false;
    } else if (value instanceof Text text) {
      String string = text.getString();
      return this.matchesString(string);
    } else if (value instanceof String text2) {
      return this.matchesString(text2);
    } else {
      if (!set.add(value)) {
        return false;
      }
      if (value instanceof Map map) {
        Iterator iterator = map.entrySet().iterator();
        Object value2;
        int intValue2;
        Set set2;
        AutoLogModule autoLogModule;
        do {
          if (!iterator.hasNext()) {
            return false;
          }
          Entry entry = (Entry) iterator.next();
          Object key = entry.getKey();
          int intValue3 = intValue + 1;
          int intValue4 = intValue3;
          Object value3 = key;
          autoLogModule = this;
          if (autoLogModule.canString(value3, intValue4, set)) {
            break;
          }
          key = entry.getValue();
          intValue3 = intValue + 1;
          autoLogModule = this;
          set2 = set;
          intValue2 = intValue3;
          value2 = key;
        } while (!autoLogModule.canString(value2, intValue2, set2));
        return true;
      } else if (value instanceof Collection) {
        for (Object value5 : (Collection) value) {
          if (this.canString(value5, (intValue + 1), set)) {
            return true;
          }
        }
        return false;
      } else {
        Class value6 = value.getClass();
        AutoLogModule autoLogModule2 = this;
        if (!autoLogModule2.canStartsWith(value6)) {
          return false;
        }
        for (Class type = value6;
            type != null && type != Object.class;
            type = type.getSuperclass()) {
          for (Field field : type.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())
                && !field.getType().isPrimitive()
                && !field.getDeclaringClass().getName().startsWith("java.lang")) {
              try {
                field.setAccessible(true);
                Object value7 = OfflineReflection.get(field, value);
                autoLogModule2 = this;
                if (autoLogModule2.canString(value7, (intValue + 1), set)) {
                  return true;
                }
              } catch (Exception failure) {
              }
            }
          }
        }
        return false;
      }
    }
  }

  private boolean canStartsWith(Class type) {
    String name2 = type.getName();
    return name2.startsWith("net.minecraft.scoreboard.")
        || name2.startsWith("net.minecraft.text.")
        || name2.startsWith("net.minecraft.client.gui.hud.")
        || name2.startsWith("net.minecraft.client.network.")
        || name2.startsWith("java.util.");
  }

  private boolean matchesString(String text) {
    return text != null && text.toLowerCase().contains("combat");
  }

  private boolean canString(Text text) {
    if (text != null) {
      String string = text.getString();
      if (this.matchesString(string)) {
        return true;
      }
    }
    return false;
  }

  private float getHealth() {
    return instance.player != null
        ? instance.player.getHealth() + instance.player.getAbsorptionAmount()
        : -1.0F;
  }
}
