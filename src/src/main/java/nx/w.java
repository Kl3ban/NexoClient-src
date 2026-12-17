package nx;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class w extends cn {
   public final ew a = this.a(new ew("Gracze", true));
   public final ew b = this.a(new ew("Moby", true));

   public w() {
      super("antiinvis", "AntiInvis", "Widać niewidzialnych graczy i moby (półprzezroczyście).", ar.d, -1, false);
   }

   public boolean a(Entity var1) {
      if (this.m() && var1 instanceof LivingEntity) {
         return var1 instanceof Player ? this.a.b() : this.b.b();
      } else {
         return false;
      }
   }
}
