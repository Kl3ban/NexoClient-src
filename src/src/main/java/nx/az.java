package nx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import pl.nexo.esp.mixin.ClientWorldAccessor;

public class az extends cn {
   public final ew a = this.a(new ew("Ukryj zbity kryształ", true));
   public final fb b = this.a(new fb("Najdłużej ukryty", 30.0, 5.0, 60.0, 1.0, " t"));
   private static final Map<Integer, az.a> d = new HashMap<>();
   private static long e;
   public int c;

   public az() {
      super(
         "crystaloptimizer",
         "CrystalOptimizer",
         "Zbity kryształ znika od razu, więc następny stawiasz bez czekania na serwer (jak Marlow's Crystal Optimizer).",
         ar.a,
         -1,
         false
      );
   }

   @Override
   protected void b() {
      d.clear();
   }

   @Override
   public void b(Minecraft var1) {
      e++;
      if (var1.level == null) {
         d.clear();
      } else {
         long var2 = this.b.d().longValue();
         d.entrySet().removeIf(var3 -> e - var3.getValue().a() > var2 || var1.level.getEntity(var3.getKey()) == null);
      }
   }

   public void a(Player var1, Entity var2) {
      if (this.m() && var2 instanceof EndCrystal && var2.isAlive()) {
         if (var1 == Minecraft.getInstance().player) {
            if (!(var1.getAttributeValue(Attributes.ATTACK_DAMAGE) <= 0.0)) {
               d.put(var2.getId(), new az.a(e, e()));
               this.c++;
            }
         }
      }
   }

   private static int e() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.level == null ? 0 : ((ClientWorldAccessor)var0.level).nexoesp$pending().currentSequence();
   }

   public static void a(int var0) {
      d.values().removeIf(var1 -> var1.b() < var0);
   }

   public static boolean a(Entity var0) {
      return !d.isEmpty() && var0 instanceof EndCrystal && d.containsKey(var0.getId()) && co.ag != null && co.ag.m();
   }

   public static boolean b(Entity var0) {
      return a(var0) && co.ag.a.b();
   }

   public static List<Entity> a(List<Entity> var0) {
      if (!d.isEmpty() && Minecraft.getInstance().isSameThread()) {
         boolean var1 = false;

         for (Entity var3 : var0) {
            var1 |= a(var3);
         }

         if (!var1) {
            return var0;
         } else {
            ArrayList var4 = new ArrayList(var0);
            var4.removeIf(az::a);
            return var4;
         }
      } else {
         return var0;
      }
   }

   public static boolean d(Minecraft var0) {
      return var0.hitResult instanceof EntityHitResult var1 && a(var1.getEntity());
   }

   record a(long a, int b) {
   }
}
