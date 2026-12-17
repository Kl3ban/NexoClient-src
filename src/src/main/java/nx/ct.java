package nx;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;

public class ct extends cn {
   public final ew a = this.a(new ew("Nudności", true));
   public final ew b = this.a(new ew("Ślepota", true));
   public final ew c = this.a(new ew("Ciemność", true));

   public ct() {
      super("nobadeffects", "NoBadEffects", "Ukrywa złe efekty na ekranie: nudności, ślepotę i ciemność.", ar.d, -1, false);
   }

   public boolean a(Holder<MobEffect> var1) {
      if (this.m() && var1 != null) {
         MobEffect var2 = (MobEffect)var1.value();
         return this.a.b() && var2 == MobEffects.NAUSEA.value()
            || this.b.b() && var2 == MobEffects.BLINDNESS.value()
            || this.c.b() && var2 == MobEffects.DARKNESS.value();
      } else {
         return false;
      }
   }
}
