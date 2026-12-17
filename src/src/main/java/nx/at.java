package nx;

import net.minecraft.client.Minecraft;

public class at extends cn {
   public final fa a = this.a(new fa("Język / Language", "English", "English", "Polski"));
   public final ew b = this.a(new ew("Wybrano język", false));
   public final ey c = this.a(new ey("Kolor motywu", 15878763));
   public final ew d = this.a(new ew("Font Montserrat", true));
   public final ew e = this.a(new ew("Animacje GUI", true));
   public final ew f = this.a(new ew("Widgety pod menu", true));
   public final ew g = this.a(new ew("Dźwięk otwierania", true));
   public final fb h = this.a(new fb("Głośność otwierania", 60.0, 5.0, 100.0, 5.0, "%"));
   public final fa i = this.a(new fa("Styl GUI", "LiquidGlass", "Minimalny", "Ciemny", "LiquidGlass"));
   public final ew j = this.a(new ew("Przyciemnienie tła", true));
   public final fb k = this.a(new fb("Szerokość GUI", 500.0, 360.0, 1600.0, 1.0, " px"));
   public final fb l = this.a(new fb("Wysokość GUI", 320.0, 240.0, 1000.0, 1.0, " px"));
   public final fb m = this.a(new fb("Skala GUI", 100.0, 50.0, 200.0, 5.0, "%"));
   public final ew n = this.a(new ew("Ustawienia z boku", true));
   public final fb o = this.a(new fb("Szerokość panelu ustawień", 190.0, 150.0, 420.0, 1.0, " px"));
   public final fb p = this.a(new fb("Pozycja okna X", -1.0, -1.0, 8000.0, 1.0, ""));
   public final fb q = this.a(new fb("Pozycja okna Y", -1.0, -1.0, 8000.0, 1.0, ""));
   public final ey r = this.a(new ey("HUD: akcent", 15878763));
   public final ey s = this.a(new ey("HUD: tło", 1316636));
   public final ey t = this.a(new ey("HUD: tekst", 15921909));
   public final fb u = this.a(new fb("HUD: krycie tła", 90.0, 20.0, 100.0, 5.0, "%"));
   public final fb v = this.a(new fb("HUD: niebiański blask", 80.0, 0.0, 100.0, 5.0, "%"));
   public final fb w = this.a(new fb("HUD: zaokrąglenie", 5.0, 0.0, 8.0, 1.0, " px"));

   public at() {
      super("open_menu", "ClickGUI", "To menu. Ustaw kolor i klawisz otwierania.", ar.f, 344, false);
      this.b.g = () -> false;
      this.p.g = () -> false;
      this.q.g = () -> false;
      this.o.g = this.n::b;
   }

   @Override
   public boolean b_() {
      return false;
   }

   @Override
   public void a_(Minecraft var1) {
      if (var1.gui.screen() == null) {
         var1.gui.setScreen(new c());
         if (this.g.b()) {
            cs.a(cs.d, 1.0F, this.h.d());
         }
      }
   }
}
