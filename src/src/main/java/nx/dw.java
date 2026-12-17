package nx;

import com.google.gson.JsonElement;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Objects;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class dw extends cn {
   private static final String f = "Prawa ręka";
   private static final String g = "Lewa ręka";
   private static final String h = "Totem";
   private static final String i = "Tarcza";
   public final fa a = this.a(new fa("Ustawiasz", "Prawa ręka", "Prawa ręka", "Lewa ręka", "Totem", "Tarcza"));
   public final dw.b b;
   public final dw.b c;
   public final dw.b d;
   public final dw.b e;

   public dw() {
      super("viewmodel", "ViewModel", "Pozycja i rozmiar itemów w rękach. Osobno: prawa ręka, lewa ręka, totem, tarcza.", ar.d, -1, false);
      String[] var1 = new String[]{"Pozycja X", "Pozycja Y", "Pozycja Z", "Obrót X", "Obrót Y", "Obrót Z", "Rozmiar"};

      for (int var2 = 0; var2 < var1.length; var2++) {
         this.a(
            var2 < 3
               ? new dw.a(var1[var2], var2, -1.0, 1.0, 0.02)
               : (var2 < 6 ? new dw.a(var1[var2], var2, -180.0, 180.0, 5.0) : new dw.a(var1[var2], var2, 0.3, 2.0, 0.05))
         );
      }

      this.b = new dw.b("Prawa ręka", "prawa");
      this.c = new dw.b("Lewa ręka", "lewa");
      this.d = new dw.b("Totem", "totem");
      this.e = new dw.b("Tarcza", "tarcza");
   }

   public void a(PoseStack var1, HumanoidArm var2, ItemStack var3) {
      float var4 = var2 == HumanoidArm.RIGHT ? 1.0F : -1.0F;
      dw.b var5 = var3.is(Items.TOTEM_OF_UNDYING) ? this.d : (var3.is(Items.SHIELD) ? this.e : (var2 == HumanoidArm.RIGHT ? this.b : this.c));
      var1.translate(var5.a(0).d() * var4, var5.a(1).d(), var5.a(2).d());
      var1.mulPose(Axis.XP.rotationDegrees(var5.a(3).d().floatValue()));
      var1.mulPose(Axis.YP.rotationDegrees(var5.a(4).d().floatValue() * var4));
      var1.mulPose(Axis.ZP.rotationDegrees(var5.a(5).d().floatValue() * var4));
      float var6 = var5.a(6).d().floatValue();
      var1.scale(var6, var6, var6);
   }

   final class a extends fb {
      private final int h;

      a(String var2, int var3, double var4, double var6, double var8) {
         Objects.requireNonNull(dw.this);
         super(var2, var3 == 6 ? 1.0 : 0.0, var4, var6, var8, "");
         this.h = var3;
         this.g = () -> false;
      }

      @Override
      public JsonElement a() {
         return null;
      }

      @Override
      public void a(JsonElement var1) {
         super.a(var1);

         for (dw.b var5 : new dw.b[]{dw.this.b, dw.this.c, dw.this.d, dw.this.e}) {
            var5.a(this.h).a(this.d());
         }
      }
   }

   public final class b {
      private final fb[] b;

      b(String var2, String var3) {
         Objects.requireNonNull(dw.this);
         super();
         this.b = new fb[]{
            this.a("Pozycja X", var3, 0.0, -1.0, 1.0, 0.02, ""),
            this.a("Pozycja Y", var3, 0.0, -1.0, 1.0, 0.02, ""),
            this.a("Pozycja Z", var3, 0.0, -1.0, 1.0, 0.02, ""),
            this.a("Obrót X", var3, 0.0, -180.0, 180.0, 5.0, "°"),
            this.a("Obrót Y", var3, 0.0, -180.0, 180.0, 5.0, "°"),
            this.a("Obrót Z", var3, 0.0, -180.0, 180.0, 5.0, "°"),
            this.a("Rozmiar", var3, 1.0, 0.3, 2.0, 0.05, "x")
         };

         for (fb var7 : this.b) {
            var7.g = () -> dw.this.a.a(var2);
         }
      }

      private fb a(String var1, String var2, double var3, double var5, double var7, double var9, String var11) {
         return dw.this.a(new fb(var1 + " (" + var2 + ")", var3, var5, var7, var9, var11));
      }

      public fb a(int var1) {
         return this.b[var1];
      }
   }
}
