package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Items;
import org.lwjgl.glfw.GLFW;
import pl.nexo.esp.mixin.HandledScreenAccessor;
import pl.nexo.esp.mixin.MouseInvoker;

public class an extends cn {
   public final fa a = this.a(new fa("Tryb", "Natychmiast", "Natychmiast", "Przez ekwipunek"));
   public final ew b = this.a(new ew("Tylko przy niskim HP", false));
   public final fb c = this.a(new fb("Próg HP", 10.0, 1.0, 20.0, 1.0, ""));
   public final fb d = this.a(new fb("Opóźnienie", 1.0, 0.0, 10.0, 1.0, " t"));
   public final fb e = this.a(new fb("Czas ruchu myszki", 5.0, 1.0, 15.0, 1.0, " t"));
   public final fb f = this.a(new fb("Zamknij ekwipunek po", 2.0, 0.0, 10.0, 1.0, " t"));
   private int g;
   private int h;
   private int i;
   private double j;
   private double k;

   public an() {
      super("autototem", "AutoTotem", "Wkłada totem do drugiej ręki.", ar.a, -1, false);
      this.e.g = () -> this.a.a("Przez ekwipunek");
      this.f.g = () -> this.a.a("Przez ekwipunek");
   }

   @Override
   protected void b() {
      this.h = 0;
   }

   private boolean d(Minecraft var1) {
      if (var1.player.getOffhandItem().is(Items.TOTEM_OF_UNDYING)) {
         return false;
      } else {
         return this.b.b() && var1.player.getHealth() + var1.player.getAbsorptionAmount() > this.c.d() ? false : bz.b(var1, Items.TOTEM_OF_UNDYING) >= 0;
      }
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.gameMode != null) {
         if (this.a.a("Przez ekwipunek")) {
            this.e(var1);
         } else {
            this.h = 0;
            if (this.g > 0) {
               this.g--;
            } else if (bz.a(var1) && this.d(var1)) {
               int var2 = bz.b(var1, Items.TOTEM_OF_UNDYING);
               bz.a(var1, bz.a(var2), 40, ContainerInput.SWAP);
               this.g = this.d.d().intValue();
            }
         }
      }
   }

   private void e(Minecraft var1) {
      switch (this.h) {
         case 0:
            if (this.g > 0) {
               this.g--;
               return;
            }

            if (var1.gui.screen() != null || !this.d(var1)) {
               return;
            }

            var1.gui.setScreen(new InventoryScreen(var1.player));
            this.j = var1.mouseHandler.xpos();
            this.k = var1.mouseHandler.ypos();
            this.h = 1;
            this.i = 0;
            break;
         case 1:
            if (!(var1.gui.screen() instanceof InventoryScreen var2)) {
               this.h = 0;
               return;
            }

            Slot var13 = a(var2);
            if (var13 == null) {
               this.f(var1);
               return;
            }

            HandledScreenAccessor var4 = (HandledScreenAccessor)var2;
            double var5 = var1.getWindow().getGuiScale();
            double var7 = (var4.nexoesp$x() + var13.x + 8) * var5;
            double var9 = (var4.nexoesp$y() + var13.y + 8) * var5;
            this.i++;
            float var11 = Math.min(1.0F, (float)this.i / Math.max(1, this.e.d().intValue()));
            float var12 = 1.0F - (1.0F - var11) * (1.0F - var11);
            a(var1, this.j + (var7 - this.j) * var12, this.k + (var9 - this.k) * var12);
            if (var11 >= 1.0F) {
               var1.gameMode.handleContainerInput(var2.getMenu().containerId, var13.index, 40, ContainerInput.SWAP, var1.player);
               this.h = 2;
               this.i = 0;
            }
            break;
         default:
            if (!(var1.gui.screen() instanceof InventoryScreen)) {
               this.h = 0;
               return;
            }

            if (this.i++ < this.f.d()) {
               return;
            }

            this.f(var1);
      }
   }

   private void f(Minecraft var1) {
      if (var1.gui.screen() instanceof InventoryScreen) {
         var1.player.closeContainer();
      }

      this.h = 0;
      this.g = this.d.d().intValue();
   }

   private static Slot a(InventoryScreen var0) {
      for (Slot var2 : var0.getMenu().slots) {
         if (var2.container instanceof Inventory && var2.getContainerSlot() < 36 && var2.getItem().is(Items.TOTEM_OF_UNDYING)) {
            return var2;
         }
      }

      return null;
   }

   private static void a(Minecraft var0, double var1, double var3) {
      long var5 = var0.getWindow().handle();
      GLFW.glfwSetCursorPos(var5, var1, var3);
      ((MouseInvoker)var0.mouseHandler).nexoesp$move(var5, var1, var3);
   }
}
