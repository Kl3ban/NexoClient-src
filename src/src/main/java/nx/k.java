package nx;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class k extends f {
   private static final int b = 18;
   private final o c = new o("Nazwa makra", 24, o.b());
   private int d;
   private int[] e;

   k(c var1) {
      super(var1);
      this.c.e = this::a;
   }

   private static cm a() {
      return co.at;
   }

   private void a(String var1) {
      if (var1 != null && !var1.isBlank()) {
         a().a.a(var1.trim());
         nx.a.b();
      }
   }

   private static void a(boolean var0) {
      if (var0) {
         a().h();
      } else {
         a().i();
      }

      Minecraft.getInstance().gui.setScreen(null);
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      cm var9 = a();
      if (!this.c.d) {
         this.c.c = var9.j();
      }

      this.a(var1, var2, this.c, var3, var4, var5 - 92, 16);
      this.a(var1, var2, "Ustaw nazwę", var3 + var5 - 88, var4, 88, 16, var7, var8, false, () -> this.a(this.c.c));
      int var10 = var4 + 22;
      int var11 = (var5 - 8) / 2;
      boolean var12 = var9.e();
      boolean var13 = var9.f();
      this.a(var1, var2, var12 ? "■ Zatrzymaj nagrywanie" : "● Nagraj", var3, var10, var11, 18, var7, var8, true, () -> {
         if (a().e()) {
            a().h();
         } else {
            a(true);
         }
      });
      this.a(var1, var2, var13 ? "■ Zatrzymaj" : "▶ Odtwórz", var3 + var11 + 8, var10, var11, 18, var7, var8, !var13, () -> {
         if (a().f()) {
            a().i();
         } else {
            a(false);
         }
      });
      String var14 = var12
         ? "Nagrywanie: " + a(var9.g())
         : (var13 ? "Odtwarzanie: " + a(var9.k()) + " / " + a(var9.g()) : "Nagrywanie i odtwarzanie zaczyna się po zamknięciu menu.");
      var1.text(var2, var2.plainSubstrByWidth(var14, var5), var3 + 2, var10 + 24, var12 ? -40864 : (var13 ? -11141240 : p.j), false);
      int var15 = var10 + 38;
      int var16 = var5 / 3;
      this.a(var1, var2, var9.b, "Pętla", var3, var15, var16);
      this.a(var1, var2, var9.c, "Obrót od kamery", var3 + var16, var15, var16);
      this.a(var1, var2, var9.d, "Stan na ekranie", var3 + var16 * 2, var15, var16);
      int var17 = var15 + 18;
      int var18 = (var5 - 8) / 2;
      this.a(var1, var2, "Nagrywanie", var9.C, var3, var17, var18, var7, var8);
      this.a(var1, var2, "Odtwarzanie", var9.e, var3 + var18 + 8, var17, var18, var7, var8);
      int var19 = var17 + 26;
      a(var1, var2, "Zapisane makra", var3 + 2, var19);
      var19 += 12;
      int var20 = var4 + var6 - var19;
      this.e = new int[]{var3, var19, var5, var20};
      List var21 = cm.l();
      if (var21.isEmpty()) {
         a(var1, var2, "Brak nagrań. Kliknij \"Nagraj\" albo wciśnij klawisz nagrywania w grze.", var3 + 2, var19 + 4);
      } else {
         int var22 = Math.max(1, var20 / 20);
         this.d = Math.max(0, Math.min(this.d, Math.max(0, var21.size() - var22)));
         int var23 = var19;

         for (int var24 = this.d; var24 < var21.size() && var24 < this.d + var22; var24++) {
            String var25 = (String)var21.get(var24);
            boolean var26 = var25.equalsIgnoreCase(var9.j());
            p.a(var1, var3, var23, var3 + var5, var23 + 18, var26 ? p.a(64) : p.c);
            if (var26) {
               eq.a(var1, var3 + 4, var23 + 6, var3 + 8, var23 + 12, p.d());
            }

            var1.text(var2, var2.plainSubstrByWidth(var25, var5 - 200), var3 + 13, var23 + 5, var26 ? p.h : p.i, false);
            String var27 = a(cm.a(var25));
            var1.text(var2, var27, var3 + var5 - 150 - var2.width(var27), var23 + 5, p.j, false);
            this.a(var1, var2, "Wybierz", var3 + var5 - 140, var23 + 3, 56, 12, var7, var8, false, () -> this.a(var25));
            this.a(var1, var2, "▶", var3 + var5 - 80, var23 + 3, 34, 12, var7, var8, false, () -> {
               this.a(var25);
               a(false);
            });
            this.a(var1, var2, "✕", var3 + var5 - 42, var23 + 3, 38, 12, var7, var8, () -> cm.b(var25));
            var23 += 20;
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, ew var3, String var4, int var5, int var6, int var7) {
      p.b(var1, var5, var6 + 2, var3.b());
      var1.text(var2, var2.plainSubstrByWidth(var4, var7 - 16), var5 + 12, var6 + 2, var3.b() ? p.h : p.i, false);
      this.a(var5, var6, var7 - 4, 12, () -> {
         var3.c();
         nx.a.b();
      });
   }

   private void a(GuiGraphicsExtractor var1, Font var2, String var3, ez var4, int var5, int var6, int var7, int var8, int var9) {
      String var10 = this.a.b(var4) ? "..." : var4.d().getTranslatedKeyMessage().getString();
      this.a(var1, var2, var3 + ": " + var10, var5, var6, var7, 16, var8, var9, false, () -> this.a.a(var4));
   }

   private static String a(int var0) {
      return String.format(Locale.ROOT, "%.1f s", var0 / 20.0F);
   }

   @Override
   boolean a(double var1, double var3, double var5) {
      if (this.e != null && p.a(var1, var3, this.e[0], this.e[1], this.e[2], this.e[3])) {
         this.d = Math.max(0, this.d - (int)Math.signum(var5));
         return true;
      } else {
         return false;
      }
   }
}
