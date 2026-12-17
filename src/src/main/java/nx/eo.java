package nx;

import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.phys.Vec3;

public final class eo {
   private eo() {
   }

   public static eo.c a(AbstractClientPlayer var0) {
      PlayerSkin var1 = var0.getSkin();
      return new eo.c(var1.body().texturePath(), var1.model() == PlayerModelType.SLIM);
   }

   public static void a(eu var0, eo.c var1, Vec3 var2, eo.b var3, double var4, int var6) {
      if (var6 >>> 24 >= 4) {
         int var7 = var1.b() ? 3 : 4;
         double var8 = var3.c();
         double var10 = var3.d();
         double var12 = Math.toRadians(var3.b());
         ArrayList var14 = new ArrayList();

         for (int var15 = 0; var15 < 2; var15++) {
            boolean var16 = var15 == 1;
            double var17 = var16 ? 0.25 : 0.0;
            var14.add(new eo.a(-4.0, 24.0, -4.0, 4.0, 32.0, 4.0, var16 ? 32 : 0, 0, 8, 8, 8, var16 ? 0.5 : 0.0, 24.0, var12, 0.0));
            var14.add(new eo.a(-4.0, 12.0, -2.0, 4.0, 24.0, 2.0, 16, var16 ? 32 : 16, 8, 12, 4, var17, 24.0, 0.0, 0.0));
            var14.add(new eo.a(4.0, 12.0, -2.0, 4 + var7, 24.0, 2.0, 40, var16 ? 32 : 16, var7, 12, 4, var17, 22.0, var8, var10));
            var14.add(new eo.a(-4 - var7, 12.0, -2.0, -4.0, 24.0, 2.0, var16 ? 48 : 32, 48, var7, 12, 4, var17, 22.0, -var8, -var10));
            var14.add(new eo.a(0.0, 0.0, -2.0, 4.0, 12.0, 2.0, 0, var16 ? 32 : 16, 4, 12, 4, var17, 12.0, -var8, 0.0));
            var14.add(new eo.a(-4.0, 0.0, -2.0, 0.0, 12.0, 2.0, var16 ? 0 : 16, 48, 4, 12, 4, var17, 12.0, var8, 0.0));
         }

         double var25 = Math.toRadians(var3.a());
         Vec3 var26 = new Vec3(-Math.cos(var25), 0.0, -Math.sin(var25));
         Vec3 var18 = new Vec3(-Math.sin(var25), 0.0, Math.cos(var25));
         double var19 = 0.05859375 * var4;
         ArrayList var21 = new ArrayList();
         ArrayList var22 = new ArrayList();

         for (eo.a var24 : var14) {
            var22.add(var21.size());
            var21.add(a(var24, var2, var26, var18, var19));
         }

         var22.sort(Comparator.comparingDouble(var2x -> -a((Vec3[])var21.get(var2x)).distanceToSqr(var0.w) + (var2x >= 6 ? 0.02 : 0.0)));

         for (int var28 : var22) {
            a(var0, var1.a(), (eo.a)var14.get(var28), (Vec3[])var21.get(var28), var6);
         }
      }
   }

   private static Vec3 a(Vec3[] var0) {
      return var0[0].add(var0[7]).scale(0.5);
   }

   private static Vec3[] a(eo.a var0, Vec3 var1, Vec3 var2, Vec3 var3, double var4) {
      Vec3[] var6 = new Vec3[8];
      double var7 = var0.a() >= 4.0 ? 5.0 : (var0.d() <= -4.0 ? -5.0 : 0.0);
      double var9 = Math.cos(var0.n());
      double var11 = Math.sin(var0.n());
      double var13 = Math.cos(var0.o());
      double var15 = Math.sin(var0.o());

      for (int var17 = 0; var17 < 8; var17++) {
         double var18 = (var17 & 1) == 0 ? var0.a() - var0.l() : var0.d() + var0.l();
         double var20 = (var17 & 2) == 0 ? var0.b() - var0.l() : var0.e() + var0.l();
         double var22 = (var17 & 4) == 0 ? var0.c() - var0.l() : var0.f() + var0.l();
         double var24 = var18 - var7;
         double var26 = var20 - var0.m();
         double var28 = var24 * var13 - var26 * var15;
         double var30 = var24 * var15 + var26 * var13;
         double var32 = var30 * var9 - var22 * var11;
         double var34 = var30 * var11 + var22 * var9;
         var6[var17] = var1.add(var2.scale((var28 + var7) * var4)).add(var3.scale(var34 * var4)).add(0.0, (var32 + var0.m()) * var4, 0.0);
      }

      return var6;
   }

   private static void a(eu var0, Identifier var1, eo.a var2, Vec3[] var3, int var4) {
      int var5 = var2.g();
      int var6 = var2.h();
      int var7 = var2.i();
      int var8 = var2.j();
      int var9 = var2.k();
      a(var0, var1, var3[5], var3[4], var3[6], var3[7], var5 + var9, var6 + var9, var7, var8, var4, 0.95F);
      a(var0, var1, var3[0], var3[1], var3[3], var3[2], var5 + 2 * var9 + var7, var6 + var9, var7, var8, var4, 0.9F);
      a(var0, var1, var3[1], var3[5], var3[7], var3[3], var5, var6 + var9, var9, var8, var4, 0.8F);
      a(var0, var1, var3[4], var3[0], var3[2], var3[6], var5 + var9 + var7, var6 + var9, var9, var8, var4, 0.8F);
      a(var0, var1, var3[7], var3[6], var3[2], var3[3], var5 + var9, var6, var7, var9, var4, 1.0F);
      a(var0, var1, var3[1], var3[0], var3[4], var3[5], var5 + var9 + var7, var6, var7, var9, var4, 0.6F);
   }

   private static void a(eu var0, Identifier var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, int var6, int var7, int var8, int var9, int var10, float var11) {
      if (!(var3.subtract(var2).cross(var5.subtract(var2)).dot(var0.w.subtract(var2)) <= 0.0)) {
         var0.a(var1, var2, var3, var4, var5, var6 / 64.0F, var7 / 64.0F, (var6 + var8) / 64.0F, (var7 + var9) / 64.0F, eu.b(var10, var11));
      }
   }

   record a(double a, double b, double c, double d, double e, double f, int g, int h, int i, int j, int k, double l, double m, double n, double o) {
   }

   public record b(float a, float b, float c, float d) {
   }

   public record c(Identifier a, boolean b) {
   }
}
