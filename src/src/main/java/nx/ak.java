package nx;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class ak extends cn {
   public final ew a = this.a(new ew("Leczenie (Instant Health)", true));
   public final fb b = this.a(new fb("Lecz poniżej", 12.0, 2.0, 19.0, 1.0, " HP"));
   public final fb c = this.a(new fb("Krytyczne HP", 6.0, 1.0, 12.0, 1.0, " HP"));
   public final ew d = this.a(new ew("Szybkość", true));
   public final ew e = this.a(new ew("Siła", true));
   public final ew f = this.a(new ew("Odporność na ogień", true));
   public final ew g = this.a(new ew("Ogień: tylko gdy się palisz", true));
   public final ew h = this.a(new ew("Regeneracja", true));
   public final ew i = this.a(new ew("Inne dobre efekty", false));
   public final fb j = this.a(new fb("Odnów, gdy zostało", 1.0, 0.0, 10.0, 0.5, " s"));
   public final ew k = this.a(new ew("Unikaj knocka (rzut po hicie)", true));
   public final fb l = this.a(new fb("Minimalna siła potki", 95.0, 50.0, 100.0, 1.0, "%"));
   public final ew m = this.a(new ew("Wróć do slotu", true));
   private static final double q = 0.5;
   private static final double r = -20.0;
   private static final double s = 6.0;
   private final Map<Holder<MobEffect>, Integer> t = new HashMap<>();
   private int u = -1;
   private int v;
   private int w;
   private int E;
   private int F;
   private int G;
   private double H;
   private double I;
   private float J;
   private double K = Double.NaN;
   private double L;
   private double M;
   public int n;
   public double o;
   public String p = "";

   public ak() {
      super(
         "autopot",
         "AutoPot",
         "Sam rzuca potki: leczenie, gdy brakuje HP, i efekty (szybkość, siła, ogień...), gdy się kończą. Celuje pod nogi i unika knocka.",
         ar.a,
         -1,
         false
      );
      this.c.g = this.a::b;
      this.b.g = this.a::b;
      this.g.g = this.f::b;
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
      this.t.clear();
      this.K = Double.NaN;
   }

   private void d(Minecraft var1) {
      if (this.u >= 0 && var1.player != null && var1.gameMode != null) {
         var1.player.getInventory().setSelectedSlot(this.u);
         ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
      }

      this.u = -1;
      this.v = 0;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         double var3 = Double.isNaN(this.K) ? 0.0 : var2.getX() - this.K;
         double var5 = Double.isNaN(this.K) ? 0.0 : var2.getY() - this.L;
         double var7 = Double.isNaN(this.K) ? 0.0 : var2.getZ() - this.M;
         this.K = var2.getX();
         this.L = var2.getY();
         this.M = var2.getZ();
         if (this.v > 0 && --this.v == 0) {
            this.d(var1);
         }

         if (var2.hurtTime > this.F) {
            this.G = 2;
            this.H = var2.getDeltaMovement().y;
            this.I = Math.hypot(var2.getDeltaMovement().x, var2.getDeltaMovement().z);
         } else if (this.G > 0
            && (
               Math.abs(var2.getDeltaMovement().y - this.H) > 0.05
                  || Math.abs(Math.hypot(var2.getDeltaMovement().x, var2.getDeltaMovement().z) - this.I) > 0.05
            )) {
            this.G = 0;
         }

         this.F = var2.hurtTime;
         if (this.G > 0) {
            this.G--;
         } else {
            this.t.replaceAll((var0, var1x) -> var1x - 1);
            this.t.values().removeIf(var0 -> var0 <= 0);
            if (this.w > 0 && (--this.w == 0 || var2.getHealth() > this.J + 0.5F)) {
               this.w = 0;
            }

            if (this.E > 0) {
               this.E--;
            } else if (var1.gui.screen() == null && !var2.isUsingItem() && !var2.isSpectator()) {
               ak.a var9 = this.a(var2);
               if (var9 != null) {
                  boolean var10 = var9.d() && var2.getHealth() <= this.c.d();
                  double var11 = var10 ? 0.5 : var9.c();
                  int var13 = 30;
                  if (!var10 && this.k.b() && a(var1, var2)) {
                     var13 = var2.hurtTime;
                  }

                  if (var13 >= 1) {
                     double[] var14 = a(var1, var2, new double[]{var3, var2.onGround() ? 0.0 : var5, var7}, var13);
                     this.p = "brak celu";
                     if (var14 != null) {
                        this.p = String.format(Locale.ROOT, "siła %.3f < %.3f", var14[2], var11);
                        if (!(var14[2] < var11)) {
                           if (var10 || !(var14[4] > var14[2] + 0.01)) {
                              this.a(var1, var2, var9.a(), (float)var14[0], (float)var14[1]);
                              this.o = var14[2];
                              if (var9.d()) {
                                 this.w = 8 + b(var1, var2);
                                 this.J = var2.getHealth();
                              } else {
                                 this.t.put(var9.e(), 10 + b(var1, var2));
                              }

                              this.E = 2;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private ak.a a(LocalPlayer var1) {
      ak.a var2 = null;

      for (int var3 = 0; var3 < 9; var3++) {
         ItemStack var4 = var1.getInventory().getItem(var3);
         if (var4.is(Items.SPLASH_POTION)) {
            PotionContents var5 = var4.get(DataComponents.POTION_CONTENTS);
            if (var5 != null) {
               ak.a var6 = null;
               boolean var7 = false;
               boolean var8 = false;

               for (MobEffectInstance var10 : var5.getAllEffects()) {
                  var8 = true;
                  Holder var11 = var10.getEffect();
                  if (!((MobEffect)var11.value()).isBeneficial()) {
                     var7 = true;
                     break;
                  }

                  ak.a var12 = this.a(var1, var3, var10);
                  if (var12 != null && (var6 == null || var12.b() > var6.b())) {
                     var6 = var12;
                  }
               }

               if (!var7 && var8 && var6 != null && (var2 == null || var6.b() > var2.b())) {
                  var2 = var6;
               }
            }
         }
      }

      return var2;
   }

   private ak.a a(LocalPlayer var1, int var2, MobEffectInstance var3) {
      Holder var4 = var3.getEffect();
      int var5 = var3.getAmplifier();
      double var6 = this.l.d() / 100.0;
      if (var4.value() == MobEffects.INSTANT_HEALTH.value()) {
         if (this.a.b() && this.w <= 0) {
            float var14 = var1.getHealth();
            float var15 = var1.getMaxHealth();
            int var17 = 4 << Math.min(var5, 4);
            boolean var11 = var14 <= this.c.d();
            if (var11 || !(var14 > this.b.d()) && !(var15 - var14 < var17)) {
               double var12 = (var17 - 0.5) / var17;
               return new ak.a(var2, var11 ? 100 : 50 + var5, Math.max(var6, var12), true, var4);
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else if (!((MobEffect)var4.value()).isInstantaneous() && !this.t.containsKey(var4)) {
         byte var9 = 10;
         boolean var8;
         if (var4.value() == MobEffects.SPEED.value()) {
            var8 = this.d.b();
         } else if (var4.value() == MobEffects.STRENGTH.value()) {
            var8 = this.e.b();
         } else if (var4.value() == MobEffects.REGENERATION.value()) {
            var8 = this.h.b();
         } else if (var4.value() == MobEffects.FIRE_RESISTANCE.value()) {
            boolean var10 = var1.isOnFire() || var1.isInLava();
            var8 = this.f.b() && (var10 || !this.g.b());
            if (var10) {
               var9 = 60;
            }
         } else {
            var8 = this.i.b();
         }

         if (!var8) {
            return null;
         } else {
            MobEffectInstance var16 = a(var1, var4);
            if (var16 != null) {
               if (var16.getAmplifier() > var5) {
                  return null;
               }

               if (var16.getAmplifier() == var5 && (var16.isInfiniteDuration() || var16.getDuration() > this.j.d() * 20.0)) {
                  return null;
               }
            }

            return new ak.a(var2, var9 + var5, var6, false, var4);
         }
      } else {
         return null;
      }
   }

   private static MobEffectInstance a(Player var0, Holder<MobEffect> var1) {
      for (MobEffectInstance var3 : var0.getActiveEffects()) {
         if (var3.getEffect().value() == var1.value()) {
            return var3;
         }
      }

      return null;
   }

   private static boolean a(Minecraft var0, LocalPlayer var1) {
      for (Entity var3 : var0.level.entitiesForRendering()) {
         if (var3 != var1 && var3.isAlive() && !(var3.distanceToSqr(var1) > 36.0)) {
            if (var3 instanceof Player var4) {
               if (!var4.isSpectator() && (co.aL == null || !co.aL.a((Entity)var4))) {
                  return true;
               }
            } else if (var3 instanceof Enemy) {
               return true;
            }
         }
      }

      return false;
   }

   private static int b(Minecraft var0, LocalPlayer var1) {
      PlayerInfo var2 = var0.getConnection() == null ? null : var0.getConnection().getPlayerInfo(var1.getUUID());
      return var2 == null ? 0 : Math.max(0, Math.min(10, Math.round(var2.getLatency() / 50.0F)));
   }

   private static double c(Minecraft var0, LocalPlayer var1) {
      double var2 = var1.getX();
      double var4 = var1.getY();
      double var6 = var1.getZ();

      for (double var8 = 0.0; var8 <= 4.0; var8 += 0.0625) {
         if (!var0.level.noCollision(var1, new AABB(var2 - 0.29, var4 - var8 - 0.0625, var6 - 0.29, var2 + 0.29, var4 - var8, var6 + 0.29))) {
            return var4 - var8;
         }
      }

      return Double.NaN;
   }

   private static double[][] a(Minecraft var0, LocalPlayer var1, double[] var2, double var3, int var5) {
      double var6 = var1.getX();
      double var8 = var1.getY();
      double var10 = var1.getZ();
      Vec3 var12 = var1.getDeltaMovement();
      boolean var13 = var1.onGround();
      double var14 = var12.x;
      double var16 = var12.z;
      double var18 = var13 ? 0.0 : var12.y;
      int var20 = (var0.options.keyUp.isDown() ? 1 : 0) - (var0.options.keyDown.isDown() ? 1 : 0);
      int var21 = (var0.options.keyLeft.isDown() ? 1 : 0) - (var0.options.keyRight.isDown() ? 1 : 0);
      boolean var22 = var0.options.keyJump.isDown();
      boolean var23 = var1.isSprinting();
      double var24 = Math.toRadians(var1.getYRot());
      double var26 = Math.sin(var24);
      double var28 = Math.cos(var24);
      double var30 = var20 * 0.98;
      double var32 = var21 * 0.98;
      double var34 = Math.sqrt(var30 * var30 + var32 * var32);
      if (var34 > 1.0) {
         var30 /= var34;
         var32 /= var34;
      }

      double var36 = var32 * var28 - var30 * var26;
      double var38 = var30 * var28 + var32 * var26;
      double var40 = var1.getSpeed();
      double var42 = var23 ? 0.026 : 0.02;
      double[][] var44 = new double[var5 + 1][];
      var44[0] = new double[]{var6, var8, var10};

      for (int var45 = 1; var45 <= var5; var45++) {
         boolean var46 = var13;
         if (var13 && var22) {
            var18 = 0.42;
            if (var23) {
               var14 += -var26 * 0.2;
               var16 += var28 * 0.2;
            }
         }

         double var47 = var13 ? var40 : var42;
         var14 += var36 * var47;
         var16 += var38 * var47;
         var6 += var14;
         var10 += var16;
         var8 += var18;
         var13 = false;
         if (var8 <= var3 && var18 <= 0.0) {
            var8 = var3;
            var13 = true;
         }

         double var49 = var46 ? 0.546 : 0.91;
         var14 *= var49;
         var16 *= var49;
         var18 = var13 ? 0.0 : (var18 - 0.08) * 0.98;
         var44[var45] = new double[]{var6, var8, var10};
      }

      return var44;
   }

   private static double[] a(Minecraft var0, LocalPlayer var1, double[] var2, int var3) {
      double var4 = c(var0, var1);
      if (Double.isNaN(var4)) {
         return null;
      } else {
         double[][] var6 = a(var0, var1, var2, var4, 45);
         double var7 = var1.getEyeY() - var1.getY() - 0.1;
         double[] var9 = a(var0, var1, var6, var2, 0, var7, var4, var3);
         if (var9 == null) {
            return null;
         } else {
            double var10 = 0.0;

            for (int var12 = 1; var12 <= 3 && var12 < var3; var12++) {
               boolean var13 = var6[var12][1] > var4 + 0.001;
               double[] var14 = new double[]{
                  var6[var12][0] - var6[var12 - 1][0], var13 ? var6[var12][1] - var6[var12 - 1][1] : 0.0, var6[var12][2] - var6[var12 - 1][2]
               };
               double[] var15 = a(var0, var1, var6, var14, var12, var7, var4, var3 - var12);
               if (var15 != null) {
                  var10 = Math.max(var10, var15[2]);
               }
            }

            var9[4] = var10;
            return var9;
         }
      }
   }

   private static double[] a(Minecraft var0, LocalPlayer var1, double[][] var2, double[] var3, int var4, double var5, double var7, int var9) {
      double[] var10 = null;

      for (double var11 = 90.0; var11 >= -90.0; var11 -= 2.5) {
         for (int var13 = 0; var13 < (Math.abs(var11) == 90.0 ? 1 : 24); var13++) {
            double var14 = var13 * 15;
            double[] var16 = a(var0, var1, var3, var14, var11, var7, var2, var4, var5);
            if (var16 != null && !(var16[1] > var9) && (var10 == null || var16[0] > var10[2] + 1.0E-6)) {
               var10 = new double[]{var14, var11, var16[0], var16[1], 0.0, var16[2], var16[3], var16[4], var16[5], var16[6], var16[7], var16[1]};
            }
         }
      }

      return var10;
   }

   private static double[] a(Minecraft var0, LocalPlayer var1, double[] var2, double var3, double var5, double var7, double[][] var9, int var10, double var11) {
      double var13 = Math.toRadians(var3);
      double var15 = Math.toRadians(var5);
      double var17 = Math.toRadians(var5 + -20.0);
      double var19 = -Math.sin(var13) * Math.cos(var15);
      double var21 = -Math.sin(var17);
      double var23 = Math.cos(var13) * Math.cos(var15);
      double var25 = Math.sqrt(var19 * var19 + var21 * var21 + var23 * var23);
      double var27 = var19 / var25 * 0.5 + var2[0];
      double var29 = var21 / var25 * 0.5 + var2[1];
      double var31 = var23 / var25 * 0.5 + var2[2];
      double var33 = var9[var10][0];
      double var35 = var9[var10][1] + var11;
      double var37 = var9[var10][2];

      for (int var39 = 0; var10 + var39 < var9.length; var39++) {
         var29 -= 0.05;
         var27 *= 0.99;
         var29 *= 0.99;
         var31 *= 0.99;
         if (var35 + var29 <= var7) {
            double var40 = (var35 - var7) / -var29;
            double var42 = var33 + var27 * var40;
            double var44 = var37 + var31 * var40;
            double[] var46 = var9[var10 + var39];
            double var47 = Math.sqrt((var42 - var46[0]) * (var42 - var46[0]) + (var7 - var46[1]) * (var7 - var46[1]) + (var44 - var46[2]) * (var44 - var46[2]));
            return new double[]{Math.max(0.0, 1.0 - var47 / 4.0), var39 + 1, var42, var7, var44, var46[0], var46[1], var46[2]};
         }

         if (!var0.level.noCollision(var1, new AABB(var33 - 0.125, var35, var37 - 0.125, var33 + 0.125, var35 + 0.25, var37 + 0.125))) {
            return null;
         }

         var33 += var27;
         var35 += var29;
         var37 += var31;
      }

      return null;
   }

   private void a(Minecraft var1, LocalPlayer var2, int var3, float var4, float var5) {
      if (var2.getInventory().getSelectedSlot() != var3) {
         if (this.u < 0) {
            this.u = var2.getInventory().getSelectedSlot();
         }

         var2.getInventory().setSelectedSlot(var3);
      }

      float var6 = var2.getYRot();
      float var7 = var2.getXRot();
      var2.setYRot(var4);
      var2.setXRot(var5);
      var1.gameMode.useItem(var2, InteractionHand.MAIN_HAND);
      var2.setYRot(var6);
      var2.setXRot(var7);
      var2.swing(InteractionHand.MAIN_HAND);
      this.n++;
      if (this.m.b() && this.u >= 0) {
         this.v = 2;
      } else {
         this.u = -1;
      }
   }

   record a(int a, int b, double c, boolean d, Holder<MobEffect> e) {
   }
}
