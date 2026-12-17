package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class de extends by {
   private static double d = -1.0;
   private static double e;
   private static LivingEntity f;
   private static int g;
   private static int k;
   private static de l;
   public final ew c = this.a(new ew("Licz też moby", false));

   public de() {
      super(
         "reachhud", "Zasięg trafienia", "Z ilu kratek ostatnio trafiłeś gracza.", "Trafienie", 0.82, var0 -> d < 0.0 ? "-" : String.format("%.2f kratki", d)
      );
      l = this;
   }

   public static void a(Player var0, Entity var1) {
      if (l != null && l.m() && var1 instanceof LivingEntity var2) {
         if (var1 instanceof Player || l.c.b()) {
            e = Math.sqrt(var2.getBoundingBox().distanceToSqr(var0.getEyePosition()));
            f = var2;
            g = var2.hurtTime;
            k = 20;
         }
      }
   }

   @Override
   public void a(Minecraft var1) {
      if (f != null) {
         if (f.hurtTime > g) {
            d = e;
            f = null;
         } else {
            g = f.hurtTime;
            if (--k < 0) {
               f = null;
            }
         }
      }
   }
}
