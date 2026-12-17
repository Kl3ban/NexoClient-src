package nx;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class q extends f {
   private static final int b = 18;
   private final o c = new o("Nazwa waypointa (puste = Quick N)", 32, o.b());
   private int d;
   private int[] e;

   q(c var1) {
      super(var1);
      this.c.e = var1x -> this.a();
   }

   private void a() {
      fg.a(this.c.c, fg.f());
      this.c.c = "";
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      Minecraft var9 = Minecraft.getInstance();
      if (var9.player != null && var9.level != null) {
         boolean var10 = ea.a();
         int var11 = var10 ? 64 : 0;
         this.a(var1, var2, this.c, var3, var4, var5 - 90 - var11, 16);
         this.a(var1, var2, "Dodaj tutaj", var3 + var5 - 86 - var11, var4, 82, 16, var7, var8, true, this::a);
         if (var10) {
            boolean var12 = co.Q.c.b();
            int var13 = var3 + var5 - var11 + 4;
            p.b(var1, var13, var4 + 4, var12);
            var1.text(var2, "Party", var13 + 12, var4 + 4, var12 ? p.h : p.i, false);
            this.a(var13, var4, var11 - 4, 16, () -> co.Q.c.c());
         }

         String var32 = "Serwer: " + fg.a();
         var1.text(var2, var2.plainSubstrByWidth(var32, var5), var3 + 2, var4 + 22, p.j, false);
         String var33 = fg.b();
         double var14 = var9.player.getX();
         double var16 = var9.player.getY();
         double var18 = var9.player.getZ();
         List var20 = fg.c()
            .stream()
            .sorted(Comparator.<ff, Boolean>comparing(var1x -> !var1x.g().equals(var33)).thenComparingDouble(var6x -> var6x.a(var14, var16, var18)))
            .toList();
         int var21 = var4 + 34;
         int var22 = var6 - 34;
         this.e = new int[]{var3, var21, var5, var22};
         if (var20.isEmpty()) {
            a(var1, var2, "Brak waypointów. Dodaj tutaj lub klawiszem.", var3 + 2, var21 + 4);
         } else {
            int var23 = Math.max(1, var22 / 20);
            this.d = Math.max(0, Math.min(this.d, Math.max(0, var20.size() - var23)));
            int var24 = var21;

            for (int var25 = this.d; var25 < var20.size() && var25 < this.d + var23; var25++) {
               ff var26 = (ff)var20.get(var25);
               boolean var27 = var26.g().equals(var33);
               int var28 = 0xFF000000 | var26.a() ? co.Q.e.d() : co.Q.d.d();
               p.a(var1, var3, var24, var3 + var5, var24 + 18, p.c);
               eq.a(var1, var3 + 5, var24 + 6, var3 + 11, var24 + 12, var28);
               var1.text(var2, var2.plainSubstrByWidth(var26.c(), 110), var3 + 16, var24 + 5, var27 ? p.h : p.j, false);
               String var29 = var26.d() + " " + var26.e() + " " + var26.f();
               var1.text(var2, var29, var3 + 130, var24 + 5, p.i, false);
               String var30 = var27 ? String.format(Locale.ROOT, "%dm", (int)var26.a(var14, var16, var18)) : var26.b();
               if (var26.a()) {
                  var30 = var26.i() + "  " + var30;
               }

               int var31 = var3 + var5 - 26 - var2.width(var30);
               var1.text(var2, var30, var31, var24 + 5, var26.a() ? var28 : p.i, false);
               this.a(var1, var2, "✕", var3 + var5 - 20, var24 + 3, 16, 12, var7, var8, false, () -> fg.a(var26));
               var24 += 20;
            }
         }
      } else {
         a(var1, var2, "Wejdź do świata, żeby zarządzać waypointami.", var3 + 2, var4 + 4);
      }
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
