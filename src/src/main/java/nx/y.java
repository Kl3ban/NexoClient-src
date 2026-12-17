package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class y extends bx {
   private static final int e = 22;
   public final fa a = this.a(new fa("Pokaż", "Zbroja", "Zbroja", "Tylko ręce", "Zbroja + ręce"));
   public final fa b = this.a(new fa("Układ", "Poziomo", "Poziomo", "Pionowo"));
   public final fa c = this.a(new fa("Wytrzymałość", "Procent", "Procent", "Punkty", "Brak"));
   public final ew d = this.a(new ew("Tło", true));
   private static final EquipmentSlot[] f = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   public y() {
      super("armorhud", "ArmorHUD", "Zbroja i jej wytrzymałość na HUD.", -1, false, 0.5, 0.82);
   }

   private List<ItemStack> c(boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      ArrayList var3 = new ArrayList();
      if (var2.player != null) {
         boolean var4 = !this.a.a("Tylko ręce");
         boolean var5 = !this.a.a("Zbroja");
         if (var4) {
            for (EquipmentSlot var9 : f) {
               var3.add(var2.player.getItemBySlot(var9));
            }
         }

         if (var5) {
            var3.add(var2.player.getMainHandItem());
            var3.add(var2.player.getOffhandItem());
         }
      }

      if (var1 && var3.stream().allMatch(ItemStack::isEmpty)) {
         var3.clear();
         var3.add(new ItemStack(Items.DIAMOND_HELMET));
         var3.add(new ItemStack(Items.DIAMOND_CHESTPLATE));
         var3.add(new ItemStack(Items.NETHERITE_LEGGINGS));
         var3.add(new ItemStack(Items.DIAMOND_BOOTS));
      }

      var3.removeIf(ItemStack::isEmpty);
      return var3;
   }

   private boolean q() {
      return this.b.a("Pionowo");
   }

   private int r() {
      return this.q() && !this.c.a("Brak") ? 50 : 22;
   }

   private int s() {
      return !this.q() && !this.c.a("Brak") ? 32 : 22;
   }

   @Override
   public boolean d() {
      return !this.c(false).isEmpty();
   }

   @Override
   public int e() {
      return this.q() ? this.r() : en.a(this.c(true).size(), this.r());
   }

   @Override
   public int f() {
      return this.q() ? en.a(this.c(true).size(), this.s()) : this.s();
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Font var4 = ef.a();
      int var5 = 0;
      int var6 = 0;
      int var7 = this.r();
      int var8 = this.s();

      for (ItemStack var10 : this.c(var3)) {
         if (this.d.b()) {
            en.c(var1, var5, var6, var7, var8);
         }

         var1.item(var10, var5 + (this.q() ? 4 : 3), var6 + 3);
         var1.itemDecorations(var4, var10, var5 + (this.q() ? 4 : 3), var6 + 3);
         if (!this.c.a("Brak") && var10.isDamageableItem()) {
            int var11 = var10.getMaxDamage();
            int var12 = var11 - var10.getDamageValue();
            float var13 = (float)var12 / var11;
            String var14 = this.c.a("Punkty") ? String.valueOf(var12) : Math.round(var13 * 100.0F) + "%";
            int var15 = 0xFF000000 | Mth.hsvToRgb(var13 / 3.0F, 0.75F, 1.0F);
            if (this.q()) {
               ef.a(var1, var14, (double)(var5 + var7 - 6 - ef.b(var14)), (double)(var6 + 7), var15);
            } else {
               float var16 = Math.min(1.0F, (var7 - 3.0F) / ef.b(var14));
               ef.a(var1, var14, var5 + var7 / 2.0, var6 + 20.5, var16, var15);
            }
         }

         if (this.q()) {
            var6 += var8 + 3;
         } else {
            var5 += var7 + 3;
         }
      }
   }
}
