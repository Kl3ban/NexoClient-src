package pl.nexo.esp.mixin;

import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import nx.al;
import nx.co;
import nx.dg;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {
   @Inject(method = "tick", at = @At("TAIL"))
   private void nexoesp$moveFix(CallbackInfo var1) {
      int[] var2 = al.f();
      Input var3 = var2 == null
         ? this.keyPresses
         : new Input(var2[0] > 0, var2[0] < 0, var2[1] > 0, var2[1] < 0, var2[2] > 0, this.keyPresses.shift(), this.keyPresses.sprint());
      int[] var4 = dg.a(var3.forward(), var3.backward(), var3.left(), var3.right());
      if (var4 == null) {
         var4 = var2;
      }

      if (var4 != null) {
         this.keyPresses = new Input(var4[0] > 0, var4[0] < 0, var4[1] > 0, var4[1] < 0, var3.jump(), var3.shift(), var3.sprint());
         this.moveVector = new Vec2(var4[1], var4[0]).normalized();
      }
   }

   @Inject(method = "tick", at = @At("TAIL"))
   private void nexoesp$forceSneak(CallbackInfo var1) {
      if (co.g != null && co.g.d()) {
         ClientInput var2 = this;
         Input var3 = var2.keyPresses;
         var2.keyPresses = new Input(var3.forward(), var3.backward(), var3.left(), var3.right(), var3.jump(), true, var3.sprint());
      }
   }
}
