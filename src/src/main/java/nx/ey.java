package nx;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Locale;

public class ey extends fc<Integer> {
   public ey(String var1, int var2) {
      super(var1, var2 & 16777215);
   }

   public int a(int var1) {
      return this.f >> 16 - 8 * var1 & 0xFF;
   }

   public void a(int var1, int var2) {
      int var3 = 16 - 8 * var1;
      int var4 = Math.max(0, Math.min(255, var2));
      this.f = this.f & ~(255 << var3) | var4 << var3;
   }

   @Override
   public JsonElement a() {
      return new JsonPrimitive(String.format(Locale.ROOT, "#%06X", this.f));
   }

   @Override
   public void a(JsonElement var1) {
      if (var1.isJsonPrimitive()) {
         try {
            String var2 = var1.getAsString().trim();
            if (var2.startsWith("#")) {
               var2 = var2.substring(1);
            }

            this.f = Integer.parseInt(var2, 16) & 16777215;
         } catch (NumberFormatException var3) {
         }
      }
   }
}
