package nx;

import net.minecraft.world.phys.Vec3;

public final class ed {
   private static final double a = 330.0;

   private ed() {
   }

   public static int a(int var0, double var1) {
      int var3 = (int)Math.round(63.0 * Math.sqrt(Math.max(0.0, Math.min(1.0, var1))));
      return var0 & 16579836 | (var3 >> 4 & 3) << 16 | (var3 >> 2 & 3) << 8 | var3 & 3;
   }

   public static int a(int var0, double var1, Vec3 var3) {
      return a(var0, ep.a(var1, var3) / 330.0);
   }
}
