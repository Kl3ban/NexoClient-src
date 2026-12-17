package nx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;

public class cq extends cn {
   public final fa a = this.a(new fa("Tryb", "Self", "Self", "Friends", "Everyone"));
   public final fe b = this.a(new fe("Twój nick zamień na", "Ja", "np. Ja", 16, false));
   public final fe c = this.a(new fe("Inni gracze jako", "Gracz", "np. Gracz", 16, false));
   private volatile Pattern d;
   private volatile Map<String, String> e = Map.of();
   private String f = "";
   private int g;

   public cq() {
      super("nameprotect", "NameProtect", "Ukrywa nicki (twój, znajomych albo wszystkich).", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.d = null;
      this.e = Map.of();
      this.f = "";
   }

   @Override
   public void a(Minecraft var1) {
      if (this.g++ % 10 == 0 && var1.player != null) {
         String var2 = var1.getUser().getName();
         HashMap var3 = new HashMap();
         var3.put(var2, this.b.d().isEmpty() ? "Ja" : this.b.d());
         if (!this.a.a("Self") && var1.getConnection() != null) {
            ArrayList var4 = new ArrayList();

            for (PlayerInfo var6 : var1.getConnection().getOnlinePlayers()) {
               var4.add(var6.getProfile().name());
            }

            var4.sort(String.CASE_INSENSITIVE_ORDER);
            int var11 = 1;
            String var13 = this.c.d().isEmpty() ? "Gracz" : this.c.d();

            for (String var8 : var4) {
               if (!var8.equals(var2)) {
                  boolean var9 = this.a.a("Everyone") || co.aL != null && co.aL.a(var8);
                  if (var9) {
                     var3.put(var8, this.a.a("Friends") ? "Znajomy" + var11++ : var13 + var11++);
                  }
               }
            }
         }

         String var10 = this.a.d() + "|" + var3;
         if (!var10.equals(this.f)) {
            this.f = var10;
            ArrayList var12 = new ArrayList(var3.keySet());
            var12.removeIf(var0 -> var0 == null || var0.length() < 2);
            var12.sort((var0, var1x) -> var1x.length() - var0.length());
            StringBuilder var14 = new StringBuilder();

            for (String var16 : var12) {
               if (!var14.isEmpty()) {
                  var14.append('|');
               }

               var14.append(Pattern.quote(var16));
            }

            this.e = var3;
            this.d = var14.isEmpty() ? null : Pattern.compile("(?<![A-Za-z0-9_])(" + var14 + ")(?![A-Za-z0-9_])");
         }
      }
   }

   public String a(String var1) {
      Pattern var2 = this.d;
      if (var2 != null && var1 != null && !var1.isEmpty() && this.m()) {
         Matcher var3 = var2.matcher(var1);
         if (!var3.find()) {
            return var1;
         } else {
            Map var4 = this.e;
            StringBuilder var5 = new StringBuilder();

            do {
               String var6 = var4.getOrDefault(var3.group(1), var3.group(1));
               var3.appendReplacement(var5, Matcher.quoteReplacement(var6));
            } while (var3.find());

            var3.appendTail(var5);
            return var5.toString();
         }
      } else {
         return var1;
      }
   }
}
