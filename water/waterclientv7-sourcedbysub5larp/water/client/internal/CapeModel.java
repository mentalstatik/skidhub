package water.client.internal;

import java.util.function.IntUnaryOperator;
import net.minecraft.client.model.Dilation;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;

public class CapeModel {
  public static ModelPart[] getApplyAsInt(
      IntUnaryOperator intUnaryOperator, IntUnaryOperator intUnaryOperator2) {
    ModelPart[] modelPartArray = new ModelPart[16];
    ModelData modelData = new ModelData();
    ModelPartData root = modelData.getRoot();
    for (int index = 0; index < 16; index++) {
      root.addChild(
          "customCape_" + index,
          ModelPartBuilder.create()
              .uv(intUnaryOperator.applyAsInt(index), intUnaryOperator2.applyAsInt(index))
              .cuboid(-5.0F, index, -1.0F, 10.0F, 1.0F, 1.0F, Dilation.NONE, 1.0F, 0.5F),
          ModelTransform.origin(0.0F, 0.0F, 0.0F));
    }
    ModelPart part = root.createPart(64, 64);
    for (int index2 = 0; index2 < 16; index2++) {
      modelPartArray[index2] = part.getChild("customCape_" + index2);
    }
    return modelPartArray;
  }
}
