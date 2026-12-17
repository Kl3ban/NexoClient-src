package nx;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class ds extends cn {
   public final fa a = this.a(new fa("Styl", "Wstęga", "Wstęga", "Linia", "Iskierki", "Kometa", "Helisa", "Gwiezdny pył"));
   public final fa b = this.a(new fa("Kolory", "Gradient", "Gradient", "Tęcza", "Stały"));
   public final ey c = this.a(new ey("Kolor 1", 2606490));
   public final ey d = this.a(new ey("Kolor 2", 8019199));
   public final fb e = this.a(new fb("Długość", 20.0, 5.0, 60.0, 1.0, " t"));
   public final fb f = this.a(new fb("Wysokość", 0.6, 0.1, 1.8, 0.05, " m"));
   public final ew g = this.a(new ew("Świecąca", true));
   public final ew h = this.a(new ew("Inni gracze", false));
   private final Map<Integer, Deque<ds.a>> i = new HashMap<>();
   private long j;

   public ds() {
      super("trails", "Trails", "Smuga ciągnąca się za graczem.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.i.clear();
   }

   private boolean a(Minecraft var1, AbstractClientPlayer var2) {
      return var2 == var1.player || this.h.b() && !var2.isInvisible();
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         this.j++;
         ArrayList var2 = new ArrayList();

         for (AbstractClientPlayer var4 : var1.level.players()) {
            if (this.a(var1, var4)) {
               var2.add(var4.getId());
               Deque var5 = this.i.computeIfAbsent(var4.getId(), var0 -> new ArrayDeque<>());
               Vec3 var6 = var4.position();
               boolean var7 = var5.isEmpty() || ((ds.a)var5.peekLast()).a().distanceToSqr(var6) > 4.0E-4;
               if (var7) {
                  var5.addLast(new ds.a(var6, this.j));
               }

               while (!var5.isEmpty() && this.j - ((ds.a)var5.peekFirst()).b() > this.e.d()) {
                  var5.removeFirst();
               }

               if (var7 && var5.size() > 1) {
                  this.a(var4, var6);
               }
            }
         }

         this.i.keySet().retainAll(var2);
      } else {
         this.i.clear();
      }
   }

   private void a(AbstractClientPlayer var1, Vec3 var2) {
      double var3 = this.f.d();
      String var5 = this.a.d();
      switch (var5) {
         case "Iskierki":
            for (int var10 = 0; var10 < 2; var10++) {
               int var8 = this.a(eg.a.nextDouble());
               eg.a(var2.add(eg.a(0.15), var3 * (0.3 + eg.a.nextDouble() * 0.7), eg.a(0.15)), new Vec3(eg.a(0.006), 0.01, eg.a(0.006)), 16 + eg.a.nextInt(12))
                  .a(0.11F, 0.015F)
                  .a(16777215, var8)
                  .i(0.5F)
                  .b(0.95)
                  .h(0.6F);
            }

            if (eg.a.nextInt(3) == 0) {
               eg.a(var2.add(0.0, var3 * (0.3 + eg.a.nextDouble() * 0.6), 0.0), 1, 0.15, this.a(eg.a.nextDouble()), false, 0.12F, 0);
            }
            break;
         case "Kometa":
            if (eg.a.nextBoolean()) {
               int var9 = this.a(1.0);
               eg.a(var2.add(eg.a(0.1), var3 * 0.5 + eg.a(0.1), eg.a(0.1)), new Vec3(eg.a(0.01), eg.a(0.01), eg.a(0.01)), 12 + eg.a.nextInt(8))
                  .a(0.05F, 0.01F)
                  .a(16777215, var9)
                  .b(0.9)
                  .h(0.5F);
            }
            break;
         case "Gwiezdny pył":
            int var7 = this.a(eg.a.nextDouble());
            eg.a(var2.add(eg.a(0.2), var3 * eg.a.nextDouble(), eg.a(0.2)), new Vec3(eg.a(0.004), 0.004, eg.a(0.004)), 18 + eg.a.nextInt(16))
               .a(eg.a.nextInt(3) == 0 ? eu.d : eu.e)
               .c(0.06F + eg.a.nextFloat() * 0.07F)
               .a()
               .a(16777215, var7)
               .b()
               .e((eg.a.nextFloat() - 0.5F) * 0.1F)
               .i(0.4F)
               .b(0.94);
      }
   }

   @Override
   public void a(eu var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level != null) {
         for (Entry var4 : this.i.entrySet()) {
            Entity var5 = var2.level.getEntity((Integer)var4.getKey());
            if (var5 != null && ((Deque)var4.getValue()).size() >= 1) {
               ArrayList var6 = new ArrayList();
               ArrayList var7 = new ArrayList();
               double var8 = this.e.d();

               for (ds.a var11 : (Deque)var4.getValue()) {
                  var6.add(var11.a());
                  var7.add((float)Math.min(1.0, ((float)(this.j - var11.b()) + var1.x) / var8));
               }

               var6.add(var5.getPosition(var1.x));
               var7.add(0.0F);
               if (var6.size() >= 2) {
                  ArrayList var12 = new ArrayList();
                  List var13 = a(var6, var7, var12, 4);
                  this.a(var1, var13, var12);
               }
            }
         }
      }
   }

   private void a(eu var1, List<Vec3> var2, List<Float> var3) {
      double var4 = this.f.d();
      int var6 = var2.size();
      float[] var7 = new float[var6];
      int[] var8 = new int[var6];

      for (int var9 = 0; var9 < var6; var9++) {
         float var10 = 1.0F - (Float)var3.get(var9);
         var7[var9] = var10 * var10 * (3.0F - 2.0F * var10);
         var8[var9] = this.a((double)var9 / (var6 - 1));
      }

      String var14 = this.a.d();
      switch (var14) {
         case "Linia":
            this.a(var1, var2, var7, var8, var4 * 0.5, 0.11F);
            break;
         case "Iskierki":
            for (byte var11 = 0; var11 < var6; var11 += 3) {
               double var12 = Math.sin(var11 * 0.5 + System.nanoTime() / 3.0E8) * 0.08;
               var1.a(((Vec3)var2.get(var11)).add(0.0, var4 * 0.5 + var12, 0.0), 0.08F + 0.16F * var7[var11], eu.a(var8[var11], var7[var11] * 0.9F));
               var1.c(((Vec3)var2.get(var11)).add(0.0, var4 * 0.5 + var12, 0.0), 0.025F + 0.03F * var7[var11], eu.a(16777215, var7[var11] * 0.8F));
            }
            break;
         case "Kometa":
            this.b(var1, var2, var7, var8, var4 * 0.5);
            break;
         case "Helisa":
            this.a(var1, var2, var7, var4 * 0.5);
            break;
         case "Gwiezdny pył":
            this.a(var1, var2, var7, var8, var4 * 0.5, 0.035F);
            break;
         default:
            this.a(var1, var2, var7, var8, var4);
      }
   }

   private void a(eu var1, List<Vec3> var2, float[] var3, int[] var4, double var5) {
      int var7 = var2.size();

      for (int var8 = 0; var8 < var7 - 1; var8++) {
         Vec3 var9 = (Vec3)var2.get(var8);
         Vec3 var10 = (Vec3)var2.get(var8 + 1);
         Vec3 var11 = var9.add(0.0, 0.05, 0.0);
         Vec3 var12 = var10.add(0.0, 0.05, 0.0);
         Vec3 var13 = var9.add(0.0, 0.05 + var5, 0.0);
         Vec3 var14 = var10.add(0.0, 0.05 + var5, 0.0);
         int var15 = eu.a(var4[var8], var3[var8] * 0.8F);
         int var16 = eu.a(var4[var8 + 1], var3[var8 + 1] * 0.8F);
         int var17 = eu.a(var4[var8], 0.0F);
         int var18 = eu.a(var4[var8 + 1], 0.0F);
         if (this.g.b()) {
            var1.d(var11, var15, var12, var16, var14, var18, var13, var17);
         } else {
            var1.e(var11, var15, var12, var16, var14, var18, var13, var17);
         }
      }

      ArrayList var19 = new ArrayList(var7);
      ArrayList var20 = new ArrayList(var7);
      float[] var21 = new float[var7];
      float[] var22 = new float[var7];
      int[] var23 = new int[var7];
      int[] var24 = new int[var7];

      for (int var25 = 0; var25 < var7; var25++) {
         var19.add(((Vec3)var2.get(var25)).add(0.0, 0.05, 0.0));
         var20.add(((Vec3)var2.get(var25)).add(0.0, 0.05 + var5, 0.0));
         var21[var25] = 0.07F * (0.4F + 0.6F * var3[var25]);
         var22[var25] = 0.035F;
         var23[var25] = eu.a(eu.a(var4[var25], 16777215, 0.35), var3[var25]);
         var24[var25] = eu.a(var4[var25], var3[var25] * 0.25F);
      }

      var1.a(var19, var21, var23);
      var1.a(var20, var22, var24);
   }

   private void a(eu var1, List<Vec3> var2, float[] var3, int[] var4, double var5, float var7) {
      int var8 = var2.size();
      ArrayList var9 = new ArrayList(var8);
      float[] var10 = new float[var8];
      float[] var11 = new float[var8];
      int[] var12 = new int[var8];
      int[] var13 = new int[var8];

      for (int var14 = 0; var14 < var8; var14++) {
         var9.add(((Vec3)var2.get(var14)).add(0.0, var5, 0.0));
         float var15 = 0.25F + 0.75F * var3[var14];
         var10[var14] = var7 * var15;
         var11[var14] = var7 * 3.2F * var15;
         var12[var14] = eu.a(eu.a(var4[var14], 16777215, 0.4), var3[var14]);
         var13[var14] = eu.a(var4[var14], var3[var14] * 0.35F);
      }

      var1.a(var9, var11, var13);
      var1.a(var9, var10, var12);
   }

   private void b(eu var1, List<Vec3> var2, float[] var3, int[] var4, double var5) {
      int var7 = var2.size();
      ArrayList var8 = new ArrayList(var7);
      float[] var9 = new float[var7];
      float[] var10 = new float[var7];
      int[] var11 = new int[var7];
      int[] var12 = new int[var7];

      for (int var13 = 0; var13 < var7; var13++) {
         var8.add(((Vec3)var2.get(var13)).add(0.0, var5, 0.0));
         float var14 = (float)var13 / (var7 - 1);
         float var15 = (float)Math.pow(var14, 0.7) * var3[var13];
         var9[var13] = 0.55F * var15;
         var10[var13] = 0.2F * var15;
         var11[var13] = eu.a(var4[var13], 0.45F * var3[var13]);
         var12[var13] = eu.a(eu.a(var4[var13], 16777215, 0.7), 0.9F * var3[var13]);
      }

      var1.a(var8, var9, var11);
      var1.a(var8, var10, var12);
      Vec3 var16 = (Vec3)var8.get(var7 - 1);
      int var17 = var4[var7 - 1];
      var1.a(var16, 0.7F, eu.a(var17, 0.45F));
      var1.a(var16, 0.25F, eu.a(eu.a(var17, 16777215, 0.8), 0.9F));
   }

   private void a(eu var1, List<Vec3> var2, float[] var3, double var4) {
      int var6 = var2.size();
      double var7 = System.nanoTime() / 1.0E9;
      double[] var9 = new double[var6];

      for (int var10 = 1; var10 < var6; var10++) {
         var9[var10] = var9[var10 - 1] + ((Vec3)var2.get(var10)).distanceTo((Vec3)var2.get(var10 - 1));
      }

      for (int var23 = 0; var23 < 2; var23++) {
         ArrayList var11 = new ArrayList(var6);
         float[] var12 = new float[var6];
         float[] var13 = new float[var6];
         int[] var14 = new int[var6];
         int[] var15 = new int[var6];
         int var16 = this.b.a("Tęcza") ? eu.a(var23 * 0.5) : var23 == 0 ? this.c.d() : this.d.d();

         for (int var17 = 0; var17 < var6; var17++) {
            Vec3 var18 = ((Vec3)var2.get(var17)).add(0.0, var4, 0.0);
            Vec3 var19 = ((Vec3)var2.get(Math.min(var6 - 1, var17 + 1))).subtract((Vec3)var2.get(Math.max(0, var17 - 1)));
            if (var19.lengthSqr() < 1.0E-9) {
               var19 = new Vec3(1.0, 0.0, 0.0);
            }

            Vec3[] var20 = eu.a(var19, 0.28 * (0.4 + 0.6 * var3[var17]), 0.0);
            double var21 = (var9[var6 - 1] - var9[var17]) * 5.5 + var7 * 4.0 + var23 * Math.PI;
            var11.add(var18.add(var20[0].scale(Math.cos(var21))).add(var20[1].scale(Math.sin(var21))));
            var12[var17] = 0.05F * (0.3F + 0.7F * var3[var17]);
            var13[var17] = var12[var17] * 3.5F;
            var14[var17] = eu.a(eu.a(var16, 16777215, 0.35), var3[var17]);
            var15[var17] = eu.a(var16, var3[var17] * 0.3F);
         }

         var1.a(var11, var13, var15);
         var1.a(var11, var12, var14);
      }
   }

   private static List<Vec3> a(List<Vec3> var0, List<Float> var1, List<Float> var2, int var3) {
      int var4 = var0.size();
      ArrayList var5 = new ArrayList(var4 * var3);

      for (int var6 = 0; var6 < var4 - 1; var6++) {
         Vec3 var7 = (Vec3)var0.get(Math.max(0, var6 - 1));
         Vec3 var8 = (Vec3)var0.get(var6);
         Vec3 var9 = (Vec3)var0.get(var6 + 1);
         Vec3 var10 = (Vec3)var0.get(Math.min(var4 - 1, var6 + 2));

         for (int var11 = 0; var11 < var3; var11++) {
            double var12 = (double)var11 / var3;
            double var14 = var12 * var12;
            double var16 = var14 * var12;
            var5.add(
               new Vec3(
                  a(var7.x, var8.x, var9.x, var10.x, var12, var14, var16),
                  a(var7.y, var8.y, var9.y, var10.y, var12, var14, var16),
                  a(var7.z, var8.z, var9.z, var10.z, var12, var14, var16)
               )
            );
            var2.add((Float)var1.get(var6) + ((Float)var1.get(var6 + 1) - (Float)var1.get(var6)) * (float)var12);
         }
      }

      var5.add((Vec3)var0.get(var4 - 1));
      var2.add((Float)var1.get(var4 - 1));
      return var5;
   }

   private static double a(double var0, double var2, double var4, double var6, double var8, double var10, double var12) {
      return 0.5
         * (2.0 * var2 + (-var0 + var4) * var8 + (2.0 * var0 - 5.0 * var2 + 4.0 * var4 - var6) * var10 + (-var0 + 3.0 * var2 - 3.0 * var4 + var6) * var12);
   }

   private int a(double var1) {
      String var3 = this.b.d();

      return switch (var3) {
         case "Tęcza" -> eu.a(var1 * 0.6);
         case "Stały" -> this.c.d();
         default -> {
            double var5 = (Math.sin((var1 * 2.0 + System.nanoTime() / 1.0E9 * 0.6) * Math.PI) + 1.0) / 2.0;
            yield a(this.c.d(), this.d.d(), var5);
         }
      };
   }

   static int a(int var0, int var1, double var2) {
      return eu.a(var0, var1, var2);
   }

   record a(Vec3 a, long b) {
   }
}
