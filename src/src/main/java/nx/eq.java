package nx;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class eq {
   private eq() {
   }

   public static boolean a() {
      return co.aJ != null && co.aJ.i.a("LiquidGlass");
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      if (a()) {
         int var9 = (var6 >>> 24) / 2 << 24 | var6 & 16777215;
         ek.a(var0, var1, var2, var3, var4, var5 + 3, var9, var7, 0, var8);
      } else {
         a(var0, var1, var2, var3, var4, var5, (var6 >>> 24) * var8 / 255 << 24 | var6 & 16777215, var7);
      }
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      ek.a(var0, var1, var2, var3, var4, var5, var6, 0, 2, 255);
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (a()) {
         a(var0, var1, var2, var3, var4, var5, var6, var7, 255);
      } else {
         ek.a(var0, var1, var2, var3, var4, var5 + 3, var6, var7, 1, 255);
      }
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3, int var4, int var5) {
      ek.a(var0, var1, var2, var3, var4, 4.0F, var5, 0, 2, 255);
   }

   public static void a(
      GuiGraphicsExtractor var0,
      float var1,
      float var2,
      int var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      int var9,
      float var10,
      float var11,
      int var12
   ) {
      Matrix3x2f var13 = new Matrix3x2f(var0.pose());
      ScreenRectangle var14 = var0.scissorStack.peek();
      float var15 = Math.min(Math.min(var1, var4), Math.min(var7, var10));
      float var16 = Math.max(Math.max(var1, var4), Math.max(var7, var10));
      float var17 = Math.min(Math.min(var2, var5), Math.min(var8, var11));
      float var18 = Math.max(Math.max(var2, var5), Math.max(var8, var11));
      ScreenRectangle var19 = new ScreenRectangle(
            (int)Math.floor(var15), (int)Math.floor(var17), Math.max(1, (int)Math.ceil(var16 - var15)), Math.max(1, (int)Math.ceil(var18 - var17))
         )
         .transformMaxBounds(var13);
      if (var14 != null) {
         var19 = var14.intersection(var19);
      }

      if (var19 != null) {
         var0.guiRenderState.addGuiElement(new eq.a(var13, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var14, var19));
      }
   }

   public static void a(GuiGraphicsExtractor var0, double var1, double var3, double var5, double var7, float var9, int var10) {
      double var11 = var5 - var1;
      double var13 = var7 - var3;
      double var15 = Math.sqrt(var11 * var11 + var13 * var13);
      if (!(var15 < 0.5)) {
         float var17 = (float)(-var13 / var15 * var9 / 2.0);
         float var18 = (float)(var11 / var15 * var9 / 2.0);
         a(
            var0,
            (float)var1 + var17,
            (float)var3 + var18,
            var10,
            (float)var5 + var17,
            (float)var7 + var18,
            var10,
            (float)var5 - var17,
            (float)var7 - var18,
            var10,
            (float)var1 - var17,
            (float)var3 - var18,
            var10
         );
      }
   }

   public static void a(GuiGraphicsExtractor var0, float var1, float var2, float var3) {
      Matrix3x2fStack var4 = var0.pose();
      var4.pushMatrix();
      var4.translate(var1, var2);
      var4.scale(var3, var3);
   }

   public static void a(GuiGraphicsExtractor var0) {
      var0.pose().popMatrix();
   }

   public static void b(GuiGraphicsExtractor var0) {
      var0.nextStratum();
   }

   record a(
      Matrix3x2f a, float b, float c, int d, float e, float f, int g, float h, float i, int j, float k, float l, int m, ScreenRectangle n, ScreenRectangle o
   ) implements GuiElementRenderState {
      @Override
      public void buildVertices(VertexConsumer var1) {
         var1.addVertexWith2DPose(this.a, this.b, this.c).setColor(this.d);
         var1.addVertexWith2DPose(this.a, this.e, this.f).setColor(this.g);
         var1.addVertexWith2DPose(this.a, this.h, this.i).setColor(this.j);
         var1.addVertexWith2DPose(this.a, this.k, this.l).setColor(this.m);
      }

      @Override
      public RenderPipeline pipeline() {
         return RenderPipelines.GUI;
      }

      @Override
      public TextureSetup textureSetup() {
         return TextureSetup.noTexture();
      }

      @Override
      public ScreenRectangle scissorArea() {
         return this.n;
      }

      @Override
      public ScreenRectangle bounds() {
         return this.o;
      }
   }
}
