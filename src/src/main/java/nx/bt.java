package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class bt extends cn {
   private static final int i = 16756800;
   public final fa a = this.a(new fa("Efekt", "Iskry", "Iskry", "Krytyk", "Elektryczne", "Plazma", "Ogień", "Lód", "Dusze", "Serca", "Krew"));
   public final fb b = this.a(new fb("Ilość", 16.0, 3.0, 40.0, 1.0, ""));
   public final fb c = this.a(new fb("Rozmiar", 1.0, 0.5, 2.0, 0.1, "x"));
   public final ey d = this.a(new ey("Kolor", 16756800));
   public final ew e = this.a(new ew("Tęczowe", false));
   public final fb f = this.a(new fb("Siła wybuchu", 1.0, 0.3, 2.5, 0.1, "x"));
   public final ew g = this.a(new ew("Błysk i fala", true));
   public final ew h = this.a(new ew("Mocniejsze przy krytyku", true));

   public bt() {
      super("hiteffects", "HitEffects", "Efekty przy uderzeniu: iskry, krytyki, błyskawice, plazma, ogień, lód, dusze, serca, krew.", ar.d, -1, false);
   }

   public static boolean a(Player var0) {
      return var0.fallDistance > 0.0
         && !var0.onGround()
         && !var0.onClimbable()
         && !var0.isInWater()
         && !var0.isPassenger()
         && !var0.isSprinting()
         && !var0.hasEffect(MobEffects.BLINDNESS)
         && var0.getAttackStrengthScale(0.5F) > 0.9F;
   }

   public void a(Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level != null && var2.player != null) {
         Vec3 var3 = var2.player.getEyePosition();
         AABB var4 = var1.getBoundingBox();
         Vec3 var5 = new Vec3(
            Math.max(var4.minX, Math.min(var3.x, var4.maxX)),
            Math.max(var4.minY + var1.getBbHeight() * 0.35, Math.min(var3.y, var4.maxY - 0.1)),
            Math.max(var4.minZ, Math.min(var3.z, var4.maxZ))
         );
         Vec3 var6 = var3.subtract(var5);
         var6 = var6.lengthSqr() < 1.0E-6 ? eg.b : var6.normalize();
         boolean var7 = this.h.b() && a((Player)var2.player);
         float var8 = this.c.d().floatValue() * (var7 ? 1.3F : 1.0F);
         int var9 = (int)Math.round(this.b.d() * (var7 ? 1.5 : 1.0));
         double var10 = this.f.d() * (var7 ? 1.15 : 1.0);
         String var12 = this.a.d();
         switch (var12) {
            case "Krytyk":
               this.b(var5, var6, var9, var8, var10);
               break;
            case "Elektryczne":
               this.a(var5, var6, var1, var9, var8, var10);
               break;
            case "Plazma":
               this.c(var5, var6, var9, var8, var10);
               break;
            case "Ogień":
               this.d(var5, var6, var9, var8, var10);
               break;
            case "Lód":
               this.e(var5, var6, var9, var8, var10);
               break;
            case "Dusze":
               this.f(var5, var6, var9, var8, var10);
               break;
            case "Serca":
               this.a(var5, var9, var8, var10);
               break;
            case "Krew":
               this.g(var5, var6, var9, var8, var10);
               break;
            default:
               this.a(var5, var6, var9, var8, var10);
         }

         if (var7 && !this.a.a("Krytyk")) {
            eg.a(var5, Vec3.ZERO, 9).a(eu.e).c(0.42F * var8).a().a(16777215, 16766282).e(0.16F).b().b(0.0F, 0.5F).h(0.5F);
            eg.b(var5, var6, 0.9F * var8, 16766282, 7, 0);
            eg.a(var5, 5, 0.25 * var8, 16769146, false, 0.1F * var8, 0);
         }
      }
   }

   private int a(int var1) {
      if (this.e.b()) {
         return eu.a(eg.a.nextDouble());
      } else {
         return this.d.d() == 16756800 ? var1 : this.d.d();
      }
   }

   private void a(Vec3 var1, Vec3 var2, float var3, int var4) {
      if (this.g.b()) {
         eg.a(var1, 0.85F * var3, var4, 0);
         eg.a(var1, var2, 1.1F * var3, var4, 7, 0);
      }
   }

   private void a(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(16753968);
      this.a(var1, var2, var4, var7);
      eg.a(var1, var2.scale(0.5), var3, 0.42 * var5, var7, this.e.b(), 0.055F * var4, 0);
      eg.a(var1, Math.max(2, var3 / 3), 0.12 * var4, var7, this.e.b(), 0);
      eg.a(var1, 2, 0.08 * var4, 3814962, 0.3F * var4, 0.22F, 1);
   }

   private void b(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(16766282);
      this.a(var1, var2, var4, var7);
      eg.a(var1, Vec3.ZERO, 11).a(eu.e).c(0.6F * var4).a().a(16777215, var7).e(0.12F).b().b(0.0F, 0.55F).h(0.7F);
      Vec3[] var8 = eu.a(var2, 1.0, eg.a.nextDouble() * 6.28);
      int var9 = Math.max(6, var3 / 2);

      for (int var10 = 0; var10 < var9; var10++) {
         double var11 = var10 * Math.PI * 2.0 / var9;
         Vec3 var13 = var8[0].scale(Math.cos(var11)).add(var8[1].scale(Math.sin(var11)));
         int var14 = this.e.b() ? eu.a((double)var10 / var9) : var7;
         eg.a(var1.add(var13.scale(0.08 * var4)), var13.scale(0.24 * var5).add(var2.scale(0.03)), 13 + eg.a.nextInt(6))
            .a(eu.e)
            .c(eg.a(0.12F, 0.2F) * var4)
            .a()
            .a(16777215, var14, eu.b(var14, 0.8F))
            .e(eg.a(-0.25F, 0.25F))
            .b()
            .b(0.82)
            .b(0.0F, 0.45F)
            .h(0.35F);
      }

      for (int var15 = 0; var15 < 7; var15++) {
         Vec3 var16 = eg.b();
         eg.b(var1, var16.scale(0.55 * var5), 4).a(0.0).b(0.75).g(1.4F).b(0.035F * var4).a(16777215, var7).d();
      }

      eg.a(var1, Math.max(4, var3 / 2), 0.3 * var4, var7, this.e.b(), 0.1F * var4, 2);
      eg.a(var1, var2.scale(0.4), var3 / 3, 0.35 * var5, var7, this.e.b(), 0.04F * var4, 0);
   }

   private void a(Vec3 var1, Vec3 var2, Entity var3, int var4, float var5, double var6) {
      int var8 = this.a(6475775);
      if (this.g.b()) {
         eg.a(var1, 0.7F * var5, var8, 0);
         eg.b(var1, var2, 1.0F * var5, var8, 6, 0);
      }

      int var9 = 3 + var4 / 8;

      for (int var10 = 0; var10 < var9; var10++) {
         Vec3 var11 = var1.add(eg.b().add(var2.scale(0.4)).normalize().scale((0.6 + eg.a.nextDouble() * 0.8) * var5 * var6));
         eg.a(var1, var11, this.e.b() ? eu.a(eg.a.nextDouble()) : var8, 5 + eg.a.nextInt(4)).a(0.035F * var5).a(2);
      }

      AABB var14 = var3.getBoundingBox();

      for (int var15 = 0; var15 < 3; var15++) {
         Vec3 var12 = a(var14);
         Vec3 var13 = a(var14);
         eg.a(var12, var13, var8, 4 + eg.a.nextInt(4)).a(0.022F * var5).a(1).b(0.22F).b(eg.a.nextInt(5));
      }

      for (int var16 = 0; var16 < var4; var16++) {
         int var18 = this.e.b() ? eu.a(eg.a.nextDouble()) : var8;
         eg.b(var1, eg.b().scale(0.55 * var6 * eg.a(0.5F, 1.2F)), 4 + eg.a.nextInt(5)).a(0.01).b(0.78).g(1.6F).b(0.03F * var5).a(16777215, var18);
      }

      for (int var17 = 0; var17 < var4 / 3; var17++) {
         eg.a(var1.add(eg.a(0.25 * var5), eg.a(0.25 * var5), eg.a(0.25 * var5)), Vec3.ZERO, 6 + eg.a.nextInt(8))
            .b(0.05F * var5)
            .a(16777215, var8)
            .i(0.9F)
            .c(eg.a.nextInt(4));
      }
   }

   private void c(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(11750911);
      int var8 = eu.a(var7, 2759423, 0.6);
      byte var9 = 5;

      for (int var10 = 0; var10 < var3; var10++) {
         Vec3 var11 = var1.add(eg.b().scale(0.9 * var4 * eg.a(0.7F, 1.1F)));
         Vec3 var12 = var1.subtract(var11).scale(0.2);
         eg.b(var11, var12, var9).a(0.0).b(1.0).g(1.8F).b(0.055F * var4).a(16777215, var7).b(0.25F, 0.2F).d();
      }

      eg.a(var1, Vec3.ZERO, var9 + 1).a(0.1F * var4, 0.7F * var4).a(var7, 16777215).a(0.95F).b(0.15F, 0.1F);
      eg.a(var1, Vec3.ZERO, var9 + 1).a(eu.d).a(0.15F * var4, 0.95F * var4).a(var7).e(0.3F).b(0.15F, 0.1F);
      eg.a(var1, Vec3.ZERO, var9 + 1).a(0.4F * var4, 1.3F * var4).a(var8).a(0.5F).b(0.3F, 0.1F);
      eg.a(var1, 1.3F * var4, var7, var9);
      eg.a(var1, var2, 1.7F * var4, var7, 9, var9);
      eg.a(var1, null, 1.2F * var4, var8, 8, var9 + 2);

      for (int var13 = 0; var13 < var3; var13++) {
         int var14 = this.e.b() ? eu.a(eg.a.nextDouble()) : var7;
         Vec3 var15 = eg.b();
         eg.a(var1, var15.scale(0.32 * var5 * eg.a(0.5F, 1.1F)), 14 + eg.a.nextInt(10))
            .a(eg.a(0.12F, 0.2F) * var4, 0.03F)
            .a(16777215, var14, eu.a(var14, 2759423, 0.7))
            .a(var1, var2, 0.08)
            .b(0.88)
            .h(0.6F)
            .b(0.0F, 0.6F)
            .c((int)var9);
      }

      eg.a(var1, Vec3.ZERO, var3 / 2, 0.45 * var5, var7, this.e.b(), 0.04F * var4, var9);
      eg.a(var1, var3 / 3, 0.2 * var4, var8, this.e.b(), var9 + 2);
   }

   private void d(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(16742938);
      this.a(var1, var2, var4, var7);

      for (int var8 = 0; var8 < var3; var8++) {
         Vec3 var9 = eg.a().scale(0.07 * var5).add(var2.scale(0.03)).add(0.0, 0.05, 0.0);
         eg.a(var1.add(eg.a(0.1 * var4), eg.a(0.08 * var4), eg.a(0.1 * var4)), var9, 10 + eg.a.nextInt(10))
            .a(eu.j)
            .a(eg.a(0.12F, 0.2F) * var4, eg.a(0.26F, 0.38F) * var4)
            .a(16773824, this.e.b() ? eu.a(eg.a.nextDouble()) : var7, 11540488)
            .a(-0.012)
            .b(0.88)
            .c(0.01)
            .f(0.25F)
            .b(0.1F, 0.55F)
            .h(0.25F);
      }

      eg.a(var1, var2.scale(0.3).add(0.0, 0.5, 0.0), var3 / 3, 0.32 * var5, var7, this.e.b(), 0.04F * var4, 0);
      eg.a(var1, var3 / 2, 0.15 * var4, var7, this.e.b(), 1);
      eg.a(var1.add(0.0, 0.25 * var4, 0.0), 3, 0.12 * var4, 2762018, 0.35F * var4, 0.32F, 4);
   }

   private void e(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(9430015);
      if (this.g.b()) {
         eg.a(var1, 0.75F * var4, var7, 0);
         eg.a(var1, var2, 1.2F * var4, eu.a(var7, 16777215, 0.3), 9, 0);
         eg.b(var1, var2, 0.8F * var4, 16777215, 6, 1);
      }

      for (int var8 = 0; var8 < Math.max(6, var3 * 2 / 3); var8++) {
         int var9 = this.e.b() ? eu.a(eg.a.nextDouble()) : var7;
         Vec3 var10 = eg.a().add(var2.scale(0.4)).normalize();
         eg.a(var1, var10.scale(0.3 * var5 * eg.a(0.5F, 1.1F)), 16 + eg.a.nextInt(12))
            .a(eu.k)
            .b(eg.a(0.11F, 0.2F) * var4)
            .a(16777215, var9, eu.b(var9, 0.7F))
            .b()
            .e(eg.a(-0.3F, 0.3F))
            .a(0.03)
            .b(0.93)
            .c()
            .b(0.0F, 0.4F);
      }

      for (int var11 = 0; var11 < var3 / 3 + 2; var11++) {
         eg.a(eu.s, var1.add(eg.a(0.2 * var4), eg.a(0.15 * var4), eg.a(0.2 * var4)), new Vec3(eg.a(0.02), 0.01, eg.a(0.02)), 30 + eg.a.nextInt(25))
            .b(eg.a(0.05F, 0.09F) * var4)
            .a(16777215)
            .a(0.95F)
            .b()
            .e(eg.a(-0.08F, 0.08F))
            .a(0.002)
            .b(0.95)
            .c(0.002)
            .b(0.1F, 0.4F);
      }

      eg.a(var1, var3 / 3, 0.25 * var4, 14678271, false, 0.08F * var4, 1);
      eg.a(var1, 3, 0.12 * var4, 14086911, 0.32F * var4, 0.22F, 0);
   }

   private void f(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = this.a(5235711);
      if (this.g.b()) {
         eg.a(var1, 0.6F * var4, var7, 0);
         eg.a(var1, var2, 1.0F * var4, var7, 9, 0);
      }

      int var8 = Math.max(3, var3 / 4);

      for (int var9 = 0; var9 < var8; var9++) {
         int var10 = this.e.b() ? eu.a((double)var9 / var8) : var7;
         double var11 = var9 * Math.PI * 2.0 / var8;
         Vec3 var13 = var1.add(Math.cos(var11) * 0.15 * var4, eg.a(0.08), Math.sin(var11) * 0.15 * var4);
         Vec3 var14 = new Vec3(Math.cos(var11) * 0.05 * var5, (0.05 + eg.a.nextDouble() * 0.03) * var5, Math.sin(var11) * 0.05 * var5);
         eg.a(var13, var14, 26 + eg.a.nextInt(14))
            .a(eu.l)
            .b(eg.a(0.28F, 0.38F) * var4)
            .j(0.8F)
            .a(16777215, var10, eu.a(var10, 1061119, 0.6))
            .a(var1, eg.b, 0.09)
            .b(0.93)
            .a(-0.002)
            .b(0.15F, 0.45F)
            .h(0.5F)
            .a(var2x -> eg.a(var2x.g(), Vec3.ZERO, 14).a(0.12F * var4, 0.015F).a(var10).a(0.65F).b(0.0F, 1.0F));
      }

      eg.a(var1, var3 / 3, 0.18 * var4, var7, this.e.b(), 0);
      eg.a(var1, 2, 0.1 * var4, 1060922, 0.3F * var4, 0.25F, 0);
   }

   private void a(Vec3 var1, int var2, float var3, double var4) {
      boolean var6 = this.e.b() || this.d.d() != 16756800;
      int var7 = var6 ? this.a(16735370) : 16735370;
      if (this.g.b()) {
         eg.a(var1, 0.5F * var3, var7, 0);
         eg.b(var1, null, 0.8F * var3, var7, 7, 0);
      }

      int var8 = Math.max(3, var2 / 3);

      for (int var9 = 0; var9 < var8; var9++) {
         Vec3 var10 = new Vec3(eg.a(0.045), 0.06 + eg.a.nextDouble() * 0.05, eg.a(0.045)).scale(var4);
         int var11 = var6 ? (this.e.b() ? eu.a(eg.a.nextDouble()) : this.d.d()) : 16777215;
         eg.a(var6 ? eu.q : eu.p, var1.add(eg.a(0.08), 0.1, eg.a(0.08)), var10, 24 + eg.a.nextInt(14))
            .c(eg.a(0.11F, 0.17F) * var3)
            .a()
            .a(var11)
            .f(0.3F)
            .a(-0.003)
            .b(0.9)
            .b(0.0F, 0.35F)
            .c(eg.a.nextInt(3));
      }

      eg.a(var1, var2 / 2, 0.25 * var3, var7, this.e.b(), 0.08F * var3, 0);
   }

   private void g(Vec3 var1, Vec3 var2, int var3, float var4, double var5) {
      int var7 = !this.e.b() && this.d.d() == 16756800 ? 9043984 : this.a(9043984);
      eg.a(var1, 3, 0.08 * var4, eu.a(var7, 3145732, 0.3), 0.26F * var4, 0.32F, 0);

      for (int var8 = 0; var8 < var3; var8++) {
         int var9 = eu.b(var7, eg.a(0.6F, 1.1F));
         Vec3 var10 = eg.a().add(var2.scale(0.3)).normalize();
         eg.a(eu.c, var1, var10.scale(0.2 * var5 * eg.a(0.4F, 1.2F)), 60 + eg.a.nextInt(30))
            .b(eg.a(0.035F, 0.07F) * var4)
            .a(var9)
            .a(0.95F)
            .a(0.04)
            .b(0.97)
            .b(var9)
            .f()
            .b(0.0F, 0.2F);
      }
   }

   private static Vec3 a(AABB var0) {
      return new Vec3(
         var0.minX + eg.a.nextDouble() * (var0.maxX - var0.minX),
         var0.minY + eg.a.nextDouble() * (var0.maxY - var0.minY),
         var0.minZ + eg.a.nextDouble() * (var0.maxZ - var0.minZ)
      );
   }
}
