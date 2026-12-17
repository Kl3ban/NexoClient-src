package nx;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ao extends cn {
   private static final double i = 22.0;
   private static final double j = 9.0;
   private static final Identifier k = Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/snow.png");
   private static final Identifier[] l = new Identifier[]{
      Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/snowflake_1.png"),
      Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/snowflake_2.png"),
      Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/snowflake_3.png")
   };
   public final fb a = this.a(new fb("Gęstość", 1800.0, 300.0, 5000.0, 100.0, ""));
   public final fa b = this.a(new fa("Rodzaj płatków", "Mieszane", "Mieszane", "Miękkie", "Śnieżynki"));
   public final fb c = this.a(new fb("Rozmiar płatków", 1.6, 0.5, 4.0, 0.1, "x"));
   public final fb d = this.a(new fb("Wiatr", 1.0, 0.0, 3.0, 0.1, "x"));
   public final fb e = this.a(new fb("Mgła", 0.6, 0.0, 1.0, 0.05, ""));
   public final ew f = this.a(new ew("Zasypywanie ziemi", true));
   public final fb g = this.a(new fb("Szybkość zasypywania", 1.0, 0.2, 5.0, 0.1, "x"));
   public final fb h = this.a(new fb("Zasięg pokrywy", 20.0, 8.0, 40.0, 1.0, " m"));
   private final Random m = new Random();
   private double[] n = new double[0];
   private double[] o;
   private double[] p;
   private double[] q;
   private double[] r;
   private double[] s;
   private double[] t;
   private double[] u;
   private float[] v;
   private float[] w;
   private float[] E;
   private float[] F;
   private boolean[] G;
   private byte[] H;
   private String I = "";
   private double J;
   private double K;
   private int L;
   private float M;
   private int N = Integer.MIN_VALUE;
   private int O;
   private int P;
   private double[] Q;
   private float[] R;
   private boolean[] S;

   public ao() {
      super("blizzard", "Blizzard", "Realistyczna śnieżyca: płatki, mgła, zasypywanie (tylko u ciebie).", ar.d, -1, false);
   }

   @Override
   protected void c() {
      this.n = new double[0];
      this.M = 0.0F;
      this.N = Integer.MIN_VALUE;
   }

   @Override
   protected void b() {
      this.n = new double[0];
      this.Q = null;
   }

   public float d() {
      return this.e.d().floatValue();
   }

   private void a(int var1) {
      if (this.n.length != var1 || !this.I.equals(this.b.d())) {
         this.I = this.b.d();
         this.n = new double[var1];
         this.o = new double[var1];
         this.p = new double[var1];
         this.q = new double[var1];
         this.r = new double[var1];
         this.s = new double[var1];
         this.t = new double[var1];
         this.u = new double[var1];
         this.v = new float[var1];
         this.w = new float[var1];
         this.E = new float[var1];
         this.H = new byte[var1];
         this.F = new float[var1];
         this.G = new boolean[var1];
         Minecraft var2 = Minecraft.getInstance();
         Vec3 var3 = var2.gameRenderer.mainCamera().position();

         for (int var4 = 0; var4 < var1; var4++) {
            this.a(var4, var3);
         }
      }
   }

   private static double b(int var0) {
      return var0 % 3 == 0 ? 9.0 : 22.0;
   }

   private static double a(double var0, double var2, double var4) {
      double var6 = (var0 - var2) % var4;
      return var2 + (var6 < 0.0 ? var6 + var4 : var6);
   }

   private void a(int var1, Vec3 var2) {
      double var3 = b(var1);
      this.n[var1] = var2.x + (this.m.nextDouble() * 2.0 - 1.0) * var3;
      this.p[var1] = var2.z + (this.m.nextDouble() * 2.0 - 1.0) * var3;
      this.o[var1] = var2.y - 10.0 + this.m.nextDouble() * 24.0;
      this.q[var1] = this.n[var1];
      this.r[var1] = this.o[var1];
      this.s[var1] = this.p[var1];
      this.u[var1] = this.m.nextDouble() * Math.PI * 2.0;
      String var6 = this.b.d();

      boolean var5 = switch (var6) {
         case "Miękkie" -> false;
         case "Śnieżynki" -> true;
         default -> this.m.nextFloat() < 0.3F;
      };
      if (var5) {
         this.H[var1] = (byte)(1 + this.m.nextInt(l.length));
         this.t[var1] = 0.035 + this.m.nextDouble() * 0.04;
         this.v[var1] = (float)(0.05 + Math.pow(this.m.nextDouble(), 2.0) * 0.07);
         this.E[var1] = (this.m.nextFloat() - 0.5F) * 0.08F;
      } else {
         this.H[var1] = 0;
         this.t[var1] = 0.05 + this.m.nextDouble() * 0.07;
         this.v[var1] = (float)(0.03 + Math.pow(this.m.nextDouble(), 3.0) * 0.06);
         this.E[var1] = 0.0F;
      }

      this.w[var1] = this.m.nextFloat() * 6.28F;
      this.F[var1] = 1.0F;
   }

   @Override
   public void a(Minecraft var1) {
      ClientLevel var2 = var1.level;
      if (var2 != null && var1.player != null) {
         this.L++;
         this.a(this.a.d().intValue());
         Vec3 var3 = var1.gameRenderer.mainCamera().position();
         this.J = this.J + (this.m.nextDouble() - 0.5) * 0.02;
         this.K = Mth.lerp(0.02, this.K, 0.5 + this.m.nextDouble() * 1.2);
         double var4 = this.d.d() * 0.06 * this.K;
         double var6 = Math.cos(this.J) * var4;
         double var8 = Math.sin(this.J) * var4;
         float var10 = a(var2);
         MutableBlockPos var11 = new MutableBlockPos();

         for (int var12 = 0; var12 < this.n.length; var12++) {
            this.q[var12] = this.n[var12];
            this.r[var12] = this.o[var12];
            this.s[var12] = this.p[var12];
            double var13 = this.L * 0.08 + this.u[var12];
            this.n[var12] = this.n[var12] + (var6 + Math.sin(var13) * 0.02);
            this.p[var12] = this.p[var12] + (var8 + Math.cos(var13 * 1.3) * 0.02);
            this.o[var12] = this.o[var12] - this.t[var12];
            this.w[var12] = this.w[var12] + this.E[var12];
            double var15 = b(var12);
            double var17 = var3.y - (var15 < 22.0 ? 6 : 10);
            double var19 = var3.y + (var15 < 22.0 ? 9 : 14);
            double var21 = a(this.n[var12], var3.x - var15, var15 * 2.0);
            this.q[var12] = this.q[var12] + (var21 - this.n[var12]);
            this.n[var12] = var21;
            var21 = a(this.p[var12], var3.z - var15, var15 * 2.0);
            this.s[var12] = this.s[var12] + (var21 - this.p[var12]);
            this.p[var12] = var21;
            var17 = Math.max(var17, (double)var2.getHeight(Types.MOTION_BLOCKING, Mth.floor(this.n[var12]), Mth.floor(this.p[var12])));
            this.G[var12] = var19 - var17 < 0.5;
            if (!this.G[var12]) {
               var21 = a(this.o[var12], var17, var19 - var17);
               this.r[var12] = this.r[var12] + (var21 - this.o[var12]);
               this.o[var12] = var21;
               if ((var12 + this.L) % 10 == 0) {
                  var11.set(this.n[var12], this.o[var12], this.p[var12]);
                  this.F[var12] = Math.max(var2.getBrightness(LightLayer.SKY, var11) * var10, (float)var2.getBrightness(LightLayer.BLOCK, var11)) / 15.0F;
               }
            }
         }

         if (this.f.b()) {
            this.M = Math.min(1.0F, this.M + 8.0E-4F * this.g.d().floatValue());
            BlockPos var23 = var1.player.blockPosition();
            boolean var24 = var23.getX() != this.N || var23.getZ() != this.O;
            if (this.L % 10 == 0 || var24 && this.L % 3 == 0) {
               this.a(var2, var23);
            }
         }
      }
   }

   @Override
   public void a(eu var1) {
      if (this.n.length != 0 && this.H != null) {
         if (this.f.b() && this.Q != null && this.M > 0.005F) {
            this.b(var1);
         }

         for (int var2 = 0; var2 <= l.length; var2++) {
            this.a(var1, var2);
         }
      }
   }

   private void a(eu var1, int var2) {
      float var3 = this.c.d().floatValue();
      Identifier var4 = var2 == 0 ? eu.c : l[var2 - 1];

      for (int var5 = 0; var5 < this.n.length; var5++) {
         if (this.H[var5] == var2 && !this.G[var5]) {
            double var6 = b(var5) * b(var5);
            double var8 = Mth.lerp((double)var1.x, this.q[var5], this.n[var5]);
            double var10 = Mth.lerp((double)var1.x, this.r[var5], this.o[var5]);
            double var12 = Mth.lerp((double)var1.x, this.s[var5], this.p[var5]);
            double var14 = var8 - var1.w.x;
            double var16 = var10 - var1.w.y;
            double var18 = var12 - var1.w.z;
            double var20 = var14 * var14 + var16 * var16 + var18 * var18;
            if (!(var20 < 0.06) && !(var20 > var6)) {
               float var22 = (float)Math.min(0.95, Math.min((1.0 - var20 / var6) * 1.6, (var20 - 0.2) * 0.6));
               if (!(var22 < 0.02F)) {
                  var1.a(var4, new Vec3(var8, var10, var12), this.v[var5] * var3, this.w[var5] + this.E[var5] * var1.x, eu.a(a(this.F[var5]), var22), 15728880);
               }
            }
         }
      }
   }

   private void a(ClientLevel var1, BlockPos var2) {
      int var3 = this.h.d().intValue();
      int var4 = var3 * 2 + 1;
      if (this.Q == null || this.P != var3) {
         this.Q = new double[var4 * var4];
         this.R = new float[var4 * var4];
         this.S = new boolean[var4 * var4];
         this.P = var3;
      }

      this.N = var2.getX();
      this.O = var2.getZ();
      float var5 = a(var1);
      MutableBlockPos var6 = new MutableBlockPos();

      for (int var7 = 0; var7 < var4; var7++) {
         for (int var8 = 0; var8 < var4; var8++) {
            int var9 = this.N - var3 + var7;
            int var10 = this.O - var3 + var8;
            int var11 = var7 * var4 + var8;
            int var12 = var1.getHeight(Types.MOTION_BLOCKING, var9, var10);
            var6.set(var9, var12 - 1, var10);
            BlockState var13 = var1.getBlockState(var6);
            if (!var13.isAir() && var13.getFluidState().isEmpty() && Math.abs(var12 - var2.getY()) <= 24) {
               VoxelShape var14 = var13.getCollisionShape(var1, var6);
               if (!Block.isShapeFullBlock(var14)) {
                  this.S[var11] = false;
               } else {
                  double var15 = var14.isEmpty() ? var12 - 1 + 0.02 : var12 - 1 + var14.max(Axis.Y);
                  this.Q[var11] = var15;
                  var6.set(var9, var12, var10);
                  int var17 = var1.getBrightness(LightLayer.SKY, var6);
                  int var18 = var1.getBrightness(LightLayer.BLOCK, var6);
                  this.R[var11] = Math.max(var17 * var5, (float)var18) / 15.0F;
                  this.S[var11] = true;
               }
            } else {
               this.S[var11] = false;
            }
         }
      }
   }

   private double e() {
      return 0.04 + this.M * 0.12;
   }

   private void b(eu var1) {
      int var2 = this.P;
      int var3 = var2 * 2 + 1;
      double var4 = this.e();
      float var6 = Math.min(1.0F, this.M * 1.6F);

      for (int var7 = 0; var7 < var3; var7++) {
         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = var7 * var3 + var8;
            if (this.S[var9]) {
               double var10 = this.N - var2 + var7;
               double var12 = this.O - var2 + var8;
               double var14 = Math.sqrt((var7 - var2) * (var7 - var2) + (var8 - var2) * (var8 - var2)) / var2;
               if (!(var14 > 1.0)) {
                  float var16 = (float)Math.min(1.0, (1.0 - var14) * 4.0);
                  float var17 = var6 * var16;
                  if (!(var17 < 0.02F)) {
                     int var18 = a(this.R[var9], 1.0F, var17);
                     double var19 = this.Q[var9] + var4;
                     float var21 = Math.floorMod((int)var10, 2) * 0.5F;
                     float var22 = Math.floorMod((int)var12, 2) * 0.5F;
                     var1.a(
                        k,
                        new Vec3(var10, var19, var12),
                        new Vec3(var10, var19, var12 + 1.0),
                        new Vec3(var10 + 1.0, var19, var12 + 1.0),
                        new Vec3(var10 + 1.0, var19, var12),
                        var21,
                        var22,
                        var21 + 0.5F,
                        var22 + 0.5F,
                        var18,
                        15728880
                     );
                     int var23 = a(this.R[var9], 0.8F, var17);
                     this.a(var1, var7 + 1, var8, var3, var19, var10 + 1.0, var12, var10 + 1.0, var12 + 1.0, var23);
                     this.a(var1, var7 - 1, var8, var3, var19, var10, var12, var10, var12 + 1.0, var23);
                     this.a(var1, var7, var8 + 1, var3, var19, var10, var12 + 1.0, var10 + 1.0, var12 + 1.0, var23);
                     this.a(var1, var7, var8 - 1, var3, var19, var10, var12, var10 + 1.0, var12, var23);
                  }
               }
            }
         }
      }
   }

   private void a(eu var1, int var2, int var3, int var4, double var5, double var7, double var9, double var11, double var13, int var15) {
      double var16 = this.e();
      double var18 = var5 - var16;
      if (var2 >= 0 && var3 >= 0 && var2 < var4 && var3 < var4) {
         int var20 = var2 * var4 + var3;
         if (this.S[var20] && this.Q[var20] + var16 >= var5 - 0.001) {
            return;
         }
      }

      Vec3 var25 = new Vec3(var7, var5, var9);
      Vec3 var21 = new Vec3(var7, var18, var9);
      Vec3 var22 = new Vec3(var11, var18, var13);
      Vec3 var23 = new Vec3(var11, var5, var13);
      float var24 = (float)(var16 * 0.5);
      var1.a(k, var25, var21, var22, var23, 0.0F, 0.0F, 0.5F, var24, var15, 15728880);
      var1.a(k, var23, var22, var21, var25, 0.0F, 0.0F, 0.5F, var24, var15, 15728880);
   }

   private static float a(ClientLevel var0) {
      return 1.0F - var0.getSkyDarken() / 11.0F * 0.85F;
   }

   private static int a(float var0) {
      float var1 = Mth.clamp((var0 - 0.12F) / 0.7F, 0.0F, 1.0F);
      return eu.a(9741769, 16580095, var1 * var1 * (3.0F - 2.0F * var1));
   }

   private static int a(float var0, float var1, float var2) {
      return eu.a(eu.a(2371658, a(var0), var1), var2);
   }
}
