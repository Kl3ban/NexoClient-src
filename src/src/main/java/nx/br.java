package nx;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.ArrayDeque;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class br extends cn {
   private static final int k = 9403391;
   private static final float l = 160.0F;
   private static final Identifier m = Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/snow_glow.png");
   public final fa a = this.a(
      new fa("Efekt", "Poświata", "Poświata", "Płomienie", "Iskry", "Błyskawice", "Orbity", "Gwiazdki", "Serca", "Śnieg", "Dusze", "Runy", "Brak")
   );
   public final fa b = this.a(new fa("Ruch przedmiotu", "Brak", "Brak", "Unoszenie", "Obracanie", "Puls", "Kołysanie"));
   public final ey c = this.a(new ey("Kolor", 9403391));
   public final ew d = this.a(new ew("Tęczowy", false));
   public final fb e = this.a(new fb("Rozmiar", 1.0, 0.4, 2.0, 0.1, "x"));
   public final fb f = this.a(new fb("Jasność", 80.0, 10.0, 100.0, 5.0, "%"));
   public final fb g = this.a(new fb("Tempo", 1.0, 0.2, 3.0, 0.1, "x"));
   public final ew h = this.a(new ew("Smuga przy machnięciu", true));
   public final ew i = this.a(new ew("Główna ręka", true));
   public final ew j = this.a(new ew("Druga ręka", true));
   private final Vector3f n = new Vector3f(1.0F, 0.0F, 0.0F);
   private final Vector3f o = new Vector3f(0.0F, 1.0F, 0.0F);
   private final Vector3f p = new Vector3f(0.0F, 0.0F, 1.0F);
   private final Vector3f q = new Vector3f();
   private final Vector3f r = new Vector3f();
   private final ArrayDeque<br.a> s = new ArrayDeque<>();
   private boolean t;

   public br() {
      super("handeffects", "HandEffects", "Efekty na przedmiotach trzymanych w ręce.", ar.d, -1, false);
   }

   private boolean c(boolean var1) {
      return this.m() && (var1 ? this.i.b() : this.j.b());
   }

   private double e() {
      return System.nanoTime() / 1000000L % 100000000L / 1000.0 * this.g.d();
   }

   public void a(Matrix4f var1) {
      this.t = false;
      var1.transformDirection(this.n.set(1.0F, 0.0F, 0.0F)).normalize();
      var1.transformDirection(this.o.set(0.0F, 1.0F, 0.0F)).normalize();
      var1.transformDirection(this.p.set(0.0F, 0.0F, 1.0F)).normalize();
   }

   public void a(PoseStack var1, Matrix4f var2, HumanoidArm var3, boolean var4, boolean var5) {
      eh.a(0, 0.0);
      if (this.c(var4) && !var5) {
         if (this.a.a("Płomienie")) {
            eh.a(ed.a(this.a(16742938, 0.0), this.e.d() / 2.0), this.f.d() / 100.0);
         }

         float var6 = var3 == HumanoidArm.RIGHT ? 1.0F : -1.0F;
         var2.transformPosition(this.q.set(0.02F * var6, 0.3F, -0.05F));
         this.q.add(this.p.x * 0.12F, this.p.y * 0.12F, this.p.z * 0.12F);
         var2.transformPosition(this.r.set(0.02F * var6, 0.55F, -0.22F));
         this.t = true;
         double var7 = this.e();
         String var9 = this.b.d();
         switch (var9) {
            case "Unoszenie":
               var1.translate(0.0F, (float)Math.sin(var7 * 2.5) * 0.04F, 0.0F);
               break;
            case "Obracanie":
               var1.translate(0.07F * var6, 0.2F, 0.07F);
               var1.mulPose(Axis.YP.rotationDegrees((float)(var7 * 120.0 % 360.0)));
               var1.translate(-0.07F * var6, -0.2F, -0.07F);
               break;
            case "Puls":
               float var11 = 1.0F + 0.08F * (float)Math.sin(var7 * 5.0);
               var1.translate(0.0F, 0.2F, 0.0F);
               var1.scale(var11, var11, var11);
               var1.translate(0.0F, -0.2F, 0.0F);
               break;
            case "Kołysanie":
               var1.mulPose(Axis.ZP.rotationDegrees((float)Math.sin(var7 * 2.2) * 7.0F));
         }
      }
   }

   private int a(double var1) {
      return this.d.b() ? eu.a(var1) : this.c.d() & 16777215;
   }

   private int a(int var1, double var2) {
      return !this.d.b() && this.c.d() == 9403391 ? var1 : this.a(var2);
   }

   public void a(BiConsumer<Identifier, Consumer<VertexConsumer>> var1, boolean var2, float var3) {
      if (this.t && this.c(var2)) {
         this.t = false;
         float var4 = this.e.d().floatValue();
         float var5 = this.f.d().floatValue() / 100.0F;
         double var6 = this.e();
         ei var8 = new ei(var1, this.q, this.n, this.o, this.p);
         String var9 = this.a.d();
         switch (var9) {
            case "Poświata":
               this.a(var8, var6, var4, var5);
               break;
            case "Iskry":
               this.b(var8, var6, var4, var5);
               break;
            case "Błyskawice":
               this.c(var8, var6, var4, var5);
               break;
            case "Orbity":
               this.d(var8, var6, var4, var5);
               break;
            case "Gwiazdki":
               this.e(var8, var6, var4, var5);
               break;
            case "Serca":
               this.f(var8, var6, var4, var5);
               break;
            case "Śnieg":
               this.g(var8, var6, var4, var5);
               break;
            case "Dusze":
               this.h(var8, var6, var4, var5);
               break;
            case "Runy":
               this.i(var8, var6, var4, var5);
         }

         if (var2 && this.h.b()) {
            this.a(var8, var3, var5);
         }

         var8.a();
      }
   }

   private static float a(int var0, long var1) {
      long var3 = var0 * -7046029254386353131L + var1 * -4417276706812531889L;
      var3 = (var3 ^ var3 >>> 29) * -4658895280553007687L;
      return (float)(var3 >>> 40 & 65535L) / 65535.0F;
   }

   private static float a(float var0) {
      return Math.min(1.0F, Math.min(var0, 1.0F - var0) * 5.0F);
   }

   private void a(ei var1, double var2, float var4, float var5) {
      float var6 = 1.0F + 0.12F * (float)Math.sin(var2 * 3.0);
      var1.a(eu.a, 0.0F, 0.0F, -0.1F, 0.62F * var4 * var6, 0.0F, this.a(0.0), 0.5F * var5);
      var1.a(eu.b, 0.0F, 0.0F, -0.1F, 0.85F * var4, (float)(var2 * 0.4), this.a(0.3), 0.35F * var5);
      var1.a(eu.d, 0.0F, 0.0F, -0.05F, 0.5F * var4 * var6, (float)(var2 * 0.3), eu.a(this.a(0.1), 16777215, 0.3), 0.3F * var5);

      for (int var7 = 0; var7 < 6; var7++) {
         double var8 = var2 * 0.5 + var7 / 6.0;
         long var10 = (long)Math.floor(var8);
         float var12 = (float)(var8 - var10);
         float var13 = (a(var7, var10) - 0.5F) * 0.7F * var4;
         float var14 = (a(var7 + 50, var10) - 0.5F) * 0.6F * var4 + var12 * 0.15F;
         var1.a(eu.a, var13, var14, 0.05F, 0.028F * var4, 0.0F, eu.a(this.a(var7 / 6.0), 16777215, 0.5), a(var12) * var5);
      }
   }

   private void b(ei var1, double var2, float var4, float var5) {
      var1.a(eu.a, 0.0F, 0.0F, -0.08F, 0.4F * var4, 0.0F, this.a(0.0), 0.3F * var5);

      for (int var6 = 0; var6 < 22; var6++) {
         double var7 = var2 * 1.7 + var6 * 0.37;
         long var9 = (long)Math.floor(var7);
         float var11 = (float)(var7 - var9);
         double var12 = a(var6, var9) * Math.PI * 2.0;
         float var14 = (0.08F + 0.36F * (1.0F - (1.0F - var11) * (1.0F - var11)) * (0.5F + a(var6 + 9, var9))) * var4;
         float var15 = (float)Math.cos(var12) * var14;
         float var16 = (float)Math.sin(var12) * var14 - var11 * var11 * 0.16F * var4;
         var1.a(eu.a, var15, var16, 0.05F, 0.05F * var4 * (1.0F - var11 * 0.6F), 0.0F, this.a(var6 / 22.0), (1.0F - var11) * var5);
         var1.a(eu.c, var15, var16, 0.06F, 0.014F * var4, 0.0F, 16777215, (1.0F - var11) * var5);
      }
   }

   private void c(ei var1, double var2, float var4, float var5) {
      int var6 = this.a(7324671, 0.0);
      var1.a(eu.a, 0.0F, 0.0F, -0.08F, 0.5F * var4, 0.0F, var6, (0.28F + 0.12F * (float)Math.sin(var2 * 31.0)) * var5);
      long var7 = (long)Math.floor(var2 * 14.0);

      for (int var9 = 0; var9 < 5; var9++) {
         long var10 = var7 + var9 * 1000L;
         if (!(a(var9 + 70, var10) < 0.25F)) {
            double var12 = a(var9, var10) * Math.PI * 2.0;
            float var14 = (float)Math.cos(var12) * 0.05F * var4;
            float var15 = (float)Math.sin(var12) * 0.05F * var4;
            float var16 = (float)Math.cos(var12) * 0.075F * var4;
            float var17 = (float)Math.sin(var12) * 0.075F * var4;

            for (int var18 = 0; var18 < 5; var18++) {
               float var19 = var14 + var16 + (a(var9 * 10 + var18, var10) - 0.5F) * 0.11F * var4;
               float var20 = var15 + var17 + (a(var9 * 10 + var18 + 300, var10) - 0.5F) * 0.11F * var4;
               float var21 = 1.0F - var18 / 6.0F;
               var1.a(var14, var15, var19, var20, 0.05F, 0.06F * var4 * var21, var6, 0.8F * var5 * var21);
               var1.a(var14, var15, var19, var20, 0.055F, 0.018F * var4 * var21, 16777215, var5 * var21);
               var14 = var19;
               var15 = var20;
            }
         }
      }
   }

   private void d(ei var1, double var2, float var4, float var5) {
      for (int var6 = 0; var6 < 3; var6++) {
         int var7 = this.a(var6 / 3.0);

         for (int var8 = 14; var8 >= 0; var8--) {
            double var9 = var2 * 3.2 - var8 * 0.055 + var6 * Math.PI * 2.0 / 3.0;
            float var11 = 0.3F * var4;
            float var12 = 1.0F - var8 / 15.0F;
            float var13 = (float)Math.cos(var9) * var11;
            float var14 = (float)Math.sin(var9 + var6) * 0.12F * var4;
            float var15 = (float)Math.sin(var9) * var11 * 0.6F;
            var1.a(eu.a, var13, var14, var15, (var8 == 0 ? 0.085F : 0.065F * var12) * var4, 0.0F, var7, (var8 == 0 ? 1.0F : var12 * var12 * 0.55F) * var5);
            if (var8 == 0) {
               var1.a(eu.c, var13, var14, var15 + 0.01F, 0.018F * var4, 0.0F, 16777215, var5);
            }
         }
      }
   }

   private void e(ei var1, double var2, float var4, float var5) {
      var1.a(eu.a, 0.0F, 0.0F, -0.08F, 0.45F * var4, 0.0F, this.a(0.0), 0.22F * var5);

      for (int var6 = 0; var6 < 12; var6++) {
         double var7 = var2 * 0.9 + var6 * 0.41;
         long var9 = (long)Math.floor(var7);
         float var11 = (float)(var7 - var9);
         float var12 = (float)Math.sin(var11 * Math.PI);
         float var13 = (a(var6, var9) - 0.5F) * 0.75F * var4;
         float var14 = (a(var6 + 30, var9) - 0.5F) * 0.65F * var4;
         var1.a(
            eu.e,
            var13,
            var14,
            0.05F,
            (0.05F + 0.06F * a(var6 + 60, var9)) * var4 * var12,
            a(var6 + 90, var9) * 3.0F + var11,
            eu.a(this.a(var6 / 12.0), 16777215, 0.35),
            var12 * var5
         );
      }
   }

   private void f(ei var1, double var2, float var4, float var5) {
      int var6 = this.a(16732027, 0.0);
      var1.a(eu.a, 0.0F, 0.0F, -0.08F, 0.42F * var4, 0.0F, var6, 0.22F * var5);

      for (int var7 = 0; var7 < 9; var7++) {
         double var8 = var2 * 0.8 + var7 * 0.31;
         long var10 = (long)Math.floor(var8);
         float var12 = (float)(var8 - var10);
         float var13 = ((a(var7, var10) - 0.5F) * 0.55F + (float)Math.sin(var2 * 3.0 + var7) * 0.03F) * var4;
         float var14 = (-0.2F + var12 * 0.5F) * var4;
         var1.a(
            eu.q,
            var13,
            var14,
            0.05F,
            0.05F * var4 * (0.6F + 0.6F * a(var7 + 20, var10)),
            (float)Math.sin(var2 * 2.0 + var7) * 0.35F,
            this.d.b() ? this.a(var7 / 9.0) : var6,
            a(var12) * var5
         );
      }
   }

   private void g(ei var1, double var2, float var4, float var5) {
      int var6 = this.a(13627391, 0.0);
      var1.a(eu.b, 0.0F, 0.0F, -0.08F, 0.6F * var4, (float)(var2 * 0.2), var6, 0.28F * var5);

      for (int var7 = 0; var7 < 14; var7++) {
         double var8 = var2 * 0.6 + var7 * 0.29;
         long var10 = (long)Math.floor(var8);
         float var12 = (float)(var8 - var10);
         float var13 = ((a(var7, var10) - 0.5F) * 0.65F + (float)Math.sin(var2 * 2.0 + var7) * 0.04F) * var4;
         float var14 = (0.3F - var12 * 0.55F) * var4;
         var1.a(
            m,
            var13,
            var14,
            0.05F,
            (0.03F + 0.04F * a(var7 + 20, var10)) * var4,
            (float)(var2 % 1000.0) + var7,
            this.d.b() ? this.a(var7 / 14.0) : var6,
            a(var12) * var5
         );
      }
   }

   private void h(ei var1, double var2, float var4, float var5) {
      int var6 = this.a(5564128, 0.0);
      var1.a(eu.a, 0.0F, 0.0F, -0.08F, 0.5F * var4, 0.0F, var6, 0.28F * var5);

      for (int var7 = 0; var7 < 7; var7++) {
         double var8 = var2 * 0.55 + var7 / 7.0;
         float var10 = (float)(var8 - Math.floor(var8));
         double var11 = var2 * 2.4 + var7 * Math.PI * 2.0 / 7.0;
         float var13 = (0.26F - 0.12F * var10) * var4;
         float var14 = (float)Math.cos(var11) * var13;
         float var15 = (-0.22F + var10 * 0.5F) * var4;
         float var16 = (float)Math.sin(var11) * var13 * 0.6F;
         var1.a(
            eu.l, var14, var15, var16, 0.06F * var4, 0.08F * var4, 0.0F, eu.a(this.d.b() ? this.a(var7 / 7.0) : var6, 16777215, 0.3), a(var10) * 0.9F * var5
         );
      }
   }

   private void i(ei var1, double var2, float var4, float var5) {
      int var6 = this.a(0.0);
      var1.a(eu.a, 0.0F, 0.0F, -0.1F, 0.5F * var4, 0.0F, var6, 0.25F * var5);
      var1.a(eu.m, 0.0F, 0.0F, -0.08F, 0.42F * var4, (float)(var2 % 1000.0 * 0.6), var6, 0.8F * var5);
      var1.a(eu.m, 0.0F, 0.0F, -0.07F, 0.24F * var4, (float)(-var2 % 1000.0), eu.a(this.a(0.4), 16777215, 0.4), 0.6F * var5);
   }

   private void a(ei var1, float var2, float var3) {
      long var4 = System.nanoTime() / 1000000L;

      while (!this.s.isEmpty() && (float)(var4 - this.s.peekFirst().c()) > 160.0F) {
         this.s.removeFirst();
      }

      if (var2 > 0.0F) {
         this.s.addLast(new br.a(this.a(this.q), this.a(this.r), var4));
      }

      br.a var6 = null;

      for (br.a var8 : this.s) {
         if (var6 != null) {
            var1.a(
               var6.a(),
               var6.b(),
               var8.b(),
               var8.a(),
               this.a(0.0),
               0.55F * var3 * (1.0F - (float)(var4 - var6.c()) / 160.0F),
               0.55F * var3 * (1.0F - (float)(var4 - var8.c()) / 160.0F)
            );
         }

         var6 = var8;
      }
   }

   private Vector3f a(Vector3f var1) {
      return new Vector3f(var1.dot(this.n), var1.dot(this.o), var1.dot(this.p));
   }

   record a(Vector3f a, Vector3f b, long c) {
   }
}
