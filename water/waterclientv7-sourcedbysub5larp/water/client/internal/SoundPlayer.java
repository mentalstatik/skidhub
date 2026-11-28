package water.client.internal;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.DataLine;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.FloatControl.Type;
import javax.sound.sampled.Line;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class SoundPlayer {
  private static Clip clip = null;
  private static AudioInputStream audioInputStream;
  private static final List<Clip> CLIPS = new ArrayList<>();

  public static void playSound_mp3(String text, float floatValue, boolean flag) {
    if (clip != null && clip.isRunning()) {
      clip.stop();
    }
    try {
      clip = AudioSystem.getClip();
      InputStream inputStream =
          ProtectedResources.decode(
              ClientBootstrap.class.getResourceAsStream("/assets/waterclient/sound/mp3/" + text));
      BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
      AudioInputStream audioInputStream2 = AudioSystem.getAudioInputStream(bufferedInputStream);
      if (audioInputStream2 == null) {
        System.out.println("Sound not found!");
        return;
      }
      clip.open(audioInputStream2);
      clip.start();
      FloatControl floatControl = (FloatControl) clip.getControl(Type.MASTER_GAIN);
      float minimum = floatControl.getMinimum();
      float maximum = floatControl.getMaximum();
      float floatValue2 =
          (float) (minimum * (1.0 - floatValue / 100.0) + maximum * (floatValue / 100.0));
      floatControl.setValue(floatValue2);
      if (flag) {
        clip.addLineListener(
            lineEvent -> {
              if (lineEvent.getType() == javax.sound.sampled.LineEvent.Type.STOP) {
                clip.setFramePosition(0);
                clip.start();
              }
            });
      }
    } catch (Exception failure) {
      failure.printStackTrace();
    }
  }

  public static void playSound_wav(String text) {
    CLIPS.stream()
        .filter(Objects::nonNull)
        .filter(clip2 -> clip2.isOpen())
        .filter(clip3 -> !clip3.isRunning())
        .forEach(Line::close);
    CLIPS.stream()
        .filter(Objects::nonNull)
        .filter(clip4 -> !clip4.isOpen() || !clip4.isRunning())
        .forEach(DataLine::stop);
    CLIPS.stream()
        .filter(Objects::nonNull)
        .collect(Collectors.toList())
        .forEach(
            clip5 -> {
              if (!clip5.isRunning()) {
                CLIPS.remove(clip5);
              }
            });
    try {
      String text2 = "/assets/waterclient/sound/wav/" + text + ".wav";
      InputStream inputStream =
          ProtectedResources.decode(SoundPlayer.class.getResourceAsStream(text2));
      BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
      audioInputStream = AudioSystem.getAudioInputStream(bufferedInputStream);
    } catch (Exception failure) {
      failure.printStackTrace();
    }
    if (audioInputStream != null) {
      try {
        CLIPS.add(AudioSystem.getClip());
      } catch (Exception failure2) {
        failure2.printStackTrace();
      }
      CLIPS.stream()
          .filter(Objects::nonNull)
          .filter(clip6 -> !clip6.isOpen())
          .forEach(
              clip7 -> {
                try {
                  clip7.open(audioInputStream);
                } catch (Exception failure3) {
                  failure3.printStackTrace();
                }
              });
      CLIPS.stream()
          .filter(Objects::nonNull)
          .filter(Line::isOpen)
          .forEach(
              clip8 -> {
                FloatControl floatControl = (FloatControl) clip8.getControl(Type.MASTER_GAIN);
                floatControl.setValue((float) (Math.log(0.35F) / Math.log(10.0) * 20.0));
              });
      CLIPS.stream()
          .filter(Objects::nonNull)
          .filter(Line::isOpen)
          .filter(clip9 -> !clip9.isRunning())
          .forEach(DataLine::start);
    }
  }
}
