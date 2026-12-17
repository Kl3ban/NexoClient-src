package nx;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.mojang.math.Axis;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;

public class ec extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final Identifier a = a("white");
   private static final Identifier b = a("halo");
   private static final Identifier c = a("crown");
   private static final Identifier d = a("santa_cloth");
   private static final Identifier e = a("fur");
   private static final Identifier f = eu.a;
   private static final ec.b g = new ec.b(a("wing_angel"), a("wing_angel"), 0.36F, 1.15F, 16774360);
   private static final ec.b h = new ec.b(a("wing_demon"), a("wing_demon_gray"), 0.39F, 1.2F, 16719920);
   private static final ec.b i = new ec.b(a("wing_butterfly"), a("wing_butterfly_gray"), 0.47F, 0.95F, 16736448);
   private static final Identifier j = eu.h;
   private static final float[] k = new float[]{64.0F, 40.0F, 17.0F, -5.0F, -27.0F, -48.0F};
   private static final float[] l = new float[]{0.8F, 1.08F, 1.2F, 1.12F, 0.94F, 0.68F};
   private static final int m = 6;
   private static final int n = 60;
   private static final int o = 22;
   private static final int p = 16;
   private static final float q = 25.0F;
   private static final float r = 160.0F;
   private static final float s = 0.0625F;
   private static final float t = 0.014F;
   private static final float u = 0.42F;

   public ec(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }

   private static Identifier a(String var0) {
      return Identifier.fromNamespaceAndPath("nexoesp", "textures/cosmetics/" + var0 + ".png");
   }

   public void a(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (!var4.isInvisible && var7.level != null && var7.level.getEntity(var4.id) instanceof Player var8) {
         ax var15 = ax.a(var8);
         if (var15 != null) {
            String var11 = var15.a.d();

            ec.b var10 = switch (var11) {
               case "Anioł" -> g;
               case "Demon" -> h;
               case "Motyl" -> i;
               default -> null;
            };
            if (var10 != null || var15.a.a("Energia")) {
               var1.pushPose();
               this.getParentModel().body.translateAndRotate(var1);
               if (var10 != null) {
                  this.a(var1, var2, var3, var4, var10, var15);
               } else {
                  this.a(var1, var2, var4, var15);
               }

               var1.popPose();
            }

            Identifier var16 = var15.i();
            if (var16 != null && !var4.chestEquipment.is(Items.ELYTRA)) {
               var1.pushPose();
               if (!var4.chestEquipment.isEmpty()) {
                  var1.translate(0.0F, -0.053125F, 0.06875F);
               }

               this.getParentModel().body.translateAndRotate(var1);
               this.a(var1, var2, var3, var4, var15, var16);
               var1.popPose();
            }

            if (var15.h.b()) {
               this.c(var1, var2, var4, var15);
            }

            boolean var17 = var15.g.b() || !var15.b.a("Brak");
            if (var17) {
               var1.pushPose();
               this.getParentModel().head.translateAndRotate(var1);
               String var13 = var15.b.d();
               switch (var13) {
                  case "Korona":
                     this.a(var1, var2, var3, var15);
                     break;
                  case "Cylinder":
                     this.a(var1, var2, var3);
                     break;
                  case "Czarodziej":
                     this.b(var1, var2, var3);
                     break;
                  case "Mikołaj":
                     this.b(var1, var2, var3, var15);
                     break;
                  case "Kocie uszy":
                     this.c(var1, var2, var3, var15);
                     break;
                  case "Rogi":
                     this.d(var1, var2, var3, var15);
                     break;
                  case "Kowbojski":
                     this.c(var1, var2, var3);
               }

               if (var15.g.b()) {
                  this.b(var1, var2, var4, var15);
               }

               var1.popPose();
            }
         }
      }
   }

   private void a(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, ec.b var5, ax var6) {
      float var7 = var4.ageInTicks;
      boolean var8 = var4.walkAnimationSpeed > 0.2F;
      float var9 = var4.isFallFlying ? 0.35F : (var8 ? 0.28F : 0.12F);
      boolean var10 = var6.h();
      int var11 = var10 ? var6.f() : 16777215;
      Identifier var12 = var10 ? var5.b() : var5.a();
      if (var6.o.b()) {
         int var13 = var10 ? var11 : var5.e();
         boolean var14 = var4.isFallFlying;
         a(var2, var1, RenderTypes.entityTranslucentEmissive(var12), (var6x, var7x) -> {
            for (int var8x = 4; var8x >= 1; var8x--) {
               float var9x = var8x * (var6.n.b() ? 2.2F : 0.0F);
               float var10x = 0.32F * (1.0F - var8x / 5.0F);
               a(var6x, var7x, var5, var6, var7 - var9x, var9, var14, (int)(var10x * 255.0F) << 24 | var13, 15728880, 0.035F * var8x, 1.0F + var8x * 0.035F);
            }
         });
      }

      boolean var15 = var4.isFallFlying;
      a(
         var2,
         var1,
         RenderTypes.entityTranslucent(var12),
         (var7x, var8x) -> a(var7x, var8x, var5, var6, var7, var9, var15, 0xFF000000 | var11, var3, 0.0F, 1.0F)
      );
   }

   private static void a(
      PoseStack var0, VertexConsumer var1, ec.b var2, ax var3, float var4, float var5, boolean var6, int var7, int var8, float var9, float var10
   ) {
      float var11 = var3.n.b() ? (float)Math.sin(var4 * var5) : 0.0F;
      float var12 = var6 ? 0.15F : 0.55F + var11 * 0.3F;

      for (byte var13 = -1; var13 <= 1; var13 += 2) {
         var0.pushPose();
         var0.translate(0.06 * var13, 0.22, 0.15 + var9);
         var0.mulPose(Axis.YP.rotation(-var13 * var12));
         var0.mulPose(Axis.ZP.rotation(-var13 * (0.12F + var11 * 0.08F)));
         float var14 = var2.d() * var13 * var10;
         float var15 = var2.d() * var10;
         float var16 = -var2.c() * var15;
         float var17 = var16 + var15;
         a(
            var1,
            var0,
            0.0F,
            var16,
            0.0F,
            0.0F,
            0.0F,
            var14,
            var16,
            0.0F,
            1.0F,
            0.0F,
            var14,
            var17,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            var17,
            0.0F,
            0.0F,
            1.0F,
            var7,
            var8,
            0.0F,
            0.0F,
            1.0F
         );
         var0.popPose();
      }
   }

   private void a(PoseStack var1, SubmitNodeCollector var2, AvatarRenderState var3, ax var4) {
      float var5 = var3.ageInTicks;
      boolean var6 = var3.walkAnimationSpeed > 0.2F;
      float var7 = var3.isFallFlying ? 0.35F : (var6 ? 0.28F : 0.12F);
      boolean var8 = var3.isFallFlying;
      boolean var9 = var4.n.b();
      boolean var10 = var4.h();
      int var11 = var10 ? var4.f() : 7334143;
      int var12 = var10 ? d(var4.f()) : 11893759;
      float var13 = 0.85F + 0.15F * (float)Math.sin(var5 * 0.15F);
      int var14 = var4.o.b() ? 3 : 0;
      a(var2, var1, a(a), (var8x, var9x) -> {
         for (int var10x = var14; var10x >= 0; var10x--) {
            float var11x = var10x * (var9 ? 2.4F : 0.0F);
            float var12x = (var10x == 0 ? 1.0F : 0.35F * (1.0F - var10x / 4.0F)) * var13;
            a(var8x, var9x, var5 - var11x, var7, var8, var9, var11, var12, var12x, 0.04F * var10x, 0);
         }
      });
      a(var2, var1, a(j), (var8x, var9x) -> {
         for (int var10x = var14; var10x >= 0; var10x--) {
            float var11x = var10x * (var9 ? 2.4F : 0.0F);
            float var12x = (var10x == 0 ? 1.0F : 0.35F * (1.0F - var10x / 4.0F)) * var13;
            a(var8x, var9x, var5 - var11x, var7, var8, var9, var11, var12, var12x, 0.04F * var10x, 1);
         }
      });
      a(var2, var1, a(f), (var7x, var8x) -> a(var7x, var8x, var5, var7, var8, var9, var11, var12, var13, 0.0F, 2));
   }

   private static float[] a(int var0, float var1, int var2, float var3) {
      double var4 = Math.toRadians(k[var0]) + var3 * 0.12 * var1;
      float var6 = l[var0] * 1.1F;
      float var7 = var6 * var1;
      float var8 = (float)(Math.cos(var4) * var7) * var2;
      float var9 = (float)(-Math.sin(var4) * var7 + 0.18F * var1 * var1 * var6 * 0.5F);
      float var10 = 0.16F * var1 * var1 * var6;
      return new float[]{var8, var9, var10};
   }

   private static void a(
      PoseStack var0, VertexConsumer var1, float var2, float var3, boolean var4, boolean var5, int var6, int var7, float var8, float var9, int var10
   ) {
      float var11 = var5 ? (float)Math.sin(var2 * var3) : 0.0F;
      float var12 = var4 ? 0.15F : 0.55F + var11 * 0.3F;
      float var13 = (float)Math.sin(var2 * 0.09F);

      for (byte var14 = -1; var14 <= 1; var14 += 2) {
         var0.pushPose();
         var0.translate(0.06 * var14, 0.22, 0.15 + var9);
         var0.mulPose(Axis.YP.rotation(-var14 * var12));
         var0.mulPose(Axis.ZP.rotation(-var14 * (0.12F + var11 * 0.08F)));
         int var15 = k.length;
         if (var10 == 0) {
            for (int var32 = 0; var32 < var15 - 1; var32++) {
               for (int var34 = 0; var34 < 6; var34++) {
                  float var35 = var34 / 6.0F;
                  float var36 = (var34 + 1) / 6.0F;
                  float[] var37 = a(var32, var35, var14, var13);
                  float[] var38 = a(var32 + 1, var35, var14, var13);
                  float[] var39 = a(var32, var36, var14, var13);
                  float[] var40 = a(var32 + 1, var36, var14, var13);
                  int var41 = a(a(var6, var7, (double)var35), var8 * (0.3F - 0.22F * var35));
                  int var42 = a(a(var6, var7, (double)var36), var8 * (0.3F - 0.22F * var36));
                  a(var1, var0, var37, var41, var38, var41, var40, var42, var39, var42);
               }
            }
         } else if (var10 == 1) {
            for (int var31 = 0; var31 < var15; var31++) {
               for (int var33 = 0; var33 < 6; var33++) {
                  float var18 = var33 / 6.0F;
                  float var19 = (var33 + 1) / 6.0F;
                  float[] var20 = a(var31, var18, var14, var13);
                  float[] var21 = a(var31, var19, var14, var13);
                  float var22 = var21[0] - var20[0];
                  float var23 = var21[1] - var20[1];
                  float var24 = (float)Math.sqrt(var22 * var22 + var23 * var23);
                  if (!(var24 < 1.0E-5F)) {
                     float var25 = 0.075F * (1.0F - 0.75F * var18);
                     float var26 = 0.075F * (1.0F - 0.75F * var19);
                     float var27 = -var23 / var24;
                     float var28 = var22 / var24;
                     int var29 = a(a(a(var6, 16777215, 0.45), var7, (double)var18), var8 * 0.95F);
                     int var30 = a(a(a(var6, 16777215, 0.45), var7, (double)var19), var8 * (0.95F - 0.4F * var19));
                     a(var1, var0, var20, var21, var27, var28, var25, var26, var29, var30);
                  }
               }
            }
         } else {
            for (int var16 = 0; var16 < var15; var16++) {
               float[] var17 = a(var16, 1.0F, var14, var13);
               a(var1, var0, var17, 0.13F, a(var7, var8 * 0.9F));
               a(var1, var0, var17, 0.05F, a(16777215, var8 * 0.8F));
            }

            a(var1, var0, new float[]{0.0F, 0.0F, 0.0F}, 0.45F, a(var6, var8 * 0.55F));
         }

         var0.popPose();
      }
   }

   private static int a(int var0, float var1) {
      var1 = Math.max(0.0F, Math.min(1.0F, var1));
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   private static int a(int var0, int var1, double var2) {
      return eu.a(var0, var1, var2);
   }

   private static void a(VertexConsumer var0, PoseStack var1, float[] var2, int var3, float[] var4, int var5, float[] var6, int var7, float[] var8, int var9) {
      Pose var10 = var1.last();
      Matrix4f var11 = var10.pose();
      a(var0, var10, var11, var2[0], var2[1], var2[2], 0.0F, 0.0F, var3, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var4[0], var4[1], var4[2], 1.0F, 0.0F, var5, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var6[0], var6[1], var6[2], 1.0F, 1.0F, var7, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var8[0], var8[1], var8[2], 0.0F, 1.0F, var9, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var8[0], var8[1], var8[2], 0.0F, 1.0F, var9, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var6[0], var6[1], var6[2], 1.0F, 1.0F, var7, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var4[0], var4[1], var4[2], 1.0F, 0.0F, var5, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var10, var11, var2[0], var2[1], var2[2], 0.0F, 0.0F, var3, 15728880, 0.0F, 0.0F, 1.0F);
   }

   private static void a(VertexConsumer var0, PoseStack var1, float[] var2, float[] var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      Pose var10 = var1.last();
      Matrix4f var11 = var10.pose();
      float[][] var12 = new float[][]{
         {var2[0] + var4 * var6, var2[1] + var5 * var6, var2[2], 0.0F, 0.0F},
         {var3[0] + var4 * var7, var3[1] + var5 * var7, var3[2], 1.0F, 0.0F},
         {var3[0] - var4 * var7, var3[1] - var5 * var7, var3[2], 1.0F, 1.0F},
         {var2[0] - var4 * var6, var2[1] - var5 * var6, var2[2], 0.0F, 1.0F}
      };
      int[] var13 = new int[]{var8, var9, var9, var8};

      for (int var14 = 0; var14 < 4; var14++) {
         a(var0, var10, var11, var12[var14][0], var12[var14][1], var12[var14][2], var12[var14][3], var12[var14][4], var13[var14], 15728880, 0.0F, 0.0F, 1.0F);
      }

      for (int var15 = 3; var15 >= 0; var15--) {
         a(var0, var10, var11, var12[var15][0], var12[var15][1], var12[var15][2], var12[var15][3], var12[var15][4], var13[var15], 15728880, 0.0F, 0.0F, 1.0F);
      }
   }

   private static void a(VertexConsumer var0, PoseStack var1, float[] var2, float var3, int var4) {
      float[] var5 = new float[]{var2[0] - var3, var2[1] - var3, var2[2]};
      float[] var6 = new float[]{var2[0] + var3, var2[1] - var3, var2[2]};
      float[] var7 = new float[]{var2[0] + var3, var2[1] + var3, var2[2]};
      float[] var8 = new float[]{var2[0] - var3, var2[1] + var3, var2[2]};
      Pose var9 = var1.last();
      Matrix4f var10 = var9.pose();
      a(var0, var9, var10, var5[0], var5[1], var5[2], 0.0F, 0.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var6[0], var6[1], var6[2], 1.0F, 0.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var7[0], var7[1], var7[2], 1.0F, 1.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var8[0], var8[1], var8[2], 0.0F, 1.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var8[0], var8[1], var8[2], 0.0F, 1.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var7[0], var7[1], var7[2], 1.0F, 1.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var6[0], var6[1], var6[2], 1.0F, 0.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
      a(var0, var9, var10, var5[0], var5[1], var5[2], 0.0F, 0.0F, var4, 15728880, 0.0F, 0.0F, 1.0F);
   }

   private static float a(String var0, float var1) {
      float var2 = Math.abs(var1);

      return switch (var0) {
         case "Długa" -> 22.5F - a(var2, 2.6F);
         case "Postrzępiona" -> 24.6F
            - 3.2F * (float)Math.abs(Math.sin(var1 * 6.6 + 0.7))
            - 1.3F * (float)Math.abs(Math.sin(var1 * 10.7 + 2.0))
            - a(var2, 1.0F);
         case "Szpic" -> 17.5F + 7.0F * (1.0F - (float)Math.pow(var2, 1.5)) - a(var2, 2.0F);
         case "Wcięcie" -> 24.0F - 7.0F * (float)Math.exp(-var1 * var1 / 0.16) - a(var2, 2.0F);
         case "Frędzle" -> 18.6F + 2.4F * (float)Math.sqrt(Math.abs(Math.sin((var1 + 1.0F) * Math.PI * 2.5)));
         default -> 16.6F - a(var2, 2.4F);
      };
   }

   private static float a(float var0, float var1) {
      float var2 = (var0 - 1.0F) * 5.0F + var1;
      return var2 <= 0.0F ? 0.0F : var1 - (float)Math.sqrt(Math.max(0.0F, var1 * var1 - var2 * var2));
   }

   private static ec.a a(String var0, float var1, float var2, boolean var3) {
      byte var4 = 61;
      byte var5 = 23;
      float[][] var6 = new float[var4][var5];
      float[][] var7 = new float[var4][var5];
      float[][] var8 = new float[var4][var5];
      float[][] var9 = new float[var4][var5];
      float[][] var10 = new float[var4][var5];
      float[][] var11 = new float[var4][var5];
      float[][] var12 = new float[var4][var5];
      float var13 = 0.05F + Math.min(1.0F, var2) * 0.13F;

      for (int var14 = 0; var14 < var4; var14++) {
         float var15 = 1.0F - 2.0F * var14 / 60.0F;
         float var16 = a(var0, var15);
         float var17 = (float)Math.cos(var15 * Math.PI * 3.0);

         for (int var18 = 0; var18 < var5; var18++) {
            float var19 = var18 == 22 ? var16 : (var16 - 0.42F) * var18 / 21.0F;
            float var20 = var19 / 16.0F;
            float var21 = Math.min(1.0F, var20 * 1.3F);
            var21 = var21 * var21 * (3.0F - 2.0F * var21);
            float var22 = var3
               ? ((float)Math.sin(var1 * 0.1F - var20 * 3.2F + var15 * 0.9F) * 0.022F + (float)Math.sin(var1 * 0.067F - var20 * 1.7F + var15 * 2.1F) * 0.012F)
                  * var20
               : 0.0F;
            var6[var14][var18] = var15 * (5.0F + 0.6F * var20) * 0.0625F;
            var7[var14][var18] = var19 * 0.0625F;
            var8[var14][var18] = 0.02F + (1.0F - var15 * var15) * 0.02F + var20 * var20 * var13 + (1.0F + var17) * 0.017F * var21 + var22;
            var12[var14][var18] = 1.0F - (0.5F - 0.5F * var17) * 0.2F * var21;
         }
      }

      for (int var30 = 0; var30 < var4; var30++) {
         int var31 = Math.max(0, var30 - 1);
         int var32 = Math.min(60, var30 + 1);

         for (int var33 = 0; var33 < var5; var33++) {
            int var34 = Math.max(0, var33 - 1);
            int var35 = Math.min(22, var33 + 1);
            float var36 = var6[var32][var33] - var6[var31][var33];
            float var38 = var7[var32][var33] - var7[var31][var33];
            float var39 = var8[var32][var33] - var8[var31][var33];
            float var23 = var6[var30][var35] - var6[var30][var34];
            float var24 = var7[var30][var35] - var7[var30][var34];
            float var25 = var8[var30][var35] - var8[var30][var34];
            float var26 = var24 * var39 - var25 * var38;
            float var27 = var25 * var36 - var23 * var39;
            float var28 = var23 * var38 - var24 * var36;
            float var29 = Math.max(1.0E-6F, (float)Math.sqrt(var26 * var26 + var27 * var27 + var28 * var28));
            var9[var30][var33] = var26 / var29;
            var10[var30][var33] = var27 / var29;
            var11[var30][var33] = var28 / var29;
         }
      }

      return new ec.a(var6, var7, var8, var9, var10, var11, var12);
   }

   private void a(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, ax var5, Identifier var6) {
      var1.translate(0.0F, 0.0F, !var4.chestEquipment.isEmpty() ? 0.195F : 0.13F);
      float var7 = 6.0F + var4.capeLean / 2.0F + var4.capeFlap;
      var1.mulPose(Axis.XP.rotationDegrees(var7));
      var1.mulPose(Axis.ZP.rotationDegrees(var4.capeLean2 / 2.0F));
      boolean var8 = var5.k.b();
      int var9 = var8 ? (int)(var4.ageInTicks / 2.5F) % 16 : 0;
      ec.a var10 = a(var5.j.d(), var4.ageInTicks, var4.walkAnimationSpeed, var8);
      var2.submitCustomGeometry(var1, RenderTypes.entityCutout(var6), (var3x, var4x) -> a(var4x, var3x, var10, var9, var3));
   }

   private static void a(VertexConsumer var0, Pose var1, ec.a var2, int var3, int var4) {
      for (int var5 = 0; var5 < 60; var5++) {
         for (int var6 = 0; var6 < 22; var6++) {
            for (int var7 = 0; var7 < 2; var7++) {
               boolean var8 = var7 == 1;
               boolean var9 = var6 == 21;
               a(var0, var1, var2, var5, var6, var8, var9, 1.0F, var3, var4);
               a(var0, var1, var2, var5 + 1, var6, var8, var9, 1.0F, var3, var4);
               a(var0, var1, var2, var5 + 1, var6 + 1, var8, var9, 1.0F, var3, var4);
               a(var0, var1, var2, var5, var6 + 1, var8, var9, 1.0F, var3, var4);
            }
         }

         a(var0, var1, var2, var5, 22, var5 + 1, 22, var3, var4);
         a(var0, var1, var2, var5, 0, var5 + 1, 0, var3, var4);
      }

      for (int var10 = 0; var10 < 22; var10++) {
         a(var0, var1, var2, 0, var10, 0, var10 + 1, var3, var4);
         a(var0, var1, var2, 60, var10, 60, var10 + 1, var3, var4);
      }
   }

   private static void a(VertexConsumer var0, Pose var1, ec.a var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      a(var0, var1, var2, var3, var4, false, true, 0.8F, var7, var8);
      a(var0, var1, var2, var5, var6, false, true, 0.8F, var7, var8);
      a(var0, var1, var2, var5, var6, true, true, 0.8F, var7, var8);
      a(var0, var1, var2, var3, var4, true, true, 0.8F, var7, var8);
   }

   private static void a(VertexConsumer var0, Pose var1, ec.a var2, int var3, int var4, boolean var5, boolean var6, float var7, int var8, int var9) {
      float var10 = var2.d[var3][var4];
      float var11 = var2.e[var3][var4];
      float var12 = var2.f[var3][var4];
      float var13 = var5 ? 0.014F : 0.0F;
      float var14 = var5 ? -1.0F : 1.0F;
      float var15 = var6 ? 2.5F : Math.max(0.5F, Math.min(159.5F, var3 * 160.0F / 60.0F));
      float var16 = (var8 + var15 / 160.0F) / 16.0F;
      float var17 = Math.min(0.998F, var2.b[var3][var4] / 0.0625F / 25.0F);
      int var18 = (int)(255.0F * var2.g[var3][var4] * var7 * (var5 ? 0.6F : 1.0F));
      a(
         var0,
         var1,
         var1.pose(),
         var2.a[var3][var4] - var10 * var13,
         var2.b[var3][var4] - var11 * var13,
         var2.c[var3][var4] - var12 * var13,
         var16,
         var17,
         0xFF000000 | var18 << 16 | var18 << 8 | var18,
         var9,
         var10 * var14,
         var11 * var14,
         var12 * var14
      );
   }

   private void b(PoseStack var1, SubmitNodeCollector var2, AvatarRenderState var3, ax var4) {
      float var5 = (float)Math.sin(var3.ageInTicks * 0.1) * 0.03F;
      float var6 = -0.72F + var5;
      float var7 = 0.27F;
      float var8 = 0.028F;
      boolean var9 = var4.h();
      byte var10 = 32;
      int var11 = 15728880;
      float var12 = var7 * 1.45F;
      int var13 = -1728053248 | a(var4, var9, 0.0);
      a(
         var2,
         var1,
         RenderTypes.entityTranslucentEmissive(b),
         (var4x, var5x) -> a(
            var5x,
            var4x,
            -var12,
            var6,
            -var12,
            0.0F,
            0.0F,
            var12,
            var6,
            -var12,
            1.0F,
            0.0F,
            var12,
            var6,
            var12,
            1.0F,
            1.0F,
            -var12,
            var6,
            var12,
            0.0F,
            1.0F,
            var13,
            var11,
            0.0F,
            -1.0F,
            0.0F
         )
      );
      a(var2, var1, RenderTypes.entityTranslucentEmissive(a), (var7x, var8x) -> a(var7x, var8x, var4, var9, var6, var7, var8, var10, var11));
   }

   private static void a(PoseStack var0, VertexConsumer var1, ax var2, boolean var3, float var4, float var5, float var6, int var7, int var8) {
      for (int var9 = 0; var9 < var7; var9++) {
         double var10 = var9 * Math.PI * 2.0 / var7;
         double var12 = (var9 + 1) * Math.PI * 2.0 / var7;
         float var14 = (float)Math.cos(var10) * var5;
         float var15 = (float)Math.sin(var10) * var5;
         float var16 = (float)Math.cos(var12) * var5;
         float var17 = (float)Math.sin(var12) * var5;
         int var18 = a(var2, var3, (double)var9 / var7);
         int var19 = 1879048192 | var18;
         int var20 = var18 & 16777215;
         a(var1, var0, var14, var4, var15, var16, var4, var17, var16, var4 - 0.07F, var17, var14, var4 - 0.07F, var15, var19, var20, var8);
         a(var1, var0, var14, var4, var15, var16, var4, var17, var16, var4 + 0.16F, var17, var14, var4 + 0.16F, var15, var19, var20, var8);
      }

      byte var27 = 8;

      for (int var28 = 0; var28 < var7; var28++) {
         double var11 = var28 * Math.PI * 2.0 / var7;
         double var13 = (var28 + 1) * Math.PI * 2.0 / var7;
         int var29 = 0xFF000000 | a(a(var2, var3, (double)var28 / var7));

         for (int var30 = 0; var30 < var27; var30++) {
            double var31 = var30 * Math.PI * 2.0 / var27;
            double var32 = (var30 + 1) * Math.PI * 2.0 / var27;
            float[] var21 = a(var11, var31, var5, var6, var4);
            float[] var22 = a(var13, var31, var5, var6, var4);
            float[] var23 = a(var13, var32, var5, var6, var4);
            float[] var24 = a(var11, var32, var5, var6, var4);
            float var25 = 0.78F + 0.22F * (float)(-Math.sin((var31 + var32) / 2.0));
            int var26 = b(var29, var25);
            a(
               var1,
               var0,
               var21[0],
               var21[1],
               var21[2],
               0.0F,
               0.0F,
               var22[0],
               var22[1],
               var22[2],
               1.0F,
               0.0F,
               var23[0],
               var23[1],
               var23[2],
               1.0F,
               1.0F,
               var24[0],
               var24[1],
               var24[2],
               0.0F,
               1.0F,
               var26,
               var8,
               0.0F,
               -1.0F,
               0.0F
            );
         }
      }
   }

   private static float[] a(double var0, double var2, float var4, float var5, float var6) {
      float var7 = var4 + var5 * (float)Math.cos(var2);
      return new float[]{(float)Math.cos(var0) * var7, var6 + var5 * (float)Math.sin(var2), (float)Math.sin(var0) * var7};
   }

   private static int a(ax var0, boolean var1, double var2) {
      if (var0.m.b()) {
         return eu.a(var2);
      } else {
         return var1 ? var0.l.d() & 16777215 : 16767334;
      }
   }

   private static int a(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      var1 += (255 - var1) * 35 / 100;
      var2 += (255 - var2) * 35 / 100;
      var3 += (255 - var3) * 35 / 100;
      return var1 << 16 | var2 << 8 | var3;
   }

   private static void a(
      VertexConsumer var0,
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      int var15,
      int var16
   ) {
      Pose var17 = var1.last();
      Matrix4f var18 = var17.pose();
      a(var0, var17, var18, var2, var3, var4, 0.0F, 0.0F, var14, var16, 0.0F, -1.0F, 0.0F);
      a(var0, var17, var18, var5, var6, var7, 1.0F, 0.0F, var14, var16, 0.0F, -1.0F, 0.0F);
      a(var0, var17, var18, var8, var9, var10, 1.0F, 1.0F, var15, var16, 0.0F, -1.0F, 0.0F);
      a(var0, var17, var18, var11, var12, var13, 0.0F, 1.0F, var15, var16, 0.0F, -1.0F, 0.0F);
   }

   private void a(PoseStack var1, SubmitNodeCollector var2, int var3, ax var4) {
      a(var2, var1, RenderTypes.entityCutout(a), (var2x, var3x) -> a(var3x, var2x, var3, var4.g(), 0xFF000000 | var4.e.d()));
   }

   private void a(PoseStack var1, SubmitNodeCollector var2, int var3) {
      a(var2, var1, RenderTypes.entityCutout(a), (var1x, var2x) -> {
         b(var2x, var1x, -0.42F, -0.535F, -0.42F, 0.42F, -0.5F, 0.42F, -15198180, var3);
         b(var2x, var1x, -0.25F, -0.62F, -0.25F, 0.25F, -0.535F, 0.25F, -5235158, var3);
         b(var2x, var1x, -0.24F, -1.02F, -0.24F, 0.24F, -0.62F, 0.24F, -15198180, var3);
      });
   }

   private void b(PoseStack var1, SubmitNodeCollector var2, int var3) {
      a(var2, var1, RenderTypes.entityCutout(a), (var1x, var2x) -> {
         a(var2x, var1x, -0.5F, 0.52F, -12835728, var3);
         a(var2x, var1x, -0.51F, 0.33F, 0.0F, -1.3F, 0.12F, -11851126, var3);
         b(var2x, var1x, -0.33F, -0.6F, -0.33F, 0.33F, -0.52F, 0.33F, -2052048, var3);
      });
   }

   private void b(PoseStack var1, SubmitNodeCollector var2, int var3, ax var4) {
      a(var2, var1, RenderTypes.entityCutout(a), (var2x, var3x) -> b(var3x, var2x, var3, 0xFF000000 | var4.f.d(), -723724));
   }

   private void c(PoseStack var1, SubmitNodeCollector var2, int var3, ax var4) {
      int var5 = a(var4);
      a(var2, var1, RenderTypes.entityCutout(a), (var2x, var3x) -> a(var3x, var2x, var5, var3));
   }

   private void d(PoseStack var1, SubmitNodeCollector var2, int var3, ax var4) {
      int var5 = b(var4);
      a(var2, var1, RenderTypes.entityCutout(a), (var2x, var3x) -> b(var3x, var2x, var5, var3));
   }

   private void c(PoseStack var1, SubmitNodeCollector var2, int var3) {
      a(var2, var1, RenderTypes.entityCutout(a), (var1x, var2x) -> c(var2x, var1x, var3));
   }

   private void c(PoseStack var1, SubmitNodeCollector var2, AvatarRenderState var3, ax var4) {
      int var5 = var4.h() ? var4.f() : 9427199;
      float var6 = var3.ageInTicks;
      a(var2, var1, RenderTypes.entityTranslucentEmissive(a), (var2x, var3x) -> a(var3x, var2x, var6, var5));
      a(var2, var1, RenderTypes.entityTranslucentEmissive(f), (var2x, var3x) -> b(var3x, var2x, var6, var5));
      a(var2, var1, a(f), (var2x, var3x) -> c(var3x, var2x, var6, var5));
   }

   private static void a(VertexConsumer var0, PoseStack var1, int var2) {
      a(var0, var1, -0.52F, 0.25F, 0.03F, -0.88F, 0.15F, -1, var2, 16);
   }

   private static void b(VertexConsumer var0, PoseStack var1, int var2) {
      b(var0, var1, -0.265F, -0.555F, -0.265F, 0.265F, -0.475F, 0.265F, -1, var2);
      b(var0, var1, -0.015F, -0.92F, 0.105F, 0.075F, -0.83F, 0.195F, -1, var2);
   }

   private static void a(VertexConsumer var0, PoseStack var1, int var2, int var3, int var4) {
      int var5 = b(var3, 0.72F);
      int var6 = b(var3);
      float var7 = 0.27F;
      float var8 = 0.035F;
      float var9 = -0.47F;
      float var10 = -0.59F;
      a(var0, var1, -var7, var10, -var7, var7, var9, -var7 + var8, var3, var2, true);
      a(var0, var1, -var7, var10, var7 - var8, var7, var9, var7, var3, var2, true);
      a(var0, var1, -var7, var10, -var7 + var8, -var7 + var8, var9, var7 - var8, var3, var2, true);
      a(var0, var1, var7 - var8, var10, -var7 + var8, var7, var9, var7 - var8, var3, var2, true);
      a(var0, var1, -var7 - 0.006F, var9 - 0.03F, -var7 - 0.006F, var7 + 0.006F, var9 + 0.004F, var7 + 0.006F, var5, var2, true);
      float[] var11 = new float[]{-var7 + var8 / 2.0F, 0.0F, var7 - var8 / 2.0F};

      for (int var12 = 0; var12 < 4; var12++) {
         for (int var13 = 0; var13 < 3; var13++) {
            if (var13 != 0) {
               float var14 = var11[var13];
               float var15 = var13 == 1 ? 0.17F : 0.12F;
               float var16 = var13 == 1 ? 0.045F : 0.035F;
               float[] var17 = a(var12, var14, var7 - var8 / 2.0F);
               a(var0, var1, var17[0] - var16, var10 - var15, var17[1] - var16, var17[0] + var16, var10, var17[1] + var16, var3, var2, true);
               a(
                  var0,
                  var1,
                  var17[0] - var16 * 0.55F,
                  var10 - var15 - 0.045F,
                  var17[1] - var16 * 0.55F,
                  var17[0] + var16 * 0.55F,
                  var10 - var15,
                  var17[1] + var16 * 0.55F,
                  var6,
                  var2,
                  true
               );
            }
         }
      }

      float var18 = 0.04F;
      a(var0, var1, -var18, -0.56F, -var7 - 0.02F, var18, -0.49F, -var7 + 0.01F, var4, 15728880);
      a(var0, var1, -var18, -0.56F, var7 - 0.01F, var18, -0.49F, var7 + 0.02F, var4, 15728880);
      a(var0, var1, -var7 - 0.02F, -0.56F, -var18, -var7 + 0.01F, -0.49F, var18, var4, 15728880);
      a(var0, var1, var7 - 0.01F, -0.56F, -var18, var7 + 0.02F, -0.49F, var18, var4, 15728880);
   }

   private static float[] a(int var0, float var1, float var2) {
      return switch (var0) {
         case 0 -> new float[]{var1, -var2};
         case 1 -> new float[]{var2, var1};
         case 2 -> new float[]{-var1, var2};
         default -> new float[]{-var2, -var1};
      };
   }

   private static int b(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return var0 & 0xFF000000 | var1 + (255 - var1) / 2 << 16 | var2 + (255 - var2) / 2 << 8 | var3 + (255 - var3) / 2;
   }

   private static void b(VertexConsumer var0, PoseStack var1, int var2, int var3, int var4) {
      int var5 = b(var3, 0.8F);
      int var6 = c(var3);
      int var7 = b(var4, 0.9F);
      float var8 = 0.0625F;
      a(var0, var1, -0.28F, -0.56F, -0.28F, 0.28F, -0.44F, 0.28F, var4, var2, true);
      a(var0, var1, -0.285F, -0.5F, -0.285F, 0.285F, -0.47F, 0.285F, var7, var2, true);
      a(var0, var1, -0.26F, -0.69F, -0.25F, 0.26F, -0.56F, 0.27F, var3, var2, true);
      a(var0, var1, -0.22F, -0.8F, -0.17F, 0.21F, -0.69F, 0.26F, var3, var2, true);
      a(var0, var1, -0.2F, -0.72F, -0.255F, -0.1F, -0.62F, -0.25F + var8 * 0.2F, var6, var2, true);
      a(var0, var1, -0.16F, -0.89F, -0.08F, 0.14F, -0.8F, 0.24F, var5, var2, true);
      a(var0, var1, -0.06F, -0.96F, 0.0F, 0.16F, -0.89F, 0.22F, var3, var2, true);
      a(var0, var1, 0.12F, -0.99F, 0.04F, 0.3F, -0.9F, 0.2F, var3, var2, true);
      a(var0, var1, 0.26F, -0.93F, 0.06F, 0.37F, -0.8F, 0.18F, var5, var2, true);
      a(var0, var1, 0.27F, -0.82F, 0.03F, 0.45F, -0.64F, 0.21F, var4, var2, true);
      a(var0, var1, 0.3F, -0.8F, 0.01F, 0.42F, -0.66F, 0.23F, var7, var2, true);
   }

   private static int c(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return var0 & 0xFF000000 | Math.min(255, var1 + 40) << 16 | Math.min(255, var2 + 30) << 8 | Math.min(255, var3 + 30);
   }

   private static void a(VertexConsumer var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         1.0F,
         var2,
         var3,
         var7,
         0.0F,
         1.0F,
         var8,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var6,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         0.0F,
         b(var8, 0.75F),
         var9,
         0.0F,
         1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         1.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var8,
         var9,
         0.0F,
         0.0F,
         -1.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var7,
         0.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var8,
         var9,
         0.0F,
         0.0F,
         1.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var3,
         var7,
         1.0F,
         0.0F,
         var2,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var8,
         var9,
         -1.0F,
         0.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var5,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var8,
         var9,
         1.0F,
         0.0F,
         0.0F
      );
   }

   private static void a(
      VertexConsumer var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, boolean var10
   ) {
      int var11 = b(var8, 0.9F);
      int var12 = b(var8, 0.8F);
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         1.0F,
         var2,
         var3,
         var7,
         0.0F,
         1.0F,
         var8,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var6,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         0.0F,
         var12,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         1.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var11,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var7,
         0.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var11,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var3,
         var7,
         1.0F,
         0.0F,
         var2,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var11,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var5,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var11,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
   }

   private static int a(ax var0) {
      return var0.h() ? 0xFF000000 | var0.f() : -13882832;
   }

   private static int b(ax var0) {
      return var0.h() ? 0xFF000000 | var0.f() : -8777704;
   }

   private static void a(VertexConsumer var0, PoseStack var1, int var2, int var3) {
      for (byte var4 = -1; var4 <= 1; var4 += 2) {
         var1.pushPose();
         var1.translate(0.16F * var4, -0.5F, 0.02F);
         a(var0, var1, 0.02F, 0.12F, 0.03F * var4, -0.25F, 0.0F, var2, var3, 4);
         var1.translate(0.0F, 0.0F, -0.06F);
         a(var0, var1, 0.0F, 0.065F, 0.02F * var4, -0.17F, -0.01F, -25406, var3, 4);
         var1.popPose();
      }
   }

   private static void b(VertexConsumer var0, PoseStack var1, int var2, int var3) {
      for (byte var4 = -1; var4 <= 1; var4 += 2) {
         var1.pushPose();
         var1.translate(0.18F * var4, -0.46F, -0.06F);
         a(var0, var1, 0.02F, 0.08F, 0.1F * var4, -0.2F, 0.02F, var2, var3, 10);
         var1.translate(0.1F * var4, -0.2F, 0.02F);
         a(var0, var1, 0.03F, 0.045F, 0.03F * var4, -0.18F, 0.06F, b(var2, 0.75F), var3, 10);
         var1.popPose();
      }
   }

   private static void c(VertexConsumer var0, PoseStack var1, int var2) {
      int var3 = -7579086;
      int var4 = -9550812;
      int var5 = -13755120;
      a(var0, var1, -0.535F, 0.56F, var3, var2);
      b(var0, var1, -0.26F, -0.83F, -0.26F, 0.26F, -0.535F, 0.26F, var4, var2);
      b(var0, var1, -0.267F, -0.61F, -0.267F, 0.267F, -0.535F, 0.267F, var5, var2);
   }

   private static float[] a(float var0, int var1) {
      double var2 = var0 * 0.09 + var1 * Math.PI * 2.0 / 3.0;
      float var4 = 0.55F + 0.18F * (float)Math.sin(var0 * 0.06 + var1 * 2.1);
      return new float[]{(float)Math.cos(var2) * 0.62F, var4, (float)Math.sin(var2) * 0.62F};
   }

   private static void a(VertexConsumer var0, PoseStack var1, float var2, int var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         float[] var5 = a(var2, var4);
         var1.pushPose();
         var1.translate(var5[0], var5[1], var5[2]);
         var1.mulPose(Axis.YP.rotation(var2 * 0.15F + var4));
         var1.mulPose(Axis.XP.rotation(var2 * 0.11F + var4));
         float var6 = 0.045F;
         b(var0, var1, -var6, -var6, -var6, var6, var6, var6, 0xFF000000 | d(var3), 15728880);
         var1.popPose();
      }
   }

   private static void b(VertexConsumer var0, PoseStack var1, float var2, int var3) {
      int var4 = -1610612736 | var3;
      float var5 = 0.16F;

      for (int var6 = 0; var6 < 3; var6++) {
         float[] var7 = a(var2, var6);
         float var8 = var7[0];
         float var9 = var7[1];
         float var10 = var7[2];
         a(
            var0,
            var1,
            var8 - var5,
            var9 - var5,
            var10,
            0.0F,
            0.0F,
            var8 + var5,
            var9 - var5,
            var10,
            1.0F,
            0.0F,
            var8 + var5,
            var9 + var5,
            var10,
            1.0F,
            1.0F,
            var8 - var5,
            var9 + var5,
            var10,
            0.0F,
            1.0F,
            var4,
            15728880,
            0.0F,
            0.0F,
            1.0F
         );
         a(
            var0,
            var1,
            var8,
            var9 - var5,
            var10 - var5,
            0.0F,
            0.0F,
            var8,
            var9 - var5,
            var10 + var5,
            1.0F,
            0.0F,
            var8,
            var9 + var5,
            var10 + var5,
            1.0F,
            1.0F,
            var8,
            var9 + var5,
            var10 - var5,
            0.0F,
            1.0F,
            var4,
            15728880,
            1.0F,
            0.0F,
            0.0F
         );
         a(
            var0,
            var1,
            var8 - var5,
            var9,
            var10 - var5,
            0.0F,
            0.0F,
            var8 + var5,
            var9,
            var10 - var5,
            1.0F,
            0.0F,
            var8 + var5,
            var9,
            var10 + var5,
            1.0F,
            1.0F,
            var8 - var5,
            var9,
            var10 + var5,
            0.0F,
            1.0F,
            var4,
            15728880,
            0.0F,
            1.0F,
            0.0F
         );
      }
   }

   private static void c(VertexConsumer var0, PoseStack var1, float var2, int var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         for (int var5 = 1; var5 <= 7; var5++) {
            float[] var6 = a(var2 - var5 * 0.9F, var4);
            float var7 = 1.0F - var5 / 8.0F;
            float var8 = 0.11F * var7;
            int var9 = a(var3, 0.55F * var7 * var7);
            float var10 = var6[0];
            float var11 = var6[1];
            float var12 = var6[2];
            a(
               var0,
               var1,
               new float[]{var10 - var8, var11 - var8, var12},
               var9,
               new float[]{var10 + var8, var11 - var8, var12},
               var9,
               new float[]{var10 + var8, var11 + var8, var12},
               var9,
               new float[]{var10 - var8, var11 + var8, var12},
               var9
            );
            a(
               var0,
               var1,
               new float[]{var10, var11 - var8, var12 - var8},
               var9,
               new float[]{var10, var11 - var8, var12 + var8},
               var9,
               new float[]{var10, var11 + var8, var12 + var8},
               var9,
               new float[]{var10, var11 + var8, var12 - var8},
               var9
            );
            a(
               var0,
               var1,
               new float[]{var10 - var8, var11, var12 - var8},
               var9,
               new float[]{var10 + var8, var11, var12 - var8},
               var9,
               new float[]{var10 + var8, var11, var12 + var8},
               var9,
               new float[]{var10 - var8, var11, var12 + var8},
               var9
            );
         }
      }
   }

   private static int d(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      return var1 + (255 - var1) / 2 << 16 | var2 + (255 - var2) / 2 << 8 | var3 + (255 - var3) / 2;
   }

   private static RenderType a(Identifier var0) {
      return eu.a(var0);
   }

   private static void a(SubmitNodeCollector var0, PoseStack var1, RenderType var2, BiConsumer<PoseStack, VertexConsumer> var3) {
      var0.submitCustomGeometry(var1, var2, (var1x, var2x) -> {
         PoseStack var3x = new PoseStack();
         var3x.last().pose().set(var1x.pose());
         var3x.last().normal().set(var1x.normal());
         var3.accept(var3x, var2x);
      });
   }

   private static void a(
      VertexConsumer var0,
      PoseStack var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19,
      float var20,
      float var21,
      int var22,
      int var23,
      float var24,
      float var25,
      float var26
   ) {
      Pose var27 = var1.last();
      Matrix4f var28 = var27.pose();
      a(var0, var27, var28, var2, var3, var4, var5, var6, var22, var23, var24, var25, var26);
      a(var0, var27, var28, var7, var8, var9, var10, var11, var22, var23, var24, var25, var26);
      a(var0, var27, var28, var12, var13, var14, var15, var16, var22, var23, var24, var25, var26);
      a(var0, var27, var28, var17, var18, var19, var20, var21, var22, var23, var24, var25, var26);
   }

   private static void a(
      VertexConsumer var0,
      Pose var1,
      Matrix4f var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12
   ) {
      var0.addVertex(var2, var3, var4, var5)
         .setColor(var8)
         .setUv(var6, var7)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(var9)
         .setNormal(var1, var10, var11, var12);
   }

   private static void b(VertexConsumer var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9) {
      int var10 = b(var8, 0.85F);
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         1.0F,
         var2,
         var3,
         var7,
         0.0F,
         1.0F,
         var8,
         var9,
         0.0F,
         -1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var6,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         0.0F,
         b(var8, 0.6F),
         var9,
         0.0F,
         1.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var4,
         1.0F,
         1.0F,
         var5,
         var3,
         var4,
         1.0F,
         0.0F,
         var10,
         var9,
         0.0F,
         0.0F,
         -1.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var7,
         0.0F,
         0.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var7,
         0.0F,
         1.0F,
         var10,
         var9,
         0.0F,
         0.0F,
         1.0F
      );
      a(
         var0,
         var1,
         var2,
         var3,
         var4,
         0.0F,
         0.0F,
         var2,
         var3,
         var7,
         1.0F,
         0.0F,
         var2,
         var6,
         var7,
         1.0F,
         1.0F,
         var2,
         var6,
         var4,
         0.0F,
         1.0F,
         var10,
         var9,
         -1.0F,
         0.0F,
         0.0F
      );
      a(
         var0,
         var1,
         var5,
         var3,
         var4,
         0.0F,
         0.0F,
         var5,
         var6,
         var4,
         0.0F,
         1.0F,
         var5,
         var6,
         var7,
         1.0F,
         1.0F,
         var5,
         var3,
         var7,
         1.0F,
         0.0F,
         var10,
         var9,
         1.0F,
         0.0F,
         0.0F
      );
   }

   private static void a(VertexConsumer var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, 12);
   }

   private static void a(VertexConsumer var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      for (int var10 = 0; var10 < var9; var10++) {
         double var11 = var10 * Math.PI * 2.0 / var9;
         double var13 = (var10 + 1) * Math.PI * 2.0 / var9;
         float var15 = (float)Math.cos(var11) * var3;
         float var16 = (float)Math.sin(var11) * var3;
         float var17 = (float)Math.cos(var13) * var3;
         float var18 = (float)Math.sin(var13) * var3;
         float var19 = (float)((var11 + var13) / 2.0);
         int var20 = b(var7, 0.75F + 0.25F * (float)Math.max(0.0, -Math.sin(var19)));
         a(
            var0,
            var1,
            var15,
            var2,
            var16,
            0.0F,
            1.0F,
            var17,
            var2,
            var18,
            1.0F,
            1.0F,
            var4,
            var5,
            var6,
            1.0F,
            0.0F,
            var4,
            var5,
            var6,
            0.0F,
            0.0F,
            var20,
            var8,
            (float)Math.cos(var19),
            -0.4F,
            (float)Math.sin(var19)
         );
      }
   }

   private static void a(VertexConsumer var0, PoseStack var1, float var2, float var3, int var4, int var5) {
      byte var6 = 16;

      for (int var7 = 0; var7 < var6; var7++) {
         double var8 = var7 * Math.PI * 2.0 / var6;
         double var10 = (var7 + 1) * Math.PI * 2.0 / var6;
         float var12 = (float)Math.cos(var8) * var3;
         float var13 = (float)Math.sin(var8) * var3;
         float var14 = (float)Math.cos(var10) * var3;
         float var15 = (float)Math.sin(var10) * var3;
         a(
            var0,
            var1,
            0.0F,
            var2,
            0.0F,
            0.5F,
            0.5F,
            var12,
            var2,
            var13,
            0.0F,
            0.0F,
            var14,
            var2,
            var15,
            1.0F,
            0.0F,
            var14,
            var2,
            var15,
            1.0F,
            0.0F,
            var4,
            var5,
            0.0F,
            -1.0F,
            0.0F
         );
      }
   }

   private static int b(int var0, float var1) {
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   record a(float[][] a, float[][] b, float[][] c, float[][] d, float[][] e, float[][] f, float[][] g) {
   }

   record b(Identifier a, Identifier b, float c, float d, int e) {
   }
}
