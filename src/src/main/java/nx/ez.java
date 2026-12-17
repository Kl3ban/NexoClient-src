package nx;

import com.google.gson.JsonElement;
import net.minecraft.client.KeyMapping;

public class ez extends fc<KeyMapping> {
   public ez(String var1, KeyMapping var2) {
      super(var1, var2);
   }

   public ez(KeyMapping var1) {
      super("Bind", var1);
   }

   public String b() {
      return this.f.isUnbound() ? "brak" : this.f.getTranslatedKeyMessage().getString();
   }

   @Override
   public JsonElement a() {
      return null;
   }

   @Override
   public void a(JsonElement var1) {
   }
}
