package pl.nexo.esp.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import nx.bv;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class InGameHudMixin {
   @Inject(method = "extractHotbarAndDecorations", at = @At("HEAD"), cancellable = true)
   private void nexoesp$dock(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (bv.a()) {
         var3.cancel();
      }
   }
}
