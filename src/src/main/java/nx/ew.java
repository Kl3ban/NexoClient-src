package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class ew extends fc<Boolean> {
   public ew(String var1, boolean var2) {
      super(var1, var2);
   }

   public boolean b() {
      return this.f;
   }

   public void c() {
      this.f = !this.f;
   }

   @Override
   public JsonElement a() {
      return new JsonPrimitive(this.f);
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isBoolean()) {
         this.f = var1.getAsBoolean();
      }
   }
}
