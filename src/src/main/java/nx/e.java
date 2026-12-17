package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class e extends f {
   private static final int b = 18;
   private final o c = new o("Nick znajomego", 16, o.a());
   private int d;

   e(c var1) {
      super(var1);
      this.c.e = var1x -> this.a();
   }

   private void a() {
      if (co.aL.a.c(this.c.c)) {
         nx.a.b();
      }

      this.c.c = "";
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!co.aL.m()) {
         a(var1, var2, "Moduł Friends jest wyłączony.", var3 + 2, var4 + 4);
         this.a(var1, var2, "Włącz Friends", var3, var4 + 18, 90, 16, var7, var8, true, () -> co.aL.a_(true));
      } else {
         this.a(var1, var2, this.c, var3, var4, var5 - 60, 16);
         this.a(var1, var2, "Dodaj", var3 + var5 - 54, var4, 54, 16, var7, var8, true, this::a);
         int var9 = var5 / 2;
         this.a(var1, var2, "Pokazuj mój serwer", var3, var4 + 22, var9, co.aL.f);
         this.a(var1, var2, "Udostępniaj kosmetyki", var3 + var9, var4 + 22, var9, co.aL.g);
         String var10 = eb.a();
         String var11 = var10.isEmpty() ? "Serwer i kosmetyki widać, gdy obaj macie się w znajomych." : var10;
         var1.text(var2, var2.plainSubstrByWidth(var11, var5), var3 + 2, var4 + 38, var10.isEmpty() ? p.j : -2072480, false);
         ArrayList var12 = new ArrayList<>(co.aL.a.d());
         var12.sort(Comparator.<String, Boolean>comparing(var0 -> !a(var0)).thenComparing(var0 -> var0.toLowerCase(Locale.ROOT)));
         int var13 = var4 + 52;
         if (var12.isEmpty()) {
            a(var1, var2, "Brak znajomych. Dodaj nick u góry", var3 + 2, var13 + 4);
            a(var1, var2, "albo kliknij gracza środkowym przyciskiem.", var3 + 2, var13 + 16);
         } else {
            int var14 = Math.max(1, (var6 - 52) / 20);
            this.d = Math.max(0, Math.min(this.d, Math.max(0, var12.size() - var14)));
            int var15 = var13;

            for (int var16 = this.d; var16 < var12.size() && var16 < this.d + var14; var16++) {
               String var17 = (String)var12.get(var16);
               boolean var18 = a(var17);
               p.a(var1, var3, var15, var3 + var5, var15 + 18, p.c);
               eq.a(var1, var3 + 6, var15 + 6, var3 + 12, var15 + 12, var18 ? -12723068 : -10722452);
               var1.text(var2, var17, var3 + 18, var15 + 5, var18 ? p.h : p.i, false);
               String var19 = eb.c(var17);
               String var20 = var19 == null ? "brak danych" : (eb.d(var17) ? var19 + "  •  ten sam" : var19);
               var20 = var2.plainSubstrByWidth(var20, var5 - 150);
               var1.text(var2, var20, var3 + var5 - 26 - var2.width(var20), var15 + 5, var18 ? p.d() : p.j, false);
               this.a(var1, var2, "✕", var3 + var5 - 20, var15 + 3, 16, 12, var7, var8, false, () -> {
                  co.aL.a.d(var17);
                  nx.a.b();
               });
               var15 += 20;
            }
         }
      }
   }

   private static boolean a(String var0) {
      eb.a var1 = eb.a(var0);
      return var1 != null && var1.b();
   }

   private void a(GuiGraphicsExtractor var1, Font var2, String var3, int var4, int var5, int var6, ew var7) {
      p.b(var1, var4 + 2, var5 + 2, var7.b());
      var1.text(var2, var2.plainSubstrByWidth(var3, var6 - 18), var4 + 14, var5 + 2, var7.b() ? p.h : p.i, false);
      this.a(var4, var5, var6 - 4, 13, var7::c);
   }

   @Override
   boolean a(double var1, double var3, double var5) {
      this.d = Math.max(0, this.d - (int)Math.signum(var5));
      return true;
   }
}
