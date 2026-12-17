package nx;

import java.util.List;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.player.Player;

public class cy extends bx {
   private static final int e = 160;
   public final ew a = this.a(new ew("Odległość", true));
   public final ew b = this.a(new ew("HP", true));
   public final ew c = this.a(new ew("Serwer (gdy gra gdzie indziej)", true));
   public final ew d = this.a(new ew("Ukryj siebie", false));

   public cy() {
      super("partyhud", "PartyHUD", "Członkowie party na ekranie.", -1, true, 0.0, 0.1);
   }

   private List<ea.c> c(boolean var1) {
      if (var1 && !ea.a()) {
         return List.of(new ea.c("Lider", true, true), new ea.c("Gracz", true, false), new ea.c("Offline", false, false));
      } else {
         String var2 = Minecraft.getInstance().getUser().getName();
         return ea.c().stream().filter(var2x -> !this.d.b() || !var2x.a().equalsIgnoreCase(var2)).toList();
      }
   }

   @Override
   public boolean d() {
      return ea.a();
   }

   @Override
   public int e() {
      return 160;
   }

   @Override
   public int f() {
      return en.a(1 + Math.max(1, this.c(true).size()), 15);
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (var3 || ea.a()) {
         Minecraft var4 = Minecraft.getInstance();
         Font var5 = ef.a();
         List var6 = this.c(var3);
         String var7 = ea.a() ? ea.b() : "ABC123";
         int var8 = this.a(var1, var5, 0, "Party", en.b(), var7, en.a(), 0);
         if (var6.isEmpty()) {
            this.a(var1, var5, var8, "Tylko ty", -5721926, "", 0, 0);
         } else {
            for (ea.c var10 : var6) {
               int var11 = var10.c() ? -999360 : (var10.b() ? en.b() : -6774616);
               var8 = this.a(var1, var5, var8, var10.a(), var11, this.a(var4, var10, var3, var2), -4142894, var10.b() ? -12723068 : -10722452);
            }
         }
      }
   }

   private int a(GuiGraphicsExtractor var1, Font var2, int var3, String var4, int var5, String var6, int var7, int var8) {
      int var9 = var8 == 0 ? 7 : 16;
      int var10 = var6.isEmpty() ? 0 : ef.b(var6) + 8;
      int var11 = Math.min(160, var9 + ef.a(en.a(var4)) + var10 + 7);
      int var12 = this.l() ? 160 - var11 : 0;
      en.c(var1, var12, var3, var11, 15);
      if (var8 != 0) {
         eq.a(var1, var12 + 7, var3 + 5, var12 + 12, var3 + 10, var8);
      }

      ef.a(var1, en.a(en.a(var2, var4, var11 - var9 - var10 - 7)), (double)(var12 + var9), (double)(var3 + 4), var5);
      if (!var6.isEmpty()) {
         ef.a(var1, var6, (double)(var12 + var11 - 7 - ef.b(var6)), (double)(var3 + 4), var7);
      }

      return var3 + 15 + 3;
   }

   private String a(Minecraft var1, ea.c var2, boolean var3, float var4) {
      if (var3 && !ea.a()) {
         return var2.b() ? "20❤ 34m" : "";
      } else if (var1.level != null && var1.player != null) {
         if (var2.a().equalsIgnoreCase(var1.getUser().getName())) {
            return "ty";
         } else {
            for (Player var6 : var1.level.players()) {
               if (var6.getGameProfile().name().equalsIgnoreCase(var2.a())) {
                  StringBuilder var7 = new StringBuilder();
                  if (this.b.b()) {
                     var7.append(String.format(Locale.ROOT, "%.0f❤", var6.getHealth() + var6.getAbsorptionAmount()));
                  }

                  if (this.a.b()) {
                     if (!var7.isEmpty()) {
                        var7.append(' ');
                     }

                     var7.append((int)var1.player.getPosition(var4).distanceTo(var6.getPosition(var4))).append('m');
                  }

                  return var7.toString();
               }
            }

            if (!var2.b()) {
               return "offline";
            } else {
               String var8 = this.c.b() && !eb.d(var2.a()) ? eb.c(var2.a()) : null;
               return var8 != null && !var8.equals("offline") && !var8.equals("online") ? en.a(ef.a(), var8, 84) : "daleko";
            }
         }
      } else {
         return "";
      }
   }
}
