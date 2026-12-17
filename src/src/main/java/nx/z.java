package nx;

import java.awt.Color;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public class z extends bx {
   private static final int g = 6;
   private static final int k = 5;
   public final ew a = this.a(new ew("Tęcza", false));
   public final ew b = this.a(new ew("Tło", true));
   public final ew c = this.a(new ew("Kolorowy tekst", false));
   public final ew d = this.a(new ew("Ikonki", true));
   public final ey e = this.a(new ey("Kolor ikonek", 3073702));
   public final ew f = this.a(new ew("Pokaż keybind", true));

   public z() {
      super("arraylist", "ArrayList", "Lista włączonych modułów na ekranie.", -1, true, 1.0, 0.0);
   }

   private z.a a(String var1, String var2, ar var3) {
      return new z.a(en.a(var1), this.f.b() ? var2 : "", this.d.b() ? var3.h : null);
   }

   private List<z.a> c(boolean var1) {
      Font var2 = ef.a();
      List var3 = co.a
         .stream()
         .filter(var0 -> var0.b_() && var0.m() && !(var0 instanceof bx))
         .map(var1x -> this.a(var1x.y, var1x.B.isUnbound() ? "" : var1x.C.b(), var1x.A))
         .sorted(Comparator.<z.a>comparingInt(var1x -> var1x.a(var2)).reversed())
         .toList();
      return var3.isEmpty() && var1 ? List.of(this.a("Włączone moduły", "", ar.e), this.a("ArrayList", "R", ar.a), this.a("Tutaj", "", ar.b)) : var3;
   }

   @Override
   public boolean d() {
      return !this.c(false).isEmpty();
   }

   @Override
   public int e() {
      Font var1 = ef.a();
      int var2 = 40;

      for (z.a var4 : this.c(true)) {
         var2 = Math.max(var2, var4.a(var1));
      }

      return var2;
   }

   @Override
   public int f() {
      return en.a(this.c(true).size(), 15);
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (var3 || !var4.getDebugOverlay().showDebugScreen()) {
         Font var5 = ef.a();
         List var6 = this.c(var3);
         int var7 = this.e();
         long var8 = System.currentTimeMillis();
         byte var10 = 0;

         for (int var11 = 0; var11 < var6.size(); var11++) {
            z.a var12 = (z.a)var6.get(var11);
            int var13 = 0xFF000000
               | (this.a.b() ? Color.HSBtoRGB((float)((var8 / 15L + var11 * 14) % 360L) / 360.0F, 0.55F, 1.0F) & 16777215 : en.a() & 16777215);
            int var14 = var12.a(var5);
            int var15 = this.l() ? var7 - var14 : 0;
            if (this.b.b()) {
               en.c(var1, var15, var10, var14, 15);
            }

            int var16 = var10 + 3;
            var15 += 6;
            ef.a(var1, var12.a(), (double)var15, (double)var16, this.c.b() ? var13 : en.b());
            var15 += ef.a(var12.a()) + 5;
            if (!var12.b().isEmpty()) {
               ef.a(var1, var12.b(), (double)var15, (double)var16, -3946802);
               var15 += ef.b(var12.b()) + 5;
            }

            if (var12.c() != null) {
               var12.c().a(var1, var15, var10 + 2, this.a.b() ? var13 : 0xFF000000 | this.e.d());
            }

            var10 += 18;
         }
      }
   }

   record a(Component a, String b, ej c) {
      int a(Font var1) {
         return 12 + ef.a(this.a) + (this.b.isEmpty() ? 0 : 5 + ef.b(this.b)) + (this.c == null ? 0 : 15);
      }
   }
}
