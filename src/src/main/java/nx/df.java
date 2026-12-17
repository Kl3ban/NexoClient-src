package nx;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.Window;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class df extends cn {
   public final fa a = this.a(new fa("Proporcje obrazu", "4:3", "16:9", "16:10", "4:3", "5:4", "Własne"));
   public final fb b = this.a(new fb("Własne proporcje", 1.33, 0.8, 2.6, 0.01, ""));
   public final ez c = this.a(new ez("Edytor dłoni (strzałki)", c("rescale_edit")));
   private boolean d;
   private boolean e;
   private int f;

   public df() {
      super("rescale", "Rescale", "Rozciągnięty obraz (4:3, 5:4, 16:10 albo własne proporcje) i edytor dłoni strzałkami.", ar.d, -1, false);
      this.b.g = () -> this.a.a("Własne");
   }

   public float e() {
      String var1 = this.a.d();

      return switch (var1) {
         case "16:9" -> 1.7777778F;
         case "16:10" -> 1.6F;
         case "4:3" -> 1.3333334F;
         case "5:4" -> 1.25F;
         default -> this.b.d().floatValue();
      };
   }

   public static float a(float var0) {
      return co.aq != null && co.aq.m() ? co.aq.e() : var0;
   }

   public boolean f() {
      return this.d;
   }

   @Override
   protected void b() {
      if (this.d) {
         nx.a.b();
      }

      this.d = false;
   }

   @Override
   public void b(Minecraft var1) {
      while (this.c.d().consumeClick()) {
      }

      boolean var2 = cf.a(var1, this.c.d());
      if (var2 && !this.e && var1.gui.screen() == null && var1.player != null) {
         this.d = !this.d;
         if (this.d && co.N != null && !co.N.p()) {
            co.N.a_(true);
         }

         if (!this.d) {
            nx.a.b();
         }

         var1.player
            .sendOverlayMessage(
               Component.literal(this.d ? "§aRescale: edycja dłoni WŁ (strzałki, Ctrl, R = obrót, Shift = szybciej)" : "§cRescale: edycja dłoni WYŁ")
            );
      }

      this.e = var2;
      if (this.d && var1.player != null && var1.gui.screen() == null) {
         this.d(var1);
      }
   }

   private void d(Minecraft var1) {
      Window var2 = var1.getWindow();
      boolean var3 = InputConstants.isKeyDown(var2, 340) || InputConstants.isKeyDown(var2, 344);
      boolean var4 = InputConstants.isKeyDown(var2, 341) || InputConstants.isKeyDown(var2, 345);
      boolean var5 = InputConstants.isKeyDown(var2, 82);
      if (this.f > 0) {
         this.f--;
         if (!var3) {
            return;
         }
      }

      byte var6 = 0;
      boolean var7 = false;
      if (InputConstants.isKeyDown(var2, 265)) {
         var6 = 1;
         var7 = true;
      } else if (InputConstants.isKeyDown(var2, 264)) {
         var6 = -1;
         var7 = true;
      } else if (InputConstants.isKeyDown(var2, 262)) {
         var6 = 1;
      } else if (InputConstants.isKeyDown(var2, 263)) {
         var6 = -1;
      }

      if (var6 != 0 && co.N != null) {
         dw.b var8 = a(var1.player.getMainHandItem());
         int var9;
         if (var5) {
            var9 = var7 ? (var4 ? 5 : 3) : 4;
         } else if (var7) {
            var9 = var4 ? 2 : 1;
         } else {
            var9 = var4 ? 6 : 0;
         }

         double var10 = var9 >= 3 && var9 <= 5 ? (var3 ? 5 : 1) : (var3 ? 0.05 : 0.01);
         var8.a(var9).a(Double.valueOf(var8.a(var9).d() + var6 * var10));
         this.f = 3;
         var1.player
            .sendOverlayMessage(
               Component.literal(
                  String.format(
                     Locale.ROOT,
                     "§ePozycja %.2f / %.2f / %.2f §7| §6Obrót %.0f / %.0f / %.0f §7| §dRozmiar %.2f",
                     var8.a(0).d(),
                     var8.a(1).d(),
                     var8.a(2).d(),
                     var8.a(3).d(),
                     var8.a(4).d(),
                     var8.a(5).d(),
                     var8.a(6).d()
                  )
               )
            );
      }
   }

   private static dw.b a(ItemStack var0) {
      dw var1 = co.N;
      if (var0.is(Items.TOTEM_OF_UNDYING)) {
         return var1.d;
      } else {
         return var0.is(Items.SHIELD) ? var1.e : var1.b;
      }
   }
}
