package pl.nexo.esp.mixin;

import net.minecraft.client.Camera;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class FeatCameraMixin {
   @Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true)
   private void nexoesp$customFov(float var1, CallbackInfoReturnable<Float> var2) {
      if (co.ap != null && co.ap.m()) {
         var2.setReturnValue(co.ap.a((Float)var2.getReturnValue()));
      }
   }
}
