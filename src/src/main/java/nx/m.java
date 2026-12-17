package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

abstract class m {
   BooleanSupplier a = () -> true;
   protected final n b;
   protected int c;
   protected int d;
   protected int e;

   protected m(n var1) {
      this.b = var1;
   }

   static m a(n var0, fc<?> var1) {
      if (var1 instanceof ew var10) {
         return new m.b(var0, var10);
      } else if (var1 instanceof fb var9) {
         return new m.g(var0, var9);
      } else if (var1 instanceof ey var8) {
         return new m.d(var0, var8);
      } else if (var1 instanceof ez var7) {
         return new m.e(var0, var7);
      } else if (var1 instanceof ev var6) {
         return new m.a(var0, var6);
      } else if (var1 instanceof fd var5) {
         return new m.h(var0, var5);
      } else if (var1 instanceof fa var4) {
         return new m.f(var0, var4);
      } else if (var1 instanceof ex var3) {
         return new m.c(var0, var3);
      } else if (var1 instanceof fe var2) {
         return new m.i(var0, var2);
      } else {
         throw new IllegalArgumentException("Nieznany typ ustawienia: " + var1.getClass());
      }
   }

   int a() {
      return 12;
   }

   final void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7) {
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.a(var1, var2, var6, var7);
   }

   abstract void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4);

   abstract boolean a(double var1, double var3, int var5);

   protected boolean b(double var1, double var3, int var5) {
      return p.a(var1, var3, this.c, this.d, this.e, var5);
   }

   protected void a(GuiGraphicsExtractor var1, Font var2, String var3, int var4) {
      var1.text(var2, var3, this.c, this.d + 2, var4, false);
   }

   protected static String a(Font var0, String var1, int var2) {
      var1 = nx.b.a(var1);
      return var0.width(var1) <= var2 ? var1 : var0.plainSubstrByWidth(var1, Math.max(0, var2 - var0.width("…"))) + "…";
   }

   protected static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, double var4, int var6) {
      double var7 = Math.max(0.0, Math.min(1.0, var4));
      if (p.a()) {
         int var11 = (int)Math.round(var3 * var7);
         eq.a(var0, var1, var2 - 1, var1 + var3, var2 + 2, 2, p.k);
         if (var11 > 2) {
            eq.a(var0, var1, var2 - 1, var1 + var11, var2 + 2, 2, var6);
         }

         int var12 = var1 + Math.min(var3 - 7, Math.max(0, var11 - 3));
         eq.a(var0, var12, var2 - 3, var12 + 7, var2 + 4, 4, -1);
      } else {
         var0.fill(var1, var2, var1 + var3, var2 + 2, p.k);
         int var9 = (int)Math.round(var3 * var7);
         var0.fill(var1, var2, var1 + var9, var2 + 2, var6);
         int var10 = var1 + Math.min(var3 - 2, Math.max(0, var9 - 2));
         eq.a(var0, var10, var2 - 1, var10 + 4, var2 + 3, -1);
      }
   }

   static final class a extends m {
      private static final int f = 14;
      private static final int g = 18;
      private static final int h = 8;
      private final ev i;
      private final o j;
      private String k;
      private List<Block> l = List.of();
      private int m;

      a(n var1, ev var2) {
         super(var1);
         this.i = var2;
         this.j = new o(var2.a, 40, o.b());
         this.j.e = var1x -> {
            this.b();
            if (!this.l.isEmpty()) {
               this.b(this.l.get(0));
            }
         };
      }

      private static String a(Block var0) {
         return BuiltInRegistries.BLOCK.getKey(var0).toString();
      }

      private void b(Block var1) {
         this.i.a(a(var1));
         nx.a.b();
      }

      private void b() {
         String var1 = this.j.c.trim().toLowerCase(Locale.ROOT);
         String var2 = var1 + "|" + this.i.d();
         if (!var2.equals(this.k)) {
            this.k = var2;
            String var3 = var1.replace(' ', '_');
            ArrayList var4 = new ArrayList();

            for (Block var6 : BuiltInRegistries.BLOCK) {
               if (var1.isEmpty()) {
                  if (this.i.b(a(var6))) {
                     var4.add(var6);
                  }
               } else if (Block.byItem(var6.asItem()) == var6 && (a(var6).contains(var3) || c(var6).toLowerCase(Locale.ROOT).contains(var1))) {
                  var4.add(var6);
               }
            }

            if (!var1.isEmpty()) {
               var4.sort(
                  Comparator.<Block, Boolean>comparing(
                        var2x -> !c(var2x).toLowerCase(Locale.ROOT).startsWith(var1) && !BuiltInRegistries.BLOCK.getKey(var2x).getPath().startsWith(var3)
                     )
                     .thenComparing(var0 -> c(var0).length())
               );
            }

            this.m = var1.isEmpty() ? 0 : Math.max(0, var4.size() - 8);
            this.l = this.m == 0 ? var4 : new ArrayList<>(var4.subList(0, 8));
         }
      }

      private static String c(Block var0) {
         return var0.getName().getString();
      }

      @Override
      int a() {
         this.b();
         return 30 + this.l.size() * 18 + (this.m <= 0 && !this.l.isEmpty() ? 0 : 12);
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         this.b();
         this.a(var1, var2, this.i.e + " (" + this.i.d().size() + ")", p.i);
         if (!this.i.d().isEmpty()) {
            boolean var5 = this.a(var3, var4);
            var1.text(var2, "wyczyść", this.c + this.e - var2.width("wyczyść"), this.d + 2, var5 ? -2072480 : p.j, false);
         }

         this.j.a(var1, var2, this.c, this.d + 12, this.e, 14);
         int var11 = this.d + 12 + 14 + 3;

         for (Block var7 : this.l) {
            boolean var8 = p.a(var3, var4, this.c, var11, this.e, 18);
            boolean var9 = this.i.b(a(var7));
            if (var8 || var9) {
               eq.a(var1, this.c, var11, this.c + this.e, var11 + 18 - 1, var9 ? p.a(64) : p.g);
            }

            var1.item(new ItemStack(var7), this.c + 1, var11);
            var1.text(var2, a(var2, c(var7), this.e - 34), this.c + 21, var11 + 5, !var9 && !var8 ? p.i : p.h, false);
            String var10 = var9 ? (var8 ? "✕" : "✓") : "+";
            var1.text(var2, var10, this.c + this.e - 10, var11 + 5, var9 ? (var8 ? -2072480 : p.d()) : p.j, false);
            var11 += 18;
         }

         if (this.m > 0) {
            var1.text(var2, "… i jeszcze " + this.m, this.c + 3, var11 + 2, p.j, false);
         } else if (this.l.isEmpty()) {
            var1.text(var2, this.j.c.isBlank() ? "Wpisz nazwę i kliknij blok" : "Brak takiego bloku", this.c + 3, var11 + 2, p.j, false);
         }
      }

      private boolean a(double var1, double var3) {
         return p.a(var1, var3, this.c + this.e - 44, this.d, 44, 12);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else if (var5 != 0) {
            return true;
         } else if (this.a(var1, var3) && !this.i.d().isEmpty()) {
            this.i.d().clear();
            nx.a.b();
            return true;
         } else if (p.a(var1, var3, this.c, this.d + 12, this.e, 14)) {
            this.b.a(this.j);
            return true;
         } else {
            int var6 = (int)Math.floor((var3 - (this.d + 12 + 14 + 3)) / 18.0);
            if (var6 >= 0 && var6 < this.l.size()) {
               this.b(this.l.get(var6));
               if (!this.j.c.isEmpty()) {
                  this.b.a(this.j);
               }
            }

            return true;
         }
      }
   }

   static final class b extends m {
      private final ew f;

      b(n var1, ew var2) {
         super(var1);
         this.f = var2;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = this.b(var3, var4, this.a());
         this.a(var1, var2, a(var2, this.f.e, this.e - 22), var5 ? p.h : p.i);
         p.a(var1, this.c + this.e - 16, this.d + 2, this.f.b());
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            if (var5 == 0) {
               this.f.c();
            }

            return true;
         }
      }
   }

   static final class c extends m {
      private final ex f;
      private long g;

      c(n var1, ex var2) {
         super(var1);
         this.f = var2;
      }

      @Override
      int a() {
         return 15;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = this.b(var3, var4, this.a());
         boolean var6 = System.currentTimeMillis() - this.g < 220L;
         eq.a(var1, this.c, this.d, this.c + this.e, this.d + 12 + 1, 4, var6 ? p.d() : (var5 ? p.a(112) : p.a(48)));
         String var7 = a(var2, this.f.e, this.e - 8);
         var1.text(var2, var7, this.c + (this.e - var2.width(var7)) / 2, this.d + 2, p.h, false);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            if (var5 == 0) {
               this.g = System.currentTimeMillis();
               this.f.b();
            }

            return true;
         }
      }
   }

   static final class d extends m {
      private static final String[] f = new String[]{"R", "G", "B"};
      private static final int[] g = new int[]{-2078648, -12009400, -12029728};
      private static final int h = 10;
      private final ey i;
      private boolean j;

      d(n var1, ey var2) {
         super(var1);
         this.i = var2;
      }

      @Override
      int a() {
         return this.j ? 44 : 12;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = p.a(var3, var4, this.c, this.d, this.e, 12);
         this.a(var1, var2, a(var2, this.i.e, this.e - 22), var5 ? p.h : p.i);
         int var6 = this.c + this.e - 16;
         eq.a(var1, var6 - 1, this.d + 1, var6 + 17, this.d + 11, p.k);
         eq.a(var1, var6, this.d + 2, var6 + 16, this.d + 10, 0xFF000000 | this.i.d());
         if (this.j) {
            for (int var7 = 0; var7 < 3; var7++) {
               int var8 = this.d + 12 + var7 * 10;
               var1.text(var2, f[var7], this.c + 2, var8 + 1, p.i, false);
               String var9 = String.valueOf(this.i.a(var7));
               var1.text(var2, var9, this.c + this.e - var2.width(var9), var8 + 1, p.i, false);
               a(var1, this.c + 10, var8 + 4, this.e - 32, this.i.a(var7) / 255.0, g[var7]);
            }
         }
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (p.a(var1, var3, this.c, this.d, this.e, 12)) {
            this.j = !this.j;
            return true;
         } else if (!this.j) {
            return false;
         } else {
            for (int var6 = 0; var6 < 3; var6++) {
               int var7 = this.d + 12 + var6 * 10;
               if (p.a(var1, var3, this.c, var7, this.e, 10)) {
                  int var8 = var6;
                  int var9 = this.c + 10;
                  int var10 = this.e - 32;
                  if (var5 == 0) {
                     this.b.a(var4 -> this.i.a(var8, (int)Math.round(Math.max(0.0, Math.min(1.0, (var4 - var9) / var10)) * 255.0)), var1);
                  }

                  return true;
               }
            }

            return false;
         }
      }
   }

   static final class e extends m {
      private final ez f;

      e(n var1, ez var2) {
         super(var1);
         this.f = var2;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = this.b(var3, var4, this.a());
         this.a(var1, var2, this.f.e, var5 ? p.h : p.i);
         boolean var6 = this.b.b(this.f);
         String var7 = var6 ? "..." : this.f.b();
         int var8 = var2.width(var7) + 8;
         int var9 = this.c + this.e - var8;
         eq.a(var1, var9, this.d + 1, this.c + this.e, this.d + 11, var6 ? p.a(96) : p.f);
         var1.text(var2, var7, var9 + 4, this.d + 2, var6 ? -1 : p.i, false);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            if (var5 == 0) {
               this.b.a(this.f);
            }

            return true;
         }
      }
   }

   static final class f extends m {
      private final fa f;

      f(n var1, fa var2) {
         super(var1);
         this.f = var2;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = this.b(var3, var4, this.a());
         String var6 = "‹ " + this.f.d() + " ›";
         int var7 = var2.width(var6) + 8;
         this.a(var1, var2, a(var2, this.f.e, this.e - var7 - 4), var5 ? p.h : p.i);
         eq.a(var1, this.c + this.e - var7, this.d + 1, this.c + this.e, this.d + 11, var5 ? p.a(80) : p.f);
         var1.text(var2, var6, this.c + this.e - var7 + 4, this.d + 2, p.h, false);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            if (var5 == 0) {
               this.f.a(1);
            } else if (var5 == 1) {
               this.f.a(-1);
            }

            return true;
         }
      }
   }

   static final class g extends m {
      private final fb f;

      g(n var1, fb var2) {
         super(var1);
         this.f = var2;
      }

      @Override
      int a() {
         return 17;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = this.b(var3, var4, this.a());
         String var6 = this.f.c();
         this.a(var1, var2, a(var2, this.f.e, this.e - var2.width(var6) - 6), var5 ? p.h : p.i);
         var1.text(var2, var6, this.c + this.e - var2.width(var6), this.d + 2, p.h, false);
         a(var1, this.c, this.d + 12 + 1, this.e, this.f.b(), p.d());
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            if (var5 == 0) {
               int var6 = this.c;
               int var7 = this.e;
               this.b.a(var3x -> this.f.a((var3x - var6) / var7), var1);
            }

            return true;
         }
      }
   }

   static final class h extends m {
      private static final int f = 14;
      private final fd g;
      private final o h;

      h(n var1, fd var2) {
         super(var1);
         this.g = var2;
         this.h = new o(var2.a, var2.b, var2.c ? o.b() : o.a());
         this.h.e = var2x -> {
            var2.c(var2x);
            this.h.c = "";
            nx.a.b();
         };
      }

      @Override
      int a() {
         return 12 + this.g.d().size() * 12 + 14 + 2;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         this.a(var1, var2, this.g.e + " (" + this.g.d().size() + ")", p.i);
         int var5 = this.d + 12;

         for (String var7 : this.g.d()) {
            boolean var8 = p.a(var3, var4, this.c, var5, this.e, 12);
            if (var8) {
               eq.a(var1, this.c, var5, this.c + this.e, var5 + 12, p.g);
            }

            var1.text(var2, a(var2, var7, this.e - 14), this.c + 3, var5 + 2, p.h, false);
            boolean var9 = p.a(var3, var4, this.c + this.e - 10, var5, 10, 12);
            var1.text(var2, "✕", this.c + this.e - 8, var5 + 2, var9 ? -2072480 : p.j, false);
            var5 += 12;
         }

         this.h.a(var1, var2, this.c, var5 + 1, this.e - 18, 14);
         boolean var10 = p.a(var3, var4, this.c + this.e - 15, var5 + 1, 15, 14);
         eq.a(var1, this.c + this.e - 15, var5 + 1, this.c + this.e, var5 + 1 + 14, var10 ? p.d() : p.a(176));
         var1.text(var2, "+", this.c + this.e - 10, var5 + 4, -16052976, false);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (this.b(var1, var3, this.a()) && var5 == 0) {
            int var6 = this.d + 12;

            for (int var7 = 0; var7 < this.g.d().size(); var7++) {
               if (p.a(var1, var3, this.c + this.e - 12, var6, 12, 12)) {
                  this.g.d().remove(var7);
                  nx.a.b();
                  return true;
               }

               var6 += 12;
            }

            if (p.a(var1, var3, this.c + this.e - 15, var6 + 1, 15, 14)) {
               if (!this.h.c.isBlank()) {
                  this.h.e.accept(this.h.c.trim());
               }

               return true;
            } else {
               if (p.a(var1, var3, this.c, var6 + 1, this.e - 18, 14)) {
                  this.b.a(this.h);
               }

               return true;
            }
         } else {
            return this.b(var1, var3, this.a());
         }
      }
   }

   static final class i extends m {
      private static final int f = 14;
      private final fe g;
      private final o h;

      i(n var1, fe var2) {
         super(var1);
         this.g = var2;
         this.h = new o(var2.a, var2.b, var2.c ? o.a() : o.b());
         this.h.c = var2.d();
         this.h.e = this::a;
      }

      private void a(String var1) {
         this.g.a(var1);
         this.h.d = false;
         nx.a.b();
      }

      @Override
      int a() {
         return 28;
      }

      @Override
      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
         boolean var5 = !this.h.c.trim().equals(this.g.d());
         this.a(var1, var2, this.g.e + (var5 ? "  (Enter = zapisz)" : ""), var5 ? p.h : p.i);
         int var6 = this.d + 12;
         this.h.a(var1, var2, this.c, var6 + 1, this.e - 18, 14);
         boolean var7 = p.a(var3, var4, this.c + this.e - 15, var6 + 1, 15, 14);
         eq.a(var1, this.c + this.e - 15, var6 + 1, this.c + this.e, var6 + 1 + 14, !var7 && !var5 ? p.a(112) : p.d());
         var1.text(var2, "✓", this.c + this.e - 11, var6 + 4, -16052976, false);
      }

      @Override
      boolean a(double var1, double var3, int var5) {
         if (!this.b(var1, var3, this.a())) {
            return false;
         } else {
            int var6 = this.d + 12;
            if (p.a(var1, var3, this.c + this.e - 15, var6 + 1, 15, 14)) {
               this.a(this.h.c);
               return true;
            } else {
               if (p.a(var1, var3, this.c, var6 + 1, this.e - 18, 14)) {
                  this.b.a(this.h);
               }

               return true;
            }
         }
      }
   }
}
