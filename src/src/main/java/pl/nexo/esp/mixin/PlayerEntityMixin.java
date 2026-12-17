package pl.nexo.esp.mixin;

import net.minecraft.world.entity.player.Player;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEntityMixin {
   @Inject(method = "isPushedByFluid", at = @At("HEAD"), cancellable = true)
   private void nexoesp$noWaterPush(CallbackInfoReturnable<Boolean> var1) {
      if (co.y != null && co.y.c((Player)this)) {
         var1.setReturnValue(false);
      }
   }
}
