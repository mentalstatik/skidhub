package dev.nova.client.overlay;
import java.io.InputStream;
import java.lang.invoke.CallSite;
import java.net.URL;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.attribute.FileAttribute;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.rigging.BaccaratRig;
import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.DispenserRoles;
import dev.nova.client.module.rigging.FiftyFiftyRig;
import dev.nova.client.module.rigging.FortyFiveRig;
import dev.nova.client.module.rigging.PaperWinnerTracker;
import dev.nova.client.module.rigging.RussianRouletteRig;
import dev.nova.client.platform.WindowsTaskbarOverlay;
import dev.nova.client.screen.theme.NovaTheme;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.LayoutManager;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Window;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class SwingOverlayBridge {
   private static final String C = "Segoe UI Variable Text";
   private static final String[] A;
   private static final Path Q = FabricLoader.getInstance().getConfigDir().resolve("core-rigs-external-window.properties");
   private static final AtomicReference<SwingOverlayBridge.KeybindOption> R;
   private static final AtomicReference<Map<String, String>> M;
   private static final AtomicReference<Map<String, String>> S;
   private static final AtomicReference<String> G;
   private static volatile JLabel B;
   private static final AtomicBoolean F;
   private static final List<Runnable> D;
   private static volatile JFrame J;
   private static volatile SwingOverlayBridge.MainPanel H;
   private static volatile String P = "Settings";
   private static volatile String external = "external";
   private static volatile SwingOverlayBridge.OpenLocation I = SwingOverlayBridge.OpenLocation.EXTERNAL;
   private static volatile boolean E;
   private static volatile int N = Integer.MIN_VALUE;
   private static volatile int L = Integer.MIN_VALUE;
   private static volatile int width = 820;
   private static volatile int height = 500;
   private static Timer K;

   private SwingOverlayBridge() {
   }

   public static String I() {
      M();
      SwingUtilities.invokeLater(() -> {
         Timer var0 = new Timer(500, var0x -> {
            if (J != null && J.isDisplayable()) {
               J.setState(0);
               JFrame var2 = J;
               WindowsTaskbarOverlay.C(J);
               var2.setVisible(true);
               J.toFront();
               J.requestFocus();
               System.out.println("[ExternalCoreRigs] focused existing window");
            } else {
               try {
                  A();
               } catch (Throwable var3) {
                  System.err.println("[ExternalCoreRigs] Failed to open external Core Rigs window");
                  var3.printStackTrace();
               }
            }
         });
         var0.setRepeats(false);
         var0.start();
      });
      external = "external";
      L();
      return "Nova Rigs opened";
   }

   public static boolean A(MinecraftClient var0) {
      D();
      String var1 = I();
      return true;
   }

   public static boolean F() {
      return true;
   }

   public static String C() {
      String var0;
      if (F()) {
         var0 = "External window";
      } else {
         var0 = "In-game screen";
      }

      return var0;
   }

   public static String K() {
      I = SwingOverlayBridge.OpenLocation.EXTERNAL;
      external = "external";
      L();
      return "Nova Rigs location: " + C();
   }

   private static void D() {
      try {
         CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
         if (var0 == null || var0.ì() != var0.s()) {
            return;
         }

         Field var1 = dev.nova.client.loader.MappedReflection.getDeclaredField(CasinoRiggerClient.class, "openExternalOverlayWasDown");
         var1.setAccessible(true);
         var1.setBoolean(var0, true);
      } catch (Throwable var3) {
         System.err.println("[ExternalCoreRigs] Could not suppress same-key status overlay: " + var3);
      }
   }

   public static void M() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null && F.compareAndSet(false, true)) {
         var0.execute(() -> {
            label22: {
               label21: {
                  try {
                     try {
                        R.set(O());
                        break label21;
                     } catch (Throwable var2) {
                        System.err.println("[ExternalCoreRigs] Snapshot failed: " + var2);
                     }
                  } catch (Throwable var3) {
                     F.set(false);
                     throw var3;
                  }

                  F.set(false);
                  break label22;
               }

               F.set(false);
            }

            SwingUtilities.invokeLater(() -> D.forEach(Runnable::run));
         });
      }
   }

   private static void B(Runnable var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 == null) {
         F("Minecraft unavailable");
      } else {
         var1.execute(() -> {
            try {
               var0.run();
            } catch (Throwable var2) {
               System.err.println("[ExternalCoreRigs] Client action failed");
               var2.printStackTrace();
               F("Action failed — check latest.log");
            }

            M();
         });
      }
   }

   private static void F(String var0) {
      G.set(var0);
      SwingUtilities.invokeLater(() -> {
         if (B != null) {
            B.setText("●  " + var0);
            B.setToolTipText(var0);
            B.repaint();
         }
      });
   }

   private static SwingOverlayBridge.KeybindOption O() {
      CasinoRiggerClient var1 = CasinoRiggerClient.getInstance();
      if (var1 == null) {
         return SwingOverlayBridge.KeybindOption.Z;
      }

      PaperWinnerTracker var2 = PaperWinnerTracker.I();
      FiftyFiftyRig var3 = FiftyFiftyRig.D();
      DispenserRoles var4 = DispenserRoles.A();
      BaccaratRig var5 = BaccaratRig.D();
      RussianRouletteRig var6 = RussianRouletteRig.D();
      BlackjackRig var7 = BlackjackRig.R();
      HashMap var8 = new HashMap();
      Object var12 = var8.put("paper", D(var1.C(var1.E())));
      Object var13 = var8.put("paper_side", D(var1.C(var1.È())));
      Object var14 = var8.put("fifty", D(var1.C(var1.æ())));
      Object var15 = var8.put("fifty_side", D(var1.C(var1.È())));
      Object var16 = var8.put("fifty_move", D(var1.C(var1.ù())));
      Object var17 = var8.put("russian", D(var1.C(var1.W())));
      Object var18 = var8.put("forty", D(var1.C(var1.µ())));
      Object var19 = var8.put("forty_side", D(var1.C(var1.Ö())));
      Object var20 = var8.put("blackjack", D(var1.C(var1.Ê())));
      Object var21 = var8.put("baccarat", D(var1.C(var1.h())));
      Object var22 = var8.put("blackjack_clear", D(var1.C(var1.Æ())));
      Object var23 = var8.put("fake_pay", D(var1.C(var1.G())));
      Object var24 = var8.put("fake_skelly", D(var1.C(var1.x())));

      for (int var9 = 1; var9 <= 10; var9++) {
         int var0 = var1.N(var9);
         int var10 = var1.c(var9);
         String var47 = "force_" + var9;
         String var58;
         if (var10 < 0) {
            String var51 = var1.C(var0);
            var58 = D(var51);
         } else {
            String var52 = var1.C(var10);
            String var53 = D(var52);
            String var59 = var1.C(var0);
            String var60 = D(var59);
            var58 = var53 + "+" + var60;
         }

         Object var25 = var8.put(var47, var58);
      }

      M.set(Map.copyOf(var8));
      HashMap var70 = new HashMap();
      Object var26 = var70.put("paper_host_suffix", var2.K());
      Object var27 = var70.put("paper_viewer_suffix", var2.F());
      Object var28 = var70.put("blackjack_pending", var6.G());
      Object var29 = var70.put("blackjack_templates", var7.B(false) + "/9");
      Object var30 = var70.put("baccarat_pending", FortyFiveRig.E().F());
      Object var31 = var70.put("baccarat_templates", var7.B(true) + "/9");
      Object var32 = var70.put("paper_left", String.valueOf(var2.K));
      Object var33 = var70.put("paper_right", String.valueOf(var2.I));

      for (int var69 = 0; var69 < 9; var69++) {
         String var49 = "paper_host_" + var69;
         Item var54 = var2.A(true, var69);
         String var55 = String.valueOf(var54);
         Object var45 = var70.put(var49, var55);
         String var50 = "paper_viewer_" + var69;
         Item var56 = var2.A(false, var69);
         String var57 = String.valueOf(var56);
         Object var46 = var70.put(var50, var57);
      }

      Object var34 = var70.put("fifty_left", String.valueOf(var3.M));
      Object var35 = var70.put("fifty_right", String.valueOf(var3.K));
      Object var36 = var70.put("russian_trigger", String.valueOf(var5.G));
      Object var37 = var70.put("russian_normal", String.valueOf(var5.F));
      Object var38 = var70.put("forty_first", String.valueOf(var4.K));
      Object var39 = var70.put("forty_second", String.valueOf(var4.L));
      Object var40 = var70.put("forty_middle", String.valueOf(var4.B));
      S.set(Map.copyOf(var70));
      ArrayList var71 = new ArrayList();
      Iterator var11 = var1.F().iterator();

      while (true) {
         boolean var41 = var11.hasNext();
         if (!var41) {
            boolean var61 = var2.J;
            boolean var62 = var2.D;
            boolean var63 = var3.L;
            boolean var64 = var3.E;
            boolean var65 = var5.H;
            boolean var66 = var5.B;
            boolean var67 = var4.I;
            String var68 = var4.E.A;
            return new SwingOverlayBridge.KeybindOption(
               NovaSettings.getThemeIndex2(),
               var1.z(),
               var1.À(),
               var1.B(),
               var1.Î(),
               var71,
               D(var1.C(var1.ì())),
               D(var1.C(var1.s())),
               D(var1.C(var1.A())),
               D(var1.C(var1.C())),
               D(var1.C(var1.S())),
               D(var1.C(var1.Ó())),
               var61,
               var62,
               var2.A(),
               var2.G(),
               var63,
               var64,
               var65,
               var66,
               var67,
               var68,
               var1.¤(),
               var1.j(),
               var1.ï()
            );
         }

         Object var42 = var11.next();
         String var48 = ((CasinoRiggerClient.Profile)var42).name;
         boolean var43 = var71.add(var48);
      }
   }

   private static void A() {
      JFrame var0 = new JFrame("Nova Rigs");
      J = var0;
      J.setUndecorated(true);
      JFrame var5 = J;
      Color var14 = new Color(0, 0, 0, 0);
      var5.setBackground(var14);
      J.setDefaultCloseOperation(2);
      JFrame var6 = J;
      Dimension var15 = new Dimension(760, 460);
      var6.setMinimumSize(var15);
      J.setSize(820, 500);
      if (N == Integer.MIN_VALUE) {
         J.setLocationRelativeTo(null);
      } else {
         J.setLocation(N, L);
      }

      J.setAlwaysOnTop(E);
      Image var1 = N();
      if (var1 != null) {
         J.setIconImage(var1);
      }

      SwingOverlayBridge.MainPanel var7 = new SwingOverlayBridge.MainPanel();
      H = var7;
      List<Runnable> var8 = D;
      SwingOverlayBridge.MainPanel var16 = H;
      Object var20 = Objects.requireNonNull(H);
      boolean var9 = var8.add(var16::recoveredHelper);
      J.setContentPane(H);
      MouseAdapter var2 = new MouseAdapter() {
         private Point A;

         @Override
         public void mousePressed(MouseEvent var1) {
            if (var1.getY() < 82) {
               this.A = var1.getPoint();
            }
         }

         @Override
         public void mouseDragged(MouseEvent var1) {
            if (this.A != null) {
               Point var2x = var1.getLocationOnScreen();
               SwingOverlayBridge.J.setLocation(var2x.x - this.A.x, var2x.y - this.A.y);
            }
         }

         @Override
         public void mouseReleased(MouseEvent var1) {
            this.A = null;
         }
      };
      H.addMouseListener(var2);
      H.addMouseMotionListener(var2);
      JFrame var10 = J;
      WindowAdapter var17 = new WindowAdapter() {
         @Override
         public void windowClosed(WindowEvent var1) {
            if (SwingOverlayBridge.K != null) {
               SwingOverlayBridge.K.stop();
            }

            SwingOverlayBridge.D.clear();
            SwingOverlayBridge.A(SwingOverlayBridge.J);
            SwingOverlayBridge.H = null;
            SwingOverlayBridge.J = null;
         }
      };
      var10.addWindowListener(var17);
      JFrame var11 = J;
      ComponentAdapter var18 = new ComponentAdapter() {
         @Override
         public void componentMoved(ComponentEvent var1) {
            SwingOverlayBridge.A(SwingOverlayBridge.J);
         }

         @Override
         public void componentResized(ComponentEvent var1) {
            SwingOverlayBridge.A(SwingOverlayBridge.J);
         }
      };
      var11.addComponentListener(var18);
      Timer var12 = new Timer(120, var0x -> M());
      K = var12;
      K.setCoalesce(true);
      K.start();

      try {
         J.setOpacity(0.0F);
      } catch (Throwable var21) {
      }

      JFrame var19 = J;
      WindowsTaskbarOverlay.C(J);
      var19.setVisible(true);
      Timer var3 = new Timer(15, null);
      float[] var4 = new float[]{0.0F};
      var3.addActionListener(var1x -> {
         float var4x = var4[0];
         var4[0] = Math.min(1.0F, var4x + 0.085F);

         try {
            float var3x = var4[0];
            J.setOpacity(var3x);
         } catch (Throwable var5x) {
         }

         if (var4[0] >= 1.0F) {
            ((Timer)var1x.getSource()).stop();
         }
      });
      var3.start();
      J.toFront();
      System.out.println("[ExternalCoreRigs] created window");
      M();
   }

    private static Image N() {
        try {
            Image image;
            URL uRL = SwingOverlayBridge.class.getResource("/assets/nova/nc-logo-mark.png");
            if (uRL == null) {
                uRL = SwingOverlayBridge.class.getResource("/assets/casinorigger/core_logo.png");
            }
            if (uRL == null) {
                image = null;
            } else {
                ImageIcon imageIcon = new ImageIcon(uRL);
                image = imageIcon.getImage();
            }
            return image;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

   private static Item E() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      Item var1;
      if (var0 != null && var0.player != null) {
         var1 = var0.player.getMainHandStack().getItem();
      } else {
         var1 = null;
      }

      return var1;
   }

   private static void B(String var0) {
      B(() -> {
         Item var1 = E();
         if (var1 != null && var1 != Items.AIR) {
            switch (var0) {
               case "paper_left":
                  PaperWinnerTracker.I().K = var1;
                  break;
               case "paper_right":
                  PaperWinnerTracker.I().I = var1;
                  break;
               case "fifty_left":
                  FiftyFiftyRig.D().M = var1;
                  break;
               case "fifty_right":
                  FiftyFiftyRig.D().K = var1;
                  break;
               case "russian_trigger":
                  BaccaratRig.D().G = var1;
                  break;
               case "russian_normal":
                  BaccaratRig.D().F = var1;
                  break;
               case "forty_first":
                  DispenserRoles.A().K = var1;
                  break;
               case "forty_second":
                  DispenserRoles.A().L = var1;
                  break;
               case "forty_middle":
                  DispenserRoles.A().B = var1;
                  break;
               default:
                  F("Unknown item target");
                  return;
            }

            CasinoRiggerClient.getInstance().þ();
            F("Item saved");
         } else {
            F("Hold an item first");
         }
      });
   }

   private static void B(boolean var0, int var1) {
      B(() -> {
         Item var2 = E();
         if (var2 != null && var2 != Items.AIR) {
            PaperWinnerTracker.I().A(var0, var1, var2);
            CasinoRiggerClient.getInstance().þ();
            String var3;
            if (var0) {
               var3 = "Host";
            } else {
               var3 = "Viewer";
            }

            F(var3 + " slot " + (var1 + 1) + " saved");
         } else {
            F("Hold an item first");
         }
      });
   }

   private static void D(boolean var0) {
      B(() -> {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null) {
            int var2 = 0;

            for (int var3 = 0; var3 < 9; var3++) {
               ClientPlayerEntity var6 = var1.player;
               PlayerInventory var7 = var6.getInventory();
               ItemStack var5 = var7.getStack(var3);
               if (var5 != null) {
                  boolean var8 = var5.isEmpty();
                  if (!var8) {
                     Item var4 = var5.getItem();
                     Item var10 = Items.AIR;
                     if (var4 != var10) {
                        PaperWinnerTracker var9 = PaperWinnerTracker.I();
                        var9.A(var0, var3, var4);
                        var2++;
                     }
                  }
               }
            }

            CasinoRiggerClient.getInstance().þ();
            String var11;
            if (var0) {
               var11 = "Host";
            } else {
               var11 = "Viewer";
            }

            F("Imported " + var2 + " " + var11 + " hotbar items");
         } else {
            F("Join a world before importing");
         }
      });
   }

   private static void A(boolean var0) {
      B(() -> {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3 != null && var3.player != null) {
            int[] var4 = new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10};
            BlackjackRig var5 = BlackjackRig.R();
            int var6 = 0;

            for (int var2 = 0; var2 < var4.length; var2++) {
               ClientPlayerEntity var13 = var3.player;
               PlayerInventory var14 = var13.getInventory();
               ItemStack var27 = var14.getStack(var2);
               MapIdComponent var18;
               if (var27 == null) {
                  var18 = null;
               } else {
                  ComponentMap var16 = var27.getComponents();
                  ComponentType var26 = DataComponentTypes.MAP_ID;
                  Object var17 = var16.get(var26);
                  var18 = (MapIdComponent)var17;
               }

               if (var27 != null) {
                  Item var24 = Items.FILLED_MAP;
                  boolean var15 = var27.isOf(var24);
                  if (var15 && var18 != null) {
                     int var25 = var4[var2];
                     var5.A(var25, var18, var0);
                     var6++;
                  }
               }
            }

            if (var6 > 0) {
               var5.Y();

               for (int var28 = 0; var28 < var4.length; var28++) {
                  ClientPlayerEntity var7 = var3.player;
                  PlayerInventory var8 = var7.getInventory();
                  ItemStack var1 = var8.getStack(var28);
                  MapIdComponent var9;
                  if (var1 == null) {
                     var9 = null;
                  } else {
                     ComponentMap var11 = var1.getComponents();
                     ComponentType var22 = DataComponentTypes.MAP_ID;
                     Object var12 = var11.get(var22);
                     var9 = (MapIdComponent)var12;
                  }

                  if (var1 != null) {
                     Item var20 = Items.FILLED_MAP;
                     boolean var10 = var1.isOf(var20);
                     if (var10 && var9 != null) {
                        int var21 = var4[var28];
                        var5.A(var21, var9, var0);
                     }
                  }
               }

               CasinoRiggerClient.getInstance().þ();
            }

            String var19;
            if (var6 > 0) {
               String var23;
               if (var0) {
                  var23 = "Baccarat";
               } else {
                  var23 = "Blackjack";
               }

               var19 = "Imported " + var6 + " " + var23 + " maps";
            } else {
               var19 = "No filled maps found in hotbar";
            }

            F(var19);
         } else {
            F("Join a world before importing");
         }
      });
   }

   private static Color A(Color var0, Color var1, float var2) {
      float var7 = Math.max(0.0F, Math.min(1.0F, var2));
      int var4 = var0.getRed();
      int var5 = var0.getGreen();
      int var6 = var0.getBlue();
      return new Color(
         (int)(var4 + (var1.getRed() - var0.getRed()) * var7),
         (int)(var5 + (var1.getGreen() - var0.getGreen()) * var7),
         (int)(var6 + (var1.getBlue() - var0.getBlue()) * var7)
      );
   }

   private static Color A(Color var0, int var1) {
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), Math.max(0, Math.min(255, var1)));
   }

   private static String C(String var0) {
      switch (var0) {
         case "Settings":
            return "Configure Nova Rigs to match your playstyle";
         case "Profiles":
            return "Save and switch complete rig setups";
         case "Paper":
            return "Paper rig controls";
         case "50/50":
            return "50/50 rig controls";
         case "Russian":
            return "Russian roulette controls";
         case "45/45/10":
            return "45/45/10 rig controls";
         default:
            return "Blackjack rig controls";
      }
   }

   private static String D(String var0) {
      return var0 == null ? "" : var0.replace("Mouse ", "MB").replace("Mouse", "MB");
   }

   private static String A(int var0) {
      return NovaTheme.B(var0);
   }

   private static void A(JFrame var0) {
      if (var0 != null && var0.isDisplayable()) {
         N = var0.getX();
         L = var0.getY();
         width = var0.getWidth();
         height = var0.getHeight();
         L();
      }
   }

    private static synchronized void G() {
        try {
            Properties properties = new Properties();
            if (Files.exists(Q, new LinkOption[0])) {
                try (InputStream inputStream = Files.newInputStream(Q, new OpenOption[0]);){
                    properties.load(inputStream);
                }
            }
            N = Integer.parseInt(properties.getProperty("x", String.valueOf(Integer.MIN_VALUE)));
            L = Integer.parseInt(properties.getProperty("y", String.valueOf(Integer.MIN_VALUE)));
            width = Integer.parseInt(properties.getProperty("width", "820"));
            height = Integer.parseInt(properties.getProperty("height", "500"));
            E = Boolean.parseBoolean(properties.getProperty("alwaysOnTop", "false"));
            String string = P = properties.getProperty("selectedTab", "Settings");
            if (!Arrays.asList(A).contains(string)) {
                P = "Settings";
            }
            external = properties.getProperty("lastUsed", "external");
            I = OpenLocation.valueOf(properties.getProperty("openTarget", "EXTERNAL"));
            return;
        }
        catch (Exception exception) {
            System.err.println("[ExternalCoreRigs] Could not load window preferences: " + String.valueOf(exception));
        }
    }

   private static synchronized void L() {
      try {
         if (Q.getParent() != null) {
            Path var4 = Files.createDirectories(Q.getParent());
         }
      } catch (Exception var18) {
         System.err.println("[ExternalCoreRigs] Could not save window preferences: " + var18);
         return;
      }

      Throwable var2;
      try {
         label67: {
            Properties var0 = new Properties();
            Object var5 = var0.setProperty("x", String.valueOf(N));
            Object var6 = var0.setProperty("y", String.valueOf(L));
            Object var7 = var0.setProperty("width", String.valueOf(width));
            Object var8 = var0.setProperty("height", String.valueOf(height));
            Object var9 = var0.setProperty("alwaysOnTop", String.valueOf(E));
            Object var10 = var0.setProperty("selectedTab", P);
            Object var11 = var0.setProperty("lastUsed", external);
            Object var12 = var0.setProperty("openTarget", I.name());
            OutputStream var1 = Files.newOutputStream(Q);

            try {
               var0.store(var1, "Nova Client external window preferences");
            } catch (Throwable var16) {
               var2 = var16;
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var14) {
                     var16.addSuppressed(var14);
                  }
               }
               break label67;
            }

            if (var1 != null) {
               var1.close();
            }

            return;
         }
      } catch (Exception var17) {
         System.err.println("[ExternalCoreRigs] Could not save window preferences: " + var17);
         return;
      }

      try {
         throw dev.nova.client.util.ReconstructedExceptions.rethrow(var2);
      } catch (Exception var15) {
         System.err.println("[ExternalCoreRigs] Could not save window preferences: " + var15);
      }
   }

   static {
      String[] var0 = new String[]{"Settings", "Profiles", "Paper", "50/50", "Russian", "45/45/10", "Black jack"};
      A = var0;
      AtomicReference var1 = new AtomicReference();
      R = var1;
      AtomicReference var2 = new AtomicReference<>(Map.of());
      M = var2;
      AtomicReference var3 = new AtomicReference<>(Map.of());
      S = var3;
      AtomicReference var4 = new AtomicReference<>("Client ready");
      G = var4;
      AtomicBoolean var5 = new AtomicBoolean();
      F = var5;
      CopyOnWriteArrayList var6 = new CopyOnWriteArrayList();
      D = var6;
      G();
   }

   private static final class ActionButton extends JButton {
      private boolean C;
      private float A;
      private final Timer B;

      public ActionButton(boolean var1) {
         this.C = var1;
         float var2;
         if (var1) {
            var2 = 1.0F;
         } else {
            var2 = 0.0F;
         }

         this.A = var2;
         Dimension var3 = new Dimension(38, 20);
         this.setPreferredSize(var3);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setOpaque(false);
         Cursor var4 = new Cursor(12);
         this.setCursor(var4);
         Timer var5 = new Timer(16, var1x -> {
            float var2x;
            if (this.C) {
               var2x = 1.0F;
            } else {
               var2x = 0.0F;
            }

            this.A = this.A + (var2x - this.A) * 0.28F;
            if (Math.abs(var2x - this.A) < 0.015F) {
               this.A = var2x;
               ((Timer)var1x.getSource()).stop();
            }

            this.repaint();
         });
         this.B = var5;
         this.addActionListener(var1x -> {
            boolean var2x;
            if (!this.C) {
               var2x = true;
            } else {
               var2x = false;
            }

            this.C = var2x;
            this.B.start();
         });
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var5 = var1.create();
         ((Graphics2D)var5).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var6;
         if (SwingOverlayBridge.R.get() == null) {
            var6 = 0;
         } else {
            var6 = SwingOverlayBridge.R.get().W;
         }

         SwingOverlayBridge.OverlayTheme var2 = SwingOverlayBridge.OverlayTheme.A(var6);
         Color var3 = new Color(38, 46, 58);
         Color var4 = SwingOverlayBridge.A(var3, var2.I, this.A);
         if (this.A > 0.05F) {
            ((Graphics2D)var5).setColor(SwingOverlayBridge.A(var2.I, (int)(50.0F * this.A)));
            ((Graphics2D)var5).fillRoundRect(-2, -1, this.getWidth() + 4, this.getHeight() + 2, 21, 21);
         }

         GradientPaint var7 = new GradientPaint(
            0.0F, 0.0F, SwingOverlayBridge.A(var4, Color.WHITE, 0.08F), this.getWidth(), this.getHeight(), SwingOverlayBridge.A(var4, Color.BLACK, 0.12F)
         );
         ((Graphics2D)var5).setPaint(var7);
         ((Graphics2D)var5).fillRoundRect(0, 1, this.getWidth(), this.getHeight() - 2, 18, 18);
         Color var8 = new Color(255, 255, 255, (int)(175.0F + 60.0F * this.A));
         ((Graphics2D)var5).setColor(var8);
         ((Graphics2D)var5).fillOval(3 + Math.round((this.getWidth() - 14 - 6) * this.A), 3, 14, 14);
         ((Graphics2D)var5).dispose();
      }
   }

   private static final class BackgroundPanel extends JPanel {
      private final int A;

      public BackgroundPanel(LayoutManager var1, int var2) {
         super(var1);
         this.A = var2;
         this.setOpaque(false);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var2 = this.getBackground();
         Color var4 = new Color(0, 0, 0, 80);
         ((Graphics2D)var3).setColor(var4);
         int var7 = this.A;
         int var10 = this.A;
         ((Graphics2D)var3).fillRoundRect(2, 4, this.getWidth() - 4, this.getHeight() - 5, var7, var10);
         GradientPaint var5 = new GradientPaint(
            0.0F, 0.0F, SwingOverlayBridge.A(var2, Color.WHITE, 0.025F), this.getWidth(), this.getHeight(), SwingOverlayBridge.A(var2, Color.BLACK, 0.06F)
         );
         ((Graphics2D)var3).setPaint(var5);
         int var8 = this.A;
         ((Graphics2D)var3).fillRoundRect(0, 0, this.getWidth(), this.getHeight() - 1, var8, this.A);
         Color var6 = new Color(255, 255, 255, 10);
         ((Graphics2D)var3).setColor(var6);
         int var9 = this.A;
         ((Graphics2D)var3).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 2, var9, this.A);
         ((Graphics2D)var3).dispose();
         super.paintComponent(var1);
      }
   }

   private static class CardPanel extends JPanel {
      private float B;
      private final int A;

      public CardPanel() {
         this(14);
      }

      public CardPanel(int var1) {
         this.A = var1;
         this.setOpaque(false);
         final Timer var2 = new Timer(16, null);
         var2.addActionListener(var2x -> {
            float var3x;
            if (this.getMousePosition() != null) {
               var3x = 1.0F;
            } else {
               var3x = 0.0F;
            }

            this.B = this.B + (var3x - this.B) * 0.2F;
            if (Math.abs(var3x - this.B) < 0.02F) {
               this.B = var3x;
               var2.stop();
            }

            this.repaint();
         });
         MouseAdapter var3 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               var2.start();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               var2.start();
            }
         };
         this.addMouseListener(var3);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var5 = var1.create();
         ((Graphics2D)var5).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var6;
         if (SwingOverlayBridge.R.get() == null) {
            var6 = 0;
         } else {
            var6 = SwingOverlayBridge.R.get().W;
         }

         SwingOverlayBridge.OverlayTheme var2 = SwingOverlayBridge.OverlayTheme.A(var6);
         byte var7;
         if (this.B > 0.5F) {
            var7 = 0;
         } else {
            var7 = 1;
         }

         Color var8 = new Color(0, 0, 0, 72);
         ((Graphics2D)var5).setColor(var8);
         int var14 = this.A;
         int var18 = this.A;
         ((Graphics2D)var5).fillRoundRect(2, 4, this.getWidth() - 4, this.getHeight() - 5, var14, var18);
         Color var9 = Color.WHITE;
         Color var3 = SwingOverlayBridge.A(this.getBackground(), var9, 0.025F + this.B * 0.045F);
         Color var10 = Color.BLACK;
         Color var4 = SwingOverlayBridge.A(this.getBackground(), var10, 0.065F);
         GradientPaint var11 = new GradientPaint(0.0F, var7, var3, 0.0F, this.getHeight(), var4);
         ((Graphics2D)var5).setPaint(var11);
         int var15 = this.A;
         int var19 = this.A;
         ((Graphics2D)var5).fillRoundRect(0, var7, this.getWidth(), this.getHeight() - var7 - 1, var15, var19);
         Color var13;
         if (this.B > 0.1F) {
            var13 = var2.I;
         } else {
            var13 = var2.C;
         }

         ((Graphics2D)var5).setColor(SwingOverlayBridge.A(var13, (int)(44.0F + this.B * 70.0F)));
         int var16 = this.A;
         int var20 = this.A;
         ((Graphics2D)var5).drawRoundRect(0, var7, this.getWidth() - 1, this.getHeight() - var7 - 2, var16, var20);
         Color var12 = new Color(255, 255, 255, 11);
         ((Graphics2D)var5).setColor(var12);
         int var17 = Math.max(4, this.A - 2);
         int var21 = Math.max(4, this.A - 2);
         ((Graphics2D)var5).drawRoundRect(1, var7 + 1, this.getWidth() - 3, this.getHeight() - var7 - 4, var17, var21);
         ((Graphics2D)var5).dispose();
         super.paintComponent(var1);
      }
   }

   private static final class ComboBoxStyle extends BasicComboBoxUI {
      @Override
      protected JButton createArrowButton() {
         SwingOverlayBridge.KeybindButton var1 = new SwingOverlayBridge.KeybindButton("⌄");
         Dimension var2 = new Dimension(30, 24);
         var1.setPreferredSize(var2);
         return var1;
      }
   }

   private static final class InputField extends JTextField {
      private float A;
      private final Timer B;

      public InputField(String var1, int var2) {
         super(var1, var2);
         this.setOpaque(false);
         EmptyBorder var3 = new EmptyBorder(8, 12, 8, 12);
         this.setBorder(var3);
         Font var4 = new Font("Segoe UI", 0, 12);
         this.setFont(var4);
         Timer var5 = new Timer(16, var1x -> {
            float var2x;
            if (this.hasFocus()) {
               var2x = 1.0F;
            } else {
               var2x = 0.0F;
            }

            this.A = this.A + (var2x - this.A) * 0.24F;
            if (Math.abs(var2x - this.A) < 0.02F) {
               this.A = var2x;
               ((Timer)var1x.getSource()).stop();
            }

            this.repaint();
         });
         this.B = var5;
         FocusAdapter var6 = new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent var1) {
               InputField.this.B.start();
            }

            @Override
            public void focusLost(FocusEvent var1) {
               InputField.this.B.start();
            }
         };
         this.addFocusListener(var6);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var4;
         if (SwingOverlayBridge.R.get() == null) {
            var4 = 0;
         } else {
            var4 = SwingOverlayBridge.R.get().W;
         }

         SwingOverlayBridge.OverlayTheme var2 = SwingOverlayBridge.OverlayTheme.A(var4);
         Color var5 = new Color(0, 0, 0, 70);
         ((Graphics2D)var3).setColor(var5);
         ((Graphics2D)var3).fillRoundRect(1, 3, this.getWidth() - 2, this.getHeight() - 3, 16, 16);
         GradientPaint var6 = new GradientPaint(
            0.0F, 0.0F, SwingOverlayBridge.A(var2.G, Color.WHITE, 0.025F), 0.0F, this.getHeight(), SwingOverlayBridge.A(var2.G, Color.BLACK, 0.09F)
         );
         ((Graphics2D)var3).setPaint(var6);
         ((Graphics2D)var3).fillRoundRect(0, 0, this.getWidth(), this.getHeight() - 2, 16, 16);
         Color var7;
         if (this.A > 0.02F) {
            var7 = var2.I;
         } else {
            var7 = var2.C;
         }

         ((Graphics2D)var3).setColor(SwingOverlayBridge.A(var7, (int)(80.0F + this.A * 120.0F)));
         ((Graphics2D)var3).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 3, 16, 16);
         ((Graphics2D)var3).dispose();
         super.paintComponent(var1);
      }
   }

   private static final class KeybindButton extends JButton {
      private float A;
      private final Timer B;

      public KeybindButton(String var1) {
         super(var1);
         this.setContentAreaFilled(false);
         this.setOpaque(false);
         this.setBorderPainted(false);
         Cursor var2 = new Cursor(12);
         this.setCursor(var2);
         Timer var3 = new Timer(16, var1x -> {
            float var2x;
            if (this.getModel().isRollover()) {
               var2x = 1.0F;
            } else {
               var2x = 0.0F;
            }

            this.A = this.A + (var2x - this.A) * 0.24F;
            if (Math.abs(var2x - this.A) < 0.02F) {
               this.A = var2x;
               ((Timer)var1x.getSource()).stop();
            }

            this.repaint();
         });
         this.B = var3;
         MouseAdapter var4 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               KeybindButton.this.B.start();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               KeybindButton.this.B.start();
            }
         };
         this.addMouseListener(var4);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var8 = var1.create();
         ((Graphics2D)var8).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var9;
         if (SwingOverlayBridge.R.get() == null) {
            var9 = 0;
         } else {
            var9 = SwingOverlayBridge.R.get().W;
         }

         SwingOverlayBridge.OverlayTheme var2 = SwingOverlayBridge.OverlayTheme.A(var9);
         boolean var3 = Boolean.TRUE.equals(this.getClientProperty("active"));
         boolean var4 = Boolean.TRUE.equals(this.getClientProperty("keycap"));
         boolean var5 = this.getModel().isPressed();
         byte var11;
         if (var5) {
            var11 = 2;
         } else if (this.A > 0.5F) {
            var11 = 0;
         } else {
            var11 = 1;
         }

         Color var13;
         if (var3) {
            var13 = var2.I;
         } else {
            Color var14 = Color.WHITE;
            var13 = SwingOverlayBridge.A(this.getBackground(), var14, 0.035F + this.A * 0.06F);
         }

         Color var6 = var13;
         Color var12;
         if (var3) {
            var12 = var2.I.darker();
         } else {
            Color var19 = Color.BLACK;
            float var21;
            if (var4) {
               var21 = 0.16F;
            } else {
               var21 = 0.08F;
            }

            var12 = SwingOverlayBridge.A(this.getBackground(), var19, var21);
         }

         Color var7 = var12;
         if (var5) {
            var6 = var13.darker();
            var7 = var12.darker();
         }

         byte var10;
         if (var4) {
            var10 = 10;
         } else {
            var10 = 12;
         }

         Color var15;
         byte var22;
         if (var4) {
            var22 = 105;
         } else {
            var22 = 70;
         }

         var15 = new Color(0, 0, 0, var22);
         ((Graphics2D)var8).setColor(var15);
         ((Graphics2D)var8).fillRoundRect(1, 3, this.getWidth() - 2, this.getHeight() - 3, var10, var10);
         GradientPaint var16 = new GradientPaint(0.0F, var11, var6, 0.0F, this.getHeight(), var7);
         ((Graphics2D)var8).setPaint(var16);
         ((Graphics2D)var8).fillRoundRect(0, var11, this.getWidth(), this.getHeight() - var11 - 1, var10, var10);
         Color var20;
         if (var3) {
            var20 = SwingOverlayBridge.A(var2.I.brighter(), 150);
         } else {
            var20 = SwingOverlayBridge.A(var2.C, 90 + (int)(this.A * 70.0F));
         }

         ((Graphics2D)var8).setColor(var20);
         BasicStroke var17 = new BasicStroke(1.0F);
         ((Graphics2D)var8).setStroke(var17);
         ((Graphics2D)var8).drawRoundRect(0, var11, this.getWidth() - 1, this.getHeight() - var11 - 2, var10, var10);
         if (var4) {
            Color var18 = new Color(255, 255, 255, 14);
            ((Graphics2D)var8).setColor(var18);
            ((Graphics2D)var8).drawLine(7, var11 + 3, this.getWidth() - 8, var11 + 3);
         }

         if (var3) {
            ((Graphics2D)var8).setColor(SwingOverlayBridge.A(var2.I.brighter(), 210));
            ((Graphics2D)var8).fillRoundRect(0, var11 + 7, 3, Math.max(8, this.getHeight() - 14), 3, 3);
         }

         ((Graphics2D)var8).dispose();
         super.paintComponent(var1);
      }
   }

   private static final class KeybindOption {
      public static final SwingOverlayBridge.KeybindOption Z;
      public final int W;
      public final boolean T;
      public final boolean H;
      public final String B;
      public final String S;
      public final List<String> L;
      public final String J;
      public final String G;
      public final String E;
      public final String F;
      public final String Q;
      public final String D;
      public final boolean R;
      public final boolean Y;
      public final boolean X;
      public final boolean K;
      public final boolean P;
      public final boolean U;
      public final boolean I;
      public final boolean C;
      public final boolean O;
      public final String N;
      public final boolean A;
      public final boolean M;
      public final boolean V;

      public KeybindOption(
         int var1,
         boolean var2,
         boolean var3,
         String var4,
         String var5,
         List<String> var6,
         String var7,
         String var8,
         String var9,
         String var10,
         String var11,
         String var12,
         boolean var13,
         boolean var14,
         boolean var15,
         boolean var16,
         boolean var17,
         boolean var18,
         boolean var19,
         boolean var20,
         boolean var21,
         String var22,
         boolean var23,
         boolean var24,
         boolean var25
      ) {
         this.W = var1;
         this.T = var2;
         this.H = var3;
         this.B = var4;
         this.S = var5;
         this.L = List.copyOf(var6);
         this.J = var7;
         this.G = var8;
         this.E = var9;
         this.F = var10;
         this.Q = var11;
         this.D = var12;
         this.R = var13;
         this.Y = var14;
         this.X = var15;
         this.K = var16;
         this.P = var17;
         this.U = var18;
         this.I = var19;
         this.C = var20;
         this.O = var21;
         this.N = var22;
         this.A = var23;
         this.M = var24;
         this.V = var25;
      }

      public String A() {
         String var1 = this.J;
         String var2 = this.Q;
         boolean var3 = this.X;
         boolean var4 = this.I;
         boolean var5 = this.A;
         return this.W
            + "|"
            + this.T
            + "|"
            + this.H
            + "|"
            + this.B
            + "|"
            + this.S
            + "|"
            + this.L
            + "|"
            + var1
            + "|"
            + this.G
            + "|"
            + this.E
            + "|"
            + this.F
            + "|"
            + var2
            + "|"
            + this.D
            + "|"
            + this.R
            + "|"
            + this.Y
            + "|"
            + var3
            + "|"
            + this.K
            + "|"
            + this.P
            + "|"
            + this.U
            + "|"
            + var4
            + "|"
            + this.C
            + "|"
            + this.O
            + "|"
            + this.N
            + "|"
            + var5
            + "|"
            + this.M
            + "|"
            + this.V;
      }

      static {
         SwingOverlayBridge.KeybindOption var0 = new SwingOverlayBridge.KeybindOption(
            0,
            false,
            false,
            "None",
            "Default",
            List.of(),
            "O",
            "F10",
            "H",
            "MB5",
            "MB4",
            "M",
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            false,
            "Middle",
            false,
            false,
            false
         );
         Z = var0;
      }
   }

   private static final class MainPanel extends JPanel {
      private final JPanel G;
      private final JPanel D;
      private final JLabel C;
      private final JLabel A;
      private String F;
      private boolean E;
      private boolean B;

      public MainPanel() {
         super(new BorderLayout());
         JPanel var28 = new JPanel();
         this.G = var28;
         BorderLayout var2 = new BorderLayout();
         SwingOverlayBridge.BackgroundPanel var29 = new SwingOverlayBridge.BackgroundPanel(var2, 20);
         this.D = var29;
         JLabel var30 = new JLabel();
         this.C = var30;
         JLabel var31 = new JLabel();
         this.A = var31;
         this.F = "";
         this.E = true;
         this.B = true;
         this.setOpaque(false);
         EmptyBorder var32 = new EmptyBorder(10, 10, 10, 10);
         this.setBorder(var32);
         BorderLayout var57 = new BorderLayout();
         SwingOverlayBridge.BackgroundPanel var5 = new SwingOverlayBridge.BackgroundPanel(var57, 20);
         EmptyBorder var33 = new EmptyBorder(16, 14, 12, 14);
         var5.setBorder(var33);
         Dimension var34 = new Dimension(168, 0);
         var5.setPreferredSize(var34);
         BorderLayout var58 = new BorderLayout(9, 0);
         JPanel var6 = new JPanel(var58);
         var6.setOpaque(false);
         Dimension var35 = new Dimension(Integer.MAX_VALUE, 38);
         var6.setMaximumSize(var35);
         Dimension var36 = new Dimension(0, 38);
         var6.setPreferredSize(var36);
         Image var7 = SwingOverlayBridge.N();
         JLabel var27;
         if (var7 == null) {
            var27 = new JLabel("NC", 0);
         } else {
            ImageIcon var59 = new ImageIcon(var7.getScaledInstance(36, 28, 4));
            var27 = new JLabel(var59, 0);
         }

         Dimension var37 = new Dimension(38, 30);
         var27.setPreferredSize(var37);
         JLabel var8 = new JLabel("Nova Rigs");
         Font var38 = new Font("Segoe UI Variable Text", 1, 16);
         var8.setFont(var38);
         var6.add(var27, "West");
         var6.add(var8, "Center");
         var5.add(var6, "North");
         this.G.setOpaque(false);
         JPanel var12 = this.G;
         BoxLayout var39 = new BoxLayout(this.G, 1);
         var12.setLayout(var39);
         int var9 = 0;

         while (true) {
            String[] var40 = SwingOverlayBridge.A;
            if (var9 >= var40.length) {
               BorderLayout var63 = new BorderLayout();
               JPanel var67 = new JPanel(var63);
               var67.setOpaque(false);
               EmptyBorder var45 = new EmptyBorder(8, 0, 6, 0);
               var67.setBorder(var45);
               var67.add(this.G, "North");
               var5.add(var67, "Center");
               SwingOverlayBridge.CardPanel var68 = new SwingOverlayBridge.CardPanel(12);
               BorderLayout var46 = new BorderLayout(6, 0);
               var68.setLayout(var46);
               EmptyBorder var47 = new EmptyBorder(4, 9, 4, 4);
               var68.setBorder(var47);
               Dimension var48 = new Dimension(0, 34);
               var68.setPreferredSize(var48);
               JLabel var19 = new JLabel("●  " + SwingOverlayBridge.G.get());
               SwingOverlayBridge.B = var19;
               JLabel var20 = SwingOverlayBridge.B;
               Font var49 = new Font("Segoe UI Variable Text", 1, 9);
               var20.setFont(var49);
               SwingOverlayBridge.B.setToolTipText(SwingOverlayBridge.G.get());
               JButton var11 = this.A("×", () -> {
                  Window var1x = SwingUtilities.getWindowAncestor(this);
                  if (var1x != null) {
                     var1x.dispose();
                  }
               });
               EmptyBorder var50 = new EmptyBorder(2, 7, 2, 7);
               var11.setBorder(var50);
               Dimension var51 = new Dimension(27, 25);
               var11.setPreferredSize(var51);
               var68.add(SwingOverlayBridge.B, "Center");
               var68.add(var11, "East");
               var5.add(var68, "South");
               this.add(var5, "West");
               BorderLayout var64 = new BorderLayout();
               JPanel var66 = new JPanel(var64);
               var66.setOpaque(false);
               EmptyBorder var52 = new EmptyBorder(12, 20, 10, 20);
               var66.setBorder(var52);
               JPanel var4 = new JPanel();
               var4.setOpaque(false);
               BoxLayout var53 = new BoxLayout(var4, 1);
               var4.setLayout(var53);
               JLabel var21 = this.C;
               Font var54 = new Font("Segoe UI Variable Text", 1, 20);
               var21.setFont(var54);
               JLabel var22 = this.A;
               Font var55 = new Font("Segoe UI Variable Text", 0, 10);
               var22.setFont(var55);
               Component var23 = var4.add(this.C);
               Component var24 = var4.add(Box.createVerticalStrut(4));
               Component var25 = var4.add(this.A);
               var66.add(var4, "Center");
               JPanel var26 = this.D;
               EmptyBorder var56 = new EmptyBorder(0, 6, 0, 0);
               var26.setBorder(var56);
               this.D.add(var66, "North");
               this.add(this.D, "Center");
               this.m();
               return;
            }

            String[] var13 = SwingOverlayBridge.A;
            String var14 = var13[var9];
            String var10 = var14;
            if (var9 == 0) {
               this.B("CLIENT");
            }

            if (var9 == 2) {
               this.B("RIGS");
            }

            String var60 = var10;
            String var41 = this.A(var60);
            String var65 = var10;
            Runnable var61 = () -> this.C(var65);
            JButton var3 = this.A(var41, var61);
            String var62 = var10;
            var3.putClientProperty("tab", var62);
            var3.setAlignmentX(0.0F);
            Dimension var42 = new Dimension(Integer.MAX_VALUE, 30);
            var3.setMaximumSize(var42);
            Dimension var43 = new Dimension(0, 30);
            var3.setPreferredSize(var43);
            JPanel var15 = this.G;
            Component var16 = var15.add(var3);
            JPanel var17 = this.G;
            Component var44 = Box.createVerticalStrut(3);
            Component var18 = var17.add(var44);
            var9++;
         }
      }

      private void B(String var1) {
         JLabel var2 = new JLabel(var1);
         Font var6 = new Font("Segoe UI Variable Text", 1, 9);
         var2.setFont(var6);
         var2.putClientProperty("navSection", true);
         var2.setAlignmentX(0.0F);
         Component var3 = this.G.add(Box.createVerticalStrut(4));
         Component var4 = this.G.add(var2);
         Component var5 = this.G.add(Box.createVerticalStrut(4));
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var4;
         if (SwingOverlayBridge.R.get() == null) {
            var4 = 0;
         } else {
            var4 = SwingOverlayBridge.R.get().W;
         }

         SwingOverlayBridge.OverlayTheme var2 = SwingOverlayBridge.OverlayTheme.A(var4);
         Color var5 = new Color(0, 0, 0, 100);
         ((Graphics2D)var3).setColor(var5);
         ((Graphics2D)var3).fillRoundRect(4, 7, this.getWidth() - 8, this.getHeight() - 10, 22, 22);
         ((Graphics2D)var3).setColor(SwingOverlayBridge.A(var2.I, 16));
         ((Graphics2D)var3).fillRoundRect(2, 4, this.getWidth() - 4, this.getHeight() - 7, 22, 22);
         GradientPaint var6 = new GradientPaint(
            8.0F, 8.0F, SwingOverlayBridge.A(var2.E, Color.WHITE, 0.035F), this.getWidth(), this.getHeight(), SwingOverlayBridge.A(var2.E, Color.BLACK, 0.1F)
         );
         ((Graphics2D)var3).setPaint(var6);
         ((Graphics2D)var3).fillRoundRect(8, 8, this.getWidth() - 16, this.getHeight() - 16, 22, 22);
         ((Graphics2D)var3).setColor(SwingOverlayBridge.A(var2.I, 105));
         BasicStroke var7 = new BasicStroke(1.0F);
         ((Graphics2D)var3).setStroke(var7);
         ((Graphics2D)var3).drawRoundRect(8, 8, this.getWidth() - 17, this.getHeight() - 17, 22, 22);
         Color var8 = new Color(255, 255, 255, 10);
         ((Graphics2D)var3).setColor(var8);
         ((Graphics2D)var3).drawRoundRect(9, 9, this.getWidth() - 19, this.getHeight() - 19, 20, 20);
         ((Graphics2D)var3).dispose();
         super.paintComponent(var1);
      }

      public void recoveredHelper() {
         Object var2 = SwingOverlayBridge.R.get();
         String var3;
         if ((SwingOverlayBridge.KeybindOption)var2 == null) {
            var3 = "";
         } else {
            AtomicReference var1 = SwingOverlayBridge.S;
            var3 = ((SwingOverlayBridge.KeybindOption)var2).A() + SwingOverlayBridge.M.get() + var1.get();
         }

         if (!var3.equals(this.F)) {
            this.F = var3;
            this.H();
            this.m();
         }
      }

      private void m() {
         Object var8 = SwingOverlayBridge.R.get();
         SwingOverlayBridge.KeybindOption var2 = (SwingOverlayBridge.KeybindOption)var8;
         if ((SwingOverlayBridge.KeybindOption)var8 == null) {
            var2 = SwingOverlayBridge.KeybindOption.Z;
         }

         String var1 = SwingOverlayBridge.P;
         if (!Arrays.asList(SwingOverlayBridge.A).contains(var1)) {
            SwingOverlayBridge.P = "Settings";
         }

         JLabel var9 = this.C;
         String var12;
         if ("Black jack".equals(SwingOverlayBridge.P)) {
            var12 = "Blackjack";
         } else {
            var12 = SwingOverlayBridge.P;
         }

         var9.setText(var12);
         this.A.setText(SwingOverlayBridge.C(SwingOverlayBridge.P));
         Component var3 = ((BorderLayout)this.D.getLayout()).getLayoutComponent("Center");
         if (var3 != null) {
            this.D.remove(var3);
         }

         JPanel var4 = new JPanel();
         var4.setOpaque(false);
         BoxLayout var13 = new BoxLayout(var4, 1);
         var4.setLayout(var13);
         EmptyBorder var14 = new EmptyBorder(2, 12, 12, 12);
         var4.setBorder(var14);
         Dimension var15 = new Dimension(900, Integer.MAX_VALUE);
         var4.setMaximumSize(var15);
         if ("Settings".equals(SwingOverlayBridge.P)) {
            this.G(var4, var2);
         } else if ("Profiles".equals(SwingOverlayBridge.P)) {
            this.C(var4, var2);
         } else if ("Paper".equals(SwingOverlayBridge.P)) {
            this.A(var4, var2);
         } else if ("50/50".equals(SwingOverlayBridge.P)) {
            this.D(var4, var2);
         } else if ("Russian".equals(SwingOverlayBridge.P)) {
            this.F(var4, var2);
         } else if ("45/45/10".equals(SwingOverlayBridge.P)) {
            this.E(var4, var2);
         } else {
            this.B(var4, var2);
         }

         JScrollPane var5 = new JScrollPane(var4);
         var5.setBorder(null);
         var5.setOpaque(false);
         var5.getViewport().setOpaque(false);
         var5.getVerticalScrollBar().setUnitIncrement(16);
         JScrollBar var10 = var5.getVerticalScrollBar();
         SwingOverlayBridge.ScrollBarStyle var16 = new SwingOverlayBridge.ScrollBarStyle();
         var10.setUI(var16);
         JScrollBar var11 = var5.getVerticalScrollBar();
         Dimension var17 = new Dimension(6, 0);
         var11.setPreferredSize(var17);
         var5.setHorizontalScrollBarPolicy(31);
         this.D.add(var5, "Center");
         if (this.B) {
            int[] var6 = new int[]{0};
            EmptyBorder var18 = new EmptyBorder(2, 16, 12, 12);
            var4.setBorder(var18);
            Timer var7 = new Timer(16, var2x -> {
               int var4x = var6[0]++;
               int var5x = var6[0];
               EmptyBorder var3x = new EmptyBorder(2, 12 + Math.max(0, 4 - var5x), 12, 12);
               var4.setBorder(var3x);
               var4.revalidate();
               var4.repaint();
               if (var6[0] >= 4) {
                  ((Timer)var2x.getSource()).stop();
               }
            });
            var7.start();
         }

         this.B = false;
         this.H();
         this.revalidate();
         this.repaint();
      }

      private void G(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "General", "Nova Rigs preferences");
         var3.A();
         FlowLayout var16 = new FlowLayout(2, 6, 0);
         JPanel var4 = new JPanel(var16);
         var4.setOpaque(false);
         Component var10 = var4.add(this.A(var2.T, () -> SwingOverlayBridge.B(() -> {
            CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
            boolean var1x;
            if (!var0.z()) {
               var1x = true;
            } else {
               var1x = false;
            }

            var0.C(var1x);
         })));
         Component var11 = var4.add(this.A("Open overlay", () -> SwingOverlayBridge.B(() -> {
            SwingOverlayBridge.F("Opening external overlay");
            CasinoRiggerClient.getInstance().f();
         })));
         var3.A("External overlay", "Show live rig status in a separate desktop widget", var4);
         var3.A(
            "Interface theme",
            "Applied instantly across the client and overlay",
            this.A("●  " + SwingOverlayBridge.A(var2.W), () -> SwingOverlayBridge.B(() -> {
               CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
               int var1x = Math.floorMod(NovaSettings.getThemeIndex2() + 1, NovaTheme.E());
               String var2x = NovaSettings.B(var1x);
               var0.G(var1x);
            }))
         );
         SwingOverlayBridge.StatusPanel var5 = this.A(var1, "Keybinds", "Click a key to capture a new shortcut");
         GridLayout var17 = new GridLayout(1, 2, 8, 0);
         JPanel var6 = new JPanel(var17);
         var6.setOpaque(false);
         JPanel var7 = this.E();
         JPanel var8 = this.E();
         this.A(var7, "Menu", var2.J, (var0, var1x) -> var0.B(var1x));
         this.A(var7, "External overlay", var2.G, (var0, var1x) -> var0.Y(var1x));
         this.A(var7, "HUD", var2.E, (var0, var1x) -> var0.F(var1x));
         this.A(var8, "Mode forward", var2.F, (var0, var1x) -> var0.R(var1x));
         this.A(var8, "Mode back", var2.Q, (var0, var1x) -> var0.J(var1x));
         this.A(var8, "All rigs off", var2.D, (var0, var1x) -> var0.H(var1x));
         Component var12 = var6.add(var7);
         Component var13 = var6.add(var8);
         SwingOverlayBridge.CardPanel var9 = new SwingOverlayBridge.CardPanel(14);
         BorderLayout var14 = new BorderLayout();
         var9.setLayout(var14);
         EmptyBorder var15 = new EmptyBorder(8, 10, 8, 10);
         var9.setBorder(var15);
         var9.add(var6, "Center");
         var5.B(var9);
         var5.A("SHORTCUTS ARE SAVED AUTOMATICALLY");
         var5.A(this.A("Reset defaults", () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().v())));
      }

      private void C(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "Profiles", "Keep complete rig setups for each base");
         JComboBox var4 = new JComboBox<>(var2.L.toArray(new String[0]));
         Dimension var6 = new Dimension(150, 28);
         var4.setPreferredSize(var6);
         var4.setSelectedItem(var2.S);
         var4.addActionListener(var2x -> {
            Object var3x = var4.getSelectedItem();
            if (var3x != null && !var3x.toString().equals(var2.S)) {
               SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().U(var3x.toString()));
            }
         });
         var3.A("Active profile", "Choose a saved setup", var4);
         SwingOverlayBridge.InputField var5 = new SwingOverlayBridge.InputField(var2.S, 24);
         Dimension var7 = new Dimension(150, 28);
         var5.setPreferredSize(var7);
         var3.A("Profile name", "Name this setup", var5);
         var3.A(this.A("New", () -> SwingOverlayBridge.B(() -> {
            CasinoRiggerClient.getInstance().h(var5.getText());
            SwingOverlayBridge.F("Profile created");
         })));
         var3.A(this.A("Rename", () -> SwingOverlayBridge.B(() -> {
            CasinoRiggerClient.getInstance().f(var5.getText());
            SwingOverlayBridge.F("Profile renamed");
         })));
         var3.A(this.A("Delete", () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().í())));
      }

      private void A(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         PaperWinnerTracker var3 = PaperWinnerTracker.I();
         SwingOverlayBridge.StatusPanel var4 = this.A(var1, "Paper 1-9 rig", "Embedded Rigger 20 visual engine");
         var4.A("Enabled", "Use Rigger 20 as the active Paper engine", this.A(var2.R, () -> SwingOverlayBridge.B(() -> {
            if (PaperWinnerTracker.I().J) {
               CasinoRiggerClient.getInstance().N(false);
               PaperWinnerTracker.I().H();
               SwingOverlayBridge.F("Paper rig disabled");
            } else {
               CasinoRiggerClient.getInstance().Þ();
               PaperWinnerTracker.I().L();
               SwingOverlayBridge.F("Paper rig enabled");
            }
         })));
         String var5;
         if (var2.Y) {
            var5 = "Host";
         } else {
            var5 = "Viewer";
         }

         var4.A("Winner", "Choose the visual winning side", this.A(var5, () -> SwingOverlayBridge.B(() -> {
            PaperWinnerTracker var0 = PaperWinnerTracker.I();
            boolean var2x;
            if (!PaperWinnerTracker.I().D) {
               var2x = true;
            } else {
               var2x = false;
            }

            var0.D = var2x;
            PaperWinnerTracker.I().L();
            CasinoRiggerClient.getInstance().þ();
            String var1x;
            if (PaperWinnerTracker.I().D) {
               var1x = "Host";
            } else {
               var1x = "Viewer";
            }

            SwingOverlayBridge.F("Paper winner: " + var1x);
         })));
         var4.A("Setup", var3.J(), this.A("Rescan", () -> SwingOverlayBridge.B(() -> {
            PaperWinnerTracker.I().C();
            SwingOverlayBridge.F("Scanning for Paper dispensers");
         })));
         var4.A("Current round", var3.D(), this.A("Reroll", () -> SwingOverlayBridge.B(() -> {
            PaperWinnerTracker.I().L();
            SwingOverlayBridge.F("Paper round rerolled");
         })));
      }

      private void D(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "50 / 50 rig", "Simple two-item outcome");
         var3.A("Enabled", "Select 50/50 as the active rig", this.A(var2.P, () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().Ù())));
         String var5;
         if (var2.U) {
            var5 = "First";
         } else {
            var5 = "Second";
         }

         var3.A("Winner", "Choose the winning item", this.A(var5, () -> SwingOverlayBridge.B(() -> {
            FiftyFiftyRig var0 = FiftyFiftyRig.D();
            boolean var1x;
            if (!FiftyFiftyRig.D().E) {
               var1x = true;
            } else {
               var1x = false;
            }

            var0.E = var1x;
            CasinoRiggerClient.getInstance().þ();
         })));
         SwingOverlayBridge.StatusPanel var4 = this.A(var1, "Items", "Use the item currently in your hand");
         var4.A("First item", F("fifty_left"), this.A("Use held", () -> SwingOverlayBridge.B("fifty_left")));
         var4.A("Second item", F("fifty_right"), this.A("Use held", () -> SwingOverlayBridge.B("fifty_right")));
      }

      private void F(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "Russian rig", "Chamber state and two items");
         var3.A("Enabled", "Select Russian as the active rig", this.A(var2.I, () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().º())));
         String var5;
         if (var2.C) {
            var5 = "Armed";
         } else {
            var5 = "Safe";
         }

         var3.A("Chamber", "Arm the next spin", this.A(var5, () -> SwingOverlayBridge.B(() -> BaccaratRig.D().A())));
         SwingOverlayBridge.StatusPanel var4 = this.A(var1, "Items", "Use the item currently in your hand");
         var4.A("Trigger item", F("russian_trigger"), this.A("Use held", () -> SwingOverlayBridge.B("russian_trigger")));
         var4.A("Normal item", F("russian_normal"), this.A("Use held", () -> SwingOverlayBridge.B("russian_normal")));
      }

      private void E(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "45 / 45 / 10 rig", "Three-way outcome");
         var3.A("Enabled", "Select 45/45/10 as the active rig", this.A(var2.O, () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().è())));
         var3.A("Winner", "Cycle First, Middle, or Second", this.A(var2.N, () -> SwingOverlayBridge.B(() -> {
            DispenserRoles.A().E();
            CasinoRiggerClient.getInstance().þ();
            SwingOverlayBridge.F("Winner updated");
         })));
         SwingOverlayBridge.StatusPanel var4 = this.A(var1, "Items", "Use the item currently in your hand");
         var4.A("First item", F("forty_first"), this.A("Use held", () -> SwingOverlayBridge.B("forty_first")));
         var4.A("Middle item", F("forty_middle"), this.A("Use held", () -> SwingOverlayBridge.B("forty_middle")));
         var4.A("Second item", F("forty_second"), this.A("Use held", () -> SwingOverlayBridge.B("forty_second")));
      }

      private void B(JPanel var1, SwingOverlayBridge.KeybindOption var2) {
         SwingOverlayBridge.StatusPanel var3 = this.A(var1, "Blackjack rig", "Dealer control without Larping duplicates");
         boolean var5;
         if ("Black jack".equals(var2.B) && var2.H) {
            var5 = true;
         } else {
            var5 = false;
         }

         var3.A("Enabled", "Select Blackjack as the active rig", this.A(var5, () -> SwingOverlayBridge.B(() -> CasinoRiggerClient.getInstance().â())));
         var3.A("Card maps", F("blackjack_templates") + " mapped from hotbar", this.A("Import", () -> SwingOverlayBridge.A(false)));
         String var4 = F("blackjack_pending");
         String var6;
         if (var4.isBlank()) {
            var6 = "None";
         } else {
            var6 = var4;
         }

         var3.A("Pending force", var6, this.A("Clear", () -> SwingOverlayBridge.B(() -> RussianRouletteRig.D().C())));
      }

      private SwingOverlayBridge.StatusPanel A(JPanel var1, String var2, String var3) {
         SwingOverlayBridge.StatusPanel var4 = new SwingOverlayBridge.StatusPanel(var2, var3);
         Component var5 = var1.add(var4);
         Component var6 = var1.add(Box.createVerticalStrut(8));
         return var4;
      }

      private String A(String var1) {
         switch (var1) {
            case "Settings":
               return "⚙   Settings";
            case "Profiles":
               return "♙   Profiles";
            case "Paper":
               return "▱   Paper";
            case "50/50":
               return "⚔   50 / 50";
            case "Russian":
               return "☆   Russian";
            case "45/45/10":
               return "◉   45 / 45 / 10";
            default:
               return "♣   Blackjack";
         }
      }

      private void B(JPanel var1, String var2, String var3, Component var4) {
         SwingOverlayBridge.CardPanel var5 = new SwingOverlayBridge.CardPanel(18);
         BorderLayout var14 = new BorderLayout(16, 0);
         var5.setLayout(var14);
         EmptyBorder var15 = new EmptyBorder(12, 16, 12, 16);
         var5.setBorder(var15);
         Dimension var16 = new Dimension(0, 64);
         var5.setMinimumSize(var16);
         Dimension var17 = new Dimension(0, 64);
         var5.setPreferredSize(var17);
         Dimension var18 = new Dimension(Integer.MAX_VALUE, 64);
         var5.setMaximumSize(var18);
         JPanel var6 = new JPanel();
         var6.setOpaque(false);
         BoxLayout var19 = new BoxLayout(var6, 1);
         var6.setLayout(var19);
         JLabel var7 = new JLabel(var2);
         Font var20 = new Font("Segoe UI Variable Text", 1, 14);
         var7.setFont(var20);
         JLabel var8 = new JLabel(var3);
         Font var21 = new Font("Segoe UI Variable Text", 0, 10);
         var8.setFont(var21);
         Component var9 = var6.add(var7);
         Component var10 = var6.add(Box.createVerticalStrut(3));
         Component var11 = var6.add(var8);
         var5.add(var6, "Center");
         var5.add(var4, "East");
         Component var12 = var1.add(var5);
         Component var13 = var1.add(Box.createVerticalStrut(16));
      }

      private JButton A(boolean var1, Runnable var2) {
         SwingOverlayBridge.ActionButton var3 = new SwingOverlayBridge.ActionButton(var1);
         var3.addActionListener(var1x -> var2.run());
         return var3;
      }

      private JPanel E() {
         JPanel var1 = new JPanel();
         var1.setOpaque(false);
         BoxLayout var2 = new BoxLayout(var1, 1);
         var1.setLayout(var2);
         return var1;
      }

      private void A(JPanel var1, String var2, String var3, SwingOverlayBridge.MainPanel.State2 var4) {
         BorderLayout var5 = new BorderLayout(12, 0);
         JPanel var6 = new JPanel(var5);
         var6.setOpaque(false);
         EmptyBorder var10 = new EmptyBorder(4, 0, 4, 0);
         var6.setBorder(var10);
         JLabel var7 = new JLabel(var2);
         Font var11 = new Font("Segoe UI Variable Text", 1, 11);
         var7.setFont(var11);
         JButton var8 = this.A(var3, () -> this.C(var2, var4));
         var8.putClientProperty("keycap", true);
         Dimension var12 = new Dimension(64, 26);
         var8.setPreferredSize(var12);
         var6.add(var7, "Center");
         var6.add(var8, "East");
         Component var9 = var1.add(var6);
      }

      private static String I(String var0) {
         return SwingOverlayBridge.M.get().getOrDefault(var0, "Unbound");
      }

      private static String F(String var0) {
         return SwingOverlayBridge.S.get().getOrDefault(var0, "");
      }

      private void A(JPanel var1, String var2, String var3, String var4, SwingOverlayBridge.MainPanel.State2 var5) {
         this.A(var1, var2, var4 + "  •  " + var3, () -> this.C(var2, var5));
      }

      private void C(String var1, final SwingOverlayBridge.MainPanel.State2 var2) {
         final JDialog var3 = new JDialog(SwingOverlayBridge.J, "Set " + var1, true);
         var3.setUndecorated(true);
         JLabel var4 = new JLabel("Press a key or mouse button — Esc unbinds", 0);
         EmptyBorder var7 = new EmptyBorder(24, 28, 24, 28);
         var4.setBorder(var7);
         Component var6 = var3.add(var4);
         var3.pack();
         var3.setLocationRelativeTo(SwingOverlayBridge.J);
         KeyAdapter var5 = new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent var1) {
               int var2x = SwingOverlayBridge.MainPanel.A(var1);
               var3.dispose();
               SwingOverlayBridge.B(() -> {
                  CasinoRiggerClient var2xxx = CasinoRiggerClient.getInstance();
                  var2.A(var2xxx, var2x);
                  var2xxx.i();
               });
            }
         };
         var3.addKeyListener(var5);
         var4.addKeyListener(var5);
         MouseAdapter var8 = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent var1) {
               if (var1.getButton() >= 4) {
                  int var2x = CasinoRiggerClient.e(var1.getButton() - 1);
                  var3.dispose();
                  SwingOverlayBridge.B(() -> {
                     CasinoRiggerClient var2xxx = CasinoRiggerClient.getInstance();
                     var2.A(var2xxx, var2x);
                     var2xxx.i();
                  });
               }
            }
         };
         var3.addMouseListener(var8);
         var3.setFocusable(true);
         WindowsTaskbarOverlay.C(var3);
         var3.setVisible(true);
      }

      private static int A(KeyEvent var0) {
         int var1 = var0.getKeyCode();
         if (var1 == 27) {
            return -1;
         }

         if (var1 >= 65 && var1 <= 90) {
            return var1;
         }

         if (var1 >= 48 && var1 <= 57) {
            return var1;
         }

         if (var1 >= 112 && var1 <= 123) {
            return 290 + (var1 - 112);
         }

         switch (var1) {
            case 8:
               return 259;
            case 9:
               return 258;
            case 10:
               return 257;
            case 32:
               return 32;
            case 33:
               return 266;
            case 34:
               return 267;
            case 35:
               return 269;
            case 36:
               return 268;
            case 37:
               return 263;
            case 38:
               return 265;
            case 39:
               return 262;
            case 40:
               return 264;
            case 127:
               return 261;
            case 155:
               return 260;
            default:
               return var1;
         }
      }

      private void A(JPanel var1, String var2, String var3, String var4, Consumer<String> var5) {
         BorderLayout var6 = new BorderLayout(8, 0);
         JPanel var7 = new JPanel(var6);
         var7.setOpaque(false);
         SwingOverlayBridge.InputField var8 = new SwingOverlayBridge.InputField(var4, 16);
         var7.add(var8, "Center");
         var7.add(this.A("Save", () -> var5.accept(var8.getText())), "East");
         this.A(var1, var2, var3, var7);
      }

      private void B(JPanel var1, String var2, String var3, String var4) {
         if (var3.isBlank()) {
            var3 = "Not set";
         }

         this.A(var1, var2, var3 + "  •  Set from hand", () -> SwingOverlayBridge.B(var4));
      }

      private void A(JPanel var1, String var2, String var3, boolean var4, SwingOverlayBridge.MainPanel.State var5) {
         String var6;
         if (var4) {
            var6 = "ON";
         } else {
            var6 = "OFF";
         }

         this.A(var1, var2, var6 + "  •  " + var3, () -> SwingOverlayBridge.B(() -> var5.A(CasinoRiggerClient.getInstance())));
      }

      private void A(JPanel var1, String var2, String var3, String var4) {
         JLabel var5 = new JLabel(var4);
         var5.setHorizontalAlignment(4);
         this.A(var1, var2, var3, var5);
      }

      private void A(JPanel var1, String var2, String var3, Runnable var4) {
         this.A(var1, var2, "", this.A(var3, var4));
      }

      private void A(JPanel var1, String var2, String var3, Component var4) {
         SwingOverlayBridge.CardPanel var5 = new SwingOverlayBridge.CardPanel(12);
         BorderLayout var14 = new BorderLayout(12, 0);
         var5.setLayout(var14);
         EmptyBorder var15 = new EmptyBorder(7, 12, 7, 12);
         var5.setBorder(var15);
         Dimension var16 = new Dimension(0, 46);
         var5.setMinimumSize(var16);
         Dimension var17 = new Dimension(0, 46);
         var5.setPreferredSize(var17);
         Dimension var18 = new Dimension(Integer.MAX_VALUE, 46);
         var5.setMaximumSize(var18);
         JPanel var6 = new JPanel();
         var6.setOpaque(false);
         BoxLayout var19 = new BoxLayout(var6, 1);
         var6.setLayout(var19);
         JLabel var7 = new JLabel(var2);
         Font var20 = new Font("Segoe UI Variable Text", 1, 13);
         var7.setFont(var20);
         Component var9 = var6.add(var7);
         if (!var3.isBlank()) {
            JLabel var8 = new JLabel(var3);
            Font var21 = new Font("Segoe UI Variable Text", 0, 9);
            var8.setFont(var21);
            Component var10 = var6.add(Box.createVerticalStrut(2));
            Component var11 = var6.add(var8);
         }

         var5.add(var6, "Center");
         var5.add(var4, "East");
         Component var12 = var1.add(var5);
         Component var13 = var1.add(Box.createVerticalStrut(6));
      }

      private JButton A(String var1, Runnable var2) {
         SwingOverlayBridge.KeybindButton var3 = new SwingOverlayBridge.KeybindButton(var1);
         var3.setFocusPainted(false);
         EmptyBorder var4 = new EmptyBorder(6, 12, 6, 12);
         var3.setBorder(var4);
         var3.addActionListener(var1x -> var2.run());
         return var3;
      }

      private void H() {
         Object var6 = SwingOverlayBridge.R.get();
         int var7;
         if ((SwingOverlayBridge.KeybindOption)var6 == null) {
            var7 = 0;
         } else {
            var7 = ((SwingOverlayBridge.KeybindOption)var6).W;
         }

         SwingOverlayBridge.OverlayTheme var1 = SwingOverlayBridge.OverlayTheme.A(var7);
         this.setBackground(var1.E);
         this.D.setBackground(var1.E);
         Component var14;
         if (this.getComponentCount() > 0) {
            var14 = this.getComponent(0);
         } else {
            var14 = null;
         }

         if (var14 != null) {
            var14.setBackground(var1.A);
         }

         this.G.setBackground(var1.A);
         this.C.setForeground(var1.H);
         this.A.setForeground(var1.F);
         this.A(this, var1);
         Component[] var2 = this.G.getComponents();

         for (int var3 = 0; var3 < var2.length; var3++) {
            Component var8 = var2[var3];
            Component var4 = var8;
            Component var9 = var4;
            if (var9 instanceof JButton) {
               String var10 = SwingOverlayBridge.P;
               Component var15 = var4;
               Object var16 = ((JButton)var15).getClientProperty("tab");
               boolean var5 = var10.equals(var16);
               Component var11 = var4;
               Boolean var19 = var5;
               ((JButton)var11).putClientProperty("active", var19);
               Component var12 = var4;
               Color var18;
               if (var5) {
                  var18 = var1.I;
               } else {
                  var18 = var1.D;
               }

               var12.setBackground(var18);
               Component var13 = var4;
               Color var17 = var1.H;
               var13.setForeground(var17);
            }
         }
      }

      private void A(Component var1, SwingOverlayBridge.OverlayTheme var2) {
         if (var1 instanceof JLabel) {
            if (Boolean.TRUE.equals(((JLabel)var1).getClientProperty("navSection"))) {
               var1.setForeground(var2.I);
            } else if (var1 == SwingOverlayBridge.B) {
               var1.setForeground(var2.I);
            } else if (((JLabel)var1).getFont().getSize() <= 11) {
               var1.setForeground(var2.F);
            } else {
               var1.setForeground(var2.H);
            }
         }

         if (var1 instanceof JButton) {
            var1.setBackground(var2.D);
            var1.setForeground(var2.H);
         }

         if (var1 instanceof JTextField) {
            var1.setBackground(var2.G);
            var1.setForeground(var2.H);
            ((JTextField)var1).setCaretColor(var2.I);
            if (!(var1 instanceof SwingOverlayBridge.InputField)) {
               Border var7 = BorderFactory.createLineBorder(var2.C, 1, true);
               EmptyBorder var11 = new EmptyBorder(8, 11, 8, 11);
               ((JTextField)var1).setBorder(BorderFactory.createCompoundBorder(var7, var11));
            }
         }

         if (var1 instanceof JCheckBox) {
            var1.setBackground(var2.B);
            var1.setForeground(var2.H);
         }

         if (var1 instanceof JComboBox) {
            var1.setBackground(var2.G);
            var1.setForeground(var2.H);
            if (!(((JComboBox)var1).getUI() instanceof SwingOverlayBridge.ComboBoxStyle)) {
               SwingOverlayBridge.ComboBoxStyle var8 = new SwingOverlayBridge.ComboBoxStyle();
               ((JComboBox)var1).setUI(var8);
            }

            ((JComboBox)var1).setBorder(BorderFactory.createLineBorder(var2.C, 1, true));
         }

         if (var1 instanceof SwingOverlayBridge.CardPanel) {
            var1.setBackground(var2.B);
         }

         if (var1 instanceof SwingOverlayBridge.BackgroundPanel) {
            Color var10;
            if (var1 == this.D) {
               var10 = var2.E;
            } else {
               var10 = var2.A;
            }

            var1.setBackground(var10);
         }

         if (var1 instanceof Container) {
            Component[] var3 = ((Container)var1).getComponents();

            for (int var4 = 0; var4 < var3.length; var4++) {
               Component var6 = var3[var4];
               Component var5 = var6;
               Component var9 = var5;
               this.A(var9, var2);
            }
         }
      }

      private void C(String var1) {
         SwingOverlayBridge.P = var1;
         this.B = true;
         SwingOverlayBridge.L();
         this.m();
      }

      private interface State {
         void A(CasinoRiggerClient var1);
      }

      private interface State2 {
         void A(CasinoRiggerClient var1, int var2);
      }
   }

   private enum OpenLocation {
   IN_GAME(),
   EXTERNAL(),
   LAST_USED();

      private static SwingOverlayBridge.OpenLocation[] A() {
         return new SwingOverlayBridge.OpenLocation[]{IN_GAME, EXTERNAL, LAST_USED};
      }

   }

   private static final class OverlayTheme {
      public final Color E;
      public final Color A;
      public final Color B;
      public final Color G;
      public final Color D;
      public final Color C;
      public final Color I;
      public final Color H;
      public final Color F;

      public OverlayTheme(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         Color var10 = new Color(var1);
         this.E = var10;
         Color var11 = new Color(var2);
         this.A = var11;
         Color var12 = new Color(var3);
         this.B = var12;
         Color var13 = new Color(var4);
         this.G = var13;
         Color var14 = new Color(var5);
         this.D = var14;
         Color var15 = new Color(var6);
         this.I = var15;
         Color var16 = new Color(var7);
         this.C = var16;
         Color var17 = new Color(var8);
         this.H = var17;
         Color var18 = new Color(var9);
         this.F = var18;
      }

      public static SwingOverlayBridge.OverlayTheme A(int var0) {
         NovaTheme.State var1 = NovaTheme.A(var0);
         return new SwingOverlayBridge.OverlayTheme(var1.C, var1.A, var1.E, var1.L, var1.I, var1.Q, var1.F, var1.P, var1.J);
      }
   }

   private static final class ScrollBarStyle extends BasicScrollBarUI {
      @Override
      protected void configureScrollBarColors() {
         Color var1 = new Color(0, 0, 0, 0);
         this.trackColor = var1;
         Color var2 = new Color(94, 103, 119, 130);
         this.thumbColor = var2;
      }

      @Override
      protected JButton createDecreaseButton(int var1) {
         return this.A();
      }

      @Override
      protected JButton createIncreaseButton(int var1) {
         return this.A();
      }

      private JButton A() {
         JButton var1 = new JButton();
         Dimension var2 = new Dimension(0, 0);
         var1.setPreferredSize(var2);
         Dimension var3 = new Dimension(0, 0);
         var1.setMinimumSize(var3);
         Dimension var4 = new Dimension(0, 0);
         var1.setMaximumSize(var4);
         return var1;
      }

      @Override
      protected void paintTrack(Graphics var1, JComponent var2, Rectangle var3) {
      }

      @Override
      protected void paintThumb(Graphics var1, JComponent var2, Rectangle var3) {
         if (this.scrollbar.isEnabled() && var3.width > 0 && var3.height > 0) {
            Graphics var5 = var1.create();
            ((Graphics2D)var5).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            boolean var6;
            if (!this.isThumbRollover() && !this.scrollbar.getValueIsAdjusting()) {
               var6 = false;
            } else {
               var6 = true;
            }

            int var7;
            if (SwingOverlayBridge.R.get() == null) {
               var7 = 0;
            } else {
               var7 = SwingOverlayBridge.R.get().W;
            }

            SwingOverlayBridge.OverlayTheme var4 = SwingOverlayBridge.OverlayTheme.A(var7);
            Color var8;
            if (var6) {
               var8 = SwingOverlayBridge.A(var4.I, 190);
            } else {
               var8 = SwingOverlayBridge.A(var4.F, 92);
            }

            ((Graphics2D)var5).setColor(var8);
            ((Graphics2D)var5).fillRoundRect(var3.x + 2, var3.y, var3.width - 4, var3.height, 8, 8);
            ((Graphics2D)var5).dispose();
         }
      }
   }

   private static final class StatusPanel extends SwingOverlayBridge.CardPanel {
      private final JPanel C;
      private final JPanel E;
      private final JPanel D;

      public StatusPanel(String var1, String var2) {
         super(14);
         JPanel var13 = new JPanel();
         this.C = var13;
         FlowLayout var3 = new FlowLayout(2, 8, 0);
         JPanel var14 = new JPanel(var3);
         this.E = var14;
         BorderLayout var25 = new BorderLayout();
         JPanel var15 = new JPanel(var25);
         this.D = var15;
         BorderLayout var16 = new BorderLayout();
         this.setLayout(var16);
         EmptyBorder var17 = new EmptyBorder(11, 13, 10, 13);
         this.setBorder(var17);
         Dimension var18 = new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
         this.setMaximumSize(var18);
         JPanel var4 = new JPanel();
         var4.setOpaque(false);
         BoxLayout var19 = new BoxLayout(var4, 1);
         var4.setLayout(var19);
         JLabel var5 = new JLabel(var1);
         Font var20 = new Font("Segoe UI Variable Text", 1, 14);
         var5.setFont(var20);
         JLabel var6 = new JLabel(var2);
         Font var21 = new Font("Segoe UI Variable Text", 0, 9);
         var6.setFont(var21);
         Component var7 = var4.add(var5);
         Component var8 = var4.add(Box.createVerticalStrut(2));
         Component var9 = var4.add(var6);
         this.D.setOpaque(false);
         this.D.add(var4, "Center");
         this.add(this.D, "North");
         this.C.setOpaque(false);
         JPanel var10 = this.C;
         BoxLayout var22 = new BoxLayout(this.C, 1);
         var10.setLayout(var22);
         JPanel var11 = this.C;
         EmptyBorder var23 = new EmptyBorder(4, 0, 0, 0);
         var11.setBorder(var23);
         this.add(this.C, "Center");
         this.E.setOpaque(false);
         JPanel var12 = this.E;
         EmptyBorder var24 = new EmptyBorder(7, 0, 0, 0);
         var12.setBorder(var24);
      }

      public void A() {
         JLabel var1 = new JLabel("›");
         Font var2 = new Font("Segoe UI Variable Text", 0, 24);
         var1.setFont(var2);
         EmptyBorder var3 = new EmptyBorder(0, 8, 0, 2);
         var1.setBorder(var3);
         this.D.add(var1, "East");
      }

      public void A(String var1, String var2, Component var3) {
         BorderLayout var4 = new BorderLayout(12, 0);
         JPanel var5 = new JPanel(var4);
         var5.setOpaque(false);
         EmptyBorder var15 = new EmptyBorder(5, 0, 5, 0);
         var5.setBorder(var15);
         JPanel var6 = new JPanel();
         var6.setOpaque(false);
         BoxLayout var16 = new BoxLayout(var6, 1);
         var6.setLayout(var16);
         JLabel var7 = new JLabel(var1);
         Font var17 = new Font("Segoe UI Variable Text", 1, 12);
         var7.setFont(var17);
         JLabel var8 = new JLabel(var2);
         Font var18 = new Font("Segoe UI Variable Text", 0, 9);
         var8.setFont(var18);
         Component var10 = var6.add(var7);
         Component var11 = var6.add(Box.createVerticalStrut(2));
         Component var12 = var6.add(var8);
         var5.add(var6, "Center");
         var5.add(var3, "East");
         if (this.C.getComponentCount() > 0) {
            JSeparator var9 = new JSeparator();
            Color var19 = new Color(255, 255, 255, 14);
            var9.setForeground(var19);
            Component var13 = this.C.add(var9);
         }

         Component var14 = this.C.add(var5);
      }

      public void B(Component var1) {
         Component var2 = this.C.add(var1);
      }

      public void A(String var1) {
         JLabel var2 = new JLabel(var1);
         Font var4 = new Font("Segoe UI Semibold", 0, 9);
         var2.setFont(var4);
         EmptyBorder var5 = new EmptyBorder(8, 2, 0, 0);
         var2.setBorder(var5);
         Component var3 = this.C.add(var2);
      }

      public void A(Component var1) {
         if (this.E.getParent() == null) {
            this.add(this.E, "South");
         }

         Component var2 = this.E.add(var1);
      }
   }
}
