package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class fe extends fc<String> {
   public final String a;
   public final int b;
   public final boolean c;

   public fe(String var1, String var2, String var3, int var4, boolean var5) {
      super(var1, var2);
      this.a = var3;
      this.b = var4;
      this.c = var5;
   }

   public void a(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      super.a(var2.length() > this.b ? var2.substring(0, this.b) : var2);
   }

   @Override
   public JsonElement a() {
      return new JsonPrimitive(this.f);
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         this.a(var1.getAsString());
      }
   }
}
