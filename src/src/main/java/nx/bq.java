package nx;

import net.minecraft.client.Minecraft;
import pl.nexo.esp.mixin.SimpleOptionAccessor;

public class bq extends cn {
   private static final double a = 15.0;
   private double b = 0.5;

   public bq() {
      super("fullbright", "FullBright", "Pełna jasność w nocy i w jaskiniach.", ar.d, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      double var2 = var1.options.gamma().get();
      if (var2 != 15.0) {
         this.b = var2;
         a(var1, 15.0);
      }
   }

   @Override
   protected void b() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.options != null && var1.options.gamma().get() == 15.0) {
         a(var1, this.b);
      }
   }

   private static void a(Minecraft var0, double var1) {
      ((SimpleOptionAccessor)var0.options.gamma()).nexoesp$setValue(var1);
   }
}
