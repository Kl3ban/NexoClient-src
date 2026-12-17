package nx;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.hurtingprojectile.windcharge.AbstractWindCharge;
import net.minecraft.world.phys.Vec3;

public class dy extends cn {
   public final fb a = this.a(new fb("Zasięg", 3.5, 2.0, 5.0, 0.25, " m"));
   public final ew b = this.a(new ew("Też moje wind charge", false));
   public final ew c = this.a(new ew("Machnij ręką", true));
   private final Set<Integer> e = new HashSet<>();
   public int d;

   public dy() {
      super("windchargedeflect", "WindChargeDeflect", "Sam odbija wind charge, które lecą blisko ciebie.", ar.a, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null && var1.gui.screen() == null) {
         this.e.removeIf(var1x -> var1.level.getEntity(var1x) == null);
         Vec3 var3 = var2.getEyePosition();
         double var4 = this.a.d() * this.a.d();
         Entity var6 = null;

         for (Entity var8 : var1.level.entitiesForRendering()) {
            if (var8 instanceof AbstractWindCharge var9 && !this.e.contains(var8.getId()) && var8.isAlive() && (this.b.b() || var9.getOwner() != var2)) {
               Vec3 var10 = var8.position();
               double var11 = var10.distanceToSqr(var3);
               if (!(var11 > var4)) {
                  Vec3 var13 = var8.getDeltaMovement();
                  if (!(var13.lengthSqr() > 1.0E-4) || !(var13.dot(var3.subtract(var10)) <= 0.0)) {
                     var6 = var8;
                     var4 = var11;
                  }
               }
            }
         }

         if (var6 != null) {
            var1.gameMode.attack(var2, var6);
            if (this.c.b()) {
               var2.swing(InteractionHand.MAIN_HAND);
            }

            this.e.add(var6.getId());
            this.d++;
         }
      }
   }
}
