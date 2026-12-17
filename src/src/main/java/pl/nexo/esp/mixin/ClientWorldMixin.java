package pl.nexo.esp.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import nx.bn;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class ClientWorldMixin {
   @Inject(method = "setServerVerifiedBlockState", at = @At("HEAD"))
   private void nexoesp$blockUpdate(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      bn.a((ClientLevel)this, var1, var2);
   }
}
