package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;

public class dv extends cn {
   public final ew a = this.a(new ew("Gracze", true));
   public final ew b = this.a(new ew("Wrogie moby", true));
   public final ew c = this.a(new ew("Pasywne moby", false));
   public final fb d = this.a(new fb("Próg cooldownu", 100.0, 50.0, 100.0, 5.0, "%"));
   public final ew e = this.a(new ew("Pomijaj drużynę", true));
   public final ew f = this.a(new ew("Czekaj na kryta", true));
   public int g;
   public final ew h = this.a(new ew("Bez pustych hitów", true));

   public dv() {
      super("triggerbot", "TriggerBot", "Atakuje, gdy cel jest pod celownikiem.", ar.a, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.gameMode != null && var1.gui.screen() == null) {
         if (this.f.b()) {
            ay.c(var1.player);
         }

         if (!var1.player.isUsingItem() && !aq.a(var1.player)) {
            if (this.h.b() && var1.getCameraEntity() != null) {
               var1.hitResult = var1.player.raycastHitResult(1.0F, var1.getCameraEntity());
            }

            if (var1.hitResult instanceof EntityHitResult var2) {
               if (var2.getEntity() instanceof LivingEntity var6 && var6.isAlive()) {
                  if (this.a(var1, var6)) {
                     if (!this.h.b() || var6.hurtTime <= d(var1)) {
                        boolean var7 = this.f.b() && ay.e(var1.player);
                        if (var7 || !(var1.player.getAttackStrengthScale(0.5F) < this.d.d() / 100.0)) {
                           if (!this.f.b() || !ay.f(var1.player)) {
                              boolean var5 = this.f.b() && ay.g(var1.player);
                              this.g++;
                              var1.gameMode.attack(var1.player, var6);
                              var1.player.swing(InteractionHand.MAIN_HAND);
                              if (var5) {
                                 ay.h(var1.player);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static int d(Minecraft var0) {
      PlayerInfo var1 = var0.getConnection() == null ? null : var0.getConnection().getPlayerInfo(var0.player.getUUID());
      return var1 == null ? 0 : Math.min(10, var1.getLatency() / 50);
   }

   private boolean a(Minecraft var1, LivingEntity var2) {
      if (this.e.b() && var1.player.isAlliedTo(var2)) {
         return false;
      } else if (co.aL != null && co.aL.b(var2)) {
         return false;
      } else if (!(var2 instanceof Player var3)) {
         if (var2 instanceof Enemy) {
            return this.b.b();
         } else {
            return var2 instanceof Mob ? this.c.b() : false;
         }
      } else {
         return this.a.b() && !var3.isSpectator() && !var3.isCreative();
      }
   }
}
