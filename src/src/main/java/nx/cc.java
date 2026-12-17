package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class cc extends bx {
   private static final int c = 34;
   private static final int d = 20;
   private static final Item[] e = new Item[]{
      Items.TOTEM_OF_UNDYING, Items.ENDER_PEARL, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.EXPERIENCE_BOTTLE, Items.COBWEB, Items.END_CRYSTAL
   };
   private static final String[] f = new String[]{"Totemy", "Perły", "Złote jabłka", "Koxy", "Butelki XP", "Pajęczyny", "Kryształy"};
   private final ew[] g = new ew[e.length];
   public final ew a = this.a(new ew("Ukryj, gdy 0", false));
   public final ew b = this.a(new ew("Tło", true));

   public cc() {
      super("itemshud", "Licznik itemów", "Ile masz totemów, pereł, jabłek...", -1, false, 0.5, 0.75);

      for (int var1 = 0; var1 < e.length; var1++) {
         this.g[var1] = this.a(new ew(f[var1], var1 < 3));
      }
   }

   private int a(Item var1) {
      LocalPlayer var2 = Minecraft.getInstance().player;
      int var3 = 0;
      if (var2 != null) {
         for (int var4 = 0; var4 < var2.getInventory().getContainerSize(); var4++) {
            ItemStack var5 = var2.getInventory().getItem(var4);
            if (var5.is(var1)) {
               var3 += var5.getCount();
            }
         }
      }

      return var3;
   }

   private List<Item> q() {
      ArrayList var1 = new ArrayList();

      for (int var2 = 0; var2 < e.length; var2++) {
         if (this.g[var2].b() && (!this.a.b() || this.a(e[var2]) > 0)) {
            var1.add(e[var2]);
         }
      }

      return var1;
   }

   @Override
   public int e() {
      return Math.max(1, this.q().size()) * 34 + 4;
   }

   @Override
   public int f() {
      return 20;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      List var4 = this.q();
      if (!by.a(Minecraft.getInstance(), var3) && !var4.isEmpty()) {
         Font var5 = ef.a();
         if (this.b.b()) {
            en.c(var1, 0, 0, this.e(), 20);
         }

         byte var6 = 4;

         for (Item var8 : var4) {
            int var9 = this.a(var8);
            ItemStack var10 = new ItemStack(var8);
            var1.item(var10, var6, 2);
            ef.a(var1, en.a(String.valueOf(var9)), (double)(var6 + 17), 6.0, var9 == 0 ? -2075307 : en.b());
            var6 += 34;
         }
      }
   }
}
