package pl.nexo.esp.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class EntityMixin {
   @Inject(method = "getTeamColor", at = @At("HEAD"), cancellable = true)
   private void nexoesp$getTeamColorValue(CallbackInfoReturnable<Integer> var1) {
      if (co.E != null) {
         int var2 = co.E.b((Entity)this);
         if (var2 >= 0) {
            var1.setReturnValue(var2);
         }
      }
   }

   @Inject(method = "turn", at = @At("HEAD"), cancellable = true)
   private void nexoesp$changeLookDirection(double var1, double var3, CallbackInfo var5) {
      if (co.I != null && co.I.a((Entity)this, var1, var3)) {
         var5.cancel();
      }
   }

   @Inject(method = "makeStuckInBlock", at = @At("HEAD"), cancellable = true)
   private void nexoesp$antiWeb(BlockState var1, Vec3 var2, CallbackInfo var3) {
      if (co.B != null && co.B.a((Entity)this, var1)) {
         var3.cancel();
      }
   }

   @Inject(method = "move", at = @At("HEAD"), cancellable = true)
   private void nexoesp$move(MoverType var1, Vec3 var2, CallbackInfo var3) {
      if (co.A != null && co.A.a((Entity)this)) {
         var3.cancel();
      }
   }
}
