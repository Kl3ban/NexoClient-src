package nx;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.resources.Identifier;
import org.joml.Matrix3x2f;

public final class ek {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   static final RenderPipeline g = RenderPipelines.register(
      RenderPipeline.builder()
         .withBindGroupLayout(BindGroupLayouts.MATRICES_PROJECTION)
         .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
         .withLocation(Identifier.fromNamespaceAndPath("nexoesp", "pipeline/liquid_glass"))
         .withVertexShader(Identifier.fromNamespaceAndPath("nexoesp", "core/liquid_glass"))
         .withFragmentShader(Identifier.fromNamespaceAndPath("nexoesp", "core/liquid_glass"))
         .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
         .withVertexBinding(0, DefaultVertexFormat.ENTITY)
         .withPrimitiveTopology(PrimitiveTopology.QUADS)
         .withCull(false)
         .build()
   );
   private static GpuTexture h;
   private static GpuTextureView i;
   private static boolean j;

   private ek() {
   }

   static int a(int var0) {
      return var0 < 3 ? 0 : (int)(System.currentTimeMillis() % 16000L * 2048L / 16000L);
   }

   public static void a() {
   }

   private static TextureSetup c() {
      RenderTarget var0 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
      if (h == null || h.getWidth(0) != var0.width || h.getHeight(0) != var0.height) {
         if (h != null) {
            i.close();
            h.close();
         }

         h = RenderSystem.getDevice().createTexture(() -> "Nexo liquid glass", 15, var0.getColorTexture().getFormat(), var0.width, var0.height, 1, 1);
         i = RenderSystem.getDevice().createTextureView(h);
      }

      j = true;
      return TextureSetup.singleTexture(i, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
   }

   public static void b() {
      if (j) {
         j = false;
         RenderTarget var0 = Minecraft.getInstance().gameRenderer.mainRenderTarget();
         if (h.getWidth(0) == var0.width && h.getHeight(0) == var0.height) {
            RenderSystem.getDevice().createCommandEncoder().copyTextureToTexture(var0.getColorTexture(), h, 0, 0, 0, 0, 0, var0.width, var0.height);
         }
      }
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, float var5, int var6, int var7, int var8, int var9) {
      if (var3 > var1 && var4 > var2 && var9 > 0) {
         float var10 = (var3 - var1) / 2.0F;
         float var11 = (var4 - var2) / 2.0F;
         int var12 = var8 == 3 ? 12 : (var8 == 0 ? 6 : (var8 != 1 && var8 != 2 ? 0 : 1));
         Matrix3x2f var13 = new Matrix3x2f(var0.pose());
         ScreenRectangle var14 = var0.scissorStack.peek();
         ScreenRectangle var15 = new ScreenRectangle(var1 - var12, var2 - var12, var3 - var1 + 2 * var12, var4 - var2 + 2 * var12).transformMaxBounds(var13);
         if (var14 != null) {
            var15 = var14.intersection(var15);
         }

         if (var15 != null) {
            var0.guiRenderState
               .addGuiElement(
                  new ek.a(
                     var13,
                     var1 + var10,
                     var2 + var11,
                     var10,
                     var11,
                     var12,
                     Math.min(var5, Math.min(var10, var11)),
                     var6,
                     var7,
                     var8,
                     Math.min(255, var9),
                     c(),
                     var14,
                     var15
                  )
               );
         }
      }
   }

   record a(
      Matrix3x2f a, float b, float c, float d, float e, float f, float g, int h, int i, int j, int k, TextureSetup l, ScreenRectangle m, ScreenRectangle n
   ) implements GuiElementRenderState {
      @Override
      public void buildVertices(VertexConsumer var1) {
         int var2 = ek.a(this.j);

         for (int var3 = 0; var3 < 4; var3++) {
            float var4 = var3 < 2 ? -this.d - this.f : this.d + this.f;
            float var5 = var3 != 0 && var3 != 3 ? this.e + this.f : -this.e - this.f;
            var1.addVertexWith2DPose(this.a, this.b + var4, this.c + var5)
               .setColor(this.h)
               .setUv(var4, var5)
               .setUv1(Math.round(this.d * 8.0F), Math.round(this.e * 8.0F))
               .setUv2(Math.round(this.g * 8.0F) + var2 % 128 * 256, this.j * 256 + this.k + var2 / 128 * 2048)
               .setNormal((this.i >> 16 & 0xFF) / 255.0F, (this.i >> 8 & 0xFF) / 255.0F, (this.i & 0xFF) / 255.0F);
         }
      }

      @Override
      public RenderPipeline pipeline() {
         return ek.g;
      }

      @Override
      public TextureSetup textureSetup() {
         return this.l;
      }

      @Override
      public ScreenRectangle scissorArea() {
         return this.m;
      }

      @Override
      public ScreenRectangle bounds() {
         return this.n;
      }
   }
}
