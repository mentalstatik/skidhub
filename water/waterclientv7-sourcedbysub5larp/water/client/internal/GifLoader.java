package water.client.internal;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;
import water.client.module.FeatureModule;

public final class GifLoader {
  private static final Map<String, GifLoader.GifState> GIF_STATES_BY_STRING = new HashMap<>();
  private static final AtomicInteger ATOMIC_INTEGER = new AtomicInteger(0);
  private static final ExecutorService EXECUTOR_SERVICE =
      Executors.newSingleThreadExecutor(
          runnable -> {
            Thread thread = new Thread(runnable, GifLoader.elementCodec);
            thread.setDaemon(true);
            return thread;
          });
  private static final String elementCodec = "waterclient-gif-loader";

  public static void clear() {
    EXECUTOR_SERVICE.shutdownNow();
    for (GifLoader.GifState gifState : GIF_STATES_BY_STRING.values()) {
      gifState.clear();
    }
    GIF_STATES_BY_STRING.clear();
    FeatureModule.ensureInitialized();
  }

  private static int computeCount(String text) {
    if (text == null) {
      return 0;
    }
    try {
      return Integer.parseInt(text);
    } catch (Exception failure) {
      return 0;
    }
  }

  private static IIOMetadataNode getLength(IIOMetadataNode iioMetadataNode, String headAccessory) {
    for (int index = 0; index < iioMetadataNode.getLength(); index++) {
      if (iioMetadataNode.item(index).getNodeName().equalsIgnoreCase(headAccessory)) {
        return (IIOMetadataNode) iioMetadataNode.item(index);
      }
    }
    for (int index2 = 0; index2 < iioMetadataNode.getLength(); index2++) {
      if (iioMetadataNode.item(index2) instanceof IIOMetadataNode iioMetadataNode2) {
        IIOMetadataNode iioMetadataNode3 = getLength(iioMetadataNode2, headAccessory);
        if (iioMetadataNode3 != null) {
          return iioMetadataNode3;
        }
      }
    }
    return null;
  }

  private static BufferedImage getWidth(BufferedImage bufferedImage) {
    BufferedImage bufferedImage2 =
        new BufferedImage(bufferedImage.getWidth(), bufferedImage.getHeight(), 2);
    Graphics2D graphics = bufferedImage2.createGraphics();
    graphics.drawImage(bufferedImage, 0, 0, null);
    graphics.dispose();
    return bufferedImage2;
  }

  public static void preload(String text) {
    GIF_STATES_BY_STRING.computeIfAbsent(
        text,
        text2 -> {
          GifLoader.GifState gifState = new GifLoader.GifState();
          gifState.startLoad(text2);
          return gifState;
        });
  }

  public static void draw(
      float x,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      float floatValue4) {
    GifLoader.GifState ifAbsent =
        GIF_STATES_BY_STRING.computeIfAbsent(
            text,
            text2 -> {
              GifLoader.GifState gifState = new GifLoader.GifState();
              gifState.startLoad(text2);
              return gifState;
            });
    if (ifAbsent.loadPhase == GifLoader.LoadPhase.GPU_READY) {
      String string = ifAbsent.getString();
      if (string != null) {
        int intValue = Math.max(0, Math.min(255, (int) (floatValue4 * 255.0F)));
        Render2D.enqueue(
            string, x, y, floatValue, floatValue2, floatValue3, intValue << 24 | 16777215);
      }
    }
  }

  public static void ensureInitialized() {}

  public static final class GifState {
    volatile GifLoader.LoadPhase loadPhase = GifLoader.LoadPhase.IDLE;
    final List<BufferedImage> bufferedImages = new ArrayList<>();
    final List<Integer> integers = new ArrayList<>();
    final List<String> strings = new ArrayList<>();
    final List<Integer> integersList = new ArrayList<>();
    final List<GpuTexture> gpuTextures = new ArrayList<>();
    final List<GpuTextureView> gpuTextureViews = new ArrayList<>();
    int count = 0;

    private GifState() {}

    void startLoad(String text) {
      this.loadPhase = GifLoader.LoadPhase.LOADING;
      String msdfFont = text;
      GifLoader.EXECUTOR_SERVICE.submit(
          () -> {
            try {
              this.getWidth(msdfFont);
            } catch (Exception failure) {
              failure.printStackTrace();
              this.loadPhase = GifLoader.LoadPhase.IDLE;
            }
          });
    }

    private void getWidth(String msdfFont) throws Exception {
      GifLoader.ensureInitialized();
      String text;
      if (msdfFont.contains(":")) {
        String[] textArray = msdfFont.split(":", 2);
        text = "/assets/" + textArray[0] + "/" + textArray[1];
      } else {
        text = "/assets/waterclient/" + msdfFont;
      }
      InputStream inputStream = null;
      if ("waterclient:gif/kity.gif".equals(msdfFont)) {
        Path path =
            MinecraftClient.getInstance()
                .runDirectory
                .toPath()
                .resolve("water")
                .resolve("menu-emoji.gif");
        LinkOption[] linkOptionArray = new LinkOption[0];
        if (Files.isRegularFile(path, linkOptionArray)) {
          OpenOption[] openOptionArray = new OpenOption[0];
          inputStream = Files.newInputStream(path, openOptionArray);
        }
      }
      if (inputStream == null) {
        inputStream = ProtectedResources.decode(GifLoader.class.getResourceAsStream(text));
      }
      if (inputStream == null) {
        this.loadPhase = GifLoader.LoadPhase.IDLE;
      } else {
        ImageInputStream imageInputStream = ImageIO.createImageInputStream(inputStream);
        ImageReader imageReader = ImageIO.getImageReadersByFormatName("gif").next();
        imageReader.setInput(imageInputStream, false, false);
        int width = imageReader.getWidth(0);
        int height = imageReader.getHeight(0);
        int numImages = imageReader.getNumImages(true);
        BufferedImage bufferedImage = new BufferedImage(width, height, 2);
        Graphics2D graphics = bufferedImage.createGraphics();
        graphics.setBackground(new Color(0, 0, 0, 0));
        BufferedImage bufferedImage2 = null;
        for (int index = 0; index < numImages; index++) {
          IIOMetadata imageMetadata = imageReader.getImageMetadata(index);
          IIOMetadataNode iioMetadataNode =
              (IIOMetadataNode)
                  imageMetadata.getAsTree(imageMetadata.getNativeMetadataFormatName());
          IIOMetadataNode iioMetadataNode2 = iioMetadataNode;
          IIOMetadataNode length = GifLoader.getLength(iioMetadataNode, "GraphicControlExtension");
          iioMetadataNode2 = iioMetadataNode;
          IIOMetadataNode length2 = GifLoader.getLength(iioMetadataNode, "ImageDescriptor");
          String text2 = length != null ? length.getAttribute("disposalMethod") : "none";
          int intValue = 100;
          if (length != null) {
            try {
              intValue = Integer.parseInt(length.getAttribute("delayTime")) * 10;
            } catch (Exception failure) {
            }
          }
          if (intValue <= 0) {
            intValue = 100;
          }
          int intValue2;
          if (length2 != null) {
            String attribute = length2.getAttribute("imageLeftPosition");
            intValue2 = GifLoader.computeCount(attribute);
          } else {
            intValue2 = 0;
          }
          int intValue3 = intValue2;
          int intValue4;
          if (length2 != null) {
            String attribute2 = length2.getAttribute("imageTopPosition");
            intValue4 = GifLoader.computeCount(attribute2);
          } else {
            intValue4 = 0;
          }
          int intValue5 = intValue4;
          if ("restoreToPrevious".equals(text2)) {
            bufferedImage2 = GifLoader.getWidth(bufferedImage);
          }
          BufferedImage bufferedImage3 = imageReader.read(index);
          graphics.setComposite(AlphaComposite.SrcOver);
          graphics.drawImage(bufferedImage3, intValue3, intValue5, null);
          this.bufferedImages.add(GifLoader.getWidth(bufferedImage));
          this.integers.add(intValue);
          if ("restoreToBackgroundColor".equals(text2)) {
            graphics.setComposite(AlphaComposite.Clear);
            graphics.fillRect(
                intValue3, intValue5, bufferedImage3.getWidth(), bufferedImage3.getHeight());
          } else if ("restoreToPrevious".equals(text2) && bufferedImage2 != null) {
            graphics.setComposite(AlphaComposite.Src);
            graphics.drawImage(bufferedImage2, 0, 0, null);
          }
        }
        graphics.dispose();
        imageReader.dispose();
        imageInputStream.close();
        inputStream.close();
        this.loadPhase = GifLoader.LoadPhase.FRAMES_READY;
        this.scheduleGpuUploads();
      }
    }

    void clear() {
      GifLoader.ensureInitialized();
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null) {
        for (String id : this.strings) {
          try {
            Identifier id2 = Identifier.tryParse(id);
            if (id2 != null) {
              instance.getTextureManager().destroyTexture(id2);
            }
          } catch (Exception failure) {
          }
        }
      }
      this.gpuTextureViews.forEach(GpuTextureView::close);
      this.gpuTextures.forEach(GpuTexture::close);
      this.strings.clear();
      this.integersList.clear();
      this.gpuTextures.clear();
      this.gpuTextureViews.clear();
      this.bufferedImages.clear();
      this.integers.clear();
    }

    private void uploadSingleFrame(int commandSuggestionScroll) {
      GifLoader.ensureInitialized();
      try {
        if (commandSuggestionScroll >= this.bufferedImages.size()) {
          return;
        }
        BufferedImage bufferedImage = this.bufferedImages.get(commandSuggestionScroll);
        int width = bufferedImage.getWidth();
        int height = bufferedImage.getHeight();
        NativeImage source = new NativeImage(width, height, false);
        for (int index = 0; index < height; index++) {
          for (int index2 = 0; index2 < width; index2++) {
            source.setColorArgb(index2, index, bufferedImage.getRGB(index2, index));
          }
        }
        int andIncrement = GifLoader.ATOMIC_INTEGER.getAndIncrement();
        GpuDevice device = RenderSystem.getDevice();
        GpuTexture texture =
            device.createTexture(
                () -> "waterclient_gif_" + andIncrement,
                5,
                TextureFormat.RGBA8,
                width,
                height,
                1,
                1);
        RenderSystem.getDevice().createCommandEncoder().writeToTexture(texture, source);
        GpuTextureView textureView = RenderSystem.getDevice().createTextureView(texture);
        source.close();
        Identifier id = Identifier.of("waterclient", "gif/frame_" + andIncrement);
        MinecraftClient.getInstance()
            .getTextureManager()
            .registerTexture(id, new GifLoader.GifTexture(texture, textureView, width, height));
        this.strings.add(id.toString());
        this.integersList.add(this.integers.get(commandSuggestionScroll));
        this.gpuTextures.add(texture);
        this.gpuTextureViews.add(textureView);
        this.count = this.count + this.integers.get(commandSuggestionScroll);
      } catch (Exception failure) {
        failure.printStackTrace();
      }
    }

    private void scheduleGpuUploads() {
      GifLoader.ensureInitialized();
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null) {
        for (int index = 0; index < this.bufferedImages.size(); index++) {
          int commandSuggestionScroll = index;
          instance.execute(
              () -> {
                this.uploadSingleFrame(commandSuggestionScroll);
              });
        }
        instance.execute(
            () -> {
              this.bufferedImages.clear();
              this.loadPhase = GifLoader.LoadPhase.GPU_READY;
            });
      }
    }

    String getString() {
      GifLoader.ensureInitialized();
      if (this.strings.isEmpty()) {
        return null;
      }
      if (this.count == 0) {
        return this.strings.get(0);
      }
      long longValue = System.currentTimeMillis() % this.count;
      long longValue2 = 0L;
      for (int index = 0; index < this.strings.size(); index++) {
        if (longValue < (longValue2 += this.integersList.get(index).intValue())) {
          return this.strings.get(index);
        }
      }
      return this.strings.get(this.strings.size() - 1);
    }
  }

  public static final class GifTexture extends AbstractTexture {
    private final GpuTexture glTexture;
    private final GpuTextureView glTextureView;
    private final int count;
    private final int primaryCount;

    public GifTexture(
        GpuTexture glTexture2, GpuTextureView glTextureView2, int count2, int primaryCount2) {
      this.glTexture = glTexture2;
      this.glTextureView = glTextureView2;
      this.count = count2;
      this.primaryCount = primaryCount2;
    }

    public void load(ResourceManager resourceManager) {}

    @Override
    public GpuTextureView getGlTextureView() {
      return this.glTextureView;
    }

    @Override
    public GpuTexture getGlTexture() {
      return this.glTexture;
    }
  }

  public enum LoadPhase {
    IDLE,
    LOADING,
    FRAMES_READY,
    GPU_READY;
  }
}
