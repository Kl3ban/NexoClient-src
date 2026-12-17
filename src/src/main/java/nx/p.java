package nx;

import net.minecraft.client.gui.GuiGraphicsExtractor;

final class p {
   static int a;
   static int b;
   static int c;
   static int d;
   static int e;
   static int f;
   static int g;
   static int h;
   static int i;
   static int j;
   static int k;
   static final int l = -1;
   static final int m = 12;
   static final int n = 7;

   private p() {
   }

   static boolean a() {
      return co.aJ != null && co.aJ.i.a("LiquidGlass");
   }

   static boolean b() {
      return co.aJ == null || co.aJ.i.a("Minimalny");
   }

   static void c() {
      if (b()) {
         a = -938076648;
         b = -803332575;
         c = -399889873;
         e = 486539263;
         f = -533976016;
         g = 385875967;
         h = -855310;
         i = -3618610;
         j = -8947843;
         k = -12961217;
      } else if (a()) {
         a = -1677062632;
         b = 1712330791;
         c = -1474879437;
         e = 1090519039;
         f = 654311423;
         g = 520093695;
         h = -1;
         i = -1906448;
         j = -4932151;
         k = 1224736767;
      } else {
         a = -233893612;
         b = -234156784;
         c = -14999771;
         e = -14670806;
         f = -14999772;
         g = 352321535;
         h = -1775637;
         i = -7630181;
         j = -10722452;
         k = -13946824;
      }

      int var0 = d() & 16777215;
      d = Math.max(184, c >>> 24) << 24 | eu.a(c & 16777215, var0, 0.42);
   }

   static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      if (!a()) {
         if (var5 == a) {
            ek.a(var0, var1, var2, var3, var4, 14.0F, var5, 0, 1, 255);
         } else if (var5 == b) {
            ek.a(var0, var1 + 3, var2 + 3, var3, var4 - 3, 11.0F, var5, 0, 1, 255);
         } else {
            ek.a(var0, var1, var2, var3, var4, 8.0F, var5, 0, 1, 255);
         }
      } else {
         if (var5 == a) {
            ek.a(var0, var1, var2, var3, var4, 14.0F, var5, d(), 0, 255);
         } else if (var5 == b) {
            ek.a(var0, var1 + 3, var2 + 3, var3, var4 - 3, 11.0F, var5, 0, 1, 255);
         } else {
            ek.a(var0, var1, var2, var3, var4, 8.0F, var5, 0, 1, 255);
         }
      }
   }

   static int d() {
      return a(255);
   }

   static int a(int var0) {
      int var1 = co.aJ != null ? co.aJ.c.d() : 2606490;
      return var0 << 24 | var1 & 16777215;
   }

   static boolean a(double var0, double var2, int var4, int var5, int var6, int var7) {
      return var0 >= var4 && var0 < var4 + var6 && var2 >= var5 && var2 < var5 + var7;
   }

   static void a(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      if (a()) {
         eq.a(var0, var1, var2, var1 + 16, var2 + 8, 4, var3 ? d() : k);
         int var6 = var3 ? var1 + 9 : var1 + 1;
         eq.a(var0, var6, var2 + 1, var6 + 6, var2 + 7, 3, var3 ? -1 : -2235414);
      } else {
         int var4 = b() ? 4 : 1;
         eq.a(var0, var1, var2, var1 + 16, var2 + 8, var4, var3 ? d() : k);
         int var5 = var3 ? var1 + 9 : var1 + 2;
         eq.a(var0, var5, var2 + 2, var5 + 5, var2 + 6, b() ? 2 : 1, var3 ? -1 : -7630181);
      }
   }

   static void b(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      eq.a(var0, var1, var2, var1 + 8, var2 + 8, var3 ? d() : k);
      if (var3) {
         var0.fill(var1 + 3, var2 + 3, var1 + 5, var2 + 5, -1);
      }
   }

   static {
      c();
   }
}
