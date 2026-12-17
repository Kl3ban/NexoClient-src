package nx;

import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.joml.Vector3f;

public final class ei {
   private final BiConsumer<Identifier, Consumer<VertexConsumer>> a;
   private final Vector3f b;
   private final Vector3f c;
   private final Vector3f d;
   private final Vector3f e;
   private final Map<Identifier, List<Consumer<VertexConsumer>>> f = new LinkedHashMap<>();

   public ei(BiConsumer<Identifier, Consumer<VertexConsumer>> var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5) {
      this.a = var1;
      this.b = new Vector3f(var2);
      this.c = new Vector3f(var3);
      this.d = new Vector3f(var4);
      this.e = new Vector3f(var5);
   }

   public void a() {
      this.f.forEach((var1, var2) -> this.a.accept(var1, var1x -> {
         for (Consumer var3 : var2) {
            var3.accept(var1x);
         }
      }));
   }

   private void a(Identifier var1, Consumer<VertexConsumer> var2) {
      this.f.computeIfAbsent(var1, var0 -> new ArrayList<>()).add(var2);
   }

   public void a(Identifier var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      this.a(var1, var2, var3, var4, var5, var5, var6, var7, var8);
   }

   public void a(Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      float var10 = (float)Math.cos(var7);
      float var11 = (float)Math.sin(var7);
      this.a(var1, var2, var3, var4, var10 * var5, var11 * var5, -var11 * var6, var10 * var6, var8, var9);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8) {
      float var9 = var3 - var1;
      float var10 = var4 - var2;
      float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
      if (!(var11 < 1.0E-4F)) {
         float var12 = var9 / var11;
         float var13 = var10 / var11;
         float var14 = var11 / 2.0F + var6 * 0.6F;
         this.a(eu.a, (var1 + var3) / 2.0F, (var2 + var4) / 2.0F, var5, var12 * var14, var13 * var14, -var13 * var6, var12 * var6, var7, var8);
      }
   }

   private void a(Identifier var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      if (!(var10 <= 0.01F)) {
         int var11 = a(var9, var10);
         this.a(var1, var9x -> {
            this.a(var9x, var2 - var5 - var7, var3 - var6 - var8, var4, 0.0F, 1.0F, var11);
            this.a(var9x, var2 + var5 - var7, var3 + var6 - var8, var4, 1.0F, 1.0F, var11);
            this.a(var9x, var2 + var5 + var7, var3 + var6 + var8, var4, 1.0F, 0.0F, var11);
            this.a(var9x, var2 - var5 + var7, var3 - var6 + var8, var4, 0.0F, 0.0F, var11);
         });
      }
   }

   public void a(Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, int var5, float var6, float var7) {
      int var8 = -16777216;
      int var9 = a(var5, var6);
      int var10 = a(eu.a(var5, 16777215, 0.35), var7);
      this.a(eu.t, var8x -> {
         this.a(var8x, var1, 0.0F, 1.0F, var8);
         this.a(var8x, var2, 0.0F, 0.0F, var9);
         this.a(var8x, var3, 1.0F, 0.0F, var10);
         this.a(var8x, var4, 1.0F, 1.0F, var8);
         this.a(var8x, var4, 1.0F, 1.0F, var8);
         this.a(var8x, var3, 1.0F, 0.0F, var10);
         this.a(var8x, var2, 0.0F, 0.0F, var9);
         this.a(var8x, var1, 0.0F, 1.0F, var8);
      });
   }

   private void a(VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      b(
         var1,
         this.b.x + this.c.x * var2 + this.d.x * var3 + this.e.x * var4,
         this.b.y + this.c.y * var2 + this.d.y * var3 + this.e.y * var4,
         this.b.z + this.c.z * var2 + this.d.z * var3 + this.e.z * var4,
         var5,
         var6,
         var7
      );
   }

   private void a(VertexConsumer var1, Vector3f var2, float var3, float var4, int var5) {
      b(
         var1,
         this.c.x * var2.x + this.d.x * var2.y + this.e.x * var2.z,
         this.c.y * var2.x + this.d.y * var2.y + this.e.y * var2.z,
         this.c.z * var2.x + this.d.z * var2.y + this.e.z * var2.z,
         var3,
         var4,
         var5
      );
   }

   private static void b(VertexConsumer var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      var0.addVertex(var1, var2, var3).setColor(var6).setUv(var4, var5).setOverlay(OverlayTexture.NO_OVERLAY).setLight(15728880).setNormal(0.0F, 1.0F, 0.0F);
   }

   private static int a(int var0, float var1) {
      return 0xFF000000 | eu.b(var0 & 16777215, var1);
   }
}
