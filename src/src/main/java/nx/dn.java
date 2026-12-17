package nx;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

public class dn extends cn {
   private static final int k = 48;
   public final fa a = this.a(new fa("Tryb", "Krąg", "Krąg", "Duchy", "Target", "Ramka"));
   public final fa b = this.a(new fa("Kolory", "Gradient", "Gradient", "Tęcza", "Stały"));
   public final ey c = this.a(new ey("Kolor 1", 16724821));
   public final ey d = this.a(new ey("Kolor 2", 8019199));
   public final fb e = this.a(new fb("Prędkość", 1.0, 0.2, 3.0, 0.1, "x"));
   public final fb f = this.a(new fb("Długość smugi", 0.45, 0.0, 1.0, 0.05, " m"));
   public final fb g = this.a(new fb("Duchy: odległość od gracza", 0.5, 0.1, 3.0, 0.1, " m"));
   public final ew h = this.a(new ew("Mignięcie przy trafieniu", true));
   public final ew i = this.a(new ew("Etykieta z HP", false));
   public final ew j = this.a(new ew("Target biały", true));

   public dn() {
      super("targetesp", "TargetESP", "Animowane wyróżnienie aktualnego celu.", ar.d, -1, false);
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      LivingEntity var4 = dp.a(var3);
      if (var4 != null) {
         double var5 = System.nanoTime() / 1.0E9 * this.e.d();
         boolean var7 = this.h.b() && var4.hurtTime > 0;
         Vec3 var8 = var4.getPosition(var2);
         AABB var9 = var4.getBoundingBox().move(var8.subtract(var4.position()));
         String var10 = this.a.d();
         switch (var10) {
            case "Duchy":
            case "Target":
               break;
            case "Ramka":
               et.a(var1, var9.inflate(0.05), this.a(0.0, var5, var7, 255), et.a(2.5));
               break;
            default:
               this.a(var1, var8, var4, var5, var7);
         }

         if (this.i.b()) {
            float var12 = var4.getHealth() + var4.getAbsorptionAmount();
            MutableComponent var13 = Component.literal(var4.getName().getString() + " ")
               .withStyle(ChatFormatting.WHITE)
               .append(Component.literal(String.format("%.1f ❤", var12)).withStyle(ChatFormatting.RED));
            et.a(var1, new Vec3(var8.x, var9.maxY + 0.15, var8.z), var13, -1342177280);
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, Vec3 var2, LivingEntity var3, double var4, boolean var6) {
      double var7 = var3.getBbHeight();
      double var9 = var3.getBbWidth() * 0.5 + 0.25;
      double var11 = var4 * 2.2;
      double var13 = (Math.sin(var11) + 1.0) / 2.0;
      double var15 = var2.y + var13 * var7;
      double var17 = this.f.d() * 1.4;
      double var19 = var2.y + (Math.sin(var11 - var17) + 1.0) / 2.0 * var7;
      ep.a[] var21 = new ep.a[49];
      ep.a[] var22 = new ep.a[49];
      int[] var23 = new int[49];

      for (int var24 = 0; var24 <= 48; var24++) {
         double var25 = var24 * Math.PI * 2.0 / 48.0;
         double var27 = var2.x + Math.cos(var25) * var9;
         double var29 = var2.z + Math.sin(var25) * var9;
         var21[var24] = a(ep.a(new Vec3(var27, var15, var29)));
         var22[var24] = a(ep.a(new Vec3(var27, var19, var29)));
         var23[var24] = this.a(var24 / 48.0, var4, var6, 255);
      }

      for (int var31 = 0; var31 < 48; var31++) {
         ep.a var32 = var21[var31];
         ep.a var26 = var21[var31 + 1];
         ep.a var33 = var22[var31 + 1];
         ep.a var28 = var22[var31];
         if (var32 != null && var26 != null) {
            if (var33 != null && var28 != null && this.f.d() > 0.0) {
               eq.a(
                  var1,
                  (float)var32.a(),
                  (float)var32.b(),
                  a(var23[var31], 150),
                  (float)var26.a(),
                  (float)var26.b(),
                  a(var23[var31 + 1], 150),
                  (float)var33.a(),
                  (float)var33.b(),
                  a(var23[var31 + 1], 0),
                  (float)var28.a(),
                  (float)var28.b(),
                  a(var23[var31], 0)
               );
            }

            eq.a(var1, var32.a(), var32.b(), var26.a(), var26.b(), et.a(2.5), var23[var31]);
         }
      }
   }

   @Override
   public void a(eu var1) {
      if (this.a.a("Target")) {
         LivingEntity var25 = dp.a(Minecraft.getInstance());
         if (var25 != null) {
            this.a(var1, var25);
         }
      } else if (this.a.a("Duchy")) {
         LivingEntity var2 = dp.a(Minecraft.getInstance());
         if (var2 != null) {
            double var3 = System.nanoTime() / 1.0E9 * this.e.d();
            boolean var5 = this.h.b() && var2.hurtTime > 0;
            Vec3 var6 = var2.getPosition(var1.x);
            double var7 = var2.getBbHeight();
            double var9 = var2.getBbWidth() * 0.5 + this.g.d();
            float[] var11 = new float[]{0.13F, 0.105F, 0.105F};
            byte var12 = 46;
            double var13 = 2.1 / var12 * (0.35 + this.f.d() * 1.45);

            for (int var15 = 0; var15 < var11.length; var15++) {
               double var16 = var15 * Math.PI * 2.0 / var11.length;
               int var18 = this.a(var15 / 3.0, var3, var5, 255) & 16777215;
               int var19 = a(var18, 16777215, 0.5);
               float var20 = var11[var15];
               Vec3 var21 = a(var6, var7, var9, var3 * 2.4, var16, var15);

               for (int var22 = var12; var22 >= 1; var22--) {
                  float var23 = 1.0F - (float)var22 / var12;
                  Vec3 var24 = a(var6, var7, var9, var3 * 2.4 - var22 * var13, var16, var15);
                  var1.b(var24, var20 * (0.7F + 2.2F * var23), eu.a(var18, 0.05F + 0.27F * var23 * var23));
                  var1.b(var24, var20 * (0.3F + 1.15F * var23), eu.a(var19, 0.04F + 0.3F * var23 * var23));
               }

               var1.b(var21, var20 * 4.2F, eu.a(var18, 0.5F));
               var1.b(var21, var20 * 2.5F, eu.a(var18, 0.7F));
               var1.b(var21, var20 * 1.8F, eu.a(var19, 0.75F));
               var1.a(var21, var20 * 3.6F, eu.a(16777215, 0.7F));
            }
         }
      }
   }

   private static Vec3 a(Vec3 var0, double var1, double var3, double var5, double var7, int var9) {
      double var10 = var5 + var7;
      double var12 = var0.y + var1 * (0.5 + 0.32 * Math.sin(var5 * 0.7 + var7 * 2.0));
      double var14 = var3 * (1.0 + 0.12 * Math.sin(var5 * 0.9 + var9));
      return new Vec3(var0.x + Math.cos(var10) * var14, var12, var0.z + Math.sin(var10) * var14);
   }

   private void a(eu var1, LivingEntity var2) {
      double var3 = System.nanoTime() / 1.0E9 * this.e.d();
      boolean var5 = this.h.b() && var2.hurtTime > 0;
      Vec3 var6 = var2.getPosition(var1.x);
      Vec3 var7 = var6.add(0.0, var2.getBbHeight() * 0.6, 0.0);
      Vec3 var8 = var1.w.subtract(var7);
      if (!(var8.lengthSqr() < 1.0E-6)) {
         Vec3 var9 = var7.add(var8.normalize().scale(var2.getBbWidth() * 0.6));
         Vector3f var10 = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var1.v.rotation());
         Vector3f var11 = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var1.v.rotation());
         Vector3f var12 = new Vector3f(0.0F, 0.0F, -1.0F).rotate(var1.v.rotation());
         double var13 = Math.toRadians(25.0);
         Vec3 var15 = new Vec3(var10.x, var10.y, var10.z);
         Vec3 var16 = new Vec3(var11.x, var11.y, var11.z).scale(Math.cos(var13)).add(new Vec3(var12.x, var12.y, var12.z).scale(Math.sin(var13)));
         float var17 = var5 ? 1.0F - var2.hurtTime / 10.0F * 0.25F : 1.0F;
         double var18 = Math.max(0.2, var2.getBbWidth() * 0.6) * var17;
         float var20 = (float)(var18 / 0.36);
         byte var21 = 9;
         double var22 = (Math.PI * 2) / var21;
         double var24 = var3 * 0.9;

         for (int var26 = 0; var26 < var21; var26++) {
            double var27 = var24 + var26 * var22;
            double var29 = var22 * 0.5;
            byte var31 = 5;
            int var32 = var5 ? -44960 : (this.j.b() ? -1 : this.a((double)var26 / var21, var3, false, 255));
            Vec3 var33 = null;

            for (int var34 = 0; var34 <= var31; var34++) {
               double var35 = var27 + var29 * var34 / var31;
               Vec3 var37 = var9.add(var15.scale(Math.cos(var35) * var18)).add(var16.scale(Math.sin(var35) * var18));
               var1.a(var37, 0.08F * var20, eu.a(var32, 0.18F));
               if (var33 != null) {
                  var1.a(var33, var37, 0.05F * var20, var32, var32);
               }

               var33 = var37;
            }

            Vec3 var38 = var9.add(var15.scale(Math.cos(var27) * var18)).add(var16.scale(Math.sin(var27) * var18));
            var1.c(var38, 0.03F * var20, var32);
            var1.c(var33, 0.03F * var20, var32);
         }
      }
   }

   private static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3, int var4, float var5) {
      for (int var6 = 3; var6 >= 0; var6--) {
         float var7 = var3 * (1.0F + var6 * 0.6F);
         int var8 = (int)((var6 == 0 ? 230 : 70 / var6) * var5);
         int var9 = a(var4, var8);
         eq.a(var0, var1 - var7, var2 - var7, var9, var1 + var7, var2 - var7, var9, var1 + var7, var2 + var7, var9, var1 - var7, var2 + var7, var9);
      }
   }

   private int a(double var1, double var3, boolean var5, int var6) {
      if (var5) {
         return a(16777215, var6);
      } else {
         String var8 = this.b.d();

         int var7 = switch (var8) {
            case "Tęcza" -> Mth.hsvToRgb((float)((var1 + var3 * 0.25) % 1.0), 0.75F, 1.0F) & 16777215;
            case "Stały" -> this.c.d();
            default -> {
               double var10 = (Math.sin((var1 * 2.0 + var3 * 0.8) * Math.PI) + 1.0) / 2.0;
               yield a(this.c.d(), this.d.d(), var10);
            }
         };
         return a(var7, var6);
      }
   }

   private static int a(int var0, int var1, double var2) {
      int var4 = (int)Mth.lerp(var2, (double)(var0 >> 16 & 0xFF), (double)(var1 >> 16 & 0xFF));
      int var5 = (int)Mth.lerp(var2, (double)(var0 >> 8 & 0xFF), (double)(var1 >> 8 & 0xFF));
      int var6 = (int)Mth.lerp(var2, (double)(var0 & 0xFF), (double)(var1 & 0xFF));
      return var4 << 16 | var5 << 8 | var6;
   }

   private static int a(int var0, int var1) {
      return Mth.clamp(var1, 0, 255) << 24 | var0 & 16777215;
   }

   private static ep.a a(ep.a var0) {
      return var0 != null && !var0.c() ? var0 : null;
   }
}
