package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;

public class cw extends bx {
   private static final int l = 160;
   private static final int m = 29;
   private static final int n = 3;
   private static final int o = 6;
   private static final long p = 220L;
   public final ew a = this.a(new ew("Włączanie modułów", true));
   public final ew b = this.a(new ew("Czat party", true));
   public final ew c = this.a(new ew("Waypointy party", true));
   public final ew d = this.a(new ew("Zaproszenia / party", true));
   public final fb e = this.a(new fb("Czas", 3.0, 1.0, 10.0, 0.5, " s"));
   public final ew f = this.a(new ew("Dźwięk powiadomień", true));
   public final fa g = this.a(new fa("Dzwonek", "Nexo", "Nexo", "Kryształ", "Kropla"));
   public final fb k = this.a(new fb("Głośność", 70.0, 10.0, 100.0, 5.0, "%"));
   private static long q;
   private static final List<cw.b> r = new ArrayList<>();

   public cw() {
      super("notifications", "Notifications", "Powiadomienia: moduły, czat i waypointy party.", -1, true, 0.99, 0.82);
   }

   public static void a(cw.a var0, String var1, String var2, int var3) {
      cw var4 = co.aI;
      if (var4 != null && var4.m() && var4.a(var0)) {
         Minecraft.getInstance().execute(() -> {
            r.removeIf(var2xx -> var2xx.a() == var0 && var2xx.b().equals(var1) && var0 == cw.a.a);
            r.add(new cw.b(var0, var1, var2, var3, Util.getMillis()));

            while (r.size() > 12) {
               r.remove(0);
            }

            var4.a(var0, var2);
         });
      }
   }

   private void a(cw.a var1, String var2) {
      if (this.f.b()) {
         long var3 = Util.getMillis();
         if (var3 - q >= 80L) {
            q = var3;

            float var5 = switch (var1) {
               case a -> var2 != null && var2.startsWith("Wył") ? 0.84F : 1.0F;
               case b -> 1.19F;
               case c -> 0.94F;
               case d -> 1.06F;
               case e -> 1.12F;
            };
            String var6 = this.g.d();

            cs.a(switch (var6) {
               case "Kryształ" -> cs.b;
               case "Kropla" -> cs.c;
               default -> cs.a;
            }, var5, this.k.d());
         }
      }
   }

   private boolean a(cw.a var1) {
      return switch (var1) {
         case a -> this.a.b();
         case b -> this.b.b();
         case c -> this.c.b();
         case d -> this.d.b();
         case e -> true;
      };
   }

   @Override
   public int e() {
      return 160;
   }

   @Override
   public int f() {
      return 93;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      long var4 = Util.getMillis();
      long var6 = (long)(this.e.d() * 1000.0);
      List var8;
      if (var3) {
         var8 = List.of(
            new cw.b(cw.a.a, "KillAura", "Włączono", 4054148, var4),
            new cw.b(cw.a.b, "Party • Gracz", "siema, idziemy na spawn?", 8368895, var4),
            new cw.b(cw.a.c, "Waypoint • Gracz", "Baza  120 64 -340", 13073919, var4)
         );
      } else {
         r.removeIf(var4x -> var4 - var4x.e() > var6 + 220L);
         var8 = r.size() > 6 ? r.subList(r.size() - 6, r.size()) : r;
      }

      if (!var8.isEmpty()) {
         boolean var9 = this.l();
         boolean var10 = this.j > 0.5;
         int var11 = var10 ? this.f() - 29 : 0;
         int var12 = 0;

         for (int var13 = var8.size() - 1; var13 >= 0; var13--) {
            cw.b var14 = (cw.b)var8.get(var13);
            long var15 = var4 - var14.e();
            float var17 = Mth.clamp((float)var15 / 220.0F, 0.0F, 1.0F);
            float var18 = var3 ? 1.0F : Mth.clamp((float)(var6 + 220L - var15) / 220.0F, 0.0F, 1.0F);
            float var19 = Math.min(var17, var18);
            float var20 = 1.0F - (1.0F - var19) * (1.0F - var19);
            int var21 = (int)((1.0F - var20) * 170.0F) * (var9 ? 1 : -1);
            int var22 = var11 + (var10 ? -1 : 1) * var12 * 32;
            int var24 = (int)(216.0F * var20);
            if (var24 < 8) {
               var12++;
            } else {
               eq.a(var1, var21, var22, var21 + 160, var22 + 29, 5, -16118768, var14.d(), (int)(255.0F * var20));
               eq.a(var1, var21 + 1, var22 + 1, var21 + 160 - 1, var22 + 29 - 1, 7, (int)(140.0F * var20) << 24 | 526862);
               int var25 = (int)(255.0F * var20) << 24 | var14.d();
               eq.a(var1, var21 + 2, var22 + 6, var21 + 4, var22 + 29 - 6, 1, var25);
               int var26 = Math.max(16, (int)(255.0F * var20)) << 24;
               ef.a(var1, var14.b(), true, var21 + 9, var22 + 4, 144, var26 | 16777215);
               ef.a(var1, var14.c(), false, var21 + 9, var22 + 15, 144, var26 | 14475752);
               if (!var3) {
                  float var27 = Mth.clamp(1.0F - (float)var15 / (float)var6, 0.0F, 1.0F);
                  var1.fill(var21 + 8, var22 + 29 - 2, var21 + 8 + (int)(144.0F * var27), var22 + 29 - 1, var25);
               }

               var12++;
            }
         }
      }
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;
   }

   record b(cw.a a, String b, String c, int d, long e) {
   }
}
