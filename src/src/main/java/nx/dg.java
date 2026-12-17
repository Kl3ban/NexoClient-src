package nx;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;

public final class dg {
   private static boolean a;
   private static boolean b;
   private static boolean c;
   private static float d;
   private static float e;
   private static float f = 90.0F;
   private static float g;
   private static float h;
   private static float i;
   private static float j;

   private dg() {
   }

   static boolean a() {
      return b;
   }

   public static boolean b() {
      return a;
   }

   public static float a(LocalPlayer var0) {
      return a ? d : var0.getYRot();
   }

   public static float b(LocalPlayer var0) {
      return a ? e : var0.getXRot();
   }

   static void a(LocalPlayer var0, float var1, float var2, float var3) {
      if (!a) {
         d = var0.getYRot();
         e = var0.getXRot();
         a = true;
      }

      f = var3;
      b = true;
      a(var1, var2);
   }

   static void c() {
      a = false;
      b = false;
   }

   private static boolean a(float var0, float var1) {
      float var2 = Mth.wrapDegrees(var0 - d);
      float var3 = var1 - e;
      float var4 = (float)Math.sqrt(var2 * var2 + var3 * var3);
      float var5 = var4 <= f ? 1.0F : f / var4;
      d += var2 * var5;
      e = Mth.clamp(e + var3 * var5, -90.0F, 90.0F);
      return var5 >= 1.0F;
   }

   public static void c(LocalPlayer var0) {
      if (a) {
         if (var0.isPassenger()) {
            c();
         } else if (!b && a(var0.getYRot(), var0.getXRot())) {
            var0.setYRot(d);
            var0.yRotO = d;
            var0.yBob = var0.yBobO = d;
            a = false;
         } else {
            b = false;
            g = var0.getYRot();
            h = var0.getXRot();
            i = var0.yBob;
            j = var0.xBob;
            var0.setYRot(d);
            var0.setXRot(e);
            c = true;
         }
      }
   }

   public static void d(LocalPlayer var0) {
      if (c) {
         c = false;
         var0.setYRot(g);
         var0.setXRot(h);
         var0.yRotO = g;
         var0.xRotO = h;
         var0.yBobO = i;
         var0.xBobO = j;
         var0.yBob = i + (g - i) * 0.5F;
         var0.xBob = j + (h - j) * 0.5F;
      }
   }

   public static int[] a(boolean var0, boolean var1, boolean var2, boolean var3) {
      int var4 = (var0 ? 1 : 0) - (var1 ? 1 : 0);
      int var5 = (var2 ? 1 : 0) - (var3 ? 1 : 0);
      if (c && (var4 != 0 || var5 != 0)) {
         double var6 = g - Math.toDegrees(Math.atan2(var5, var4));
         double var8 = Math.toRadians(Math.round(Mth.wrapDegrees(var6 - d) / 45.0) * 45.0);
         return new int[]{(int)Math.round(Math.cos(var8)), (int)(-Math.round(Math.sin(var8)))};
      } else {
         return null;
      }
   }
}
