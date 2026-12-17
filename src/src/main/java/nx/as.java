package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.phys.Vec3;

public class as extends cn {
   private static final int g = 40;
   public final ey a = this.a(new ey("Kolor", 11766015));
   public final ew b = this.a(new ew("Tęczowy", true));
   public final fb c = this.a(new fb("Szerokość", 0.6, 0.3, 1.0, 0.05, " m"));
   public final fb d = this.a(new fb("Wysokość", 0.3, 0.1, 0.6, 0.05, " m"));
   public final fb e = this.a(new fb("Krycie", 45.0, 10.0, 90.0, 5.0, "%"));
   public final ew f = this.a(new ew("Inni gracze", false));

   public as() {
      super("chinahat", "ChinaHat", "Świecący stożkowy kapelusz nad głową.", ar.d, -1, false);
   }

   @Override
   public void a(eu var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level != null && var2.player != null) {
         boolean var3 = var2.options.getCameraType().isFirstPerson();

         for (AbstractClientPlayer var5 : var2.level.players()) {
            if ((var5 == var2.player ? !var3 : this.f.b()) && !var5.isInvisible() && !var5.isSpectator()) {
               Vec3 var6 = var5.getPosition(var1.x).add(0.0, var5.getBbHeight() + (var5.isShiftKeyDown() ? -0.02 : 0.06), 0.0);
               this.a(var1, var6);
            }
         }
      }
   }

   private int a(double var1) {
      return this.b.b() ? eu.a(var1) : this.a.d() & 16777215;
   }

   private void a(eu var1, Vec3 var2) {
      float var3 = this.e.d().floatValue() / 100.0F;
      double var4 = this.c.d();
      double var6 = System.nanoTime() / 1000000L % 1000000L / 1000.0 * 0.6;
      Vec3 var8 = var2.add(0.0, this.d.d(), 0.0);

      for (int var9 = 0; var9 < 40; var9++) {
         double var10 = var6 + var9 * Math.PI * 2.0 / 40.0;
         double var12 = var6 + (var9 + 1) * Math.PI * 2.0 / 40.0;
         Vec3 var14 = var2.add(Math.cos(var10) * var4, 0.0, Math.sin(var10) * var4);
         Vec3 var15 = var2.add(Math.cos(var12) * var4, 0.0, Math.sin(var12) * var4);
         int var16 = this.a(var9 / 40.0);
         int var17 = this.a((var9 + 1) / 40.0);
         int var18 = eu.a(eu.a(var16, 16777215, 0.35), var3 * 0.8F);
         var1.e(var14, eu.a(var16, var3), var15, eu.a(var17, var3), var8, var18, var8, var18);
         var1.a(var14, var15, 0.035F, eu.a(eu.a(var16, 16777215, 0.3), 0.8F));
      }
   }
}
