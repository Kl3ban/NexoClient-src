package nx;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class ep {
   private static final Matrix4f a = new Matrix4f();
   private static final Matrix4f b = new Matrix4f();
   private static Vec3 c = Vec3.ZERO;
   private static boolean d;

   private ep() {
   }

   public static void a(Vec3 var0, Matrix4f var1, Matrix4f var2) {
      a.set(var1);
      b.set(var2);
      c = var0;
      d = true;
   }

   public static double a(double var0, Vec3 var2) {
      if (!d) {
         return 1080.0;
      } else {
         double var3 = var2.x - c.x;
         double var5 = var2.y + var0 / 2.0 - c.y;
         double var7 = var2.z - c.z;
         return var0 / Math.max(0.5, Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7)) * Math.abs(b.m11()) * 540.0;
      }
   }

   public static double a() {
      Window var0 = Minecraft.getInstance().getWindow();
      return var0.getWidth() / var0.getGuiScale();
   }

   public static double b() {
      Window var0 = Minecraft.getInstance().getWindow();
      return var0.getHeight() / var0.getGuiScale();
   }

   public static ep.a a(Vec3 var0) {
      if (!d) {
         return null;
      } else {
         Vector4f var1 = new Vector4f((float)(var0.x - c.x), (float)(var0.y - c.y), (float)(var0.z - c.z), 1.0F);
         var1.mul(a).mul(b);
         double var2 = a();
         double var4 = b();
         if (var1.w <= 1.0E-4F) {
            double var14 = var1.x;
            double var15 = -var1.y;
            double var10 = Math.sqrt(var14 * var14 + var15 * var15);
            if (var10 < 1.0E-6) {
               var14 = 0.0;
               var15 = 1.0;
               var10 = 1.0;
            }

            double var12 = (var2 + var4) * 2.0;
            return new ep.a(var2 / 2.0 + var14 / var10 * var12, var4 / 2.0 + var15 / var10 * var12, true);
         } else {
            double var6 = var1.x / var1.w;
            double var8 = var1.y / var1.w;
            return new ep.a((var6 + 1.0) * 0.5 * var2, (1.0 - var8) * 0.5 * var4, false);
         }
      }
   }

   public record a(double a, double b, boolean c) {
   }
}
