package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;

public class fb extends fc<Double> {
   public final double b;
   public final double c;
   public final double d;
   private final String a;

   public fb(String var1, double var2, double var4, double var6, double var8, String var10) {
      super(var1, var2);
      this.b = var4;
      this.c = var6;
      this.d = var8;
      this.a = var10;
   }

   public void a(Double var1) {
      double var2 = Math.max(this.b, Math.min(this.c, var1));
      double var4 = this.b + Math.round((var2 - this.b) / this.d) * this.d;
      this.f = Math.max(this.b, Math.min(this.c, var4));
   }

   public double b() {
      return (this.f - this.b) / (this.c - this.b);
   }

   public void a(double var1) {
      this.a(Double.valueOf(this.b + Math.max(0.0, Math.min(1.0, var1)) * (this.c - this.b)));
   }

   public String c() {
      String var1 = this.d >= 1.0 ? String.valueOf(Math.round(this.f)) : String.format(Locale.ROOT, this.d >= 0.1 ? "%.1f" : "%.2f", this.f);
      return var1 + this.a;
   }

   @Override
   public JsonElement a() {
      return new JsonPrimitive(this.f);
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isNumber()) {
         this.a(Double.valueOf(var1.getAsDouble()));
      }
   }
}
