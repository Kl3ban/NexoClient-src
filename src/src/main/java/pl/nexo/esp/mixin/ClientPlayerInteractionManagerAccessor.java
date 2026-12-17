package pl.nexo.esp.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiPlayerGameMode.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Accessor("destroyProgress")
   float nexoesp$getBreakingProgress();

   @Accessor("destroyProgress")
   void nexoesp$setBreakingProgress(float var1);

   @Accessor("destroyBlockPos")
   BlockPos nexoesp$getBreakingPos();

   @Accessor("destroyDelay")
   void nexoesp$setBlockBreakingCooldown(int var1);

   @Invoker("ensureHasSentCarriedItem")
   void nexoesp$syncSelectedSlot();
}
