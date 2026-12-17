package nx;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;

public class ac extends cn {
   public final fd a = this.a(new fd("Wiadomości (kolejka)", "Wpisz wiadomość i Enter...", 256).b());
   public final fb b = this.a(new fb("Co ile pisać", 30.0, 1.0, 600.0, 1.0, " s"));
   public final fa c = this.a(new fa("Kolejność", "Po kolei", "Po kolei", "Losowo"));
   public final ew d = this.a(new ew("Pętla", true));
   private int g;
   private long h;
   public int e;
   public String f = "";

   public ac() {
      super("autochat", "AutoChat", "Sam pisze wybrane wiadomości: po kolei z kolejki (1, 2, 3... i od nowa) co ustawiony czas.", ar.b, -1, false);
      this.d.g = () -> this.c.a("Po kolei");
   }

   @Override
   protected void c() {
      this.g = 0;
      this.h = 0L;
   }

   @Override
   public boolean a_() {
      return false;
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.getConnection() != null) {
         List var2 = this.a.d();
         if (!var2.isEmpty()) {
            long var3 = System.currentTimeMillis();
            if (var3 >= this.h) {
               String var5;
               if (this.c.a("Losowo")) {
                  var5 = (String)var2.get(ThreadLocalRandom.current().nextInt(var2.size()));
               } else {
                  if (this.g >= var2.size()) {
                     if (!this.d.b()) {
                        this.n();
                        return;
                     }

                     this.g = 0;
                  }

                  var5 = (String)var2.get(this.g++);
               }

               this.a(var1, var5);
               this.h = var3 + Math.round(this.b.d() * 1000.0);
            }
         }
      }
   }

   private void a(Minecraft var1, String var2) {
      if (var2.startsWith("/")) {
         var1.getConnection().sendCommand(var2.substring(1));
      } else {
         var1.getConnection().sendChat(var2);
      }

      this.f = var2;
      this.e++;
   }
}
