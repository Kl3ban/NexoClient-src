package nx;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class au extends bx {
   private static final DateTimeFormatter d = DateTimeFormatter.ofPattern("HH:mm:ss");
   private static final DateTimeFormatter e = DateTimeFormatter.ofPattern("HH:mm");
   private static final DateTimeFormatter f = DateTimeFormatter.ofPattern("dd.MM.yyyy");
   public final ew a = this.a(new ew("Sekundy", true));
   public final ew b = this.a(new ew("Data", false));
   public final ew c = this.a(new ew("Tło", true));

   public au() {
      super("clockhud", "Czas (IRL)", "Prawdziwa godzina i data.", -1, false, 0.0, 0.08);
   }

   private String q() {
      return LocalDateTime.now().format(this.a.b() ? d : e);
   }

   @Override
   public int e() {
      Font var1 = ef.a();
      return 12 + ef.a(en.a(this.a.b() ? "00:00:00" : "00:00")) + 2 + (this.b.b() ? ef.b("00.00.0000") + 6 : 0);
   }

   @Override
   public int f() {
      return 15;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (!by.a(Minecraft.getInstance(), var3)) {
         Font var4 = ef.a();
         if (this.c.b()) {
            en.c(var1, 0, 0, this.e(), 15);
         }

         byte var5 = 3;
         ef.a(var1, en.a(this.q()), 6.0, (double)var5, en.b());
         if (this.b.b()) {
            String var6 = LocalDateTime.now().format(f);
            ef.a(var1, var6, (double)(this.e() - 6 - ef.b(var6)), (double)var5, en.a());
         }
      }
   }
}
