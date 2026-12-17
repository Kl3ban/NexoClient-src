package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

abstract class f {
   protected final c a;
   private final List<f.a> b = new ArrayList<>();

   f(c var1) {
      this.a = var1;
   }

   final void b(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.b.clear();
      this.a(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   protected abstract void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8);

   boolean a(double var1, double var3, int var5) {
      if (var5 != 0) {
         return false;
      } else {
         for (int var6 = this.b.size() - 1; var6 >= 0; var6--) {
            f.a var7 = this.b.get(var6);
            if (p.a(var1, var3, var7.a(), var7.b(), var7.c(), var7.d())) {
               var7.e().run();
               return true;
            }
         }

         return false;
      }
   }

   boolean a(double var1, double var3, double var5) {
      return false;
   }

   protected void a(
      GuiGraphicsExtractor var1, Font var2, String var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10, Runnable var11
   ) {
      boolean var12 = p.a(var8, var9, var4, var5, var6, var7);
      int var13 = var10 ? (var12 ? p.d() : p.a(192)) : (var12 ? (p.a() ? 1157627903 : -14012618) : p.f);
      eq.a(var1, var4, var5, var4 + var6, var5 + var7, var13);
      int var14 = var10 ? (p.a() ? -1 : -16052976) : (var12 ? p.h : p.i);
      var1.text(var2, var3, var4 + (var6 - var2.width(var3)) / 2, var5 + (var7 - 8) / 2, var14, false);
      this.b.add(new f.a(var4, var5, var6, var7, var11));
   }

   protected void a(GuiGraphicsExtractor var1, Font var2, String var3, int var4, int var5, int var6, int var7, int var8, int var9, Runnable var10) {
      boolean var11 = p.a(var8, var9, var4, var5, var6, var7);
      eq.a(var1, var4, var5, var4 + var6, var5 + var7, var11 ? -3127224 : -1063242700);
      var1.text(var2, var3, var4 + (var6 - var2.width(var3)) / 2, var5 + (var7 - 8) / 2, -1, false);
      this.b.add(new f.a(var4, var5, var6, var7, var10));
   }

   protected void a(GuiGraphicsExtractor var1, Font var2, o var3, int var4, int var5, int var6, int var7) {
      var3.a(var1, var2, var4, var5, var6, var7);
      this.b.add(new f.a(var4, var5, var6, var7, () -> this.a.a(var3)));
   }

   protected void a(int var1, int var2, int var3, int var4, Runnable var5) {
      this.b.add(new f.a(var1, var2, var3, var4, var5));
   }

   protected static void a(GuiGraphicsExtractor var0, Font var1, String var2, int var3, int var4) {
      var0.text(var1, var2, var3, var4, p.i, false);
   }

   record a(int a, int b, int c, int d, Runnable e) {
   }
}
