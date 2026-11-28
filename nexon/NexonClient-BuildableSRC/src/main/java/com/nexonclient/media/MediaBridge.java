package com.nexonclient.media;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.lang.ProcessBuilder.Redirect;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

public final class MediaBridge {
   private static final String SCRIPT = "/assets/nexonclient/media/media_bridge.ps1";
   private static final String LOADER = "$r=[System.IO.StreamReader]::new([Console]::OpenStandardInput());$s='';while(($l=$r.ReadLine()) -ne '#END' -and $l -ne $null){$s+=$l+[char]10};& ([scriptblock]::Create($s))";
   private Process process;
   private Writer input;

   public boolean isRunning() {
      return this.process != null && this.process.isAlive();
   }

   public void start(Consumer<String> onLine) {
      this.stop();

      try {
         try (InputStream in = MediaBridge.class.getResourceAsStream("/assets/nexonclient/media/media_bridge.ps1")) {
            if (in != null) {
               String script = new String(in.readAllBytes(), StandardCharsets.UTF_8);
               ProcessBuilder pb = new ProcessBuilder(
                  "powershell",
                  "-NoProfile",
                  "-NonInteractive",
                  "-Command",
                  "$r=[System.IO.StreamReader]::new([Console]::OpenStandardInput());$s='';while(($l=$r.ReadLine()) -ne '#END' -and $l -ne $null){$s+=$l+[char]10};& ([scriptblock]::Create($s))"
               );
               pb.redirectError(Redirect.DISCARD);
               Process p = pb.start();
               OutputStream os = p.getOutputStream();
               Writer w = new OutputStreamWriter(os, StandardCharsets.UTF_8);
               w.write(script.replace("\r\n", "\n"));
               w.write("\n#END\n");
               w.flush();
               this.process = p;
               this.input = w;
               Thread reader = new Thread(() -> read(p, onLine), "Nexon media bridge");
               reader.setDaemon(true);
               reader.start();
               return;
            }
         }
      } catch (Exception var11) {
         this.process = null;
         this.input = null;
      }
   }

   private static void read(Process p, Consumer<String> onLine) {
      String line;
      try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream(), StandardCharsets.UTF_8))) {
         while ((line = r.readLine()) != null) {
            line = line.trim();
            if (line.startsWith("{")) {
               onLine.accept(line);
            }
         }
      } catch (Exception var7) {
      }
   }

   public void send(String command) {
      Writer w = this.input;
      if (w != null) {
         try {
            w.write(command + "\n");
            w.flush();
         } catch (Exception var4) {
         }
      }
   }

   public void stop() {
      if (this.process != null) {
         this.process.destroy();
         this.process = null;
      }

      this.input = null;
   }
}
