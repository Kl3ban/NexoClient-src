package pl.nexo.esp.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.BlockHitResult;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MultiPlayerGameMode.class)
public abstract class ClientPlayerInteractionManagerMixin {
   @Inject(method = "attack", at = @At("HEAD"))
   private void nexoesp$beforeAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (co.h != null) {
         co.h.a(var2);
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void nexoesp$afterAttack(Player var1, Entity var2, CallbackInfo var3) {
      if (co.h != null) {
         co.h.e();
      }
   }

   @Inject(method = "stopDestroyBlock", at = @At("HEAD"), cancellable = true)
   private void nexoesp$nuker(CallbackInfo var1) {
      if (co.v != null && co.v.e()) {
         var1.cancel();
      } else if (co.k != null && co.k.e()) {
         var1.cancel();
      }
   }

   @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
   private void nexoesp$errorKiller(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (co.D != null && co.D.a(var1, var2, var3)) {
         var4.setReturnValue(InteractionResult.SUCCESS);
      }
   }
}
