package nx;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

public final class el {
   public static final Identifier a = Identifier.fromNamespaceAndPath("nexoesp", "icon.png");
   public static final Identifier b = Identifier.fromNamespaceAndPath("nexoesp", "icon_small.png");
   private static final int c = 256;

   private el() {
   }

   public static void a(GuiGraphicsExtractor var0, int var1, int var2, int var3) {
      var0.blit(RenderPipelines.GUI_TEXTURED, var3 <= 24 ? b : a, var1, var2, 0.0F, 0.0F, var3, var3, var3, var3, var3, var3);
   }
}
