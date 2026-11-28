package su.catlean.setting;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SettingFactory {
   private static int[] d;
   private static final long a = xf.a(7046541155649551251L, 3923321743877181647L, MethodHandles.lookup().lookupClass()).a(32643220090237L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   @NotNull
   public static final BoolSetting i(@NotNull fh var0, @NotNull String var1, boolean var2, @Nullable Condition var3, int var4, int var5, @NotNull Function0 var6, short var7) {
      long i = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      long i1 = i ^ 10332102016119L;
      int j = (int)((i ^ 10332102016119L) >>> 32);
      int k = (int)((i ^ 10332102016119L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560880515999776697L ^ i));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801264269770341229L ^ i));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230764423608773047L ^ i));
      BoolSetting h2 = new BoolSetting(j, var1, var2, var3, k, var6, (char)l);
      var0.o().add(h2);
      return h2;
   }

   @NotNull
   public static final IntSetting L(@NotNull fh var0, @NotNull String var1, int var2, @NotNull IntRange var3, @Nullable Condition var4, long var5, @NotNull Function0 var7) {
      var5 = a ^ var5;
      long i = var5 ^ 11122864044127L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560892024541613821L ^ var5));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801280246737406505L ^ var5));
      Intrinsics.checkNotNullParameter(var3, a<"k">(21819, 3041656098410087979L ^ var5));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230752843075819763L ^ var5));
      IntSetting h9 = new IntSetting(var1, var2, var3, i, var4, var7);
      var0.o().add(h9);
      return h9;
   }

   @NotNull
   public static final FloatSetting X(
      @NotNull fh var0, @NotNull String var1, long var2, float var4, @NotNull ClosedFloatingPointRange var5, @Nullable Condition var6, @NotNull Function0 var7
   ) {
      var2 = a ^ var2;
      long i = var2 ^ 27373242355472L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560864064148038546L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801318109371066182L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"k">(9883, 8131918359501232355L ^ var2));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230710566896170396L ^ var2));
      FloatSetting hu = new FloatSetting(i, var1, var4, var5, var6, var7);
      var0.o().add(hu);
      return hu;
   }

   @NotNull
   public static final StringSetting F(@NotNull fh var0, @NotNull String var1, @NotNull String var2, @Nullable Condition var3, int var4, @NotNull Function0 var5, long var6) {
      long i = ((long)var4 << 32 | var6 << 32 >>> 32) ^ a;
      long j = i ^ 76801811776806L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(26807, 4201506822985307717L ^ i));
      Intrinsics.checkNotNullParameter(var1, a<"k">(4657, 805551227382475974L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"k">(6769, 1034601470324843662L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"k">(4766, 4221780277923425380L ^ i));
      StringSetting hb = new StringSetting(var1, var2, var3, var5, j);
      var0.o().add(hb);
      return hb;
   }

   @NotNull
   public static final KeybindSetting v(@NotNull fh var0, @NotNull String var1, long var2, @NotNull Keybind var4, @Nullable Condition var5, @NotNull Function0 var6) {
      var2 = a ^ var2;
      long i = var2 ^ 17620630376986L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560834173710497344L ^ var2));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801305116443210388L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"k">(9330, 4389536842071003093L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230740600107622478L ^ var2));
      KeybindSetting hj = new KeybindSetting(var1, var4, var6, i);
      hj.K(var5);
      var0.o().add(hj);
      return hj;
   }

   @NotNull
   public static final EnumSetting n(
      @NotNull fh var0, @NotNull String var1, @NotNull Enum var2, short var3, @Nullable Condition var4, int var5, short var6, @NotNull Function0 var7
   ) {
      long i = ((long)var3 << 48 | (long)var5 << 32 >>> 16 | (long)var6 << 48 >>> 48) ^ a;
      long j = i ^ 3611398659291L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560899124009658745L ^ i));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801281984428600749L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"k">(9330, 4389595210131460332L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230746193555718007L ^ i));
      EnumSetting hg = new EnumSetting(var1, var2, var4, var7, j);
      var0.o().add(hg);
      return hg;
   }

   @NotNull
   public static final Vector2Setting U(@NotNull fh var0, long var1, @NotNull String var3, @NotNull i4 var4, @Nullable Condition var5, @NotNull Function0 var6) {
      var1 = a ^ var1;
      long i = var1 ^ 54594386779123L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560826495425698855L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(6449, 4801354612744182003L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"k">(9330, 4389526962682586546L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230818683593476649L ^ var1));
      Vector2Setting ho = new Vector2Setting(var3, var4, i, var5, var6);
      var0.o().add(ho);
      return ho;
   }

   @NotNull
   public static final ColorSetting B(@NotNull fh var0, @NotNull String var1, @NotNull Color var2, long var3, @Nullable Condition var5, @NotNull Function0 var6) {
      var3 = a ^ var3;
      long i = var3 ^ 935004754590L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560808541416285426L ^ var3));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801337345945788454L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"k">(9330, 4389509835383070055L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230836463707255548L ^ var3));
      ColorSetting h6 = new ColorSetting(var1, var2, var5, var6, i);
      var0.o().add(h6);
      return h6;
   }

   @NotNull
   public static final BlockListSetting z(@NotNull fh var0, @NotNull String var1, @NotNull BlockList var2, long var3, @Nullable Condition var5, @NotNull Function0 var6) {
      var3 = a ^ var3;
      int i = (int)((var3 ^ 96313437697175L) >>> 56);
      long j = (var3 ^ 96313437697175L) << 8 >>> 8;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560816575645704241L ^ var3));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801357894585312485L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"k">(9330, 4389519256891120036L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230828559450928703L ^ var3));
      BlockListSetting hn = new BlockListSetting((byte)i, var1, j, var2, var5, var6);
      var0.o().add(hn);
      return hn;
   }

   @NotNull
   public static final EntityTypeListSetting H(int var0, byte var1, @NotNull fh var2, @NotNull String var3, @NotNull EntityTypeList var4, int var5, @Nullable Condition var6, @NotNull Function0 var7) {
      long i = ((long)var0 << 32 | (long)var1 << 56 >>> 32 | (long)var5 << 40 >>> 40) ^ a;
      long i1 = i ^ 88663271763671L;
      int j = (int)((i ^ 88663271763671L) >>> 32);
      int k = (int)((i ^ 88663271763671L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, a<"k">(7649, 6560805753951426757L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"k">(6449, 4801330237726006289L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(9330, 4389511523353829712L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230839173812063947L ^ i));
      EntityTypeListSetting h1 = new EntityTypeListSetting(var3, var4, j, var6, k, (char)l, var7);
      var2.o().add(h1);
      return h1;
   }

   @NotNull
   public static final ItemListSetting M(@NotNull fh var0, @NotNull String var1, @NotNull ItemList var2, long var3, @Nullable Condition var5, @NotNull Function0 var6) {
      var3 = a ^ var3;
      long i = var3 ^ 77345295912804L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560775797508619163L ^ var3));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801370092202245967L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"k">(9330, 4389472210580603406L ^ var3));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230798772265168277L ^ var3));
      ItemListSetting h_ = new ItemListSetting(var1, var2, var5, i, var6);
      var0.o().add(h_);
      return h_;
   }

   @NotNull
   public static final ButtonSetting U(@NotNull fh var0, @NotNull String var1, @NotNull Function0 var2, @Nullable Condition var3, @NotNull Function0 var4, long var5) {
      var5 = a ^ var5;
      long i = var5 ^ 79698216243944L;
      long i1 = var5 ^ 76384221774460L;
      int j = (int)((var5 ^ 76384221774460L) >>> 32);
      int k = (int)((var5 ^ 76384221774460L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560890128939330657L ^ var5));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801290977217521845L ^ var5));
      Intrinsics.checkNotNullParameter(var2, a<"k">(9330, 4389586475443525108L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"k">(3041, 4230754774161996399L ^ var5));
      ButtonSetting h4 = new ButtonSetting(var1, new CallbackPayload(i, var2), var3, j, var4, (char)k, (short)l);
      var0.o().add(h4);
      return h4;
   }

   @NotNull
   public static final ActionSetting M(int var0, int var1, @NotNull fh var2, @NotNull String var3, @NotNull ActionPayload var4, int var5, @Nullable Condition var6, @NotNull Function0 var7) {
      long i = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long i1 = i ^ 4470437928862L;
      int j = (int)((i ^ 4470437928862L) >>> 32);
      int k = (int)((i ^ 4470437928862L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, a<"k">(7649, 6560895841004912993L ^ i));
      Intrinsics.checkNotNullParameter(var3, a<"k">(6449, 4801284131351856565L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"k">(9330, 4389597220602624244L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230748957993768815L ^ i));
      ActionSetting hx = new ActionSetting(var3, j, var4, (char)k, (short)l, var6, var7);
      var2.o().add(hx);
      return hx;
   }

   @NotNull
   public static final GroupSetting U(@NotNull fh var0, @NotNull String var1, @NotNull ConditionMode var2, @NotNull Function0 var3, long var4) {
      var4 = a ^ var4;
      long i = var4 ^ 82296067473248L;
      long j = (var4 ^ 81710413422174L) >>> 16;
      int k = (int)((var4 ^ 81710413422174L) << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"k">(7649, 6560804234045000383L ^ var4));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801332857081204331L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"k">(27182, 3708141531920399729L ^ var4));
      Intrinsics.checkNotNullParameter(var3, a<"k">(3041, 4230840969754090673L ^ var4));
      Condition nl = new Condition(false, var2, i);
      GroupSetting hf = new GroupSetting(var1, j, nl, (short)k, var3);
      var0.o().add(hf);
      return hf;
   }

   @NotNull
   public static final GroupSetting N(@NotNull Module var0, long var1, @NotNull String var3, @NotNull ConditionMode var4, @NotNull Function0 var5) {
      var1 = a ^ var1;
      long i = var1 ^ 41479102008808L;
      long j = (var1 ^ 40888639204566L) >>> 16;
      int k = (int)((var1 ^ 40888639204566L) << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"k">(14676, 9098222116232797327L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(6449, 4801309628011298019L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"k">(16765, 254915551905473704L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"k">(3041, 4230736106253364793L ^ var1));
      Condition nl = new Condition(false, var4, i);
      GroupSetting hf = new GroupSetting(var3, j, nl, (short)k, var5);
      var0.o().add(hf);
      return hf;
   }

   @NotNull
   public static final FloatSetting b(
      @NotNull Module var0, @NotNull String var1, float var2, long var3, @NotNull ClosedFloatingPointRange var5, @Nullable Condition var6, @NotNull Function0 var7
   ) {
      var3 = a ^ var3;
      long i = var3 ^ 134697416733247L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(14676, 9098144677451168261L ^ var3));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801355095058438761L ^ var3));
      Intrinsics.checkNotNullParameter(var5, a<"k">(9883, 8131815157522392524L ^ var3));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230818199670114483L ^ var3));
      FloatSetting hu = new FloatSetting(i, var1, var2, var5, var6, var7);
      var0.o().add(hu);
      return hu;
   }

   @NotNull
   public static final IntSetting g(@NotNull Module var0, @NotNull String var1, int var2, @NotNull IntRange var3, @Nullable Condition var4, long var5, @NotNull Function0 var7) {
      var5 = a ^ var5;
      long i = var5 ^ 80402084477121L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(14676, 9098147196842224347L ^ var5));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801349367326902967L ^ var5));
      Intrinsics.checkNotNullParameter(var3, a<"k">(9883, 8131816507835102482L ^ var5));
      Intrinsics.checkNotNullParameter(var7, a<"k">(3041, 4230820096356980845L ^ var5));
      IntSetting h9 = new IntSetting(var1, var2, var3, i, var4, var7);
      var0.o().add(h9);
      return h9;
   }

   @NotNull
   public static final BoolSetting O(@NotNull Module var0, @NotNull String var1, boolean var2, @Nullable Condition var3, int var4, @NotNull Function0 var5, char var6, int var7) {
      long i = ((long)var4 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      long i1 = i ^ 12911665037099L;
      int j = (int)((i ^ 12911665037099L) >>> 32);
      int k = (int)((i ^ 12911665037099L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var0, a<"k">(14676, 9098199053336942685L ^ i));
      Intrinsics.checkNotNullParameter(var1, a<"k">(6449, 4801266776046286897L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"k">(3041, 4230765749049731819L ^ i));
      BoolSetting h2 = new BoolSetting(j, var1, var2, var3, k, var5, (char)l);
      var0.o().add(h2);
      return h2;
   }

   @NotNull
   public static final EnumSetting s(@NotNull Module var0, long var1, @NotNull String var3, @NotNull Enum var4, @Nullable Condition var5, @NotNull Function0 var6) {
      var1 = a ^ var1;
      long i = var1 ^ 41458069765888L;
      Intrinsics.checkNotNullParameter(var0, a<"k">(7443, 130523117149375061L ^ var1));
      Intrinsics.checkNotNullParameter(var3, a<"k">(6449, 4801314917527211638L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"k">(9330, 4389566434427237175L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"k">(3041, 4230718171752848556L ^ var1));
      EnumSetting hg = new EnumSetting(var3, var4, var5, var6, i);
      var0.o().add(hg);
      return hg;
   }

   private static final boolean h() {
      return true;
   }

   private static final boolean G() {
      return true;
   }

   private static final boolean H() {
      return true;
   }

   private static final boolean W() {
      return true;
   }

   private static final boolean Q() {
      return true;
   }

   private static final boolean Z() {
      return true;
   }

   private static final boolean p() {
      return true;
   }

   private static final boolean c() {
      return true;
   }

   private static final boolean A() {
      return true;
   }

   private static final boolean x() {
      return true;
   }

   private static final boolean w() {
      return true;
   }

   private static final boolean R() {
      return true;
   }

   private static final boolean S() {
      return true;
   }

   private static final boolean I() {
      return true;
   }

   private static final boolean a() {
      return true;
   }

   private static final boolean K() {
      return true;
   }

   private static final boolean N() {
      return true;
   }

   private static final boolean s() {
      return true;
   }

   private static final boolean D() {
      return true;
   }

   public static void u(int[] var0) {
      d = var0;
   }

   public static int[] j() {
      return d;
   }

   static {
      long l1 = a ^ 51459898888670L;
      int[] aint = new int[5];
      xm.a<"m">(aint, 1441090178948218917L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/SettingFactory/1.txt>";
      int k1 = 991 /* encrypted table #0, raw/blobs/SettingFactory/0.txt */;
      char c0 = 24;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[14];
                     h = new HashMap(13);
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "hE\u00fd\u00d3\u00ccOz7JwR\u00de\b\u0084:\u00e7R\u0092\u0019,\u00fd;\u00a1\b\u00f6\u0083\u0091\u0086\u00ca_\u0015]";
                     int k = "hE\u00fd\u00d3\u00ccOz7JwR\u00de\b\u0084:\u00e7R\u0092\u0019,\u00fd;\u00a1\b\u00f6\u0083\u0091\u0086\u00ca_\u0015]".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "W\u000b}\u00c6\u00ed\u0014\u009a7\u009d\u00f3\u00d4P\u00ab\u00f4\u00b6\u00c0";
                                 k = "W\u000b}\u00c6\u00ed\u0014\u009a7\u009d\u00f3\u00d4P\u00ab\u00f4\u00b6\u00c0".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u001e>\u00e6%\u00a9MM\u00cf\b\u001e\u00few\u0003\u00a9\u00ef;\u0010;\u00bfD\\\u0014\u001fv\u00b5\u00edZ-N\u00c1\u00a4Y\u0014";
                  k1 = "\u001e>\u00e6%\u00a9MM\u00cf\b\u001e\u00few\u0003\u00a9\u00ef;\u0010;\u00bfD\\\u0014\u001fv\u00b5\u00edZ-N\u00c1\u00a4Y\u0014".length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12234;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z0", exception);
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
         throw new RuntimeException("su/catlean/z0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9311;
      if (g[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/z0", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/z0" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
