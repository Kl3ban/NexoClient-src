package nx;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;

public class aw extends bx {
   public final ew a = this.a(new ew("Przelicz na Nether / Overworld", true));
   public final ew b = this.a(new ew("Po przecinku", false));
   public final ew c = this.a(new ew("Tło", true));

   public aw() {
      super("coordshud", "Koordynaty", "Twoje XYZ.", -1, false, 0.0, 0.14);
   }

   private String a(double var1) {
      return this.b.b() ? String.format(Locale.ROOT, "%.1f", var1) : String.valueOf((int)Math.floor(var1));
   }

   private String[][] q() {
      LocalPlayer var1 = Minecraft.getInstance().player;
      if (var1 == null) {
         return new String[][]{{"XYZ", "0 / 64 / 0"}};
      } else {
         String var2 = this.a(var1.getX()) + " / " + this.a(var1.getY()) + " / " + this.a(var1.getZ());
         String var3 = fg.b();
         boolean var4 = var3.endsWith("the_nether");
         if (this.a.b() && (var4 || var3.endsWith("overworld"))) {
            double var5 = var4 ? 8.0 : 0.125;
            return new String[][]{{"XYZ", var2}, {var4 ? "Overworld" : "Nether", this.a(var1.getX() * var5) + " / " + this.a(var1.getZ() * var5)}};
         } else {
            return new String[][]{{"XYZ", var2}};
         }
      }
   }

   @Override
   public int e() {
      Font var1 = ef.a();
      int var2 = 60;

      for (String[] var6 : this.q()) {
         var2 = Math.max(var2, 12 + ef.b(var6[0]) + 5 + ef.a(en.a(var6[1])));
      }

      return var2;
   }

   @Override
   public int f() {
      return 15 + (this.q().length - 1) * 11;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (!by.a(Minecraft.getInstance(), var3)) {
         Font var4 = ef.a();
         if (this.c.b()) {
            en.c(var1, 0, 0, this.e(), this.f());
         }

         byte var5 = 3;

         for (String[] var9 : this.q()) {
            ef.a(var1, var9[0], 6.0, (double)var5, en.a());
            ef.a(var1, en.a(var9[1]), (double)(11 + ef.b(var9[0])), (double)var5, en.b());
            var5 += 11;
         }
      }
   }
}
