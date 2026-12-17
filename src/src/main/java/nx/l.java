package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;

final class l extends f {
   private final o b = new o("Kod party", 6, var0 -> Character.isLetterOrDigit(var0) && var0 < 128);
   private final o c = new o("Nick gracza", 16, o.a());
   private final o d = new o("Napisz wiadomość... (Enter)", 256, o.b());
   private int e;
   private long f;
   private int[] g;

   l(c var1) {
      super(var1);
      this.b.e = var0 -> ea.b(var0);
      this.c.e = var1x -> {
         ea.c(var1x);
         this.c.c = "";
      };
      this.d.e = var1x -> {
         ea.d(var1x);
         this.d.c = "";
         this.e = 0;
      };
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (!co.aM.m()) {
         a(var1, var2, "Moduł Party jest wyłączony.", var3 + 2, var4 + 4);
         this.a(var1, var2, "Włącz Party", var3, var4 + 18, 90, 16, var7, var8, true, () -> co.aM.a_(true));
      } else {
         String var9 = ea.g();
         int var10 = ea.h() ? p.j : -2072480;
         if (!ea.h() && var9.isEmpty()) {
            var9 = "Łączenie...";
         }

         var1.text(var2, var2.plainSubstrByWidth(var9, var5), var3 + 2, var4 + var6 - 9, var10, false);
         int var11 = var6 - 14;
         if (!ea.a()) {
            this.a(var1, var2, var3, var4, var5, var7, var8);
         } else {
            int var12 = Math.max(120, (int)(var5 * 0.38));
            this.c(var1, var2, var3, var4, var12, var11, var7, var8);
            this.d(var1, var2, var3 + var12 + 8, var4, var5 - var12 - 8, var11, var7, var8);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7) {
      a(var1, var2, "Utwórz party albo dołącz kodem znajomego.", var3 + 2, var4 + 2);
      this.a(var1, var2, "Utwórz party", var3, var4 + 16, 100, 16, var6, var7, true, ea::m);
      this.a(var1, var2, this.b, var3, var4 + 40, 80, 16);
      this.a(var1, var2, "Dołącz", var3 + 86, var4 + 40, 60, 16, var6, var7, false, () -> {
         if (!this.b.c.isBlank()) {
            ea.b(this.b.c);
         }
      });
      this.b(var1, var2, var3, var4 + 68, var5, var6, var7);
   }

   private int b(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7) {
      List var8 = ea.f();
      if (var8.isEmpty()) {
         return var4;
      } else {
         a(var1, var2, "Zaproszenia", var3 + 2, var4);
         var4 += 12;

         for (ea.b var10 : var8) {
            p.a(var1, var3, var4, var3 + var5, var4 + 16, p.c);
            var1.text(var2, var10.b() + " (" + var10.c() + ")", var3 + 5, var4 + 4, p.h, false);
            this.a(var1, var2, "Dołącz", var3 + var5 - 82, var4 + 2, 46, 12, var6, var7, true, () -> ea.a(var10, true));
            this.a(var1, var2, "✕", var3 + var5 - 32, var4 + 2, 28, 12, var6, var7, false, () -> ea.a(var10, false));
            var4 += 18;
         }

         return var4;
      }
   }

   private void c(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      p.a(var1, var3, var4, var3 + var5, var4 + var6, p.c);
      int var9 = var3 + 6;
      int var10 = var5 - 12;
      int var11 = var4 + 6;
      var1.text(var2, "Kod:", var9, var11 + 3, p.i, false);
      String var12 = ea.b();
      var1.text(var2, var12, var9 + var2.width("Kod: "), var11 + 3, p.d(), false);
      this.a(var1, var2, "Kopiuj", var9 + var10 - 40, var11, 40, 14, var7, var8, false, () -> Minecraft.getInstance().keyboardHandler.setClipboard(var12));
      var11 += 18;
      if (ea.i()) {
         int var13 = (var10 - 4) / 2;
         this.a(var1, var2, "Wyjdź", var9, var11, var13, 14, var7, var8, false, ea::o);
         boolean var14 = this.f > System.currentTimeMillis();
         this.a(var1, var2, var14 ? "Na pewno?" : "Usuń party", var9 + var13 + 4, var11, var10 - var13 - 4, 14, var7, var8, () -> {
            if (this.f > System.currentTimeMillis()) {
               this.f = 0L;
               ea.n();
            } else {
               this.f = System.currentTimeMillis() + 3000L;
            }
         });
      } else {
         this.a(var1, var2, "Wyjdź z party", var9, var11, var10, 14, var7, var8, false, ea::o);
      }

      var11 += 22;
      List var20 = ea.c();
      a(var1, var2, "Członkowie (" + var20.size() + ")", var9, var11);
      var11 += 12;

      for (ea.c var15 : var20) {
         if (var11 > var4 + var6 - 50) {
            break;
         }

         eq.a(var1, var9, var11 + 2, var9 + 5, var11 + 7, var15.b() ? -12723068 : -10722452);
         var1.text(var2, var15.a(), var9 + 9, var11, var15.b() ? p.h : p.j, false);
         if (var15.c()) {
            var1.text(var2, "lider", var9 + var10 - var2.width("lider"), var11, -999360, false);
         }

         var11 += 11;
         String var16 = var15.b() ? eb.c(var15.a()) : null;
         if (var16 != null && !var16.equals("offline") && !var16.equals("online")) {
            var1.text(var2, var2.plainSubstrByWidth(var16, var10 - 12), var9 + 9, var11 - 1, p.j, false);
            var11 += 11;
         }
      }

      int var22 = var4 + var6 - 40;
      a(var1, var2, "Zaproś gracza Nexo", var9, var22);
      this.a(var1, var2, this.c, var9, var22 + 11, var10 - 50, 16);
      this.a(var1, var2, "Zaproś", var9 + var10 - 46, var22 + 11, 46, 16, var7, var8, true, () -> {
         if (!this.c.c.isBlank()) {
            ea.c(this.c.c);
            this.c.c = "";
         }
      });
      if (!ea.f().isEmpty() && var11 + 30 < var22) {
         this.b(var1, var2, var9, var11 + 6, var10, var7, var8);
      }
   }

   private void d(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      p.a(var1, var3, var4, var3 + var5, var4 + var6, p.c);
      a(var1, var2, "Czat party", var3 + 6, var4 + 6);
      int var9 = var4 + var6 - 22;
      this.a(var1, var2, this.d, var3 + 6, var9, var5 - 60, 16);
      this.a(var1, var2, "Wyślij", var3 + var5 - 50, var9, 44, 16, var7, var8, true, () -> {
         if (!this.d.c.isBlank()) {
            ea.d(this.d.c);
            this.d.c = "";
            this.e = 0;
         }
      });
      String var10 = Minecraft.getInstance().getUser().getName();
      ArrayList var11 = new ArrayList();

      for (ea.d var13 : ea.d()) {
         int var14 = var13.b().equalsIgnoreCase(var10) ? p.d() : -8408321;
         MutableComponent var15 = Component.literal(var13.b() + ": ")
            .withColor(var14 & 16777215)
            .append(Component.literal(var13.c()).withColor(p.h & 16777215));
         var11.addAll(var2.split(var15, var5 - 14));
      }

      int var19 = var4 + 18;
      int var20 = var9 - 4;
      int var21 = Math.max(1, (var20 - var19) / 10);
      this.e = Math.max(0, Math.min(this.e, Math.max(0, var11.size() - var21)));
      int var22 = var11.size() - this.e;
      int var16 = Math.max(0, var22 - var21);
      int var17 = var20 - (var22 - var16) * 10;

      for (int var18 = var16; var18 < var22; var18++) {
         var1.text(var2, (FormattedCharSequence)var11.get(var18), var3 + 7, var17, -1, false);
         var17 += 10;
      }

      if (var11.isEmpty()) {
         var1.text(var2, "Brak wiadomości", var3 + 7, var20 - 10, p.j, false);
      }

      this.g = new int[]{var3, var19, var5, var20 - var19};
   }

   @Override
   boolean a(double var1, double var3, double var5) {
      if (this.g != null && p.a(var1, var3, this.g[0], this.g[1], this.g[2], this.g[3])) {
         this.e += var5 > 0.0 ? 2 : -2;
         if (this.e < 0) {
            this.e = 0;
         }

         return true;
      } else {
         return false;
      }
   }
}
