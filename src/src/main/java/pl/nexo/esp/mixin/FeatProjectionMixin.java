package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Projection;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Projection.class)
public abstract class FeatProjectionMixin {
   @ModifyVariable(method = "setupPerspective", at = @At("HEAD"), argsOnly = true, ordinal = 3)
   private float nexoesp$rescale(float var1) {
      if (co.aq != null && co.aq.m()) {
         Minecraft var2 = Minecraft.getInstance();
         return var2.level == null ? var1 : var2.getWindow().getHeight() * co.aq.e();
      } else {
         return var1;
      }
   }
}
