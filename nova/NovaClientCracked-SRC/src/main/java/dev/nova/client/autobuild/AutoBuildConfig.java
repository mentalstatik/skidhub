package dev.nova.client.autobuild;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;

public class AutoBuildConfig {
   public String R = "config/autobuild/schematics";
   public String J = "/ah ";
   public String O = "/ah buy";
   public boolean I = true;
   public int N = 1500;
   public int H = 800;
   public boolean C = false;
   public int L = -1;
   public boolean A = true;
   public int S = 1;
   public int V = 3;
   public int E = 3;
   public int X = 200;
   public int K = 3;
   public int U = 66;
   public int D = 71;
   public int F = 5000;
   public int M = 800;
   public long B = 50000000L;
   public boolean W = false;
   public boolean Q = false;
   public boolean T = false;
   public String P = "NORMAL";
   public int Y = 5;
   public int Z = 3;
   public int G = 3;

   public static Path C() {
      return FabricLoader.getInstance().getGameDir().resolve("config/autobuild.json");
   }

   public static AutoBuildConfig A() {
      try {
         if (Files.exists(C())) {
            Gson var0 = new Gson();
            Object var1 = var0.fromJson(Files.readString(C()), AutoBuildConfig.class);
            if ((AutoBuildConfig)var1 != null) {
               return (AutoBuildConfig)var1;
            }
         }
      } catch (IOException var4) {
      }

      AutoBuildConfig var3 = new AutoBuildConfig();
      var3.B();
      return var3;
   }

   public void B() {
      try {
         Path var1 = Files.createDirectories(C().getParent());
         Path var2 = C();
         GsonBuilder var5 = new GsonBuilder();
         Path var3 = Files.writeString(var2, var5.setPrettyPrinting().create().toJson(this));
      } catch (IOException var6) {
      }
   }
}
