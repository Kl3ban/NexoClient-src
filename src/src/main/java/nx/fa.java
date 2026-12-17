package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public class fa extends fc<String> {
   public final List<String> a;

   public fa(String var1, String var2, String... var3) {
      super(var1, var2);
      this.a = List.of(var3);
   }

   public boolean a(String var1) {
      return this.f.equals(var1);
   }

   public void a(int var1) {
      int var2 = this.a.indexOf(this.f);
      this.f = this.a.get(Math.floorMod(var2 + var1, this.a.size()));
   }

   @Override
   public JsonElement a() {
      return new JsonPrimitive(this.f);
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonPrimitive() && this.a.contains(var1.getAsString())) {
         this.f = var1.getAsString();
      }
   }
}
