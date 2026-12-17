package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class dc extends bx {
   private static final int d = 132;
   private static final int e = 19;
   public final ew a = this.a(new ew("Ikony", true));
   public final ew b = this.a(new ew("Kolor czasu (dobry/zły)", true));
   public final ew c = this.a(new ew("Miganie < 10 s", true));

   public dc() {
      super("potionshud", "Potions", "Czas trwania efektów mikstur na HUD.", -1, false, 0.0, 0.4);
   }

   private List<dc.a> c(boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      ArrayList var3 = new ArrayList();
      if (var2.player != null) {
         ArrayList var4 = new ArrayList<>(var2.player.getActiveEffects());
         var4.sort(Comparator.comparingInt(MobEffectInstance::getDuration).reversed());

         for (MobEffectInstance var6 : var4) {
            if (var6.showIcon() || var6.isVisible()) {
               boolean var7 = var6.isInfiniteDuration();
               int var8 = var6.getDuration();
               String var9 = var7 ? "∞" : en.a(var8);
               int var10 = en.b();
               if (this.b.b()) {
                  MobEffectCategory var11 = var6.getEffect().value().getCategory();
                  var10 = var11 == MobEffectCategory.HARMFUL ? -38037 : (var11 == MobEffectCategory.BENEFICIAL ? -8588646 : -855310);
               }

               var3.add(
                  new dc.a(
                     var6.getEffect(), a(var6.getEffect(), var6.getAmplifier()), var9, var10, var7 ? 1.0F : Math.min(1.0F, var8 / 1200.0F), !var7 && var8 < 200
                  )
               );
            }
         }
      }

      if (var3.isEmpty() && var1) {
         var3.add(new dc.a(MobEffects.SPEED, a(MobEffects.SPEED, 1), "2:41", -8588646, 1.0F, false));
         var3.add(new dc.a(MobEffects.STRENGTH, a(MobEffects.STRENGTH, 1), "1:05", -8588646, 0.9F, false));
         var3.add(new dc.a(MobEffects.POISON, a(MobEffects.POISON, 0), "0:08", -38037, 0.1F, true));
      }

      return var3;
   }

   private static String a(Holder<MobEffect> var0, int var1) {
      String var2 = ((MobEffect)var0.value()).getDisplayName().getString();
      return var1 > 0 ? var2 + " " + Component.translatable("enchantment.level." + (var1 + 1)).getString() : var2;
   }

   private int q() {
      return this.a.b() ? 22 : 7;
   }

   private int a(Font var1, dc.a var2) {
      return Math.min(132, this.q() + ef.a(en.a(var2.b())) + 8 + ef.b(var2.c()) + 7);
   }

   @Override
   public boolean d() {
      return !this.c(false).isEmpty();
   }

   @Override
   public int e() {
      return 132;
   }

   @Override
   public int f() {
      return this.c(false).isEmpty() ? 13 : en.a(this.c(false).size(), 19);
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Font var4 = ef.a();
      List var5 = this.c(var3);
      if (var5.isEmpty()) {
         en.a(var1, var4, 132, this.l(), "Potions");
      } else {
         byte var6 = 0;
         long var7 = System.currentTimeMillis();

         for (dc.a var10 : var5) {
            int var11 = this.a(var4, var10);
            int var12 = this.l() ? 132 - var11 : 0;
            en.c(var1, var12, var6, var11, 19);
            if (this.a.b()) {
               a(var1, var10.a(), var12 + 6, var6 + 3, 12);
            }

            int var13 = ef.b(var10.c());
            ef.a(var1, en.a(en.a(var4, var10.b(), var11 - this.q() - var13 - 12)), (double)(var12 + this.q()), (double)(var6 + 5), en.b());
            boolean var14 = this.c.b() && var10.f() && var7 / 300L % 2L == 0L;
            if (!var14) {
               ef.a(var1, var10.c(), (double)(var12 + var11 - 7 - var13), (double)(var6 + 5), var10.d());
            }

            en.a(var1, var12 + 7, var6 + 19 - 3, var12 + var11 - 7, var10.e(), var10.d() & 16777215 | -1342177280);
            var6 += 22;
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, Holder<MobEffect> var1, int var2, int var3, int var4) {
      var0.blitSprite(RenderPipelines.GUI_TEXTURED, Hud.getMobEffectSprite(var1), var2, var3, var4, var4);
   }

   record a(Holder<MobEffect> a, String b, String c, int d, float e, boolean f) {
   }
}
