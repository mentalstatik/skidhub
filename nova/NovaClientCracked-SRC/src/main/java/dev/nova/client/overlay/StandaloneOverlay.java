package dev.nova.client.overlay;

import dev.nova.client.platform.WindowsTaskbarOverlay;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.RepaintManager;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public final class StandaloneOverlay {
   private static final int L = 310;
   private static final int F = 307;
   private static final int N = 44;
   private static final int O = 20;
   private static final int H = 6;
   private static final StandaloneOverlay.State[] M;
   private static JFrame C;
   private static StandaloneOverlay.Panel A;
   private static Point K;
   private static Path E;
   private static Timer G;
   private static long D = -1L;
   private static long B = -1L;
   private static boolean J;
   private static boolean I;

   private StandaloneOverlay() {
   }

   public static void A(String[] var0) {
      String var1 = System.setProperty("java.awt.headless", "false");
      if (GraphicsEnvironment.isHeadless()) {
         System.err.println("[StandaloneOverlayMain] AWT is headless; overlay cannot open.");
      } else {
         Path var2;
         if (var0.length > 0 && !var0[0].isBlank()) {
            var2 = Paths.get(var0[0]);
         } else {
            var2 = null;
         }

         C(var2);
      }
   }

   public static void C(Path var0) {
      String var1 = System.setProperty("java.awt.headless", "false");
      if (GraphicsEnvironment.isHeadless()) {
         System.err.println("[StandaloneOverlayMain] AWT is headless; overlay cannot open.");
      } else {
         Path var2;
         if (var0 == null) {
            var2 = null;
         } else {
            var2 = var0.toAbsolutePath();
         }

         SwingUtilities.invokeLater(() -> A(var2));
      }
   }

   private static void A(Path var0) {
      E = var0;
      if (C != null) {
         JFrame var1 = C;
         WindowsTaskbarOverlay.C(C);
         var1.setVisible(true);
         C.toFront();
         B(E);
      } else {
         E(var0);
      }
   }

   private static void E(Path var0) {
      E = var0;
      JFrame var2 = new JFrame();
      C = var2;
      C.setUndecorated(true);
      C.setAlwaysOnTop(true);
      C.setFocusableWindowState(false);
      C.setAutoRequestFocus(false);
      JFrame var3 = C;
      Color var8 = new Color(0, 0, 0, 0);
      var3.setBackground(var8);
      StandaloneOverlay.Panel var4 = new StandaloneOverlay.Panel();
      A = var4;
      A.setOpaque(false);
      StandaloneOverlay.Panel var5 = A;
      Color var9 = new Color(0, 0, 0, 0);
      var5.setBackground(var9);
      A.setDoubleBuffered(true);
      RepaintManager.currentManager(A).setDoubleBufferingEnabled(true);
      StandaloneOverlay.MouseHandler var1 = new StandaloneOverlay.MouseHandler();
      A.addMouseListener(var1);
      A.addMouseMotionListener(var1);
      C.setContentPane(A);
      JFrame var6 = C;
      Dimension var10 = new Dimension(310, 307);
      var6.setSize(var10);
      C.setLocation(34, 34);
      JFrame var11 = C;
      WindowsTaskbarOverlay.C(C);
      var11.setVisible(true);
      C.toFront();
      Timer var7 = new Timer(60, var0x -> B(E));
      G = var7;
      G.setCoalesce(true);
      G.start();
      B(E);
   }

   private static void A() {
      if (G != null) {
         G.stop();
         G = null;
      }

      if (C != null) {
         C.dispose();
         C = null;
      }

      A = null;
      K = null;
      D = -1L;
      B = -1L;
      J = false;
      I = false;
   }

   private static void B(Path var0) {
      if (var0 != null && Files.exists(var0)) {
         long var1;
         long var3;
         try {
            var3 = Files.getLastModifiedTime(var0).toMillis();
            var1 = Files.size(var0);
         } catch (Exception var32) {
            return;
         }

         if (var3 != D || var1 != B) {
            Properties var26 = new Properties();

            label94: {
               Throwable var28;
               try {
                  label92: {
                     BufferedReader var5 = Files.newBufferedReader(var0);

                     try {
                        var26.load(var5);
                     } catch (Throwable var33) {
                        var28 = var33;
                        if (var5 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var31) {
                              var33.addSuppressed(var31);
                           }
                        }
                        break label92;
                     }

                     if (var5 != null) {
                        var5.close();
                     }
                     break label94;
                  }
               } catch (Exception var34) {
                  return;
               }

               try {
                  throw dev.nova.client.util.ReconstructedExceptions.rethrow(var28);
               } catch (Exception var30) {
                  return;
               }
            }

            boolean var27 = false;
            StandaloneOverlay.State[] var6 = M;
            int var7 = M.length;

            for (int var8 = 0; var8 < var7; var8++) {
               StandaloneOverlay.State var14 = var6[var8];
               StandaloneOverlay.State var9 = var14;
               StandaloneOverlay.State var15 = var9;
               String var10 = var15.C;
               boolean var16 = "baccarat".equals(var10);
               if (var16) {
                  boolean var17 = var26.containsKey("baccarat.enabled");
                  if (!var17) {
                     var10 = "blackjack";
                  }
               }

               String var22 = var10 + ".enabled";
               String var18 = var26.getProperty(var22, "false");
               boolean var11 = Boolean.parseBoolean(var18);
               String var23 = var10 + ".info";
               String var19 = var26.getProperty(var23, "");
               String var12 = var19.trim();
               StandaloneOverlay.State var24 = var9;
               boolean var25 = var24.A(var11, var12);
               boolean var20 = var27 | var25;
               var27 = var20;
            }

            D = var3;
            B = var1;
            if (var27 && A != null) {
               A.repaint(0, 0, A.getWidth(), A.getHeight());
            }
         }
      }
   }

   private static Rectangle A(int var0) {
      return new Rectangle(var0 - 14 - 20, 11, 20, 20);
   }

   private static Rectangle B(int var0) {
      Rectangle var1 = A(var0);
      return new Rectangle(var1.x - 6 - 20, var1.y, 20, 20);
   }

   private static boolean A(Point var0, Rectangle var1) {
      boolean var2;
      if (var0 != null && var1 != null && var1.contains(var0)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static void A(Graphics2D var0, Rectangle var1, String var2, boolean var3, Color var4) {
      if (var3) {
         var4 = var4.brighter();
      }

      Color var5 = new Color(var4.getRed(), var4.getGreen(), var4.getBlue(), 245);
      var0.setColor(var5);
      var0.fillRoundRect(var1.x, var1.y, var1.width, var1.height, 7, 7);
      Color var9 = new Color(255, 255, 255, 235);
      var0.setColor(var9);
      Font var10;
      byte var12;
      if ("-".equals(var2)) {
         var12 = 15;
      } else {
         var12 = 11;
      }

      var10 = new Font("Segoe UI", 1, var12);
      var0.setFont(var10);
      FontMetrics var6 = var0.getFontMetrics();
      int var7 = var1.x;
      int var8 = var1.y;
      int var11 = var6.getAscent();
      var0.drawString(var2, var7 + (var1.width - var6.stringWidth(var2)) / 2, var8 + (var1.height - var6.getHeight()) / 2 + var11 - 1);
   }

   private static String A(String var0, FontMetrics var1, int var2) {
      if (var1.stringWidth(var0) <= var2) {
         return var0;
      }

      int var3;
      for (var3 = var0.length(); var3 > 0; var3 += -1) {
         String var6 = var0.substring(0, var3);
         String var7 = var6 + "...";
         int var4 = var1.stringWidth(var7);
         if (var4 <= var2) {
            break;
         }
      }

      String var5;
      if (var3 <= 0) {
         var5 = "...";
      } else {
         var5 = var0.substring(0, var3) + "...";
      }

      return var5;
   }

   static {
      StandaloneOverlay.State[] var1 = new StandaloneOverlay.State[7];
      StandaloneOverlay.State var0 = new StandaloneOverlay.State("Paper", "paper");
      var1[0] = var0;
      StandaloneOverlay.State var2 = new StandaloneOverlay.State("50/50", "fifty");
      var1[1] = var2;
      StandaloneOverlay.State var3 = new StandaloneOverlay.State("45/45", "forty");
      var1[2] = var3;
      StandaloneOverlay.State var4 = new StandaloneOverlay.State("Black jack", "blackjack");
      var1[3] = var4;
      StandaloneOverlay.State var5 = new StandaloneOverlay.State("Baccarat", "baccarat");
      var1[4] = var5;
      StandaloneOverlay.State var6 = new StandaloneOverlay.State("Russian", "russian");
      var1[5] = var6;
      StandaloneOverlay.State var7 = new StandaloneOverlay.State("Scoreboard", "scoreboard");
      var1[6] = var7;
      M = var1;
   }

   private static final class MouseHandler extends MouseAdapter {
      @Override
      public void mousePressed(MouseEvent var1) {
         if (StandaloneOverlay.C != null && StandaloneOverlay.A != null) {
            Point var2 = var1.getPoint();
            StandaloneOverlay.J = StandaloneOverlay.A(var2, StandaloneOverlay.A(StandaloneOverlay.A.getWidth()));
            StandaloneOverlay.I = StandaloneOverlay.A(var2, StandaloneOverlay.B(StandaloneOverlay.A.getWidth()));
            if (!StandaloneOverlay.J && !StandaloneOverlay.I && var2.y <= 52) {
               StandaloneOverlay.K = var1.getPoint();
               StandaloneOverlay.A.setCursor(Cursor.getPredefinedCursor(13));
            }

            StandaloneOverlay.A.repaint();
         }
      }

      @Override
      public void mouseReleased(MouseEvent var1) {
         if (StandaloneOverlay.A != null) {
            Point var2 = var1.getPoint();
            boolean var3 = StandaloneOverlay.J;
            boolean var4 = StandaloneOverlay.I;
            StandaloneOverlay.J = false;
            StandaloneOverlay.I = false;
            StandaloneOverlay.K = null;
            StandaloneOverlay.A.setCursor(Cursor.getDefaultCursor());
            StandaloneOverlay.A.repaint();
            if (var3 && StandaloneOverlay.A(var2, StandaloneOverlay.A(StandaloneOverlay.A.getWidth()))) {
               StandaloneOverlay.A();
            } else if (var4 && StandaloneOverlay.C != null && StandaloneOverlay.A(var2, StandaloneOverlay.B(StandaloneOverlay.A.getWidth()))) {
               JFrame var5 = StandaloneOverlay.C;
               WindowsTaskbarOverlay.C(StandaloneOverlay.C);
               var5.setVisible(false);
            }
         }
      }

      @Override
      public void mouseDragged(MouseEvent var1) {
         if (StandaloneOverlay.C != null && StandaloneOverlay.K != null) {
            Point var2 = var1.getLocationOnScreen();
            StandaloneOverlay.C.setLocation(var2.x - StandaloneOverlay.K.x, var2.y - StandaloneOverlay.K.y);
         }
      }
   }

   private static final class Panel extends JPanel {
      private static final Image A;
      private static final Image B;

      @Override
      protected void paintComponent(Graphics var1) {
         super.paintComponent(var1);
         Graphics var5 = var1.create();

         try {
            int var2 = this.getWidth();
            int var3 = this.getHeight();
            ((Graphics2D)var5).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            ((Graphics2D)var5).setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            ((Graphics2D)var5).setComposite(AlphaComposite.SrcOver);
            Color var6 = new Color(0, 0, 0, 155);
            ((Graphics2D)var5).setColor(var6);
            ((Graphics2D)var5).fillRoundRect(7, 8, var2 - 14, var3 - 9, 24, 24);
            Color var19 = new Color(10, 13, 24, 253);
            Color var23 = new Color(3, 5, 12, 253);
            GradientPaint var7 = new GradientPaint(0.0F, 0.0F, var19, var2, var3, var23);
            ((Graphics2D)var5).setPaint(var7);
            ((Graphics2D)var5).fillRoundRect(4, 3, var2 - 8, var3 - 8, 22, 22);
            Color var20 = new Color(79, 124, 255, 210);
            Color var24 = new Color(139, 66, 255, 220);
            GradientPaint var8 = new GradientPaint(5.0F, 4.0F, var20, var2 - 5, var3 - 6, var24);
            ((Graphics2D)var5).setPaint(var8);
            BasicStroke var9 = new BasicStroke(1.0F);
            ((Graphics2D)var5).setStroke(var9);
            ((Graphics2D)var5).drawRoundRect(4, 3, var2 - 9, var3 - 9, 21, 21);
            Color var10 = new Color(255, 255, 255, 11);
            ((Graphics2D)var5).setColor(var10);
            ((Graphics2D)var5).drawRoundRect(6, 5, var2 - 13, var3 - 13, 18, 18);
            Color var21 = new Color(18, 22, 38, 160);
            Color var25 = new Color(7, 9, 18, 80);
            GradientPaint var11 = new GradientPaint(12.0F, 8.0F, var21, var2 - 12, 41.0F, var25);
            ((Graphics2D)var5).setPaint(var11);
            ((Graphics2D)var5).fillRoundRect(11, 8, var2 - 22, 31, 10, 10);
            Color var22 = new Color(83, 124, 255, 90);
            Color var26 = new Color(151, 72, 255, 90);
            GradientPaint var12 = new GradientPaint(18.0F, 43.0F, var22, var2 - 18, 43.0F, var26);
            ((Graphics2D)var5).setPaint(var12);
            ((Graphics2D)var5).drawLine(17, 43, var2 - 18, 43);
            this.B((Graphics2D)var5);
            this.A((Graphics2D)var5);
            Rectangle var13 = StandaloneOverlay.B(var2);
            boolean var15 = StandaloneOverlay.I;
            Color var17 = new Color(25, 29, 45);
            StandaloneOverlay.A((Graphics2D)var5, var13, "-", var15, var17);
            Rectangle var14 = StandaloneOverlay.A(var2);
            boolean var16 = StandaloneOverlay.J;
            Color var18 = new Color(96, 59, 218);
            StandaloneOverlay.A((Graphics2D)var5, var14, "×", var16, var18);
            this.A((Graphics2D)var5, var2);
            this.A((Graphics2D)var5, var2, var3);
         } catch (Throwable var27) {
            ((Graphics2D)var5).dispose();
            throw var27;
         }

         ((Graphics2D)var5).dispose();
      }

      private void B(Graphics2D var1) {
         if (B.getWidth(this) > 0 && B.getHeight(this) > 0) {
            boolean var2 = var1.drawImage(B, 18, 13, 22, 17, this);
         } else {
            boolean var3 = var1.drawImage(A, 18, 14, 22, 15, this);
         }
      }

      private void A(Graphics2D var1) {
         Font var2 = new Font("Segoe UI Semibold", 1, 10);
         var1.setFont(var2);
         Color var4 = new Color(247, 248, 253);
         var1.setColor(var4);
         var1.drawString("NOVA", 47, 26);
         int var3 = var1.getFontMetrics().stringWidth("NOVA");
         Font var5 = new Font("Segoe UI", 0, 10);
         var1.setFont(var5);
         Color var6 = new Color(167, 176, 204);
         var1.setColor(var6);
         var1.drawString("OVERLAY", 52 + var3, 26);
      }

      private void A(Graphics2D var1, int var2) {
         int var4 = 48;
         int var5 = var2 - 24;
         int var6 = 0;

         while (true) {
            StandaloneOverlay.State[] var36 = StandaloneOverlay.M;
            if (var6 >= var36.length) {
               return;
            }

            StandaloneOverlay.State var7;
            boolean var35;
            label86: {
               StandaloneOverlay.State[] var17 = StandaloneOverlay.M;
               StandaloneOverlay.State var18 = var17[var6];
               var7 = var18;
               StandaloneOverlay.State var37 = var7;
               String var38 = var37.C;
               boolean var19 = "blackjack".equals(var38);
               if (!var19) {
                  StandaloneOverlay.State var39 = var7;
                  String var40 = var39.C;
                  boolean var20 = "baccarat".equals(var40);
                  if (!var20) {
                     var35 = false;
                     break label86;
                  }
               }

               var35 = true;
            }

            StandaloneOverlay.State var21 = var7;
            boolean var22 = var21.A;
            if (var22) {
               GradientPaint var41;
               Color var3;
               short var94;
               if (var35) {
                  var94 = 165;
               } else {
                  var94 = 128;
               }

               var3 = new Color(70, 42, 137, var94);
               int var84 = 12 + var5;
               int var89 = var4 + 34;
               Color var90 = new Color(24, 19, 61, 130);
               var41 = new GradientPaint(12, var4, var3, var84, var89, var90);
               var1.setPaint(var41);
               int var73 = 34 - 1;
               var1.fillRoundRect(12, var4, var5, var73, 11, 11);
               Color var78 = new Color(108, 139, 255, 170);
               int var85 = 12 + var5;
               Color var91 = new Color(155, 78, 255, 180);
               GradientPaint var42 = new GradientPaint(12, var4, var78, var85, var4, var91);
               var1.setPaint(var42);
               int var74 = 34 - 1;
               var1.drawRoundRect(12, var4, var5, var74, 11, 11);
            } else if (var6 > 0) {
               int var70 = 12 + 10;
               Color var83 = new Color(255, 255, 255, 5);
               int var87 = 12 + var5;
               int var88 = var87 - 10;
               Color var93 = new Color(255, 255, 255, 16);
               GradientPaint var61 = new GradientPaint(var70, var4, var83, var88, var4, var93);
               var1.setPaint(var61);
               int var62 = 12 + 10;
               int var71 = 12 + var5;
               int var72 = var71 - 10;
               var1.drawLine(var62, var4, var72, var4);
            }

            int var8 = 12 + 13;
            int var9 = var4 + 14;
            StandaloneOverlay.State var23 = var7;
            boolean var24 = var23.A;
            if (var24) {
               Color var58 = new Color(141, 91, 255, 52);
               var1.setColor(var58);
               int var59 = var8 - 3;
               int var67 = var9 - 3;
               var1.fillOval(var59, var67, 11, 11);
               Color var60 = new Color(157, 99, 255);
               var1.setColor(var60);
            } else {
               Color var43 = new Color(117, 126, 153);
               var1.setColor(var43);
            }

            var1.fillOval(var8, var9, 5, 5);
            StandaloneOverlay.State var44 = var7;
            boolean var45 = var44.A;
            Color var63;
            if (var45) {
               var63 = new Color(250, 250, 255);
            } else {
               var63 = new Color(220, 225, 239);
            }

            String var10;
            Font var49;
            byte var77;
            label80: {
               var1.setColor(var63);
               Font var46 = new Font("Segoe UI Semibold", 1, 12);
               var1.setFont(var46);
               StandaloneOverlay.State var47 = var7;
               String var48 = var47.B;
               int var64 = 12 + 27;
               int var68 = var4 + 21;
               var1.drawString(var48, var64, var68);
               StandaloneOverlay.State var25 = var7;
               var10 = var25.A();

               if (var35) {
                  StandaloneOverlay.State var75 = var7;
                  boolean var76 = var75.A;
                  if (var76) {
                     var77 = 1;
                     break label80;
                  }
               }

               var77 = 0;
            }

            byte var82;
            label75: {
               if (var35) {
                  StandaloneOverlay.State var79 = var7;
                  boolean var80 = var79.A;
                  if (var80) {
                     var82 = 12;
                     break label75;
                  }
               }

               var82 = 11;
            }

            var49 = new Font("Segoe UI", var77, var82);
            var1.setFont(var49);
            FontMetrics var11 = var1.getFontMetrics();
            int var12 = var5 - 170;
            String var95 = StandaloneOverlay.A(var10, var11, var12);
            int var13 = var11.stringWidth(var95);
            int var26 = 12 + var5;
            int var27 = var26 - var13;
            int var28 = var27 - 13;
            int var14 = var28;
            if (var35) {
               StandaloneOverlay.State var29 = var7;
               boolean var30 = var29.A;
               if (var30) {
                  int var50 = var13 + 24;
                  int var15 = Math.max(112, var50);
                  int var31 = 12 + var5;
                  int var32 = var31 - var15;
                  int var16 = var32 - 7;
                  Color var51 = new Color(5, 7, 16, 178);
                  var1.setColor(var51);
                  int var65 = var4 + 6;
                  var1.fillRoundRect(var16, var65, var15, 21, 9, 9);
                  Color var81 = new Color(105, 139, 255, 175);
                  int var86 = var16 + var15;
                  Color var92 = new Color(157, 82, 255, 185);
                  GradientPaint var52 = new GradientPaint(var16, var4, var81, var86, var4, var92);
                  var1.setPaint(var52);
                  int var66 = var4 + 6;
                  var1.drawRoundRect(var16, var66, var15, 21, 9, 9);
                  int var53 = var15 - var13;
                  int var54 = var53 / 2;
                  int var33 = var16 + var54;
                  var14 = var33;
               }
            }

            StandaloneOverlay.State var55 = var7;
            boolean var56 = var55.A;
            Color var57;
            if (var56) {
               var57 = new Color(255, 255, 255);
            } else {
               var57 = new Color(205, 212, 232);
            }

            var1.setColor(var57);
            int var69 = var4 + 21;
            var1.drawString(var95, var14, var69);
            int var34 = var4 + 34;
            var4 = var34;
            var6++;
         }
      }

      private void A(Graphics2D var1, int var2, int var3) {
         var1.setComposite(AlphaComposite.getInstance(3, 0.28F));
         Color var5 = new Color(79, 120, 255);
         Color var6 = new Color(151, 67, 255);
         GradientPaint var4 = new GradientPaint(22.0F, var3 - 12, var5, var2 - 22, var3 - 12, var6);
         var1.setPaint(var4);
         var1.fillRoundRect(22, var3 - 13, var2 - 44, 1, 1, 1);
         var1.setComposite(AlphaComposite.SrcOver);
      }

      static {
         ImageIcon var0 = new ImageIcon(StandaloneOverlay.class.getResource("/assets/core-client/core-client-logo.png"));
         A = var0.getImage();
         ImageIcon var1 = new ImageIcon(StandaloneOverlay.class.getResource("/assets/nova/nc-logo-mark.png"));
         B = var1.getImage();
      }
   }

   private static final class State {
      private final String B;
      private final String C;
      private boolean A;
      private String D = "";

      private State(String var1, String var2) {
         this.B = var1;
         this.C = var2;
      }

      private boolean A(boolean var1, String var2) {
         String var3;
         if (var2 == null) {
            var3 = "";
         } else {
            var3 = var2.trim();
         }

         if (this.A == var1 && this.D.equals(var3)) {
            return false;
         }

         this.A = var1;
         this.D = var3;
         return true;
      }

      private String A() {
         if (this.D != null && !this.D.isBlank()) {
            return "---".equals(this.D) && this.A && "blackjack".equals(this.C) ? "Ready" : this.D;
         }

         String var1;
         if (this.A) {
            var1 = "ON";
         } else {
            var1 = "OFF";
         }

         return var1;
      }
   }
}
