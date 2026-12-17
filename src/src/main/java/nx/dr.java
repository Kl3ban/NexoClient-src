package nx;

import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;

public class dr extends cn {
   public final ey a = this.a(new ey("Kolor", 16733525));
   public final ew b = this.a(new ew("Osobny kolor znajomych", true));
   public final ey c = this.a(new ey("Kolor znajomych", 5635925));
   public final fb d = this.a(new fb("Krycie", 80.0, 10.0, 100.0, 5.0, "%"));
   public final fb e = this.a(new fb("Grubość", 1.5, 0.5, 4.0, 0.5, " px"));
   public final fa f = this.a(new fa("Początek", "Dół ekranu", "Dół ekranu", "Środek ekranu", "Pod celownikiem"));
   public final fb g = this.a(new fb("Start pod celown.", 9.0, 0.0, 40.0, 1.0, " px"));

   public dr() {
      super("tracers", "Tracers", "Linie do graczy.", ar.d, -1, true);
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.level != null && var3.player != null) {
         Window var4 = var3.getWindow();
         double var5 = ep.a();
         double var7 = ep.b();
         double var9 = var5 / 2.0;
         String var13 = this.f.d();

         double var11 = switch (var13) {
            case "Środek ekranu" -> var7 / 2.0;
            case "Pod celownikiem" -> var7 / 2.0 + this.g.d();
            default -> var7;
         };
         float var20 = (float)(this.e.d() / var4.getGuiScale());
         int var21 = (int)Math.round(this.d.d() * 2.55);

         for (AbstractClientPlayer var16 : var3.level.players()) {
            if (var16 != var3.player && !var16.isSpectator()) {
               ep.a var17 = ep.a(var16.getPosition(var2).add(0.0, var16.getBbHeight() / 2.0F, 0.0));
               if (var17 != null) {
                  boolean var18 = this.b.b() && co.aL != null && co.aL.a((Entity)var16);
                  int var19 = var21 << 24 | var18 ? this.c.d() : this.a.d();
                  eq.a(var1, var9, var11, var17.a(), var17.b(), var20, var19);
               }
            }
         }
      }
   }
}
