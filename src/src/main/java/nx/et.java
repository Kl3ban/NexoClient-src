package nx;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public final class et {
   private et() {
   }

   public static float a(double var0) {
      return (float)(var0 / Minecraft.getInstance().getWindow().getGuiScale());
   }

   public static void a(GuiGraphicsExtractor var0, AABB var1, int var2, float var3) {
      ep.a[] var4 = new ep.a[8];

      for (int var5 = 0; var5 < 8; var5++) {
         double var14 = (var5 & 1) == 0 ? var1.minX : var1.maxX;
         double var8 = (var5 & 2) == 0 ? var1.minY : var1.maxY;
         double var10 = (var5 & 4) == 0 ? var1.minZ : var1.maxZ;
         ep.a var12 = ep.a(new Vec3(var14, var8, var10));
         if (var12 == null || var12.c()) {
            return;
         }

         var4[var5] = var12;
      }

      for (int var13 = 0; var13 < 8; var13++) {
         for (byte var6 = 1; var6 <= 4; var6 <<= 1) {
            int var7 = var13 | var6;
            if (var7 != var13) {
               eq.a(var0, var4[var13].a(), var4[var13].b(), var4[var7].a(), var4[var7].b(), var3, var2);
            }
         }
      }
   }

   public static void b(GuiGraphicsExtractor var0, AABB var1, int var2, float var3) {
      Vec3[] var4 = new Vec3[8];

      for (int var5 = 0; var5 < 8; var5++) {
         var4[var5] = new Vec3((var5 & 1) == 0 ? var1.minX : var1.maxX, (var5 & 2) == 0 ? var1.minY : var1.maxY, (var5 & 4) == 0 ? var1.minZ : var1.maxZ);
      }

      for (int var8 = 0; var8 < 8; var8++) {
         for (byte var6 = 1; var6 <= 4; var6 <<= 1) {
            int var7 = var8 | var6;
            if (var7 != var8) {
               a(var0, var4[var8], var4[var7], var2, var3);
            }
         }
      }
   }

   public static void a(GuiGraphicsExtractor var0, Vec3 var1, Vec3 var2, int var3, float var4) {
      ep.a[] var5 = a(var1, var2);
      if (var5 != null) {
         eq.a(var0, var5[0].a(), var5[0].b(), var5[1].a(), var5[1].b(), var4, var3);
      }
   }

   public static ep.a[] a(Vec3 var0, Vec3 var1) {
      ep.a var2 = ep.a(var0);
      ep.a var3 = ep.a(var1);
      boolean var4 = var2 != null && !var2.c();
      boolean var5 = var3 != null && !var3.c();
      if (var4 && var5) {
         return new ep.a[]{var2, var3};
      } else if (!var4 && !var5) {
         for (int var11 = 1; var11 < 8; var11++) {
            Vec3 var7 = var0.lerp(var1, var11 / 8.0);
            ep.a var8 = ep.a(var7);
            if (var8 != null && !var8.c()) {
               ep.a var9 = b(var0, var7);
               ep.a var10 = b(var1, var7);
               return var9 != null && var10 != null ? new ep.a[]{var9, var10} : null;
            }
         }

         return null;
      } else {
         ep.a var6 = var4 ? b(var1, var0) : b(var0, var1);
         if (var6 == null) {
            return null;
         } else {
            return var4 ? new ep.a[]{var2, var6} : new ep.a[]{var6, var3};
         }
      }
   }

   private static ep.a b(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1;
      Vec3 var3 = var0;
      ep.a var4 = null;

      for (int var5 = 0; var5 < 16; var5++) {
         Vec3 var6 = var2.lerp(var3, 0.5);
         ep.a var7 = ep.a(var6);
         if (var7 != null && !var7.c()) {
            var4 = var7;
            var2 = var6;
         } else {
            var3 = var6;
         }
      }

      return var4 != null ? var4 : ep.a(var1);
   }

   public static void a(GuiGraphicsExtractor var0, List<Vec3> var1, int var2, float var3) {
      ep.a var4 = null;

      for (Vec3 var6 : var1) {
         ep.a var7 = ep.a(var6);
         if (var7 != null && var7.c()) {
            var7 = null;
         }

         if (var4 != null && var7 != null) {
            eq.a(var0, var4.a(), var4.b(), var7.a(), var7.b(), var3, var2);
         }

         var4 = var7;
      }
   }

   public static boolean a(GuiGraphicsExtractor var0, Vec3 var1, Component var2, int var3) {
      return a(var0, var1, var2, var3, 1.0F);
   }

   public static boolean a(GuiGraphicsExtractor var0, Vec3 var1, Component var2, int var3, float var4) {
      ep.a var5 = ep.a(var1);
      if (var5 != null && !var5.c()) {
         Font var6 = ef.c(var4);
         int var7 = var6.width(var2);
         Matrix3x2fStack var8 = var0.pose();
         var8.pushMatrix();
         var8.translate((float)var5.a(), (float)var5.b());
         var8.scale(var4, var4);
         int var9 = -var7 / 2;
         int var10 = -9;
         eq.a(var0, var9 - 3, var10 - 2, var9 + var7 + 3, var10 + 9, var3);
         var0.text(var6, var2, var9, var10, -1, true);
         var8.popMatrix();
         return true;
      } else {
         return false;
      }
   }
}
