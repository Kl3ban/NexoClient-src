package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class al extends cn {
   private static final int h = 60;
   private static final int i = 3;
   private static final int j = 13;
   private static final double[][] k = new double[][]{
      {-1.0, 0.0, 0.0}, {1.0, 0.0, 0.0}, {2.0, 0.0, 0.0}, {0.0, 0.012, 0.0}, {0.0, -0.012, 0.0}, {0.0, 0.0, 0.012}, {0.0, 0.0, -0.012}
   };
   private static final double[][] l = new double[][]{{-1.0, 0.0, 0.0}, {1.0, 0.0, 0.0}, {0.0, 0.2, 0.0}, {0.0, -0.2, 0.0}, {0.0, 0.0, 0.2}, {0.0, 0.0, -0.2}};
   public final ew a = this.a(new ew("Tylko łuk z Punchem", true));
   public final ew b = this.a(new ew("Powtarzaj, gdy trzymasz PPM", false));
   public final ew c = this.a(new ew("Kucanie = zwykły strzał", true));
   public final ew d = this.a(new ew("Koryguj bieg, gdy strzała minie", true));
   public final ew e = this.a(new ew("Timer po trafieniu strzałą", false));
   public final fb f = this.a(new fb("Szybkość timera", 1.5, 1.1, 4.0, 0.1, "x"));
   public final fb g = this.a(new fb("Czas timera", 10.0, 1.0, 40.0, 1.0, " t"));
   private int m;
   private int n;
   private boolean o;
   private al.b p;
   private al.a q;
   private InteractionHand r = InteractionHand.MAIN_HAND;
   private boolean s;
   private boolean t;
   private int u;
   private int[] v;
   double w;
   double E;
   double F;

   public al() {
      super("autopunch", "AutoPunch", "Używasz łuku, a strzała sama wybija cię do przodu (bow boost).", ar.a, -1, false);
      this.f.g = this.e::b;
      this.g.g = this.e::b;
   }

   @Override
   protected void b() {
      this.p = null;
      this.q = null;
      this.v = null;
      this.s = false;
      this.m = 0;
      this.n = 0;
   }

   public static float d() {
      al var0 = co.n;
      return var0 != null && var0.m() && var0.m > 0 ? var0.f.d().floatValue() : 1.0F;
   }

   static boolean e() {
      return co.n != null && co.n.m() && co.n.p != null;
   }

   public static boolean c(Minecraft var0) {
      al var1 = co.n;
      if (var1 != null && var1.m() && var0.player != null && (var1.q != null || var1.s)) {
         return var1.c.b() && var0.player.isShiftKeyDown() ? false : var0.player.getItemInHand(var1.r).getItem() instanceof BowItem;
      } else {
         return false;
      }
   }

   public static int[] f() {
      return co.n != null && co.n.m() ? co.n.v : null;
   }

   @Override
   public void b(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.gameMode != null) {
         this.v = null;
         if (this.m > 0) {
            this.m--;
         }

         if (this.n > 0) {
            this.n--;
         }

         boolean var3 = var2.hurtTime > 0;
         if (var3 && !this.o && this.n > 0 && this.e.b()) {
            this.m = this.g.d().intValue();
            this.n = 0;
         }

         this.o = var3;
         if (!var1.options.keyUse.isDown()) {
            this.s = false;
            this.u = 0;
         }

         if (this.q != null && this.a(var1, var2, this.q)) {
            this.q = null;
         }

         this.a(var1, var2);
         this.w = var2.getX();
         this.E = var2.getY();
         this.F = var2.getZ();
      } else {
         this.b();
      }
   }

   private void a(Minecraft var1, LocalPlayer var2) {
      ItemStack var3 = var2.getUseItem();
      if (var2.isUsingItem() && var3.getItem() instanceof BowItem) {
         if (this.p != null) {
            dg.a(var2, this.p.a(), this.p.b(), 400.0F);
            this.r = var2.getUsedItemHand();
            this.q = new al.a(var2, this.p);
            this.n = 100;

            for (Entity var8 : var1.level.entitiesForRendering()) {
               if (a(var2, var8)) {
                  this.q.a.add(var8.getId());
               }
            }

            var1.gameMode.releaseUsingItem(var2);
            this.s = !this.b.b();
            this.u = 0;
            this.p = null;
         } else {
            int var4 = var2.getTicksUsingItem() + 1;
            if (this.q == null && var4 >= 3 && (!this.c.b() || !var2.isShiftKeyDown())) {
               if ((!this.a.b() || a(var3)) && !var2.getProjectile(var3).isEmpty()) {
                  if (var4 <= 13) {
                     this.p = this.a(var1, var2, var4);
                     if (this.p != null) {
                        dg.a(var2, this.p.a(), this.p.b(), 400.0F);
                     }
                  } else if (this.u < 3 && var2.getUsedItemHand() == InteractionHand.MAIN_HAND) {
                     this.u++;
                     int var7 = var2.getInventory().getSelectedSlot();
                     var2.getInventory().setSelectedSlot((var7 + 1) % 9);
                     ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
                     var2.getInventory().setSelectedSlot(var7);
                     ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
                     var2.stopUsingItem();
                  } else {
                     if (!this.t) {
                        MutableComponent var5 = Component.literal("AutoPunch: strzała nie ma tu miejsca (coś nad głową), więc łuk strzeli normalnie");
                        var2.sendOverlayMessage(var5);
                     }

                     this.t = true;
                  }
               }
            }
         }
      } else {
         this.p = null;
         this.t = false;
      }
   }

   private al.b a(Minecraft var1, LocalPlayer var2, int var3) {
      int var4 = var3 <= 4 ? 0 : (var3 == 5 ? 1 : (var3 == 6 ? 2 : (var3 == 7 ? 4 : k.length)));
      double var5 = var3 / 20.0;
      double var7 = var5 * var5 + var5 * 2.0;
      int[] var9 = d(var1);
      float var10 = a(var2, var9);
      double var11 = -Math.sin(Math.toRadians(var10));
      double var13 = Math.cos(Math.toRadians(var10));
      double[][] var15 = a(var1, var2, var9, 0, true, 0);
      double[][] var16 = a(var1, var2, var9, 0, true, 2);
      ArrayList var17 = new ArrayList();

      for (double var18 = -30.0; var18 <= 75.0; var18 += 0.5) {
         float var20 = var18 < 0.0 ? var10 + 180.0F : var10;
         float var21 = (float)(Math.abs(var18) - 90.0);
         double[][] var22 = var18 < 0.0 ? var16 : var15;
         double[] var23 = a(var22, var2, var20, var21, var7);
         int var24 = a(var23, var22, 1, 0, 0.0, 0.0, var11, var13, false, 0);
         if (var24 >= 0) {
            int var25 = 0;

            for (double[] var29 : k) {
               if (a(var23, var22, 1, (int)var29[0], var29[1], var29[2], var11, var13, false, 0) < 0) {
                  var25++;
               }
            }

            if (var25 <= var4) {
               var17.add(new al.b(var20, var21, var7, var24 + var25 * 10 + Math.abs(var18) * 0.01, var24));
            }
         }
      }

      var17.sort(Comparator.comparingDouble(al.b::d));

      for (int var30 = 0; var30 < Math.min(25, var17.size()); var30++) {
         al.b var19 = (al.b)var17.get(var30);
         double[][] var31 = Math.abs(var19.a() - var10) > 90.0F ? var16 : var15;
         if (a(var1, var2, a(var31, var2, var19.a(), var19.b(), var7), var19.e())) {
            return var19;
         }
      }

      return null;
   }

   static double[] a(double[][] var0, LocalPlayer var1, float var2, float var3, double var4) {
      double var6 = Math.toRadians(var2);
      double var8 = Math.toRadians(var3);
      double[] var10 = var0[1];
      double[] var11 = var0[0];
      return new double[]{
         var10[0],
         var10[1] + var1.getEyeHeight() - 0.1,
         var10[2],
         -Math.sin(var6) * Math.cos(var8) * var4 + var10[0] - var11[0],
         -Math.sin(var8) * var4 + (var10[3] > 0.0 ? 0.0 : var10[1] - var11[1]),
         Math.cos(var6) * Math.cos(var8) * var4 + var10[2] - var11[2]
      };
   }

   private static boolean a(ItemStack var0) {
      return var0.getEnchantments().keySet().stream().anyMatch(var0x -> var0x.is(Enchantments.PUNCH));
   }

   private static boolean a(LocalPlayer var0, Entity var1) {
      return var1 instanceof AbstractArrow var2 && var2.getOwner() == var0;
   }

   static int[] d(Minecraft var0) {
      return new int[]{
         (var0.options.keyUp.isDown() ? 1 : 0) - (var0.options.keyDown.isDown() ? 1 : 0),
         (var0.options.keyLeft.isDown() ? 1 : 0) - (var0.options.keyRight.isDown() ? 1 : 0),
         var0.options.keyJump.isDown() ? 1 : 0
      };
   }

   static float a(LocalPlayer var0, int[] var1) {
      return var0.getYRot() - (var1[0] == 0 && var1[1] == 0 ? 0.0F : (float)Math.toDegrees(Math.atan2(var1[1], var1[0])));
   }

   private static void a(double[] var0) {
      var0[0] += var0[3];
      var0[1] += var0[4];
      var0[2] += var0[5];
      var0[3] *= 0.99;
      var0[4] = var0[4] * 0.99 - 0.05;
      var0[5] *= 0.99;
   }

   private boolean a(Minecraft var1, LocalPlayer var2, al.a var3) {
      int var4 = b(var1, var2);
      a(var3.c);
      var3.h++;
      if (var3.f == null) {
         for (Entity var6 : var1.level.entitiesForRendering()) {
            if (a(var2, var6) && !var3.a.contains(var6.getId())) {
               var3.f = var6;
               Vec3 var7 = var6.getDeltaMovement();
               double[] var8 = new double[]{var6.getX(), var6.getY(), var6.getZ(), var7.x, var7.y, var7.z};

               for (int var9 = var6.tickCount; var9 < var3.h; var9++) {
                  a(var8);
               }

               System.arraycopy(var8, 0, var3.c, 0, 6);
               break;
            }
         }
      } else {
         if (var3.f.isRemoved()) {
            return true;
         }

         Vec3 var10 = new Vec3(var3.f.getX(), var3.f.getY(), var3.f.getZ());
         var3.j = var3.g != null && var3.g.distanceToSqr(var10) < 1.0E-8 ? var3.j + 1 : 0;
         var3.g = var10;
         if (var3.j >= 3) {
            return true;
         }
      }

      if (!var3.k) {
         var3.k = a(var3.c, var2.getX(), var2.getY(), var2.getZ(), var2.getBbWidth() / 2.0F, var2.getBbHeight());
      }

      if (var3.f == null && var3.h > 8 && var2.hurtTime == 9) {
         return true;
      } else {
         if (var3.c[1] < var2.getY() - 1.0 && var3.c[4] < 0.0) {
            var3.i++;
         }

         if (var3.i <= var4 + 6 && var3.h <= 80 + var4) {
            if (var3.i == 0 && this.d.b() && !var2.isUsingItem()) {
               this.b(var1, var2, var3);
            }

            return false;
         } else {
            return true;
         }
      }
   }

   private static int b(Minecraft var0, LocalPlayer var1) {
      PlayerInfo var2 = var0.getConnection() == null ? null : var0.getConnection().getPlayerInfo(var0.player.getUUID());
      return var2 == null ? 2 : Math.max(1, Math.min(20, var2.getLatency() / 50 + 1));
   }

   private void b(Minecraft var1, LocalPlayer var2, al.a var3) {
      int[] var4 = d(var1);
      int var5 = a(var3, a(var1, var2, var4, 60, false, 0));
      if (var5 <= l.length) {
         for (int var6 = 0; var6 < 2; var6++) {
            for (int var7 = 1; var7 >= -1; var7--) {
               for (int var8 = -1; var8 <= 1; var8++) {
                  for (int var9 = var4[2]; var9 >= 0; var9--) {
                     if ((var9 != 0 || var4[2] != 1 || var7 == var4[0] && var8 == var4[1]) && (var7 != var4[0] || var8 != var4[1] || var9 != var4[2])) {
                        int[] var10 = new int[]{var7, var8, var9};
                        int var11 = a(var3, a(var1, var2, var10, var6 == 0 ? 3 : 60, false, 0));
                        if (var11 > var5) {
                           var5 = var11;
                           this.v = var10;
                        }
                     }
                  }
               }
            }

            if (var5 > l.length) {
               return;
            }
         }
      }
   }

   private static int a(al.a var0, double[][] var1) {
      if (a(var0.c, var1, 0, 0, 0.0, 0.0, var0.d, var0.e, var0.k, 1) < 0) {
         return 0;
      } else {
         int var2 = 1;

         for (double[] var6 : l) {
            if (a(var0.c, var1, 0, (int)var6[0], var6[1], var6[2], var0.d, var0.e, var0.k, 1) >= 0) {
               var2++;
            }
         }

         return var2;
      }
   }

   private static double[][] a(Minecraft var0, LocalPlayer var1, int[] var2, int var3, boolean var4, int var5) {
      byte var6 = 64;
      double[][] var7 = new double[var6][];
      int[] var8 = d(var0);
      double var9 = var1.getX();
      double var11 = var1.getY();
      double var13 = var1.getZ();
      double var15 = var1.getDeltaMovement().x;
      double var17 = var1.getDeltaMovement().y;
      double var19 = var1.getDeltaMovement().z;
      double var21 = var1.getBbWidth() / 2.0F;
      double var23 = var1.getBbHeight();
      double var25 = var1.getSpeed() / (var1.isSprinting() ? 1.3 : 1.0);
      double var27 = var1.getAttributeValue(Attributes.JUMP_STRENGTH) + var1.getJumpBoostPower();
      boolean var29 = var1.onGround();
      boolean var30 = var1.isSprinting();
      boolean var31 = var1.hasEffect(MobEffects.SLOW_FALLING);
      boolean var32 = var0.options.keySprint.isDown() || var30;
      boolean var33 = var1.isShiftKeyDown();
      var7[0] = new double[]{var9, var11, var13, var29 ? 1.0 : 0.0};

      for (int var34 = 1; var34 < var6; var34++) {
         int[] var35 = var3 != 0 && var34 > var3 ? var8 : var2;
         boolean var36 = var4 && var34 == 1;
         boolean var37 = var35[0] != 0 || var35[1] != 0;
         if (var36 || var35[0] <= 0 || var33 || var34 <= var5) {
            var30 = false;
         } else if (var29 && var32) {
            var30 = true;
         }

         double var38 = Math.toRadians(a(var1, var35));
         double var40 = var37 ? -Math.sin(var38) : 0.0;
         double var42 = var37 ? Math.cos(var38) : 0.0;
         if (var29 && var35[2] == 1) {
            var17 = Math.max(var27, var17);
            if (var30) {
               var15 += var40 * 0.2;
               var19 += var42 * 0.2;
            }
         }

         double var44 = (var35[0] != 0 && var35[1] != 0 ? 1.0 : 0.98) * (var36 ? 0.2 : 1.0) * (var33 ? 0.3 : 1.0);
         double var46 = var44 * (var29 ? var25 * (var30 ? 1.3 : 1.0) : (var30 ? 0.026 : 0.02));
         double var48 = var29 ? 0.546 : 0.91;
         var15 += var40 * var46;
         var19 += var42 * var46;
         Vec3 var50 = new Vec3(var15, var17, var19);
         AABB var51 = new AABB(var9 - var21, var11, var13 - var21, var9 + var21, var11 + var23, var13 + var21);
         Vec3 var52 = Entity.collideBoundingBox(var1, var50, var51, var0.level, List.of());
         if (var29 && (Math.abs(var52.x - var15) > 1.0E-7 || Math.abs(var52.z - var19) > 1.0E-7)) {
            Vec3 var53 = Entity.collideBoundingBox(var1, new Vec3(var15, 0.6, var19), var51, var0.level, List.of());
            Vec3 var54 = Entity.collideBoundingBox(var1, new Vec3(0.0, -var53.y, 0.0), var51.move(var53), var0.level, List.of());
            if (var53.x * var53.x + var53.z * var53.z > var52.x * var52.x + var52.z * var52.z) {
               var52 = var53.add(var54);
            }
         }

         if (Math.abs(var52.x - var15) > 1.0E-7) {
            var15 = 0.0;
         }

         if (Math.abs(var52.z - var19) > 1.0E-7) {
            var19 = 0.0;
         }

         var29 = var17 < 0.0 && var52.y > var17 + 1.0E-7;
         if (Math.abs(var52.y - var17) > 1.0E-7) {
            var17 = 0.0;
         }

         var9 += var52.x;
         var11 += var52.y;
         var13 += var52.z;
         var15 *= var48;
         var19 *= var48;
         var17 = (var17 - (var31 && var17 <= 0.0 ? 0.01 : 0.08)) * 0.98;
         var7[var34] = new double[]{var9, var11, var13, var29 ? 1.0 : 0.0};
      }

      return var7;
   }

   private static boolean a(double[] var0, double var1, double var3, double var5, double var7, double var9) {
      double var11 = 1.25;
      return var0[0] + Math.max(0.0, var0[3]) + var11 < var1 - var7
         || var0[0] + Math.min(0.0, var0[3]) - var11 > var1 + var7
         || var0[2] + Math.max(0.0, var0[5]) + var11 < var5 - var7
         || var0[2] + Math.min(0.0, var0[5]) - var11 > var5 + var7
         || var0[1] + Math.max(0.0, var0[4]) + 1.5 < var3
         || var0[1] + Math.min(0.0, var0[4]) - 1.0 > var3 + var9;
   }

   private static int a(double[] var0, double[][] var1, int var2, int var3, double var4, double var6, double var8, double var10, boolean var12, int var13) {
      double[] var14 = (double[])var0.clone();
      var14[var13 == 0 ? 3 : 0] = var14[var13 == 0 ? 3 : 0] + (var8 * var4 - var10 * var6);
      var14[var13 == 0 ? 5 : 2] = var14[var13 == 0 ? 5 : 2] + (var10 * var4 + var8 * var6);
      LocalPlayer var15 = Minecraft.getInstance().player;
      double var16 = var15.getBbWidth() / 2.0F;
      double var18 = var15.getBbHeight();

      for (int var20 = 1; var20 <= 60; var20++) {
         double[] var21 = var1[Math.max(0, Math.min(var1.length - 1, var2 + var20 + var3))];
         if (var12) {
            int var22 = a(
               var14, var21[0] - var16 - 0.3, var21[1] - 0.3, var21[2] - var16 - 0.3, var21[0] + var16 + 0.3, var21[1] + var18 + 0.3, var21[2] + var16 + 0.3
            );
            if (var22 < 0) {
               return -1;
            }

            if (var22 > 0) {
               double var23 = Math.hypot(var14[3], var14[5]);
               return var23 > 0.008 && (var14[3] * var8 + var14[5] * var10) / var23 > 0.7 ? var20 : -1;
            }
         }

         a(var14);
         if (!var12) {
            var12 = a(var14, var21[0], var21[1], var21[2], var16, var18);
         } else if (var14[4] < 0.0 && var14[1] < var21[1] - 3.0) {
            return -1;
         }
      }

      return -1;
   }

   private static int a(double[] var0, double var1, double var3, double var5, double var7, double var9, double var11) {
      if (var0[0] > var1 && var0[0] < var7 && var0[1] > var3 && var0[1] < var9 && var0[2] > var5 && var0[2] < var11) {
         return -1;
      } else {
         double var13 = 0.0;
         double var15 = 1.0;

         for (int var17 = 0; var17 < 3; var17++) {
            double var18 = var17 == 0 ? var1 : (var17 == 1 ? var3 : var5);
            double var20 = var17 == 0 ? var7 : (var17 == 1 ? var9 : var11);
            double var22 = var0[var17 + 3];
            if (Math.abs(var22) < 1.0E-9) {
               if (var0[var17] < var18 || var0[var17] > var20) {
                  return 0;
               }
            } else {
               double var24 = (var18 - var0[var17]) / var22;
               double var26 = (var20 - var0[var17]) / var22;
               var13 = Math.max(var13, Math.min(var24, var26));
               var15 = Math.min(var15, Math.max(var24, var26));
            }
         }

         return var13 <= var15 ? 1 : 0;
      }
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, double[] var2, int var3) {
      for (int var4 = 1; var4 < var3; var4++) {
         a(var2);
         if (!var0.level.noCollision(var1, new AABB(var2[0] - 0.1, var2[1], var2[2] - 0.1, var2[0] + 0.1, var2[1] + 0.2, var2[2] + 0.1))) {
            return false;
         }
      }

      return true;
   }

   static final class a {
      final Set<Integer> a = new HashSet<>();
      final al.b b;
      final double[] c;
      final double d;
      final double e;
      Entity f;
      Vec3 g;
      int h;
      int i;
      int j;
      boolean k;

      a(LocalPlayer var1, al.b var2) {
         this.b = var2;
         al var3 = co.n;
         double[][] var4 = new double[][]{{var3.w, var3.E, var3.F, 0.0}, {var1.getX(), var1.getY(), var1.getZ(), var1.onGround() ? 1.0 : 0.0}};
         this.c = al.a(var4, var1, var2.a(), var2.b(), var2.c());
         int[] var5 = al.d(Minecraft.getInstance());
         double var6 = Math.toRadians(al.a(var1, var5));
         this.d = -Math.sin(var6);
         this.e = Math.cos(var6);
      }
   }

   record b(float a, float b, double c, double d, int e) {
   }
}
