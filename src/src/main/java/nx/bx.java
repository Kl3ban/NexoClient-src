package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public abstract class bx extends cn {
   public final fb h = this.a(new fb("Skala", 1.0, 0.5, 2.5, 0.05, "x"));
   private final double a;
   private final double b;
   public double i;
   public double j;

   protected bx(String var1, String var2, String var3, int var4, boolean var5, double var6, double var8) {
      super(var1, var2, var3, ar.e, var4, var5);
      this.a = var6;
      this.b = var8;
      this.i = var6;
      this.j = var8;
   }

   public boolean g() {
      return this.i == this.a && this.j == this.b;
   }

   public void h() {
      this.i = this.a;
      this.j = this.b;
   }

   public abstract int e();

   public abstract int f();

   protected abstract void a(GuiGraphicsExtractor var1, float var2, boolean var3);

   public float i() {
      return this.h.d().floatValue();
   }

   public int j() {
      float var1 = ef.a(this.i());

      int var2;
      try {
         var2 = Math.round(this.e() * this.i());
      } finally {
         ef.a(var1);
      }

      return var2;
   }

   public int k() {
      return Math.round(this.f() * this.i());
   }

   public int a(int var1) {
      return (int)Math.round(Math.max(0, var1 - this.j()) * this.i);
   }

   public int b(int var1) {
      return (int)Math.round(Math.max(0, var1 - this.k()) * this.j);
   }

   public void a(int var1, int var2, int var3, int var4) {
      int var5 = Math.max(1, var3 - this.j());
      int var6 = Math.max(1, var4 - this.k());
      this.i = Math.max(0.0, Math.min(1.0, (double)var1 / var5));
      this.j = Math.max(0.0, Math.min(1.0, (double)var2 / var6));
   }

   public boolean l() {
      return this.i > 0.5;
   }

   @Override
   public final void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (!var3.gui.hud.isHidden() && !(var3.gui.screen() instanceof g)) {
         this.b(var1, var2, false);
      }
   }

   public boolean d() {
      return true;
   }

   public void b(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (var3 || !bv.a() || this.d()) {
         float[] var4 = var3 ? null : bv.a(this, var1.guiWidth(), var1.guiHeight());
         float var5 = var4 != null ? var4[0] : this.a(var1.guiWidth());
         float var6 = var4 != null ? var4[1] : this.b(var1.guiHeight());
         float var7 = var4 != null ? var4[2] : this.i();
         float var8 = Minecraft.getInstance().getWindow().getGuiScale();
         var5 = Math.round(var5 * var8) / var8;
         var6 = Math.round(var6 * var8) / var8;
         eq.a(var1, var5, var6, var7);
         float var9 = ef.a(var7);

         try {
            this.a(var1, var2, var3);
         } finally {
            ef.a(var9);
         }

         eq.a(var1);
      }
   }
}
