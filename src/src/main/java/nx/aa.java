package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class aa extends cn {
   public final fa a = this.a(new fa("Efekt", "Magiczny krąg", "Magiczny krąg", "Płomienie", "Iskierki", "Gwiezdny pył", "Elektryczna"));
   private static final int h = 10185727;
   private static final int i = 4184063;
   public final ey b = this.a(new ey("Kolor", 10185727));
   public final ey c = this.a(new ey("Kolor 2", 4184063));
   public final ew d = this.a(new ew("Tęczowa", false));
   public final fb e = this.a(new fb("Gęstość", 1.0, 0.3, 2.5, 0.1, "x"));
   public final ew f = this.a(new ew("Inni gracze", false));
   public final ew g = this.a(new ew("Krąg w 1. osobie", true));
   private int j;

   public aa() {
      super("aura", "Aura", "Aura wokół postaci: magiczny krąg, płomienie, iskierki, gwiezdny pył, wyładowania.", ar.d, -1, false);
   }

   private int a(double var1) {
      if (this.d.b()) {
         return eu.a(var1);
      } else {
         double var3 = (Math.sin(var1 * Math.PI * 2.0 + this.j * 0.05) + 1.0) / 2.0;
         return eu.a(this.b.d(), this.c.d(), var3);
      }
   }

   private int b(double var1) {
      if (!this.d.b() && this.b.d() == 10185727 && this.c.d() == 4184063) {
         double var3 = (Math.sin(var1 * Math.PI * 2.0 + this.j * 0.05) + 1.0) / 2.0;
         return eu.a(16734740, 16757820, var3);
      } else {
         return this.a(var1);
      }
   }

   private static boolean a(Minecraft var0, AbstractClientPlayer var1) {
      return var1 != var0.player || !var0.options.getCameraType().isFirstPerson();
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         this.j++;

         for (AbstractClientPlayer var3 : var1.level.players()) {
            if ((var3 == var1.player || this.f.b() && !var3.isInvisible()) && !var3.isSpectator()) {
               boolean var4 = a(var1, var3);
               Vec3 var5 = var3.position();
               double var6 = var3.getBbHeight();
               double var8 = this.e.d();
               String var10 = this.a.d();
               int var12;
               switch (var10) {
                  case "Płomienie":
                     if (!var4) {
                        continue;
                     }

                     for (int var26 = 0; var26 < c(4.2 * var8); var26++) {
                        double var32 = eg.a.nextDouble() * Math.PI * 2.0;
                        double var37 = 0.38 + eg.a.nextDouble() * 0.18;
                        Vec3 var40 = var5.add(Math.cos(var32) * var37, 0.04 + eg.a.nextDouble() * 0.15, Math.sin(var32) * var37);
                        int var42 = this.b(var32 / 6.28);
                        eg.a(var40, new Vec3(-Math.cos(var32) * 0.01, 0.05 + eg.a.nextDouble() * 0.04, -Math.sin(var32) * 0.01), 14 + eg.a.nextInt(10))
                           .a(eu.j)
                           .a(eg.a(0.3F, 0.42F), 0.08F)
                           .j(0.6F)
                           .a(16774352, var42, eu.b(var42, 0.4F))
                           .a(-0.003)
                           .b(0.94)
                           .c(0.006)
                           .f(0.2F)
                           .b(0.15F, 0.5F)
                           .h(0.25F);
                     }

                     if (eg.a.nextFloat() < 0.7 * var8) {
                        double var27 = eg.a.nextDouble() * Math.PI * 2.0;
                        Vec3 var34 = var5.add(Math.cos(var27) * 0.3, 0.1 + eg.a.nextDouble() * var6 * 0.4, Math.sin(var27) * 0.3);
                        int var38 = this.b(var27 / 6.28);
                        eg.a(var34, new Vec3(0.0, 0.06, 0.0), 12 + eg.a.nextInt(6))
                           .a(eu.j)
                           .a(eg.a(0.24F, 0.34F), 0.06F)
                           .j(0.6F)
                           .a(16774352, var38, eu.b(var38, 0.35F))
                           .a(-0.003)
                           .b(0.93)
                           .c(0.005)
                           .b(0.2F, 0.5F);
                     }

                     if (eg.a.nextFloat() < 0.8 * var8) {
                        eg.a(var5.add(0.0, 0.4, 0.0), 1, 0.35, this.b(eg.a.nextDouble()), false, 0);
                     }

                     if (eg.a.nextFloat() < 0.12 * var8) {
                        eg.c(var5.add(eg.a(0.3), var6 * 0.7, eg.a(0.3)), new Vec3(0.0, 0.03, 0.0), 30).a(0.2F, 0.6F).a(2761760).a(0.22F);
                     }
                     continue;
                  case "Iskierki":
                     if (!var4) {
                        continue;
                     }

                     for (int var24 = 0; var24 < c(2.4 * var8); var24++) {
                        double var31 = eg.a.nextDouble() * Math.PI * 2.0;
                        double var36 = 0.5 + eg.a.nextDouble() * 0.3;
                        Vec3 var39 = var5.add(Math.cos(var31) * var36, eg.a.nextDouble() * var6 * 1.1, Math.sin(var31) * var36);
                        int var41 = this.a(eg.a.nextDouble());
                        eg.a(var39, new Vec3(0.0, 0.006, 0.0), 18 + eg.a.nextInt(16))
                           .a(eg.a.nextBoolean() ? eu.e : eu.d)
                           .c(eg.a(0.11F, 0.2F))
                           .a()
                           .a(16777215, var41)
                           .b()
                           .e(eg.a(-0.08F, 0.08F))
                           .a(var5, eg.b, 0.045)
                           .b(0.9)
                           .i(0.3F)
                           .b(0.0F, 0.5F);
                     }

                     if (eg.a.nextFloat() < 0.5 * var8) {
                        Vec3 var25 = var5.add(eg.a(0.45), eg.a.nextDouble() * var6, eg.a(0.45));
                        eg.a(var25, new Vec3(0.0, 0.01, 0.0), 20).a(0.06F, 0.01F).a(16777215, this.a(eg.a.nextDouble())).h(0.6F).b(0.0F, 0.6F);
                     }
                     continue;
                  case "Gwiezdny pył":
                     if (!var4) {
                        continue;
                     }

                     for (int var23 = 0; var23 < 3; var23++) {
                        double var30 = this.j * 0.3 + var23 * Math.PI * 2.0 / 3.0;
                        double var35 = (this.j * 0.04 + var23 / 3.0) % 1.0 * var6 * 1.1;
                        Vec3 var17 = var5.add(Math.cos(var30) * 0.66, var35, Math.sin(var30) * 0.66);
                        int var18 = this.a(var23 / 3.0 + var35 * 0.3);
                        eg.a(var17, new Vec3(eg.a(0.004), 0.006, eg.a(0.004)), 24 + eg.a.nextInt(8))
                           .a(0.13F, 0.015F)
                           .a(16777215, var18)
                           .b(0.95)
                           .h(0.7F)
                           .b(0.0F, 0.75F);
                        eg.a(var17, Vec3.ZERO, 12).a(0.32F, 0.05F).a(var18).a(0.35F).b(0.0F, 1.0F);
                     }

                     if (eg.a.nextFloat() < 0.8 * var8) {
                        eg.a(var5.add(0.0, eg.a.nextDouble() * var6, 0.0), 1, 0.5, this.a(eg.a.nextDouble()), false, 0.13F, 0);
                     }
                     continue;
                  case "Elektryczna":
                     if (var4) {
                        if (this.j % Math.max(1, (int)(3.0 / var8)) == 0) {
                           Vec3 var20 = var5.add(eg.a(0.3), eg.a.nextDouble() * var6, eg.a(0.3));
                           Vec3 var28 = var20.add(eg.a(0.45), eg.a(0.5), eg.a(0.45));
                           int var14 = this.a(eg.a.nextDouble());
                           eg.a(var20, var28, var14, 3 + eg.a.nextInt(3)).a(0.045F).a(2).b(0.24F);
                           eg.a(var28, Vec3.ZERO, 4).a(0.35F, 0.15F).a(16777215, var14).a(0.7F).b(0.0F, 0.8F);
                        }

                        if (eg.a.nextFloat() < 0.06 * var8) {
                           Vec3 var21 = var5.add(eg.a(0.2), var6 * (0.4 + eg.a.nextDouble() * 0.5), eg.a(0.2));
                           Vec3 var29 = eg.a(var5.add(eg.a(0.9), 0.3, eg.a(0.9)), 3);
                           int var33 = this.a(eg.a.nextDouble());
                           eg.a(var21, var29, var33, 4).a(0.04F).a(2).b(0.2F);
                           eg.b(var29.add(0.0, 0.04, 0.0), eg.b, 0.9F, var33, 8, 0);
                           eg.a(var29.add(0.0, 0.05, 0.0), new Vec3(0.0, 1.2, 0.0), 8, 0.25, var33, false, 0.03F, 0);
                        }

                        if (eg.a.nextFloat() < 0.9 * var8) {
                           Vec3 var22 = var5.add(eg.a(0.35), eg.a.nextDouble() * var6, eg.a(0.35));
                           eg.b(var22, eg.b().scale(0.14), 4 + eg.a.nextInt(3)).b(0.035F).a(0.0).b(0.8).g(1.4F).a(16777215, this.a(eg.a.nextDouble())).d();
                        }
                     }
                     continue;
                  default:
                     if (!var4 && !this.g.b()) {
                        continue;
                     }

                     var12 = 0;
               }

               while (var12 < c(1.8 * var8)) {
                  double var13 = eg.a.nextDouble() * Math.PI * 2.0;
                  Vec3 var15 = var5.add(Math.cos(var13) * 0.98, 0.05, Math.sin(var13) * 0.98);
                  eg.a(var15, new Vec3(0.0, 0.03 + eg.a.nextDouble() * 0.035, 0.0), 26 + eg.a.nextInt(16))
                     .a(eg.a(0.07F, 0.11F), 0.015F)
                     .a(16777215, this.a(var13 / 6.28))
                     .b(0.98)
                     .i(0.3F)
                     .h(0.6F)
                     .b(0.1F, 0.6F);
                  var12++;
               }

               if (var4 && eg.a.nextFloat() < 0.25 * var8) {
                  double var19 = eg.a.nextDouble() * Math.PI * 2.0;
                  eg.a(var5.add(Math.cos(var19) * 0.6, 0.15, Math.sin(var19) * 0.6), 1, 0.1, this.a(var19 / 6.28), false, 0.12F, 0);
               }
            }
         }
      }
   }

   private static int c(double var0) {
      int var2 = (int)var0;
      if (eg.a.nextDouble() < var0 - var2) {
         var2++;
      }

      return var2;
   }

   @Override
   public void a(eu var1) {
      boolean var2 = this.a.a("Magiczny krąg");
      boolean var3 = this.a.a("Płomienie");
      boolean var4 = this.a.a("Elektryczna");
      if (var2 || var3 || var4) {
         Minecraft var5 = Minecraft.getInstance();
         if (var5.level != null && var5.player != null) {
            for (AbstractClientPlayer var7 : var5.level.players()) {
               if ((var7 == var5.player || this.f.b() && !var7.isInvisible()) && !var7.isSpectator()) {
                  boolean var8 = a(var5, var7);
                  if (var2 ? var8 || this.g.b() : var8) {
                     Vec3 var9 = var7.getPosition(var1.x);
                     float var10 = this.j + var1.x;
                     if (var4) {
                        float var11 = 0.55F + 0.45F * (float)Math.abs(Math.sin(var10 * 1.7) * Math.sin(var10 * 0.53 + 2.0));
                        var1.b(var9.add(0.0, var7.getBbHeight() * 0.55, 0.0), 1.15F, eu.a(this.a(0.0), 0.2F * var11));
                     } else {
                        Vec3 var19 = eg.a(var9.add(0.0, 0.2, 0.0), 3);
                        double var12 = var9.y - var19.y;
                        float var14 = (float)Math.max(0.0, 1.0 - var12 / 3.0);
                        if (!(var14 <= 0.01F)) {
                           Vec3 var15 = var19.add(0.0, 0.02, 0.0);
                           if (var3) {
                              float var16 = 0.8F + 0.2F * (float)(Math.sin(var10 * 0.9) * Math.sin(var10 * 0.37 + 1.0));
                              int var17 = this.b(0.0);
                              var1.a(eu.b, var15, eg.b, 1.25F, 0.0F, eu.a(var17, 0.5F * var14 * var16));
                              var1.a(eu.b, var15.add(0.0, 0.003, 0.0), eg.b, 0.6F, 0.0F, eu.a(eu.a(var17, 16773312, 0.5), 0.4F * var14 * var16));
                              var1.b(var9.add(0.0, 0.45, 0.0), 0.9F, eu.a(var17, 0.16F * var14 * var16));
                           } else {
                              float var20 = 0.85F + 0.15F * (float)Math.sin(var10 * 0.12);
                              int var21 = this.a(0.0);
                              int var18 = this.a(0.5);
                              var1.a(eu.m, var15, eg.b, 1.05F, var10 * 0.03F, eu.a(var21, 0.9F * var14 * var20));
                              var1.a(eu.m, var15.add(0.0, 0.004, 0.0), eg.b, 0.62F, -var10 * 0.05F, eu.a(var18, 0.7F * var14));
                              var1.a(eu.a, var15.add(0.0, 0.002, 0.0), eg.b, 1.6F, 0.0F, eu.a(var21, 0.35F * var14 * var20));
                              var1.a(eu.f, var15.add(0.0, 0.006, 0.0), eg.b, 1.15F + 0.05F * (float)Math.sin(var10 * 0.2), 0.0F, eu.a(var18, 0.5F * var14));
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
