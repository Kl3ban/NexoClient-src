package nx;

import com.mojang.blaze3d.resource.CrossFrameResourcePool;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.Identifier;

public final class em {
   private static final CrossFrameResourcePool a = new CrossFrameResourcePool(3);

   private em() {
   }

   public static void a() {
      if (co.ar != null && co.ar.m()) {
         Minecraft var0 = Minecraft.getInstance();
         PostChain var1 = var0.getShaderManager()
            .getPostChain(Identifier.fromNamespaceAndPath("nexoesp", "motion_blur_" + co.ar.f()), LevelTargetBundle.MAIN_TARGETS);
         if (var1 != null) {
            var1.process(var0.gameRenderer.mainRenderTarget(), a);
            a.endFrame();
         }
      }
   }
}
