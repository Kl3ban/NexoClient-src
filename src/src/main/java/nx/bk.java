package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class bk extends cn {
   public final fb a = this.a(new fb("Mnożnik", 1.3, 1.0, 2.0, 0.05, "x"));
   public final ew b = this.a(new ew("Bez przerwy między blokami", true));

   public bk() {
      super("fastbreak", "FastBreak", "Szybsze kopanie bloków.", ar.b, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.level != null && var1.gameMode != null) {
         ClientPlayerInteractionManagerAccessor var2 = (ClientPlayerInteractionManagerAccessor)var1.gameMode;
         if (this.b.b()) {
            var2.nexoesp$setBlockBreakingCooldown(0);
         }

         if (var1.gameMode.isDestroying() && !var1.player.isCreative()) {
            BlockPos var3 = var2.nexoesp$getBreakingPos();
            if (var3 != null) {
               BlockState var4 = var1.level.getBlockState(var3);
               if (!var4.isAir()) {
                  float var5 = var4.getDestroyProgress(var1.player, var1.level, var3);
                  float var6 = var2.nexoesp$getBreakingProgress();
                  float var7 = (float)(var5 * (this.a.d() - 1.0));
                  var2.nexoesp$setBreakingProgress(Math.min(1.0F, var6 + var7));
               }
            }
         }
      }
   }
}
