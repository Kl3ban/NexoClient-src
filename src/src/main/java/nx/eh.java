package nx;

import com.mojang.blaze3d.GpuFormat;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.pipeline.TextureTarget;
import com.mojang.blaze3d.resource.CrossFrameResourcePool;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.Identifier;
import org.joml.Vector4f;

public final class eh {
   private static final CrossFrameResourcePool a = new CrossFrameResourcePool(3);
   private static RenderTarget b;
   private static boolean c;
   private static int d;
   private static Identifier e;

   private eh() {
   }

   public static void a(int var0, double var1) {
      d = var0 == 0 ? 0 : 0xFF000000 | var0;
      if (var0 != 0) {
         e = Identifier.fromNamespaceAndPath("nexoesp", "hand_fire_" + Math.max(1L, Math.min(4L, Math.round(var1 * 4.0))) * 25L);
      }
   }

   public static void a(int var0, int var1) {
      d = 0xFF000000 | var0;
      e = Identifier.fromNamespaceAndPath("nexoesp", "hand_shader_" + var1);
   }

   public static RenderTarget a() {
      return c ? b : null;
   }

   public static int a(int var0) {
      if (d == 0) {
         return var0;
      } else {
         a(Minecraft.getInstance());
         return d;
      }
   }

   public static boolean b() {
      return c;
   }

   private static void a(Minecraft var0) {
      if (!c) {
         int var1 = var0.getWindow().getWidth();
         int var2 = var0.getWindow().getHeight();
         if (b == null) {
            b = new TextureTarget("Nexo hand fire", var1, var2, true, GpuFormat.RGBA8_UNORM);
         } else if (b.width != var1 || b.height != var2) {
            b.resize(var1, var2);
         }

         RenderSystem.getDevice().createCommandEncoder().clearColorAndDepthTextures(b.getColorTexture(), new Vector4f(0.0F), b.getDepthTexture(), 0.0);
         c = true;
      }
   }

   public static void c() {
      d = 0;
      if (c) {
         c = false;
         Minecraft var0 = Minecraft.getInstance();
         PostChain var1 = var0.getShaderManager().getPostChain(e, LevelTargetBundle.MAIN_TARGETS);
         if (var1 != null) {
            var1.process(b, a);
            a.endFrame();
            b.blitAndBlendToTexture(var0.gameRenderer.mainRenderTarget().getColorTextureView(), var0.gameRenderer.mainRenderTarget().getDepthTextureView());
         }
      }
   }
}
