package nx;

import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import pl.nexo.esp.mixin.ItemCooldownManagerAccessor;

public class av extends bx {
   private static final int a = 128;
   private static final int b = 21;
   private static Method c;
   private static Method d;

   public av() {
      super("cooldownhud", "Cooldowns", "Przedmioty na cooldownie i czas do końca.", -1, false, 0.0, 0.75);
   }

   private List<av.a> a(float var1, boolean var2) {
      Minecraft var3 = Minecraft.getInstance();
      ArrayList var4 = new ArrayList();
      LocalPlayer var5 = var3.player;
      if (var5 != null) {
         ItemCooldowns var6 = var5.getCooldowns();
         ItemCooldownManagerAccessor var7 = (ItemCooldownManagerAccessor)var6;
         int var8 = var7.nexoesp$tick();

         for (Entry var10 : var7.nexoesp$entries().entrySet()) {
            int[] var11 = a(var10.getValue());
            if (var11 != null) {
               float var12 = var11[1] - (var8 + var1);
               if (!(var12 <= 0.0F)) {
                  ItemStack var13 = a(var5, var6, (Identifier)var10.getKey());
                  float var14 = Math.max(1, var11[1] - var11[0]);
                  var4.add(new av.a(var13, var13.getHoverName().getString(), var12 / 20.0F, var12 / var14));
               }
            }
         }

         var4.sort(Comparator.comparingDouble(av.a::c));
      }

      if (var4.isEmpty() && var2) {
         var4.add(new av.a(new ItemStack(Items.ENDER_PEARL), new ItemStack(Items.ENDER_PEARL).getHoverName().getString(), 0.6F, 0.6F));
         var4.add(new av.a(new ItemStack(Items.SHIELD), new ItemStack(Items.SHIELD).getHoverName().getString(), 3.4F, 0.7F));
      }

      return var4;
   }

   private static ItemStack a(LocalPlayer var0, ItemCooldowns var1, Identifier var2) {
      for (int var3 = 0; var3 < var0.getInventory().getContainerSize(); var3++) {
         ItemStack var4 = var0.getInventory().getItem(var3);
         if (!var4.isEmpty() && var2.equals(var1.getCooldownGroup(var4))) {
            return var4;
         }
      }

      return BuiltInRegistries.ITEM.getOptional(var2).map(ItemStack::new).orElse(new ItemStack(Items.CLOCK));
   }

   private static int[] a(Object var0) {
      try {
         if (c == null) {
            RecordComponent[] var1 = var0.getClass().getRecordComponents();
            c = var1[0].getAccessor();
            d = var1[1].getAccessor();
            c.setAccessible(true);
            d.setAccessible(true);
         }

         return new int[]{(Integer)c.invoke(var0), (Integer)d.invoke(var0)};
      } catch (RuntimeException | ReflectiveOperationException var2) {
         return null;
      }
   }

   @Override
   public boolean d() {
      return !this.a(0.0F, false).isEmpty();
   }

   @Override
   public int e() {
      return 128;
   }

   @Override
   public int f() {
      int var1 = this.a(0.0F, false).size();
      return var1 == 0 ? 13 : en.a(var1, 21);
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Font var4 = ef.a();
      List var5 = this.a(var2, var3);
      if (var5.isEmpty()) {
         en.a(var1, var4, 128, this.l(), "Cooldowns");
      } else {
         byte var6 = 0;
         int var7 = en.a();

         for (av.a var9 : var5) {
            String var10 = String.format("%.1fs", var9.c());
            int var11 = ef.b(var10);
            int var12 = Math.min(128, 25 + ef.a(en.a(var9.b())) + 8 + var11 + 7);
            int var13 = this.l() ? 128 - var12 : 0;
            en.c(var1, var13, var6, var12, 21);
            var1.item(var9.a(), var13 + 5, var6 + 2);
            ef.a(var1, en.a(en.a(var4, var9.b(), var12 - 25 - var11 - 12)), (double)(var13 + 25), (double)(var6 + 6), en.b());
            ef.a(var1, var10, (double)(var13 + var12 - 7 - var11), (double)(var6 + 6), var9.c() < 1.0F ? -8588646 : var7);
            en.a(var1, var13 + 25, var6 + 21 - 3, var13 + var12 - 7, var9.d(), var7);
            var6 += 24;
         }
      }
   }

   record a(ItemStack a, String b, float c, float d) {
   }
}
