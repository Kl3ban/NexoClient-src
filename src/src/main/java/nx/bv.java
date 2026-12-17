package nx;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;

public final class bv {
   private static final int a = 5;
   private static final Map<bx, float[]> b = new IdentityHashMap<>();
   private static final Map<bx, float[]> c = new IdentityHashMap<>();
   private static final Set<bx> d = new HashSet<>();
   private static int e;
   private static int f;
   private static long g;
   private static float h;

   private bv() {
   }

   private static List<bx> b() {
      ArrayList var0 = new ArrayList();

      for (cn var2 : co.a) {
         if (var2 instanceof bx var3 && var3 != co.aI && var3.m() && var3.d()) {
            var0.add(var3);
         }
      }

      return var0;
   }

   private static boolean c() {
      return co.aJ != null && co.aJ.f.b() && Minecraft.getInstance().player != null;
   }

   public static int a(int var0) {
      if (!c()) {
         return 0;
      } else {
         boolean var1 = false;

         for (cn var3 : co.a) {
            var1 |= var3 instanceof bx && var3 != co.aI && var3.m();
         }

         return !var1 ? 0 : Math.max(24, Math.min(Math.min(100, var0 * 18 / 100), var0 - 236));
      }
   }

   public static void a(int var0, int var1) {
      e = var0;
      f = var1;
   }

   public static boolean a() {
      return Minecraft.getInstance().gui.screen() instanceof c && !c.isEmpty();
   }

   static float[] a(bx var0, int var1, int var2) {
      if (!d.add(var0)) {
         d.clear();
         d.add(var0);
      }

      if (d.size() == 1) {
         b(var1);
      }

      float[] var3 = c.get(var0);
      float[] var4 = b.get(var0);
      if (var3 == null && var4 == null) {
         return null;
      } else {
         float[] var5 = new float[]{var0.a(var1), var0.b(var2), var0.i()};
         if (var4 == null) {
            b.put(var0, var4 = (float[])var5.clone());
         }

         float[] var6 = var3 != null ? var3 : var5;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < 3; var8++) {
            var4[var8] += (var6[var8] - var4[var8]) * h;
            var7 = Math.max(var7, Math.abs(var6[var8] - var4[var8]) * (var8 == 2 ? 60 : 1));
         }

         if (var7 < 0.4F) {
            if (var3 == null) {
               b.remove(var0);
               return null;
            }

            System.arraycopy(var6, 0, var4, 0, 3);
         }

         return var4;
      }
   }

   private static void b(int var0) {
      long var1 = System.nanoTime();
      float var3 = Math.min(0.1F, (float)(var1 - g) / 1.0E9F);
      g = var1;
      h = co.aJ.e.b() ? 1.0F - (float)Math.exp(-var3 * 11.0F) : 1.0F;
      c.clear();
      if (c() && Minecraft.getInstance().gui.screen() instanceof c && f - e >= 12) {
         List var4 = b();
         if (!var4.isEmpty()) {
            int var5 = Math.min(f - e, 100);
            int var6 = var0 - 12;
            float var7 = a(var4, var6, (float)var5);
            float var8 = (var5 - 5) / 2.0F;
            if (!(var7 >= 0.5F) && !(var8 < 16.0F)) {
               float var9 = 0.0F;
               float var10 = 0.0F;

               for (bx var12 : var4) {
                  var9 += var12.e() * a(var12, 1.0F, var8) + 5.0F;
               }

               int var15 = 0;

               while (var15 < var4.size() - 1 && var10 < var9 / 2.0F) {
                  var10 += ((bx)var4.get(var15)).e() * a((bx)var4.get(var15++), 1.0F, var8) + 5.0F;
               }

               List var16 = var4.subList(0, var15);
               List var13 = var4.subList(var15, var4.size());
               float var14 = Math.min(a(var16, var6, var8), a(var13, var6, var8));
               a(var16, var14, e, var8, var0);
               a(var13, var14, e + var8 + 5.0F, var8, var0);
            } else {
               a(var4, var7, e, var5, var0);
            }
         }
      }
   }

   private static float a(List<bx> var0, int var1, float var2) {
      float var3 = 1.0F;

      while (var3 > 0.15F && a(var0, var3, var2) > var1) {
         var3 -= 0.02F;
      }

      return var3;
   }

   private static float a(List<bx> var0, float var1, float var2) {
      float var3 = -5.0F;

      for (bx var5 : var0) {
         var3 += var5.e() * a(var5, var1, var2) + 5.0F;
      }

      return var3;
   }

   private static void a(List<bx> var0, float var1, float var2, float var3, int var4) {
      float var5 = (var4 - a(var0, var1, var3)) / 2.0F;

      for (bx var7 : var0) {
         float var8 = a(var7, var1, var3);
         c.put(var7, new float[]{var5, var2 + (var3 - var7.f() * var8) / 2.0F, var8});
         var5 += var7.e() * var8 + 5.0F;
      }
   }

   private static float a(bx var0, float var1, float var2) {
      return Math.min(var1 * Math.min(1.0F, var0.i()), var2 / Math.max(1, var0.f()));
   }
}
