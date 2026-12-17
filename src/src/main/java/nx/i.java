package nx;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class i extends Screen {
   private static final int a = 240;
   private static final int b = 52;
   private final Screen c;
   private Button d;
   private Button e;
   private int f;

   public i(Screen var1) {
      super(Component.literal("Nexo Client"));
      this.c = var1;
   }

   @Override
   protected void init() {
      int var1 = (this.width - 240) / 2;
      this.f = Math.max(64, this.height / 2 - 40);
      this.d = this.addWidget(Button.builder(Component.literal("English"), var1x -> this.a("English")).bounds(var1, this.f + 40, 117, 24).build());
      this.e = this.addWidget(Button.builder(Component.literal("Polski"), var1x -> this.a("Polski")).bounds(var1 + 120 + 3, this.f + 40, 117, 24).build());
   }

   private void a(String var1) {
      co.aJ.a.a((String)var1);
      co.aJ.b.a(true);
      nx.a.b();
      if (this.minecraft != null) {
         this.minecraft.gui.setScreen(this.c);
      }
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      super.extractRenderState(var1, var2, var3, var4);
      Font var5 = ef.a();
      int var6 = this.width / 2;
      el.a(var1, var6 - 26, this.f - 52 - 6, 52);
      var1.centeredText(var5, ef.a("Choose your language"), var6, this.f + 2, -1);
      var1.centeredText(var5, Component.literal("Wybierz swój język"), var6, this.f + 16, -5592406);
      this.a(var1, var5, this.d, "English", var2, var3);
      this.a(var1, var5, this.e, "Polski", var2, var3);
      var1.centeredText(var5, Component.literal("ClickGUI → Client → ClickGUI → Language"), var6, this.f + 74, -8947849);
   }

   private void a(GuiGraphicsExtractor var1, Font var2, Button var3, String var4, int var5, int var6) {
      int var7 = var3.getX();
      int var8 = var3.getY();
      int var9 = var3.getWidth();
      int var10 = var3.getHeight();
      boolean var11 = p.a(var5, var6, var7, var8, var9, var10) || var3.isFocused();
      p.a(var1, var7, var8, var7 + var9, var8 + var10, var11 ? p.a(255) : p.a(144));
      var1.text(var2, var4, var7 + (var9 - var2.width(var4)) / 2, var8 + (var10 - 8) / 2, -1, false);
   }

   @Override
   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      super.extractBackground(var1, var2, var3, var4);
      p.c();
      int var5 = (this.width - 240) / 2;
      p.a(var1, var5 - 16, this.f - 52 - 14, var5 + 240 + 16, this.f + 90, p.a);
   }
}
