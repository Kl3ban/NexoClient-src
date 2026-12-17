package nx;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public class bo extends cn {
   public final fb a = this.a(new fb("Prędkość", 1.0, 0.1, 5.0, 0.1, ""));
   public final ew b = this.a(new ew("Interakcje", true));
   private Vec3 c;
   private Vec3 d;
   private float e;
   private float f;

   public bo() {
      super("freecam", "Freecam", "Wolna kamera latająca przez ściany.", ar.d, -1, false);
   }

   @Override
   public boolean a_() {
      return false;
   }

   public boolean e() {
      return this.m() && this.c != null;
   }

   @Override
   protected void c() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.player != null && var1.level != null) {
         this.c = var1.gameRenderer.mainCamera().position();
         this.d = this.c;
         this.e = var1.gameRenderer.mainCamera().yRot();
         this.f = var1.gameRenderer.mainCamera().xRot();
      } else {
         this.n();
      }
   }

   @Override
   protected void b() {
      Minecraft var1 = Minecraft.getInstance();
      if (this.c != null) {
         for (KeyMapping var5 : d(var1)) {
            var5.setDown(cf.a(var1, var5));
         }
      }

      this.c = null;
      this.d = null;
   }

   @Override
   public void b(Minecraft var1) {
      if (this.c != null) {
         if (var1.player != null && var1.level != null) {
            double var2 = 0.0;
            double var4 = 0.0;
            double var6 = 0.0;
            if (var1.gui.screen() == null) {
               if (cf.a(var1, var1.options.keyUp)) {
                  var2++;
               }

               if (cf.a(var1, var1.options.keyDown)) {
                  var2--;
               }

               if (cf.a(var1, var1.options.keyLeft)) {
                  var4++;
               }

               if (cf.a(var1, var1.options.keyRight)) {
                  var4--;
               }

               if (cf.a(var1, var1.options.keyJump)) {
                  var6++;
               }

               if (cf.a(var1, var1.options.keyShift)) {
                  var6--;
               }
            }

            for (KeyMapping var11 : d(var1)) {
               var11.setDown(false);
            }

            if (!this.b.b()) {
               while (var1.options.keyAttack.consumeClick()) {
               }

               while (var1.options.keyUse.consumeClick()) {
               }

               var1.options.keyAttack.setDown(false);
               var1.options.keyUse.setDown(false);
            }

            double var17 = this.a.d() * (cf.a(var1, var1.options.keySprint) ? 2 : 1);
            double var18 = Math.sqrt(var2 * var2 + var4 * var4);
            if (var18 > 1.0) {
               var2 /= var18;
               var4 /= var18;
            }

            float var12 = this.e * (float) (Math.PI / 180.0);
            double var13 = Math.sin(var12);
            double var15 = Math.cos(var12);
            this.d = this.c;
            this.c = this.c.add((var4 * var15 - var2 * var13) * var17, var6 * var17, (var2 * var15 + var4 * var13) * var17);
         } else {
            this.n();
         }
      }
   }

   public boolean a(Entity var1, double var2, double var4) {
      if (this.e() && var1 == Minecraft.getInstance().player) {
         this.e += (float)var2 * 0.15F;
         this.f = Mth.clamp(this.f + (float)var4 * 0.15F, -90.0F, 90.0F);
         return true;
      } else {
         return false;
      }
   }

   public boolean f() {
      return this.e() && this.b.b();
   }

   public Vec3 a(float var1) {
      return this.d.lerp(this.c, var1);
   }

   public float g() {
      return this.e;
   }

   public float h() {
      return this.f;
   }

   private static KeyMapping[] d(Minecraft var0) {
      return new KeyMapping[]{
         var0.options.keyUp,
         var0.options.keyDown,
         var0.options.keyLeft,
         var0.options.keyRight,
         var0.options.keyJump,
         var0.options.keyShift,
         var0.options.keySprint
      };
   }
}
