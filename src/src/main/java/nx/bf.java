package nx;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;

public class bf extends bx {
   private static final EquipmentSlot[] k = new EquipmentSlot[]{
      EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
   };
   private static final int l = 18;
   private static final int m = 19;
   private static final int n = 123;
   private static final float o = 0.75F;
   private static final int p = 10;
   public final ew a = this.a(new ew("Siebie, gdy brak celu", true));
   public final ew b = this.a(new ew("Pokazuj zbroję", true));
   public final ew c = this.a(new ew("Enchanty", true));
   public final ew d = this.a(new ew("Własne nazwy", true));
   public final ew e = this.a(new ew("Opisy (lore)", true));
   public final ew f = this.a(new ew("Ilość przedmiotów", true));
   public final fb g = this.a(new fb("Maks. linii opisu", 3.0, 1.0, 10.0, 1.0, ""));

   private boolean a(EquipmentSlot var1) {
      return !this.b.b() && var1 != EquipmentSlot.MAINHAND && var1 != EquipmentSlot.OFFHAND;
   }

   @Override
   public boolean d() {
      return this.c(false) != null;
   }

   public bf() {
      super("eqpanel", "EQPanel", "Panel z ekwipunkiem celu: enchanty, ilość, opisy.", -1, false, 0.34, 0.3);
   }

   private LivingEntity c(boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player == null) {
         return null;
      } else {
         Object var3 = dp.a(var2);
         if (var3 == null && (this.a.b() || var1)) {
            var3 = var2.player;
         }

         return (LivingEntity)var3;
      }
   }

   private static void a(List<bf.a> var0, ItemEnchantments var1) {
      if (var1 != null) {
         for (Entry var3 : var1.entrySet()) {
            var0.add(
               new bf.a(
                  Component.literal("• ")
                     .withStyle(ChatFormatting.DARK_GRAY)
                     .append(Enchantment.getFullname((Holder<Enchantment>)var3.getKey(), var3.getIntValue()).copy().withStyle(ChatFormatting.LIGHT_PURPLE)),
                  1
               )
            );
         }
      }
   }

   private List<bf.a> a(LivingEntity var1) {
      ArrayList var2 = new ArrayList();
      if (var1 == null) {
         return var2;
      } else {
         for (EquipmentSlot var6 : k) {
            if (!this.a(var6)) {
               ItemStack var7 = var1.getItemBySlot(var6);
               if (!var7.isEmpty()) {
                  ArrayList var8 = new ArrayList();
                  if (this.c.b()) {
                     a(var8, var7.getEnchantments());
                     a(var8, var7.get(DataComponents.STORED_ENCHANTMENTS));
                  }

                  if (this.e.b()) {
                     ItemLore var9 = var7.get(DataComponents.LORE);
                     if (var9 != null) {
                        int var10 = 0;

                        for (Component var12 : var9.styledLines()) {
                           if (var10++ >= this.g.d().intValue()) {
                              var8.add(new bf.a(Component.literal("…").withStyle(ChatFormatting.DARK_GRAY), 1));
                              break;
                           }

                           var8.add(new bf.a(var12, 1));
                        }
                     }
                  }

                  Component var13 = var7.get(DataComponents.CUSTOM_NAME);
                  boolean var14 = this.f.b() && var7.getCount() > 1;
                  if (!var8.isEmpty() || this.d.b() && var13 != null || var14) {
                     MutableComponent var15 = this.d.b() && var13 != null
                        ? var7.getHoverName().copy()
                        : var7.getItem().getName(var7).copy().withStyle(ChatFormatting.WHITE);
                     if (var14) {
                        var15 = var15.copy().append(Component.literal(" x" + var7.getCount()).withStyle(ChatFormatting.YELLOW));
                     }

                     var2.add(new bf.a(var15, 0));
                     var2.addAll(var8);
                  }
               }
            }
         }

         return var2;
      }
   }

   private static int a(Font var0, List<bf.a> var1) {
      int var2 = 123;

      for (bf.a var4 : var1) {
         var2 = Math.max(var2, (int)((var0.width(var4.a()) + var4.b() * 6) * 0.75F) + 14);
      }

      return Math.min(var2, 220);
   }

   private static int c(int var0) {
      return (int)Math.ceil(var0 * 10 * 0.75F) + 7;
   }

   private static List<List<bf.a>> a(List<bf.a> var0) {
      ArrayList var1 = new ArrayList();

      for (bf.a var3 : var0) {
         if (var3.b() == 0 || var1.isEmpty()) {
            var1.add(new ArrayList());
         }

         ((List)var1.get(var1.size() - 1)).add(var3);
      }

      return var1;
   }

   @Override
   public int e() {
      return a(ef.c(0.75F), this.a(this.c(true)));
   }

   @Override
   public int f() {
      int var1 = 40;

      for (List var3 : a(this.a(this.c(true)))) {
         var1 += 3 + c(var3.size());
      }

      return var1;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      LivingEntity var4 = this.c(var3);
      if (var4 != null) {
         Font var5 = ef.a();
         List var6 = this.a(var4);
         float var7 = ef.d(0.75F);
         Font var8 = ef.c(var7);
         int var9 = a(var8, var6);
         en.c(var1, 0, 0, 123, 19);
         float var10 = var4.getHealth() + var4.getAbsorptionAmount();
         String var11 = String.format("%.1f", var10);
         int var12 = ef.b(var11);
         ef.a(var1, en.a(en.a(var5, var4.getName().getString(), 103 - var12)), 7.0, 4.0, en.b());
         ef.a(var1, var11, (double)(116 - var12), 4.0, b(var4));
         float var13 = Mth.clamp(var4.getHealth() / Math.max(1.0F, var4.getMaxHealth()), 0.0F, 1.0F);
         var1.fill(7, 14, 116, 16, 1342177280);
         var1.fill(7, 14, 7 + (int)(109.0F * var13), 16, b(var4));
         byte var14 = 0;
         int var15 = 22;

         for (EquipmentSlot var19 : k) {
            if (!this.a(var19)) {
               ItemStack var20 = var4.getItemBySlot(var19);
               en.c(var1, var14, var15, 18, 18);
               if (!var20.isEmpty()) {
                  var1.item(var20, var14 + 1, var15 + 1);
                  String var21 = this.f.b() && var20.getMaxStackSize() > 1 ? String.valueOf(var20.getCount()) : null;
                  var1.itemDecorations(var5, var20, var14 + 1, var15 + 1, var21);
               }

               var14 += 21;
            }
         }

         var15 += 21;

         for (List var28 : a(var6)) {
            int var29 = c(var28.size());
            int var30 = Math.min(var9, a(var8, var28));
            en.c(var1, 0, var15, var30, var29);
            eq.a(var1, 7.0F, var15 + 4, var7);
            int var31 = 0;
            int var32 = 0;
            int var22 = (int)((var30 - 13) / var7);

            for (bf.a var24 : var28) {
               int var25 = var24.b() * 6;
               var1.text(var8, Language.getInstance().getVisualOrder(var8.substrByWidth(var24.a(), var22 - var25)), var25, var31, -1, false);
               var32++;
               var31 = Math.round(var32 * 10 * 0.75F / var7);
            }

            eq.a(var1);
            var15 += var29 + 3;
         }
      }
   }

   private static int b(LivingEntity var0) {
      float var1 = Mth.clamp(var0.getHealth() / Math.max(1.0F, var0.getMaxHealth()), 0.0F, 1.0F);
      int var2 = (int)(255.0F * Math.min(1.0F, 2.0F * (1.0F - var1)));
      int var3 = (int)(255.0F * Math.min(1.0F, 2.0F * var1));
      return 0xFF000000 | var2 << 16 | var3 << 8 | 48;
   }

   record a(Component a, int b) {
   }
}
