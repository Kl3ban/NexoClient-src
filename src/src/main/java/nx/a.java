package nx;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import pl.nexo.esp.NexoEspClient;

public final class a {
   private static final Gson a = new GsonBuilder().setPrettyPrinting().create();
   private static final Path b = FabricLoader.getInstance().getConfigDir().resolve("nexoesp.json");
   private static final Path c = FabricLoader.getInstance().getConfigDir().resolve("nexoesp-configs");
   private static String d = "";

   private a() {
   }

   public static void a() {
      if (!Files.exists(b)) {
         b();
      } else {
         try (BufferedReader var0 = Files.newBufferedReader(b)) {
            JsonElement var1 = JsonParser.parseReader(var0);
            if (var1.isJsonObject()) {
               a(var1.getAsJsonObject());
               JsonElement var2 = var1.getAsJsonObject().get("config");
               if (var2 != null && var2.isJsonPrimitive()) {
                  d = var2.getAsString();
               }
            }
         } catch (Exception var5) {
            NexoEspClient.LOGGER.warn("Nie udało się wczytać {}, część ustawień będzie domyślna", b, var5);
         }
      }
   }

   public static void b() {
      JsonObject var0 = c();
      var0.addProperty("config", d);
      a(b, var0);
   }

   public static JsonObject c() {
      JsonObject var0 = new JsonObject();
      JsonObject var1 = new JsonObject();

      for (cn var3 : co.a) {
         JsonObject var4 = new JsonObject();
         var4.addProperty("enabled", var3.a_() && var3.p());
         JsonObject var5 = new JsonObject();

         for (fc var7 : var3.D) {
            JsonElement var8 = var7.a();
            if (var8 != null) {
               var5.add(var7.e, var8);
            }
         }

         var4.add("settings", var5);
         if (var3 instanceof bx var9) {
            JsonObject var10 = new JsonObject();
            var10.addProperty("x", var9.i);
            var10.addProperty("y", var9.j);
            var4.add("hud", var10);
         }

         var1.add(var3.x, var4);
      }

      var0.add("modules", var1);
      return var0;
   }

   public static void a(JsonObject var0) {
      JsonObject var1 = a(var0, "modules");
      if (var1 != null) {
         for (cn var3 : co.a) {
            JsonObject var4 = a(var1, var3.x);
            if (var4 != null) {
               if (var4.has("enabled") && var3.a_()) {
                  var3.a_(var4.get("enabled").getAsBoolean());
               }

               JsonObject var5 = a(var4, "settings");
               if (var5 != null) {
                  for (fc var7 : var3.D) {
                     JsonElement var8 = var5.get(var7.e);
                     if (var8 != null) {
                        var7.a(var8);
                     }
                  }
               }

               JsonObject var9 = a(var4, "hud");
               if (var9 != null && var3 instanceof bx var10) {
                  if (var9.has("x")) {
                     var10.i = a(var9.get("x").getAsDouble());
                  }

                  if (var9.has("y")) {
                     var10.j = a(var9.get("y").getAsDouble());
                  }
               }
            }
         }
      }
   }

   public static String d() {
      return d;
   }

   public static Path e() {
      try {
         Files.createDirectories(c);
      } catch (Exception var1) {
         NexoEspClient.LOGGER.warn("Nie udało się utworzyć {}", c, var1);
      }

      return c;
   }

   public static List<String> f() {
      ArrayList var0 = new ArrayList();
      if (!Files.exists(c)) {
         return var0;
      } else {
         try (Stream var1 = Files.list(c)) {
            var1.filter(var0x -> var0x.getFileName().toString().endsWith(".json")).forEach(var1x -> {
               String var2 = var1x.getFileName().toString();
               var0.add(var2.substring(0, var2.length() - 5));
            });
         } catch (Exception var6) {
            NexoEspClient.LOGGER.warn("Nie udało się odczytać listy configów", (Throwable)var6);
         }

         var0.sort(String.CASE_INSENSITIVE_ORDER);
         return var0;
      }
   }

   public static boolean a(String var0) {
      String var1 = d(var0);
      if (var1.isEmpty()) {
         return false;
      } else if (!a(c.resolve(var1 + ".json"), c())) {
         return false;
      } else {
         d = var1;
         b();
         return true;
      }
   }

   public static boolean b(String var0) {
      String var1 = d(var0);
      Path var2 = c.resolve(var1 + ".json");
      if (!var1.isEmpty() && Files.exists(var2)) {
         try {
            boolean var5;
            try (BufferedReader var3 = Files.newBufferedReader(var2)) {
               JsonElement var4 = JsonParser.parseReader(var3);
               if (!var4.isJsonObject()) {
                  return false;
               }

               a(var4.getAsJsonObject());
               d = var1;
               b();
               var5 = true;
            }

            return var5;
         } catch (Exception var8) {
            NexoEspClient.LOGGER.warn("Nie udało się wczytać configu {}", var0, var8);
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean c(String var0) {
      String var1 = d(var0);
      if (var1.isEmpty()) {
         return false;
      } else {
         try {
            if (!Files.deleteIfExists(c.resolve(var1 + ".json"))) {
               return false;
            } else {
               if (var1.equals(d)) {
                  d = "";
                  b();
               }

               return true;
            }
         } catch (Exception var3) {
            NexoEspClient.LOGGER.warn("Nie udało się usunąć configu {}", var0, var3);
            return false;
         }
      }
   }

   public static String d(String var0) {
      return var0 == null ? "" : var0.trim().replaceAll("[^\\p{L}0-9 _-]", "_");
   }

   private static boolean a(Path var0, JsonObject var1) {
      try {
         Files.createDirectories(var0.getParent());

         try (BufferedWriter var2 = Files.newBufferedWriter(var0)) {
            a.toJson((JsonElement)var1, var2);
         }

         return true;
      } catch (Exception var7) {
         NexoEspClient.LOGGER.warn("Nie udało się zapisać {}", var0, var7);
         return false;
      }
   }

   private static double a(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
   }

   private static JsonObject a(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }
}
