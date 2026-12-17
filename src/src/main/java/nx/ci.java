package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class ci extends cn {
   public final fb a = this.a(new fb("Kąt odrzutu", 180.0, -180.0, 180.0, 5.0, "°"));
   public final ew b = this.a(new ew("Tylko gracze", true));
   private boolean c;

   public ci() {
      super("kbdisplacement", "Knockback Displacement", "Uderzony cel leci do ciebie zamiast od ciebie (180° = przyciąganie).", ar.a, -1, false);
   }

   public void a(Entity var1) {
      this.c = false;
      if (this.m() && var1 instanceof LivingEntity) {
         if (!this.b.b() || var1 instanceof Player) {
            LocalPlayer var2 = Minecraft.getInstance().player;
            if (var2 != null && var2.connection != null) {
               double var3 = var1.getX() - var2.getX();
               double var5 = var1.getZ() - var2.getZ();
               float var7 = (float)(Math.toDegrees(Math.atan2(var5, var3)) - 90.0);
               float var8 = Mth.wrapDegrees(var7 + this.a.d().floatValue());
               var2.connection.send(new Rot(var8, var2.getXRot(), var2.onGround(), var2.horizontalCollision));
               this.c = true;
            }
         }
      }
   }

   public void e() {
      if (this.c) {
         this.c = false;
         LocalPlayer var1 = Minecraft.getInstance().player;
         if (var1 != null && var1.connection != null) {
            var1.connection.send(new Rot(var1.getYRot(), var1.getXRot(), var1.onGround(), var1.horizontalCollision));
         }
      }
   }
}
