package nx;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class eg {
   public static final Random a = new Random();
   public static final Vec3 b = new Vec3(0.0, 1.0, 0.0);
   private static final int c = 2600;
   private static final List<eg.e> d = new ArrayList<>();
   private static final List<eg.e> e = new ArrayList<>();
   private static final List<eg.e> f = new ArrayList<>();
   private static final List<eg.a> g = new ArrayList<>();
   private static final List<eg.b> h = new ArrayList<>();
   private static boolean i;

   private eg() {
   }

   public static eg.e a(eg.d var0, Vec3 var1, Vec3 var2, int var3) {
      eg.e var4 = new eg.e(var0, var1, var2, var3);
      switch (var0) {
         case a:
            var4.b = eu.a;
            var4.b(0.12F);
            var4.u = 0.92;
            var4.x = 0.5F;
            break;
         case b:
            var4.b = eu.i;
            var4.b(0.06F);
            var4.u = 0.88;
            var4.t = 0.035;
            var4.z = 0.7F;
            var4.x = 0.45F;
            var4.c();
            break;
         case c:
            var4.b = eu.n;
            var4.a(0.2F, 0.55F);
            var4.u = 0.86;
            var4.t = -0.004;
            var4.w = 0.12F;
            var4.x = 0.65F;
            var4.k = 0.4F;
            var4.b();
            var4.q = (a.nextFloat() - 0.5F) * 0.06F;
            var4.f();
            break;
         case d:
            var4.b = eu.p;
            var4.b(0.1F);
            var4.u = 0.92;
            var4.x = 0.35F;
            break;
         case e:
            var4.b = eu.g;
            var4.a(0.1F, 1.0F);
            var4.u = 1.0;
            var4.x = 0.7F;
            break;
         case f:
            var4.b = eu.r;
            var4.b(0.3F);
            var4.u = 1.0;
            var4.x = 0.3F;
            var4.b();
            var4.f();
      }

      var4.a(16777215);
      if (i) {
         e.add(var4);
      } else {
         if (d.size() >= 2600) {
            d.subList(0, d.size() - 2600 + 1).clear();
         }

         d.add(var4);
      }

      return var4;
   }

   public static eg.e a(Vec3 var0, Vec3 var1, int var2) {
      return a(eg.d.a, var0, var1, var2);
   }

   public static eg.e b(Vec3 var0, Vec3 var1, int var2) {
      return a(eg.d.b, var0, var1, var2);
   }

   public static eg.e c(Vec3 var0, Vec3 var1, int var2) {
      return a(eg.d.c, var0, var1, var2);
   }

   public static eg.e a(Identifier var0, Vec3 var1, Vec3 var2, int var3) {
      return a(eg.d.d, var1, var2, var3).a(var0);
   }

   public static eg.e b(Identifier var0, Vec3 var1, Vec3 var2, int var3) {
      return a(eg.d.e, var1, Vec3.ZERO, var3).a(var0).a(var2);
   }

   public static eg.e c(Identifier var0, Vec3 var1, Vec3 var2, int var3) {
      return a(eg.d.f, var1, Vec3.ZERO, var3).a(var0).a(var2);
   }

   public static eg.a a(Vec3 var0, Vec3 var1, int var2, int var3) {
      if (g.size() > 80) {
         g.remove(0);
      }

      eg.a var4 = new eg.a(var0, var1, var2 & 16777215, var3);
      g.add(var4);
      return var4;
   }

   public static void a(int var0, int var1, eg.c var2) {
      if (h.size() > 40) {
         h.remove(0);
      }

      h.add(new eg.b(var2, var0, var1));
   }

   public static void a(Vec3 var0, float var1, int var2, int var3) {
      a(var0, Vec3.ZERO, 6).a(var1 * 0.8F, var1 * 1.3F).a(eu.a(var2, 16777215, 0.45), var2).a(0.8F).b(0.0F, 0.9F).c(var3);
      a(var0, Vec3.ZERO, 5).a(eu.d).a(var1 * 1.1F, var1 * 1.6F).a(16777215, var2).b().b(0.0F, 0.85F).c(var3);
      a(var0, Vec3.ZERO, 4).a(var1 * 0.4F, var1 * 0.2F).a(16777215).b(0.0F, 0.8F).c(var3);
   }

   public static eg.e a(Vec3 var0, Vec3 var1, float var2, int var3, int var4, int var5) {
      eg.e var6 = var1 == null ? a(var0, Vec3.ZERO, var4).a(eu.g).b(1.0) : b(eu.g, var0, var1, var4);
      return var6.a(var2 * 0.12F, var2).a(eu.a(var3, 16777215, 0.5), var3).a(0.9F).b(0.0F, 0.8F).c(var5);
   }

   public static eg.e b(Vec3 var0, Vec3 var1, float var2, int var3, int var4, int var5) {
      eg.e var6 = var1 == null ? a(var0, Vec3.ZERO, var4).a(eu.f).b(1.0) : b(eu.f, var0, var1, var4);
      return var6.a(var2 * 0.2F, var2).a(16777215, var3).a(0.9F).b(0.0F, 0.75F).c(var5);
   }

   public static void a(Vec3 var0, Vec3 var1, int var2, double var3, int var5, boolean var6, float var7, int var8) {
      for (int var9 = 0; var9 < var2; var9++) {
         int var10 = var6 ? eu.a(a.nextDouble()) : a(var5);
         Vec3 var11 = a().add(var1).normalize();
         b(var0, var11.scale(var3 * (0.35 + a.nextDouble() * 0.85)), 9 + a.nextInt(12))
            .b(var7 * (0.6F + a.nextFloat() * 0.8F))
            .a(eu.a(var10, 16777215, 0.8), var10, eu.b(var10, 0.55F))
            .c(var8);
      }
   }

   public static void a(Vec3 var0, int var1, double var2, int var4, boolean var5, int var6) {
      for (int var7 = 0; var7 < var1; var7++) {
         int var8 = var5 ? eu.a(a.nextDouble()) : a(var4);
         Vec3 var9 = var0.add(a(var2), a(var2), a(var2));
         a(var9, new Vec3(a(0.03), 0.01 + a.nextDouble() * 0.04, a(0.03)), 22 + a.nextInt(24))
            .b(0.025F + a.nextFloat() * 0.035F)
            .a(eu.a(var8, 16777215, 0.6), var8, eu.b(var8, 0.6F))
            .a(-0.0015)
            .b(0.95)
            .c(0.004)
            .i(0.55F)
            .h(0.6F)
            .b(0.1F, 0.5F)
            .c(var6);
      }
   }

   public static void a(Vec3 var0, int var1, double var2, int var4, float var5, float var6, int var7) {
      for (int var8 = 0; var8 < var1; var8++) {
         Vec3 var9 = var0.add(a(var2), a(var2 * 0.6), a(var2));
         c(var9, new Vec3(a(0.025), 0.01 + a.nextDouble() * 0.025, a(0.025)), 24 + a.nextInt(20))
            .a(var5 * 0.5F, var5 * (1.1F + a.nextFloat() * 0.6F))
            .a(var4)
            .a(var6)
            .c(0.002)
            .c(var7);
      }
   }

   public static void a(Vec3 var0, int var1, double var2, int var4, boolean var5, float var6, int var7) {
      for (int var8 = 0; var8 < var1; var8++) {
         int var9 = var5 ? eu.a(a.nextDouble()) : a(var4);
         Vec3 var10 = var0.add(a(var2), a(var2), a(var2));
         a(var10, new Vec3(a(0.012), 0.008 + a.nextDouble() * 0.02, a(0.012)), 16 + a.nextInt(20))
            .a(eu.e)
            .c(var6 * (0.6F + a.nextFloat() * 0.8F))
            .a()
            .a(16777215, var9)
            .e((a.nextFloat() - 0.5F) * 0.12F)
            .b()
            .i(0.35F)
            .b(0.94)
            .c(var7);
      }
   }

   public static Vec3 a(Vec3 var0, int var1) {
      ClientLevel var2 = Minecraft.getInstance().level;
      if (var2 == null) {
         return var0;
      } else {
         for (int var3 = 0; var3 <= var1; var3++) {
            BlockPos var4 = BlockPos.containing(var0.x, var0.y - var3 - 0.001, var0.z);
            VoxelShape var5 = var2.getBlockState(var4).getCollisionShape(var2, var4);
            if (!var5.isEmpty()) {
               return new Vec3(var0.x, var4.getY() + var5.max(Axis.Y), var0.z);
            }
         }

         return var0;
      }
   }

   public static Vec3 a() {
      return new Vec3(a.nextGaussian(), a.nextGaussian() * 0.8 + 0.35, a.nextGaussian()).normalize();
   }

   public static Vec3 b() {
      return new Vec3(a.nextGaussian(), a.nextGaussian(), a.nextGaussian()).normalize();
   }

   public static double a(double var0) {
      return a.nextGaussian() * var0;
   }

   public static float a(float var0, float var1) {
      return var0 + a.nextFloat() * (var1 - var0);
   }

   public static int a(int var0) {
      int var1 = Math.min(255, Math.max(0, (var0 >> 16 & 0xFF) + a.nextInt(50) - 15));
      int var2 = Math.min(255, Math.max(0, (var0 >> 8 & 0xFF) + a.nextInt(50) - 15));
      int var3 = Math.min(255, Math.max(0, (var0 & 0xFF) + a.nextInt(50) - 15));
      return var1 << 16 | var2 << 8 | var3;
   }

   public static void a(Minecraft var0) {
      ClientLevel var1 = var0.level;
      if (var1 == null) {
         c();
      } else {
         eu.a();
         i = true;
         Iterator var2 = d.iterator();

         while (var2.hasNext()) {
            eg.e var3 = (eg.e)var2.next();
            var3.c = var3.d;
            if (++var3.f > 0) {
               if (var3.f > var3.g) {
                  if (var3.R != null) {
                     var3.R.accept(var3);
                  }

                  var2.remove();
               } else {
                  var3.p = var3.p + var3.q;
                  if (var3.Q != null) {
                     var3.Q.accept(var3);
                  }

                  if (var3.H && var3.f % 6 == 1) {
                     var3.I = eu.a(var3.d);
                  }

                  if (!var3.G) {
                     Vec3 var4 = var3.e;
                     if (var3.J != null) {
                        var4 = var4.add(var3.J.subtract(var3.d).scale(var3.K));
                     }

                     if (var3.M != null) {
                        var4 = var4.add(var3.M.cross(var3.d.subtract(var3.L)).scale(var3.N));
                     }

                     if (var3.v > 0.0) {
                        var4 = var4.add(a(var3.v), a(var3.v), a(var3.v));
                     }

                     var4 = var4.scale(var3.u).add(0.0, -var3.t, 0.0);
                     var3.e = var4;
                     Vec3 var5 = var3.d.add(var4);
                     if (!var3.D || !(var4.lengthSqr() > 1.0E-8) || !a(var1, var3, var5)) {
                        var3.d = var5;
                     }
                  }
               }
            }
         }

         i = false;
         d.addAll(e);
         e.clear();
         if (d.size() > 2600) {
            d.subList(0, d.size() - 2600).clear();
         }

         g.removeIf(var0x -> {
            if (!var0x.j) {
               var0x.f = a.nextLong();
            }

            return ++var0x.e > var0x.d;
         });
         h.removeIf(var0x -> ++var0x.c > var0x.b);
      }
   }

   private static boolean a(ClientLevel var0, eg.e var1, Vec3 var2) {
      BlockPos var3 = BlockPos.containing(var2);
      VoxelShape var4 = var0.getBlockState(var3).getCollisionShape(var0, var3);
      if (var4.isEmpty()) {
         return false;
      } else {
         Direction var5;
         if (a(var0, var1.d.x, var2.y, var1.d.z)) {
            var5 = var1.e.y < 0.0 ? Direction.UP : Direction.DOWN;
         } else if (a(var0, var2.x, var1.d.y, var1.d.z)) {
            var5 = a(var1);
         } else if (a(var0, var1.d.x, var1.d.y, var2.z)) {
            var5 = b(var1);
         } else if (var1.e.y < 0.0) {
            var5 = Direction.UP;
         } else {
            var5 = Math.abs(var1.e.x) > Math.abs(var1.e.z) ? a(var1) : b(var1);
         }

         if (var1.O) {
            Vec3 var9 = new Vec3(var5.getStepX(), var5.getStepY(), var5.getStepZ());
            Vec3 var7 = a(var3, var4, var5, var2).add(var9.scale(0.012 + a.nextDouble() * 0.006));
            float var8 = (0.1F + a.nextFloat() * 0.16F) * (float)Math.min(1.6, 0.6 + var1.e.length() * 3.0);
            c(eu.r, var7, var9, 90 + a.nextInt(60)).a(var8 * 0.4F, var8).a(var1.P).a(0.92F).b(0.0F, 0.35F);
            var1.f = var1.g + 1;
            var1.k = 0.0F;
            var1.R = null;
            return true;
         } else if (var1.F) {
            var1.G = true;
            var1.e = Vec3.ZERO;
            var1.q = 0.0F;
            return true;
         } else {
            Vec3 var6 = var1.e;

            var1.e = switch (var5) {
               case UP, DOWN -> new Vec3(var6.x * 0.6, -var6.y * 0.35, var6.z * 0.6);
               case EAST, WEST -> new Vec3(-var6.x * 0.4, var6.y, var6.z * 0.8);
               default -> new Vec3(var6.x * 0.8, var6.y, -var6.z * 0.4);
            };
            return true;
         }
      }
   }

   private static Direction a(eg.e var0) {
      return var0.e.x < 0.0 ? Direction.EAST : Direction.WEST;
   }

   private static Direction b(eg.e var0) {
      return var0.e.z < 0.0 ? Direction.SOUTH : Direction.NORTH;
   }

   private static boolean a(ClientLevel var0, double var1, double var3, double var5) {
      BlockPos var7 = BlockPos.containing(var1, var3, var5);
      return !var0.getBlockState(var7).getCollisionShape(var0, var7).isEmpty();
   }

   private static Vec3 a(BlockPos var0, VoxelShape var1, Direction var2, Vec3 var3) {
      return switch (var2) {
         case UP -> new Vec3(var3.x, var0.getY() + var1.max(Axis.Y), var3.z);
         case DOWN -> new Vec3(var3.x, var0.getY() + var1.min(Axis.Y), var3.z);
         case EAST -> new Vec3(var0.getX() + var1.max(Axis.X), var3.y, var3.z);
         case WEST -> new Vec3(var0.getX() + var1.min(Axis.X), var3.y, var3.z);
         case SOUTH -> new Vec3(var3.x, var3.y, var0.getZ() + var1.max(Axis.Z));
         default -> new Vec3(var3.x, var3.y, var0.getZ() + var1.min(Axis.Z));
      };
   }

   public static void a(eu var0) {
      float var1 = var0.x;
      f.clear();

      for (eg.e var3 : d) {
         if (var3.f > 0 && (var3.a == eg.d.c || var3.a == eg.d.d || var3.a == eg.d.f)) {
            var3.S = var3.d.distanceToSqr(var0.w);
            f.add(var3);
         }
      }

      f.sort((var0x, var1x) -> Double.compare(var1x.S, var0x.S));

      for (eg.e var9 : f) {
         b(var0, var9, var1);
      }

      for (eg.e var10 : d) {
         if (var10.f > 0) {
            switch (var10.a) {
               case a:
               case b:
               case e:
                  a(var0, var10, var1);
               case c:
               case d:
            }
         }
      }

      for (eg.a var11 : g) {
         if (var11.e >= 0) {
            a(var0, var11);
         }
      }

      for (eg.b var12 : h) {
         if (var12.c >= 0) {
            float var4 = Math.min(1.0F, (var12.c + var1) / var12.b);
            var12.a.render(var0, var4, var12.c);
         }
      }
   }

   private static float a(eg.e var0, float var1) {
      return Math.min(1.0F, Math.max(0.0F, (var0.f - 1 + var1) / var0.g));
   }

   private static float b(eg.e var0, float var1) {
      float var2 = var0.k;
      if (var0.w > 0.0F && var1 < var0.w) {
         var2 *= var1 / var0.w;
      }

      if (var0.x > 0.0F && var1 > 1.0F - var0.x) {
         float var3 = (1.0F - var1) / var0.x;
         var2 *= var3 * var3 * (3.0F - 2.0F * var3);
      }

      if (var0.A > 0.0F) {
         var2 *= 1.0F - var0.A * (0.5F + 0.5F * (float)Math.sin(var0.f * 1.9 + var0.s * 3.0F));
      }

      return Math.max(0.0F, var2);
   }

   private static float c(eg.e var0, float var1) {
      float var2;
      if (var0.n > 0.0F) {
         float var3 = Math.min(1.0F, var1 / 0.2F);
         float var4 = 1.9F;
         float var5 = var3 - 1.0F;
         var2 = var0.m * (1.0F + (var4 + 1.0F) * var5 * var5 * var5 + var4 * var5 * var5);
      } else {
         float var6 = 1.0F - (1.0F - var1) * (1.0F - var1);
         var2 = var0.l + (var0.m - var0.l) * var6;
      }

      if (var0.o && var0.x > 0.0F && var1 > 1.0F - var0.x) {
         var2 *= (1.0F - var1) / var0.x;
      }

      return Math.max(0.0F, var2);
   }

   private static float d(eg.e var0, float var1) {
      float var2 = var0.p + var0.q * var1;
      if (var0.r != 0.0F) {
         var2 += (float)Math.sin((var0.f + var1) * 0.22 + var0.s) * var0.r;
      }

      return var2;
   }

   private static void a(eu var0, eg.e var1, float var2) {
      float var3 = a(var1, var2);
      float var4 = b(var1, var3);
      if (!(var4 <= 0.003F)) {
         float var5 = c(var1, var3);
         int var6 = var1.k(var3);
         Vec3 var7 = var1.c.lerp(var1.d, var2);
         switch (var1.a) {
            case b:
               Vec3 var9 = var1.e.scale(var1.y);
               if (var9.lengthSqr() < var5 * var5 * 0.5) {
                  var0.a(var7, var5 * 2.0F, eu.a(var6, var4));
               } else {
                  var0.a(var1.b, var7.subtract(var9), var7.add(var1.e.scale(0.35)), var5, eu.a(var6, var4));
                  var0.a(var7, var5 * 2.2F, eu.a(var6, var4 * 0.55F));
               }

               if (var1.z > 0.0F) {
                  var0.a(var7, var5 * 1.1F, eu.a(eu.a(var6, 16777215, 0.75), var4 * var1.z));
               }
               break;
            case e:
               var0.a(var1.b, var7, var1.C, var5, d(var1, var2), eu.a(var6, var4));
               break;
            default:
               float var8 = d(var1, var2);
               if (var1.B != 1.0F) {
                  var0.a(var1.b, var7, var5 * var1.B, var5, var8, eu.a(var6, var4));
               } else {
                  var0.a(var1.b, var7, var5, var8, eu.a(var6, var4));
               }

               if (var1.z > 0.0F) {
                  var0.a(var7, var5 * 0.45F, eu.a(eu.a(var6, 16777215, 0.8), var4 * var1.z));
               }
         }
      }
   }

   private static void b(eu var0, eg.e var1, float var2) {
      float var3 = a(var1, var2);
      float var4 = b(var1, var3);
      if (!(var4 <= 0.003F)) {
         float var5 = c(var1, var3);
         int var6 = var1.k(var3);
         if (var1.H) {
            var6 = eu.b(var6, var1.I);
         }

         Vec3 var7 = var1.c.lerp(var1.d, var2);
         float var8 = d(var1, var2);
         if (var1.a == eg.d.f) {
            var0.b(var1.b, var7, var1.C, var5, var8, eu.a(var6, var4));
         } else if (var1.B != 1.0F) {
            var0.b(var1.b, var7, var5 * var1.B, var5, var8, eu.a(var6, var4));
         } else {
            var0.b(var1.b, var7, var5, var8, eu.a(var6, var4));
         }
      }
   }

   private static void a(eu var0, eg.a var1) {
      Random var2 = new Random(var1.f);
      float var3 = (float)var1.e / (var1.d + 1);
      float var4 = 1.0F - var3 * var3;
      if ((var1.e & 1) == 1) {
         var4 *= 0.6F + 0.25F * (float)Math.sin(var1.f & 7L);
      }

      ArrayList var5 = new ArrayList();
      a(var5, var1.a, var1.b, var1.h, 4, var2);
      a(var0, var5, var1.g, var1.c, var4);
      int var6 = var5.size();

      for (int var7 = 0; var7 < var1.i && var6 > 4; var7++) {
         int var8 = 2 + var2.nextInt(var6 - 4);
         Vec3 var9 = (Vec3)var5.get(var8);
         Vec3 var10 = ((Vec3)var5.get(var8 + 1)).subtract((Vec3)var5.get(var8 - 1));
         double var11 = var1.a.distanceTo(var1.b) * (0.18 + var2.nextDouble() * 0.25);
         Vec3 var13 = new Vec3(var2.nextGaussian(), var2.nextGaussian(), var2.nextGaussian()).scale(0.9);
         Vec3 var14 = var9.add(var10.normalize().add(var13).normalize().scale(var11));
         ArrayList var15 = new ArrayList();
         a(var15, var9, var14, var1.h * 1.2F, 3, var2);
         a(var0, var15, var1.g * 0.55F, var1.c, var4 * 0.8F);
      }

      var0.a(var1.a, var1.g * 7.0F, eu.a(var1.c, var4 * 0.6F));
      var0.a(var1.b, var1.g * 9.0F, eu.a(var1.c, var4 * 0.7F));
      var0.a(var1.b, var1.g * 3.0F, eu.a(16777215, var4 * 0.8F));
   }

   private static void a(List<Vec3> var0, Vec3 var1, Vec3 var2, float var3, int var4, Random var5) {
      ArrayList var6 = new ArrayList();
      var6.add(var1);
      var6.add(var2);
      double var7 = var1.distanceTo(var2) * var3;

      for (int var9 = 0; var9 < var4; var9++) {
         ArrayList var10 = new ArrayList(var6.size() * 2);

         for (int var11 = 0; var11 < var6.size() - 1; var11++) {
            Vec3 var12 = (Vec3)var6.get(var11);
            Vec3 var13 = (Vec3)var6.get(var11 + 1);
            Vec3 var14 = var12.add(var13).scale(0.5);
            Vec3 var15 = var13.subtract(var12);
            Vec3 var16 = new Vec3(var5.nextGaussian(), var5.nextGaussian(), var5.nextGaussian());
            Vec3 var17 = var16.subtract(var15.scale(var16.dot(var15) / Math.max(1.0E-9, var15.lengthSqr())));
            var10.add(var12);
            var10.add(var14.add(var17.scale(var7)));
         }

         var10.add((Vec3)var6.get(var6.size() - 1));
         var6 = var10;
         var7 *= 0.5;
      }

      var0.addAll(var6);
   }

   private static void a(eu var0, List<Vec3> var1, float var2, int var3, float var4) {
      int var5 = var1.size();
      float[] var6 = new float[var5];
      float[] var7 = new float[var5];
      int[] var8 = new int[var5];
      int[] var9 = new int[var5];

      for (int var10 = 0; var10 < var5; var10++) {
         float var11 = 1.0F - 0.6F * var10 / (var5 - 1);
         var6[var10] = var2 * 5.0F * var11;
         var7[var10] = var2 * var11;
         var8[var10] = eu.a(var3, var4 * 0.45F);
         var9[var10] = eu.a(eu.a(var3, 16777215, 0.85), var4);
      }

      var0.a(var1, var6, var8);
      var0.a(var1, var7, var9);
   }

   public static void c() {
      d.clear();
      e.clear();
      g.clear();
      h.clear();
   }

   public static final class a {
      final Vec3 a;
      final Vec3 b;
      final int c;
      final int d;
      int e;
      long f = eg.a.nextLong();
      float g = 0.06F;
      float h = 0.16F;
      int i = 3;
      boolean j;

      a(Vec3 var1, Vec3 var2, int var3, int var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }

      public eg.a a(float var1) {
         this.g = var1;
         return this;
      }

      public eg.a b(float var1) {
         this.h = var1;
         return this;
      }

      public eg.a a(int var1) {
         this.i = var1;
         return this;
      }

      public eg.a a() {
         this.j = true;
         return this;
      }

      public eg.a b(int var1) {
         this.e = -var1;
         return this;
      }
   }

   static final class b {
      final eg.c a;
      final int b;
      int c;

      b(eg.c var1, int var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = -var3;
      }
   }

   public interface c {
      void render(eu var1, float var2, int var3);
   }

   public static enum d {
      a,
      b,
      c,
      d,
      e,
      f;
   }

   public static final class e {
      eg.d a;
      Identifier b;
      Vec3 c;
      Vec3 d;
      Vec3 e;
      int f;
      int g;
      int h;
      int i;
      int j;
      float k = 1.0F;
      float l;
      float m;
      float n;
      boolean o;
      float p;
      float q;
      float r;
      float s = eg.a.nextFloat() * 6.28F;
      double t;
      double u = 0.98;
      double v;
      float w;
      float x = 0.4F;
      float y = 2.0F;
      float z;
      float A;
      float B = 1.0F;
      Vec3 C = eg.b;
      boolean D;
      boolean E;
      boolean F;
      boolean G;
      boolean H;
      float I = 1.0F;
      Vec3 J;
      double K;
      Vec3 L;
      Vec3 M;
      double N;
      boolean O;
      int P;
      Consumer<eg.e> Q;
      Consumer<eg.e> R;
      double S;

      e(eg.d var1, Vec3 var2, Vec3 var3, int var4) {
         this.a = var1;
         this.d = var2;
         this.c = var2;
         this.e = var3;
         this.g = Math.max(1, var4);
      }

      public eg.e a(Identifier var1) {
         this.b = var1;
         return this;
      }

      public eg.e a(int var1) {
         this.h = this.i = this.j = var1 & 16777215;
         return this;
      }

      public eg.e a(int var1, int var2) {
         this.h = var1 & 16777215;
         this.j = var2 & 16777215;
         this.i = eu.a(this.h, this.j, 0.4);
         return this;
      }

      public eg.e a(int var1, int var2, int var3) {
         this.h = var1 & 16777215;
         this.i = var2 & 16777215;
         this.j = var3 & 16777215;
         return this;
      }

      public eg.e a(float var1) {
         this.k = var1;
         return this;
      }

      public eg.e b(float var1) {
         this.l = this.m = var1;
         return this;
      }

      public eg.e a(float var1, float var2) {
         this.l = var1;
         this.m = var2;
         return this;
      }

      public eg.e c(float var1) {
         this.n = 1.0F;
         this.l = 0.0F;
         this.m = var1;
         return this;
      }

      public eg.e a() {
         this.o = true;
         return this;
      }

      public eg.e d(float var1) {
         this.p = var1;
         return this;
      }

      public eg.e b() {
         this.p = eg.a.nextFloat() * 6.2832F;
         return this;
      }

      public eg.e e(float var1) {
         this.q = var1;
         return this;
      }

      public eg.e f(float var1) {
         this.r = var1;
         return this;
      }

      public eg.e a(double var1) {
         this.t = var1;
         return this;
      }

      public eg.e b(double var1) {
         this.u = var1;
         return this;
      }

      public eg.e c(double var1) {
         this.v = var1;
         return this;
      }

      public eg.e b(float var1, float var2) {
         this.w = var1;
         this.x = var2;
         return this;
      }

      public eg.e g(float var1) {
         this.y = var1;
         return this;
      }

      public eg.e h(float var1) {
         this.z = var1;
         return this;
      }

      public eg.e i(float var1) {
         this.A = var1;
         return this;
      }

      public eg.e j(float var1) {
         this.B = var1;
         return this;
      }

      public eg.e a(Vec3 var1) {
         this.C = var1;
         return this;
      }

      public eg.e c() {
         this.D = true;
         this.E = true;
         return this;
      }

      public eg.e b(Vec3 var1) {
         this.e = var1;
         return this;
      }

      public eg.e d() {
         this.D = false;
         this.E = false;
         this.F = false;
         return this;
      }

      public eg.e e() {
         this.D = true;
         this.F = true;
         return this;
      }

      public eg.e b(int var1) {
         this.D = true;
         this.O = true;
         this.P = var1;
         return this;
      }

      public eg.e f() {
         this.H = true;
         this.I = eu.a(this.d);
         return this;
      }

      public eg.e a(Vec3 var1, double var2) {
         this.J = var1;
         this.K = var2;
         return this;
      }

      public eg.e a(Vec3 var1, Vec3 var2, double var3) {
         this.L = var1;
         this.M = var2.normalize();
         this.N = var3;
         return this;
      }

      public eg.e c(int var1) {
         this.f = -Math.max(0, var1);
         return this;
      }

      public eg.e a(Consumer<eg.e> var1) {
         this.Q = var1;
         return this;
      }

      public eg.e b(Consumer<eg.e> var1) {
         this.R = var1;
         return this;
      }

      public Vec3 g() {
         return this.d;
      }

      public Vec3 h() {
         return this.e;
      }

      public int i() {
         return this.f;
      }

      public int j() {
         return this.g;
      }

      public int k() {
         return this.k((float)Math.max(0, this.f) / this.g);
      }

      int k(float var1) {
         return var1 < 0.4F ? eu.a(this.h, this.i, var1 / 0.4F) : eu.a(this.i, this.j, (var1 - 0.4F) / 0.6F);
      }
   }
}
