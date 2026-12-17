package pl.nexo.esp.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.state.gui.GlyphRenderState;
import nx.ef;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlyphRenderState.class)
public abstract class FontSamplerMixin {
   @Shadow
   @Final
   private TextRenderable renderable;

   @Inject(method = "textureSetup", at = @At("HEAD"), cancellable = true)
   private void nexoesp$smooth(CallbackInfoReturnable<TextureSetup> var1) {
      if (ef.b(this.renderable.textureView())) {
         var1.setReturnValue(
            TextureSetup.singleTextureWithLightmap(this.renderable.textureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR))
         );
      }
   }
}
