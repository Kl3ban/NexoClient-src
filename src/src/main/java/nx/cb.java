package nx;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class cb extends cn {
   private static final int[] f = new int[37];
   public final fa a = this.a(new fa("Kiedy układać", "Po otwarciu ekwipunku", "Po otwarciu ekwipunku", "Cały czas"));
   public final fb b = this.a(new fb("Przerwa między kliknięciami", 1.0, 0.0, 6.0, 1.0, " t"));
   public final ex c = this.a(new ex("Zapisz obecny układ", this::e));
   public final ex d = this.a(new ex("Ułóż teraz", () -> this.g = true));
   public final fe e = this.a(new fe("Układ", "", "", 8000, false));
   private boolean g;
   private int h;

   public cb() {
      super("inventoryorganizer", "InventoryOrganizer", "Sam układa ekwipunek tak, jak go zapisałeś.", ar.b, -1, false);
      this.e.g = () -> false;
   }

   public void e() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null) {
         StringBuilder var2 = new StringBuilder();

         for (int var6 : f) {
            ItemStack var7 = var1.player.getInventory().getItem(var6);
            var2.append(var6).append('=').append(var7.isEmpty() ? "" : BuiltInRegistries.ITEM.getKey(var7.getItem()).toString()).append(';');
         }

         this.e.a(var2.toString());
         nx.a.b();
         cw.a(cw.a.a, "InventoryOrganizer", "Zapisano układ ekwipunku", 4054148);
      }
   }

   public void f() {
      this.g = true;
   }

   public boolean g() {
      return this.g;
   }

   private Map<Integer, Item> h() {
      HashMap var1 = new HashMap();

      for (String var5 : this.e.d().split(";")) {
         int var6 = var5.indexOf(61);
         if (var6 > 0 && var6 != var5.length() - 1) {
            try {
               Identifier var7 = Identifier.tryParse(var5.substring(var6 + 1));
               if (var7 != null) {
                  Item var8 = BuiltInRegistries.ITEM.getValue(var7);
                  if (var8 != Items.AIR) {
                     var1.put(Integer.parseInt(var5.substring(0, var6)), var8);
                  }
               }
            } catch (NumberFormatException var9) {
            }
         }
      }

      return var1;
   }

   public void d(Minecraft var1) {
      if (var1.player != null && var1.gameMode != null && r.a()) {
         boolean var2 = var1.gui.screen() instanceof InventoryScreen;
         boolean var3 = var1.gui.screen() == null || var2;
         boolean var4 = this.m() && (this.a.a("Cały czas") ? var3 : var2);
         if (var4 || this.g && var3) {
            if (this.h > 0) {
               this.h--;
            } else if (var1.player.containerMenu.getCarried().isEmpty()) {
               if (!this.e(var1)) {
                  if (this.g) {
                     cw.a(cw.a.a, "InventoryOrganizer", "Ekwipunek ułożony", 4054148);
                  }

                  this.g = false;
               } else {
                  this.h = this.b.d().intValue();
               }
            }
         }
      } else {
         this.g = false;
      }
   }

   private boolean e(Minecraft var1) {
      Map var2 = this.h();
      if (var2.isEmpty()) {
         return false;
      } else {
         Inventory var3 = var1.player.getInventory();

         for (int var7 : f) {
            Item var8 = (Item)var2.get(var7);
            if (var8 != null && !var3.getItem(var7).is(var8)) {
               for (int var12 : f) {
                  if (var12 != var7 && var3.getItem(var12).is(var8) && var2.get(var12) != var8) {
                     a(var1, var12, var7);
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   private static int a(int var0) {
      return var0 == 40 ? 45 : bz.a(var0);
   }

   private static void a(Minecraft var0, int var1, int var2) {
      if (var2 < 9 || var2 == 40) {
         bz.a(var0, a(var1), var2, ContainerInput.SWAP);
      } else if (var1 >= 9 && var1 != 40) {
         bz.a(var0, a(var1), 0, ContainerInput.PICKUP);
         bz.a(var0, a(var2), 0, ContainerInput.PICKUP);
         bz.a(var0, a(var1), 0, ContainerInput.PICKUP);
      } else {
         bz.a(var0, a(var2), var1, ContainerInput.SWAP);
      }
   }

   static {
      int var0 = 0;

      while (var0 < 9) {
         f[var0] = var0++;
      }

      f[9] = 40;
      var0 = 9;

      while (var0 < 36) {
         f[var0 + 1] = var0++;
      }
   }
}
