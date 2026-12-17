package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;

public final class dp {
   private static final int a = 100;
   private static final double b = 32.0;

   private dp() {
   }

   public static LivingEntity a(Minecraft var0) {
      if (var0.player == null) {
         return null;
      } else {
         LivingEntity var1 = co.b != null ? co.b.e() : null;
         if (a(var0, var1)) {
            return var1;
         } else if (var0.crosshairPickEntity instanceof LivingEntity var2 && a(var0, var2)) {
            return var2;
         } else {
            LivingEntity var4 = var0.player.getLastHurtMob();
            return a(var0, var4) && var0.player.tickCount - var0.player.getLastHurtMobTimestamp() < 100 ? var4 : null;
         }
      }
   }

   private static boolean a(Minecraft var0, LivingEntity var1) {
      return var1 != null && var1.isAlive() && !var1.isRemoved() && var1 != var0.player && var1.distanceToSqr(var0.player) < 1024.0;
   }
}
