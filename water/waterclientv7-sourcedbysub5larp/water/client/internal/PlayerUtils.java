package water.client.internal;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public final class PlayerUtils implements AlternateMinecraftAccess {
  public static boolean matchesState() {
    return instance.player == null || instance.world == null;
  }

  public static boolean isFullCube(double x, double y, double z) {
    BlockPos pos = BlockPos.ofFloored(x, y, z);
    return instance.world.getBlockState(pos).isFullCube(instance.world, pos);
  }

  public static Block getBlock(BlockPos blockPos) {
    return instance.world.getBlockState(blockPos).getBlock();
  }

  public static float getX(float floatValue) {
    double x = instance.player.getX() - instance.player.lastRenderX;
    double y = instance.player.getZ() - instance.player.lastRenderZ;
    float floatValue2 = (float) (x * x + y * y);
    float lastBodyYaw = instance.player.lastBodyYaw;
    float floatValue3 = lastBodyYaw;
    if (floatValue2 > 0.0025000002F) {
      floatValue3 = (float) MathHelper.atan2(y, x) * 180.0F / 3.1415927F - 90.0F;
    }
    if (instance.player != null && instance.player.handSwingProgress > 0.0F) {
      floatValue3 = floatValue;
    }
    float value2 =
        MathHelper.wrapDegrees(
            floatValue - (lastBodyYaw + MathHelper.wrapDegrees(floatValue3 - lastBodyYaw) * 0.3F));
    value2 = MathHelper.clamp(value2, -32.0F, 32.0F);
    lastBodyYaw = floatValue - value2;
    if (value2 * value2 > 2500.0F) {
      lastBodyYaw += value2 * 0.2F;
    }
    return lastBodyYaw;
  }

  public static boolean isPlayerInWeb() {
    Box boundingBox = instance.player.getBoundingBox();
    BlockPos blockPos = instance.player.getBlockPos();
    Stream stream = getX(blockPos).stream();
    return stream.anyMatch(
        value2 -> {
          BlockPos pos = (net.minecraft.util.math.BlockPos) value2;
          return canBlockState(boundingBox, pos);
        });
  }

  private static boolean canBlockState(Box box, BlockPos pos) {
    if (!instance.world.getBlockState(pos).isOf(Blocks.COBWEB)) {
      return false;
    }
    Box box2 = new Box(pos);
    return box.intersects(box2);
  }

  private static List getX(BlockPos blockPos) {
    ArrayList arrayList = new ArrayList();
    for (int index = blockPos.getX() - 2; index <= blockPos.getX() + 2; index++) {
      for (int index2 = blockPos.getY() - 1; index2 <= blockPos.getY() + 4; index2++) {
        for (int index3 = blockPos.getZ() - 2; index3 <= blockPos.getZ() + 2; index3++) {
          arrayList.add(new BlockPos(index, index2, index3));
        }
      }
    }
    return arrayList;
  }

  public static boolean canNetworkHandler(String text) {
    if (text.isEmpty()) {
      return false;
    }
    if (!matchesState() && instance.getNetworkHandler() != null) {
      String text2 = null;
      if (instance.getCurrentServerEntry() != null) {
        text2 = instance.getCurrentServerEntry().address;
      }
      if ((text2 == null || text2.isEmpty())
          && instance.getNetworkHandler().getConnection() != null) {
        SocketAddress address = instance.getNetworkHandler().getConnection().getAddress();
        if (address != null) {
          text2 = address.toString();
          if (text2.startsWith("/")) {
            text2 = text2.substring(1);
          }
        }
      }
      if (instance.isConnectedToLocalServer()) {
        text2 = "localhost";
      }
      return text2 != null && !text2.isEmpty()
          ? text2.toLowerCase().contains(text.toLowerCase())
          : false;
    } else {
      return false;
    }
  }

  private PlayerUtils() {
    throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
  }
}
