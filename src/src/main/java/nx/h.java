package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class h {
   private static final int a = 172;
   private static final int b = 18;
   private static final int c = 14;
   private static final int d = 7;
   private final n e;
   private final List<m> f = new ArrayList<>();
   private boolean g;
   private bx h;
   private int i;
   private int j;
   private int k;
   private int l;
   private int m;
   private double n;
   private double o;
   private long p;
   private long q;
   private long r;

   h(n var1) {
      this.e = var1;
   }

   private static float a(long var0, float var2) {
      if (co.aJ != null && !co.aJ.e.b()) {
         return 1.0F;
      } else {
         float var3 = Math.max(0.0F, Math.min(1.0F, (float)(System.nanoTime() - var0) / 1000000.0F / var2));
         return 1.0F - (1.0F - var3) * (1.0F - var3) * (1.0F - var3);
      }
   }

   private int a(int var1) {
      return Math.round((1.0F - a(this.q + Math.min(var1, 14) * 22000000L, 240.0F)) * 152.0F);
   }

   boolean a() {
      return this.g && this.r == 0L;
   }

   void b() {
      if (this.g && this.r == 0L) {
         this.r = System.nanoTime();
      }

      this.e.a(null);
   }

   void a(int var1, int var2, bx var3) {
      this.g = true;
      this.r = 0L;
      this.p = System.nanoTime();
      this.i = var1;
      this.j = var2;
      this.a(var3);
   }

   private void a(bx var1) {
      if (this.h == null) {
         this.o = this.n;
      }

      this.h = var1;
      this.q = System.nanoTime();
      this.n = var1 == null ? this.o : 0.0;
      this.e.a(null);
      this.f.clear();
      if (var1 != null) {
         for (fc var3 : var1.D) {
            this.f.add(nx.m.a(this.e, var3));
         }

         this.f.add(nx.m.a(this.e, var1.C));
      }
   }

   private static List<bx> c() {
      ArrayList var0 = new ArrayList();

      for (cn var2 : co.a) {
         if (var2 instanceof bx var3) {
            var0.add(var3);
         }
      }

      return var0;
   }

   private int d() {
      if (this.h == null) {
         return c().size() * 14 + 4;
      } else {
         int var1 = 34;

         for (m var3 : this.f) {
            var1 += var3.a() + 3;
         }

         return var1;
      }
   }

   boolean a(double var1, double var3) {
      return this.a() && nx.p.a(var1, var3, this.i, this.j, 172, this.k);
   }

   void a(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5) {
      if (this.g) {
         float var6 = this.r == 0L ? 1.0F : 1.0F - a(this.r, 170.0F);
         if (this.r != 0L && var6 <= 0.0F) {
            this.g = false;
            this.r = 0L;
         } else {
            float var7 = Math.min(a(this.p, 280.0F), var6);
            nx.p.c();
            Font var8 = ef.a();
            this.l = var4;
            this.m = var5;
            int var9 = this.d();
            this.k = Math.min(18 + var9, var5 - 8);
            this.i = Math.max(4, Math.min(var4 - 172 - 4, this.i));
            this.j = Math.max(4, Math.min(var5 - this.k - 4, this.j));
            this.n = Math.max(0.0, Math.min((double)Math.max(0, var9 - (this.k - 18)), this.n));
            int var10 = this.k;
            this.k = Math.max(Math.min(var10, 20), Math.round(var10 * var7));
            eq.a(var1, 0.0F, 0.0F, 1.0F);
            eq.b(var1);
            eq.a(var1, this.i, this.j, this.i + 172, this.j + this.k, 5, -233696231);
            nx.p.a(var1, this.i, this.j, this.i + 172, this.j + this.k, nx.p.c);
            boolean var11 = this.h != null && nx.p.a(var2, var3, this.i, this.j, 172, 18);
            var1.text(var8, ef.a(this.h == null ? "Widgety HUD" : "‹ " + this.h.y), this.i + 7, this.j + 5, var11 ? nx.p.d() : nx.p.h, false);
            if (this.h == null) {
               var1.text(var8, "PPM: ustawienia", this.i + 172 - 7 - var8.width("PPM: ustawienia"), this.j + 5, nx.p.j, false);
            }

            var1.fill(this.i + 7, this.j + 18 - 2, this.i + 172 - 7, this.j + 18 - 1, nx.p.e);
            boolean var12 = nx.p.a(var2, var3, this.i, this.j + 18, 172, this.k - 18);
            int var13 = var12 ? var2 : Integer.MIN_VALUE;
            int var14 = var12 ? var3 : Integer.MIN_VALUE;
            var1.enableScissor(this.i, this.j + 18, this.i + 172, this.j + this.k - 2);
            int var15 = this.j + 18 - (int)this.n;
            if (this.h == null) {
               int var16 = 0;

               for (bx var18 : c()) {
                  this.a(var1, var8, var15, var18.y, var18.p(), var13, var14, this.a(var16++));
                  var15 += 14;
               }
            } else {
               this.a(var1, var8, var15, "Włączony", this.h.p(), var13, var14, this.a(0));
               var15 += 17;
               int var20 = 1;

               for (m var25 : this.f) {
                  var25.a(var1, var8, this.i + 7 - this.a(var20++), var15, 158, var13, var14);
                  var15 += var25.a() + 3;
               }

               boolean var23 = nx.p.a(var13, var14, this.i + 3, var15, 166, 14);
               var1.text(var8, "Wróć na domyślne miejsce", this.i + 7, var15 + 3, var23 ? nx.p.d() : nx.p.j, false);
            }

            var1.disableScissor();
            if (var9 > this.k - 18 && var7 >= 1.0F) {
               int var21 = this.k - 18 - 4;
               int var24 = Math.max(12, var21 * var21 / var9);
               int var26 = this.j + 18 + (int)((var21 - var24) * (this.n / Math.max(1, var9 - (this.k - 18))));
               eq.a(var1, this.i + 172 - 4, var26, this.i + 172 - 2, var26 + var24, 1, nx.p.a(144));
            }

            eq.a(var1);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, int var3, String var4, boolean var5, int var6, int var7, int var8) {
      boolean var9 = nx.p.a(var6, var7, this.i + 3, var3, 166, 14);
      if (var9) {
         eq.a(var1, this.i + 3, var3, this.i + 172 - 3, var3 + 14, 3, nx.p.g);
      }

      var1.text(var2, var4, this.i + 7 - var8, var3 + 3, !var5 && !var9 ? nx.p.i : nx.p.h, false);
      nx.p.a(var1, this.i + 172 - 7 - 16 - var8, var3 + 3, var5);
   }

   boolean a(double var1, double var3, int var5) {
      if (!this.a()) {
         return false;
      } else if (!this.a(var1, var3)) {
         this.b();
         return false;
      } else {
         this.e.a(null);
         if (nx.p.a(var1, var3, this.i, this.j, 172, 18)) {
            if (this.h != null) {
               this.a(null);
            }

            return true;
         } else {
            int var6 = this.j + 18 - (int)this.n;
            if (this.h == null) {
               int var9 = (int)Math.floor((var3 - var6) / 14.0);
               List var10 = c();
               if (var9 >= 0 && var9 < var10.size()) {
                  if (var5 == 1) {
                     this.a((bx)var10.get(var9));
                  } else {
                     this.b((bx)var10.get(var9));
                  }

                  return true;
               } else {
                  return true;
               }
            } else if (nx.p.a(var1, var3, this.i, var6, 172, 14)) {
               this.b(this.h);
               return true;
            } else {
               for (m var8 : this.f) {
                  if (var8.a(var1, var3, var5)) {
                     return true;
                  }
               }

               if (nx.p.a(var1, var3, this.i, this.j + 18 - (int)this.n + this.d() - 14 - 3, 172, 14)) {
                  this.h.h();
               }

               return true;
            }
         }
      }
   }

   private void b(bx var1) {
      boolean var2 = !var1.p();
      if (var2 && var1.g()) {
         this.c(var1);
      }

      var1.a_(var2);
      nx.a.b();
   }

   private void c(bx var1) {
      int var2 = var1.j();
      int var3 = var1.k();
      int var4 = var1.a(this.l);
      int var5 = var1.b(this.m);

      for (int var9 : new int[]{var4, 0, this.l - var2}) {
         for (int var10 = 0; var10 < this.m * 2; var10++) {
            int var11 = var5 + (var10 % 2 == 0 ? var10 / 2 : -(var10 + 1) / 2);
            if (var11 >= 0 && var11 + var3 <= this.m && this.a(var1, var9, var11, var2, var3)) {
               if (var9 != var4 || var10 != 0) {
                  var1.a(var9, var11, this.l, this.m);
               }

               return;
            }
         }
      }
   }

   private boolean a(bx var1, int var2, int var3, int var4, int var5) {
      if (var2 < this.l / 2 + 95 && var2 + var4 > this.l / 2 - 95 && var3 + var5 > this.m - 52) {
         return false;
      } else {
         for (bx var7 : c()) {
            if (var7 != var1 && var7.p()) {
               int var8 = var7.a(this.l);
               int var9 = var7.b(this.m);
               if (var2 < var8 + var7.j() + 2 && var8 < var2 + var4 + 2 && var3 < var9 + var7.k() + 2 && var9 < var3 + var5 + 2) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   boolean a(double var1, double var3, double var5) {
      if (!this.a(var1, var3)) {
         return false;
      } else {
         this.n -= var5 * 14.0;
         return true;
      }
   }
}
