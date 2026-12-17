package nx;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Stream;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import pl.nexo.esp.NexoEspClient;

public class cm extends cn {
   private static final Path h = FabricLoader.getInstance().getConfigDir().resolve("nexoesp-macros");
   private static final int i = 12000;
   public final fe a = this.a(new fe("Nazwa makra", "makro1", "np. makro1", 24, false));
   public final ew b = this.a(new ew("Zapętl odtwarzanie", false));
   public final ew c = this.a(new ew("Obrót od miejsca, gdzie patrzysz", true));
   public final ew d = this.a(new ew("Pokaż stan na ekranie", true));
   public final ez e = this.a(new ez("Odtwórz / zatrzymaj", c("macro_play")));
   public final ex f = this.a(new ex("Nagraj / zatrzymaj nagrywanie", () -> this.o = 1));
   public final ex g = this.a(new ex("Odtwórz / zatrzymaj", () -> this.o = 2));
   private final List<cm.a> j = new ArrayList<>();
   private boolean k;
   private boolean l;
   private boolean m;
   private int n;
   private int o;
   private float p;
   private float q;
   private static List<String> r = List.of();
   private static final Map<String, Integer> s = new HashMap<>();
   private static long t;

   public cm() {
      super("macro", "Macro", "Nagrywa twoje ruchy i odtwarza je. Klawisz modułu = nagrywanie, drugi klawisz = odtwarzanie.", ar.b, -1, true);
   }

   @Override
   public boolean b_() {
      return false;
   }

   public boolean e() {
      return this.k;
   }

   public boolean f() {
      return this.l;
   }

   public int g() {
      return this.j.size();
   }

   private static KeyMapping[] f(Minecraft var0) {
      Options var1 = var0.options;
      return new KeyMapping[]{var1.keyUp, var1.keyDown, var1.keyLeft, var1.keyRight, var1.keyJump, var1.keyShift, var1.keySprint, var1.keyAttack, var1.keyUse};
   }

   @Override
   public void a_(Minecraft var1) {
      if (nx.r.a()) {
         this.d(var1);
      }
   }

   @Override
   public void b(Minecraft var1) {
      while (this.e.d().consumeClick()) {
      }

      boolean var2 = cf.a(var1, this.e.d());
      if (var2 && !this.m && var1.gui.screen() == null) {
         this.e(var1);
      }

      this.m = var2;
      if (this.o != 0 && var1.gui.screen() == null) {
         int var3 = this.o;
         this.o = 0;
         if (var3 == 1) {
            this.d(var1);
         } else {
            this.e(var1);
         }
      }

      if (var1.player == null) {
         this.k = false;
         if (this.l) {
            this.i(var1);
         }
      } else {
         if (this.k) {
            this.g(var1);
         }

         if (this.l) {
            this.h(var1);
         }
      }
   }

   public void d(Minecraft var1) {
      if (var1.player != null) {
         if (this.l) {
            this.i(var1);
         }

         if (!this.k) {
            this.j.clear();
            this.k = true;
            a(var1, "Nagrywanie: " + this.q(), 14701909);
         } else {
            this.k = false;
            this.r();
            a(var1, "Zapisano makro " + this.q() + " (" + a(this.j.size()) + ")", 4054148);
         }
      }
   }

   public void e(Minecraft var1) {
      if (var1.player != null) {
         if (this.l) {
            this.i(var1);
            a(var1, "Zatrzymano makro", 14721088);
         } else {
            if (this.k) {
               this.d(var1);
            }

            this.s();
            if (this.j.isEmpty()) {
               a(var1, "Brak nagrania " + this.q(), 14701909);
            } else {
               this.l = true;
               this.n = 0;
               this.p = var1.player.getYRot();
               this.q = var1.player.getXRot();
               a(var1, "Odtwarzanie: " + this.q(), 4054148);
            }
         }
      }
   }

   private void g(Minecraft var1) {
      KeyMapping[] var2 = f(var1);
      int var3 = 0;

      for (int var4 = 0; var4 < var2.length; var4++) {
         if (var2[var4].isDown()) {
            var3 |= 1 << var4;
         }
      }

      this.j.add(new cm.a(var3, var1.player.getYRot(), var1.player.getXRot(), var1.player.getInventory().getSelectedSlot()));
      if (this.j.size() >= 12000) {
         this.d(var1);
      }
   }

   private void h(Minecraft var1) {
      if (this.n >= this.j.size()) {
         if (!this.b.b()) {
            this.i(var1);
            a(var1, "Koniec makra " + this.q(), 4054148);
            return;
         }

         this.n = 0;
      }

      cm.a var2 = this.j.get(this.n);
      cm.a var3 = this.j.get(0);
      cm.a var4 = this.n > 0 ? this.j.get(this.n - 1) : null;
      KeyMapping[] var5 = f(var1);

      for (int var6 = 0; var6 < var5.length; var6++) {
         boolean var7 = (var2.a >> var6 & 1) != 0;
         boolean var8 = var4 != null && (var4.a >> var6 & 1) != 0;
         var5[var6].setDown(var7);
         if (var7 && !var8 && var6 >= 7) {
            KeyMapping.click(KeyMappingHelper.getBoundKeyOf(var5[var6]));
         }
      }

      float var9 = this.c.b() ? this.p + (var2.b - var3.b) : var2.b;
      float var10 = this.c.b() ? this.q + (var2.c - var3.c) : var2.c;
      var1.player.setYRot(var9);
      var1.player.setXRot(Math.max(-90.0F, Math.min(90.0F, var10)));
      if (var2.d >= 0 && var2.d < 9) {
         var1.player.getInventory().setSelectedSlot(var2.d);
      }

      this.n++;
   }

   private void i(Minecraft var1) {
      this.l = false;

      for (KeyMapping var5 : f(var1)) {
         var5.setDown(cf.a(var1, var5));
      }
   }

   private String q() {
      String var1 = nx.a.d(this.a.d());
      return var1.isEmpty() ? "makro1" : var1;
   }

   private static String a(int var0) {
      return String.format(Locale.ROOT, "%.1f s", var0 / 20.0F);
   }

   private void r() {
      try {
         Files.createDirectories(h);
         StringBuilder var1 = new StringBuilder();

         for (cm.a var3 : this.j) {
            var1.append(var3.a).append(' ').append(var3.b).append(' ').append(var3.c).append(' ').append(var3.d).append('\n');
         }

         Files.writeString(h.resolve(this.q() + ".txt"), var1.toString(), StandardCharsets.UTF_8);
         t = 0L;
      } catch (Exception var4) {
         NexoEspClient.LOGGER.warn("Nie udało się zapisać makra", (Throwable)var4);
      }
   }

   private void s() {
      Path var1 = h.resolve(this.q() + ".txt");
      if (Files.exists(var1)) {
         try {
            ArrayList var2 = new ArrayList();

            for (String var4 : Files.readAllLines(var1, StandardCharsets.UTF_8)) {
               String[] var5 = var4.trim().split(" ");
               if (var5.length >= 4) {
                  var2.add(new cm.a(Integer.parseInt(var5[0]), Float.parseFloat(var5[1]), Float.parseFloat(var5[2]), Integer.parseInt(var5[3])));
               }
            }

            this.j.clear();
            this.j.addAll(var2);
         } catch (Exception var6) {
            NexoEspClient.LOGGER.warn("Nie udało się wczytać makra", (Throwable)var6);
         }
      }
   }

   public void h() {
      this.o = 1;
   }

   public void i() {
      this.o = 2;
   }

   public String j() {
      return this.q();
   }

   public int k() {
      return this.n;
   }

   public static List<String> l() {
      long var0 = System.currentTimeMillis();
      if (var0 - t < 1000L) {
         return r;
      } else {
         t = var0;
         ArrayList var2 = new ArrayList();
         s.clear();
         if (Files.isDirectory(h)) {
            try (Stream var3 = Files.list(h)) {
               for (Path var5 : var3.toList()) {
                  String var6 = var5.getFileName().toString();
                  if (var6.endsWith(".txt")) {
                     String var7 = var6.substring(0, var6.length() - 4);
                     var2.add(var7);

                     try (Stream var8 = Files.lines(var5, StandardCharsets.UTF_8)) {
                        s.put(var7, (int)var8.filter(var0x -> !var0x.isBlank()).count());
                     } catch (Exception var14) {
                        s.put(var7, 0);
                     }
                  }
               }
            } catch (Exception var16) {
               NexoEspClient.LOGGER.warn("Nie udało się odczytać listy makr", (Throwable)var16);
            }
         }

         var2.sort(String.CASE_INSENSITIVE_ORDER);
         r = List.copyOf(var2);
         return r;
      }
   }

   public static int a(String var0) {
      return s.getOrDefault(var0, 0);
   }

   public static void b(String var0) {
      try {
         Files.deleteIfExists(h.resolve(nx.a.d(var0) + ".txt"));
      } catch (Exception var2) {
         NexoEspClient.LOGGER.warn("Nie udało się usunąć makra", (Throwable)var2);
      }

      t = 0L;
   }

   private static void a(Minecraft var0, String var1, int var2) {
      cw.a(cw.a.a, "Macro", var1, var2);
      if (var0.player != null) {
         var0.player.sendOverlayMessage(Component.literal("Macro: " + var1));
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      if (this.d.b() && (this.k || this.l)) {
         Font var3 = ef.a();
         String var4 = this.k ? "● REC  " + a(this.j.size()) : "▶ " + this.q() + "  " + a(this.n) + " / " + a(this.j.size());
         int var5 = var3.width(var4) + 14;
         int var6 = (var1.guiWidth() - var5) / 2;
         byte var7 = 6;
         eq.a(var1, var6, var7, var6 + var5, var7 + 15, 5, -938602732);
         var1.text(var3, var4, var6 + 7, var7 + 4, this.k ? -43691 : -11141240, false);
      }
   }

   record a(int a, float b, float c, int d) {
   }
}
