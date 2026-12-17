package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class FeatEntityMixin {
   @Inject(method = "isInvisibleTo", at = @At("HEAD"), cancellable = true)
   private void nexoesp$antiInvis(Player var1, CallbackInfoReturnable<Boolean> var2) {
      if (co.ao != null && co.ao.a((Entity)this) && Minecraft.getInstance().isSameThread()) {
         var2.setReturnValue(false);
      }
   }
}
