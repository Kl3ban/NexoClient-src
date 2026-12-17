package pl.nexo.esp.mixin;

import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay;
import net.minecraft.world.level.block.entity.BlockEntity;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityRenderDispatcher.class)
public abstract class BlockEntityRenderDispatcherMixin {
   @Inject(method = "tryExtractRenderState", at = @At("HEAD"), cancellable = true)
   private void nexoesp$getRenderState(BlockEntity var1, float var2, CrumblingOverlay var3, boolean var4, CallbackInfoReturnable<Object> var5) {
      if (co.H != null && co.H.a(var1)) {
         var5.setReturnValue(null);
      }
   }
}
