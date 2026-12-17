package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public class ca extends bx {
   private static final int e = 18;
   private static final int f = 4;
   public final ew a = this.a(new ew("Nagłówek", true));
   public final ew b = this.a(new ew("Pasek (hotbar)", false));
   public final ew c = this.a(new ew("Kratki slotów", true));
   public final ew d = this.a(new ew("Tło", true));

   public ca() {
      super("inventoryhud", "InventoryHUD", "Ekwipunek widoczny cały czas na ekranie.", -1, false, 0.98, 0.3);
   }

   private int q() {
      return this.a.b() ? 17 : 4;
   }

   @Override
   public int e() {
      return 170;
   }

   @Override
   public int f() {
      return this.q() + 54 + (this.b.b() ? 21 : 0) + 4;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Minecraft var4 = Minecraft.getInstance();
      Font var5 = ef.a();
      int var6 = this.e();
      int var7 = this.f();
      if (this.d.b()) {
         en.e(var1, 0, 0, var6, var7);
      }

      if (this.a.b()) {
         en.a(var1, var5, 0, 0, var6, "Ekwipunek");
      }

      int var8 = this.q();

      for (int var9 = 0; var9 < (this.b.b() ? 4 : 3); var9++) {
         int var10 = var8 + var9 * 18 + (var9 == 3 ? 3 : 0);

         for (int var11 = 0; var11 < 9; var11++) {
            int var12 = 4 + var11 * 18;
            if (this.c.b()) {
               var1.fill(var12 + 1, var10 + 1, var12 + 18 - 1, var10 + 18 - 1, 654311423);
            }

            if (var4.player != null) {
               ItemStack var13 = var4.player.getInventory().getItem(var9 == 3 ? var11 : 9 + var9 * 9 + var11);
               if (!var13.isEmpty()) {
                  var1.item(var13, var12 + 1, var10 + 1);
                  var1.itemDecorations(var5, var13, var12 + 1, var10 + 1);
               }
            }
         }
      }
   }
}
