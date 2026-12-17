package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

public final class cs {
   public static final SoundEvent a = a("bell");
   public static final SoundEvent b = a("crystal");
   public static final SoundEvent c = a("drop");
   public static final SoundEvent d = a("open");

   private cs() {
   }

   private static SoundEvent a(String var0) {
      return SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath("nexoesp", var0));
   }

   public static void a(SoundEvent var0, float var1, double var2) {
      Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(var0, var1, (float)(var2 / 100.0)));
   }
}
