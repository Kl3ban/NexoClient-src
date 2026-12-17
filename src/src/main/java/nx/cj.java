package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

public class cj extends bx {
   private static final int e = 22;
   private static final int f = 16;
   public final ew a = this.a(new ew("Ikona", true));
   public final fe b = this.a(new fe("Napis", "Nexo Client", "Napis obok logo", 24, false));
   public final ew c = this.a(new ew("Napis tylko przy otwartym GUI", true));
   public final ew d = this.a(new ew("Tło", true));
   private float g = -1.0F;
   private long k;

   public cj() {
      super("logohud", "Logo", "Logo Nexo z napisem.", -1, false, 0.0, 0.0);
   }

   private static boolean q() {
      Minecraft var0 = Minecraft.getInstance();
      Screen var1 = var0.gui.screen();
      return var1 instanceof c || var1 instanceof g;
   }

   private float r() {
      if (!this.c.b()) {
         return 1.0F;
      } else {
         float var1 = Math.max(0.0F, this.g);
         return 1.0F - (1.0F - var1) * (1.0F - var1) * (1.0F - var1);
      }
   }

   private void c(boolean var1) {
      float var2 = this.c.b() && !var1 && !q() ? 0.0F : 1.0F;
      long var3 = System.nanoTime();
      float var5 = this.k == 0L ? 1.0F : Math.min(0.1F, (float)(var3 - this.k) / 1.0E9F);
      this.k = var3;
      if (this.g < 0.0F || co.aJ != null && !co.aJ.e.b()) {
         this.g = var2;
      }

      this.g = var2 > this.g ? Math.min(var2, this.g + var5 / 0.35F) : Math.max(var2, this.g - var5 / 0.25F);
   }

   private int s() {
      return this.b.d().isEmpty() ? 0 : ef.a(en.a(this.b.d())) + 6;
   }

   @Override
   public int e() {
      int var1 = Math.round(this.s() * this.r());
      return !this.a.b() ? Math.max(20, 6 + var1) : Math.max(20, 22 + (var1 > 2 ? 4 + var1 : 6));
   }

   @Override
   public int f() {
      return 22;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (!by.a(Minecraft.getInstance(), var3)) {
         this.c(var3);
         int var4 = this.e();
         if (this.d.b()) {
            en.c(var1, 0, 0, var4, 22);
         }

         int var5 = this.a.b() ? 6 : 6;
         if (this.a.b()) {
            el.a(var1, var5, 3, 16);
            var5 += 20;
         }

         float var6 = this.r();
         int var7 = Math.round(255.0F * var6 * var6);
         if (!this.b.d().isEmpty() && var7 >= 10) {
            var1.enableScissor(var5 - 1, 0, var4 - 2, 22);
            ef.a(var1, en.a(this.b.d()), (double)(var5 - Math.round((1.0F - var6) * 10.0F)), 7.0, var7 << 24 | en.a() & 16777215);
            var1.disableScissor();
         }
      }
   }
}
