package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import pl.nexo.esp.NexoEspClient;

public final class b {
   private static Map<String, String> a;
   private static final Map<String, String> b = new ConcurrentHashMap<>();

   private b() {
   }

   public static boolean a() {
      return co.aJ != null && co.aJ.a.a("English");
   }

   public static String a(String var0) {
      if (var0 != null && !var0.isEmpty() && a()) {
         String var1 = b.get(var0);
         if (var1 != null) {
            return var1;
         } else {
            String var2 = b(var0);
            if (b.size() > 8192) {
               b.clear();
            }

            b.put(var0, var2);
            return var2;
         }
      } else {
         return var0;
      }
   }

   private static Map<String, String> b() {
      if (a == null) {
         HashMap var0 = new HashMap();

         try (InputStream var1 = b.class.getResourceAsStream("/assets/nexoesp/i18n/en.json")) {
            if (var1 != null) {
               JsonElement var2 = JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8));
               if (var2.isJsonObject()) {
                  JsonObject var3 = var2.getAsJsonObject();

                  for (String var5 : var3.keySet()) {
                     var0.put(var5, var3.get(var5).getAsString());
                  }
               }
            }
         } catch (Exception var8) {
            NexoEspClient.LOGGER.warn("Nie udało się wczytać tłumaczeń", (Throwable)var8);
         }

         a = var0;
      }

      return a;
   }

   private static String b(String var0) {
      Map var1 = b();
      String var2 = (String)var1.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         if (var0.length() > 2 && var0.charAt(0) == 167) {
            String var3 = b(var0.substring(2));
            if (!var3.equals(var0.substring(2))) {
               return var0.substring(0, 2) + var3;
            }
         }

         if (var0.startsWith("‹ ") && var0.endsWith(" ›") && var0.length() > 4) {
            String var8 = (String)var1.get(var0.substring(2, var0.length() - 2));
            if (var8 != null) {
               return "‹ " + var8 + " ›";
            }
         }

         int var9 = var0.lastIndexOf(" (");
         if (var9 > 0 && var0.endsWith(")")) {
            String var4 = (String)var1.get(var0.substring(0, var9));
            if (var4 != null) {
               return var4 + var0.substring(var9);
            }
         }

         int var10 = var0.indexOf(": ");
         if (var10 > 0) {
            String var5 = (String)var1.get(var0.substring(0, var10));
            if (var5 != null) {
               return var5 + ": " + b(var0.substring(var10 + 2));
            }
         }

         int var11 = var0.indexOf("  ");
         if (var11 > 0) {
            String var6 = (String)var1.get(var0.substring(0, var11));
            String var7 = (String)var1.get(var0.substring(var11 + 2));
            if (var6 != null || var7 != null) {
               return (var6 != null ? var6 : var0.substring(0, var11)) + "  " + (var7 != null ? var7 : var0.substring(var11 + 2));
            }
         }

         return var0;
      }
   }
}
