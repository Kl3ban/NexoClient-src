package nx;

import net.minecraft.client.Minecraft;
import pl.nexo.esp.mixin.MinecraftClientAccessor;

public class bm extends cn {
   public final fb a = this.a(new fb("Opóźnienie", 0.0, 0.0, 4.0, 1.0, " t"));

   public bm() {
      super("fastplace", "FastPlace", "Szybsze stawianie bloków.", ar.b, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      MinecraftClientAccessor var2 = (MinecraftClientAccessor)var1;
      int var3 = this.a.d().intValue();
      if (var2.nexoesp$getItemUseCooldown() > var3) {
         var2.nexoesp$setItemUseCooldown(var3);
      }
   }
}
