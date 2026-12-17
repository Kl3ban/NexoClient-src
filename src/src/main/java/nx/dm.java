package nx;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

public class dm extends cn {
   public final fa a = this.a(new fa("Animacja", "Płynna", "Vanilla", "Płynna", "1.7 Blok", "Pchnięcie", "Obrót", "Ślizg", "Cięcie w dół"));
   public final fb b = this.a(new fb("Długość machania", 1.0, 0.4, 3.0, 0.1, "x"));

   public dm() {
      super("swinganimations", "SwingAnimations", "Inne animacje machnięcia przedmiotem w ręce.", ar.d, -1, false);
   }

   public boolean e() {
      return this.m() && !this.a.a("Vanilla");
   }

   public int a(LivingEntity var1, int var2) {
      return this.m() && var1 == Minecraft.getInstance().player ? Math.max(1, Math.round(var2 * this.b.d().floatValue())) : var2;
   }

   public void a(PoseStack var1, int var2, float var3) {
      float var4 = Mth.sin(var3 * var3 * (float) Math.PI);
      float var5 = Mth.sin(Mth.sqrt(var3) * (float) Math.PI);
      String var6 = this.a.d();
      switch (var6) {
         case "1.7 Blok":
            a(var1, var2, var4, var5);
            var1.translate(var2 * -0.14142136F, 0.08F, 0.14142136F);
            var1.mulPose(Axis.XP.rotationDegrees(-102.25F));
            var1.mulPose(Axis.YP.rotationDegrees(var2 * 13.365F));
            var1.mulPose(Axis.ZP.rotationDegrees(var2 * 78.05F));
            break;
         case "Pchnięcie":
            var1.translate(0.0F, -0.06F * var5, -0.5F * var5);
            var1.mulPose(Axis.XP.rotationDegrees(-12.0F * var5));
            break;
         case "Obrót":
            float var8 = var3 * var3 * (3.0F - 2.0F * var3);
            var1.mulPose(Axis.YP.rotationDegrees(var2 * 45.0F));
            var1.mulPose(Axis.XP.rotationDegrees(-360.0F * var8));
            var1.mulPose(Axis.YP.rotationDegrees(var2 * -45.0F));
            break;
         case "Ślizg":
            var1.translate(var2 * -0.18F * var5, -0.08F * var5, -0.12F * var5);
            var1.mulPose(Axis.YP.rotationDegrees(var2 * 45.0F));
            var1.mulPose(Axis.ZP.rotationDegrees(var2 * -40.0F * var5));
            var1.mulPose(Axis.XP.rotationDegrees(-30.0F * var5));
            var1.mulPose(Axis.YP.rotationDegrees(var2 * -45.0F));
            break;
         case "Cięcie w dół":
            var1.translate(0.0F, 0.12F * var5, 0.0F);
            var1.mulPose(Axis.YP.rotationDegrees(var2 * 45.0F));
            var1.mulPose(Axis.XP.rotationDegrees(-115.0F * var5));
            var1.mulPose(Axis.YP.rotationDegrees(var2 * -45.0F));
            break;
         default:
            var1.translate(var2 * -0.1F * var5, 0.05F * var5, -0.08F * var5);
            var1.mulPose(Axis.YP.rotationDegrees(var2 * (45.0F - 12.0F * var4)));
            var1.mulPose(Axis.ZP.rotationDegrees(var2 * -10.0F * var5));
            var1.mulPose(Axis.XP.rotationDegrees(-50.0F * var5));
            var1.mulPose(Axis.YP.rotationDegrees(var2 * -45.0F));
      }
   }

   private static void a(PoseStack var0, int var1, float var2, float var3) {
      var0.mulPose(Axis.YP.rotationDegrees(var1 * (45.0F + var2 * -20.0F)));
      var0.mulPose(Axis.ZP.rotationDegrees(var1 * var3 * -20.0F));
      var0.mulPose(Axis.XP.rotationDegrees(var3 * -80.0F));
      var0.mulPose(Axis.YP.rotationDegrees(var1 * -45.0F));
   }
}
