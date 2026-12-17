package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class cg extends cn {
   public final ew a = this.a(new ew("Gracze", true));
   public final ew b = this.a(new ew("Wrogie moby", true));
   public final ew c = this.a(new ew("Pasywne moby", false));
   public final fa d = this.a(new fa("Wybór celu", "Dystans", "Dystans", "Zdrowie", "Kąt"));
   public final fb e = this.a(new fb("Zasięg", 3.0, 1.0, 6.0, 0.1, " m"));
   public final fb f = this.a(new fb("Zasięg na elytrze", 5.0, 5.0, 50.0, 0.5, " m"));
   public final fb g = this.a(new fb("Zasięg celowania +", 1.0, 0.0, 3.0, 0.1, " m"));
   public final fb h = this.a(new fb("Pole widzenia", 360.0, 30.0, 360.0, 10.0, "°"));
   public final fa i = this.a(new fa("Obrót", "Cichy", "Cichy", "Widoczny", "Brak"));
   public final fb j = this.a(new fb("Szybkość obrotu", 90.0, 10.0, 180.0, 5.0, "°"));
   public final ew k = this.a(new ew("Czekaj na cooldown", true));
   public final fb l = this.a(new fb("Próg cooldownu", 100.0, 50.0, 100.0, 5.0, "%"));
   public final fb m = this.a(new fb("CPS (bez coold.)", 10.0, 1.0, 20.0, 1.0, ""));
   public final ew n = this.a(new ew("Przez ściany", false));
   public final ew o = this.a(new ew("Pomijaj drużynę", true));
   public final ew p = this.a(new ew("Pauza przy jedzeniu", true));
   public final ew q = this.a(new ew("Multi-target", false));
   public final ew r = this.a(new ew("Machnięcie ręką", true));
   public final ew s = this.a(new ew("Czekaj na kryta", true));
   public final ew t = this.a(new ew("Łam tarczę siekierą", true));
   public final ew u = this.a(new ew("Stun hit po zbiciu tarczy", true));
   public final fb v = this.a(new fb("Opóźnienie stun hita", 1.0, 0.0, 8.0, 1.0, " t"));
   public final ew w = this.a(new ew("Unpress Shield", true));
   private double E;
   private int F;
   private LivingEntity G;
   private int H;
   private int I;
   private int J;
   private boolean K;
   private float L;
   private static final int M = 30;
   private LivingEntity N;

   public LivingEntity e() {
      return this.m() ? this.N : null;
   }

   public cg() {
      super("killaura", "KillAura", "Automatycznie atakuje cele w zasięgu.", ar.a, 82, false);
   }

   @Override
   public void a_(boolean var1) {
      super.a_(var1);
      this.N = null;
      this.E = 0.0;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 == null || var1.level == null || var1.gameMode == null || !var2.isAlive()) {
         this.N = null;
         dg.c();
      } else if (!this.m()) {
         this.N = null;
      } else {
         if (this.s.b()) {
            ay.c(var2);
         }

         if (this.F > 0) {
            this.F--;
         }

         if (!aq.a(var2) && !al.e()) {
            if (!var2.isSpectator() && (!this.p.b() || !var2.isUsingItem() || this.w.b() && c(var2))) {
               List var3 = this.a(var1, var2);
               if (var3.isEmpty()) {
                  this.N = null;
                  this.E = 0.0;
               } else {
                  LivingEntity var4 = (LivingEntity)var3.get(0);
                  if (this.G != null && var3.contains(this.G)) {
                     var4 = this.G;
                  } else if (this.N == null || !var3.contains(this.N) || !this.a(var2, this.N) && !var3.stream().noneMatch(var2x -> this.a(var2, var2x))) {
                     for (LivingEntity var6 : var3) {
                        if (this.a(var2, var6)) {
                           var4 = var6;
                           break;
                        }
                     }
                  } else {
                     var4 = this.N;
                  }

                  this.N = var4;
                  if (!this.k.b()) {
                     this.E = Math.min(this.E + this.m.d() / 20.0, 2.0);
                  }

                  boolean var7 = this.i.a("Widoczny") || var2.isPassenger();
                  boolean var8 = this.i.a("Brak") || this.a(var2, var4, var7 ? var2.getYRot() : dg.a(var2), var7 ? var2.getXRot() : dg.b(var2));
                  if (var8 && this.a(var2, var4)) {
                     this.a(var1, var2, var4, var3);
                  }

                  if (!this.i.a("Brak")) {
                     this.a(var1, var2, var4, var7);
                  }
               }
            } else {
               this.N = null;
            }
         }
      }
   }

   private void a(Minecraft var1, LocalPlayer var2, LivingEntity var3, List<LivingEntity> var4) {
      if (this.G == null || !this.a(var1, var2, var3)) {
         if (this.t.b() && this.F == 0 && var3.isBlocking()) {
            int var5 = a(var2);
            if (var5 >= 0) {
               this.a(var1, var2, var3, var5);
               this.F = 8;
               if (this.u.b()) {
                  this.G = var3;
                  this.H = var2.tickCount;
                  this.K = false;
                  this.I = 0;
                  this.L = a(var3);
                  this.J = var3.hurtTime;
                  if (this.v.d() < 1.0) {
                     this.a(var1, var2, var3);
                  }
               }

               return;
            }
         }

         if (this.b(var2)) {
            if (!this.q.b()) {
               this.c(var1, var2, var3);
            } else {
               for (LivingEntity var6 : var4) {
                  if (this.a(var2, var6)) {
                     this.c(var1, var2, var6);
                  }
               }
            }
         }
      }
   }

   private static float a(LivingEntity var0) {
      return var0.getHealth() + var0.getAbsorptionAmount();
   }

   private boolean a(Minecraft var1, LocalPlayer var2, LivingEntity var3) {
      int var4 = var2.tickCount - this.H;
      if (this.G == var3 && var4 >= 0 && var4 <= 30) {
         boolean var5 = a(var3) < this.L - 0.01F || var3.hurtTime > Math.max(0, this.J - var4);
         if (var5) {
            this.G = null;
            return false;
         } else if (!this.K) {
            if (var4 < this.v.d()) {
               return true;
            } else {
               this.K = true;
               this.b(var1, var2, var3);
               return true;
            }
         } else if (var3.isBlocking()) {
            this.I = 0;
            return this.F > 0;
         } else if (++this.I < 3) {
            return true;
         } else {
            this.G = null;
            this.b(var1, var2, var3);
            return true;
         }
      } else {
         this.G = null;
         return false;
      }
   }

   private void b(Minecraft var1, LocalPlayer var2, LivingEntity var3) {
      int var4 = var2.getInventory().getSelectedSlot();
      if (!a(var2, var4)) {
         for (int var5 = 0; var5 < 9; var5++) {
            if (a(var2, var5)) {
               var4 = var5;
               break;
            }
         }
      }

      this.a(var1, var2, var3, var4);
   }

   private static boolean a(LocalPlayer var0, int var1) {
      return var0.getInventory().getItem(var1).is(ItemTags.SWORDS) || var0.getInventory().getItem(var1).is(Items.MACE);
   }

   private void a(Minecraft var1, LocalPlayer var2, LivingEntity var3, int var4) {
      int var5 = var2.getInventory().getSelectedSlot();
      var2.getInventory().setSelectedSlot(var4);
      this.c(var1, var2, var3);
      var2.getInventory().setSelectedSlot(var5);
   }

   private double f() {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null && var1.player.isFallFlying() ? this.f.d() : this.e.d();
   }

   private static int a(LocalPlayer var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (var0.getInventory().getItem(var1).getItem() instanceof AxeItem) {
            return var1;
         }
      }

      return -1;
   }

   private boolean b(LocalPlayer var1) {
      if (this.s.b() && ay.f(var1)) {
         return false;
      } else if (this.s.b() && this.k.b() && ay.e(var1)) {
         return true;
      } else {
         return this.k.b() ? var1.getAttackStrengthScale(0.5F) >= this.l.d() / 100.0 : this.E >= 1.0;
      }
   }

   private boolean a(LocalPlayer var1, LivingEntity var2) {
      return a(var1.getEyePosition(), var2.getBoundingBox()) <= this.f() * this.f();
   }

   private boolean a(LocalPlayer var1, LivingEntity var2, float var3, float var4) {
      Vec3 var5 = var1.getEyePosition();
      AABB var6 = var2.getBoundingBox();
      return var6.contains(var5) || var6.clip(var5, var5.add(Vec3.directionFromRotation(var4, var3).scale(this.f()))).isPresent();
   }

   private List<LivingEntity> a(Minecraft var1, LocalPlayer var2) {
      double var3 = this.f() + this.g.d();
      double var5 = var3 * var3;
      Vec3 var7 = var2.getEyePosition();
      ArrayList var8 = new ArrayList();

      for (Entity var10 : var1.level.entitiesForRendering()) {
         if (var10 instanceof LivingEntity var11 && this.a(var1, var2, var11, var7, var5)) {
            var8.add(var11);
         }
      }

      var8.sort(
         Comparator.comparingDouble(
            var3x -> this.d.a("Zdrowie")
               ? var3x.getHealth() + var3x.getAbsorptionAmount()
               : (this.d.a("Kąt") ? b(var2, var3x) : a(var7, var3x.getBoundingBox()))
         )
      );
      return var8;
   }

   private boolean a(Minecraft var1, LocalPlayer var2, LivingEntity var3, Vec3 var4, double var5) {
      if (var3 == var2 || !var3.isAlive() || var3.isRemoved() || var3.getHealth() <= 0.0F) {
         return false;
      } else if (a(var4, var3.getBoundingBox()) > var5) {
         return false;
      } else if (this.o.b() && var2.isAlliedTo(var3)) {
         return false;
      } else if (co.aL != null && co.aL.b(var3)) {
         return false;
      } else {
         boolean var7;
         if (var3 instanceof Player var8) {
            var7 = this.a.b() && !var8.isSpectator() && !var8.isCreative();
         } else if (var3 instanceof Enemy) {
            var7 = this.b.b();
         } else if (var3 instanceof Mob) {
            var7 = this.c.b();
         } else {
            var7 = false;
         }

         if (!var7) {
            return false;
         } else {
            return this.h.d() < 360.0 && b(var2, var3) > this.h.d() / 2.0 ? false : this.n.b() || a(var1, var2, var4, var3);
         }
      }
   }

   private static double a(Vec3 var0, AABB var1) {
      double var2 = Math.max(Math.max(var1.minX - var0.x, 0.0), var0.x - var1.maxX);
      double var4 = Math.max(Math.max(var1.minY - var0.y, 0.0), var0.y - var1.maxY);
      double var6 = Math.max(Math.max(var1.minZ - var0.z, 0.0), var0.z - var1.maxZ);
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   private static boolean c(LocalPlayer var0) {
      return var0.isUsingItem() && var0.getUseItem().getItem() instanceof ShieldItem;
   }

   private void c(Minecraft var1, LocalPlayer var2, LivingEntity var3) {
      if (this.w.b() && c(var2)) {
         var1.gameMode.releaseUsingItem(var2);
      }

      boolean var4 = this.s.b() && ay.g(var2);
      var1.gameMode.attack(var2, var3);
      if (this.r.b()) {
         var2.swing(InteractionHand.MAIN_HAND);
      }

      if (var4) {
         ay.h(var2);
      }

      this.E = Math.max(0.0, this.E - 1.0);
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, Vec3 var2, LivingEntity var3) {
      for (Vec3 var7 : a(var2, var3)) {
         if (a(var0, var1, var2, var7)) {
            return true;
         }
      }

      return false;
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, Vec3 var2, Vec3 var3) {
      return var0.level.clip(new ClipContext(var2, var3, Block.COLLIDER, Fluid.NONE, var1)).getType() == Type.MISS;
   }

   private static Vec3[] a(Vec3 var0, LivingEntity var1) {
      AABB var2 = var1.getBoundingBox();
      double var3 = (var2.minX + var2.maxX) / 2.0;
      double var5 = (var2.minY + var2.maxY) / 2.0;
      double var7 = (var2.minZ + var2.maxZ) / 2.0;
      double var9 = 0.05;
      return new Vec3[]{
         new Vec3(var3, Mth.clamp(var0.y, var2.minY + 0.1, var2.maxY - 0.1), var7),
         var1.getEyePosition(),
         new Vec3(var3, var5, var7),
         new Vec3(var3, var2.minY + 0.2, var7),
         new Vec3(var2.minX + var9, var5, var7),
         new Vec3(var2.maxX - var9, var5, var7),
         new Vec3(var3, var5, var2.minZ + var9),
         new Vec3(var3, var5, var2.maxZ - var9)
      };
   }

   private static float[] a(Vec3 var0, Vec3 var1) {
      double var2 = var1.x - var0.x;
      double var4 = var1.y - var0.y;
      double var6 = var1.z - var0.z;
      return new float[]{
         (float)(Math.toDegrees(Math.atan2(var6, var2)) - 90.0), (float)(-Math.toDegrees(Math.atan2(var4, Math.sqrt(var2 * var2 + var6 * var6))))
      };
   }

   private static double b(LocalPlayer var0, LivingEntity var1) {
      float var2 = a(var0.getEyePosition(), var1.getBoundingBox().getCenter())[0];
      return Math.abs(Mth.wrapDegrees(var2 - var0.getYRot()));
   }

   private void a(Minecraft var1, LocalPlayer var2, LivingEntity var3, boolean var4) {
      Vec3 var5 = var2.getEyePosition();
      Vec3[] var6 = a(var5, var3);
      Vec3 var7 = var6[0];
      if (!this.n.b()) {
         for (Vec3 var11 : var6) {
            if (a(var1, var2, var5, var11)) {
               var7 = var11;
               break;
            }
         }
      }

      float[] var14 = a(var5, var7);
      float var15 = this.j.d().floatValue();
      if (!var4) {
         dg.a(var2, var14[0], var14[1], var15);
      } else {
         float var16 = Mth.wrapDegrees(var14[0] - var2.getYRot());
         float var17 = var14[1] - var2.getXRot();
         float var12 = (float)Math.sqrt(var16 * var16 + var17 * var17);
         float var13 = var12 <= var15 ? 1.0F : var15 / var12;
         var2.setYRot(var2.getYRot() + var16 * var13);
         var2.setXRot(Mth.clamp(var2.getXRot() + var17 * var13, -90.0F, 90.0F));
      }
   }
}
