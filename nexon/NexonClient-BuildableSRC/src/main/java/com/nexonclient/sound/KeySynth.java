package com.nexonclient.sound;

import java.util.Random;

public final class KeySynth {
   public static final int RATE = 44100;
   public static final int TAKES = 8;

   private KeySynth() {
   }

   public static float[][][][] bank(KeySynth.Profile profile, long seed) {
      Random r = new Random(seed);
      KeySynth.Kind[] kinds = KeySynth.Kind.values();
      float[][][][] out = new float[kinds.length][2][8][];

      for (KeySynth.Kind k : kinds) {
         for (int t = 0; t < 8; t++) {
            out[k.ordinal()][0][t] = press(profile, k, r);
            out[k.ordinal()][1][t] = release(profile, k, r);
         }
      }

      return out;
   }

   private static double freqOf(KeySynth.Kind k) {
      return switch (k) {
         case ALPHA -> 1.0;
         case CTRL -> 0.9;
         case SHIFT -> 0.8;
         case ENTER -> 0.74;
         case SPACE -> 0.6;
      };
   }

   private static double sizeOf(KeySynth.Kind k) {
      return switch (k) {
         case ALPHA -> 1.0;
         case CTRL -> 1.12;
         case SHIFT -> 1.3;
         case ENTER -> 1.42;
         case SPACE -> 1.8;
      };
   }

   private static double rattleOf(KeySynth.Kind k) {
      return switch (k) {
         case ALPHA, CTRL -> 0.0;
         case SHIFT -> 0.35;
         case ENTER -> 0.45;
         case SPACE -> 0.7;
      };
   }

   private static double peakOf(KeySynth.Kind k) {
      return switch (k) {
         case ALPHA -> 0.55;
         case CTRL -> 0.56;
         case SHIFT -> 0.62;
         case ENTER -> 0.66;
         case SPACE -> 0.72;
      };
   }

   static float[] press(KeySynth.Profile p, KeySynth.Kind k, Random r) {
      double f = freqOf(k);
      double s = sizeOf(k);
      double rat = rattleOf(k);
      KeySynth.Take t = new KeySynth.Take(r, 0.34 * s + 0.03);
      switch (p) {
         case CREAMY:
            {
               t.swish(0.0, 9.0, 900.0, 0.035);
               double hitx = t.jitter(9.0, 0.8);
               t.noise(hitx, 1.1, KeySynth.Filter.LOW, 3200.0, 0.7, 0.28, 0.6);
               t.ring(hitx, 430.0 * f, 26.0 * s, 0.48, 0.05, 0.8);
               t.ring(hitx, 690.0 * f, 19.0 * s, 0.38, 0.0, 0.8);
               t.ring(hitx, 1080.0 * f, 12.0 * s, 0.22, 0.0, 0.8);
               t.ring(hitx, 1650.0 * f, 7.0 * s, 0.1, 0.0, 0.8);
               t.ring(hitx, 210.0 * Math.sqrt(f), 35.0 * s, 0.12, 0.0, 1.2);
               if (rat > 0.0) {
                  double st = hitx + t.jitter(4.0, 0.7);
                  t.noise(st, 2.0, KeySynth.Filter.LOW, 1500.0, 0.7, 0.1 * rat, 0.3);
                  t.ring(st, 380.0 * f, 18.0, 0.12 * rat, 0.0, 0.6);
               }
   
               t.tone(3600.0);
               break;
            }
         case THOCK:
            {
               double hitx = t.jitter(2.0, 0.6);
               t.noise(hitx, 1.5, KeySynth.Filter.LOW, 2600.0, 0.7, 0.4, 0.3);
               t.ring(hitx, 190.0 * f, 42.0 * s, 0.42, 0.12, 0.5);
               t.ring(hitx, 310.0 * f, 36.0 * s, 0.44, 0.06, 0.5);
               t.ring(hitx, 480.0 * f, 26.0 * s, 0.38, 0.0, 0.5);
               t.ring(hitx, 820.0 * f, 16.0 * s, 0.26, 0.0, 0.4);
               t.ring(hitx, 1350.0 * f, 8.0 * s, 0.1, 0.0, 0.3);
               t.ring(hitx, 115.0 * Math.sqrt(f), 50.0 * s, 0.14, 0.0, 1.5);
               if (rat > 0.0) {
                  double st = hitx + t.jitter(4.5, 0.8);
                  t.noise(st, 3.0, KeySynth.Filter.LOW, 1800.0, 0.7, 0.25 * rat, 0.3);
                  t.ring(st, 240.0 * f, 25.0, 0.2 * rat, 0.0, 0.4);
               }
   
               t.tone(4500.0);
               break;
            }
         case CLICKY:
            {
               t.noise(0.0, 3.0, KeySynth.Filter.BAND, 4200.0 * Math.pow(f, 0.15), 1.8, 1.0, 0.0);
               t.ring(0.0, 3300.0, 7.0, 0.45, 0.0, 0.0);
               t.ring(0.0, 5200.0, 4.0, 0.25, 0.0, 0.0);
               t.ring(0.0, 2400.0, 9.0, 0.2, 0.0, 0.0);
               double hit = t.jitter(9.5, 1.0);
               t.noise(hit, 1.8, KeySynth.Filter.LOW, 7000.0, 0.7, 0.45, 0.2);
               t.ring(hit, 1500.0 * f, 14.0 * s, 0.4, 0.0, 0.3);
               t.ring(hit, 2600.0 * f, 9.0 * s, 0.28, 0.0, 0.3);
               t.ring(hit, 720.0 * f, 20.0 * s, 0.22, 0.0, 0.4);
               t.ring(hit, 380.0 * f, 30.0 * s, 0.12 * s, 0.0, 0.6);
               t.ring(hit, 5400.0, 45.0, 0.025, 0.0, 0.0);
               if (rat > 0.0) {
                  double st = hit + t.jitter(5.5, 1.0);
                  t.noise(st, 2.5, KeySynth.Filter.BAND, 2800.0, 3.0, 0.5 * rat, 0.0);
                  t.ring(st, 1800.0, 6.0, 0.2 * rat, 0.0, 0.0);
                  t.ring(st, 2200.0, 30.0, 0.06 * rat, 0.0, 0.0);
               }
            }
      }

      return t.finish(peakOf(k));
   }

   static float[] release(KeySynth.Profile p, KeySynth.Kind k, Random r) {
      double f = freqOf(k);
      double s = sizeOf(k);
      double rat = rattleOf(k);
      KeySynth.Take t = new KeySynth.Take(r, 0.12 * s + 0.03);

      return t.finish(peakOf(k) * switch (p) {
         case CREAMY -> {
            t.noise(0.0, 0.8, KeySynth.Filter.LOW, 3500.0, 0.7, 0.12, 0.5);
            t.ring(0.0, 820.0 * f, 9.0 * s, 0.2, 0.0, 0.6);
            t.ring(0.0, 1300.0 * f, 6.0 * s, 0.12, 0.0, 0.6);
            if (rat > 0.0) {
               t.noise(t.jitter(3.0, 0.6), 1.5, KeySynth.Filter.LOW, 1600.0, 0.7, 0.06 * rat, 0.3);
            }

            t.tone(4000.0);
            yield 0.42;
         }
         case THOCK -> {
            t.noise(0.0, 1.0, KeySynth.Filter.LOW, 3000.0, 0.7, 0.14, 0.3);
            t.ring(0.0, 420.0 * f, 18.0 * s, 0.2, 0.0, 0.4);
            t.ring(0.0, 700.0 * f, 12.0 * s, 0.14, 0.0, 0.4);
            t.ring(0.0, 1150.0 * f, 6.0 * s, 0.06, 0.0, 0.3);
            if (rat > 0.0) {
               t.noise(t.jitter(3.0, 0.6), 3.0, KeySynth.Filter.LOW, 2000.0, 0.7, 0.12 * rat, 0.3);
            }

            t.tone(5000.0);
            yield 0.48;
         }
         default -> {
            t.noise(0.0, 2.5, KeySynth.Filter.BAND, 4600.0, 2.0, 0.55, 0.0);
            t.ring(0.0, 3600.0, 6.0, 0.3, 0.0, 0.0);
            double top = t.jitter(6.0, 0.8);
            t.noise(top, 1.0, KeySynth.Filter.LOW, 8000.0, 0.7, 0.2, 0.0);
            t.ring(top, 1900.0 * f, 8.0 * s, 0.22, 0.0, 0.2);
            t.ring(top, 3000.0 * f, 5.0 * s, 0.15, 0.0, 0.2);
            if (rat > 0.0) {
               t.noise(top + t.jitter(3.0, 0.6), 2.0, KeySynth.Filter.BAND, 3000.0, 2.5, 0.3 * rat, 0.0);
            }

            yield 0.6;
         }
      });
   }

   private static final class Biquad {
      final double b0;
      final double b1;
      final double b2;
      final double a1;
      final double a2;
      double x1;
      double x2;
      double y1;
      double y2;

      Biquad(double b0, double b1, double b2, double a0, double a1, double a2) {
         this.b0 = b0 / a0;
         this.b1 = b1 / a0;
         this.b2 = b2 / a0;
         this.a1 = a1 / a0;
         this.a2 = a2 / a0;
      }

      static KeySynth.Biquad lowpass(double hz, double q) {
         double w = (Math.PI * 2) * Math.min(hz, 19845.0) / 44100.0;
         double c = Math.cos(w);
         double alpha = Math.sin(w) / (2.0 * q);
         return new KeySynth.Biquad((1.0 - c) / 2.0, 1.0 - c, (1.0 - c) / 2.0, 1.0 + alpha, -2.0 * c, 1.0 - alpha);
      }

      static KeySynth.Biquad highpass(double hz, double q) {
         double w = (Math.PI * 2) * hz / 44100.0;
         double c = Math.cos(w);
         double alpha = Math.sin(w) / (2.0 * q);
         return new KeySynth.Biquad((1.0 + c) / 2.0, -(1.0 + c), (1.0 + c) / 2.0, 1.0 + alpha, -2.0 * c, 1.0 - alpha);
      }

      static KeySynth.Biquad bandpass(double hz, double q) {
         double w = (Math.PI * 2) * Math.min(hz, 19845.0) / 44100.0;
         double c = Math.cos(w);
         double alpha = Math.sin(w) / (2.0 * q);
         return new KeySynth.Biquad(alpha, 0.0, -alpha, 1.0 + alpha, -2.0 * c, 1.0 - alpha);
      }

      double step(double x) {
         double y = this.b0 * x + this.b1 * this.x1 + this.b2 * this.x2 - this.a1 * this.y1 - this.a2 * this.y2;
         this.x2 = this.x1;
         this.x1 = x;
         this.y2 = this.y1;
         this.y1 = y;
         return y;
      }
   }

   static enum Filter {
      LOW,
      BAND;
   }

   public static enum Kind {
      ALPHA,
      CTRL,
      SHIFT,
      ENTER,
      SPACE;
   }

   public static enum Profile {
      CREAMY,
      THOCK,
      CLICKY;
   }

   private static final class Take {
      final Random r;
      final double[] buf;
      final double pitch;
      final double decay;

      Take(Random r, double seconds) {
         this.r = r;
         this.buf = new double[(int)(seconds * 44100.0)];
         this.pitch = 1.0 + r.nextGaussian() * 0.022;
         this.decay = 1.0 + (r.nextDouble() - 0.5) * 0.2;
      }

      double jitter(double ms, double spread) {
         return Math.max(0.0, ms + (this.r.nextDouble() - 0.5) * 2.0 * spread);
      }

      private double vary(double amp) {
         return amp * (1.0 + (this.r.nextDouble() - 0.5) * 0.24);
      }

      void ring(double startMs, double hz, double decayMs, double amp, double glide, double attackMs) {
         int start = (int)(startMs * 44100.0 / 1000.0);
         double f0 = hz * this.pitch * (1.0 + this.r.nextGaussian() * 0.018);
         double tau = decayMs * this.decay * (1.0 + (this.r.nextDouble() - 0.5) * 0.16) / 1000.0 / 6.9;
         double a = this.vary(amp);
         int attack = Math.max(1, (int)(attackMs * 44100.0 / 1000.0));
         double phase = this.r.nextDouble() * Math.PI * 2.0;
         int len = Math.min(this.buf.length - start, (int)(tau * 7.5 * 44100.0));

         for (int i = 0; i < len; i++) {
            double time = i / 44100.0;
            double freq = f0 * (1.0 + glide * Math.exp(-time / 0.008));
            phase += (Math.PI * 2) * freq / 44100.0;
            double env = Math.exp(-time / tau);
            if (i < attack) {
               env *= 0.5 - 0.5 * Math.cos(Math.PI * i / attack);
            }

            this.buf[start + i] = this.buf[start + i] + a * env * Math.sin(phase);
         }
      }

      void noise(double startMs, double decayMs, KeySynth.Filter type, double hz, double q, double amp, double attackMs) {
         int start = (int)(startMs * 44100.0 / 1000.0);
         double tau = decayMs * this.decay / 1000.0 / 4.0;
         int len = Math.min(this.buf.length - start, (int)(tau * 9.0 * 44100.0) + 1);
         if (len > 0) {
            int attack = Math.max(1, (int)(attackMs * 44100.0 / 1000.0));
            KeySynth.Biquad bq = type == KeySynth.Filter.LOW ? KeySynth.Biquad.lowpass(hz * this.pitch, q) : KeySynth.Biquad.bandpass(hz * this.pitch, q);
            double a = this.vary(amp);

            for (int i = 0; i < len; i++) {
               double env = Math.exp(-(i / 44100.0) / tau);
               if (i < attack) {
                  env *= 0.5 - 0.5 * Math.cos(Math.PI * i / attack);
               }

               this.buf[start + i] = this.buf[start + i] + a * bq.step((this.r.nextDouble() * 2.0 - 1.0) * env);
            }
         }
      }

      void swish(double startMs, double lengthMs, double hz, double amp) {
         int start = (int)(startMs * 44100.0 / 1000.0);
         int len = Math.min(this.buf.length - start, (int)(lengthMs * 44100.0 / 1000.0));
         KeySynth.Biquad bq = KeySynth.Biquad.lowpass(hz, 0.7);
         double a = this.vary(amp);

         for (int i = 0; i < len; i++) {
            double env = Math.sin((Math.PI / 2) * i / len);
            this.buf[start + i] = this.buf[start + i] + a * bq.step((this.r.nextDouble() * 2.0 - 1.0) * env);
         }
      }

      void tone(double hz) {
         KeySynth.Biquad bq = KeySynth.Biquad.lowpass(hz, 0.6);

         for (int i = 0; i < this.buf.length; i++) {
            this.buf[i] = bq.step(this.buf[i]);
         }
      }

      float[] finish(double peak) {
         int n = this.buf.length;
         double[] wet = new double[n];
         int d1 = 136;
         int d2 = 321;
         KeySynth.Biquad dull = KeySynth.Biquad.lowpass(2500.0, 0.7);

         for (int i = 0; i < n; i++) {
            double v = (i >= d1 ? this.buf[i - d1] * 0.16 : 0.0) + (i >= d2 ? this.buf[i - d2] * 0.09 : 0.0);
            wet[i] = dull.step(v);
         }

         KeySynth.Biquad dc = KeySynth.Biquad.highpass(35.0, 0.7);
         double max = 1.0E-9;

         for (int i = 0; i < n; i++) {
            this.buf[i] = dc.step(this.buf[i] + wet[i]);
            max = Math.max(max, Math.abs(this.buf[i]));
         }

         int end = n;

         while (end > 1 && Math.abs(this.buf[end - 1]) < max * 0.0015) {
            end--;
         }

         int fade = Math.min(end, 176);
         float[] out = new float[end];
         double gain = peak / max * (1.0 + (this.r.nextDouble() - 0.5) * 0.1);

         for (int i = 0; i < end; i++) {
            double v = this.buf[i] * gain;
            int fromEnd = end - 1 - i;
            if (fromEnd < fade) {
               v *= (double)fromEnd / fade;
            }

            out[i] = (float)v;
         }

         return out;
      }
   }
}
