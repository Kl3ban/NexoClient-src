package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class ax extends cn {
   public final fa a = this.a(new fa("Skrzydła", "Anioł", "Brak", "Anioł", "Demon", "Motyl", "Energia"));
   public final fa b = this.a(new fa("Na głowie", "Brak", "Brak", "Korona", "Cylinder", "Czarodziej", "Mikołaj", "Kocie uszy", "Rogi", "Kowbojski"));
   public final ey c = this.a(new ey("Kolor korony", 16762938));
   public final ew d = this.a(new ew("Tęczowa korona", false));
   public final ey e = this.a(new ey("Kolor kamieni korony", 14688314));
   public final ey f = this.a(new ey("Kolor czapki Mikołaja", 13638700));
   public final ew g = this.a(new ew("Aureola", false));
   public final ew h = this.a(new ew("Orbity", false));
   public final fa i = this.a(new fa("Peleryna", "Brak", "Brak", "Nexo", "Kwiaty", "Jedwab", "Ognista", "Galaktyka", "Śnieżna"));
   public final fa j = this.a(new fa("Kształt peleryny", "Klasyczna", "Klasyczna", "Długa", "Postrzępiona", "Szpic", "Wcięcie", "Frędzle"));
   public final ew k = this.a(new ew("Animacja peleryny", true));
   public final ey l = this.a(new ey("Kolor skrzydeł/aureoli", 16777215));
   public final ew m = this.a(new ew("Tęczowe", false));
   public final ew n = this.a(new ew("Machanie skrzydłami", true));
   public final ew o = this.a(new ew("Smuga za skrzydłami", true));
   public final ew p = this.a(new ew("Cząsteczki skrzydeł", true));
   private int q;

   public ax() {
      super("cosmetics", "Cosmetics", "Skrzydła, czapki, korona, aureola i peleryny. Widzą je też znajomi i party z naszym modem.", ar.d, -1, false);
      this.c.g = () -> this.b.a("Korona");
      this.d.g = () -> this.b.a("Korona");
      this.e.g = () -> this.b.a("Korona");
      this.f.g = () -> this.b.a("Mikołaj");
   }

   private ax(ar var1) {
      super("cosmetics", "Cosmetics", var1);
   }

   public static ax a(JsonObject var0) {
      ax var1 = new ax(ar.d);

      for (fc var3 : var1.D) {
         JsonElement var4 = var0.get(var3.e);
         if (var4 != null) {
            var3.a(var4);
         }
      }

      return var1;
   }

   public JsonObject e() {
      JsonObject var1 = new JsonObject();

      for (fc var3 : this.D) {
         var1.add(var3.e, var3.a());
      }

      return var1;
   }

   public static ax a(Player var0) {
      if (var0 != Minecraft.getInstance().player) {
         return co.aL != null && co.aL.m() && co.aL.h.b() ? eb.b(bp.a(var0)) : null;
      } else {
         return co.S != null && co.S.m() ? co.S : null;
      }
   }

   public int f() {
      return this.m.b() ? eu.a(0.0) : this.l.d();
   }

   public int g() {
      return 0xFF000000 | (this.d.b() ? eu.a(0.0) : this.c.d());
   }

   public boolean h() {
      return this.m.b() || (this.l.d() & 16777215) != 16777215;
   }

   public Identifier i() {
      String var2 = this.i.d();

      String var1 = switch (var2) {
         case "Nexo" -> "nexo";
         case "Kwiaty" -> "flowers";
         case "Jedwab" -> "silk";
         case "Ognista" -> "fire";
         case "Galaktyka" -> "galaxy";
         case "Śnieżna" -> "snow";
         default -> null;
      };
      return var1 == null ? null : Identifier.fromNamespaceAndPath("nexoesp", "textures/cosmetics/cape_" + var1 + ".png");
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.level != null) {
         this.b(var1.player);
      }
   }

   public void b(Player var1) {
      if (!var1.isInvisible() && !var1.isSpectator()) {
         this.q++;
         if (this.p.b() && !this.a.a("Brak")) {
            this.c(var1);
         }

         if (this.b.a("Korona") && this.q % 9 == 0) {
            Vec3 var2 = var1.position().add(0.0, var1.getEyeHeight() + 0.42, 0.0);
            eg.a(var2, 1, 0.16, 16766282, false, 0.07F, 0);
         }

         if (this.g.b() && this.q % 7 == 0) {
            double var6 = eg.a.nextDouble() * Math.PI * 2.0;
            Vec3 var4 = var1.position().add(Math.cos(var6) * 0.27, var1.getEyeHeight() + 0.52, Math.sin(var6) * 0.27);
            int var5 = this.h() ? this.f() : 16767334;
            eg.a(var4, new Vec3(0.0, -0.008, 0.0), 20).a(0.05F, 0.01F).a(16777215, var5).i(0.4F).h(0.5F);
         }
      }
   }

   private Vec3 a(Player var1, int var2, double var3, double var5, double var7, double var9) {
      double var11 = Math.toRadians(var1.yBodyRot);
      Vec3 var13 = new Vec3(Math.sin(var11), 0.0, -Math.cos(var11));
      Vec3 var14 = new Vec3(Math.cos(var11), 0.0, Math.sin(var11));
      boolean var15 = var1.getDeltaMovement().horizontalDistanceSqr() > 0.003;
      double var16 = var1.isFallFlying() ? 0.35 : (var15 ? 0.28 : 0.12);
      double var18 = this.n.b() ? Math.sin(var1.tickCount * var16) : 0.0;
      double var20 = var1.isFallFlying() ? 0.15 : 0.55 + var18 * 0.3;
      Vec3 var22 = var1.position().add(0.0, 1.28, 0.0).add(var13.scale(0.15)).add(var14.scale(0.06 * var2));
      Vec3 var23 = var14.scale(var2 * Math.cos(var20)).add(var13.scale(Math.sin(var20)));
      double var24 = var9 * var7 - var5 * var7;
      return var22.add(var23.scale(var3 * var7)).add(0.0, var24, 0.0);
   }

   private void c(Player var1) {
      int var2 = eg.a.nextBoolean() ? 1 : -1;
      boolean var3 = this.h();
      String var4 = this.a.d();
      switch (var4) {
         case "Anioł":
            if (this.q % 6 == 0) {
               Vec3 var12 = this.a(var1, var2, eg.a(0.25F, 0.95F), eg.a(0.55F, 0.95F), 1.15, 0.36);
               eg.a(eu.o, var12, new Vec3(eg.a(0.01), -0.01, eg.a(0.01)), 70 + eg.a.nextInt(40))
                  .b(eg.a(0.09F, 0.13F))
                  .a(var3 ? eu.a(this.f(), 16777215, 0.35) : 16777215)
                  .a(0.97F)
                  .b()
                  .e(eg.a(-0.04F, 0.04F))
                  .f(0.6F)
                  .a(0.0022)
                  .b(0.9)
                  .c(0.0015)
                  .e()
                  .f()
                  .b(0.05F, 0.3F);
            }

            if (this.q % 4 == 0) {
               Vec3 var13 = this.a(var1, var2, eg.a(0.3F, 1.0F), eg.a(0.1F, 0.9F), 1.15, 0.36);
               eg.a(var13, new Vec3(0.0, -0.004, 0.0), 16).a(0.045F, 0.01F).a(16777215, var3 ? this.f() : 16770720).i(0.5F).h(0.6F);
            }
            break;
         case "Demon":
            if (this.q % 2 == 0) {
               Vec3 var10 = this.a(var1, var2, eg.a(0.2F, 1.0F), eg.a(0.3F, 0.95F), 1.2, 0.39);
               int var15 = var3 ? this.f() : 16726554;
               eg.a(var10, new Vec3(eg.a(0.006), 0.02 + eg.a.nextDouble() * 0.02, eg.a(0.006)), 22 + eg.a.nextInt(16))
                  .b(eg.a(0.03F, 0.055F))
                  .a(16769184, var15, 4194304)
                  .a(-0.001)
                  .b(0.95)
                  .c(0.004)
                  .i(0.5F)
                  .h(0.5F);
            }

            if (this.q % 7 == 0) {
               Vec3 var11 = this.a(var1, var2, eg.a(0.3F, 0.9F), eg.a(0.4F, 0.9F), 1.2, 0.39);
               eg.c(var11, new Vec3(0.0, 0.015, 0.0), 30).a(0.08F, 0.32F).a(1839120).a(0.3F);
            }
            break;
         case "Motyl":
            if (this.q % 2 == 0) {
               Vec3 var9 = this.a(var1, var2, eg.a(0.2F, 0.95F), eg.a(0.1F, 0.9F), 0.95, 0.47);
               int[] var14 = new int[]{16740296, 7333119, 16770159, 12160255};
               int var8 = var3 ? this.f() : var14[eg.a.nextInt(var14.length)];
               eg.a(var9, new Vec3(eg.a(0.004), -0.008, eg.a(0.004)), 20 + eg.a.nextInt(14))
                  .a(eu.e)
                  .c(eg.a(0.05F, 0.08F))
                  .a()
                  .a(16777215, var8)
                  .b()
                  .e(eg.a(-0.1F, 0.1F))
                  .i(0.6F)
                  .b(0.95);
            }
            break;
         case "Energia":
            if (this.q % 2 == 0) {
               Vec3 var6 = this.a(var1, var2, eg.a(0.3F, 1.05F), eg.a(0.0F, 0.8F), 1.15, 0.45);
               int var7 = var3 ? this.f() : (eg.a.nextBoolean() ? 7334143 : 11893759);
               eg.a(var6, new Vec3(eg.a(0.004), 0.01, eg.a(0.004)), 16 + eg.a.nextInt(12)).a(0.05F, 0.01F).a(16777215, var7).i(0.5F).h(0.6F).b(0.96);
            }
      }
   }
}
