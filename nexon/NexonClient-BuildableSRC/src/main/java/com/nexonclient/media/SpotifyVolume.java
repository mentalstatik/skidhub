package com.nexonclient.media;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

public final class SpotifyVolume {
   private volatile float level = -1.0F;
   private volatile boolean supported = true;
   private final AtomicReference<Float> target = new AtomicReference<>();
   private volatile Thread worker;

   public void start() {
      if (this.supported && this.worker == null) {
         Thread t = new Thread(this::loop, "Nexon Spotify volume");
         t.setDaemon(true);
         this.worker = t;
         t.start();
      }
   }

   public void stop() {
      Thread t = this.worker;
      this.worker = null;
      this.level = -1.0F;
      if (t != null) {
         LockSupport.unpark(t);
      }
   }

   public void set(float v) {
      this.target.set(Math.max(0.0F, Math.min(1.0F, v)));
      Thread t = this.worker;
      if (t != null) {
         LockSupport.unpark(t);
      }
   }

   public float level() {
      return this.level;
   }

   public boolean available() {
      return this.level >= 0.0F;
   }

   private void loop() {
      Thread me = Thread.currentThread();
      SpotifyVolumeCom com = null;

      try {
         com = new SpotifyVolumeCom();
         long nextScan = 0L;
         long nextRead = 0L;

         while (this.worker == me) {
            long now = System.currentTimeMillis();
            if (now >= nextScan) {
               com.scan();
               nextScan = now + (com.found() ? 5000L : 2000L);
               if (!com.found()) {
                  this.level = -1.0F;
               }

               nextRead = 0L;
            }

            Float v = this.target.getAndSet(null);
            if (v != null) {
               if (com.found()) {
                  if (!com.set(v)) {
                     com.scan();
                     com.set(v);
                  }

                  this.level = v;
                  nextRead = now + 1500L;
               }
            } else {
               if (com.found() && now >= nextRead) {
                  float r = com.read();
                  if (r < 0.0F) {
                     nextScan = 0L;
                  } else {
                     this.level = r;
                  }

                  nextRead = now + 1000L;
               }

               LockSupport.parkNanos(250000000L);
            }
         }
      } catch (Throwable var19) {
         this.supported = false;
         this.level = -1.0F;
         System.out.println("[Nexon Client] Spotify volume unavailable: " + var19);
      } finally {
         if (com != null) {
            try {
               com.close();
            } catch (Throwable var18) {
            }
         }
      }
   }
}
