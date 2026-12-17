package nx;

// Plain class instead of `record`: in the shipped jar the record accessors
// were renamed by the obfuscator (a()..h() became c()..j()), which makes the
// record declaration clash with the explicit methods below in javac.
// Fields, constructor and accessor methods are unchanged.
public final class ff {
   private final String a;
   private final int b;
   private final int c;
   private final int d;
   private final String e;
   private final String f;
   private final String g;
   private final long h;

   public ff(String a, int b, int c, int d, String e, String f, String g, long h) {
      this.a = a;
      this.b = b;
      this.c = c;
      this.d = d;
      this.e = e;
      this.f = f;
      this.g = g;
      this.h = h;
   }
   public boolean a() {
      return this.h > 0L;
   }

   public double a(double var1, double var3, double var5) {
      double var7 = this.b + 0.5 - var1;
      double var9 = this.c - var3;
      double var11 = this.d + 0.5 - var5;
      return Math.sqrt(var7 * var7 + var9 * var9 + var11 * var11);
   }

   public String b() {
      String var1 = this.e;

      return switch (var1) {
         case "minecraft:overworld" -> "Overworld";
         case "minecraft:the_nether" -> "Nether";
         case "minecraft:the_end" -> "End";
         default -> this.e;
      };
   }

   public String c() {
      return this.a;
   }

   public int d() {
      return this.b;
   }

   public int e() {
      return this.c;
   }

   public int f() {
      return this.d;
   }

   public String g() {
      return this.e;
   }

   public String h() {
      return this.f;
   }

   public String i() {
      return this.g;
   }

   public long j() {
      return this.h;
   }
}
