package nx;

import java.awt.Color;
import org.joml.Vector4f;

public class dk extends cn {
   public final fa a = this.a(new fa("Tryb", "Zmienny", "Zmienny", "Tęcza", "Stały"));
   public final ey b = this.a(new ey("Kolor 1", 9059583));
   public final ey c = this.a(new ey("Kolor 2", 16732072));
   public final ey d = this.a(new ey("Kolor 3", 3983615));
   public final fb e = this.a(new fb("Tempo zmian", 1.0, 0.1, 5.0, 0.1, "x"));
   public final fb f = this.a(new fb("Siła", 100.0, 10.0, 100.0, 5.0, "%"));
   public final ew g = this.a(new ew("Mgła w kolorze nieba", true));
   public final ew h = this.a(new ew("Ciemna noc", true));

   public dk() {
      super("skycolor", "SkyColor", "Zmienne kolory nieba: stały kolor, płynne przejścia albo tęcza.", ar.d, -1, false);
      this.b.g = () -> true;
      this.c.g = () -> !this.a.a("Stały") && !this.a.a("Tęcza");
      this.d.g = this.c.g;
   }

   public int e() {
      double var1 = System.nanoTime() / 1.0E9 * this.e.d();
      if (this.a.a("Stały")) {
         return this.b.d() & 16777215;
      } else if (this.a.a("Tęcza")) {
         return Color.HSBtoRGB((float)(var1 * 0.04 % 1.0), 0.55F, 1.0F) & 16777215;
      } else {
         int[] var3 = new int[]{this.b.d(), this.c.d(), this.d.d()};
         double var4 = var1 * 0.12;
         int var6 = (int)Math.floor(var4) % 3;
         double var7 = var4 - Math.floor(var4);
         var7 = var7 * var7 * (3.0 - 2.0 * var7);
         return eu.a(var3[var6] & 16777215, var3[(var6 + 1) % 3] & 16777215, var7);
      }
   }

   private static int b(int var0) {
      return Math.max(var0 >> 16 & 0xFF, Math.max(var0 >> 8 & 0xFF, var0 & 0xFF));
   }

   public int a(int var1) {
      int var2 = this.e();
      if (this.h.b()) {
         double var3 = Math.min(1.0, b(var1 & 16777215) / 255.0) / Math.max(0.2, b(var2) / 255.0);
         var2 = a(var2, Math.min(1.0, var3));
      }

      var2 = eu.a(var1 & 16777215, var2, this.f.d() / 100.0);
      return var1 & 0xFF000000 | var2;
   }

   public void a(Vector4f var1) {
      if (this.g.b()) {
         int var2 = Math.round(Math.max(0.0F, Math.min(1.0F, var1.x)) * 255.0F) << 16
            | Math.round(Math.max(0.0F, Math.min(1.0F, var1.y)) * 255.0F) << 8
            | Math.round(Math.max(0.0F, Math.min(1.0F, var1.z)) * 255.0F);
         int var3 = this.a(var2);
         float var4 = 0.8F;
         var1.set(
            var1.x + ((var3 >> 16 & 0xFF) / 255.0F - var1.x) * var4,
            var1.y + ((var3 >> 8 & 0xFF) / 255.0F - var1.y) * var4,
            var1.z + ((var3 & 0xFF) / 255.0F - var1.z) * var4,
            var1.w
         );
      }
   }

   private static int a(int var0, double var1) {
      return (int)Math.round((var0 >> 16 & 0xFF) * var1) << 16 | (int)Math.round((var0 >> 8 & 0xFF) * var1) << 8 | (int)Math.round((var0 & 0xFF) * var1);
   }
}
