package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import nx.al;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftClientMixin {
   @Shadow
   private int rightClickDelay;

   @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true)
   private void nexoesp$use(CallbackInfo var1) {
      if (al.c((Minecraft)this)) {
         var1.cancel();
      } else if (co.D != null && co.D.m() && co.D.d((Minecraft)this)) {
         this.rightClickDelay = 4;
         var1.cancel();
      }
   }

   @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true)
   private void nexoesp$keepMining(boolean var1, CallbackInfo var2) {
      if (co.k != null && co.k.e()) {
         var2.cancel();
      }
   }

   @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
   private void nexoesp$keepMiningClick(CallbackInfoReturnable<Boolean> var1) {
      Minecraft var2 = (Minecraft)this;
      if (co.k != null && co.k.e() && var2.hitResult instanceof BlockHitResult) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "shouldEntityAppearGlowing", at = @At("HEAD"), cancellable = true)
   private void nexoesp$hasOutline(Entity var1, CallbackInfoReturnable<Boolean> var2) {
      if (co.E != null && co.E.c(var1)) {
         var2.setReturnValue(true);
      }
   }

   @Inject(method = "getTickTargetMillis", at = @At("RETURN"), cancellable = true)
   private void nexoesp$timer(float var1, CallbackInfoReturnable<Float> var2) {
      float var3 = al.d();
      if (var3 != 1.0F) {
         var2.setReturnValue((Float)var2.getReturnValue() / var3);
      }
   }
}
