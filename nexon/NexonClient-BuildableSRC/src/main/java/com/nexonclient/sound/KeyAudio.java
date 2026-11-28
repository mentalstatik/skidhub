package com.nexonclient.sound;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.SourceDataLine;

public final class KeyAudio {
   private static final int RATE = 44100;
   private static final int CHUNK = 256;
   private static final int AHEAD = 768;
   private static final int MAX_VOICES = 32;
   private static final ConcurrentLinkedQueue<KeyAudio.Voice> incoming = new ConcurrentLinkedQueue<>();
   private static volatile boolean running;
   private static Thread thread;
   private static volatile String error;
   private static volatile int generation;

   private KeyAudio() {
   }

   public static String error() {
      return error;
   }

   public static boolean isRunning() {
      return running;
   }

   public static void play(float[] data, float gain, float pan, float pitch) {
      if (running && data != null && data.length != 0 && !(gain <= 0.0F)) {
         incoming.add(new KeyAudio.Voice(data, gain, Math.max(-1.0F, Math.min(1.0F, pan)), pitch));
      }
   }

   public static synchronized void start() {
      if (!running) {
         error = null;
         running = true;
         int gen = ++generation;
         thread = new Thread(() -> run(gen), "nexon-key-audio");
         thread.setDaemon(true);
         thread.setPriority(10);
         thread.start();
      }
   }

   public static synchronized void stop() {
      running = false;
      if (thread != null) {
         thread.interrupt();
         thread = null;
      }

      incoming.clear();
   }

   private static void run(int gen) {
      AudioFormat fmt = new AudioFormat(44100.0F, 16, 2, true, false);

      SourceDataLine line;
      try {
         line = AudioSystem.getSourceDataLine(fmt);

         try {
            line.open(fmt, 8192);
         } catch (Exception var29) {
            line.open(fmt);
         }

         line.start();
      } catch (Throwable var30) {
         error = "No audio output available (" + var30.getClass().getSimpleName() + ")";
         if (gen == generation) {
            running = false;
         }

         return;
      }

      List<KeyAudio.Voice> voices = new ArrayList<>();
      float[] mixL = new float[256];
      float[] mixR = new float[256];
      byte[] out = new byte[1024];
      int bufferBytes = line.getBufferSize();

      try {
         while (running && gen == generation) {
            while (running && gen == generation && bufferBytes - line.available() > 3072) {
               Thread.sleep(1L);
            }

            KeyAudio.Voice v;
            while ((v = incoming.poll()) != null) {
               if (voices.size() >= 32) {
                  voices.remove(0);
               }

               voices.add(v);
            }

            Arrays.fill(mixL, 0.0F);
            Arrays.fill(mixR, 0.0F);

            for (int vi = voices.size() - 1; vi >= 0; vi--) {
               KeyAudio.Voice voice = voices.get(vi);
               float[] d = voice.data;

               for (int i = 0; i < 256; i++) {
                  int idx = (int)voice.pos;
                  if (idx + 1 >= d.length) {
                     voice.pos = d.length;
                     break;
                  }

                  double frac = voice.pos - idx;
                  float s = (float)(d[idx] + (d[idx + 1] - d[idx]) * frac);
                  mixL[i] += s * voice.gainL;
                  mixR[i] += s * voice.gainR;
                  voice.pos = voice.pos + voice.step;
               }

               if (voice.pos >= d.length - 1) {
                  voices.remove(vi);
               }
            }

            for (int i = 0; i < 256; i++) {
               short l = toShort(mixL[i]);
               short r = toShort(mixR[i]);
               out[i * 4] = (byte)l;
               out[i * 4 + 1] = (byte)(l >> 8);
               out[i * 4 + 2] = (byte)r;
               out[i * 4 + 3] = (byte)(r >> 8);
            }

            line.write(out, 0, out.length);
         }
      } catch (InterruptedException var31) {
      } catch (Throwable var32) {
         error = "Audio stopped (" + var32.getClass().getSimpleName() + ")";
      } finally {
         if (gen == generation) {
            running = false;
         }

         try {
            line.stop();
            line.close();
         } catch (Throwable var28) {
         }
      }
   }

   private static short toShort(float x) {
      float a = Math.abs(x);
      if (a > 0.8F) {
         x = Math.signum(x) * (0.8F + 0.2F * (float)Math.tanh((a - 0.8F) / 0.2F));
      }

      return (short)Math.round(Math.max(-1.0F, Math.min(1.0F, x)) * 32767.0F);
   }

   private static final class Voice {
      final float[] data;
      final float gainL;
      final float gainR;
      final float step;
      double pos;

      Voice(float[] data, float gain, float pan, float step) {
         this.data = data;
         double angle = (pan + 1.0) * Math.PI / 4.0;
         this.gainL = (float)(gain * Math.cos(angle) * Math.sqrt(2.0));
         this.gainR = (float)(gain * Math.sin(angle) * Math.sqrt(2.0));
         this.step = step;
      }
   }
}
