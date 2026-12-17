package nx;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleConsumer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class g extends Screen implements n {
   private static final int a = 4;
   private final Screen b;
   private final h c = new h(this);
   private o d;
   private DoubleConsumer e;
   private ez f;
   private bx g;
   private int h;
   private int i;
   private boolean j;
   private boolean k;

   public g(Screen var1) {
      super(Component.literal("HUD Editor"));
      this.b = var1;
   }

   private static List<bx> a() {
      ArrayList var0 = new ArrayList();

      for (cn var2 : co.a) {
         if (var2 instanceof bx var3 && var3.m()) {
            var0.add(var3);
         }
      }

      return var0;
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      super.extractRenderState(var1, var2, var3, var4);
      int var5 = 822083583;
      var1.fill(this.width / 2, 0, this.width / 2 + 1, this.height, this.g != null && this.j ? p.a(144) : var5);
      var1.fill(0, this.height / 2, this.width, this.height / 2 + 1, this.g != null && this.k ? p.a(144) : var5);
      bx var6 = this.c.a(var2, var3) ? null : this.a(var2, var3);

      for (bx var8 : a()) {
         int var9 = var8.a(this.width);
         int var10 = var8.b(this.height);
         int var11 = var8.j();
         int var12 = var8.k();
         boolean var13 = var8.m();
         var8.b(var1, var4, true);
         if (!var13) {
            var1.fill(var9, var10, var9 + var11, var10 + var12, -1610612736);
         }

         int var14 = var8 != this.g && var8 != var6 ? p.a(var13 ? 128 : 64) : p.d();
         var1.outline(var9 - 1, var10 - 1, var11 + 2, var12 + 2, var14);
         if (var8 == this.g || var8 == var6) {
            String var15 = var8.y + (var13 ? "" : " (wył)") + "  " + String.format("%.2fx", var8.i());
            int var16 = var10 - 10 < 0 ? var10 + var12 + 2 : var10 - 10;
            var1.text(ef.a(), var15, var9, var16, var13 ? p.h : p.j, true);
         }
      }

      this.a(var1);
      if (this.f != null) {
         this.b(var1);
      }

      this.c.a(var1, var2, var3, this.width, this.height);
   }

   @Override
   public void extractBackground(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      if (this.minecraft == null || this.minecraft.level == null) {
         super.extractBackground(var1, var2, var3, var4);
      } else if (co.aJ.j.b()) {
         var1.fill(0, 0, this.width, this.height, 1342177280);
      }
   }

   private void a(GuiGraphicsExtractor var1) {
      Font var2 = ef.a();
      String[] var3 = new String[]{"LPM", "Kółko", "PPM", "ESC"};
      String[] var4 = new String[]{"przesuń", "skala", "menu widgetów", "wróć"};
      byte var5 = 14;
      int var6 = 0;

      for (int var7 = 0; var7 < var3.length; var7++) {
         var6 += var2.width(nx.b.a(var3[var7])) + 10 + 5 + var2.width(nx.b.a(var4[var7])) + (var7 < var3.length - 1 ? var5 : 0);
      }

      int var13 = (this.width - var6) / 2;
      byte var8 = 12;
      eq.a(var1, var13 - 10, var8 - 6, var13 + var6 + 10, var8 + 18, 8, -535949546);

      for (int var9 = 0; var9 < var3.length; var9++) {
         String var10 = nx.b.a(var3[var9]);
         String var11 = nx.b.a(var4[var9]);
         int var12 = var2.width(var10) + 10;
         eq.a(var1, var13, var8 - 2, var13 + var12, var8 + 12, 4, p.d());
         var1.text(var2, var10, var13 + 5, var8 + 1, -16052976, false);
         var13 += var12 + 5;
         var1.text(var2, var11, var13, var8 + 1, -1, false);
         var13 += var2.width(var11) + var5;
      }
   }

   private void b(GuiGraphicsExtractor var1) {
      var1.centeredText(ef.a(), "Wciśnij klawisz lub przycisk myszy  •  ESC / DEL = brak", this.width / 2, this.height - 46, -171);
   }

   @Override
   public void a(o var1) {
      if (this.d != null) {
         this.d.d = false;
      }

      this.d = var1;
      if (var1 != null) {
         var1.d = true;
      }
   }

   @Override
   public void a(DoubleConsumer var1, double var2) {
      this.e = var1;
      var1.accept(var2);
   }

   @Override
   public void a(ez var1) {
      this.f = var1;
   }

   @Override
   public boolean b(ez var1) {
      return this.f == var1;
   }

   @Override
   public boolean keyPressed(KeyEvent var1) {
      int var2 = var1.key();
      int var3 = var1.scancode();
      int var4 = var1.modifiers();
      if (this.f == null) {
         if (this.d != null) {
            this.d.a(var2, var4);
            if (!this.d.d) {
               this.d = null;
            }

            return true;
         } else if (var2 == 256 && this.c.a()) {
            this.c.b();
            return true;
         } else {
            return super.keyPressed(var1);
         }
      } else {
         boolean var5 = var2 == 256 || var2 == 261 || var2 == 259;
         this.a(var5 ? InputConstants.UNKNOWN : InputConstants.getKey(var1));
         return true;
      }
   }

   @Override
   public boolean charTyped(CharacterEvent var1) {
      if (!var1.isAllowedChatCharacter()) {
         return super.charTyped(var1);
      } else {
         char var2 = (char)var1.codepoint();
         boolean var3 = false;
         return this.d != null ? this.d.a(var2) : super.charTyped(var1);
      }
   }

   private void a(Key var1) {
      this.f.d().setKey(var1);
      KeyMapping.resetMapping();
      if (this.minecraft != null) {
         this.minecraft.options.save();
      }

      this.f = null;
   }

   private bx a(double var1, double var3) {
      List var5 = a();

      for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
         bx var7 = (bx)var5.get(var6);
         if (p.a(var1, var3, var7.a(this.width) - 1, var7.b(this.height) - 1, var7.j() + 2, var7.k() + 2)) {
            return var7;
         }
      }

      return null;
   }

   @Override
   public boolean mouseClicked(MouseButtonEvent var1, boolean var2) {
      double var3 = var1.x();
      double var5 = var1.y();
      int var7 = var1.button();
      if (this.f != null) {
         this.a(Type.MOUSE.getOrCreate(var7));
         return true;
      } else if (this.c.a(var3, var5, var7)) {
         return true;
      } else {
         bx var8 = this.a(var3, var5);
         if (var8 == null) {
            if (var7 != 1) {
               return super.mouseClicked(var1, var2);
            } else {
               this.c.a((int)var3, (int)var5, null);
               return true;
            }
         } else {
            if (var7 == 0) {
               this.g = var8;
               this.h = (int)var3 - var8.a(this.width);
               this.i = (int)var5 - var8.b(this.height);
            } else if (var7 == 1) {
               this.c.a((int)var3, (int)var5, var8);
            }

            return true;
         }
      }
   }

   @Override
   public boolean mouseDragged(MouseButtonEvent var1, double var2, double var4) {
      double var6 = var1.x();
      double var8 = var1.y();
      int var10 = var1.button();
      if (this.e != null) {
         this.e.accept(var6);
         return true;
      } else if (this.g == null) {
         return super.mouseDragged(var1, var2, var4);
      } else {
         int var11 = this.g.j();
         int var12 = this.g.k();
         int var13 = (int)var6 - this.h;
         int var14 = (int)var8 - this.i;
         this.j = false;
         this.k = false;
         if (Math.abs(var13) < 4) {
            var13 = 0;
         }

         if (Math.abs(var13 + var11 - this.width) < 4) {
            var13 = this.width - var11;
         }

         if (Math.abs(var13 + var11 / 2 - this.width / 2) < 4) {
            var13 = this.width / 2 - var11 / 2;
            this.j = true;
         }

         if (Math.abs(var14) < 4) {
            var14 = 0;
         }

         if (Math.abs(var14 + var12 - this.height) < 4) {
            var14 = this.height - var12;
         }

         if (Math.abs(var14 + var12 / 2 - this.height / 2) < 4) {
            var14 = this.height / 2 - var12 / 2;
            this.k = true;
         }

         var13 = Math.max(0, Math.min(this.width - var11, var13));
         var14 = Math.max(0, Math.min(this.height - var12, var14));
         this.g.a(var13, var14, this.width, this.height);
         return true;
      }
   }

   @Override
   public boolean mouseReleased(MouseButtonEvent var1) {
      double var2 = var1.x();
      double var4 = var1.y();
      int var6 = var1.button();
      this.e = null;
      this.g = null;
      return super.mouseReleased(var1);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (this.c.a(var1, var3, var7)) {
         return true;
      } else {
         bx var9 = this.a(var1, var3);
         if (var9 == null) {
            return super.mouseScrolled(var1, var3, var5, var7);
         } else {
            int var10 = var9.a(this.width) + var9.j() / 2;
            int var11 = var9.b(this.height) + var9.k() / 2;
            var9.h.a(Double.valueOf(var9.h.d() + Math.signum(var7) * var9.h.d));
            int var12 = Math.max(0, Math.min(this.width - var9.j(), var10 - var9.j() / 2));
            int var13 = Math.max(0, Math.min(this.height - var9.k(), var11 - var9.k() / 2));
            var9.a(var12, var13, this.width, this.height);
            return true;
         }
      }
   }

   @Override
   public boolean isPauseScreen() {
      return false;
   }

   @Override
   public void onClose() {
      if (this.minecraft != null) {
         this.minecraft.gui.setScreen(this.b);
      }
   }

   @Override
   public void removed() {
      nx.a.b();
   }
}
