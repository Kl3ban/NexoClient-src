package nx;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Util;

final class d extends f {
   private static final int b = 20;
   private static final long c = 1000L;
   private static final long d = 3000L;
   private static final long e = 4000L;
   private final o f = new o("Nazwa nowego configu", 24, nx.o.b());
   private List<String> g = List.of();
   private long h;
   private int i;
   private int[] j;
   private String k = "";
   private int l;
   private long m;
   private String n;
   private long o;

   d(c var1) {
      super(var1);
      this.f.e = var1x -> this.a();
   }

   private void a() {
      String var1 = nx.a.d(this.f.c);
      if (var1.isEmpty()) {
         this.a("Wpisz nazwę configu", false);
      } else if (this.g.stream().anyMatch(var1::equalsIgnoreCase)) {
         this.a("\"" + var1 + "\" już istnieje – użyj Nadpisz", false);
      } else {
         this.a(nx.a.a(var1) ? "Zapisano \"" + var1 + "\"" : "Nie udało się zapisać", true);
         this.f.c = "";
         this.h = 0L;
      }
   }

   private void a(String var1, boolean var2) {
      this.k = var1;
      this.l = var2 ? -9705318 : -36752;
      this.m = System.currentTimeMillis();
   }

   private void a(String var1) {
      long var2 = System.currentTimeMillis();
      if (var1.equals(this.n) && var2 - this.o <= 3000L) {
         this.n = null;
         boolean var4 = nx.a.c(var1);
         this.a(var4 ? "Usunięto \"" + var1 + "\"" : "Nie udało się usunąć", var4);
         this.h = 0L;
      } else {
         this.n = var1;
         this.o = var2;
      }
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      long var9 = System.currentTimeMillis();
      if (var9 - this.h > 1000L) {
         this.g = nx.a.f();
         this.h = var9;
      }

      this.a(var1, var2, this.f, var3, var4, var5 - 146, 16);
      this.a(var1, var2, "Zapisz nowy", var3 + var5 - 142, var4, 78, 16, var7, var8, true, this::a);
      this.a(var1, var2, "Folder", var3 + var5 - 60, var4, 60, 16, var7, var8, false, () -> Util.getPlatform().openPath(nx.a.e()));
      boolean var11 = var9 - this.m < 4000L;
      String var12 = var11 ? this.k : "Aktywny: " + (nx.a.d().isEmpty() ? "brak" : nx.a.d());
      var1.text(var2, var2.plainSubstrByWidth(var12, var5), var3 + 2, var4 + 22, var11 ? this.l : p.i, false);
      int var13 = var4 + 34;
      int var14 = var6 - 34;
      this.j = new int[]{var3, var13, var5, var14};
      if (this.g.isEmpty()) {
         a(var1, var2, "Brak configów. Wpisz nazwę i zapisz.", var3 + 2, var13 + 4);
      } else {
         int var15 = Math.max(1, (var14 + 3) / 23);
         this.i = Math.max(0, Math.min(this.i, Math.max(0, this.g.size() - var15)));
         int var16 = var13;

         for (int var17 = this.i; var17 < this.g.size() && var17 < this.i + var15; var17++) {
            String var18 = this.g.get(var17);
            boolean var19 = var18.equals(nx.a.d());
            p.a(var1, var3, var16, var3 + var5, var16 + 20, var19 ? p.d : p.c);
            if (var19) {
               eq.a(var1, var3 + 3, var16 + 5, var3 + 5, var16 + 20 - 5, 1, p.d());
            }

            var1.text(var2, var2.plainSubstrByWidth(var18, var5 - 176), var3 + 10, var16 + 6, p.h, false);
            int var20 = var16 + 3;
            this.a(var1, var2, "Wczytaj", var3 + var5 - 160, var20, 52, 14, var7, var8, true, () -> {
               boolean var2x = nx.a.b(var18);
               this.a(var2x ? "Wczytano \"" + var18 + "\"" : "Nie udało się wczytać", var2x);
            });
            this.a(
               var1,
               var2,
               "Nadpisz",
               var3 + var5 - 105,
               var20,
               52,
               14,
               var7,
               var8,
               false,
               () -> this.a(nx.a.a(var18) ? "Nadpisano \"" + var18 + "\"" : "Nie udało się zapisać", true)
            );
            boolean var21 = var18.equals(this.n) && var9 - this.o < 3000L;
            if (var21) {
               this.a(var1, var2, "Pewne?", var3 + var5 - 50, var20, 46, 14, var7, var8, () -> this.a(var18));
            } else {
               this.a(var1, var2, "Usuń", var3 + var5 - 50, var20, 46, 14, var7, var8, false, () -> this.a(var18));
            }

            var16 += 23;
         }
      }
   }

   @Override
   boolean a(double var1, double var3, double var5) {
      if (this.j != null && p.a(var1, var3, this.j[0], this.j[1], this.j[2], this.j[3])) {
         this.i = Math.max(0, this.i - (int)Math.signum(var5));
         return true;
      } else {
         return false;
      }
   }
}
