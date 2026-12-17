package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import nx.az;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class FeatClientMixin {
   @Shadow
   private void pick(float var1) {
   }

   @Inject(method = "startAttack", at = @At("HEAD"))
   private void nexoesp$crystalAttack(CallbackInfoReturnable<Boolean> var1) {
      this.nexoesp$repick();
   }

   @Inject(method = "startUseItem", at = @At("HEAD"))
   private void nexoesp$crystalUse(CallbackInfo var1) {
      this.nexoesp$repick();
   }

   @Unique
   private void nexoesp$repick() {
      if (az.d((Minecraft)this)) {
         this.pick(1.0F);
      }
   }
}
