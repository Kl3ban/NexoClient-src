package nx;

import java.util.function.Consumer;
import java.util.function.IntPredicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

final class o {
   final String a;
   final int b;
   private final IntPredicate f;
   String c = "";
   boolean d;
   Consumer<String> e;

   o(String var1, int var2, IntPredicate var3) {
      this.a = var1;
      this.b = var2;
      this.f = var3;
   }

   static IntPredicate a() {
      return var0 -> Character.isLetterOrDigit(var0) && var0 < 128 || var0 == 95;
   }

   static IntPredicate b() {
      return var0 -> var0 >= 32 && var0 != 127 && var0 != 167;
   }

   void a(GuiGraphicsExtractor var1, Font var2, int var3, int var4, int var5, int var6) {
      eq.a(var1, var3, var4, var3 + var5, var4 + var6, this.d ? (p.a() ? 1090519039 : -14538963) : p.f);
      if (this.d) {
         var1.fill(var3 + 4, var4 + var6 - 1, var3 + var5 - 4, var4 + var6, p.d());
      }

      boolean var7 = this.c.isEmpty();
      String var8 = var7 && !this.d ? this.a : this.c;
      var8 = var2.plainSubstrByWidth(var8, var5 - 10, !var7);
      boolean var9 = this.d && System.currentTimeMillis() / 500L % 2L == 0L;
      var1.text(var2, var8 + (var9 ? "_" : ""), var3 + 4, var4 + (var6 - 8) / 2, var7 && !this.d ? p.j : p.h, false);
   }

   boolean a(int var1, int var2) {
      if (!this.d) {
         return false;
      } else {
         switch (var1) {
            case 86:
               if ((var2 & 2) != 0) {
                  String var3 = Minecraft.getInstance().keyboardHandler.getClipboard();

                  for (char var7 : var3.toCharArray()) {
                     this.a(var7);
                  }
               }
               break;
            case 256:
               this.d = false;
               break;
            case 257:
            case 335:
               if (this.e != null && !this.c.isBlank()) {
                  this.e.accept(this.c.trim());
               }
               break;
            case 259:
               if (!this.c.isEmpty()) {
                  this.c = (var2 & 2) != 0 ? "" : this.c.substring(0, this.c.length() - 1);
               }
         }

         return true;
      }
   }

   boolean a(char var1) {
      if (!this.d) {
         return false;
      } else {
         if (this.c.length() < this.b && this.f.test(var1)) {
            this.c = this.c + var1;
         }

         return true;
      }
   }
}
