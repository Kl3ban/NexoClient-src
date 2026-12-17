package nx;

import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

public class by extends bx {
   private static final int c = 6;
   private static final String[] d = new String[]{"Południe (+Z)", "Zachód (-X)", "Północ (-Z)", "Wschód (+X)"};
   public final ew a = this.a(new ew("Tło", true));
   public final ew b = this.a(new ew("Nazwa przed wartością", true));
   private final String e;
   private final Function<Minecraft, String> f;
   static double g;

   public by(String var1, String var2, String var3, String var4, double var5, Function<Minecraft, String> var7) {
      super(var1, var2, var3, -1, false, 0.0, var5);
      this.e = var4;
      this.f = var7;
   }

   static void a(Consumer<cn> var0) {
      var0.accept(new cj());
      var0.accept(new au());
      var0.accept(new aw());
      var0.accept(new ce());
      var0.accept(new cc());
      var0.accept(new do_());
      var0.accept(new by("fpshud", "FPS", "Klatki na sekundę.", "FPS", 0.22, var0x -> String.valueOf(var0x.getFps())));
      var0.accept(new by("pinghud", "Ping", "Opóźnienie do serwera.", "Ping", 0.28, var0x -> {
         PlayerInfo var1x = var0x.getConnection() == null ? null : var0x.getConnection().getPlayerInfo(var0x.player.getUUID());
         return var1x == null ? "?" : var1x.getLatency() + " ms";
      }));
      var0.accept(new by("speedhud", "Prędkość", "Jak szybko się poruszasz (kratki na sekundę).", "Prędkość", 0.34, var0x -> String.format("%.1f b/s", g)) {
         private double c;
         private double d;

         @Override
         public void a(Minecraft var1) {
            LocalPlayer var2 = var1.player;
            if (var2 != null) {
               double var3 = var2.getX() - this.c;
               double var5 = var2.getZ() - this.d;
               double var7 = Math.sqrt(var3 * var3 + var5 * var5) * 20.0;
               this.c = var2.getX();
               this.d = var2.getZ();
               if (var7 < 400.0) {
                  by.g = by.g + (var7 - by.g) * 0.35;
               }
            }
         }
      });
      var0.accept(
         new by(
            "directionhud",
            "Kierunek",
            "Strona świata, w którą patrzysz.",
            "Kierunek",
            0.4,
            var0x -> d[Math.floorMod(Math.round(var0x.player.getYRot() / 90.0F), 4)]
         )
      );
      var0.accept(
         new by(
            "biomehud",
            "Biom",
            "Biom, w którym stoisz.",
            "Biom",
            0.46,
            var0x -> var0x.level
               .getBiome(var0x.player.blockPosition())
               .unwrapKey()
               .map(var0xx -> Component.translatable("biome." + var0xx.identifier().getNamespace() + "." + var0xx.identifier().getPath()).getString())
               .orElse("?")
         )
      );
      var0.accept(new by("serverhud", "Serwer", "Adres serwera, na którym grasz.", "Serwer", 0.52, var0x -> {
         String var1x = fg.a();
         return var1x.startsWith("sp:") ? "singleplayer" : eb.e(var1x);
      }));
      var0.accept(
         new by(
            "playershud",
            "Gracze online",
            "Ilu graczy jest na liście serwera (TAB).",
            "Online",
            0.58,
            var0x -> var0x.getConnection() == null ? "?" : String.valueOf(var0x.getConnection().getOnlinePlayers().size())
         )
      );
      var0.accept(new de());
      long var1 = System.currentTimeMillis();
      var0.accept(new by("sessionhud", "Czas gry", "Ile grasz od włączenia Minecrafta.", "Grasz", 0.64, var2 -> {
         long var3 = (System.currentTimeMillis() - var1) / 60000L;
         return var3 < 60L ? var3 + " min" : var3 / 60L + " h " + var3 % 60L + " min";
      }));
      var0.accept(new by("daytimehud", "Godzina w grze", "Pora dnia w Minecrafcie.", "W grze", 0.7, var0x -> {
         long var1x = (var0x.level.getDefaultClockTime() + 6000L) % 24000L;
         return String.format("%02d:%02d", var1x / 1000L, var1x % 1000L * 60L / 1000L);
      }));
      var0.accept(new by("ramhud", "Pamięć RAM", "Ile pamięci zajmuje gra.", "RAM", 0.76, var0x -> {
         Runtime var1x = Runtime.getRuntime();
         return (var1x.totalMemory() - var1x.freeMemory()) * 100L / var1x.maxMemory() + "%";
      }));
   }

   static boolean a(Minecraft var0, boolean var1) {
      return var0.player == null || var0.level == null || !var1 && var0.getDebugOverlay().showDebugScreen();
   }

   private String q() {
      Minecraft var1 = Minecraft.getInstance();
      return var1.player != null && var1.level != null ? this.f.apply(var1) : "-";
   }

   @Override
   public int e() {
      Font var1 = ef.a();
      return 12 + (this.b.b() ? ef.b(this.e) + 5 : 0) + ef.a(en.a(this.q()));
   }

   @Override
   public int f() {
      return 15;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (!a(Minecraft.getInstance(), var3)) {
         Font var4 = ef.a();
         if (this.a.b()) {
            en.c(var1, 0, 0, this.e(), 15);
         }

         int var5 = 6;
         byte var6 = 3;
         if (this.b.b()) {
            ef.a(var1, this.e, (double)var5, (double)var6, en.a());
            var5 += ef.b(this.e) + 5;
         }

         ef.a(var1, en.a(this.q()), (double)var5, (double)var6, en.b());
      }
   }
}
