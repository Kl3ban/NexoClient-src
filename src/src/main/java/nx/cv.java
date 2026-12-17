package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

public class cv extends cn {
   public final ew a = this.a(new ew("Z bloków", true));
   public final ew b = this.a(new ew("Przez graczy/moby", true));
   public final ew c = this.a(new ew("Przez wodę", false));

   public cv() {
      super("nopush", "No Push", "Nie wypycha Cię z bloków (ani przez graczy/moby i wodę, jeśli włączone).", ar.c, -1, false);
   }

   private boolean d(Entity var1) {
      return this.m() && var1 == Minecraft.getInstance().player;
   }

   public boolean a(Entity var1) {
      return this.a.b() && this.d(var1);
   }

   public boolean b(Entity var1) {
      return this.b.b() && this.d(var1);
   }

   public boolean c(Entity var1) {
      return this.c.b() && this.d(var1);
   }
}
