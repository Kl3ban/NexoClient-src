package nx;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.chat.Component;
import pl.nexo.esp.NexoEspClient;

public final class fg {
   private static final Gson b = new GsonBuilder().setPrettyPrinting().create();
   private static final Path c = FabricLoader.getInstance().getConfigDir().resolve("nexoesp-waypoints.json");
   private static final List<ff> d = new ArrayList<>();
   private static boolean e;
   public static final String a = "Ping";
   private static ff f;
   private static long g;
   private static final Set<Long> h = new HashSet<>();
   private static final List<ff> i = new CopyOnWriteArrayList<>();

   private fg() {
   }

   public static String a() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.getSingleplayerServer() != null) {
         return "sp:" + var0.getSingleplayerServer().getWorldData().getLevelName().toLowerCase(Locale.ROOT);
      } else {
         ServerData var1 = var0.getCurrentServer();
         return var1 != null ? var1.ip.toLowerCase(Locale.ROOT) : "unknown";
      }
   }

   public static String b() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.level != null ? var0.level.dimension().identifier().toString() : "";
   }

   public static List<ff> c() {
      h();
      String var0 = a();
      ArrayList var1 = new ArrayList();

      for (ff var3 : d) {
         if (var3.h().equals(var0)) {
            var1.add(var3);
         }
      }

      for (ff var6 : ea.e()) {
         if (var6.h().equals(var0) && !h.contains(var6.j()) && (f == null || !c(var6))) {
            i.removeIf(var1x -> var1x.c().equals(var6.c()) && var1x.d() == var6.d() && var1x.e() == var6.e() && var1x.f() == var6.f());
            var1.add(var6);
         }
      }

      i.removeIf(var0x -> System.currentTimeMillis() - var0x.j() > 8000L);

      for (ff var7 : i) {
         if (var7.h().equals(var0)) {
            var1.add(var7);
         }
      }

      if (f != null && f.h().equals(var0)) {
         var1.add(f);
      }

      return var1;
   }

   public static List<ff> d() {
      String var0 = b();
      return c().stream().filter(var1 -> var1.g().equals(var0)).toList();
   }

   public static void a(String var0, boolean var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null && var2.level != null) {
         h();
         String var3 = var0 != null && !var0.isBlank() ? var0.trim() : g();
         if (var3.length() > 32) {
            var3 = var3.substring(0, 32);
         }

         int var4 = var2.player.getBlockX();
         int var5 = var2.player.getBlockY();
         int var6 = var2.player.getBlockZ();
         if (var1 && ea.a()) {
            ea.a(var3, var4, var5, var6, b(), a());
            i.add(new ff(var3, var4, var5, var6, b(), a(), ea.p(), System.currentTimeMillis()));
            a(var2, "Wspólny waypoint \"" + var3 + "\" (" + var4 + " " + var5 + " " + var6 + ") wysłany do party");
         } else {
            d.add(new ff(var3, var4, var5, var6, b(), a(), null, 0L));
            i();
            a(var2, "Waypoint \"" + var3 + "\" (" + var4 + " " + var5 + " " + var6 + ")");
         }
      }
   }

   public static void a(ff var0) {
      if (!i.remove(var0)) {
         if (var0 != f && (!b(var0) || !var0.a() || !c(var0))) {
            if (var0.a()) {
               ea.a(var0.j());
            } else {
               h();
               d.remove(var0);
               i();
            }
         } else {
            e();
         }
      }
   }

   public static boolean b(ff var0) {
      return "Ping".equals(var0.c());
   }

   public static void a(int var0, int var1, int var2, boolean var3) {
      e();
      f = var3 ? new ff("Ping", var0, var1, var2, b(), a(), ea.p(), Long.MAX_VALUE) : new ff("Ping", var0, var1, var2, b(), a(), null, 0L);
      if (var3) {
         ea.a("Ping", var0, var1, var2, b(), a());
      }

      g = System.currentTimeMillis();
   }

   public static void e() {
      f = null;
      g = 0L;

      for (ff var1 : ea.e()) {
         if (c(var1)) {
            a(var1.j());
         }
      }
   }

   private static boolean c(ff var0) {
      return var0.a() && b(var0) && ea.p().equalsIgnoreCase(var0.i());
   }

   private static void a(long var0) {
      if (h.add(var0)) {
         ea.a(var0);
      }
   }

   public static void a(double var0) {
      if (g > 0L && var0 > 0.0 && System.currentTimeMillis() - g > var0 * 1000.0) {
         e();
      } else {
         long var2 = -1L;
         int var4 = 0;

         for (ff var6 : ea.e()) {
            if (c(var6) && !h.contains(var6.j())) {
               var4++;
               var2 = Math.max(var2, var6.j());
            }
         }

         if (var4 > 1) {
            for (ff var8 : ea.e()) {
               if (c(var8) && var8.j() != var2) {
                  a(var8.j());
               }
            }
         }
      }
   }

   private static String g() {
      int var0 = 0;

      for (ff var2 : c()) {
         if (var2.c().startsWith("Quick ")) {
            try {
               var0 = Math.max(var0, Integer.parseInt(var2.c().substring(6).trim()));
            } catch (NumberFormatException var4) {
            }
         }
      }

      return "Quick " + (var0 + 1);
   }

   private static void a(Minecraft var0, String var1) {
      if (var0.player != null) {
         var0.player
            .sendSystemMessage(Component.literal("[Waypoints] ").withStyle(ChatFormatting.AQUA).append(Component.literal(var1).withStyle(ChatFormatting.GRAY)));
      }
   }

   private static void h() {
      if (!e) {
         e = true;
         if (Files.exists(c)) {
            try {
               label70: {
                  try (BufferedReader var0 = Files.newBufferedReader(c)) {
                     JsonElement var1 = JsonParser.parseReader(var0);
                     if (var1.isJsonArray()) {
                        for (JsonElement var3 : var1.getAsJsonArray()) {
                           JsonObject var4 = var3.getAsJsonObject();
                           d.add(
                              new ff(
                                 var4.get("name").getAsString(),
                                 var4.get("x").getAsInt(),
                                 var4.get("y").getAsInt(),
                                 var4.get("z").getAsInt(),
                                 var4.get("dimension").getAsString(),
                                 var4.get("server").getAsString(),
                                 null,
                                 0L
                              )
                           );
                        }
                        break label70;
                     }
                  }

                  return;
               }
            } catch (Exception var7) {
               NexoEspClient.LOGGER.warn("Nie udało się wczytać {}", c, var7);
            }
         }
      }
   }

   private static void i() {
      JsonArray var0 = new JsonArray();

      for (ff var2 : d) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("name", var2.c());
         var3.addProperty("x", var2.d());
         var3.addProperty("y", var2.e());
         var3.addProperty("z", var2.f());
         var3.addProperty("dimension", var2.g());
         var3.addProperty("server", var2.h());
         var0.add(var3);
      }

      try {
         Files.createDirectories(c.getParent());

         try (BufferedWriter var7 = Files.newBufferedWriter(c)) {
            b.toJson((JsonElement)var0, var7);
         }
      } catch (Exception var6) {
         NexoEspClient.LOGGER.warn("Nie udało się zapisać {}", c, var6);
      }
   }

   public static boolean f() {
      return co.Q != null && co.Q.c.b() && ea.a();
   }
}
