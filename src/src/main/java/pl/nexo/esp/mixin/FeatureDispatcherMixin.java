package pl.nexo.esp.mixin;

import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher.PreparedFrame;
import nx.eh;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FeatureRenderDispatcher.class)
public abstract class FeatureDispatcherMixin {
   @Shadow
   @Final
   private PreparedFrame preparedFrame;

   @Inject(
      method = "renderAllFeatures",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/feature/FeatureRenderDispatcher$PreparedFrame;executeAlwaysOnTop()V",
         shift = Shift.AFTER
      )
   )
   private void nexoesp$handFireMask(SubmitNodeStorage var1, CallbackInfo var2) {
      if (eh.b()) {
         this.preparedFrame.executeOutline();
      }
   }

   @Inject(method = "renderAllFeatures", at = @At("TAIL"))
   private void nexoesp$handFire(SubmitNodeStorage var1, CallbackInfo var2) {
      eh.c();
   }
}
