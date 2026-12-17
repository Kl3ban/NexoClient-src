package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

public class bh extends cn {
   private static final String l = "Ognista obwódka";
   private static final String m = "Obwódka";
   private static final Identifier n = Identifier.fromNamespaceAndPath("nexoesp", "esp_fire_small");
   private static final Identifier o = Identifier.fromNamespaceAndPath("nexoesp", "esp_fire_medium");
   private static final Identifier p = Identifier.fromNamespaceAndPath("nexoesp", "esp_fire_big");
   public final fa a = this.a(new fa("Styl", "Ognista obwódka", "Ognista obwódka", "Obwódka"));
   public final fa b = this.a(new fa("Płomienie", "Lekkie", "Lekkie", "Średnie", "Duże"));
   public final ew c = this.a(new ew("Gracze", true));
   public final ey d = this.a(new ey("Kolor graczy", 16733525));
   public final ew e = this.a(new ew("Wrogie moby", true));
   public final ey f = this.a(new ey("Kolor wrogich", 16755200));
   public final ew g = this.a(new ew("Pasywne moby", false));
   public final ey h = this.a(new ey("Kolor pasywnych", 5635925));
   public final ew i = this.a(new ew("Przedmioty", false));
   public final ey j = this.a(new ey("Kolor przedm.", 5636095));
   public final fb k = this.a(new fb("Zasięg", 128.0, 16.0, 256.0, 8.0, " m"));
   private boolean q;

   public bh() {
      super("esp", "ESP", "Obwódka bytów widoczna przez ściany, z której leci lekki ogień.", ar.d, 71, true);
   }

   public int a(Entity var1) {
      if (!this.m()) {
         return -1;
      } else {
         Minecraft var2 = Minecraft.getInstance();
         if (var2.player != null && var1 != var2.player && var1.level().isClientSide()) {
            ey var3;
            if (var1 instanceof Player var4) {
               if (var4.isSpectator() || !this.c.b()) {
                  return -1;
               }

               if (co.aL != null && co.aL.a((Entity)var4)) {
                  return co.aL.e();
               }

               var3 = this.d;
            } else if (var1 instanceof Enemy) {
               if (!this.e.b()) {
                  return -1;
               }

               var3 = this.f;
            } else if (var1 instanceof Mob) {
               if (!this.g.b()) {
                  return -1;
               }

               var3 = this.h;
            } else {
               if (!(var1 instanceof ItemEntity)) {
                  return -1;
               }

               if (!this.i.b()) {
                  return -1;
               }

               var3 = this.j;
            }

            double var6 = this.k.d();
            return var2.player.distanceToSqr(var1) > var6 * var6 ? -1 : var3.d();
         } else {
            return -1;
         }
      }
   }

   public int b(Entity var1) {
      int var2 = this.a(var1);
      return var2 >= 0 && this.a.a("Ognista obwódka") ? ed.a(var2, var1.getBbHeight(), var1.position()) : var2;
   }

   public boolean c(Entity var1) {
      return this.a(var1) >= 0;
   }

   public Identifier a(Identifier var1) {
      if (!this.a.a("Ognista obwódka")) {
         return var1;
      } else {
         String var2 = this.b.d();

         return switch (var2) {
            case "Duże" -> p;
            case "Średnie" -> o;
            default -> n;
         };
      }
   }

   @Override
   protected void c() {
      this.q = false;
   }

   @Override
   public void a(Minecraft var1) {
      if (!this.q && var1.player != null) {
         this.q = true;
         if (!this.c.b() && !this.e.b() && !this.g.b() && !this.i.b()) {
            this.c.a(true);
            cw.a(cw.a.a, this.y, "Nic nie było zaznaczone – włączyłem graczy", 16758085);
         }
      }
   }
}
