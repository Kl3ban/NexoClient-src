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
public abstract class FeatInteractionMixin {
   @Inject(method = "attack", at = @At("HEAD"))
   private void nexoesp$maceSwap(Player var1, Entity var2, CallbackInfo var3) {
      if (co.ai != null) {
         co.ai.a(var1, var2);
      }
   }

   @Inject(method = "attack", at = @At("TAIL"))
   private void nexoesp$afterAttack16(Player var1, Entity var2, CallbackInfo var3) {
      if (co.ag != null) {
         co.ag.a(var1, var2);
      }

      if (co.ai != null) {
         co.ai.e();
      }
   }

   @Inject(method = "performUseItemOn", at = @At("HEAD"))
   private void nexoesp$anchorBefore(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (co.af != null) {
         co.af.a(var1, var2, var3);
      }
   }

   @Inject(method = "performUseItemOn", at = @At("RETURN"))
   private void nexoesp$anchorAfter(LocalPlayer var1, InteractionHand var2, BlockHitResult var3, CallbackInfoReturnable<InteractionResult> var4) {
      if (co.af != null) {
         co.af.d();
      }
   }
}
