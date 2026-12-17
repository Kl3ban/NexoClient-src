package nx;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.DoubleConsumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class c extends Screen implements n {
   private static final int a = 100;
   private static final int b = 18;
   private static final int c = 6;
   private static final int d = 3;
   private static final int e = 360;
   private static final int f = 240;
   private static final int g = -4956929;
   private static final float h = 280.0F;
   private static final float i = 320.0F;
   private static final float j = 26.0F;
   private static final float k = 180.0F;
   private static ar l;
   private static c.b m = c.b.a;
   static final Map<cn, Boolean> n = new HashMap<>();
   private final Map<cn, c.a> o = new HashMap<>();
   private final List<c.a> p = new ArrayList<>();
   private final o q = new o("Szukaj...", 24, nx.o.b());
   private final l r = new l(this);
   private final e s = new e(this);
   private final q t = new q(this);
   private final d u = new d(this);
   private final k v = new k(this);
   private long w;
   private long x;
   private int y;
   private int z;
   private int A;
   private int B;
   private int C;
   private int D;
   private int E;
   private int F;
   private int G;
   private int H;
   private int I;
   private double J;
   private int K;
   private int L;
   private float M = 1.0F;
   private int N;
   private int O;
   cn P;
   private cn Q;
   private final List<m> R = new ArrayList<>();
   private long S;
   private long T;
   private double U;
   private int V;
   private int W;
   private int X;
   private int Y;
   private int Z;
   private boolean aa;
   private boolean ab;
   private double ac;
   private double ad;
   private double ae;
   private double af;
   private o ag;
   private DoubleConsumer ah;
   private ez ai;
   private List<Component> aj;
   private static final float ak = 230.0F;

   public c() {
      super(Component.literal("Nexo"));
   }

   @Override
   protected void init() {
      this.d();
      if (this.w == 0L) {
         m = c.b.a;
         l = null;
         this.w = System.nanoTime();
         this.x = this.w + 90000000L;
      }
   }

   static float a(long var0, float var2) {
      if (!co.aJ.e.b()) {
         return 1.0F;
      } else {
         float var3 = Math.max(0.0F, Math.min(1.0F, (float)(System.nanoTime() - var0) / 1000000.0F / var2));
         return 1.0F - (1.0F - var3) * (1.0F - var3) * (1.0F - var3);
      }
   }

   private int a(int var1, int var2) {
      float var3 = a(this.x + (long)(Math.min(var1, 12) * 26.0F * 1000000.0F), 320.0F);
      return Math.round((1.0F - var3) * var2);
   }

   private void a(c.b var1, ar var2) {
      if (m != var1 || l != var2 || this.b()) {
         this.x = System.nanoTime();
      }

      m = var1;
      l = var2;
   }

   private String a() {
      return this.q.c;
   }

   private boolean b() {
      return m == c.b.a && !this.a().isEmpty();
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      nx.p.c();
      super.extractRenderState(var1, var2, var3, var4);
      this.aj = null;
      this.d();
      eq.a(var1, 0.0F, 0.0F, this.M);
      var2 = (int)Math.floor(var2 / this.M);
      var3 = (int)Math.floor(var3 / this.M);
      this.C = this.y + Math.round((1.0F - a(this.w, 280.0F)) * (this.O - this.y));
      this.G = this.C + 30;
      Font var7 = ef.a();
      nx.p.a(var1, this.B, this.C, this.B + this.D, this.C + this.E, nx.p.a);
      nx.p.a(var1, this.B, this.C, this.B + 100, this.C + this.E, nx.p.b);
      this.a(var1);
      this.b(var1, var7, var2, var3);
      this.a(var1, var7);
      this.d(var1, var7, var2, var3);
      switch (m) {
         case a:
            this.c(var1, var7, var2, var3);
            break;
         case b:
            this.a(var1, var7, this.r, var2, var3);
            break;
         case c:
            this.a(var1, var7, this.s, var2, var3);
            break;
         case d:
            this.a(var1, var7, this.t, var2, var3);
            break;
         case e:
            this.a(var1, var7, this.v, var2, var3);
            break;
         case f:
            this.a(var1, var7, this.u, var2, var3);
      }

      this.e(var1, var7, var2, var3);
      this.c(var1, var2, var3);
      this.a(var1, var2, var3);
      if (this.ai != null) {
         var1.centeredText(var7, "Wciśnij klawisz lub przycisk myszy  •  ESC / DEL = brak", this.N / 2, Math.max(2, this.C - 12), -171);
      }

      eq.a(var1);
      if (this.aj != null && this.ah == null && this.ai == null) {
         if (nx.p.a()) {
            this.a(var1, var7, var2, var3);
         } else {
            var1.setComponentTooltipForNextFrame(var7, this.aj, var2, var3);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, f var3, int var4, int var5) {
      int var6 = this.a(0, this.H + 10);
      if (var6 == 0) {
         var3.b(var1, var2, this.F, this.G, this.H, this.I, var4, var5);
      } else {
         var1.enableScissor(this.B + 100 + 1, this.G, this.B + this.D, this.G + this.I);
         var3.b(var1, var2, this.F - var6, this.G, this.H, this.I, var4, var5);
         var1.disableScissor();
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
      int var5 = 0;

      for (Component var7 : this.aj) {
         var5 = Math.max(var5, var2.width(var7));
      }

      int var10 = this.aj.size() * 11 + 9;
      int var11 = Math.max(4, Math.min(var3 + 10, this.width - var5 - 18));
      int var8 = var4 + 14 + var10 > this.height ? var4 - var10 - 6 : var4 + 14;
      ek.a(var1, var11, var8, var11 + var5 + 14, var8 + var10, 8.0F, -670034142, nx.p.d(), 0, 255);

      for (int var9 = 0; var9 < this.aj.size(); var9++) {
         var1.text(var2, this.aj.get(var9), var11 + 7, var8 + 6 + var9 * 11, nx.p.h, false);
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, ej var3, String var4, int var5, boolean var6, int var7, int var8, String var9) {
      boolean var10 = nx.p.a(var7, var8, this.B + 4, var5, 92, this.A);
      int var11 = var5 + this.A;
      int var12 = var5 + (this.A - 16) / 2;
      if (var6) {
         eq.a(var1, this.B + 4, var5, this.B + 100 - 4, var11, 983580927);
         eq.a(var1, this.B + 6, var12 + 4, this.B + 8, var12 + 12, 1, -4956929);
      } else if (var10) {
         eq.a(var1, this.B + 4, var5, this.B + 100 - 4, var11, nx.p.g);
      }

      int var13 = var6 ? -4956929 : (var10 ? nx.p.h : nx.p.i);
      var3.a(var1, this.B + 11, var12 + 3, var13);
      var1.text(var2, var4, this.B + 26, var12 + 4, var6 ? nx.p.h : var13, false);
      if (var9 != null) {
         int var14 = var2.width(var9) + 6;
         eq.a(var1, this.B + 100 - 8 - var14, var12 + 3, this.B + 100 - 8, var12 + 13, nx.p.d());
         var1.text(var2, var9, this.B + 100 - 5 - var14, var12 + 4, -16052976, false);
      }
   }

   private void b(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
      el.a(var1, this.B + 8, this.C + 7, 18);
      var1.text(var2, ef.a("Nexo"), this.B + 30, this.C + 9, nx.p.h, false);
      var1.text(var2, "client", this.B + 30, this.C + 18, -4956929, false);
      int var5 = this.C + 36;
      this.a(var1, var2, ej.e, "Wszystkie", var5, m == c.b.a && l == null && !this.b(), var3, var4, null);
      var5 += this.z;

      for (ar var9 : ar.values()) {
         if (var9 != ar.e) {
            this.a(var1, var2, var9.h, var9.g, var5, m == c.b.a && var9 == l && !this.b(), var3, var4, null);
            var5 += this.z;
         }
      }

      var5 += 4;
      var1.fill(this.B + 10, var5 - 3, this.B + 100 - 10, var5 - 2, nx.p.e);
      int var16 = ea.f().size();
      this.a(var1, var2, ej.g, "Party", var5, m == c.b.b, var3, var4, var16 > 0 ? String.valueOf(var16) : null);
      var5 += this.z;
      this.a(var1, var2, ej.b, "Znajomi", var5, m == c.b.c, var3, var4, null);
      var5 += this.z;
      this.a(var1, var2, ej.h, "Waypoints", var5, m == c.b.d, var3, var4, null);
      var5 += this.z;
      this.a(var1, var2, ej.j, "Makra", var5, m == c.b.e, var3, var4, null);
      var5 += this.z;
      this.a(var1, var2, ej.i, "Configi", var5, m == c.b.f, var3, var4, null);
      int var17 = this.C + this.E - 24;
      this.b(var1, var5 + this.A + 8, var17 - 7);
      boolean var18 = nx.p.a(var3, var4, this.B + 6, var17, 88, 16);
      eq.a(var1, this.B + 6, var17, this.B + 100 - 6, var17 + 16, var18 ? 1621115135 : 714813695);
      var1.centeredText(var2, "HUD Editor", this.B + 50, var17 + 4, var18 ? -1 : nx.p.i);
   }

   private void a(GuiGraphicsExtractor var1, Font var2) {
      String var3 = switch (m) {
         case b -> ea.a() ? "Party " + ea.b() : "Party";
         case c -> "Znajomi";
         case d -> "Waypoints";
         case e -> "Makra";
         case f -> "Configi";
         default -> this.b() ? "Wyniki wyszukiwania" : (l == null ? "Wszystkie moduły" : l.g);
      };
      var1.text(var2, ef.a(var3), this.F + 2, this.C + 11, nx.p.h, false);
      if (m == c.b.a) {
         String var4 = nx.b.a("LPM: wł/wył");
         String var5 = nx.b.a(co.aJ.n.b() ? "PPM: ustawienia" : "PPM: zwiń");
         int var6 = this.F + 2 + var2.width(ef.a(var3)) + 12;
         float var7 = Math.min(0.8F, (float)(this.e() - 8 - var6) / Math.max(1, Math.max(var2.width(var4), var2.width(var5))));
         if (var7 >= 0.55F) {
            float var8 = 9.0F * var7 + 1.0F;
            float var9 = this.C + 15.5F - var8;
            eq.a(var1, var6, var9, var7);
            var1.text(var2, var4, 0, 0, nx.p.i, false);
            eq.a(var1);
            eq.a(var1, var6, var9 + var8, var7);
            var1.text(var2, var5, 0, 0, nx.p.i, false);
            eq.a(var1);
         }
      }

      if (m == c.b.a) {
         int var10 = this.B + this.D - 8 - 120;
         this.q.a(var1, var2, var10, this.C + 7, 120, 15);
      }
   }

   private List<cn> c() {
      if (!this.b() && l == null) {
         ArrayList var8 = new ArrayList();

         for (ar var5 : ar.values()) {
            if (var5 != ar.e) {
               for (cn var7 : co.a(var5)) {
                  if (var7 != co.at) {
                     var8.add(var7);
                  }
               }
            }
         }

         return var8;
      } else if (!this.b()) {
         return co.a(l).stream().filter(var0 -> var0 != co.at).toList();
      } else {
         String var1 = this.a().toLowerCase(Locale.ROOT);
         return co.a.stream().filter(var1x -> var1x.y.toLowerCase(Locale.ROOT).contains(var1)).toList();
      }
   }

   private void c(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
      this.p.clear();
      List var5 = this.c();
      int var6 = Math.max(1, Math.min(4, (this.H + 6) / 186));
      int var7 = (this.H - 6 * (var6 - 1)) / var6;
      int[] var8 = new int[var6];

      for (cn var10 : var5) {
         c.a var11 = this.o.computeIfAbsent(var10, var1x -> new c.a(this, var1x));
         int var12 = 0;

         for (int var13 = 1; var13 < var6; var13++) {
            if (var8[var13] < var8[var12]) {
               var12 = var13;
            }
         }

         var11.a = this.F + var12 * (var7 + 6);
         var11.b = var8[var12];
         var11.c = var7;
         var8[var12] += var11.b() + 6;
         this.p.add(var11);
      }

      int var18 = 0;

      for (int var25 : var8) {
         var18 = Math.max(var18, var25);
      }

      this.K = Math.max(0, var18 - 6 - this.I);
      this.J = Math.max(0.0, Math.min((double)this.K, this.J));
      if (var5.isEmpty()) {
         var1.centeredText(var2, "Brak modułów", this.F + this.H / 2, this.G + 20, nx.p.j);
      } else {
         boolean var20 = nx.p.a(var3, var4, this.F, this.G, this.H, this.I);
         int var22 = var20 ? var3 : Integer.MIN_VALUE;
         int var24 = var20 ? var4 : Integer.MIN_VALUE;
         boolean var26 = this.a(this.p.size(), 100) > 0;
         var1.enableScissor(var26 ? this.B + 100 + 1 : this.F, this.G, this.F + this.H, this.G + this.I);
         int var14 = 0;

         for (c.a var16 : this.p) {
            int var17 = this.G + var16.b - (int)this.J;
            if (var17 <= this.G + this.I && var17 + var16.b() >= this.G) {
               var16.d = true;
               var16.a(var1, var2, var16.a - this.a(var14++ / var6 * var6, this.H + 10), var17, var26 ? Integer.MIN_VALUE : var22, var24);
            } else {
               var16.d = false;
            }
         }

         var1.disableScissor();
         if (this.K > 0) {
            int var27 = this.I + this.K;
            int var28 = Math.max(16, this.I * this.I / var27);
            int var29 = this.G + (int)((this.I - var28) * (this.J / this.K));
            eq.a(var1, this.B + this.D - 5, var29, this.B + this.D - 2, var29 + var28, 2, nx.p.a(144));
         }
      }
   }

   @Override
   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (co.aJ.j.b() || this.minecraft == null || this.minecraft.level == null) {
         if (nx.p.a()) {
            var1.fill(0, 0, this.width, this.height, this.minecraft != null && this.minecraft.level != null ? 604309518 : -1877994464);
         } else if (this.minecraft != null && this.minecraft.level != null) {
            var1.fill(0, 0, this.width, this.height, 1073741824);
         } else {
            super.extractBackground(var1, var2, var3, var4);
         }
      }
   }

   private void d() {
      int var1 = bv.a(this.height);
      this.M = (float)Math.max(0.5, Math.min(co.aJ.m.d() / 100.0, Math.min((this.width - 16) / 360.0, (this.height - 16 - var1) / 240.0)));
      this.N = Math.round(this.width / this.M);
      this.O = Math.round(this.height / this.M);
      int var2 = Math.round(var1 / this.M);
      this.D = Math.min(this.N - 16, Math.max(360, (int)Math.round(co.aJ.k.d())));
      this.E = Math.min(this.O - 16 - var2, Math.max(240, (int)Math.round(co.aJ.l.d())));
      this.X = (int)Math.round(co.aJ.o.d());
      int var3 = Math.round((this.X + 6) * this.f());
      double var4 = co.aJ.p.d();
      double var6 = co.aJ.q.d();
      this.B = var4 < 0.0 ? Math.max(4, (this.N - this.D - var3) / 2) : Math.max(4, Math.min(this.N - 4 - this.D - var3, (int)Math.round(var4)));
      this.C = this.y = var6 < 0.0 ? (this.O - var2 - this.E) / 2 : Math.max(4, Math.min(this.O - var2 - this.E - 4, (int)Math.round(var6)));
      bv.a(Math.round((this.y + this.E + 5) * this.M), this.height - 4);
      this.z = Math.min(19, (this.E - 82) / 11);
      this.A = Math.min(16, this.z);
      this.F = this.B + 100 + 8;
      this.G = this.C + 30;
      this.H = this.D - 100 - 16;
      this.I = this.E - 36;
   }

   private int a(double var1, double var3) {
      boolean var5 = var1 >= this.B + this.D - 12 && var1 <= this.B + this.D + 3 && var3 >= this.C + this.E - 12 && var3 <= this.C + this.E + 3;
      if (var5) {
         return 3;
      } else {
         boolean var6 = var1 >= this.B + this.D - 3 && var1 <= this.B + this.D + 3 && var3 >= this.C + 12 && var3 <= this.C + this.E;
         boolean var7 = var3 >= this.C + this.E - 3 && var3 <= this.C + this.E + 3 && var1 >= this.B + 100 && var1 <= this.B + this.D;
         return (var6 ? 1 : 0) | (var7 ? 2 : 0);
      }
   }

   private void b(double var1, double var3) {
      if ((this.L & 1) != 0) {
         co.aJ.k.a(Double.valueOf(Math.max(360.0, this.ae + var1 - this.ac)));
      }

      if ((this.L & 2) != 0) {
         co.aJ.l.a(Double.valueOf(Math.max(240.0, this.af + var3 - this.ad)));
      }

      this.d();
   }

   private void a(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var4 = this.L != 0 || this.a((double)var2, (double)var3) != 0;
      int var5 = var4 ? -4956929 : 1728053247;
      int var6 = this.B + this.D - 5;
      int var7 = this.C + this.E - 5;

      for (int var8 = 0; var8 < 3; var8++) {
         for (int var9 = 0; var9 < 3 - var8; var9++) {
            var1.fill(var6 - var8 * 3 - 1, var7 - var9 * 3 - 1, var6 - var8 * 3 + 1, var7 - var9 * 3 + 1, var5);
         }
      }
   }

   private static double a(double var0) {
      return var0 - Math.floor(var0);
   }

   private void a(GuiGraphicsExtractor var1) {
      boolean var2 = true;
      int var3 = this.B + (var2 ? 4 : 1);
      int var4 = this.C + (var2 ? 4 : 1);
      int var5 = this.B + 100 - 1;
      int var6 = this.C + this.E - (var2 ? 4 : 1);
      int var7 = var4 + 8;
      int var8 = var6 - 8;
      eq.a(var1, var3, var7, 1312294, var3, var8, 1245317752, var5, var8, 1245317752, var5, var7, 1312294);
      int var9 = (var7 + var8) / 2;
      eq.a(var1, var5 - 1, var7 + 6, 11820287, var5 - 1, var9, -1061921537, var5, var9, -1061921537, var5, var7 + 6, 11820287);
      eq.a(var1, var5 - 1, var9, -1061921537, var5 - 1, var8 - 6, 11820287, var5, var8 - 6, 11820287, var5, var9, -1061921537);
      eq.a(var1, var5 - 5, var9 - 40, 11820287, var5 - 5, var9 + 40, 11820287, var5 - 1, var9 + 40, 817126655, var5 - 1, var9 - 40, 817126655);
      if (co.aJ.e.b()) {
         double var11 = System.nanoTime() / 1.0E9;
         int var13 = var8 - var7 - 8;

         for (int var14 = 0; var14 < 16; var14++) {
            double var15 = a(Math.sin(var14 * 12.9898) * 43758.5453);
            double var17 = a(Math.sin(var14 * 78.233) * 12543.123);
            double var19 = a(Math.sin(var14 * 39.425) * 24634.634);
            double var21 = a(Math.sin(var14 * 93.989) * 31415.927);
            double var23 = a(var11 * (0.025 + 0.05 * var17) + var19);
            int var25 = var21 > 0.65 ? 3 : 2;
            int var26 = (int)Math.round(var3 + 4 + var15 * (var5 - var3 - 12) + Math.sin(var11 * 0.8 + var14) * 2.0);
            int var27 = (int)Math.round(var8 - 4 - var23 * var13);
            int var28 = (int)Math.round(Math.sin(Math.PI * var23) * (60.0 + 90.0 * var21));
            if (var28 >= 6) {
               var1.fill(var26, var27, var26 + var25, var27 + var25, var28 << 24 | (var17 > 0.5 ? 10170623 : 13073919));
            }
         }
      }
   }

   private void b(GuiGraphicsExtractor var1, int var2, int var3) {
      int var4 = Math.min(82, var3 - var2);
      if (var4 >= 34) {
         int var5 = this.B + (100 - var4) / 2 + 2;
         int var6 = var3 - var4;
         float var7 = co.aJ.e.b() ? 0.5F + 0.5F * (float)Math.sin(System.nanoTime() / 1.0E9 * 2.0) : 0.6F;

         for (int var8 = 5; var8 >= 1; var8--) {
            int var9 = Math.round((7.0F + 9.0F * var7) * (6 - var8) / 5.0F);
            var1.fill(var5 - var8 * 2, var6 - var8 * 2, var5 + var4 + var8 * 2, var6 + var4 + var8 * 2, var9 << 24 | 9055202);
         }

         el.a(var1, var5, var6, var4);
         int var10 = Math.round(110.0F + 110.0F * var7) << 24 | 11820287;
         var1.fill(var5 - 1, var6 - 1, var5 + var4 + 1, var6, var10);
         var1.fill(var5 - 1, var6 + var4, var5 + var4 + 1, var6 + var4 + 1, var10);
         var1.fill(var5 - 1, var6, var5, var6 + var4, var10);
         var1.fill(var5 + var4, var6, var5 + var4 + 1, var6 + var4, var10);
      }
   }

   private int e() {
      return this.B + this.D - 8 - 58 - (m == c.b.a ? 126 : 0);
   }

   private void d(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
      int var5 = this.e();
      int var6 = this.C + 7;
      boolean var7 = nx.p.a(var3, var4, var5, var6, 15, 15);
      boolean var8 = nx.p.a(var3, var4, var5 + 43, var6, 15, 15);
      eq.a(var1, var5, var6, var5 + 15, var6 + 15, 4, var7 ? nx.p.a(96) : nx.p.f);
      eq.a(var1, var5 + 43, var6, var5 + 58, var6 + 15, 4, var8 ? nx.p.a(96) : nx.p.f);
      var1.centeredText(var2, "-", var5 + 8, var6 + 4, nx.p.h);
      var1.centeredText(var2, "+", var5 + 51, var6 + 4, nx.p.h);
      var1.centeredText(var2, Math.round(this.M * 100.0F) + "%", var5 + 29, var6 + 4, nx.p.i);
      if (nx.p.a(var3, var4, var5, var6, 58, 15)) {
         this.a("Rozmiar GUI", "§7LPM na - / +: mniejsze / większe  •  PPM: 100%", "§7Okno możesz też rozciągnąć za prawy dolny róg");
      }
   }

   private boolean a(double var1, double var3, int var5) {
      int var6 = this.e();
      int var7 = this.C + 7;
      if (!nx.p.a(var1, var3, var6, var7, 58, 15)) {
         return false;
      } else {
         double var8 = Math.round(this.M * 20.0F) * 5.0;
         if (var5 == 1) {
            var8 = 100.0;
         } else if (nx.p.a(var1, var3, var6, var7, 15, 15)) {
            var8 -= 10.0;
         } else {
            if (!nx.p.a(var1, var3, var6 + 43, var7, 15, 15)) {
               return true;
            }

            var8 += 10.0;
         }

         co.aJ.m.a(Double.valueOf(var8));
         this.d();
         nx.a.b();
         return true;
      }
   }

   private float f() {
      if (this.P != null) {
         return a(this.S, 230.0F);
      } else if (this.Q == null) {
         return 0.0F;
      } else {
         float var1 = 1.0F - a(this.T, 230.0F);
         if (var1 <= 0.001F) {
            this.Q = null;
         }

         return var1;
      }
   }

   void a(cn var1) {
      if (this.P == var1) {
         this.g();
      } else {
         if (this.P == null) {
            this.S = System.nanoTime();
         }

         this.P = var1;
         this.Q = null;
         this.U = 0.0;
         this.R.clear();

         for (fc var3 : var1.D) {
            m var4 = nx.m.a(this, var3);
            var4.a = var3.g;
            this.R.add(var4);
         }

         if (var1.C != null) {
            this.R.add(nx.m.a(this, var1.C));
         }
      }
   }

   private void g() {
      if (this.P != null) {
         this.Q = this.P;
         this.T = System.nanoTime();
         this.P = null;
         this.ah = null;
         this.ab = false;
      }
   }

   private static List<String> a(Font var0, String var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();
      String var5 = "";

      for (String var9 : var1.split(" ")) {
         String var10 = var5.isEmpty() ? var9 : var5 + " " + var9;
         if (var0.width(var10) > var2 && !var5.isEmpty()) {
            var4.add(var5);
            var5 = var9;
            if (var4.size() == var3) {
               return var4;
            }
         } else {
            var5 = var10;
         }
      }

      if (!var5.isEmpty()) {
         var4.add(var5);
      }

      return var4;
   }

   private void e(GuiGraphicsExtractor var1, Font var2, int var3, int var4) {
      float var5 = this.f();
      cn var6 = this.P != null ? this.P : this.Q;
      if (var6 != null && !(var5 <= 0.0F)) {
         this.W = Math.min(this.B + this.D + 6, this.N - 4 - this.X);
         int var7 = this.W - Math.round((1.0F - var5) * 30.0F);
         var1.enableScissor(Math.max(this.B + this.D, var7 - 4), this.C - 4, var7 + Math.round((this.X + 8) * var5), this.C + this.E + 4);
         nx.p.a(var1, var7, this.C, var7 + this.X, this.C + this.E, nx.p.a);
         boolean var8 = this.P != null && var5 >= 0.99F;
         int var9 = var8 ? var3 : Integer.MIN_VALUE;
         int var10 = var8 ? var4 : Integer.MIN_VALUE;
         boolean var11 = var6.b_() && var6.p();
         var1.text(var2, ef.a(nx.m.a(var2, var6.y, this.X - 66)), var7 + 10, this.C + 10, nx.p.h, false);
         if (var6.b_()) {
            nx.p.a(var1, var7 + this.X - 44, this.C + 10, var11);
         }

         boolean var12 = nx.p.a(var9, var10, var7 + this.X - 20, this.C + 6, 14, 14);
         var1.text(var2, "✕", var7 + this.X - 16, this.C + 10, var12 ? -2072480 : nx.p.i, false);
         int var13 = this.C + 25;

         for (String var15 : a(var2, nx.b.a(var6.z), this.X - 20, 3)) {
            var1.text(var2, var15, var7 + 10, var13, nx.p.j, false);
            var13 += 10;
         }

         var1.fill(var7 + 8, var13 + 2, var7 + this.X - 8, var13 + 3, nx.p.e);
         this.Y = var13 + 7;
         this.Z = this.C + this.E - 8;
         int var23 = 0;

         for (m var16 : this.R) {
            if (var16.a.getAsBoolean()) {
               var23 += var16.a() + 3;
            }
         }

         this.V = Math.max(0, var23 - (this.Z - this.Y));
         this.U = Math.max(0.0, Math.min((double)this.V, this.U));
         boolean var25 = nx.p.a(var9, var10, var7, this.Y, this.X, this.Z - this.Y);
         var1.enableScissor(var7, this.Y, var7 + this.X, this.Z);
         int var26 = this.Y - (int)this.U;

         for (m var18 : this.R) {
            if (var18.a.getAsBoolean()) {
               var18.a(var1, var2, var7 + 10, var26, this.X - 20, var25 ? var9 : Integer.MIN_VALUE, var25 ? var10 : Integer.MIN_VALUE);
               var26 += var18.a() + 3;
            }
         }

         var1.disableScissor();
         if (this.V > 0) {
            int var27 = this.Z - this.Y;
            int var29 = Math.max(16, var27 * var27 / (var27 + this.V));
            int var19 = this.Y + (int)((var27 - var29) * (this.U / this.V));
            eq.a(var1, var7 + this.X - 5, var19, var7 + this.X - 2, var19 + var29, 1, nx.p.a(144));
         }

         boolean var28 = this.ab || var8 && this.c(var3, var4);
         int var30 = var7 + this.X - 5;
         int var31 = this.C + this.E - 5;
         int var20 = var28 ? -4956929 : 1728053247;

         for (int var21 = 0; var21 < 3; var21++) {
            for (int var22 = 0; var22 < 3 - var21; var22++) {
               var1.fill(var30 - var21 * 3 - 1, var31 - var22 * 3 - 1, var30 - var21 * 3 + 1, var31 - var22 * 3 + 1, var20);
            }
         }

         if (var28) {
            var1.fill(var7 + this.X - 1, this.C + 14, var7 + this.X + 1, this.C + this.E - 14, nx.p.a(160));
         }

         var1.disableScissor();
      }
   }

   private boolean c(double var1, double var3) {
      return this.P != null && var1 >= this.W + this.X - 4 && var1 <= this.W + this.X + 3 && var3 >= this.C + 10 && var3 <= this.C + this.E;
   }

   private boolean b(double var1, double var3, int var5) {
      if (this.P == null || this.f() < 0.99F) {
         return false;
      } else if (var5 == 0 && this.c(var1, var3)) {
         this.ab = true;
         this.ac = var1;
         this.ae = this.X;
         return true;
      } else if (!nx.p.a(var1, var3, this.W, this.C, this.X, this.E)) {
         return false;
      } else if (nx.p.a(var1, var3, this.W + this.X - 20, this.C + 6, 14, 14)) {
         this.g();
         return true;
      } else if (nx.p.a(var1, var3, this.W, this.C, this.X, 22)) {
         if (var5 == 0 && this.P.b_()) {
            this.P.o();
            nx.a.b();
         } else if (var5 == 1) {
            this.g();
         }

         return true;
      } else {
         if (nx.p.a(var1, var3, this.W, this.Y, this.X, this.Z - this.Y)) {
            for (m var7 : this.R) {
               if (var7.a.getAsBoolean() && var7.a(var1, var3, var5)) {
                  return true;
               }
            }
         }

         return true;
      }
   }

   private void c(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var4 = this.aa || this.d(var2, var3) && this.a((double)var2, (double)var3) == 0;
      int var5 = var4 ? -4956929 : 1358954495;
      int var6 = this.B + 100 + (this.D - 100) / 2;
      if (var4) {
         eq.a(var1, var6 - 16, this.C + 1, var6 + 16, this.C + 7, 3, 1084244223);
      }

      for (int var7 = -2; var7 <= 2; var7++) {
         var1.fill(var6 + var7 * 4 - 1, this.C + 3, var6 + var7 * 4 + 1, this.C + 5, var5);
      }
   }

   private boolean d(double var1, double var3) {
      int var5 = this.B + 100 + (this.D - 100) / 2;
      return nx.p.a(var1, var3, var5 - 16, this.C, 32, 9);
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = var1.x() / this.M;
      double var5 = var1.y() / this.M;
      int var7 = var1.button();
      if (this.ai != null) {
         this.a(Type.MOUSE.getOrCreate(var7));
         return true;
      } else {
         int var8 = this.a(var3, var5);
         if (var8 != 0 && var7 == 0) {
            this.L = var8;
            co.aJ.p.a(Double.valueOf((double)this.B));
            co.aJ.q.a(Double.valueOf((double)this.y));
            this.ac = var3;
            this.ad = var5;
            this.ae = this.D;
            this.af = this.E;
            return true;
         } else if (this.a(var3, var5, var7)) {
            return true;
         } else if (this.b(var3, var5, var7)) {
            return true;
         } else {
            this.a(null);
            if (m == c.b.a && nx.p.a(var3, var5, this.B + this.D - 8 - 120, this.C + 7, 120, 15)) {
               if (var7 == 1) {
                  this.q.c = "";
               }

               this.a(this.q);
               return true;
            } else {
               if (this.d(var3, var5)) {
                  if (var7 == 0) {
                     this.aa = true;
                     this.ac = var3 - this.B;
                     this.ad = var5 - this.C;
                     return true;
                  }

                  if (var7 == 1) {
                     co.aJ.p.a(Double.valueOf(-1.0));
                     co.aJ.q.a(Double.valueOf(-1.0));
                     this.d();
                     nx.a.b();
                     return true;
                  }
               }

               int var9 = this.C + 36;
               if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                  this.a(c.b.a, null);
                  this.q.c = "";
                  this.J = 0.0;
                  return true;
               } else {
                  var9 += this.z;

                  for (ar var13 : ar.values()) {
                     if (var13 != ar.e) {
                        if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                           this.a(c.b.a, var13);
                           this.q.c = "";
                           this.J = 0.0;
                           return true;
                        }

                        var9 += this.z;
                     }
                  }

                  var9 += 4;
                  if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                     this.a(c.b.b, l);
                     return true;
                  } else {
                     var9 += this.z;
                     if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                        this.a(c.b.c, l);
                        return true;
                     } else {
                        var9 += this.z;
                        if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                           this.a(c.b.d, l);
                           return true;
                        } else {
                           var9 += this.z;
                           if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                              this.a(c.b.e, l);
                              return true;
                           } else {
                              var9 += this.z;
                              if (nx.p.a(var3, var5, this.B + 4, var9, 92, this.A)) {
                                 this.a(c.b.f, l);
                                 return true;
                              } else if (nx.p.a(var3, var5, this.B + 6, this.C + this.E - 24, 88, 16)) {
                                 if (this.minecraft != null) {
                                    this.minecraft.gui.setScreen(new g(this));
                                 }

                                 return true;
                              } else {
                                 if (nx.p.a(var3, var5, this.F, this.G, this.H, this.I)) {
                                    switch (m) {
                                       case b:
                                          if (this.r.a(var3, var5, var7)) {
                                             return true;
                                          }
                                          break;
                                       case c:
                                          if (this.s.a(var3, var5, var7)) {
                                             return true;
                                          }
                                          break;
                                       case d:
                                          if (this.t.a(var3, var5, var7)) {
                                             return true;
                                          }
                                          break;
                                       case e:
                                          if (this.v.a(var3, var5, var7)) {
                                             return true;
                                          }
                                          break;
                                       case f:
                                          if (this.u.a(var3, var5, var7)) {
                                             return true;
                                          }
                                          break;
                                       default:
                                          for (c.a var21 : this.p) {
                                             if (var21.d && var21.a(var3, var5, var7)) {
                                                return true;
                                             }
                                          }
                                    }
                                 }

                                 return super.mouseClicked(var1, var2);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      var1 /= this.M;
      var3 /= this.M;
      if (m == c.b.b && this.r.a(var1, var3, var7)) {
         return true;
      } else if (m == c.b.c && this.s.a(var1, var3, var7)) {
         return true;
      } else if (m == c.b.d && this.t.a(var1, var3, var7)) {
         return true;
      } else if (m == c.b.f && this.u.a(var1, var3, var7)) {
         return true;
      } else if (m == c.b.e && this.v.a(var1, var3, var7)) {
         return true;
      } else if (this.P != null && nx.p.a(var1, var3, this.W, this.C, this.X, this.E)) {
         this.U = Math.max(0.0, Math.min((double)this.V, this.U - var7 * 16.0));
         return true;
      } else if (m == c.b.a && nx.p.a(var1, var3, this.F, this.G, this.H, this.I)) {
         this.J = Math.max(0.0, Math.min((double)this.K, this.J - var7 * 16.0));
         return true;
      } else {
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      double var6 = var1.x() / this.M;
      double var8 = var1.y() / this.M;
      int var10 = var1.button();
      if (this.L != 0) {
         this.b(var6, var8);
         return true;
      } else if (this.aa) {
         co.aJ.p.a(Double.valueOf(Math.max(0.0, var6 - this.ac)));
         co.aJ.q.a(Double.valueOf(Math.max(0.0, var8 - this.ad)));
         this.d();
         return true;
      } else if (this.ab) {
         co.aJ.o.a(Double.valueOf(this.ae + var6 - this.ac));
         this.d();
         return true;
      } else if (this.ah != null) {
         this.ah.accept(var6);
         return true;
      } else {
         return super.mouseDragged(var1, var2, var4);
      }
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      double var2 = var1.x() / this.M;
      double var4 = var1.y() / this.M;
      int var6 = var1.button();
      this.ah = null;
      if (this.L != 0 || this.aa || this.ab) {
         this.L = 0;
         this.aa = false;
         this.ab = false;
         nx.a.b();
      }

      return super.mouseReleased(var1);
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (this.ai == null) {
         if (this.ag != null) {
            if (this.ag == this.q && var2 == 259) {
               this.J = 0.0;
            }

            this.ag.a(var2, var4);
            if (!this.ag.d) {
               this.ag = null;
            }

            return true;
         } else if (var2 == 256 && this.P != null) {
            this.g();
            return true;
         } else if (co.aJ.B.matches(var1)) {
            this.onClose();
            return true;
         } else {
            return super.keyPressed(var1);
         }
      } else {
         boolean var5 = var2 == 256 || var2 == 261 || var2 == 259;
         this.a(var5 ? InputConstants.UNKNOWN : InputConstants.getKey(var1));
         return true;
      }
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      if (!var1.isAllowedChatCharacter()) {
         return super.charTyped(var1);
      } else {
         char var2 = (char)var1.codepoint();
         boolean var3 = false;
         if (this.ag != null) {
            if (this.ag == this.q) {
               this.J = 0.0;
            }

            return this.ag.a(var2);
         } else {
            return super.charTyped(var1);
         }
      }
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   @Override
   public void removed() {
      nx.a.b();
   }

   @Override
   public void a(o var1) {
      if (this.ag != null) {
         this.ag.d = false;
      }

      this.ag = var1;
      if (var1 != null) {
         var1.d = true;
      }
   }

   @Override
   public void a(DoubleConsumer var1, double var2) {
      this.ah = var1;
      var1.accept(var2);
   }

   @Override
   public void a(ez var1) {
      this.ai = var1;
   }

   @Override
   public boolean b(ez var1) {
      return this.ai == var1;
   }

   void a(String... var1) {
      this.aj = Arrays.stream(var1).map(var0 -> Component.literal(var0)).toList();
   }

   private void a(Key var1) {
      this.ai.d().setKey(var1);
      KeyMapping.resetMapping();
      if (this.minecraft != null) {
         this.minecraft.options.save();
      }

      this.ai = null;
   }

   static final class a {
      private final c e;
      private final cn f;
      private final List<m> g = new ArrayList<>();
      int a;
      int b;
      int c;
      boolean d;
      private int h;
      private int i;
      private long j;

      a(c var1, cn var2) {
         this.e = var1;
         this.f = var2;

         for (fc var4 : var2.D) {
            m var5 = nx.m.a(var1, var4);
            var5.a = var4.g;
            this.g.add(var5);
         }

         this.g.add(nx.m.a(var1, var2.C));
      }

      boolean a() {
         return co.aJ.n.b() ? true : nx.c.n.getOrDefault(this.f, true);
      }

      int b() {
         if (this.j == 0L) {
            return this.a() ? 18 : this.c();
         } else {
            float var1 = nx.c.a(this.j, 180.0F);
            if (var1 >= 1.0F) {
               this.j = 0L;
            }

            return 18 + Math.round((this.c() - 18) * (this.a() ? 1.0F - var1 : var1));
         }
      }

      private int c() {
         int var1 = 22;

         for (m var3 : this.g) {
            if (var3.a.getAsBoolean()) {
               var1 += var3.a() + 3;
            }
         }

         return var1 + 3;
      }

      void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6) {
         this.h = var3;
         this.i = var4;
         int var7 = this.b();
         boolean var8 = this.f.b_() && this.f.p();
         nx.p.a(var1, var3, var4, var3 + this.c, var4 + var7, var8 ? nx.p.d : nx.p.c);
         boolean var9 = nx.p.a(var5, var6, var3, var4, this.c, 18);
         if (var9) {
            eq.a(var1, var3, var4, var3 + this.c, var4 + 18, nx.p.g);
         }

         if (this.e.P == this.f) {
            eq.a(var1, var3, var4, var3 + this.c, var4 + 18, nx.p.a(56));
         }

         if (var8) {
            eq.a(var1, var3 + 2, var4 + 5, var3 + 4, var4 + 18 - 5, 1, nx.p.d());
         }

         String var10 = nx.m.a(var2, this.f.y, this.c - 14 - 22);
         var1.text(var2, var10, var3 + 7, var4 + 5, nx.p.h, false);
         if (this.f.b_()) {
            nx.p.a(var1, var3 + this.c - 7 - 16, var4 + 5, var8);
         }

         if (var7 > 18) {
            boolean var11 = var7 < this.c();
            if (var11) {
               var1.enableScissor(var3, var4, var3 + this.c, var4 + var7);
            }

            var1.fill(var3 + 7, var4 + 18, var3 + this.c - 7, var4 + 18 + 1, nx.p.e);
            int var12 = var4 + 18 + 4;

            for (m var14 : this.g) {
               if (var14.a.getAsBoolean()) {
                  var14.a(var1, var2, var3 + 7, var12, this.c - 14, var5, var6);
                  var12 += var14.a() + 3;
               }
            }

            if (var11) {
               var1.disableScissor();
            }
         }
      }

      boolean a(double var1, double var3, int var5) {
         if (!nx.p.a(var1, var3, this.h, this.i, this.c, this.b())) {
            return false;
         } else if (nx.p.a(var1, var3, this.h, this.i, this.c, 18)) {
            if (var5 == 0) {
               if (this.f.b_()) {
                  this.f.o();
                  nx.a.b();
               } else {
                  this.f.a_(this.e.minecraft);
               }
            } else if (var5 == 1) {
               if (co.aJ.n.b()) {
                  this.e.a(this.f);
               } else {
                  nx.c.n.put(this.f, !this.a());
                  this.j = System.nanoTime();
               }
            }

            return true;
         } else if (this.a()) {
            return true;
         } else {
            for (m var7 : this.g) {
               if (var7.a.getAsBoolean() && var7.a(var1, var3, var5)) {
                  return true;
               }
            }

            return true;
         }
      }
   }

   static enum b {
      a,
      b,
      c,
      d,
      e,
      f;
   }
}
