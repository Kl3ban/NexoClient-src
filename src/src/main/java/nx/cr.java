package nx;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public class cr extends cn {
   private static final EquipmentSlot[] h = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
   private static final int i = 12;
   private static final int j = 400;
   private static final int k = 4;
   private static final int l = 2;
   private static final int m = 18;
   private static final int n = -804122088;
   private static final int o = -1340993000;
   private static final int p = -14013901;
   private static final int q = 10132134;
   private static final int r = 5628026;
   private static final int s = 15913035;
   private static final int t = 16752451;
   private static final int u = 16734810;
   private static final int v = 16763210;
   private static final int w = 12946687;
   public final ew a = this.a(new ew("Zdrowie", true));
   public final ew b = this.a(new ew("Ping", true));
   public final ew c = this.a(new ew("Dystans", true));
   public final ew d = this.a(new ew("Zbroja", true));
   public final ew e = this.a(new ew("Enchanty", true));
   public final ew f = this.a(new ew("Itemy w rękach", true));
   public final fb g = this.a(new fb("Skala", 1.0, 0.5, 2.0, 0.1, "x"));

   public cr() {
      super("nametags", "Nametags", "Nad graczami: HP, ping, dystans, zbroja, enchanty i itemy.", ar.d, -1, true);
   }

   public boolean a(Entity var1) {
      return this.m() && var1 instanceof Player && var1 != Minecraft.getInstance().player;
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.level != null && var3.player != null) {
         ArrayList var4 = new ArrayList();

         for (AbstractClientPlayer var6 : var3.level.players()) {
            if (var6 != var3.player && !var6.isSpectator()) {
               var4.add(var6);
            }
         }

         var4.sort(Comparator.<Player>comparingDouble(var1x -> var1x.distanceToSqr(var3.player)).reversed());
         double var18 = ep.a();
         double var7 = ep.b();
         Matrix3x2fStack var9 = var1.pose();
         float var10 = this.g.d().floatValue();
         boolean var11 = false;

         for (AbstractClientPlayer var13 : var4) {
            Vec3 var14 = var13.getPosition(var2).add(0.0, var13.getBbHeight() + 0.3, 0.0);
            ep.a var15 = ep.a(var14);
            if (var15 != null && !var15.c() && !(var15.a() < -200.0) && !(var15.a() > var18 + 200.0) && !(var15.b() < -200.0) && !(var15.b() > var7 + 200.0)) {
               var9.pushMatrix();
               var9.translate((float)var15.a(), (float)var15.b());
               var9.scale(var10, var10);
               float var16 = ef.a(var10);
               int var17 = this.a(var1, var3, var13);
               this.a(var1, ef.a(), var13, var17 - 3);
               ef.a(var16);
               var9.popMatrix();
            }
         }
      }
   }

   private int a(GuiGraphicsExtractor var1, Minecraft var2, Player var3) {
      Font var4 = ef.a();
      Font var5 = ef.c(0.75F);
      int var6 = 0xFF000000 | co.aJ.c.d();
      String var7 = var3.getName().getString();
      float var8 = var3.getHealth();
      float var9 = var3.getAbsorptionAmount();
      float var10 = Math.max(1.0F, var3.getMaxHealth());
      String var11 = String.format(Locale.ROOT, "%.1f❤", var8 + var9);
      int var12 = var9 > 0.0F ? 16763210 : a(var8 / var10);
      MutableComponent var13 = Component.empty();
      if (this.b.b()) {
         int var14 = a(var2, var3);
         var13.append(Component.literal(var14 < 0 ? "? ms" : var14 + " ms").withColor(a(var14)));
      }

      if (this.c.b()) {
         if (this.b.b()) {
            var13.append(Component.literal("  "));
         }

         var13.append(Component.literal(String.format(Locale.ROOT, "%.1f m", var2.player.distanceTo(var3))).withColor(10132134));
      }

      boolean var31 = this.b.b() || this.c.b();
      int var15 = this.a.b() ? var4.width(var11) : 0;
      int var16 = var31 ? (int)Math.ceil(var5.width(var13) * 0.75F) : 0;
      int var17 = Math.max(60, Math.max(var4.width(var7) + (this.a.b() ? 8 + var15 : 0), var16));
      int var18 = 4;
      var18 += 8;
      int var20 = 0;
      if (this.a.b()) {
         var18 += 3;
         var20 = var18;
         var18 += 2;
      }

      int var21 = 0;
      if (var31) {
         var18 += 3;
         var21 = var18;
         var18 += 7;
      }

      int var22 = var18 + 4 - 1;
      int var23 = 6 + var17 + 4;
      int var24 = -var23 / 2;
      int var25 = -var22;
      int var26 = var24 + 2 + 4;
      eq.a(var1, var24, var25, var24 + var23, 0, 4, -804122088, var6);
      eq.a(var1, var24 + 2, var25 + 4, var24 + 2 + 2, -4, 1, var6);
      boolean var27 = co.aL != null && co.aL.a((Entity)var3);
      var1.text(var4, var7, var26, var25 + var18, var27 ? 0xFF000000 | co.aL.e() : -1, true);
      if (this.a.b()) {
         var1.text(var4, var11, var26 + var17 - var15, var25 + var18, 0xFF000000 | var12, true);
         int var28 = var25 + var20;
         var1.fill(var26, var28, var26 + var17, var28 + 2, -14013901);
         int var29 = Math.round(var17 * Math.min(1.0F, var8 / var10));
         var1.fill(var26, var28, var26 + var29, var28 + 2, 0xFF000000 | a(var8 / var10));
         if (var9 > 0.0F) {
            int var30 = Math.round(var17 * Math.min(1.0F, var9 / var10));
            var1.fill(var26, var28, var26 + var30, var28 + 1, -14006);
         }
      }

      if (var31) {
         Matrix3x2fStack var35 = var1.pose();
         var35.pushMatrix();
         var35.translate(var26, var25 + var21);
         var35.scale(0.75F, 0.75F);
         var1.text(var5, var13, 0, 0, -1, false);
         var35.popMatrix();
      }

      return var25;
   }

   private void a(GuiGraphicsExtractor var1, Font var2, Player var3, int var4) {
      ArrayList var5 = new ArrayList();
      if (this.f.b()) {
         a(var5, var3.getMainHandItem());
      }

      if (this.d.b()) {
         for (EquipmentSlot var9 : h) {
            a(var5, var3.getItemBySlot(var9));
         }
      }

      if (this.f.b()) {
         a(var5, var3.getOffhandItem());
      }

      if (!var5.isEmpty()) {
         Matrix3x2fStack var13 = var1.pose();
         int var14 = var5.size() * 20 - 2;
         int var15 = -var14 / 2;
         int var16 = var4 - 18;

         for (ItemStack var11 : var5) {
            eq.a(var1, var15, var16, var15 + 18, var16 + 18, 3, -1340993000, 0xFF000000 | co.aJ.c.d());
            var1.item(var11, var15 + 1, var16 + 1);
            var13.pushMatrix();
            var13.translate(0.0F, 0.0F);
            if (var11.isDamageableItem() && var11.getMaxDamage() > 0) {
               float var12 = 1.0F - (float)var11.getDamageValue() / var11.getMaxDamage();
               var1.fill(var15 + 1, var16 + 18 - 2, var15 + 18 - 1, var16 + 18 - 1, -14013901);
               var1.fill(var15 + 1, var16 + 18 - 2, var15 + 1 + Math.round(16.0F * var12), var16 + 18 - 1, 0xFF000000 | b(var12));
            }

            if (var11.isStackable()) {
               String var17 = String.valueOf(var11.getCount());
               var1.text(var2, var17, var15 + 18 - var2.width(var17), var16 + 18 - 8, -1, true);
            }

            var13.popMatrix();
            this.a(var1, var2, var11, var15 + 9, var16 - 1);
            var15 += 20;
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Font var2, ItemStack var3, int var4, int var5) {
      var2 = ef.c(0.5F);
      ArrayList var6 = new ArrayList();
      if (var3.isDamageableItem() && var3.getMaxDamage() > 0) {
         float var7 = 1.0F - (float)var3.getDamageValue() / var3.getMaxDamage();
         var6.add(Component.literal(Math.round(var7 * 100.0F) + "%").withColor(b(var7)));
      }

      if (this.e.b()) {
         for (Entry var8 : EnchantmentHelper.getEnchantmentsForCrafting(var3).entrySet()) {
            Holder var9 = (Holder)var8.getKey();
            int var10 = var9.is(EnchantmentTags.CURSE) ? 16734810 : 12946687;
            var6.add(Component.literal(a(var9, var8.getIntValue())).withColor(var10));
         }
      }

      if (!var6.isEmpty()) {
         Matrix3x2fStack var13 = var1.pose();
         var13.pushMatrix();
         var13.translate(var4, var5);
         var13.scale(0.5F, 0.5F);
         int var14 = -9;

         for (Component var16 : var6) {
            var1.text(var2, var16, -var2.width(var16) / 2, var14, -1, true);
            var14 -= 9;
         }

         var13.popMatrix();
      }
   }

   private static void a(List<ItemStack> var0, ItemStack var1) {
      if (!var1.isEmpty()) {
         var0.add(var1);
      }
   }

   private static int a(Minecraft var0, Player var1) {
      ClientPacketListener var2 = var0.getConnection();
      if (var2 == null) {
         return -1;
      } else {
         PlayerInfo var3 = var2.getPlayerInfo(var1.getUUID());
         return var3 != null ? var3.getLatency() : -1;
      }
   }

   private static int a(int var0) {
      if (var0 < 0) {
         return 10132134;
      } else if (var0 < 80) {
         return 5628026;
      } else if (var0 < 150) {
         return 15913035;
      } else {
         return var0 < 300 ? 16752451 : 16734810;
      }
   }

   private static int a(float var0) {
      return var0 > 0.66F ? 5628026 : (var0 > 0.33F ? 15913035 : 16734810);
   }

   private static int b(float var0) {
      return var0 > 0.6F ? 5628026 : (var0 > 0.3F ? 15913035 : 16734810);
   }

   private static String a(Holder<Enchantment> var0, int var1) {
      String var2 = var0.unwrapKey().map(var0x -> var0x.identifier().getPath()).orElse("?");
      String[] var3 = var2.split("_");
      String var4;
      if (var3.length > 1) {
         StringBuilder var5 = new StringBuilder();

         for (String var9 : var3) {
            if (!var9.isEmpty() && !var9.equals("of") && !var9.equals("the")) {
               var5.append(Character.toUpperCase(var9.charAt(0)));
            }
         }

         var4 = var5.toString();
      } else {
         var4 = Character.toUpperCase(var2.charAt(0)) + var2.substring(1, Math.min(3, var2.length()));
      }

      return ((Enchantment)var0.value()).getMaxLevel() > 1 ? var4 + var1 : var4;
   }
}
