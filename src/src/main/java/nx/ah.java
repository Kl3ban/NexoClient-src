package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;

public class ah extends cn {
   public final ew a = this.a(new ew("Przy niskim HP", true));
   public final fb b = this.a(new fb("Próg HP", 6.0, 1.0, 19.0, 1.0, ""));
   public final ew c = this.a(new ew("Gdy gracz w pobliżu", false));
   public final fb d = this.a(new fb("Zasięg gracza", 16.0, 4.0, 64.0, 1.0, " m"));

   public ah() {
      super("autoleave", "AutoLeave", "Wychodzi z serwera przy niskim HP / graczu w pobliżu.", ar.b, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.level != null && var1.getConnection() != null) {
         if (!var1.player.isCreative() && !var1.player.isSpectator() && !var1.player.isDeadOrDying()) {
            String var2 = null;
            float var3 = var1.player.getHealth() + var1.player.getAbsorptionAmount();
            if (this.a.b() && var3 <= this.b.d()) {
               var2 = String.format("HP %.1f", var3);
            } else if (this.c.b()) {
               double var4 = this.d.d() * this.d.d();

               for (AbstractClientPlayer var7 : var1.level.players()) {
                  if (var7 != var1.player && var7.getId() >= 0 && var7.distanceToSqr(var1.player) <= var4) {
                     var2 = "gracz " + var7.getName().getString();
                     break;
                  }
               }
            }

            if (var2 != null) {
               this.n();
               nx.a.b();
               var1.getConnection().getConnection().disconnect(Component.literal("[AutoLeave] " + var2));
            }
         }
      }
   }
}
