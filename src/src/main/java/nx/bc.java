package nx;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class bc {
   private static final String a = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ";
   private static final Pattern b = Pattern.compile("§.");
   private static final Pattern c = Pattern.compile("\\p{M}+");
   private static final Pattern d = Pattern.compile("wygrales|wygralas|wygrana|zwyciezyles|zwyciezylas|zwyciestwo|victory|\\byou (have )?(won|win)\\b");
   private static final Pattern e = Pattern.compile("wygra|zwyciez|\\b(winner|winners|won|wins)\\b");
   private static final Pattern f = Pattern.compile(
      "przegrales|przegralas|porazka|zginales|zginelas|nie zyjesz|\\bdefeat\\b|zostal(es|as) (zabit|pokonan|wyelimin|zniszcz)|\\byou (have )?(lost|lose|died)\\b|\\byou were (killed|slain|defeated|eliminated)|killed you|zabil(a)? cie|pokonal(a)? cie"
   );
   private static final Pattern g = Pattern.compile("przegra|\\b(loser|lost)\\b");
   private static final Pattern h = Pattern.compile(
      "zabi|zabojst|pokona|wyelimin|eliminat|smierc|zgina|zginela|poleg|umarl|\\b(killed|slain|defeated|died|murdered|finished|destroyed)\\b"
   );
   private static final Pattern i = Pattern.compile("\\b(przez|by)\\b");

   private bc() {
   }

   static String a(String var0) {
      String var1 = c.matcher(Normalizer.normalize(b.matcher(var0).replaceAll(""), Form.NFKD)).replaceAll("").toLowerCase(Locale.ROOT);
      StringBuilder var2 = new StringBuilder(var1.length());

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         int var5 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡxʏᴢ".indexOf(var4);
         var2.append(var4 != 322 && var4 != 671 ? (var5 >= 0 ? (char)(97 + var5) : var4) : 'l');
      }

      return var2.toString();
   }

   public static boolean a(String var0, String var1, String var2) {
      String var3 = a(var0);
      if (f.matcher(var3).find()) {
         return false;
      } else if (d.matcher(var3).find()) {
         return true;
      } else {
         int var4 = var3.indexOf(a(var1));
         int var5 = var3.indexOf(a(var2));
         if (e.matcher(var3).find()) {
            return var5 >= 0 ? var4 < 0 || var5 < var4 : false;
         } else if (var4 < 0) {
            return false;
         } else if (g.matcher(var3).find()) {
            return var5 < 0 || var4 < var5;
         } else if (!h.matcher(var3).find()) {
            return false;
         } else {
            Matcher var6 = i.matcher(var3);
            int var7 = var6.find() ? var6.start() : -1;
            if (var5 >= 0) {
               return var7 >= 0 ? var5 > var4 : var5 < var4;
            } else {
               return var7 < 0 || var7 > var4;
            }
         }
      }
   }
}
