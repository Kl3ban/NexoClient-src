package nx;

public class dh extends cn {
   public static final String[] a = new String[]{"Poświata", "Kontur", "Chams", "Tęcza", "Galaktyka", "Hologram"};
   public final fa b = this.a(new fa("Efekt", "Galaktyka", a));
   public final ey c = this.a(new ey("Kolor", 10501375));
   public final fb d = this.a(new fb("Siła", 75.0, 10.0, 100.0, 5.0, "%"));
   public final ew e = this.a(new ew("Główna ręka", true));
   public final ew f = this.a(new ew("Druga ręka", true));

   public dh() {
      super("shadereffects", "ShaderEffects", "Shadery na przedmiotach w ręce: poświata, kontur, chams, tęcza, galaktyka, hologram.", ar.d, -1, false);
   }

   public void a(boolean var1, boolean var2) {
      if (this.m() && !var2 && (var1 ? this.e.b() : this.f.b())) {
         int var3 = 0;

         for (int var4 = 0; var4 < a.length; var4++) {
            if (this.b.a(a[var4])) {
               var3 = var4;
            }
         }

         eh.a(ed.a(this.c.d() & 16777215, this.d.d() / 100.0), var3);
      }
   }
}
