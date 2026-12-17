package nx;

public class cp extends cn {
   public final fb a = this.a(new fb("Siła", 50.0, 10.0, 90.0, 10.0, "%"));

   public cp() {
      super("motionblur", "MotionBlur", "Rozmycie ruchu: obraz zostawia smugę przy obracaniu i ruchu. Siła ustawiana suwakiem.", ar.d, -1, false);
   }

   public float e() {
      return (float)(this.a.d() / 100.0);
   }

   public int f() {
      return (int)Math.max(1L, Math.min(9L, Math.round(this.a.d() / 10.0)));
   }
}
