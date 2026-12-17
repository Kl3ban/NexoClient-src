package pl.nexo.esp.mixin;

import net.minecraft.client.gui.font.FontTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import nx.ee;
import nx.ef;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FontTexture.class)
public abstract class FontAtlasMixin extends AbstractTexture {
   @Inject(method = "<init>", at = @At("TAIL"))
   private void nexoesp$created(CallbackInfo var1) {
      if (ee.a) {
         ef.a(this.textureView);
      }
   }
}
