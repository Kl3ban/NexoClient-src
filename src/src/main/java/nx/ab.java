package nx;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.EnchantmentEffectComponents;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.equipment.Equippable;

public class ab extends cn {
   private static final EquipmentSlot[] c = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   public final fb a = this.a(new fb("Opóźnienie", 2.0, 0.0, 20.0, 1.0, " t"));
   public final ew b = this.a(new ew("Nie zdejmuj elytry", true));
   private int d;

   public ab() {
      super("autoarmor", "AutoArmor", "Zakłada najlepszą zbroję z ekwipunku.", ar.a, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (this.d > 0) {
         this.d--;
      } else if (bz.a(var1)) {
         for (EquipmentSlot var5 : c) {
            ItemStack var6 = var1.player.getItemBySlot(var5);
            if ((!this.b.b() || !var6.has(DataComponents.GLIDER)) && !EnchantmentHelper.has(var6, EnchantmentEffectComponents.PREVENT_ARMOR_CHANGE)) {
               double var7 = b(var6, var5);
               int var9 = -1;

               for (int var10 = 0; var10 < 36; var10++) {
                  ItemStack var11 = var1.player.getInventory().getItem(var10);
                  if (a(var11, var5)) {
                     double var12 = b(var11, var5);
                     if (var12 > var7) {
                        var7 = var12;
                        var9 = var10;
                     }
                  }
               }

               if (var9 >= 0) {
                  a(var1, var9, var5, var6.isEmpty());
                  this.d = this.a.d().intValue();
                  return;
               }
            }
         }
      }
   }

   private static boolean a(ItemStack var0, EquipmentSlot var1) {
      if (!var0.isEmpty() && !var0.has(DataComponents.GLIDER)) {
         Equippable var2 = var0.get(DataComponents.EQUIPPABLE);
         return var2 != null && var2.slot() == var1;
      } else {
         return false;
      }
   }

   private static double b(ItemStack var0, EquipmentSlot var1) {
      if (var0.isEmpty()) {
         return 0.0;
      } else {
         double[] var2 = new double[2];
         ItemAttributeModifiers var3 = var0.get(DataComponents.ATTRIBUTE_MODIFIERS);
         if (var3 != null) {
            var3.forEach(var1, (var1x, var2x) -> {
               if (var1x.equals(Attributes.ARMOR)) {
                  var2[0] += var2x.amount();
               } else if (var1x.equals(Attributes.ARMOR_TOUGHNESS)) {
                  var2[1] += var2x.amount();
               }
            });
         }

         int var4 = 0;

         for (Entry var6 : EnchantmentHelper.getEnchantmentsForCrafting(var0).entrySet()) {
            if (((Holder)var6.getKey()).is(Enchantments.PROTECTION)) {
               var4 = var6.getIntValue();
            }
         }

         double var7 = var0.isDamageableItem() ? 1.0 - (double)var0.getDamageValue() / Math.max(1, var0.getMaxDamage()) : 1.0;
         return var2[0] * 10.0 + var2[1] * 4.0 + var4 * 3 + var7 * 0.5;
      }
   }

   private static void a(Minecraft var0, int var1, EquipmentSlot var2, boolean var3) {
      int var4 = bz.a(var1);
      if (var3) {
         bz.a(var0, var4, 0, ContainerInput.QUICK_MOVE);
      } else {
         int var5 = 8 - var2.getIndex();
         bz.a(var0, var4, 0, ContainerInput.PICKUP);
         bz.a(var0, var5, 0, ContainerInput.PICKUP);
         bz.a(var0, var4, 0, ContainerInput.PICKUP);
      }
   }
}
