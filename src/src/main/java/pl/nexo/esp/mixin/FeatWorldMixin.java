package pl.nexo.esp.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import nx.az;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class FeatWorldMixin {
   @Inject(method = "handleBlockChangedAck", at = @At("HEAD"))
   private void nexoesp$ack(int var1, CallbackInfo var2) {
      az.a(var1);
   }
}
