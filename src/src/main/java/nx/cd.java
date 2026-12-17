package nx;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class cd extends cn {
   public final fa a = this.a(new fa("Efekt", "Fala", "Fala", "Iskry", "Chmurka", "Fala + iskry", "Gwiazdy", "Runa"));
   public final ey b = this.a(new ey("Kolor", 2606490));
   public final ew c = this.a(new ew("Tęczowy", false));
   public final ew d = this.a(new ew("Też przy lądowaniu", true));
   public final ew e = this.a(new ew("Inni gracze", false));
   private final Map<Integer, Boolean> f = new HashMap<>();
   private final Map<Integer, Double> g = new HashMap<>();

   public cd() {
      super("jumpeffects", "JumpEffects", "Fala, iskry, chmurka, gwiazdy albo runa przy skoku.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.f.clear();
      this.g.clear();
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         for (AbstractClientPlayer var3 : var1.level.players()) {
            if (var3 == var1.player || this.e.b()) {
               boolean var4 = var3.onGround();
               Boolean var5 = this.f.put(var3.getId(), var4);
               if (var5 != null) {
                  if (var5 && !var4 && var3.getDeltaMovement().y > 0.2) {
                     this.g.put(var3.getId(), var3.getY());
                     this.a(var3.position(), 1.0);
                  } else if (!var5 && var4 && this.d.b()) {
                     double var6 = this.g.getOrDefault(var3.getId(), var3.getY()) - var3.getY();
                     if (var6 > -1.5) {
                        this.a(var3.position(), Math.min(1.6, 0.7 + Math.max(0.0, var6) * 0.15));
                     }
                  }
               }
            }
         }

         this.f.keySet().removeIf(var1x -> var1.level.getEntity(var1x) == null);
      }
   }

   public void a(Vec3 var1, double var2) {
      int var4 = this.c.b() ? eu.a(eg.a.nextDouble()) : this.b.d();
      float var5 = (float)var2;
      Vec3 var6 = eg.a(var1.add(0.0, 0.1, 0.0), 2).add(0.0, 0.03, 0.0);
      String var7 = this.a.d();
      if (var7.startsWith("Fala")) {
         this.a(var6, var5, var4);
      }

      if (var7.equals("Iskry") || var7.equals("Fala + iskry")) {
         this.b(var6, var5, var4);
      }

      switch (var7) {
         case "Chmurka":
            this.a(var6, var5);
            break;
         case "Gwiazdy":
            this.c(var6, var5, var4);
            break;
         case "Runa":
            this.d(var6, var5, var4);
      }
   }

   private void a(Vec3 var1, float var2, int var3) {
      eg.a(var1, eg.b, 1.6F * var2, var3, 14, 0);
      eg.b(var1.add(0.0, 0.004, 0.0), eg.b, 2.0F * var2, eu.a(var3, 16777215, 0.4), 16, 2);
      eg.a(var1.add(0.0, 0.05, 0.0), Vec3.ZERO, 6).a(0.5F * var2, 0.9F * var2).a(var3).a(0.5F).b(0.0F, 0.9F);
      e(var1, var2, 6);
   }

   private void b(Vec3 var1, float var2, int var3) {
      byte var4 = 16;

      for (int var5 = 0; var5 < var4; var5++) {
         double var6 = var5 * Math.PI * 2.0 / var4 + eg.a.nextDouble() * 0.3;
         int var8 = this.c.b() ? eu.a((double)var5 / var4) : eg.a(var3);
         Vec3 var9 = new Vec3(Math.cos(var6) * 0.19, 0.09 + eg.a.nextDouble() * 0.08, Math.sin(var6) * 0.19).scale(var2);
         eg.b(var1.add(0.0, 0.08, 0.0), var9, 12 + eg.a.nextInt(8)).b(0.045F).a(16777215, var8, eu.b(var8, 0.6F)).a(0.03).b(0.9);
      }

      eg.a(var1.add(0.0, 0.1, 0.0), Vec3.ZERO, 5).a(0.4F * var2, 0.7F * var2).a(16777215, var3).a(0.6F).b(0.0F, 0.9F);
   }

   private void a(Vec3 var1, float var2) {
      byte var3 = 12;

      for (int var4 = 0; var4 < var3; var4++) {
         double var5 = var4 * Math.PI * 2.0 / var3 + eg.a.nextDouble() * 0.25;
         eg.c(
               var1.add(Math.cos(var5) * 0.2, 0.1, Math.sin(var5) * 0.2),
               new Vec3(Math.cos(var5) * 0.13, 0.012, Math.sin(var5) * 0.13).scale(var2),
               20 + eg.a.nextInt(10)
            )
            .a(0.22F * var2, eg.a(0.55F, 0.8F) * var2)
            .a(16053492)
            .a(0.6F)
            .b(0.84)
            .a(-0.001);
      }
   }

   private void c(Vec3 var1, float var2, int var3) {
      byte var4 = 10;

      for (int var5 = 0; var5 < var4; var5++) {
         double var6 = var5 * Math.PI * 2.0 / var4 + eg.a.nextDouble() * 0.4;
         int var8 = this.c.b() ? eu.a((double)var5 / var4) : eg.a(var3);
         Vec3 var9 = new Vec3(Math.cos(var6) * 0.12, 0.16 + eg.a.nextDouble() * 0.08, Math.sin(var6) * 0.12).scale(var2);
         eg.a(var1.add(0.0, 0.15, 0.0), var9, 18 + eg.a.nextInt(8))
            .a(var5 % 2 == 0 ? eu.e : eu.d)
            .c(eg.a(0.14F, 0.22F) * var2)
            .a()
            .a(16777215, var8)
            .b()
            .e(eg.a(-0.2F, 0.2F))
            .a(0.018)
            .b(0.92)
            .b(0.0F, 0.45F)
            .h(0.3F);
      }

      eg.b(var1, eg.b, 1.4F * var2, var3, 12, 0);
      eg.a(var1.add(0.0, 0.3, 0.0), 6, 0.35 * var2, var3, this.c.b(), 0.08F, 2);
   }

   private void d(Vec3 var1, float var2, int var3) {
      eg.b(eu.m, var1, eg.b, 20).a(0.5F * var2, 1.3F * var2).a(16777215, var3).b().e(0.06F).b(0.0F, 0.6F);
      eg.b(eu.a, var1.add(0.0, -0.002, 0.0), eg.b, 14).a(1.0F * var2, 1.8F * var2).a(var3).a(0.4F).b(0.0F, 0.8F);
      eg.a(var1.add(0.0, 0.003, 0.0), eg.b, 1.8F * var2, var3, 12, 2);

      for (int var4 = 0; var4 < 10; var4++) {
         double var5 = eg.a.nextDouble() * Math.PI * 2.0;
         double var7 = (0.6 + eg.a.nextDouble() * 0.5) * var2;
         eg.a(var1.add(Math.cos(var5) * var7, 0.05, Math.sin(var5) * var7), new Vec3(0.0, 0.05 + eg.a.nextDouble() * 0.05, 0.0), 18 + eg.a.nextInt(10))
            .a(0.06F, 0.01F)
            .a(16777215, var3)
            .b(0.96)
            .h(0.5F)
            .c(eg.a.nextInt(4));
      }
   }

   private static void e(Vec3 var0, float var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         double var4 = var3 * Math.PI * 2.0 / var2 + eg.a.nextDouble() * 0.5;
         eg.c(
               var0.add(Math.cos(var4) * 0.15, 0.05, Math.sin(var4) * 0.15),
               new Vec3(Math.cos(var4) * 0.07, 0.01, Math.sin(var4) * 0.07).scale(var1),
               16 + eg.a.nextInt(8)
            )
            .a(0.12F * var1, 0.4F * var1)
            .a(13156536)
            .a(0.22F)
            .b(0.86)
            .c(0.001);
      }
   }
}
