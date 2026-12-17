package nx;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public final class en {
   public static final int a = -702800865;
   public static final int b = -855310;
   public static final int c = -3946802;
   public static final int d = -1775376;
   public static final int e = 14;
   public static final int f = 13;
   public static final int g = 3;
   public static final int h = 15;

   private en() {
   }

   private static at f() {
      return co.aJ;
   }

   public static int a() {
      return 0xFF000000 | (f() != null ? f().r.d() : 15878763);
   }

   public static int b() {
      return 0xFF000000 | (f() != null ? f().t.d() : 15921909);
   }

   public static int c() {
      int var0 = f() != null ? f().u.d().intValue() : 90;
      int var1 = (int)Math.round(Math.max(0, Math.min(100, var0)) * 2.55);
      return var1 << 24 | (f() != null ? f().s.d() : 1316636);
   }

   public static int d() {
      return f() != null ? (int)Math.round(f().v.d() * 2.55) : 204;
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      ek.a(var0, var1 - var3, var2 - var3, var1 + var3, var2 + var3, 0.0F, var4, 0, 5, 255);
   }

   public static void b(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      ek.a(var0, var1, var2 - 5, var3, var2 + 5, 0.0F, var4, 0, 4, 255);
   }

   public static int e() {
      return f() != null ? f().w.d().intValue() : 5;
   }

   public static int a(int var0, int var1) {
      return var0 <= 0 ? var1 : var0 * (var1 + 3) - 3;
   }

   public static void c(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      int var5 = c();
      int var6 = Math.min(e(), var4 / 2);
      if (eq.a()) {
         int var7 = (var5 >>> 24) * 4 / 5 << 24 | (var5 & 16711422) / 2 + 461846;
         ek.a(var0, var1, var2, var1 + var3, var2 + var4, var6 + 3, var7, a(), d() > 0 ? 3 : 0, d() > 0 ? d() : 255);
      } else {
         ek.a(var0, var1, var2, var1 + var3, var2 + var4, var6 + 3, var5, a(), d() > 0 ? 3 : 1, d() > 0 ? d() : 255);
      }
   }

   public static Component a(String var0) {
      return ef.a(var0);
   }

   public static String a(Font var0, String var1, int var2) {
      if (ef.a(a(var1)) <= var2) {
         return var1;
      } else {
         String var3 = var1;

         while (!var3.isEmpty() && ef.a(a(var3 + "…")) > var2) {
            var3 = var3.substring(0, var3.length() - 1);
         }

         return var3 + "…";
      }
   }

   public static void a(GuiGraphicsExtractor var0, Font var1, int var2, boolean var3, String var4) {
      int var5 = ef.a(a(var4)) + 20;
      int var6 = var3 ? var2 - var5 : 0;
      c(var0, var6, 0, var5, 13);
      if (d() > 0) {
         a(var0, var6 + 7, 6, 6, a());
      } else {
         eq.a(var0, var6 + 6, 5, var6 + 9, 8, 1, a());
      }

      ef.a(var0, a(var4), (double)(var6 + 13), 3.0, b());
   }

   public static void d(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      eq.a(var0, var1, var2, var3, var4, e(), c(), a());
   }

   public static void a(GuiGraphicsExtractor var0, Font var1, int var2, String var3) {
      eq.a(var0, 0, 0, var2, 13, Math.min(e(), 6), c(), a());
      eq.a(var0, 4, 4, 7, 7, 1, a());
      ef.a(var0, var3, 11.0, 3.0, b());
   }

   public static int a(GuiGraphicsExtractor var0, Font var1, int var2, int var3, int var4, String var5) {
      ef.a(var0, var5, (double)(var2 + 6), (double)(var3 + 3), b());
      if (d() > 0) {
         a(var0, var2 + var4 - 10, var3 + 6, 9, a());
         b(var0, var2 + 2, var3 + 14, var2 + var4 - 2, a());
         return var3 + 14;
      } else {
         int var6 = var2 + var4 - 11;
         eq.a(var0, var6, var3 + 3, var6 + 6, var3 + 9, 1, a());
         var0.fill(var2 + 5, var3 + 14 - 1, var2 + var4 - 5, var3 + 14, a() & 16777215 | 1426063360);
         return var3 + 14;
      }
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3) {
      eq.a(var0, var1, var2, var1 + 3, var2 + 3, 1, var3);
   }

   public static void e(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4) {
      eq.a(var0, var1, var2, var3, var4, e(), c(), a());
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, float var4, int var5) {
      int var6 = Math.round((var3 - var1) * Math.max(0.0F, Math.min(1.0F, var4)));
      if (var6 > 0) {
         var0.fill(var1, var2, var1 + var6, var2 + 1, var5);
      }

      if (var6 > 2 && d() > 0) {
         a(var0, var1 + var6, var2, 4, var5);
      }
   }

   public static String a(int var0) {
      int var1 = Math.max(0, var0) / 20;
      return var1 >= 3600 ? String.format("%d:%02d:%02d", var1 / 3600, var1 / 60 % 60, var1 % 60) : String.format("%d:%02d", var1 / 60, var1 % 60);
   }
}
