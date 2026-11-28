package com.nexonclient.schematic;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

final class Nbt {
   private Nbt() {
   }

   static Map<String, Object> read(Path file) throws IOException {
      Map var4;
      try (InputStream raw = new BufferedInputStream(Files.newInputStream(file))) {
         raw.mark(2);
         boolean gzip = raw.read() == 31 && raw.read() == 139;
         raw.reset();
         DataInputStream in = new DataInputStream(new BufferedInputStream((InputStream)(gzip ? new GZIPInputStream(raw) : raw)));
         if (in.readByte() != 10) {
            throw new IOException("not an NBT file");
         }

         in.readUTF();
         var4 = compound(in);
      }

      return var4;
   }

   private static Map<String, Object> compound(DataInputStream in) throws IOException {
      Map<String, Object> out = new HashMap<>();

      for (int type = in.readByte(); type != 0; type = in.readByte()) {
         String name = in.readUTF();
         out.put(name, tag(in, type));
      }

      return out;
   }

   private static Object tag(DataInputStream in, int type) throws IOException {
      switch (type) {
         case 1:
            return in.readByte();
         case 2:
            return in.readShort();
         case 3:
            return in.readInt();
         case 4:
            return in.readLong();
         case 5:
            return in.readFloat();
         case 6:
            return in.readDouble();
         case 7: {
            byte[] a = new byte[in.readInt()];
            in.readFully(a);
            return a;
         }
         case 8:
            return in.readUTF();
         case 9:
            int itemType = in.readByte();
            int n = in.readInt();
            List<Object> list = new ArrayList<>(Math.max(0, n));

            for (int i = 0; i < n; i++) {
               list.add(tag(in, itemType));
            }

            return list;
         case 10:
            return compound(in);
         case 11: {
            int[] a = new int[in.readInt()];

            for (int i = 0; i < a.length; i++) {
               a[i] = in.readInt();
            }

            return a;
         }
         case 12: {
            long[] a = new long[in.readInt()];

            for (int i = 0; i < a.length; i++) {
               a[i] = in.readLong();
            }

            return a;
         }
         default:
            throw new IOException("bad NBT tag type " + type);
      }
   }

   static Map<String, Object> map(Object o) {
      return o instanceof Map ? (Map)o : Map.of();
   }

   static List<Object> list(Object o) {
      return o instanceof List ? (List)o : List.of();
   }

   static int num(Object o) {
      return o instanceof Number n ? n.intValue() : 0;
   }
}
