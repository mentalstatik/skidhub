package dev.larp.addon.shot;

import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.Map.Entry;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public final class ShotJournal {
   private static final byte OP_PUT = 1;
   private static final byte OP_DELETE = 2;
   private final File file;
   private final File tmp;
   private final String host;
   private DataOutputStream out;
   private boolean open;

   public ShotJournal(File var1, String var2) {
      this.file = var1;
      File var14 = var1.getParentFile();
      String var16 = var1.getName() + ".tmp";
      File var12 = new File(var14, var16);
      this.tmp = var12;
      this.host = var2;
   }

   public long size() {
      return this.file.length();
   }

   public void flush() throws IOException {
      if (this.open) {
         this.out.flush();
      }
   }

   public void close() throws IOException {
      if (this.open) {
         this.out.flush();
         this.out.close();
         this.open = false;
      }
   }

   public void open() throws IOException {
      if (!this.open) {
         boolean var23;
         if (this.file.exists() && this.file.length() != 0L) {
            var23 = false;
         } else {
            var23 = true;
         }

         FileOutputStream var6 = new FileOutputStream(this.file, true);
         BufferedOutputStream var5 = new BufferedOutputStream(var6, 65536);
         DataOutputStream var2 = new DataOutputStream(var5);
         this.out = var2;
         if (var23) {
            this.writeHeader(this.out);
         }

         this.open = true;
      }
   }

   public void compact(ShotStore var1) throws IOException {
      this.close();
      FileOutputStream var4 = new FileOutputStream(this.tmp);
      BufferedOutputStream var3 = new BufferedOutputStream(var4, 65536);

      try (DataOutputStream var11 = new DataOutputStream(var3)) {
         this.writeHeader(var11);

         for (Entry var31 : var1.shotEntries()) {
            int[][] var34 = (int[][])var31.getValue();
            if (var34 != null && var1.covered().contains(var31.getKey())) {
               byte[] var45 = encodeShot(var34);
               var11.writeByte(1);
               var11.writeLong((Long)var31.getKey());
               var11.writeInt(var45.length);
               var11.write(var45);
            }
         }
      }

      try {
         Path var132 = this.tmp.toPath();
         Path var133 = this.file.toPath();
         CopyOption[] var70 = new CopyOption[2];
         StandardCopyOption var77 = StandardCopyOption.REPLACE_EXISTING;
         var70[0] = var77;
         StandardCopyOption var78 = StandardCopyOption.ATOMIC_MOVE;
         var70[1] = var78;
         Files.move(var132, var133, var70);
      } catch (AtomicMoveNotSupportedException var10) {
         Path var10000 = this.tmp.toPath();
         Path var10001 = this.file.toPath();
         CopyOption[] var72 = new CopyOption[1];
         StandardCopyOption var79 = StandardCopyOption.REPLACE_EXISTING;
         var72[0] = var79;
         Files.move(var10000, var10001, var72);
      }

      this.open();
   }

   private void writeHeader(DataOutputStream var1) throws IOException {
      var1.writeInt(1346520113);
      var1.writeInt(1);
      var1.writeUTF(this.host);
   }

   public void appendPut(long var1, int[][] var3) throws IOException {
      if (!this.open) {
         this.open();
      }

      byte[] var10 = encodeShot(var3);
      this.out.writeByte(1);
      this.out.writeLong(var1);
      this.out.writeInt(var10.length);
      this.out.write(var10);
   }

   private static int[][] decodeShot(byte[] var0) throws IOException {
      Inflater var1 = new Inflater();
      var1.setInput(var0);
      int var66 = var0.length * 3;
      ByteArrayOutputStream var17 = new ByteArrayOutputStream(var66);
      byte[] var19 = new byte[8192];

      try {
         try {
            while (!var1.finished()) {
               int var47 = var1.inflate(var19);
               if (var47 == 0) {
                  throw new IOException("shot stream cut");
               }

               var17.write(var19, 0, var47);
            }
         } catch (DataFormatException var141) {
            throw new IOException("shot corrupt", var141);
         }
      } catch (Throwable var15) {
         var1.end();
         throw var15;
      }

      var1.end();
      byte[] var89 = var17.toByteArray();
      ByteArrayInputStream var67 = new ByteArrayInputStream(var89);
      DataInputStream var23 = new DataInputStream(var67);
      int var25 = var23.readInt();
      if (var25 >= 0 && var25 <= 64) {
         int[][] var30 = new int[var25][];

         for (int var11 = 0; var11 < var25; var11++) {
            int var35 = var23.readInt();
            if (var35 != 0) {
               if (var35 < 0 || var35 > 4096) {
                  throw new IOException("bad row");
               }

               int[] var40 = new int[var35];

               for (int var14 = 0; var14 < var35; var14++) {
                  var40[var14] = var23.readInt();
               }

               var30[var11] = var40;
            }
         }

         return var30;
      } else {
         throw new IOException("bad rows");
      }
   }

   private static byte[] encodeShot(int[][] var0) {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream(8192);

      try (DataOutputStream var14 = new DataOutputStream(var1)) {
         var14.writeInt(var0.length);

         for (int[] var22 : var0) {
            if (var22 == null) {
               var14.writeInt(0);
            } else {
               var14.writeInt(var22.length);

               for (int var31 : var22) {
                  var14.writeInt(var31);
               }
            }
         }
      } catch (IOException var13) {
         throw new RuntimeException(var13);
      }

      Deflater var42 = new Deflater(-1);
      byte[] var68 = var1.toByteArray();
      var42.setInput(var68);
      var42.finish();
      int var76 = var1.size() / 2;
      ByteArrayOutputStream var45 = new ByteArrayOutputStream(var76);
      byte[] var47 = new byte[8192];

      while (!var42.finished()) {
         int var51 = var42.deflate(var47);
         var45.write(var47, 0, var51);
      }

      var42.end();
      return var45.toByteArray();
   }

   public void deleteStaleTmp() {
      if (this.tmp.exists()) {
         this.tmp.delete();
      }
   }

   public void loadOrReset(ShotStore var1) throws IOException {
      if (this.file.exists()) {
         long var6 = -1L;
         boolean var8 = false;

         try {
            Path var195 = this.file.toPath();
            OpenOption[] var95 = new OpenOption[2];
            StandardOpenOption var5 = StandardOpenOption.READ;
            var95[0] = var5;
            StandardOpenOption var132 = StandardOpenOption.WRITE;
            var95[1] = var132;

            try (FileChannel var24 = FileChannel.open(var195, var95)) {
               if (var24.size() < 10L) {
                  var8 = true;
               } else {
                  InputStream var118 = Channels.newInputStream(var24);
                  DataInputStream var29 = new DataInputStream(var118);
                  if (var29.readInt() == 1346520113 && var29.readInt() == 1 && this.host.equals(var29.readUTF())) {
                     while (true) {
                        var6 = var24.position();
                        int var41 = var29.read();
                        if (var41 < 0) {
                           break;
                        }

                        if (var41 == 1) {
                           long var139 = var29.readLong();
                           int var82 = var29.readInt();
                           if (var82 < 0 || var82 > 8388608) {
                              throw new IOException("bad put");
                           }

                           byte[] var86 = new byte[var82];
                           var29.readFully(var86);
                           int[][] var129 = decodeShot(var86);
                           var1.loadShot(var139, var129);
                        } else {
                           if (var41 != 2) {
                              throw new IOException("bad op");
                           }

                           long var113 = var29.readLong();
                           var1.removeShot(var113);
                        }
                     }
                  } else {
                     var8 = true;
                  }
               }
            }
         } catch (IOException var22) {
            if (var6 > 0L) {
               Path var10000 = this.file.toPath();
               OpenOption[] var101 = new OpenOption[1];
               StandardOpenOption var133 = StandardOpenOption.WRITE;
               var101[0] = var133;

               try (FileChannel var60 = FileChannel.open(var10000, var101)) {
                  var60.truncate(var6);
               }
            } else {
               var8 = true;
            }
         }

         if (var8 && this.file.exists()) {
            this.file.delete();
            return;
         }
      }
   }

   public void appendDelete(long var1) throws IOException {
      if (!this.open) {
         this.open();
      }

      this.out.writeByte(2);
      this.out.writeLong(var1);
   }
}
