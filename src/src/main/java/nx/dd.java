package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public class dd extends cn {
   public final ew a = this.a(new ew("Ping", true));
   public final ew b = this.a(new ew("Tam, gdzie patrzysz", true));
   public final fb c = this.a(new fb("Ping znika po (0 = nie)", 45.0, 0.0, 300.0, 5.0, " s"));
   public final ew d = this.a(new ew("Ping widzi party", true));

   public dd() {
      super("quickwaypoint", "QuickWaypoint", "Pod klawiszem: ping (jeden naraz, widzi go party) albo zwykły waypoint.", ar.d, -1, false);
      this.b.g = this.a::b;
      this.c.g = this.a::b;
      this.d.g = this.a::b;
   }

   @Override
   public boolean b_() {
      return false;
   }

   @Override
   public void a_(Minecraft var1) {
      if (r.a() && var1.player != null) {
         if (!this.a.b()) {
            fg.a(null, fg.f());
         } else {
            BlockPos var2 = var1.player.blockPosition();
            if (this.b.b()) {
               HitResult var3 = var1.player.pick(320.0, 1.0F, false);
               if (var3 instanceof BlockHitResult var4 && var3.getType() == Type.BLOCK) {
                  var2 = var4.getBlockPos().relative(var4.getDirection());
               }
            }

            fg.a(var2.getX(), var2.getY(), var2.getZ(), this.d.b() && ea.a());
         }
      }
   }

   public void e() {
      fg.a(this.c.d());
   }
}
