package nx;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.WindCharge;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class da extends cn {
   public final ew a = this.a(new ew("Łap swoje perły", true));
   public final ew b = this.a(new ew("Łap perły przeciwnika", false));
   public final fb c = this.a(new fb("Zasięg perły przeciwnika", 24.0, 4.0, 48.0, 1.0, " m"));
   public final fa d = this.a(new fa("Gdzie złapać", "Jak najszybciej", "Jak najszybciej", "Najwyżej"));
   public final fb e = this.a(new fb("Minimalny lot perły", 3.0, 0.0, 30.0, 1.0, " t"));
   public final ew f = this.a(new ew("Wróć do slotu", true));
   static final double g = 1.5;
   private static final double w = 0.0172275;
   public static boolean h = false;
   private static final int E = 60;
   public static int i = 0;
   private static final double F = 0.85;
   private final Map<Integer, Integer> G = new HashMap<>();
   private final Map<Integer, Integer> H = new HashMap<>();
   private final Set<Integer> I = new HashSet<>();
   private int J = -1;
   private int K;
   private int L;
   private int M;
   private int N = -1000;
   private int O = -1000;
   private int P = -1;
   private boolean Q;
   private double R = Double.NaN;
   private double S;
   private double T;
   private static final int U = 1;
   public static int j = 1;
   public static boolean k = false;
   private static boolean V;
   public static boolean l;
   public int m;
   public int n = -1;
   public int o = -1;
   public double p;
   public double q;
   public double[] r;
   public double[] s;
   public double[][] t;
   public int u;
   public double[] v;
   private static final double[][] W;
   private static final double[][] X;
   private static double[][] Y;

   public da() {
      super(
         "pearlcatcher",
         "PearlCatcher",
         "Rzucona perła (twoja albo przeciwnika) zostaje złapana w powietrzu: wind charge leci tak, żeby perła w niego trafiła.",
         ar.a,
         -1,
         false
      );
      this.c.g = this.b::b;
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
      this.G.clear();
      this.H.clear();
      this.I.clear();
      this.R = Double.NaN;
   }

   private void d(Minecraft var1) {
      if (this.J >= 0 && var1.player != null && var1.gameMode != null) {
         var1.player.getInventory().setSelectedSlot(this.J);
         ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
      }

      this.J = -1;
      this.K = 0;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         this.M++;
         double var3 = Double.isNaN(this.R) ? 0.0 : var2.getX() - this.R;
         double var5 = Double.isNaN(this.R) ? 0.0 : var2.getY() - this.S;
         double var7 = Double.isNaN(this.R) ? 0.0 : var2.getZ() - this.T;
         this.R = var2.getX();
         this.S = var2.getY();
         this.T = var2.getZ();
         if (this.K > 0 && --this.K == 0) {
            this.d(var1);
         }

         if (this.L > 0) {
            this.L--;
         }

         boolean var9 = var2.getCooldowns().isOnCooldown(new ItemStack(Items.ENDER_PEARL));
         if (var9 && !this.Q) {
            this.N = this.M;
         }

         this.Q = var9;

         for (Entity var11 : var1.level.entitiesForRendering()) {
            if ((var11 instanceof ThrownEnderpearl || var11 instanceof WindCharge)
               && this.I.add(var11.getId())
               && var11 instanceof Projectile var12
               && var12.getOwner() == var2) {
               int var13 = this.M - (var11 instanceof ThrownEnderpearl ? this.N : this.O);
               if (var13 >= 1 && var13 <= 40) {
                  this.P = var13;
                  if (var11 instanceof ThrownEnderpearl) {
                     this.H.put(var11.getId(), Math.max(0, var13 - 1));
                  }
               }
            }
         }

         this.I.removeIf(var1x -> var1.level.getEntity(var1x) == null);
         this.G.keySet().removeIf(var1x -> var1.level.getEntity(var1x) == null);
         this.H.keySet().removeIf(var1x -> var1.level.getEntity(var1x) == null);
         if (this.L <= 0 && var1.gui.screen() == null) {
            boolean var22 = var2.getOffhandItem().is(Items.WIND_CHARGE);
            int var23 = var22 ? -1 : bz.a(var1, Items.WIND_CHARGE);
            if (var22 || var23 >= 0) {
               if (!var2.getCooldowns().isOnCooldown(new ItemStack(Items.WIND_CHARGE))) {
                  double[] var24 = new double[]{var2.getX(), var2.getEyeY(), var2.getZ()};
                  double[] var25 = new double[]{var3, var2.onGround() ? 0.0 : var5, var7};
                  int var14 = this.P >= 0 ? Math.max(0, this.P - 1) : a(var1, var2);

                  for (Entity var16 : var1.level.entitiesForRendering()) {
                     if (var16 instanceof ThrownEnderpearl var17 && var16.isAlive() && this.G.getOrDefault(var16.getId(), 0) < 2) {
                        Entity var18 = var17.getOwner();
                        boolean var19 = var18 == var2 && !l;
                        if ((var19 ? this.a.b() : this.b.b())
                           && (
                              var19
                                 || !(var18 instanceof Player var20 && co.aL != null && co.aL.a((Entity)var20))
                                    && !(var17.distanceToSqr(var2) > this.c.d() * this.c.d())
                           )) {
                           V = !var19;
                           int var21;
                           double[] var26;
                           if (var19) {
                              var21 = this.H.getOrDefault(var16.getId(), var14);
                              var26 = this.a(var1, var2, var17, var24, var25, new int[]{var21});
                           } else {
                              var21 = var14 + j;
                              var26 = this.a(var1, var2, var17, var24, var25, new int[]{var21});
                           }

                           if (var26 != null) {
                              this.a(var1, var2, var22 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND, var23, (float)var26[0], (float)var26[1]);
                              this.O = this.M;
                              this.p = var26[2];
                              this.q = var26[3];
                              this.n = var21;
                              this.o = this.P;
                              this.r = var24;
                              this.s = a(var26[0], var26[1], 0.0, 0.0, var25);
                              this.t = a(var17, var21, 40);
                              this.u = var17.tickCount;
                              this.v = var26;
                              this.G.merge(var16.getId(), 1, Integer::sum);
                              this.L = 10;
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int a(Minecraft var0, LocalPlayer var1) {
      PlayerInfo var2 = var0.getConnection() == null ? null : var0.getConnection().getPlayerInfo(var1.getUUID());
      int var3 = var2 == null ? 0 : Math.round(var2.getLatency() / 50.0F);
      return Math.max(0, Math.min(20, var3));
   }

   private static double[][] a(ThrownEnderpearl var0, int var1, int var2) {
      double var3 = var0.getX();
      double var5 = var0.getY();
      double var7 = var0.getZ();
      Vec3 var9 = var0.getDeltaMovement();
      double var10 = var9.x;
      double var12 = var9.y;
      double var14 = var9.z;
      double var16 = var10;
      double var18 = var12;
      double var20 = var14;

      for (int var22 = 1; var22 < var0.tickCount; var22++) {
         var16 /= 0.99;
         var18 = var18 / 0.99 + 0.03;
         var20 /= 0.99;
      }

      if (k && V && var0.tickCount >= 1) {
         var3 += var16;
         var5 += var18;
         var7 += var20;
      }

      double[][] var25 = new double[var2 + 1][];

      for (int var23 = -var1; var23 <= var2; var23++) {
         if (var23 >= 0) {
            var25[var23] = new double[]{var3, var5, var7};
         }

         double var24 = var12 - 0.03;
         var10 *= 0.99;
         var12 = var24 * 0.99;
         var14 *= 0.99;
         var3 += var10;
         var5 += var12;
         var7 += var14;
      }

      return var25;
   }

   static double a(int var0) {
      return h ? 0.3 : Math.max(0.0, Math.min(0.3, (var0 - 2) / 20.0));
   }

   private double[] a(Minecraft var1, LocalPlayer var2, ThrownEnderpearl var3, double[] var4, double[] var5, int[] var6) {
      Y = X;
      double[] var7 = this.b(var1, var2, var3, var4, var5, var6);
      Y = W;
      return var7 != null ? var7 : this.b(var1, var2, var3, var4, var5, var6);
   }

   private double[] b(Minecraft var1, LocalPlayer var2, ThrownEnderpearl var3, double[] var4, double[] var5, int[] var6) {
      int var7 = Integer.MAX_VALUE;
      int var8 = 0;

      for (int var12 : var6) {
         var7 = Math.min(var7, var12);
         var8 = Math.max(var8, var12);
      }

      var7 = Math.max(0, var7 - 1);
      var8++;
      int var54 = var8 - var7 + 1;
      da.a var55 = new da.a(var7, new double[var54][][], new int[var54], new boolean[var54]);

      for (int var56 = 0; var56 < var54; var56++) {
         var55.b()[var56] = a(var3, var7 + var56, 62);
         var55.c()[var56] = var3.tickCount + var7 + var56;

         for (int var15 : var6) {
            if (var15 == var7 + var56) {
               var55.d()[var56] = true;
            }
         }
      }

      int var57 = var6[0];
      double[][] var59 = var55.b()[var57 - var7];
      int var60 = Math.max(1, this.e.d().intValue() - var3.tickCount - var57);
      double[] var61 = null;

      for (int var62 = var60; var62 <= 60; var62++) {
         double var16 = var59[var62][0] + (var59[var62 + 1][0] - var59[var62][0]) * 0.75;
         double var18 = var59[var62][1] + (var59[var62 + 1][1] - var59[var62][1]) * 0.75;
         double var20 = var59[var62][2] + (var59[var62 + 1][2] - var59[var62][2]) * 0.75;
         double var22 = var16 - var4[0] - var5[0] * var62;
         double var24 = var18 - var4[1] - var5[1] * var62;
         double var26 = var20 - var4[2] - var5[2] * var62;
         double var28 = Math.sqrt(var22 * var22 + var24 * var24 + var26 * var26);
         if (!(var28 < 1.0E-6)) {
            double var30 = var28 / (1.5 * var62);
            if (!(var30 > 1.25) && !(var30 < 0.75)) {
               double var32 = Math.toDegrees(Math.atan2(-var22, var26));
               double var34 = -Math.toDegrees(Math.asin(Math.max(-1.0, Math.min(1.0, var24 / var28))));
               double[] var36 = a(var55, var4, var5, var32, var34, var62);
               double var37 = var36[0] + 0.3 * var36[1];

               for (double var39 = 1.0; var39 >= 0.1; var39 /= 2.0) {
                  boolean var41 = true;

                  for (int var42 = 0; var41 && var42 < 6; var42++) {
                     var41 = false;

                     for (int var43 = -1; var43 <= 1; var43++) {
                        for (int var44 = -1; var44 <= 1; var44++) {
                           if (var43 != 0 || var44 != 0) {
                              double var45 = var32 + var43 * var39;
                              double var47 = var34 + var44 * var39;
                              double[] var49 = a(var55, var4, var5, var45, var47, var62);
                              double var50 = var49[0] + 0.3 * var49[1];
                              if (var50 < var37 - 1.0E-4) {
                                 var37 = var50;
                                 var36 = var49;
                                 var32 = var45;
                                 var34 = var47;
                                 var41 = true;
                              }
                           }
                        }
                     }
                  }
               }

               if (!(var36[0] > 0.85)) {
                  double[] var63 = a(var32, var34, 0.0, 0.0, var5);
                  int var40 = a(var59, var4, var63, var3.tickCount + var57);
                  if (var40 >= var60 && a(var1, var2, var4, var63, var40) && a(var1, var3, var59, var40)) {
                     boolean var64 = var61 == null
                        || var37 < var61[4] - 0.05
                        || Math.abs(var37 - var61[4]) <= 0.05 && this.d.a("Najwyżej") && var59[var40][1] > var61[2];
                     if (var64) {
                        var61 = new double[]{var32, var34, var59[var40][1], var36[0], var37};
                     }

                     if (var61[3] <= 0.5 && var61[4] <= 1.0 && this.d.a("Jak najszybciej")) {
                        break;
                     }
                  }
               }
            }
         }
      }

      return var61;
   }

   private static double[] a(double var0, double var2, double var4, double var6, double[] var8) {
      double var9 = Math.toRadians(var0);
      double var11 = Math.toRadians(var2);
      double var13 = -Math.sin(var9) * Math.cos(var11);
      double var15 = -Math.sin(var11);
      double var17 = Math.cos(var9) * Math.cos(var11);
      double var19 = Math.cos(var9);
      double var21 = Math.sin(var9);
      double var23 = -Math.sin(var9) * Math.sin(var11);
      double var25 = Math.cos(var11);
      double var27 = Math.cos(var9) * Math.sin(var11);
      return new double[]{
         (var13 + var19 * var4 + var23 * var6) * 1.5 + var8[0], (var15 + var25 * var6) * 1.5 + var8[1], (var17 + var21 * var4 + var27 * var6) * 1.5 + var8[2]
      };
   }

   private static double[] a(da.a var0, double[] var1, double[] var2, double var3, double var5, int var7) {
      double var8 = 0.0;
      double var10 = 0.0;

      for (int var12 = 0; var12 < var0.b().length; var12++) {
         for (double[] var16 : Y) {
            double[] var17 = a(var3, var5, var16[0], var16[1], var2);
            double var18 = Math.min(3.0, a(var0.b()[var12], var1, var17, Math.max(0, var7 - 6), Math.min(60, var7 + 6), var0.c()[var12], 0));
            if (var0.d()[var12]) {
               var8 = Math.max(var8, var18);
            } else {
               var10 = Math.max(var10, var18);
            }
         }
      }

      return new double[]{var8, var10};
   }

   private static double a(double[][] var0, double[] var1, double[] var2, int var3, int var4, int var5, int var6) {
      double var7 = Double.MAX_VALUE;

      for (int var9 = var3; var9 <= var4 && var9 + 1 < var0.length; var9++) {
         double var10 = var1[0] + var2[0] * (var9 + var6);
         double var12 = var1[1] + var2[1] * (var9 + var6) + 0.00625;
         double var14 = var1[2] + var2[2] * (var9 + var6);
         double var16 = 0.15625 + a(var5 + var9 + 1);
         double[] var18 = var0[var9];
         double[] var19 = var0[var9 + 1];
         double var20 = Math.max(Math.abs(var18[0] - var10), Math.max(Math.abs(var18[1] - var12), Math.abs(var18[2] - var14))) / var16;
         double var22 = Double.MAX_VALUE;

         for (int var24 = 0; var24 <= 8; var24++) {
            double var25 = var24 / 8.0;
            double var27 = var18[0] + (var19[0] - var18[0]) * var25;
            double var29 = var18[1] + (var19[1] - var18[1]) * var25;
            double var31 = var18[2] + (var19[2] - var18[2]) * var25;
            double var33 = Math.max(Math.abs(var27 - var10), Math.max(Math.abs(var29 - var12), Math.abs(var31 - var14))) / var16;
            if (var33 < var22) {
               var22 = var33;
            }
         }

         var7 = Math.min(var7, Math.max(var22, 2.0 - var20));
      }

      return var7;
   }

   static int a(double[][] var0, double[] var1, double[] var2, int var3) {
      for (int var4 = 0; var4 + 1 < var0.length; var4++) {
         double var5 = var1[0] + var2[0] * var4;
         double var7 = var1[1] + var2[1] * var4;
         double var9 = var1[2] + var2[2] * var4;
         double var11 = a(var3 + var4 + 1);
         double var13 = 0.15625 + var11;
         if (a(var0[var4], var0[var4 + 1], var5 - var13, var7 - 0.15 - var11, var9 - var13, var5 + var13, var7 - 0.15 + 0.3125 + var11, var9 + var13)) {
            return var4;
         }
      }

      return -1;
   }

   private static boolean a(double[] var0, double[] var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (var0[0] > var2 && var0[0] < var8 && var0[1] > var4 && var0[1] < var10 && var0[2] > var6 && var0[2] < var12) {
         return false;
      } else {
         double var14 = 0.0;
         double var16 = 1.0;
         double[] var18 = new double[]{var2, var4, var6};
         double[] var19 = new double[]{var8, var10, var12};

         for (int var20 = 0; var20 < 3; var20++) {
            double var21 = var1[var20] - var0[var20];
            if (Math.abs(var21) < 1.0E-9) {
               if (var0[var20] < var18[var20] || var0[var20] > var19[var20]) {
                  return false;
               }
            } else {
               double var23 = (var18[var20] - var0[var20]) / var21;
               double var25 = (var19[var20] - var0[var20]) / var21;
               var14 = Math.max(var14, Math.min(var23, var25));
               var16 = Math.min(var16, Math.max(var23, var25));
               if (var14 > var16) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, double[] var2, double[] var3, int var4) {
      for (int var5 = 0; var5 <= var4; var5++) {
         for (int var6 = 0; var6 < 3; var6++) {
            double var7 = var5 + var6 / 3.0;
            double var9 = var2[0] + var3[0] * var7;
            double var11 = var2[1] + var3[1] * var7;
            double var13 = var2[2] + var3[2] * var7;
            if (!var0.level.noCollision(var1, new AABB(var9 - 0.15, var11 - 0.15, var13 - 0.15, var9 + 0.15, var11 + 0.15, var13 + 0.15))) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean a(Minecraft var0, ThrownEnderpearl var1, double[][] var2, int var3) {
      for (int var4 = 0; var4 <= var3 && var4 < var2.length; var4++) {
         double var5 = var2[var4][0];
         double var7 = var2[var4][1];
         double var9 = var2[var4][2];
         if (!var0.level.noCollision(var1, new AABB(var5 - 0.125, var7, var9 - 0.125, var5 + 0.125, var7 + 0.25, var9 + 0.125))) {
            return false;
         }
      }

      return true;
   }

   private void a(Minecraft var1, LocalPlayer var2, InteractionHand var3, int var4, float var5, float var6) {
      if (var3 == InteractionHand.MAIN_HAND && var2.getInventory().getSelectedSlot() != var4) {
         if (this.J < 0) {
            this.J = var2.getInventory().getSelectedSlot();
         }

         var2.getInventory().setSelectedSlot(var4);
      }

      float var7 = var2.getYRot();
      float var8 = var2.getXRot();
      var2.setYRot(var5);
      var2.setXRot(var6);
      var1.gameMode.useItem(var2, var3);
      var2.setYRot(var7);
      var2.setXRot(var8);
      var2.swing(var3);
      this.m++;
      if (this.f.b() && this.J >= 0) {
         this.K = 2;
      } else {
         this.J = -1;
      }
   }

   static {
      double var0 = 0.012920625;
      double var2 = var0 * 0.75;
      W = new double[][]{
         {0.0, 0.0},
         {0.012920625, 0.0},
         {-var0, 0.0},
         {0.0, 0.012920625},
         {0.0, -var0},
         {0.00969046875, 0.00969046875},
         {var2, -var2},
         {-var2, var2},
         {-var2, -var2}
      };
      double var4 = 0.0172275;
      double var6 = 0.012920625;
      X = new double[][]{
         {0.0, 0.0}, {0.0172275, 0.0}, {-var4, 0.0}, {0.0, 0.0172275}, {0.0, -var4}, {0.012920625, 0.012920625}, {var6, -var6}, {-var6, var6}, {-var6, -var6}
      };
      Y = W;
   }

   record a(int a, double[][][] b, int[] c, boolean[] d) {
   }
}
