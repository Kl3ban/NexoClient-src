package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class t extends cn {
   public final ew a = this.a(new ew("Blokuj pakiety ruchu", true));
   private Vec3 b;
   private Entity c;

   public t() {
      super("airstuck", "AirStuck", "Stoisz w miejscu w powietrzu.", ar.c, -1, false);
   }

   @Override
   public boolean a_() {
      return false;
   }

   @Override
   protected void c() {
      Minecraft var1 = Minecraft.getInstance();
      this.b = var1.player != null ? var1.player.position() : null;
      this.c = var1.player;
   }

   @Override
   protected void b() {
      this.b = null;
      this.c = null;
   }

   @Override
   public void b(Minecraft var1) {
      this.d(var1);
   }

   @Override
   public void a(Minecraft var1) {
      this.d(var1);
   }

   private void d(Minecraft var1) {
      if (var1.player != null) {
         if (this.b == null || this.c != var1.player) {
            this.b = var1.player.position();
            this.c = var1.player;
         }

         var1.player.setDeltaMovement(Vec3.ZERO);
         var1.player.fallDistance = 0.0;
         if (var1.player.position().distanceToSqr(this.b) > 1.0E-6) {
            var1.player.setPos(this.b);
         }
      }
   }

   public boolean a(Entity var1) {
      return this.m() && var1 == Minecraft.getInstance().player;
   }

   public boolean d() {
      return this.m() && this.a.b();
   }
}
