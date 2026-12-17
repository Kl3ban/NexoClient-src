package nx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public class bb extends cn {
   private static final int g = 30;
   private static final Random h = new Random();
   public final fa a = this.a(new fa("Jednostka", "Serca", "Serca", "HP"));
   public final fb b = this.a(new fb("Rozmiar", 1.0, 0.5, 2.5, 0.1, "x"));
   public final ey c = this.a(new ey("Kolor", 16731469));
   public final ew d = this.a(new ew("Leczenie", false));
   public final ew e = this.a(new ew("Na sobie", false));
   public final fb f = this.a(new fb("Zasięg", 32.0, 8.0, 64.0, 1.0, " m"));
   private final List<bb.a> i = new ArrayList<>();
   private final Map<Integer, Float> j = new HashMap<>();
   private int k;
   private int l = -1;
   private int m;
   private boolean n;

   public bb() {
      super("damagenumbers", "DamageNumbers", "Liczby obrażeń nad bytami (złote przy krytyku).", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.i.clear();
      this.j.clear();
   }

   public void a(Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null) {
         this.l = var1.getId();
         this.m = this.k;
         this.n = bt.a((Player)var2.player);
      }
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         this.k++;
         this.i.removeIf(var1x -> this.k - var1x.f() > 30);
         double var2 = this.f.d() * this.f.d();
         HashSet var4 = new HashSet();

         for (Entity var6 : var1.level.entitiesForRendering()) {
            if (var6 instanceof LivingEntity var7 && (var6 != var1.player || this.e.b()) && !(var6.distanceToSqr(var1.player) > var2)) {
               var4.add(var6.getId());
               float var8 = var7.getHealth();
               Float var9 = this.j.put(var6.getId(), var8);
               if (var9 != null) {
                  float var10 = var9 - var8;
                  if (!(var10 > 0.05F)) {
                     if (var10 < -0.05F && this.d.b() && !var7.isDeadOrDying()) {
                        this.a(var7, -var10, 6094714, false, true);
                     }
                  } else {
                     boolean var11 = var6.getId() == this.l && this.k - this.m <= 4 && this.n;
                     this.a(var7, var10, var11 ? 16765503 : this.c.d(), var11, false);
                  }
               }
            }
         }

         this.j.keySet().retainAll(var4);
      } else {
         this.i.clear();
         this.j.clear();
      }
   }

   private void a(LivingEntity var1, float var2, int var3, boolean var4, boolean var5) {
      double var6 = this.a.a("Serca") ? var2 / 2.0 : var2;
      String var8 = !(var6 >= 10.0) && !(Math.abs(var6 - Math.round(var6)) < 0.05)
         ? String.format(Locale.ROOT, "%.1f", var6)
         : String.valueOf(Math.round(var6));
      String var9 = (var5 ? "+" : "-") + var8 + (this.a.a("Serca") ? "❤" : "") + (var4 ? "!" : "");
      Vec3 var10 = var1.position().add(h.nextGaussian() * 0.22, var1.getBbHeight() + 0.2 + h.nextDouble() * 0.2, h.nextGaussian() * 0.22);
      this.i.add(new bb.a(var10, h.nextGaussian() * 0.012, h.nextGaussian() * 0.012, var9, var3, this.k, var4));
      if (this.i.size() > 60) {
         this.i.remove(0);
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && !this.i.isEmpty()) {
         Font var4 = var3.font;
         Vec3 var5 = var3.player.getEyePosition();

         for (bb.a var7 : this.i) {
            float var8 = this.k - var7.f() + var2;
            float var9 = var8 / 30.0F;
            if (!(var9 < 0.0F) && !(var9 > 1.0F)) {
               double var10 = 0.7 * (1.0 - Math.exp(-var8 / 7.0));
               Vec3 var12 = var7.a().add(var7.b() * var8, var10, var7.c() * var8);
               ep.a var13 = ep.a(var12);
               if (var13 != null && !var13.c()) {
                  double var14 = Math.max(1.0, var12.distanceTo(var5));
                  float var16;
                  if (var9 < 0.16F) {
                     float var17 = var9 / 0.16F;
                     float var18 = var17 - 1.0F;
                     float var19 = 2.2F;
                     var16 = 1.0F + (var19 + 1.0F) * var18 * var18 * var18 + var19 * var18 * var18;
                  } else {
                     var16 = 1.0F;
                  }

                  float var23 = var9 > 0.65F ? (1.0F - var9) / 0.35F : 1.0F;
                  if (!(var23 < 0.04F)) {
                     float var24 = (float)(this.b.d() * Math.max(0.5, Math.min(1.6, 5.0 / var14)) * var16 * (var7.g() ? 1.45 : 1.0));
                     if (!(var24 <= 0.01F)) {
                        int var25 = (int)(var23 * 255.0F) << 24;
                        MutableComponent var20 = Component.literal(var7.d()).withStyle(ChatFormatting.BOLD);
                        int var21 = var4.width(var20);
                        eq.a(var1, (float)var13.a(), (float)var13.b(), var24);
                        int var22 = var25 | 1706506;
                        var1.text(var4, var20, -var21 / 2 - 1, -4, var22, false);
                        var1.text(var4, var20, -var21 / 2 + 1, -4, var22, false);
                        var1.text(var4, var20, -var21 / 2, -5, var22, false);
                        var1.text(var4, var20, -var21 / 2, -3, var22, false);
                        var1.text(var4, var20, -var21 / 2, -4, var25 | var7.e() & 16777215, false);
                        eq.a(var1);
                     }
                  }
               }
            }
         }
      }
   }

   record a(Vec3 a, double b, double c, String d, int e, int f, boolean g) {
   }
}
