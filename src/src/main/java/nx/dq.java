package nx;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class dq extends cn {
   public final ey a = this.a(new ey("Kolor", 5824604));
   public final ey b = this.a(new ey("Drugi kolor", 16770140));
   public final ew c = this.a(new ew("Tęczowy", false));
   public final fb d = this.a(new fb("Ilość", 60.0, 20.0, 150.0, 10.0, ""));
   public final ew e = this.a(new ew("Też mój totem", true));
   public final ew f = this.a(new ew("Licznik totemów", true));
   private final Map<String, Integer> g = new HashMap<>();

   public dq() {
      super("totemeffects", "TotemEffects", "Efekt i licznik, gdy komuś pęka totem.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.g.clear();
   }

   public void a(Entity var1) {
      boolean var2 = var1 == Minecraft.getInstance().player;
      if (!var2 && this.f.b()) {
         String var3 = var1.getName().getString();
         cw.a(cw.a.e, var3, "Zużyte totemy: " + this.g.merge(var3, 1, Integer::sum), this.b.d());
      }

      if (!var2 || this.e.b()) {
         Vec3 var11 = var1.position();
         Vec3 var4 = var11.add(0.0, var1.getBbHeight() * 0.55, 0.0);
         eg.a(var4, 2.2F, this.a.d(), 0);
         eg.a(var11.add(0.0, 0.05, 0.0), eg.b, 2.8F, this.a.d(), 16, 0);
         eg.b(var11.add(0.0, 0.06, 0.0), eg.b, 2.2F, this.b.d(), 22, 4);
         int var5 = this.d.d().intValue();

         for (int var6 = 0; var6 < var5; var6++) {
            int var7 = this.c.b() ? eu.a((double)var6 / var5) : eg.a.nextInt(3) == 0 ? this.b.d() : this.a.d();
            double var8 = var6 * Math.PI * 2.0 / var5 * 5.0;
            Vec3 var10 = var4.add(Math.cos(var8) * 0.5, eg.a(0.45), Math.sin(var8) * 0.5);
            eg.a(var10, new Vec3(Math.cos(var8) * 0.12, 0.06 + eg.a.nextDouble() * 0.14, Math.sin(var8) * 0.12), 34 + eg.a.nextInt(26))
               .a(0.11F, 0.03F)
               .a(16777215, var7, eu.b(var7, 0.5F))
               .a(var4, eg.b, 0.1)
               .a(0.004)
               .b(0.93)
               .h(0.6F)
               .i(0.3F)
               .b(0.0F, 0.5F)
               .c(eg.a.nextInt(8));
         }
      }
   }

   public void b(Entity var1) {
      this.g.remove(var1.getName().getString());
   }
}
