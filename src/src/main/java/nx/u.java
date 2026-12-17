package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;

public class u extends cn {
   public final fa a = this.a(new fa("Rodzaj", "Świetliki", "Świetliki", "Gwiazdki", "Serca", "Dusze", "Bańki", "Płomyki"));
   public final fb b = this.a(new fb("Ilość", 5.0, 1.0, 15.0, 1.0, "/t"));
   public final fb c = this.a(new fb("Promień", 14.0, 4.0, 30.0, 1.0, " m"));
   public final fb d = this.a(new fb("Rozmiar", 1.0, 0.4, 3.0, 0.1, "x"));
   public final ey e = this.a(new ey("Kolor", 16765803));
   public final ew f = this.a(new ew("Tęczowe", false));

   public u() {
      super("ambientfx", "AmbientFX", "Cząsteczki unoszące się w powietrzu wokół ciebie.", ar.d, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.level != null && !var1.isPaused()) {
         double var2 = this.c.d();

         for (int var4 = this.b.d().intValue(); var4 > 0; var4--) {
            this.a(
               var1.player
                  .getEyePosition()
                  .add((eg.a.nextDouble() * 2.0 - 1.0) * var2, (eg.a.nextDouble() - 0.4) * var2 * 0.6, (eg.a.nextDouble() * 2.0 - 1.0) * var2)
            );
         }
      }
   }

   private void a(Vec3 var1) {
      int var2 = this.f.b() ? eu.a(eg.a.nextDouble()) : eg.a(this.e.d());
      float var3 = this.d.d().floatValue() * eg.a(0.7F, 1.3F);
      int var4 = 60 + eg.a.nextInt(50);
      Vec3 var5 = new Vec3(eg.a(0.012), eg.a(0.006), eg.a(0.012));
      String var6 = this.a.d();
      switch (var6) {
         case "Gwiazdki":
            a(eu.e, var1, var5, var4, var2).b(0.14F * var3).b().e(0.03F).i(0.5F);
            break;
         case "Serca":
            a(eu.q, var1, var5.add(0.0, 0.02, 0.0), var4, var2).b(0.12F * var3).f(0.3F);
            break;
         case "Dusze":
            a(eu.l, var1, var5.add(0.0, 0.025, 0.0), var4, var2).b(0.16F * var3).j(0.75F).f(0.15F);
            break;
         case "Bańki":
            a(eu.f, var1, var5.add(0.0, 0.018, 0.0), var4, var2).a(0.06F * var3, 0.14F * var3).a(0.6F);
            break;
         case "Płomyki":
            a(eu.j, var1, var5.add(0.0, 0.02, 0.0), var4, var2).a(0.14F * var3, 0.05F * var3).j(0.6F).f(0.2F);
            break;
         default:
            a(eu.a, var1, var5, var4, var2).b(0.12F * var3).h(0.6F).i(0.6F).c(0.004);
      }
   }

   private static eg.e a(Identifier var0, Vec3 var1, Vec3 var2, int var3, int var4) {
      return eg.a(var1, var2, var3).a(var0).a(eu.a(var4, 16777215, 0.35), var4).b(0.995).c(0.0015).b(0.2F, 0.3F);
   }
}
