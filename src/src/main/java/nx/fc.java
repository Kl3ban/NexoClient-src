package nx;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;

public abstract class fc<T> {
   public final String e;
   protected T f;
   public BooleanSupplier g = () -> true;

   protected fc(String var1, T var2) {
      this.e = var1;
      this.f = (T)var2;
   }

   public T d() {
      return this.f;
   }

   public void a(T var1) {
      this.f = (T)var1;
   }

   public abstract JsonElement a();

   public abstract void a(JsonElement var1);
}
