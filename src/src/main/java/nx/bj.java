package nx;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity.RemovalReason;

public class bj extends cn {
   private static final int a = -424242;
   private RemotePlayer b;

   public bj() {
      super("fakeplayer", "FakePlayer", "Tworzy kopię gracza do testów (widzisz ją tylko ty).", ar.b, -1, false);
   }

   @Override
   public boolean a_() {
      return false;
   }

   @Override
   protected void c() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null && var1.level != null) {
         this.b = new RemotePlayer(var1.level, new GameProfile(UUID.randomUUID(), "FakePlayer"));
         this.b.copyPosition(var1.player);
         this.b.setYHeadRot(var1.player.getYHeadRot());
         this.b.setYBodyRot(var1.player.getVisualRotationYInDegrees());
         this.b.getInventory().replaceWith(var1.player.getInventory());
         this.b.setHealth(var1.player.getHealth());
         this.b.setId(-424242);
         var1.level.addEntity(this.b);
      } else {
         this.n();
      }
   }

   @Override
   protected void b() {
      Minecraft var1 = Minecraft.getInstance();
      if (this.b != null && var1.level != null && var1.level.getEntity(-424242) == this.b) {
         var1.level.removeEntity(-424242, RemovalReason.DISCARDED);
      }

      this.b = null;
   }
}
