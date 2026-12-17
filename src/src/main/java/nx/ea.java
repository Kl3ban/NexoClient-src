package nx;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import pl.nexo.esp.NexoEspClient;

public final class ea {
   private static final int b = 100;
   private static final ScheduledExecutorService c = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "nexo-party");
      var1.setDaemon(true);
      return var1;
   });
   private static ScheduledFuture<?> d;
   private static volatile String e;
   private static volatile List<ea.c> f = List.of();
   private static volatile List<ea.d> g = List.of();
   private static volatile List<ff> h = List.of();
   private static volatile List<ea.b> i = List.of();
   private static volatile String j = "";
   private static volatile boolean k;
   private static volatile boolean l;
   private static long m;
   private static boolean n = true;
   public static volatile boolean a = true;

   private ea() {
   }

   public static boolean a() {
      return e != null;
   }

   public static String b() {
      return e;
   }

   public static List<ea.c> c() {
      return f;
   }

   public static List<ea.d> d() {
      return g;
   }

   public static List<ff> e() {
      return h;
   }

   public static List<ea.b> f() {
      return i;
   }

   public static String g() {
      return j;
   }

   public static boolean h() {
      return k;
   }

   public static boolean i() {
      return l;
   }

   public static boolean j() {
      return d != null;
   }

   public static boolean a(String var0) {
      if (e != null && var0 != null) {
         for (ea.c var2 : f) {
            if (var2.a().equalsIgnoreCase(var0)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public static synchronized void k() {
      if (d == null) {
         n = true;
         j = "Łączenie...";
         d = c.scheduleWithFixedDelay(ea::q, 0L, 2L, TimeUnit.SECONDS);
      }
   }

   public static synchronized void l() {
      if (d != null) {
         d.cancel(false);
      }

      d = null;
      k = false;
      e = null;
      l = false;
      f = List.of();
      g = List.of();
      h = List.of();
      i = List.of();
      m = 0L;
      j = "Party wyłączone";
   }

   public static void m() {
      j = "Tworzenie party...";
      a((ea.e)(() -> {
         String var0 = e(a("party_create", s().a("p_nick", p()).a()));
         r();
         j = "Utworzono party " + var0;
         cw.a(cw.a.d, "Party", "Utworzono party " + var0, 13073919);
      }));
   }

   public static void n() {
      a((ea.e)(() -> {
         String var0 = e(a("party_disband", s().a()));
         switch (var0) {
            case "ok":
               r();
               e = null;
               j = "Usunięto party";
               cw.a(cw.a.d, "Party", "Party zostało usunięte", 14701909);
               break;
            case "not_owner":
               j = "Tylko lider może usunąć party";
               break;
            default:
               j = "Nie jesteś w party";
         }
      }));
   }

   public static void b(String var0) {
      a((ea.e)(() -> {
         String var1 = e(a("party_join", s().a("p_nick", p()).a("p_code", var0.trim()).a()));
         switch (var1) {
            case "ok":
               r();
               j = "Dołączono do party";
               break;
            case "full":
               j = "Party jest pełne (max 16 osób)";
               break;
            default:
               j = "Nie ma party o kodzie " + var0.trim().toUpperCase(Locale.ROOT);
         }
      }));
   }

   public static void o() {
      a((ea.e)(() -> {
         a("party_leave", s().a());
         r();
         e = null;
         j = "Opuszczono party";
      }));
   }

   public static void c(String var0) {
      a((ea.e)(() -> {
         String var1 = e(a("party_invite", s().a("p_to_nick", var0.trim()).a()));
         j = var1.equals("ok") ? "Zaproszono " + var0.trim() : "Najpierw utwórz party";
      }));
   }

   public static void a(ea.b var0, boolean var1) {
      a((ea.e)(() -> {
         String var2 = e(a("party_respond", s().a("p_nick", p()).a("p_invite", var0.a()).a("p_accept", var1).a()));
         if (var1 && var2.equals("ok")) {
            r();
            j = "Dołączono do party " + var0.c();
         } else {
            j = var1 ? "Zaproszenie wygasło" : "Odrzucono zaproszenie";
         }
      }));
   }

   public static void d(String var0) {
      String var1 = var0.trim();
      if (!var1.isEmpty()) {
         a((ea.e)(() -> {
            a("party_send", s().a("p_body", var1.length() > 256 ? var1.substring(0, 256) : var1).a());
            q();
         }));
      }
   }

   public static void a(String var0, int var1, int var2, int var3, String var4, String var5) {
      a((ea.e)(() -> {
         a("party_add_waypoint", s().a("p_name", var0).a("p_x", var1).a("p_y", var2).a("p_z", var3).a("p_dimension", var4).a("p_server", var5).a());
         q();
      }));
   }

   public static void a(long var0) {
      a((ea.e)(() -> {
         a("party_remove_waypoint", s().a("p_id", var0).a());
         q();
      }));
   }

   private static void q() {
      try {
         if (!r.a() || r.d() == null) {
            j = "Party niedostępne (usunięto system licencji)";
            k = false;
            return;
         }

         long var0;
         synchronized (ea.class) {
            var0 = m;
         }

         String var7 = a("party_poll", s().a("p_nick", p()).a("p_after_msg", var0).a());
         a(JsonParser.parseString(var7).getAsJsonObject());
         k = true;
         if (j.equals("Łączenie...") || j.startsWith("Błąd") || j.startsWith("Brak funkcji")) {
            j = "";
         }
      } catch (r.b var5) {
         k = false;
         j = a(var5);
         NexoEspClient.LOGGER.warn("Party poll: {} {}", var5.a, var5.getMessage());
      } catch (Exception var6) {
         k = false;
         j = "Błąd połączenia z serwerem party";
         NexoEspClient.LOGGER.debug("Party poll nie powiódł się", (Throwable)var6);
      }
   }

   private static synchronized void a(JsonObject var0) {
      JsonElement var1 = var0.get("party");
      String var2 = var1 != null && !var1.isJsonNull() ? var1.getAsString() : null;
      if (var2 == null || !var2.equals(e)) {
         g = List.of();
         m = 0L;
      }

      e = var2;
      JsonElement var3 = var0.get("owner");
      l = var3 != null && !var3.isJsonNull() && var3.getAsBoolean();
      ArrayList var4 = new ArrayList();

      for (JsonElement var6 : a(var0, "invites")) {
         JsonObject var7 = var6.getAsJsonObject();
         var4.add(new ea.b(var7.get("id").getAsLong(), var7.get("from").getAsString(), var7.get("code").getAsString()));
      }

      a(var4);
      i = List.copyOf(var4);
      if (e == null) {
         f = List.of();
         h = List.of();
      } else {
         ArrayList var13 = new ArrayList();

         for (JsonElement var16 : a(var0, "members")) {
            JsonObject var8 = var16.getAsJsonObject();
            JsonElement var9 = var8.get("leader");
            var13.add(new ea.c(var8.get("nick").getAsString(), var8.get("online").getAsBoolean(), var9 != null && !var9.isJsonNull() && var9.getAsBoolean()));
         }

         List var15 = f;
         f = List.copyOf(var13);
         ArrayList var17 = new ArrayList<>(g);
         String var18 = p();

         for (JsonElement var10 : a(var0, "messages")) {
            JsonObject var11 = var10.getAsJsonObject();
            ea.d var12 = new ea.d(var11.get("id").getAsLong(), var11.get("nick").getAsString(), var11.get("body").getAsString());
            if (var12.a() > m) {
               var17.add(var12);
               m = var12.a();
               if (!n && !var12.b().equalsIgnoreCase(var18)) {
                  if (a) {
                     a(Component.literal(var12.b() + ": ").withStyle(ChatFormatting.AQUA).append(Component.literal(var12.c()).withStyle(ChatFormatting.WHITE)));
                  }

                  cw.a(cw.a.b, "Party • " + var12.b(), var12.c(), 8368895);
               }
            }
         }

         while (var17.size() > 100) {
            var17.remove(0);
         }

         g = List.copyOf(var17);
         ArrayList var20 = new ArrayList();

         for (JsonElement var25 : a(var0, "waypoints")) {
            JsonObject var29 = var25.getAsJsonObject();
            var20.add(
               new ff(
                  var29.get("name").getAsString(),
                  var29.get("x").getAsInt(),
                  var29.get("y").getAsInt(),
                  var29.get("z").getAsInt(),
                  var29.get("dimension").getAsString(),
                  var29.get("server").getAsString(),
                  var29.get("nick").getAsString(),
                  var29.get("id").getAsLong()
               )
            );
         }

         if (!n) {
            for (ff var26 : var20) {
               boolean var30 = h.stream().anyMatch(var1x -> var1x.j() == var26.j());
               if (!var30 && !var26.i().equalsIgnoreCase(var18)) {
                  if (a) {
                     a(
                        Component.literal(var26.i() + " postawił waypoint \"" + var26.c() + "\" ")
                           .withStyle(ChatFormatting.GRAY)
                           .append(Component.literal(var26.d() + " " + var26.e() + " " + var26.f()).withStyle(ChatFormatting.AQUA))
                     );
                  }

                  cw.a(cw.a.c, "Waypoint • " + var26.i(), var26.c() + "  " + var26.d() + " " + var26.e() + " " + var26.f(), 13073919);
               }
            }

            for (ea.c var27 : var13) {
               if (!var27.a().equalsIgnoreCase(var18) && var15.stream().noneMatch(var1x -> var1x.a().equalsIgnoreCase(var27.a()))) {
                  cw.a(cw.a.d, "Party", var27.a() + " dołączył do party", 4054148);
               }
            }

            for (ea.c var28 : var15) {
               if (var13.stream().noneMatch(var1x -> var1x.a().equalsIgnoreCase(var28.a()))) {
                  cw.a(cw.a.d, "Party", var28.a() + " opuścił party", 14721088);
               }
            }
         }

         h = List.copyOf(var20);
         n = false;
      }
   }

   private static void a(List<ea.b> var0) {
      if (!n) {
         for (ea.b var2 : var0) {
            if (i.stream().noneMatch(var1 -> var1.a() == var2.a())) {
               a(Component.literal(var2.b() + " zaprasza cię do party (ClickGUI -> Party)").withStyle(ChatFormatting.YELLOW));
               cw.a(cw.a.d, "Zaproszenie do party", var2.b() + " • ClickGUI -> Party", 15777856);
            }
         }
      }
   }

   private static synchronized void r() {
      g = List.of();
      m = 0L;
      n = true;
      q();
   }

   private static void a(ea.e var0) {
      c.execute(() -> {
         try {
            var0.run();
         } catch (r.b var2) {
            j = a(var2);
            NexoEspClient.LOGGER.warn("Party: {} {}", var2.a, var2.getMessage());
         } catch (Exception var3) {
            j = "Błąd połączenia z serwerem party";
         }
      });
   }

   private static String a(r.b var0) {
      String var1 = var0.getMessage();
      if (var1 != null && var1.contains("license-system-removed")) {
         return "Party niedostępne (usunięto system licencji)";
      }
      return var1.contains("bad_nick")
         ? "Nieprawidłowy nick"
         : (
            var1.contains("unauthorized")
               ? "Licencja nieważna na tym komputerze"
               : (
                  var1.contains("too_many")
                     ? "Za dużo waypointów w party"
                     : (
                        var1.contains("not_in_party")
                           ? "Nie jesteś w party"
                           : (
                              !var1.contains("PGRST202") && !var1.contains("PGRST204") && !var1.contains("42883") && !var1.contains("42703")
                                 ? "Błąd serwera (" + var0.a + ")"
                                 : "Brak/stare funkcje party w bazie – uruchom 03_party.sql w Supabase"
                           )
                     )
               )
         );
   }

   private static String a(String var0, String var1) {
      return r.a(var0, var1);
   }

   public static String p() {
      return Minecraft.getInstance().getUser().getName();
   }

   private static ea.a s() {
      return new ea.a();
   }

   private static Iterable<JsonElement> a(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonArray() ? var2.getAsJsonArray() : new JsonArray();
   }

   private static String e(String var0) {
      String var1 = var0.trim();
      return var1.startsWith("\"") && var1.endsWith("\"") && var1.length() >= 2 ? var1.substring(1, var1.length() - 1) : var1;
   }

   private static void a(Component var0) {
      Minecraft var1 = Minecraft.getInstance();
      var1.execute(() -> {
         if (var1.player != null) {
            var1.player.sendSystemMessage(Component.literal("[Party] ").withStyle(ChatFormatting.LIGHT_PURPLE).append(var0));
         }
      });
   }

   static final class a {
      private final JsonObject a = new JsonObject();

      ea.a a(String var1, String var2) {
         this.a.addProperty(var1, var2);
         return this;
      }

      ea.a a(String var1, Number var2) {
         this.a.addProperty(var1, var2);
         return this;
      }

      ea.a a(String var1, boolean var2) {
         this.a.addProperty(var1, var2);
         return this;
      }

      String a() {
         return this.a.toString();
      }
   }

   public record b(long a, String b, String c) {
   }

   public record c(String a, boolean b, boolean c) {
   }

   public record d(long a, String b, String c) {
   }

   @FunctionalInterface
   interface e {
      void run();
   }
}
