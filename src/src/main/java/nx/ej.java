package nx;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public enum ej {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h,
   i,
   j;

   public static final int k = 10;

   public void a(GuiGraphicsExtractor var1, int var2, int var3, int var4) {
      int var5 = ef.b(1.0F);
      int var6 = 10 * var5;
      var1.blit(
         RenderPipelines.GUI_TEXTURED,
         Identifier.fromNamespaceAndPath("nexoesp", "textures/gui/icons_" + var5 + ".png"),
         var2,
         var3,
         this.ordinal() * var6,
         0.0F,
         10,
         10,
         var6,
         var6,
         var6 * values().length,
         var6,
         var4
      );
   }
}
