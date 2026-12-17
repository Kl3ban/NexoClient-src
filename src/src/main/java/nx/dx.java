package nx;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix3x2fStack;

public class dx extends cn {
   public final ew a = this.a(new ew("Odległość", true));
   public final ew b = this.a(new ew("Autor (party)", true));
   public final ew c = this.a(new ew("Nowe udostępniaj w party", true));
   public final ey d = this.a(new ey("Kolor", 4247807));
   public final ey e = this.a(new ey("Kolor party", 16740560));
   public final ew f = this.a(new ew("Promień", true));
   public final fb g = this.a(new fb("Wysokość promienia", 120.0, 10.0, 320.0, 10.0, " m"));
   public final fb h = this.a(new fb("Grubość promienia", 1.2, 0.3, 4.0, 0.1, "x"));
   public final fb i = this.a(new fb("Jasność promienia", 90.0, 20.0, 100.0, 5.0, "%"));
   public final ew j = this.a(new ew("Pulsowanie", true));
   public final ew k = this.a(new ew("Ramka bloku", true));
   public final fb l = this.a(new fb("Skala napisu", 1.3, 0.5, 3.0, 0.1, "x"));
   public final fb m = this.a(new fb("Tło napisu", 75.0, 0.0, 100.0, 5.0, "%"));
   public final ew n = this.a(new ew("Ramka napisu", true));
   public final fa o = this.a(new fa("Kolor napisu", "Kolor waypointu", "Kolor waypointu", "Biały"));

   public dx() {
      super("waypoints", "Waypoints", "Waypointy z promieniem, nazwą i odległością.", ar.d, -1, true);
      this.i.g = () -> false;
      this.j.g = () -> false;
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && var3.level != null && !var3.gui.hud.isHidden()) {
         Vec3 var4 = var3.player.getEyePosition(var2);
         double var5 = System.nanoTime() / 1.0E9;

         for (ff var8 : fg.d()) {
            int var9 = var8.a() ? this.e.d() : this.d.d();
            int var10 = 0xFF000000 | var9;
            double var11 = var8.a(var4.x, var4.y, var4.z);
            Vec3 var13 = new Vec3(var8.d() + 0.5, var8.e(), var8.f() + 0.5);
            if (this.k.b() && var11 < 96.0) {
               et.a(var1, new AABB(var8.d(), var8.e(), var8.f(), var8.d() + 1, var8.e() + 1, var8.f() + 1), var10, et.a(2.0));
            }

            if (fg.b(var8)) {
               this.a(var1, var8, var11, var9);
            } else {
               MutableComponent var14 = Component.literal(var8.c()).withColor(this.o.a("Biały") ? 16777215 : var9);
               if (this.a.b()) {
                  String var15 = var11 >= 1000.0 ? String.format(Locale.ROOT, "%.1fk m", var11 / 1000.0) : (int)var11 + " m";
                  var14.append(Component.literal("  " + var15).withColor(14211288));
               }

               if (this.b.b() && var8.a()) {
                  var14.append(Component.literal("  " + var8.i()).withColor(10132122));
               }

               this.a(var1, new Vec3(var13.x, var8.e() + 1.6, var13.z), var14, var9);
            }
         }
      }
   }

   private void a(Vec3 var1, Vec3 var2, int var3, double var4, GuiGraphicsExtractor var6) {
      Vec3 var7 = var1.add(0.0, this.g.d(), 0.0);
      ep.a[] var8 = a(var1, var7);
      if (var8 != null) {
         ep.a var9 = var8[0];
         ep.a var10 = var8[1];
         double var11 = var10.a() - var9.a();
         double var13 = var10.b() - var9.b();
         double var15 = Math.sqrt(var11 * var11 + var13 * var13);
         if (!(var15 < 0.5)) {
            float var17 = (float)(-var13 / var15);
            float var18 = (float)(var11 / var15);
            double var19 = Math.max(1.0, var2.distanceTo(var1));
            float var21 = this.h.d().floatValue();
            float var22 = (float)Math.max((double)et.a(2.5), 30.0 / var19 * 4.0) * var21;
            var22 = Math.min(var22, 26.0F * var21);
            float var23 = var22 * 3.2F;
            float var24 = this.j.b() ? 0.8F + 0.2F * (float)Math.sin(var4 * 3.0) : 1.0F;
            float var25 = this.i.d().floatValue() / 100.0F * var24;
            int var26 = a(var3, var25 * 0.35F);
            int var27 = a(var3, 0.0F);
            eq.a(
               var6,
               (float)var9.a() + var17 * var23,
               (float)var9.b() + var18 * var23,
               var26,
               (float)var10.a() + var17 * var23,
               (float)var10.b() + var18 * var23,
               var27,
               (float)var10.a() - var17 * var23,
               (float)var10.b() - var18 * var23,
               var27,
               (float)var9.a() - var17 * var23,
               (float)var9.b() - var18 * var23,
               var26
            );
            int var28 = a(var3);
            int var29 = a(var28, var25 * 0.95F);
            int var30 = a(var28, var25 * 0.1F);
            eq.a(
               var6,
               (float)var9.a() + var17 * var22,
               (float)var9.b() + var18 * var22,
               var29,
               (float)var10.a() + var17 * var22,
               (float)var10.b() + var18 * var22,
               var30,
               (float)var10.a() - var17 * var22,
               (float)var10.b() - var18 * var22,
               var30,
               (float)var9.a() - var17 * var22,
               (float)var9.b() - var18 * var22,
               var29
            );
            eq.a(var6, var9.a(), var9.b(), var10.a(), var10.b(), Math.max(1.0F, var22 * 0.3F), a(16777215, var25 * 0.8F));
         }
      }
   }

   private static ep.a[] a(Vec3 var0, Vec3 var1) {
      ep.a var2 = ep.a(var0);
      ep.a var3 = ep.a(var1);
      boolean var4 = var2 != null && !var2.c();
      boolean var5 = var3 != null && !var3.c();
      if (var4 && var5) {
         return new ep.a[]{var2, var3, null};
      } else if (!var4 && !var5) {
         ep.a var9 = ep.a(var0.lerp(var1, 0.5));
         if (var9 != null && !var9.c()) {
            ep.a var7 = b(var0, var0.lerp(var1, 0.5));
            ep.a var8 = b(var1, var0.lerp(var1, 0.5));
            return var7 != null && var8 != null ? new ep.a[]{var7, var8, null} : null;
         } else {
            return null;
         }
      } else {
         ep.a var6 = var4 ? b(var1, var0) : b(var0, var1);
         if (var6 == null) {
            return null;
         } else {
            return var4 ? new ep.a[]{var2, var6, null} : new ep.a[]{var6, var3, null};
         }
      }
   }

   private static ep.a b(Vec3 var0, Vec3 var1) {
      Vec3 var2 = var1;
      Vec3 var3 = var0;
      ep.a var4 = null;

      for (int var5 = 0; var5 < 14; var5++) {
         Vec3 var6 = var2.lerp(var3, 0.5);
         ep.a var7 = ep.a(var6);
         if (var7 != null && !var7.c()) {
            var4 = var7;
            var2 = var6;
         } else {
            var3 = var6;
         }
      }

      return var4 != null ? var4 : ep.a(var1);
   }

   public int a(ff var1) {
      return var1.a() ? this.e.d() : this.d.d() & 16777215;
   }

   private void a(GuiGraphicsExtractor var1, ff var2, double var3, int var5) {
      ep.a var6 = ep.a(new Vec3(var2.d() + 0.5, var2.e() + 1.3, var2.f() + 0.5));
      if (var6 != null && !var6.c()) {
         MutableComponent var7 = ef.a(var2.d() + " " + var2.e() + " " + var2.f());
         String var8 = var3 >= 1000.0 ? String.format(Locale.ROOT, "%.1fk m", var3 / 1000.0) : String.format(Locale.ROOT, "%.1f m", var3);
         String var9 = var2.a() && this.b.b() && var2.i() != null ? var2.i() : null;
         int var10 = ef.a(var7);
         int var11 = ef.b(var8);
         int var12 = var9 == null ? 0 : ef.b(var9) + 6;
         byte var13 = 15;
         int var14 = 16 + var12 + var10 + 5 + var11 + 8 + 3;
         eq.a(var1, (float)var6.a(), (float)var6.b(), this.l.d().floatValue());
         int var15 = -var14 / 2;
         int var16 = -var13 - 3;
         int var17 = (int)Math.round(Math.max(40.0, this.m.d() * 2.55));
         eq.a(var1, var15, var16, var15 + var14, var16 + var13, 7, var17 << 24 | 1052696);
         eq.a(var1, var15 + 5, var16 + 4, var15 + 12, var16 + 11, 4, 0xFF000000 | var5);
         int var18 = var15 + 16;
         if (var9 != null) {
            ef.a(var1, var9, (double)var18, (double)(var16 + 4), -4671292);
            var18 += var12;
         }

         ef.a(var1, var7, (double)var18, (double)(var16 + 4), -1);
         int var19 = var18 + var10 + 5;
         eq.a(var1, var19, var16 + 2, var19 + var11 + 8, var16 + var13 - 2, 5, 1879048192 | var5);
         ef.a(var1, var8, (double)(var19 + 4), (double)(var16 + 4), -1);
         eq.a(var1, -2, var16 + var13 + 1, 2, var16 + var13 + 5, 2, 0xFF000000 | var5);
         eq.a(var1);
      }
   }

   private void a(GuiGraphicsExtractor var1, Vec3 var2, Component var3, int var4) {
      ep.a var5 = ep.a(var2);
      if (var5 != null && !var5.c()) {
         float var6 = this.l.d().floatValue();
         Font var7 = ef.c(var6);
         int var8 = var7.width(var3);
         Matrix3x2fStack var9 = var1.pose();
         var9.pushMatrix();
         var9.translate((float)var5.a(), (float)var5.b());
         var9.scale(var6, var6);
         int var10 = -var8 / 2;
         int var11 = -9 - 2;
         int var12 = (int)(this.m.d() / 100.0 * 255.0);
         if (eq.a()) {
            eq.a(var1, var10 - 5, var11 - 4, var10 + var8 + 5, var11 + 9 + 3, 4, Mth.clamp(var12, 0, 255) << 24 | 789522, this.n.b() ? var4 : 16777215);
         } else {
            if (this.n.b()) {
               eq.a(var1, var10 - 5, var11 - 4, var10 + var8 + 5, var11 + 9 + 3, 0xFF000000 | var4);
            }

            eq.a(var1, var10 - 4, var11 - 3, var10 + var8 + 4, var11 + 9 + 2, Mth.clamp(var12, 0, 255) << 24 | 789522);
         }

         var1.text(var7, var3, var10, var11, -1, true);
         var9.popMatrix();
      }
   }

   private static int a(int var0, float var1) {
      return Mth.clamp((int)(var1 * 255.0F), 0, 255) << 24 | var0 & 16777215;
   }

   private static int a(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return (var1 + 255) / 2 << 16 | (var2 + 255) / 2 << 8 | (var3 + 255) / 2;
   }
}
