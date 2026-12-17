package pl.nexo.esp.mixin;

import net.minecraft.client.gui.font.GlyphStitcher;
import net.minecraft.resources.Identifier;
import nx.ee;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlyphStitcher.class)
public abstract class FontBakerMixin {
   @Shadow
   @Final
   private Identifier texturePrefix;

   @Inject(method = "stitch", at = @At("HEAD"))
   private void nexoesp$start(CallbackInfoReturnable<?> var1) {
      ee.a = this.texturePrefix.getNamespace().equals("nexoesp") && this.texturePrefix.getPath().startsWith("montserrat_s");
   }

   @Inject(method = "stitch", at = @At("RETURN"))
   private void nexoesp$end(CallbackInfoReturnable<?> var1) {
      ee.a = false;
   }
}
