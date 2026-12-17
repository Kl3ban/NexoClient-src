package nx;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.List;

public class fd extends fc<List<String>> {
   public final String a;
   public final int b;
   public boolean c;

   public fd(String var1, String var2, int var3) {
      super(var1, new ArrayList<>());
      this.a = var2;
      this.b = var3;
   }

   public fd b() {
      this.c = true;
      return this;
   }

   public boolean b(String var1) {
      for (String var3 : this.f) {
         if (var3.equalsIgnoreCase(var1)) {
            return true;
         }
      }

      return false;
   }

   public boolean c(String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!var2.isEmpty() && (this.c || !this.b(var2))) {
         this.f.add(var2.length() > this.b ? var2.substring(0, this.b) : var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean d(String var1) {
      return this.f.removeIf(var1x -> var1x.equalsIgnoreCase(var1));
   }

   @Override
   public JsonElement a() {
      JsonArray var1 = new JsonArray();

      for (String var3 : this.f) {
         var1.add(var3);
      }

      return var1;
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonArray()) {
         this.f.clear();

         for (JsonElement var3 : var1.getAsJsonArray()) {
            if (var3.isJsonPrimitive()) {
               this.c(var3.getAsString());
            }
         }
      }
   }
}
