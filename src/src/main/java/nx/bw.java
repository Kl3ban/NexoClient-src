package nx;

import net.minecraft.client.Minecraft;

public class bw extends cn {
   public bw() {
      super("hudeditor", "HUD Editor", "Przesuwanie elementów HUD myszką.", ar.f, -1, false);
   }

   @Override
   public boolean b_() {
      return false;
   }

   @Override
   public void a_(Minecraft var1) {
      if (r.a()) {
         if (var1.gui.screen() == null || var1.gui.screen() instanceof c) {
            var1.gui.setScreen(new g(var1.gui.screen()));
         }
      }
   }
}
