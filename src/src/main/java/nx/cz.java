package nx;

import net.minecraft.client.Minecraft;

public class cz extends cn {
   public final ew a = this.a(new ew("Wiadomości na czacie gry", true));

   public cz() {
      super("party", "Party", "Czat i wspólne waypointy z innymi graczami Nexo.", ar.f, -1, true);
   }

   @Override
   protected void c() {
      ea.k();
   }

   @Override
   protected void b() {
      ea.l();
   }

   @Override
   public void a(Minecraft var1) {
      ea.a = this.a.b();
      if (!ea.j()) {
         ea.k();
      }
   }
}
