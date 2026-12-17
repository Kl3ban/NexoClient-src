package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.world.effect.MobEffects;

final class ay {
   private static final int a = 20;
   private static int b;
   private static final float c = 0.92F;
   private static double d = Double.NaN;

   private ay() {
   }

   private static boolean i(LocalPlayer var0) {
      return !var0.onClimbable()
         && !var0.isInWater()
         && !var0.isInLava()
         && !var0.isPassenger()
         && !var0.getAbilities().flying
         && !var0.isFallFlying()
         && !var0.hasEffect(MobEffects.BLINDNESS)
         && !var0.hasEffect(MobEffects.LEVITATION);
   }

   static boolean a(LocalPlayer var0) {
      return !var0.onGround() && i(var0);
   }

   static boolean b(LocalPlayer var0) {
      return var0.getY() - var0.yo < -1.0E-4;
   }

   static void c(LocalPlayer var0) {
      if (var0.onGround()) {
         d = var0.getY();
      }
   }

   static int d(LocalPlayer var0) {
      if (Double.isNaN(d)) {
         return 0;
      } else {
         double var1 = var0.getY();
         double var3 = var0.getDeltaMovement().y;

         for (int var5 = 1; var5 <= 60; var5++) {
            var1 += var3;
            var3 = (var3 - 0.08) * 0.98;
            if (var1 <= d + 0.001) {
               return var5;
            }
         }

         return 60;
      }
   }

   static boolean e(LocalPlayer var0) {
      if (a(var0) && b(var0)) {
         float var1 = var0.getAttackStrengthScale(0.5F);
         if (!(var1 >= 1.0F) && !(var1 < 0.92F)) {
            int var2 = (int)Math.ceil((1.0F - var1) * var0.getCurrentItemAttackStrengthDelay());
            return var2 >= d(var0) - 1;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean f(LocalPlayer var0) {
      boolean var1;
      if (a(var0)) {
         var1 = !b(var0);
      } else {
         var1 = var0.onGround() && i(var0) && Minecraft.getInstance().options.keyJump.isDown();
      }

      if (var1 && ++b <= 20) {
         return true;
      } else {
         b = 0;
         return false;
      }
   }

   static boolean g(LocalPlayer var0) {
      if (var0.isSprinting() && a(var0)) {
         var0.connection.send(new ServerboundPlayerCommandPacket(var0, Action.STOP_SPRINTING));
         return true;
      } else {
         return false;
      }
   }

   static void h(LocalPlayer var0) {
      var0.connection.send(new ServerboundPlayerCommandPacket(var0, Action.START_SPRINTING));
   }
}
