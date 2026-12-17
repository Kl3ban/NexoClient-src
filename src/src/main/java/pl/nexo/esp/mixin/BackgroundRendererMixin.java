package pl.nexo.esp.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import nx.co;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(FogRenderer.class)
public abstract class BackgroundRendererMixin {
   @ModifyArgs(
      method = "updateBuffer(Lnet/minecraft/client/renderer/fog/FogData;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V")
   )
   private void nexoesp$blizzardFog(Args var1) {
      if (co.ac != null && co.ac.m() && Minecraft.getInstance().gameRenderer.mainCamera().getFluidInCamera() == FogType.NONE) {
         co.ac.a(var1.get(2));
      }

      if (co.Z != null && co.Z.m() && !(co.Z.d() <= 0.0F)) {
         Minecraft var2 = Minecraft.getInstance();
         Camera var3 = var2.gameRenderer.mainCamera();
         if (var3.getFluidInCamera() == FogType.NONE && var2.level != null) {
            float var4 = co.Z.d();
            float var5 = var1.<Float>get(6);
            float var6 = Math.max(24.0F, Math.min(var5, 160.0F));
            float var7 = Math.min(var5, (float)(var6 * Math.pow(16.0F / var6, var4)));
            float var8 = Math.min(var7 * Mth.lerp(var4, 0.7F, -0.25F), var7 - 1.0F);
            var1.set(3, var8);
            var1.set(4, var7);
            var1.set(5, Math.min(var1.<Float>get(5), var8));
            var1.set(6, var7);
            var1.set(7, var7);
            var1.set(8, var7);
            Vector4f var9 = var1.get(2);
            float var10 = Mth.clamp(1.0F - var2.level.getSkyDarken() / 11.0F, 0.08F, 1.0F);
            float var11 = 0.82F * var10;
            var9.set(Mth.lerp(var4, var9.x, var11 * 0.96F), Mth.lerp(var4, var9.y, var11 * 0.98F), Mth.lerp(var4, var9.z, var11 * 1.02F), var9.w);
         }
      }
   }
}
