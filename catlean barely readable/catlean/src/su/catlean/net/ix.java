package su.catlean.net;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.flow.FlowControlHandler;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.proxy.Socks4ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.UnconfiguredPipelineHandler.Inbound;
import net.minecraft.network.UnconfiguredPipelineHandler.Outbound;

public final class ix extends ChannelInitializer {
   final ve l;
   private static final long a = xf.a(3109203673812186924L, 7585002072618771301L, MethodHandles.lookup().lookupClass()).a(116940466002344L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   ix(ve var1) {
      this.l = var1;
   }

   protected void X(SocketChannel var1, long var2) {
      var2 = a ^ var2;
      int k = xm.a<"m">(8013773711162012931L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"t">(15665, 4025003480552528463L ^ var2));
      int i = k;
      ChannelPipeline channelpipeline = var1.pipeline();
      ChannelHandler[] achannelhandler = new ChannelHandler[]{new FlowControlHandler()};
      ChannelPipeline channelpipeline1 = channelpipeline.addLast(achannelhandler)
         .addLast(a<"t">(25183, 5452948873854125344L ^ var2), (ChannelHandler)(new ReadTimeoutHandler((int)e)))
         .addLast(a<"t">(27015, 1445090654476111611L ^ var2), (ChannelHandler)(new Inbound()))
         .addLast(a<"t">(18618, 2022324859192160199L ^ var2), (ChannelHandler)(new Outbound()));
      achannelhandler = new ChannelHandler[1];

      ChannelHandler[] achannelhandler1;
      byte b0;
      ProxyHandler proxyhandler;
      label27: {
         try {
            achannelhandler1 = achannelhandler;
            b0 = 0;
            if (this.l.E()) {
               proxyhandler = new Socks4ProxyHandler(new InetSocketAddress(this.l.D(), this.l.c()), this.l.L());
               break label27;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 8057713449392370295L, var2);
         }

         proxyhandler = new Socks5ProxyHandler(new InetSocketAddress(this.l.D(), this.l.c()), this.l.L(), this.l.k());
      }

      achannelhandler1[b0] = proxyhandler;
      ChannelPipeline channelpipeline2 = channelpipeline1.addLast(achannelhandler);
      achannelhandler = new ChannelHandler[]{new id()};
      channelpipeline2.addLast(achannelhandler);
      k = i;
      if (var2 > 0L) {
         if (i != 0) {
            return;
         }

         k = xm.a<"m">(8057186879820796058L, var2);
      }

      int j = k;
      xm.a<"m">(++j, 8061271939689998027L, var2);
   }

   public void initChannel(Channel var1) {
      long i = a ^ 24943948647079L;
      long j = i ^ 108823892239431L;
      this.X((SocketChannel)var1, j);
   }

   static {
      long k = a ^ 45477663549813L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int lx = 1; lx < 8; lx++) {
         abyte2[lx] = (byte)(k << lx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u00ce\tL?\u0018#P\u00df\u00ad/\".\u0096\u00f4\u00b4\u00bd-\u008a\u0001\u008e\u000b\u00e6\u00aa\u0014\u001c\u0099\u00f1|\u0015\u009b\u0086e\u00b1\u009c6!\u00d3Z_\u00be(S\u0013\u00aa\u000f\u00cdH\u00a2\u000b\u00d8\u00e5Il\u0089\u00e2l\u00ee\u00eb.\u000f\u00fb\u0096`.b\u00f3`\u00c8\u00ef\u009e\u0092\u00ed\u00ad\u00c0\u00a7\u00aag\u00a8\u00db\u00b1\u00fb";
      int j1 = "\u00ce\tL?\u0018#P\u00df\u00ad/\".\u0096\u00f4\u00b4\u00bd-\u008a\u0001\u008e\u000b\u00e6\u00aa\u0014\u001c\u0099\u00f1|\u0015\u009b\u0086e\u00b1\u009c6!\u00d3Z_\u00be(S\u0013\u00aa\u000f\u00cdH\u00a2\u000b\u00d8\u00e5Il\u0089\u00e2l\u00ee\u00eb.\u000f\u00fb\u0096`.b\u00f3`\u00c8\u00ef\u009e\u0092\u00ed\u00ad\u00c0\u00a7\u00aag\u00a8\u00db\u00b1\u00fb"
         .length();
      char c0 = '(';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 5551842706949358566L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00e0\u00c1\u000f\u00d6ml\u00e6\u00a3\u00f1~a\u00dcP\u008c$4\u00aeZ\u00f8\u00e8I\u0093\u00f7\u0095Q\u00a8\u00b4@\u00d6\u00cc\f$\u00f5\u00fe\u00db\u0083\u00b8\u0017\u00c7\u00ee\u0010\u00bf\u00a3\u0096\u000eu2\u00a1\u0080\u00dd}\u0010\u00cf\u00cf\u00d5X\u00f4";
                  j1 = "\u00e0\u00c1\u000f\u00d6ml\u00e6\u00a3\u00f1~a\u00dcP\u008c$4\u00aeZ\u00f8\u00e8I\u0093\u00f7\u0095Q\u00a8\u00b4@\u00d6\u00cc\f$\u00f5\u00fe\u00db\u0083\u00b8\u0017\u00c7\u00ee\u0010\u00bf\u00a3\u0096\u000eu2\u00a1\u0080\u00dd}\u0010\u00cf\u00cf\u00d5X\u00f4"
                     .length();
                  c0 = '(';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2461;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ix", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ix" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
