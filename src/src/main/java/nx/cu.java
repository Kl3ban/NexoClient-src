package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public class cu extends cn {
   public cu() {
      super("nojumpdelay", "No Jump Delay", "Brak przerwy między skokami przy trzymaniu spacji.", ar.c, -1, false);
   }

   public boolean a(Entity var1) {
      return this.m() && var1 == Minecraft.getInstance().player;
   }
}
