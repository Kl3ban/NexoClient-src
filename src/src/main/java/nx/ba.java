package nx;

import net.minecraft.client.Minecraft;

public class ba extends cn {
   public final fb a = this.a(new fb("FOV", 100.0, 30.0, 150.0, 1.0, "°"));
   public final ew b = this.a(new ew("Zmiany FOV (sprint, łuk, woda)", true));

   public ba() {
      super("customfov", "CustomFOV", "Własne pole widzenia (30–150°), z efektami sprintu i łuku albo stałe.", ar.d, -1, false);
   }

   public float a(float var1) {
      int var2 = Minecraft.getInstance().options.fov().get();
      return this.b.b() && var2 > 0 ? var1 * (float)(this.a.d() / var2) : this.a.d().floatValue();
   }
}
