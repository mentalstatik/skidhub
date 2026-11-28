package water.client.internal;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

public final class ChatGlyphCache {
  private static final Set<EntityRenderState> ENTITY_RENDER_STATES =
      Collections.newSetFromMap(new WeakHashMap<>());

  private ChatGlyphCache() {}

  public static void remove(EntityRenderState entityRenderState) {
    ENTITY_RENDER_STATES.remove(entityRenderState);
  }

  public static void applyChatGlyphCache(EntityRenderState entityRenderState) {
    ENTITY_RENDER_STATES.add(entityRenderState);
  }

  public static boolean matchesEntityRenderState(EntityRenderState entityRenderState) {
    return ENTITY_RENDER_STATES.contains(entityRenderState);
  }

  public static boolean matchesState() {
    return false;
  }

  public record LabelItem(ItemStack stack) {
    public ItemStack stack() {
      return this.stack;
    }
  }

  public record LabelSnapshot(
      Object entity,
      Vec3d labelPos,
      Text nameLabel,
      Text healthLabel,
      List<ChatGlyphCache.LabelItem> items) {
    public Object entity() {
      return this.entity;
    }

    public Vec3d labelPos() {
      return this.labelPos;
    }

    public Text nameLabel() {
      return this.nameLabel;
    }

    public Text healthLabel() {
      return this.healthLabel;
    }

    public List<ChatGlyphCache.LabelItem> items() {
      return this.items;
    }
  }
}
