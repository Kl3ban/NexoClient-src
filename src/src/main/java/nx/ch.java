package nx;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.phys.Vec3;

public class ch extends cn {
   private static final int j = 9427199;
   public final fa a = this.a(new fa("Efekt", "Piorun", "Piorun", "Dusza", "Słup światła", "Fajerwerk", "Wybuch"));
   public final ey b = this.a(new ey("Kolor", 9427199));
   public final ew c = this.a(new ew("Tęczowy", false));
   public final ew d = this.a(new ew("Dźwięk", true));
   public final ew e = this.a(new ew("Tylko gracze", false));
   public final ew f = this.a(new ew("Też bez śmierci (duels)", true));
   public final ew g = this.a(new ew("Każda śmierć w pobliżu (kryształy, łuk)", true));
   private static final int k = 100;
   private static final int l = 60;
   private static final int m = 15;
   private static final int n = 140;
   private static final int o = 4;
   private static final double p = 40.0;
   private final Map<Integer, ch.a> q = new HashMap<>();
   private final Map<Integer, Integer> r = new HashMap<>();
   private final List<LivingEntity> s = new ArrayList<>();
   private ch.a t;
   private ch.a u;
   private int v;
   private ClientLevel w;
   private ClientLevel E;
   private Vec3 F;
   private int G = -1000;
   private int H = -1000;
   private int I = -1000;
   private int J;
   private int K;
   public int h;
   public Vec3 i;
   private static final Identifier L = Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/ghost.png");
   private static final int[][] M = new int[][]{{16726876, 16765503}, {4172031, 13073919}, {4063118, 16773980}, {16747039, 16774368}, {16732120, 5235711}};

   public ch() {
      super("killeffects", "KillEffects", "Efekt przy zabiciu celu: piorun, dusza (skin leci w górę), słup światła, fajerwerk, wybuch.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.e();
      this.t = this.u = null;
   }

   private void e() {
      this.q.clear();
      this.r.clear();
      this.s.clear();
      this.F = null;
   }

   public void a(Entity var1) {
      if (var1 instanceof LivingEntity var2 && !this.r.containsKey(var1.getId())) {
         ch.a var3 = this.q.get(var1.getId());
         if (var3 == null || var3.a != var1) {
            this.q.put(var1.getId(), var3 = new ch.a(var2));
         }

         var3.e = this.K;
         if (var3.b) {
            this.t = var3;
         }
      }
   }

   public void a(LivingEntity var1) {
      if (this.m() && var1 != Minecraft.getInstance().player && !this.s.contains(var1)) {
         this.s.add(var1);
      }
   }

   public void a(String var1) {
      ch.a var2 = this.t;
      if (this.m() && this.f.b() && var2 != null && this.K - var2.e <= 140 && !var1.isBlank()) {
         if (bc.a(var1, var2.c, Minecraft.getInstance().getUser().getName())) {
            this.a(var2, 0);
         }
      }
   }

   static int b(LivingEntity var0) {
      int var1 = 0;

      for (EquipmentSlot var5 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         if (!var0.getItemBySlot(var5).isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   private boolean f() {
      return this.t != null && this.K - this.t.e <= 15 && this.t.e >= this.I;
   }

   private void a(ch.a var1, int var2) {
      if (!this.r.containsKey(var1.a.getId())) {
         this.u = var1;
         this.v = this.K + var2;
         this.E = this.w;
         this.t = null;
      }
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         this.J = 0;
         if (var1.level != this.w) {
            this.e();
            if (this.w != null && this.f.b() && this.f()) {
               this.a(this.t, 12);
            }

            this.w = var1.level;
         } else {
            this.K++;
            Vec3 var2 = var1.player.position();
            if (!this.q.isEmpty() || this.t != null) {
               for (Entity var4 : var1.level.entitiesForRendering()) {
                  if (var4 instanceof ThrownEnderpearl) {
                     this.H = this.K;
                  }
               }
            }

            if (var1.player.hurtDuration > 0 && var1.player.hurtTime >= var1.player.hurtDuration - 1) {
               this.I = this.K;
            }

            boolean var10 = var1.player.isDeadOrDying();
            boolean var11 = this.F != null && var2.distanceToSqr(this.F) > 64.0;
            if (var11 || var10) {
               this.G = this.K;
            }

            this.F = var2;
            this.r.values().removeIf(var1x -> this.K - var1x > 60);

            for (LivingEntity var6 : List.copyOf(this.s)) {
               this.a(var1, var6, var2);
            }

            this.s.clear();
            Iterator var12 = this.q.values().iterator();

            while (var12.hasNext()) {
               ch.a var13 = (ch.a)var12.next();
               int var7 = this.K - var13.e;
               if (var7 > 100) {
                  var12.remove();
               } else {
                  boolean var8 = var13.a.isRemoved() || var1.level.getEntity(var13.a.getId()) != var13.a;
                  boolean var9 = !var8 && (var13.a.isDeadOrDying() || var13.a.getHealth() <= 0.0F);
                  if (var9 || var13.b && this.f.b() && var7 <= 60 && this.a(var13, var8, var2)) {
                     var12.remove();
                     this.a(var1, var13, var9 ? var13.a.position() : var13.d.getFirst());
                  } else if (var8) {
                     var12.remove();
                  } else {
                     var13.a();
                  }
               }
            }

            if (var11 && !var10 && this.f.b() && this.K - this.H > 40 && this.f()) {
               this.a(this.t, 3);
            }

            if (this.u != null && this.K >= this.v) {
               ch.a var14 = this.u;
               this.u = null;
               this.q.remove(var14.a.getId());
               this.a(var1, var14, this.E == this.w ? var14.d.getLast() : null);
            }
         }
      } else {
         if (++this.J > 400) {
            this.b();
         }
      }
   }

   private void a(Minecraft var1, LivingEntity var2, Vec3 var3) {
      if (!this.r.containsKey(var2.getId())) {
         ch.a var4 = this.q.get(var2.getId());
         boolean var5 = var4 != null && var4.a == var2 && this.K - var4.e <= 100;
         if (!var5) {
            if (!this.g.b() || !(var2 instanceof Player) || var2.distanceToSqr(var3) > 1600.0) {
               return;
            }

            var4 = new ch.a(var2);
         }

         this.q.remove(var2.getId());
         this.a(var1, var4, var4.d.getLast());
      }
   }

   private void a(Minecraft var1, ch.a var2, Vec3 var3) {
      this.r.put(var2.a.getId(), this.K);
      if (var2 == this.t) {
         this.t = null;
      }

      if (var2.b || !this.e.b()) {
         Vec3 var4 = var1.player.position();
         if (var3 == null || var3.distanceToSqr(var4) > 1600.0) {
            double var5 = Math.toRadians(var1.player.getYRot());
            var3 = eg.a(var4.add(-Math.sin(var5) * 4.5, 1.0, Math.cos(var5) * 4.5), 6);
         }

         this.a(var1, var3, var2.h, var2.i, var2.j);
      }
   }

   private boolean a(ch.a var1, boolean var2, Vec3 var3) {
      if (this.K - this.G < 20 || var1.d.getLast().distanceToSqr(var3) > 576.0) {
         return false;
      } else if (!var2 && !var1.a.isSpectator()) {
         float var4 = var1.a.getHealth();
         float var5 = var1.a.getMaxHealth();
         boolean var6 = var1.f <= var5 * 0.5F && var4 >= var5 - 0.5F;
         boolean var7 = var1.g >= 2 && b(var1.a) == 0;
         boolean var8 = var1.d.getFirst().distanceToSqr(var1.a.position()) > 144.0 && this.K - this.H > 20;
         return var6 || var7 || var8;
      } else {
         return true;
      }
   }

   public void a(Minecraft var1, LivingEntity var2) {
      ch.a var3 = new ch.a(var2);
      this.a(var1, var2.position(), var3.h, var3.i, var3.j);
   }

   private void a(Minecraft var1, Vec3 var2, double var3, float var5, eo.c var6) {
      this.h++;
      this.i = var2;
      int var7 = this.c.b() ? eu.a(eg.a.nextDouble()) : this.b.d();
      String var8 = this.a.d();
      switch (var8) {
         case "Dusza":
            this.a(var1, var2, var3, var7, var5, var6);
            break;
         case "Słup światła":
            this.a(var1, var2, var7);
            break;
         case "Fajerwerk":
            this.b(var1, var2, var3, var7);
            break;
         case "Wybuch":
            this.a(var1, var2, var3);
            break;
         default:
            this.a(var1, var2, var3, var7);
      }
   }

   private void a(Minecraft var1, Vec3 var2, SoundEvent var3, float var4, float var5) {
      if (this.d.b() && var1.level != null) {
         var1.level.playLocalSound(var2.x, var2.y, var2.z, var3, SoundSource.PLAYERS, var4, var5, false);
      }
   }

   private void a(Minecraft var1, Vec3 var2, double var3, int var5) {
      Vec3 var6 = eg.a(var2, 6);
      int var7 = eu.a(var5, 16777215, 0.55);
      Vec3 var8 = var6.add(eg.a(1.2), 26.0, eg.a(1.2));
      eg.a(var8, var6, var5, 10).a(0.2F).b(0.08F).a(7).a();
      eg.a(var8.add(eg.a(1.5), 0.0, eg.a(1.5)), var6.add(0.0, var3 * 0.5, 0.0), var5, 7).a(0.1F).b(0.1F).a(3).a().b(2);
      eg.a(var6.add(0.0, var3 * 0.5, 0.0), 3.4F, var5, 0);
      eg.a(var6.add(0.0, 0.3, 0.0), 2.2F, var7, 2);
      eg.a(var6.add(0.0, 0.04, 0.0), eg.b, 3.6F, var5, 14, 0);
      eg.b(var6.add(0.0, 0.05, 0.0), eg.b, 4.8F, var7, 18, 1);
      eg.a(var6.add(0.0, 0.2, 0.0), new Vec3(0.0, 1.4, 0.0), 40, 0.6, var7, this.c.b(), 0.06F, 0);
      eg.a(var6.add(0.0, 0.6, 0.0), 16, 0.5, var5, this.c.b(), 2);

      for (int var9 = 0; var9 < 12; var9++) {
         double var10 = var9 * Math.PI * 2.0 / 12.0;
         eg.c(var6.add(Math.cos(var10) * 0.3, 0.2, Math.sin(var10) * 0.3), new Vec3(Math.cos(var10) * 0.1, 0.015, Math.sin(var10) * 0.1), 35 + eg.a.nextInt(20))
            .a(0.45F, 1.2F)
            .a(4868690)
            .a(0.38F)
            .c(1);
      }

      eg.c(eu.a, var6.add(0.0, 0.012, 0.0), eg.b, 140).b(1.7F).a(789516).a(0.8F).b(0.0F, 0.4F);
      this.a(var1, var6, SoundEvents.LIGHTNING_BOLT_THUNDER, 0.5F, 1.35F);
      this.a(var1, var6, SoundEvents.LIGHTNING_BOLT_IMPACT, 0.8F, 1.0F);
   }

   private void a(Minecraft var1, Vec3 var2, double var3, int var5, float var6, eo.c var7) {
      Vec3 var8 = eg.a(var2, 4);
      Vec3 var9 = var2.add(0.0, var3 * 0.5, 0.0);
      int var10 = eu.a(var5, 1061119, 0.5);
      int var11 = eu.a(var5, 16777215, 0.6);
      boolean var12 = this.c.b();
      eg.a(var9, 2.4F, var5, 0);
      eg.a(var8.add(0.0, 0.04, 0.0), eg.b, 3.4F, var5, 18, 0);
      eg.b(var8.add(0.0, 0.05, 0.0), eg.b, 2.6F, var11, 24, 3);
      eg.a(var9, Vec3.ZERO, 40).a(eu.b).a(1.0F, 1.7F).a(var11, var5).a(0.32F).b(0.1F, 0.7F);

      for (int var13 = 0; var13 < 22; var13++) {
         double var14 = var13 * Math.PI * 2.0 / 22.0 + eg.a(0.05);
         Vec3 var16 = var8.add(Math.cos(var14) * 0.85, 0.04, Math.sin(var14) * 0.85);
         int var17 = var12 ? eu.a(var13 / 22.0) : var5;

         for (int var18 = 0; var18 < 3; var18++) {
            eg.a(var16, new Vec3(0.0, 0.035 + eg.a.nextDouble() * 0.03, 0.0), 14 + eg.a.nextInt(8))
               .a(eu.j)
               .a(eg.a(0.24F, 0.34F), 0.07F)
               .j(0.6F)
               .a(16777215, var17, var10)
               .a(-0.002)
               .b(0.95)
               .c(0.004)
               .f(0.15F)
               .b(0.15F, 0.5F)
               .h(0.25F)
               .c(var18 * 9 + eg.a.nextInt(6));
         }
      }

      if (var7 != null) {
         this.a(var2, var6, var7, var11);
      }

      Vec3 var19 = var2.add(0.0, var3 * 0.9, 0.0);
      eg.a(var19, new Vec3(0.0, 0.015, 0.0), 80).a(eu.b).a(0.7F, 1.0F).a(var11, var5).a(0.45F).a(-0.0042).b(0.99).b(0.08F, 0.35F);
      if (var7 == null) {
         eg.a(L, var19, new Vec3(0.0, 0.015, 0.0), 80).a(0.38F, 0.6F).a(16777215, 15267071, var11).a(0.9F).a(-0.0042).b(0.99).f(0.16F).b(0.06F, 0.35F).d();
      }

      eg.a(var19, new Vec3(0.0, 0.015, 0.0), 80)
         .a(eu.l)
         .a(0.9F, 1.2F)
         .a(var7 == null ? 1.0F : 0.0F)
         .j(0.75F)
         .a(16777215, var11, var5)
         .a(-0.0042)
         .b(0.99)
         .f(0.1F)
         .b(0.08F, 0.35F)
         .h(0.5F)
         .a(
            var4 -> {
               eg.a(var4.g().add(eg.a(0.05), -0.32, eg.a(0.05)), new Vec3(eg.a(0.006), -0.012, eg.a(0.006)), 24)
                  .a(0.42F, 0.05F)
                  .a(var11, var5, var10)
                  .a(0.55F)
                  .b(0.0F, 1.0F);
               if (var4.i() % 3 == 0) {
                  eg.a(var4.g(), 1, 0.3, var5, var12, 0.12F, 0);
               }
            }
         );

      for (int var20 = 0; var20 < 8; var20++) {
         double var15 = var20 * Math.PI * 2.0 / 8.0;
         int var21 = var12 ? eu.a(var20 / 8.0) : (var20 % 2 == 0 ? var5 : var11);
         eg.a(var9.add(Math.cos(var15) * 0.7, eg.a(0.2), Math.sin(var15) * 0.7), new Vec3(0.0, 0.05 + eg.a.nextDouble() * 0.03, 0.0), 46 + eg.a.nextInt(16))
            .a(eu.l)
            .a(0.3F, 0.22F)
            .j(0.8F)
            .a(16777215, var21, var10)
            .a(var9, eg.b, 0.16)
            .a(-0.001)
            .b(0.97)
            .b(0.12F, 0.45F)
            .h(0.5F)
            .c(eg.a.nextInt(6))
            .a(var1x -> eg.a(var1x.g(), Vec3.ZERO, 14).a(0.12F, 0.02F).a(var21).a(0.6F).b(0.0F, 1.0F));
      }

      eg.a(var9, 30, 0.5, var5, var12, 0);
      this.a(var1, var9, SoundEvents.SOUL_ESCAPE.value(), 1.4F, 0.7F);
      this.a(var1, var9, SoundEvents.SOUL_ESCAPE.value(), 1.2F, 1.2F);
      this.a(var1, var9, SoundEvents.BEACON_DEACTIVATE, 0.5F, 1.6F);
   }

   private void a(Vec3 var1, float var2, eo.c var3, int var4) {
      Vec3[] var5 = new Vec3[]{var1, var1};
      eg.a(var1, new Vec3(0.0, 0.015, 0.0), 80).a(0.0F).a(-0.0042).b(0.99).d().a(var1x -> {
         var5[0] = var5[1];
         var5[1] = var1x.g();
      });
      int var6 = eu.a(var4, 16777215, 0.6);
      eg.a(
         80,
         0,
         (var4x, var5x, var6x) -> {
            float var7 = var6x + var4x.x;
            float var8 = Math.min(1.0F, var7 / 5.0F) * (var5x > 0.6F ? Math.max(0.0F, (1.0F - var5x) / 0.4F) : 1.0F);
            float var9 = Math.min(1.0F, var7 / 25.0F);
            eo.a(
               var4x,
               var3,
               var5[0].lerp(var5[1], var4x.x),
               new eo.b(var2 + var7 * var7 * 0.05F, -25.0F * var9, (float)Math.sin(var7 * 0.12F) * 0.12F, 0.15F + 0.45F * var9),
               1.0,
               eu.a(var6, 0.8F * var8)
            );
         }
      );
   }

   private void a(Minecraft var1, Vec3 var2, int var3) {
      Vec3 var4 = eg.a(var2, 6);
      int var5 = eu.a(var3, 16777215, 0.6);
      eg.a(44, 0, (var3x, var4x, var5x) -> {
         float var6x = Math.min(1.0F, var4x * 7.0F);
         float var7x = var4x > 0.55F ? (1.0F - var4x) / 0.45F : 1.0F;
         float var8 = var6x * var7x * var7x;
         double var9 = 16.0F * Math.min(1.0F, var4x * 5.0F);
         float var11 = 0.75F + 0.25F * var6x;
         Vec3 var12 = var4.add(0.0, var9, 0.0);
         var3x.a(var4, var12, var11 * 2.8F, var11 * 1.8F, eu.a(var3, 0.3F * var8), eu.a(var3, 0.0F));
         var3x.a(var4, var12, var11, var11 * 0.7F, eu.a(var5, 0.85F * var8), eu.a(var3, 0.0F));
         var3x.a(var4, var12, var11 * 0.32F, var11 * 0.22F, eu.a(16777215, var8), eu.a(16777215, 0.0F));
         float var13 = (var5x + var3x.x) * 0.035F;
         var3x.a(eu.m, var4.add(0.0, 0.03, 0.0), eg.b, 2.0F * (0.8F + 0.2F * var6x), var13, eu.a(var3, 0.95F * var8));
         var3x.a(eu.m, var4.add(0.0, 0.035, 0.0), eg.b, 1.2F, -var13 * 1.6F, eu.a(var5, 0.6F * var8));
         var3x.a(var4.add(0.0, 0.15, 0.0), 2.8F, eu.a(var3, 0.35F * var8));
      });

      for (int var6 = 0; var6 < 7; var6++) {
         eg.b(eu.f, var4.add(0.0, 0.1, 0.0), eg.b, 26).b(new Vec3(0.0, 0.3, 0.0)).b(0.965).a(1.1F, 1.7F).a(16777215, var3).a(0.85F).b(0.1F, 0.6F).c(var6 * 4);
      }

      for (int var7 = 0; var7 < 46; var7++) {
         eg.a(var4.add(eg.a(0.55), eg.a.nextDouble() * 1.5, eg.a(0.55)), new Vec3(0.0, 0.06 + eg.a.nextDouble() * 0.09, 0.0), 26 + eg.a.nextInt(20))
            .b(eg.a(0.05F, 0.1F))
            .a(16777215, var3)
            .b(0.995)
            .i(0.4F)
            .h(0.5F)
            .c(eg.a.nextInt(24));
      }

      eg.a(var4.add(0.0, 0.6, 0.0), 2.8F, var3, 0);
      eg.a(var4.add(0.0, 0.04, 0.0), eg.b, 3.8F, var3, 14, 0);
      this.a(var1, var4, SoundEvents.BEACON_ACTIVATE, 1.0F, 1.5F);
   }

   private void b(Minecraft var1, Vec3 var2, double var3, int var5) {
      Vec3 var6 = var2.add(0.0, var3 * 0.6, 0.0);
      boolean var7 = this.c.b();
      int var8 = var5;
      int var9 = eu.a(var5, 16777215, 0.55);
      if (!var7 && this.b.d() == 9427199) {
         int[] var10 = M[eg.a.nextInt(M.length)];
         var8 = var10[0];
         var9 = var10[1];
      }

      int var12 = var8;
      int var11 = var9;
      eg.a(var6, 1.2F, 16760928, 0);
      eg.a(var6, new Vec3(eg.a(0.02), 0.9, eg.a(0.02)), 11).b(0.3F).a(16773840).b(0.87).h(0.9F).b(0.0F, 0.05F).a(var0 -> {
         for (int var1x = 0; var1x < 3; var1x++) {
            eg.b(var0.g(), new Vec3(eg.a(0.05), -0.08, eg.a(0.05)), 8 + eg.a.nextInt(6)).b(0.045F).a(16777215, 16760928, 16736288).a(0.02).d();
         }

         eg.a(var0.g(), Vec3.ZERO, 12).a(0.22F, 0.04F).a(16767392, 16742960).a(0.7F).b(0.0F, 1.0F);
         eg.c(var0.g(), Vec3.ZERO, 26).a(0.14F, 0.45F).a(10132122).a(0.25F);
      }).b(var5x -> this.a(var1, var5x.g(), var12, var11, var7));
      this.a(var1, var6, SoundEvents.FIREWORK_ROCKET_LAUNCH, 1.0F, 1.0F);
   }

   private void a(Minecraft var1, Vec3 var2, int var3, int var4, boolean var5) {
      eg.a(var2, 3.6F, var3, 0);
      eg.a(var2, null, 4.6F, var3, 12, 0);
      eg.a(var2, Vec3.ZERO, 30).a(eu.b).a(2.4F, 4.4F).a(eu.a(var3, 16777215, 0.3), var3).a(0.3F).b(0.0F, 0.9F);
      int var6 = var4;
      int var7 = eu.a(var4, 16777215, 0.35);
      byte var8 = 110;

      for (int var9 = 0; var9 < var8; var9++) {
         int var10 = var5 ? eu.a((double)var9 / var8) : (var9 % 3 == 0 ? var6 : eg.a(var3));
         Vec3 var11 = eg.b();
         eg.a(var2, var11.scale(0.55 * eg.a(0.85F, 1.0F)), 34 + eg.a.nextInt(16))
            .a(0.2F, 0.06F)
            .a(16777215, var10, eu.b(var10, 0.5F))
            .b(0.9)
            .a(0.007)
            .h(0.7F)
            .i(0.15F)
            .b(0.0F, 0.45F)
            .a(var1x -> {
               if (var1x.i() < 30) {
                  eg.a(var1x.g(), Vec3.ZERO, 16).a(0.14F, 0.02F).a(var10, eu.b(var10, 0.5F)).a(0.7F).b(0.0F, 1.0F);
               }
            });
      }

      Vec3 var16 = eg.b();
      Vec3[] var17 = eu.a(var16, 1.0, 0.0);

      for (int var18 = 0; var18 < 40; var18++) {
         double var12 = var18 * Math.PI * 2.0 / 40.0;
         Vec3 var14 = var17[0].scale(Math.cos(var12)).add(var17[1].scale(Math.sin(var12)));
         int var15 = var5 ? eu.a(var18 / 40.0 + 0.5) : var7;
         eg.a(var2, var14.scale(0.36), 30 + eg.a.nextInt(8)).a(0.16F, 0.05F).a(16777215, var15).b(0.9).a(0.005).h(0.6F).b(0.0F, 0.5F).a(var1x -> {
            if (var1x.i() < 22 && var1x.i() % 2 == 0) {
               eg.a(var1x.g(), Vec3.ZERO, 10).a(0.08F, 0.01F).a(var15).a(0.5F).b(0.0F, 1.0F);
            }
         });
      }

      for (int var19 = 0; var19 < 46; var19++) {
         int var20 = var5 ? eu.a(eg.a.nextDouble()) : (eg.a.nextBoolean() ? var6 : 16773832);
         Vec3 var13 = var2.add(eg.b().scale(1.8 + eg.a.nextDouble() * 2.2)).add(0.0, -0.6, 0.0);
         eg.a(var13, new Vec3(0.0, -0.012, 0.0), 6 + eg.a.nextInt(6))
            .a(eu.e)
            .c(eg.a(0.18F, 0.32F))
            .a()
            .a(16777215, var20)
            .b()
            .b(0.95)
            .b(0.0F, 0.5F)
            .c(22 + eg.a.nextInt(16));
      }

      this.a(var1, var2, SoundEvents.FIREWORK_ROCKET_LARGE_BLAST, 1.6F, 1.0F);
      eg.a(var2, Vec3.ZERO, 24).a(0.0F).b(var3x -> this.a(var1, var2, SoundEvents.FIREWORK_ROCKET_TWINKLE, 1.4F, 1.0F));
   }

   private void a(Minecraft var1, Vec3 var2, double var3) {
      int var5 = this.c.b() ? eu.a(eg.a.nextDouble()) : (this.b.d() == 9427199 ? 16742938 : this.b.d());
      Vec3 var6 = var2.add(0.0, var3 * 0.45, 0.0);
      Vec3 var7 = eg.a(var2, 6);
      eg.a(var6, 3.4F, var5, 0);
      eg.a(var6, null, 3.2F, eu.a(var5, 16777215, 0.3), 9, 0);
      eg.a(var7.add(0.0, 0.04, 0.0), eg.b, 4.4F, var5, 14, 1);

      for (int var8 = 0; var8 < 16; var8++) {
         Vec3 var9 = eg.b();
         eg.a(var6.add(var9.scale(0.2)), var9.scale(0.13), 11 + eg.a.nextInt(7))
            .a(0.55F, eg.a(1.1F, 1.6F))
            .a(16773568, var5, 7345157)
            .a(0.75F)
            .b(0.84)
            .b(0.0F, 0.6F);
      }

      for (int var10 = 0; var10 < 12; var10++) {
         eg.a(var6.add(eg.a(0.4), eg.a(0.3), eg.a(0.4)), new Vec3(eg.a(0.05), 0.07 + eg.a.nextDouble() * 0.05, eg.a(0.05)), 14 + eg.a.nextInt(10))
            .a(eu.j)
            .a(eg.a(0.4F, 0.6F), eg.a(0.7F, 1.0F))
            .a(16773296, var5, 9443848)
            .a(-0.01)
            .b(0.9)
            .c(0.012)
            .b(0.1F, 0.55F);
      }

      eg.a(var6, new Vec3(0.0, 0.7, 0.0), 44, 0.7, eu.a(var5, 16765056, 0.4), this.c.b(), 0.07F, 0);

      for (int var11 = 0; var11 < 14; var11++) {
         eg.c(var6.add(eg.a(0.5), eg.a(0.3), eg.a(0.5)), new Vec3(eg.a(0.04), 0.05 + eg.a.nextDouble() * 0.06, eg.a(0.04)), 45 + eg.a.nextInt(30))
            .a(0.6F, eg.a(1.6F, 2.2F))
            .a(2893862)
            .a(0.55F)
            .c(0.003)
            .c(2 + eg.a.nextInt(6));
      }

      eg.a(var6, 26, 0.6, var5, this.c.b(), 1);
      eg.c(eu.a, var7.add(0.0, 0.012, 0.0), eg.b, 160).b(2.2F).a(657930).a(0.85F).b(0.0F, 0.4F);
      this.a(var1, var6, SoundEvents.GENERIC_EXPLODE.value(), 0.7F, 1.15F);
   }

   static final class a {
      final LivingEntity a;
      final boolean b;
      final String c;
      final ArrayDeque<Vec3> d = new ArrayDeque<>();
      int e;
      float f;
      int g;
      double h;
      float i;
      eo.c j;

      a(LivingEntity var1) {
         this.a = var1;
         this.b = var1 instanceof Player;
         this.c = var1.getName().getString();
         this.a();
      }

      void a() {
         this.d.addLast(this.a.position());
         if (this.d.size() > 4) {
            this.d.removeFirst();
         }

         this.f = this.a.getHealth();
         this.g = ch.b(this.a);
         this.h = this.a.getBbHeight();
         this.i = this.a.getVisualRotationYInDegrees();
         if (this.a instanceof AbstractClientPlayer var1) {
            this.j = eo.a(var1);
         }
      }
   }
}
