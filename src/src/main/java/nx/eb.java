package nx;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.Minecraft;
import pl.nexo.esp.NexoEspClient;

public final class eb {
   private static final long a = 10000L;
   private static final long b = 3000L;
   private static final long c = 120000L;
   private static final long d = 45000L;
   private static final ExecutorService e = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "nexo-social");
      var1.setDaemon(true);
      return var1;
   });
   private static volatile Map<String, eb.a> f = Map.of();
   private static volatile long g;
   private static volatile long h;
   private static volatile boolean i;
   private static volatile String j = "";
   private static String k = "";
   private static long l;
   private static int m;

   private eb() {
   }

   public static eb.a a(String var0) {
      return var0 != null && System.currentTimeMillis() - g <= 45000L ? f.get(var0.toLowerCase(Locale.ROOT)) : null;
   }

   public static ax b(String var0) {
      eb.a var1 = a(var0);
      return var1 != null && var1.b() ? var1.d() : null;
   }

   public static String a() {
      return j;
   }

   public static String c(String var0) {
      eb.a var1 = a(var0);
      if (var1 == null) {
         return null;
      } else if (!var1.b()) {
         return "offline";
      } else if (var1.c() == null) {
         return "online";
      } else {
         return var1.c().isEmpty() ? "w menu" : e(var1.c());
      }
   }

   public static boolean d(String var0) {
      eb.a var1 = a(var0);
      return var1 != null && var1.c() != null && var1.c().indexOf(46) > 0 && var1.c().equals(d());
   }

   public static String e(String var0) {
      String var1 = var0.endsWith(":25565") ? var0.substring(0, var0.length() - 6) : var0;

      for (String var5 : new String[]{"play.", "mc.", "gra.", "www."}) {
         if (var1.startsWith(var5) && var1.indexOf(46, var5.length()) > 0) {
            return var1.substring(var5.length());
         }
      }

      return var1;
   }

   private static String d() {
      if (Minecraft.getInstance().level == null) {
         return "";
      } else {
         String var0 = fg.a();
         if (var0.startsWith("sp:")) {
            return "singleplayer";
         } else {
            return f(var0) ? "serwer lokalny" : (var0.length() > 100 ? var0.substring(0, 100) : var0);
         }
      }
   }

   public static boolean f(String var0) {
      return var0.indexOf(46) < 0
         || var0.startsWith("[")
         || var0.startsWith("127.")
         || var0.startsWith("10.")
         || var0.startsWith("192.168.")
         || var0.startsWith("169.254.")
         || var0.matches("172\\.(1[6-9]|2\\d|3[01])\\..*")
         || var0.matches(".*\\.(local|lan|home)(:\\d+)?");
   }

   public static void b() {
      if (++m % 20 == 0 && !i) {
         long var0 = System.currentTimeMillis();
         if (var0 >= h && var0 - l >= 3000L && r.a() && r.d() != null) {
            if (!co.aL.a.d().isEmpty() || ea.a()) {
               String var2 = c().toString();
               if (!var2.equals(k) || var0 - l >= 10000L) {
                  k = var2;
                  l = var0;
                  i = true;
                  JsonObject var3 = c();
                  /* p_key removed together with the license system */
                  /* p_hwid removed together with the license system */
                  String var4 = new GsonBuilder().serializeNulls().create().toJson((JsonElement)var3);
                  e.execute(() -> {
                     try {
                        g(r.a("social_sync", var4));
                        j = "";
                     } catch (r.b var8) {
                        String var2x = String.valueOf(var8.getMessage());
                        boolean var3x = var2x.contains("PGRST202") || var2x.contains("42883");
                        j = var3x ? "Brak funkcji w bazie – uruchom 04_social.sql w Supabase" : "Błąd serwera (" + var8.a + ")";
                        h = System.currentTimeMillis() + (var3x ? 120000L : 30000L);
                        NexoEspClient.LOGGER.warn("Social: {} {}", var8.a, var2x);
                     } catch (Exception var9) {
                        j = "Brak połączenia z serwerem Nexo";
                        h = System.currentTimeMillis() + 30000L;
                     } finally {
                        i = false;
                     }
                  });
               }
            }
         }
      }
   }

   public static JsonObject c() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("p_nick", Minecraft.getInstance().getUser().getName());
      var0.addProperty("p_server", co.aL.f.b() ? d() : null);
      var0.add("p_cosmetics", co.aL.g.b() && co.S.m() ? co.S.e() : null);
      JsonArray var1 = new JsonArray();

      for (String var3 : co.aL.a.d()) {
         var1.add(var3);
      }

      var0.add("p_friends", var1);
      return var0;
   }

   public static void g(String var0) {
      Map var1 = f;
      HashMap var2 = new HashMap();

      for (JsonElement var4 : JsonParser.parseString(var0).getAsJsonArray()) {
         JsonObject var5 = var4.getAsJsonObject();
         String var6 = var5.get("nick").getAsString();
         String var7 = var6.toLowerCase(Locale.ROOT);
         JsonElement var8 = var5.get("server");
         JsonElement var9 = var5.get("cosmetics");
         ax var10 = null;
         String var11 = null;
         if (var9 != null && var9.isJsonObject()) {
            var11 = var9.toString();
            eb.a var12 = (eb.a)var1.get(var7);
            var10 = var12 != null && var11.equals(var12.e()) ? var12.d() : ax.a(var9.getAsJsonObject());
         }

         var2.put(var7, new eb.a(var6, var5.get("online").getAsBoolean(), var8 != null && !var8.isJsonNull() ? var8.getAsString() : null, var10, var11));
      }

      f = Map.copyOf(var2);
      g = System.currentTimeMillis();
   }

   public record a(String a, boolean b, String c, ax d, String e) {
   }
}
