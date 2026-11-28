package water.client.internal;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud.Backend;
import net.minecraft.client.gui.hud.ChatHudLine;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix3x2fStack;
import water.client.module.FeatureModule;

public class ChatHeads {
  public static final Pattern PATTERN = Pattern.compile("§.");
  public static final Logger logger = LogManager.getLogger("chat_heads");
  public static final Identifier disableIdentifier = Identifier.of("chat_heads", "disable");
  public static ChatHeadsOptions chatHeadsOptions = new AdvancedChatHeadsOptions();
  public static ChatHeadPlayer second = ChatHeadPlayer.INSTANCE;
  public static boolean enabled;
  public static ChatHeadPlayer INSTANCE = ChatHeadPlayer.INSTANCE;
  public static ChatHeadPlayer INSTANCEChatHeadPlayer = ChatHeadPlayer.INSTANCE;
  public static volatile boolean primaryEnabled = false;
  public static volatile boolean secondaryEnabled = false;
  public static final Set<Identifier> IDENTIFIERS = new HashSet<>();
  public static DrawContext drawContext = null;
  public static Backend backend = null;
  public static boolean tertiaryEnabled;

  public static void initialize() {}

  public static PlayerListEntry chatheads_getOwner(SignedMessage signedMessage) {
    return ((water.client.internal.ChatLineOwnerAccess)
            (water.client.internal.ChatLineOwnerAccess)
                (water.client.internal.ChatLineOwnerAccess)
                    (water.client.internal.ChatLineOwnerAccess) (Object) signedMessage)
        .chatheads_getOwner();
  }

  public static void applyChatHeads(SignedMessage signedMessage, PlayerListEntry playerListEntry) {
    ((water.client.internal.ChatLineOwnerAccess)
            (water.client.internal.ChatLineOwnerAccess)
                (water.client.internal.ChatLineOwnerAccess)
                    (water.client.internal.ChatLineOwnerAccess) (Object) signedMessage)
        .chatheads_setOwner(playerListEntry);
  }

  public static boolean canRenderPosition(ChatHeadPlayer chatHeadPlayer) {
    ChatHeadPlayer.ensureInitialized();
    if (chatHeadsOptions.renderPosition() != ChatHeadPosition.BEFORE_LINE) {
      return false;
    }
    if (chatHeadPlayer == ChatHeadPlayer.INSTANCE) {
      chatHeadsOptions.offsetNonPlayerText();
      if (secondaryEnabled) {
        return false;
      }
    }
    return true;
  }

  public static int computeCount() {
    return computeCount(chatHeadsOptions.drawShadow());
  }

  public static int computeCount(boolean flag) {
    ChatHeadPlayer.ensureInitialized();
    return 10 + (flag ? 1 : 0);
  }

  public static ChatHeadPlayer chatheads_getHeadData(ChatHudLine chatHudLine) {
    return ((water.client.internal.ChatMessageHeadAccess)
            (water.client.internal.ChatMessageHeadAccess)
                (water.client.internal.ChatMessageHeadAccess)
                    (water.client.internal.ChatMessageHeadAccess) (Object) chatHudLine)
        .chatheads_getHeadData();
  }

  public static ChatHeadPlayer chatheads_getHeadData(Visible visible) {
    return ((water.client.internal.ChatMessageHeadAccess)
            (water.client.internal.ChatMessageHeadAccess)
                (water.client.internal.ChatMessageHeadAccess)
                    (water.client.internal.ChatMessageHeadAccess) (Object) visible)
        .chatheads_getHeadData();
  }

  public static void applyChatHeads(ChatHudLine chatHudLine, ChatHeadPlayer second2) {
    ((water.client.internal.ChatMessageHeadAccess)
            (water.client.internal.ChatMessageHeadAccess)
                (water.client.internal.ChatMessageHeadAccess)
                    (water.client.internal.ChatMessageHeadAccess) (Object) chatHudLine)
        .chatheads_setHeadData(second2);
  }

  public static int canRenderPositionWithChatHeadPlayer(ChatHeadPlayer chatHeadPlayer) {
    ChatHeadPlayer.ensureInitialized();
    return canRenderPosition(chatHeadPlayer) ? computeCount() : 0;
  }

  public static int getRenderPosition(ChatHeadPlayer chatHeadPlayer) {
    ChatHeadPlayer.ensureInitialized();
    if (chatHeadsOptions.renderPosition() != ChatHeadPosition.BEFORE_LINE) {
      return 0;
    } else {
      return chatHeadPlayer == ChatHeadPlayer.INSTANCE && !canRenderPosition(chatHeadPlayer)
          ? 0
          : computeCount();
    }
  }

  public static int getRenderPosition(Visible visible) {
    return getRenderPosition(chatheads_getHeadData(visible));
  }

  public static ChatHeadPlayer createNamesByFirstCharacterMap(
      String text, ChatHeads.NameIndex nameIndex) {
    var namesByFirstCharacterMap = nameIndex.createNamesByFirstCharacterMap();
    ChatHeadPlayer.ensureInitialized();
    boolean flag = false;
    int[] intValues = text.codePoints().toArray();
    for (int index = 0; index < intValues.length; index++) {
      int intValue = intValues[index];
      if (flag) {
        if (isLetterOrDigit(intValue)) {
          continue;
        }
      }
      for (String text2 : namesByFirstCharacterMap.getOrDefault(intValue, List.of())) {
        int[] intValues2 = text2.codePoints().toArray();
        if (index + intValues2.length - 1 < intValues.length) {
          boolean flag2;
          boolean flag3;
          label40:
          {
            int intValue2 = intValues2[intValues2.length - 1];
            flag2 = isLetterOrDigit(intValue2);
            if (index + intValues2.length < intValues.length) {
              int intValue3 = intValues[index + intValues2.length];
              if (isLetterOrDigit(intValue3)) {
                flag3 = true;
                break label40;
              }
            }
            flag3 = false;
          }
          boolean flag4 = flag3;
          if (!flag2 || !flag4) {
            int intValue4 = index;
            if (matchesCountArray(intValues, intValue4, intValues2)) {
              return new ChatHeadPlayer(nameIndex.computePlayerListEntry(text2), index);
            }
          }
        }
      }
      flag = isLetterOrDigit(intValue);
    }
    return ChatHeadPlayer.INSTANCE;
  }

  private static boolean isLetterOrDigit(int intValue) {
    ChatHeadPlayer.ensureInitialized();
    return Character.isLetterOrDigit(intValue)
        || intValue == 95
        || Character.getNumericValue(intValue) != -1;
  }

  public static void getString(Text text) {
    String string = text.getString();
    ChatHeadPlayer.ensureInitialized();
    int intValue = string.indexOf(" ");
    if (intValue != -1) {
      String text2 = string.substring(0, intValue);
      if (string.substring(intValue).startsWith(" is ")) {
        String text3 = string.substring(intValue + " is ".length());
        if (!text3.contains(" ")) {
          chatHeadsOptions.addNameAlias(text2, text3);
        }
      }
    }
  }

  public static void updateINSTANCEChatHeadPlayer(ChatHeadPlayer INSTANCE2) {
    ChatHeadPlayer.ensureInitialized();
    if (enabled) {
      INSTANCEChatHeadPlayer = INSTANCE2;
    } else {
      INSTANCE = INSTANCE2;
    }
  }

  public static Text getSenderDetection(Text text, PlayerListEntry playerListEntry) {
    ChatHeadPlayer.ensureInitialized();
    chatHeadsOptions.detectNameAliases();
    getString(text);
    second = ChatHeadPlayer.INSTANCE;
    if (secondaryEnabled) {
      return text;
    }
    boolean flag = canContent(text);
    if (chatHeadsOptions.senderDetection() == ChatSenderDetection.HEURISTIC_ONLY || flag) {
      playerListEntry = null;
    } else if (playerListEntry != null) {
      primaryEnabled = true;
    } else {
      if (chatHeadsOptions.senderDetection() == ChatSenderDetection.UUID_ONLY) {
        return text;
      }
      if (primaryEnabled) {
        chatHeadsOptions.smartHeuristics();
        return text;
      }
    }
    var pair = getAppend(text, playerListEntry);
    if (pair == null) {
      return text;
    }
    Text text2 = pair.getFirst();
    second = pair.getSecond();
    return chatHeadsOptions.renderPosition() == ChatHeadPosition.BEFORE_LINE ? text : text2;
  }

  private static boolean canContent(Text text) {
    ChatHeadPlayer.ensureInitialized();
    TextContent content = text.getContent();
    return content instanceof TranslatableTextContent
        && Objects.equals(
            ((TranslatableTextContent) content).getKey(), "showcaseitem.misc.shared_item");
  }

  public static Pair<Text, ChatHeadPlayer> getAppend(Text text, PlayerListEntry playerListEntry) {
    ChatHeadPlayer.ensureInitialized();
    ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();
    if (networkHandler == null) {
      return null;
    }
    ChatHeads.NameIndex nameIndex = new ChatHeads.NameIndex(networkHandler);
    if (playerListEntry != null) {
      nameIndex.getProfileForPATTERN(playerListEntry);
    } else {
      nameIndex.getPlayerList();
    }
    var arrayList = ChatTextRanges.split(text);
    if (ChatTextRanges.canContent(arrayList)) {
      return null;
    }
    PlayerListEntry playerListEntry2 =
        ChatTextRanges.addChatHeadForClickTellCommand(arrayList, nameIndex);
    if (playerListEntry2 != null) {
      return new Pair<>(
          ChatTextRanges.getFirst(arrayList),
          ChatHeadPlayer.computeChatHeadPlayer(playerListEntry2));
    }
    if (playerListEntry != null) {
      nameIndex.getProfile(playerListEntry);
    } else {
      nameIndex.getPlayerListForClientPlayNetworkHandler();
    }
    playerListEntry2 = ChatTextRanges.addChatHeadForPlayerName(arrayList, nameIndex);
    if (playerListEntry2 != null) {
      return new Pair<>(
          ChatTextRanges.getFirst(arrayList),
          ChatHeadPlayer.computeChatHeadPlayer(playerListEntry2));
    } else if (playerListEntry != null) {
      MutableText style = ChatTextRanges.getStyle(playerListEntry, text);
      MutableText first = Text.empty().append(style).append(text);
      return new Pair<>(first, ChatHeadPlayer.computeChatHeadPlayer(playerListEntry));
    } else {
      return null;
    }
  }

  public static ChatHeadPlayer getChatHeadPlayer() {
    return enabled ? INSTANCEChatHeadPlayer : INSTANCE;
  }

  public static Identifier of(Identifier identifier) {
    return Identifier.of("chat_heads", identifier.getPath());
  }

  public static NativeImage getWidth(NativeImage nativeImage) {
    ChatHeadPlayer.ensureInitialized();
    boolean flag = nativeImage.getWidth() / 2 == nativeImage.getHeight();
    int intValue = nativeImage.getWidth() / 64;
    int intValue2 = nativeImage.getHeight() / (flag ? 32 : 64);
    NativeImage nativeImage2 = new NativeImage(8 * intValue, 8 * intValue2, false);
    for (int index = 0; index < nativeImage2.getHeight(); index++) {
      for (int index2 = 0; index2 < nativeImage2.getWidth(); index2++) {
        int colorArgb = nativeImage.getColorArgb(8 * intValue + index2, 8 * intValue2 + index);
        int colorArgb2 = nativeImage.getColorArgb(40 * intValue + index2, 8 * intValue2 + index);
        nativeImage2.setColorArgb(index2, index, getArgb(colorArgb, colorArgb2));
      }
    }
    return nativeImage2;
  }

  private static boolean matchesCountArray(int[] intValues, int intValue, int[] intValues2) {
    ChatHeadPlayer.ensureInitialized();
    for (int index = 0; index < intValues2.length; index++) {
      if (intValues[intValue + index] != intValues2[index]) {
        return false;
      }
    }
    return true;
  }

  public static int getArgb(int argb, int argb2) {
    float floatValue = ColorHelper.getAlpha(argb) / 255.0F;
    float floatValue2 = ColorHelper.getRed(argb) / 255.0F;
    float floatValue3 = ColorHelper.getGreen(argb) / 255.0F;
    float floatValue4 = ColorHelper.getBlue(argb) / 255.0F;
    float floatValue5 = ColorHelper.getAlpha(argb2) / 255.0F;
    float floatValue6 = ColorHelper.getRed(argb2) / 255.0F;
    float floatValue7 = ColorHelper.getGreen(argb2) / 255.0F;
    float floatValue8 = ColorHelper.getBlue(argb2) / 255.0F;
    ChatHeadPlayer.ensureInitialized();
    return ColorHelper.getArgb(
        (int)
            Math.clamp(
                (floatValue5 * floatValue5 + (1.0F - floatValue5) * floatValue) * 255.0F,
                0.0F,
                255.0F),
        (int)
            Math.clamp(
                (floatValue5 * floatValue6 + (1.0F - floatValue5) * floatValue2) * 255.0F,
                0.0F,
                255.0F),
        (int)
            Math.clamp(
                (floatValue5 * floatValue7 + (1.0F - floatValue5) * floatValue3) * 255.0F,
                0.0F,
                255.0F),
        (int)
            Math.clamp(
                (floatValue5 * floatValue8 + (1.0F - floatValue5) * floatValue4) * 255.0F,
                0.0F,
                255.0F));
  }

  public static void drawShadow(
      DrawContext drawContext2, int y, PlayerListEntry playerListEntry, float alpha) {
    renderChatHead(drawContext2, 0, y, playerListEntry, alpha, chatHeadsOptions.drawShadow());
  }

  public static void renderChatHead(
      DrawContext drawContext2,
      int x,
      int y,
      PlayerListEntry playerListEntry,
      float alpha,
      boolean flag) {
    Identifier sprite = playerListEntry.getSkinTextures().body().texturePath();
    ChatHeadPlayer.ensureInitialized();
    int white = ColorHelper.getWhite(alpha);
    int color = ColorHelper.scaleRgb(white, 0.25F);
    int intValue = flag ? -1 : 0;
    ClientWorld world = MinecraftClient.getInstance().world;
    PlayerEntity player =
        world != null ? world.getPlayerByUuid(playerListEntry.getProfile().id()) : null;
    boolean flag2 = player != null && PlayerEntityRenderer.shouldFlipUpsideDown(player);
    boolean flag3 = playerListEntry.shouldShowHat();
    int v = flag2 ? 8 : 0;
    int intValue2 = flag2 ? -1 : 1;
    boolean flag4 = chatHeadsOptions.threeDeeNess() != 0.0F;
    if (flag3 && !flag4 && IDENTIFIERS.contains(sprite)) {
      if (flag) {
        drawContext2.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            of(sprite),
            x + 1,
            y,
            0.0F,
            v,
            8,
            8,
            8,
            intValue2 * 8,
            8,
            8,
            color);
      }
      drawContext2.drawTexture(
          RenderPipelines.GUI_TEXTURED,
          of(sprite),
          x,
          y + intValue,
          0.0F,
          v,
          8,
          8,
          8,
          intValue2 * 8,
          8,
          8,
          white);
    } else {
      Matrix3x2fStack matrices = drawContext2.getMatrices();
      BiConsumer biConsumer =
          (value, value2) ->
              matrices
                  .pushMatrix()
                  .scaleAround(
                      1.0F + chatHeadsOptions.threeDeeNess() * 0.25F,
                      ((java.lang.Integer) value).intValue() + 4.0F,
                      ((java.lang.Integer) value2).intValue() + 4.0F);
      if (flag) {
        drawContext2.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            x + 1,
            y,
            8.0F,
            8 + v,
            8,
            8,
            8,
            intValue2 * 8,
            64,
            64,
            color);
        if (flag3) {
          if (flag4) {
            biConsumer.accept(x + 1, y);
          }
          drawContext2.drawTexture(
              RenderPipelines.GUI_TEXTURED,
              sprite,
              x + 1,
              y,
              40.0F,
              8 + v,
              8,
              8,
              8,
              intValue2 * 8,
              64,
              64,
              color);
          if (flag4) {
            matrices.popMatrix();
          }
        }
      }
      drawContext2.drawTexture(
          RenderPipelines.GUI_TEXTURED,
          sprite,
          x,
          y + intValue,
          8.0F,
          8 + v,
          8,
          8,
          8,
          intValue2 * 8,
          64,
          64,
          white);
      if (flag3) {
        if (flag4) {
          biConsumer.accept(x, y + intValue);
        }
        drawContext2.drawTexture(
            RenderPipelines.GUI_TEXTURED,
            sprite,
            x,
            y + intValue,
            40.0F,
            8 + v,
            8,
            8,
            8,
            intValue2 * 8,
            64,
            64,
            white);
        if (flag4) {
          matrices.popMatrix();
        }
      }
    }
    FeatureModule.ensureInitialized();
  }

  public static class NameIndex {
    private final ClientPlayNetworkHandler clientPlayNetworkHandler;
    private final Map<String, PlayerListEntry> playerListEntrysByString = new HashMap<>();
    private boolean enabled;
    private boolean primaryEnabled;

    public NameIndex(ClientPlayNetworkHandler clientPlayNetworkHandler2) {
      this.enabled = false;
      this.primaryEnabled = false;
      this.clientPlayNetworkHandler = clientPlayNetworkHandler2;
    }

    public void getProfile(PlayerListEntry playerListEntry) {
      ChatHeads.NameIndex nameIndex = this;
      this.getProfileForPATTERN(playerListEntry);
      nameIndex = this;
      this.getDisplayName(playerListEntry);
      this.getNameAliases();
    }

    public PlayerListEntry computePlayerListEntry(String text) {
      return this.playerListEntrysByString.get(text);
    }

    public Set<String> keySet() {
      return this.playerListEntrysByString.keySet();
    }

    public Map<Integer, List<String>> createNamesByFirstCharacterMap() {
      HashMap hashMap = new HashMap();
      ChatHeadPlayer.ensureInitialized();
      for (String text : this.playerListEntrysByString.keySet()) {
        Integer intValue = text.codePointAt(0);
        hashMap.compute(
            intValue,
            (value, value2) -> {
              java.lang.Object callbackValue = value2;
              ChatHeadPlayer.ensureInitialized();
              if (callbackValue == null) {
                callbackValue = new ArrayList();
              }
              ((java.util.List) callbackValue).add(text);
              return (List) callbackValue;
            });
      }
      return hashMap;
    }

    public void getPlayerList() {
      ChatHeadPlayer.ensureInitialized();
      if (!this.enabled) {
        this.enabled = true;
        for (PlayerListEntry playerListEntry : this.clientPlayNetworkHandler.getPlayerList()) {
          this.getProfileForPATTERN(playerListEntry);
        }
      }
    }

    private void getProfileForPATTERN(PlayerListEntry playerListEntry) {
      ChatHeadPlayer.ensureInitialized();
      String text = ChatHeads.PATTERN.matcher(playerListEntry.getProfile().name()).replaceAll("");
      if (!text.isEmpty()) {
        this.playerListEntrysByString.put(text, playerListEntry);
      }
    }

    public void getPlayerListForClientPlayNetworkHandler() {
      ChatHeadPlayer.ensureInitialized();
      if (!this.primaryEnabled) {
        this.primaryEnabled = true;
        this.getPlayerList();
        for (PlayerListEntry playerListEntry : this.clientPlayNetworkHandler.getPlayerList()) {
          this.getDisplayName(playerListEntry);
        }
        this.getNameAliases();
      }
    }

    private void getNameAliases() {
      ChatHeadPlayer.ensureInitialized();
      for (Entry entry : ChatHeads.chatHeadsOptions.getNameAliases().entrySet()) {
        PlayerListEntry playerListEntry = this.playerListEntrysByString.get(entry.getValue());
        if (playerListEntry != null) {
          this.playerListEntrysByString.putIfAbsent((String) entry.getKey(), playerListEntry);
        }
      }
    }

    private void getDisplayName(PlayerListEntry playerListEntry) {
      ChatHeadPlayer.ensureInitialized();
      if (playerListEntry.getDisplayName() != null) {
        String text =
            ChatHeads.PATTERN.matcher(playerListEntry.getDisplayName().getString()).replaceAll("");
        if (text.isEmpty()) {
          return;
        }
        this.playerListEntrysByString.putIfAbsent(text, playerListEntry);
      }
    }
  }
}
