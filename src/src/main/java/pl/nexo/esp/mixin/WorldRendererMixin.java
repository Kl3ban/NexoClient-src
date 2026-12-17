package pl.nexo.esp.mixin;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.resources.Identifier;
import nx.co;
import nx.eh;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LevelRenderer.class)
public abstract class WorldRendererMixin {
   @ModifyArg(
      method = "render",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ShaderManager;getPostChain(Lnet/minecraft/resources/Identifier;Ljava/util/Set;)Lnet/minecraft/client/renderer/PostChain;"
      ),
      index = 0,
      require = 0
   )
   private Identifier nexoesp$fireOutline(Identifier var1) {
      return co.E != null && co.E.m() ? co.E.a(var1) : var1;
   }

   @Inject(method = "entityOutlineTarget", at = @At("HEAD"), cancellable = true)
   private void nexoesp$handFireTarget(CallbackInfoReturnable<RenderTarget> var1) {
      RenderTarget var2 = eh.a();
      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }
}
