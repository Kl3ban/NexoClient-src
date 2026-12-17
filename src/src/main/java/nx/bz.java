package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

final class bz {
   static final int a = 45;
   static final int b = 40;

   private bz() {
   }

   static boolean a(Minecraft var0) {
      return var0.player != null && var0.gameMode != null && (var0.gui.screen() == null || var0.gui.screen() instanceof InventoryScreen);
   }

   static int a(int var0) {
      return var0 < 9 ? 36 + var0 : var0;
   }

   static void a(Minecraft var0, int var1, int var2, ContainerInput var3) {
      var0.gameMode.handleContainerInput(var0.player.inventoryMenu.containerId, var1, var2, var3, var0.player);
   }

   static int a(Minecraft var0, Item var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var0.player.getInventory().getItem(var2).is(var1)) {
            return var2;
         }
      }

      return -1;
   }

   static int b(Minecraft var0, Item var1) {
      for (int var2 = 9; var2 < 36; var2++) {
         if (var0.player.getInventory().getItem(var2).is(var1)) {
            return var2;
         }
      }

      return a(var0, var1);
   }

   static boolean a(ItemStack var0) {
      return var0 == null || var0.isEmpty();
   }
}
