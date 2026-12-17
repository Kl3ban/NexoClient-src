package nx;

import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;

// Renamed from `do` (its name in the shipped jar): `do` is a Java keyword
// and cannot be declared in source. Behaviour is otherwise unchanged.
public class do_ extends bx {
   private static final int b = 124;
   private static final int c = 34;
   public final ew a = this.a(new ew("Tło", true));
   private float d = 1.0F;

   public do_() {
      super("targethud", "TargetHUD", "Życie i odległość celu, z którym walczysz.", -1, false, 0.66, 0.62);
   }

   @Override
   public boolean d() {
      return dp.a(Minecraft.getInstance()) != null;
   }

   @Override
   public int e() {
      return 124;
   }

   @Override
   public int f() {
      return 34;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      Minecraft var4 = Minecraft.getInstance();
      Object var5 = dp.a(var4);
      if (var5 == null && var3) {
         var5 = var4.player;
      }

      if (var5 != null) {
         Font var6 = ef.a();
         if (this.a.b()) {
            en.c(var1, 0, 0, 124, 34);
         }

         float var7 = var5.getHealth() + var5.getAbsorptionAmount();
         float var8 = Math.max(0.0F, Math.min(1.0F, var5.getHealth() / Math.max(1.0F, var5.getMaxHealth())));
         this.d = this.d + (var8 - this.d) * 0.15F;
         String var9 = String.format(Locale.ROOT, "%.1f HP", var7);
         String var10 = String.format(Locale.ROOT, "%.1f m", var4.player.distanceTo((Entity)var5));
         ef.a(var1, en.a(en.a(var6, var5.getName().getString(), 110)), 7.0, 5.0, en.b());
         ef.a(var1, var9, 7.0, 16.0, en.a());
         ef.a(var1, var10, (double)(117 - ef.b(var10)), 16.0, -1775376);
         eq.a(var1, 7, 27, 117, 30, 1, 1358954495);
         int var11 = Math.round(110.0F * this.d);
         if (var11 > 1) {
            eq.a(var1, 7, 27, 7 + var11, 30, 1, this.d > 0.5F ? -12723068 : (this.d > 0.25F ? -19131 : -2075307));
         }
      }
   }
}
