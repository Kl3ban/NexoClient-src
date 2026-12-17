package pl.nexo.esp.mixin;

import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.Blocks;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FallingBlockEntity.class)
public abstract class FallingBlockEntityMixin {
   @Inject(method = "isPickable", at = @At("HEAD"), cancellable = true)
   private void nexoesp$ignoreFallingDripstone(CallbackInfoReturnable<Boolean> var1) {
      if (co.g != null && co.g.m() && co.g.c.b()) {
         FallingBlockEntity var2 = (FallingBlockEntity)this;
         if (var2.level().isClientSide() && var2.getBlockState().is(Blocks.POINTED_DRIPSTONE)) {
            var1.setReturnValue(false);
         }
      }
   }
}
