package pl.nexo.esp.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.world.phys.Vec3;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   protected abstract void setPosition(Vec3 var1);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Inject(method = "update(Lnet/minecraft/client/DeltaTracker;)V", at = @At("TAIL"))
   private void nexoesp$freecam(DeltaTracker var1, CallbackInfo var2) {
      float var3 = var1.getGameTimeDeltaPartialTick(true);
      if (co.I != null && co.I.e()) {
         this.setRotation(co.I.g(), co.I.h());
         this.setPosition(co.I.a(var3));
      }
   }

   @Inject(method = "isDetached", at = @At("HEAD"), cancellable = true)
   private void nexoesp$thirdPerson(CallbackInfoReturnable<Boolean> var1) {
      if (co.I != null && co.I.e()) {
         var1.setReturnValue(true);
      }
   }
}
