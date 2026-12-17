package nx;

import com.mojang.blaze3d.PrimitiveTopology;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.ColorTargetState;
import com.mojang.blaze3d.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.Function;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class eu {
   public static final Identifier a = a("soft");
   public static final Identifier b = a("haze");
   public static final Identifier c = a("dot");
   public static final Identifier d = a("flare");
   public static final Identifier e = a("crit");
   public static final Identifier f = a("ring");
   public static final Identifier g = a("shock");
   public static final Identifier h = a("beam");
   public static final Identifier i = a("spark");
   public static final Identifier j = a("flame");
   public static final Identifier k = a("shard");
   public static final Identifier l = a("wisp");
   public static final Identifier m = a("rune");
   public static final Identifier n = a("smoke");
   public static final Identifier o = a("feather");
   public static final Identifier p = a("heart");
   public static final Identifier q = a("heart_w");
   public static final Identifier r = a("splat");
   public static final Identifier s = a("snowflake_1");
   public static final Identifier t = Identifier.fromNamespaceAndPath("nexoesp", "textures/cosmetics/white.png");
   public static final int u = 15728880;
   private static final Identifier[] y = new Identifier[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r};
   private static final Identifier[] z = new Identifier[]{t, a, b, c, d, e, f, g, h, i, j, k, l, m, s};
   private static final Identifier[] A = new Identifier[]{t, n, o, p, q, r, c, a, s, k, e};
   private static final RenderPipeline B = RenderPipelines.register(
      RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
         .withLocation(Identifier.fromNamespaceAndPath("nexoesp", "pipeline/glow"))
         .withVertexShader("core/entity")
         .withFragmentShader("core/entity")
         .withShaderDefine("EMISSIVE")
         .withShaderDefine("NO_OVERLAY")
         .withShaderDefine("NO_CARDINAL_LIGHTING")
         .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
         .withColorTargetState(new ColorTargetState(BlendFunction.ADDITIVE))
         .withVertexBinding(0, DefaultVertexFormat.ENTITY)
         .withPrimitiveTopology(PrimitiveTopology.QUADS)
         .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
         .build()
   );
   private static final Function<Identifier, RenderType> C = Util.memoize(
      var0 -> RenderType.create("nexoesp_glow", RenderSetup.builder(B).withTexture("Sampler0", var0).createRenderSetup())
   );
   private static final Function<Identifier, RenderType> D = Util.memoize(
      var0 -> RenderType.create(
         "nexo_particle",
         RenderSetup.builder(RenderPipelines.TRANSLUCENT_PARTICLE).withTexture("Sampler0", var0).useLightmap().sortOnUpload().createRenderSetup()
      )
   );
   private static LinkedHashMap<RenderType, eu.a> E;
   public final Camera v;
   public final Vec3 w;
   public final float x;
   private final Matrix4f F;
   private final Vector3f G;
   private final Vector3f H;

   private static Identifier a(String var0) {
      return Identifier.fromNamespaceAndPath("nexoesp", "textures/fx/" + var0 + ".png");
   }

   public static RenderType a(Identifier var0) {
      return C.apply(var0);
   }

   private static RenderType c(Identifier var0) {
      return RenderTypes.breezeEyes(var0);
   }

   private static RenderType d(Identifier var0) {
      return D.apply(var0);
   }

   public static RenderType b(Identifier var0) {
      return d(var0);
   }

   private static RenderType d() {
      return RenderTypes.entitySolid(t);
   }

   private static RenderType e() {
      return RenderTypes.lightning();
   }

   private static RenderType f() {
      return RenderTypes.debugQuads();
   }

   private static Vec3 a(Camera var0) {
      return var0.position();
   }

   private static VertexConsumer a(RenderType var0) {
      if (E == null) {
         E = new LinkedHashMap<>();
      }

      return E.computeIfAbsent(var0, var0x -> new eu.a());
   }

   public static void a(LevelRenderContext var0, Consumer<eu> var1) {
      Minecraft var2 = Minecraft.getInstance();
      PoseStack var3 = var0.poseStack() != null ? var0.poseStack() : new PoseStack();
      eu var4 = new eu(var2.gameRenderer.mainCamera(), new Matrix4f(var3.last().pose()), var2.getDeltaTracker().getGameTimeDeltaPartialTick(true));
      E = new LinkedHashMap<>();

      try {
         var1.accept(var4);
      } finally {
         LinkedHashMap var12 = E;
         E = null;
         ArrayList var13 = new ArrayList(var12.entrySet());
         var13.sort((var0x, var1x) -> Integer.compare(b((RenderType)var0x.getKey()), b((RenderType)var1x.getKey())));
         SubmitNodeCollector var14 = var0.submitNodeCollector();
         Iterator var15 = var13.iterator();

         while (true) {
            if (!var15.hasNext()) {
               ;
            } else {
               Entry var16 = (Entry)var15.next();
               eu.a var17 = (eu.a)var16.getValue();
               if (var17.c != 0) {
                  var14.submitCustomGeometry(var3, (RenderType)var16.getKey(), (var1x, var2x) -> var17.a(var2x));
               }
            }
         }
      }
   }

   private static int b(RenderType var0) {
      for (Identifier var4 : z) {
         if (a(var4) == var0) {
            return 3;
         }
      }

      if (var0 == e()) {
         return 2;
      } else {
         for (Identifier var8 : A) {
            if (c(var8) == var0) {
               return 1;
            }
         }

         return 0;
      }
   }

   public static void a() {
   }

   private eu(Camera var1, Matrix4f var2, float var3) {
      this.v = var1;
      this.w = a(var1);
      this.F = var2;
      this.x = var3;
      this.G = new Vector3f(1.0F, 0.0F, 0.0F).rotate(var1.rotation());
      this.H = new Vector3f(0.0F, 1.0F, 0.0F).rotate(var1.rotation());
   }

   public Vec3 b() {
      return new Vec3(this.G.x, this.G.y, this.G.z);
   }

   public Vec3 c() {
      return new Vec3(this.H.x, this.H.y, this.H.z);
   }

   private float b(double var1) {
      return (float)(var1 - this.w.x);
   }

   private float c(double var1) {
      return (float)(var1 - this.w.y);
   }

   private float d(double var1) {
      return (float)(var1 - this.w.z);
   }

   private void a(VertexConsumer var1, Vec3 var2, int var3) {
      var1.addVertex(this.F, this.b(var2.x), this.c(var2.y), this.d(var2.z)).setColor(var3);
   }

   public void a(Vec3 var1, int var2, Vec3 var3, int var4, Vec3 var5, int var6, Vec3 var7, int var8) {
      this.a(e(), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void b(Vec3 var1, int var2, Vec3 var3, int var4, Vec3 var5, int var6, Vec3 var7, int var8) {
      this.a(f(), var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void a(RenderType var1, Vec3 var2, int var3, Vec3 var4, int var5, Vec3 var6, int var7, Vec3 var8, int var9) {
      VertexConsumer var10 = a(var1);
      this.a(var10, var2, var3);
      this.a(var10, var4, var5);
      this.a(var10, var6, var7);
      this.a(var10, var8, var9);
      this.a(var10, var8, var9);
      this.a(var10, var6, var7);
      this.a(var10, var4, var5);
      this.a(var10, var2, var3);
   }

   public void a(Vec3 var1, Vec3 var2, float var3, int var4, int var5) {
      Vec3 var6 = var2.subtract(var1);
      Vec3 var7 = var1.subtract(this.w);
      Vec3 var8 = var6.cross(var7);
      double var9 = var8.length();
      if (!(var9 < 1.0E-6)) {
         var8 = var8.scale(var3 / 2.0F / var9);
         this.a(var1.add(var8), var4, var2.add(var8), var5, var2.subtract(var8), var5, var1.subtract(var8), var4);
      }
   }

   public void c(Vec3 var1, int var2, Vec3 var3, int var4, Vec3 var5, int var6, Vec3 var7, int var8) {
      VertexConsumer var9 = a(d());
      this.b(var9, var1, var2);
      this.b(var9, var3, var4);
      this.b(var9, var5, var6);
      this.b(var9, var7, var8);
      this.b(var9, var7, var8);
      this.b(var9, var5, var6);
      this.b(var9, var3, var4);
      this.b(var9, var1, var2);
   }

   private void b(VertexConsumer var1, Vec3 var2, int var3) {
      var1.addVertex(this.F, this.b(var2.x), this.c(var2.y), this.d(var2.z))
         .setColor(var3 | 0xFF000000)
         .setUv(0.5F, 0.5F)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(0.0F, 1.0F, 0.0F);
   }

   public void a(Identifier var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9, int var10, int var11) {
      VertexConsumer var12 = a(d(var1));
      var12.addVertex(this.F, this.b(var2.x), this.c(var2.y), this.d(var2.z)).setUv(var6, var7).setColor(var10).setLight(var11);
      var12.addVertex(this.F, this.b(var3.x), this.c(var3.y), this.d(var3.z)).setUv(var6, var9).setColor(var10).setLight(var11);
      var12.addVertex(this.F, this.b(var4.x), this.c(var4.y), this.d(var4.z)).setUv(var8, var9).setColor(var10).setLight(var11);
      var12.addVertex(this.F, this.b(var5.x), this.c(var5.y), this.d(var5.z)).setUv(var8, var7).setColor(var10).setLight(var11);
   }

   public void a(Identifier var1, Vec3 var2, float var3, float var4, int var5, int var6) {
      VertexConsumer var7 = a(d(var1));
      this.a(var7, var2, var3, var3, var4, var5, var6, false);
   }

   public void a(Vec3 var1, double var2, double var4, int var6, int var7, int var8) {
      for (int var9 = 0; var9 < var8; var9++) {
         double var10 = var9 * Math.PI * 2.0 / var8;
         double var12 = (var9 + 1) * Math.PI * 2.0 / var8;
         Vec3 var14 = var1.add(Math.cos(var10) * var2, 0.0, Math.sin(var10) * var2);
         Vec3 var15 = var1.add(Math.cos(var12) * var2, 0.0, Math.sin(var12) * var2);
         Vec3 var16 = var1.add(Math.cos(var10) * var4, 0.0, Math.sin(var10) * var4);
         Vec3 var17 = var1.add(Math.cos(var12) * var4, 0.0, Math.sin(var12) * var4);
         this.a(var14, var6, var15, var6, var17, var7, var16, var7);
      }
   }

   public void a(Vec3 var1, float var2, int var3) {
      this.a(a, var1, var2, 0.0F, var3);
   }

   public void b(Vec3 var1, float var2, int var3) {
      this.a(b, var1, var2, 0.0F, var3);
   }

   public void c(Vec3 var1, float var2, int var3) {
      this.a(c, var1, var2, 0.0F, var3);
   }

   public void a(Identifier var1, Vec3 var2, float var3, float var4, int var5) {
      this.a(a(a(var1)), var2, var3, var3, var4, a(var5), 15728880, true);
   }

   public void a(Identifier var1, Vec3 var2, float var3, float var4, float var5, int var6) {
      this.a(a(a(var1)), var2, var3, var4, var5, a(var6), 15728880, true);
   }

   public void a(Identifier var1, Vec3 var2, Vec3 var3, float var4, int var5) {
      Vec3 var6 = var3.subtract(var2);
      Vec3 var7 = var2.add(var3).scale(0.5);
      Vec3 var8 = var6.cross(this.w.subtract(var7));
      double var9 = var8.length();
      if (!(var9 < 1.0E-9)) {
         var8 = var8.scale(var4 / 2.0F / var9);
         int var11 = a(var5);
         VertexConsumer var12 = a(a(var1));
         this.a(var12, var2.x + var8.x, var2.y + var8.y, var2.z + var8.z, 1.0F, 1.0F, var11);
         this.a(var12, var3.x + var8.x, var3.y + var8.y, var3.z + var8.z, 1.0F, 0.0F, var11);
         this.a(var12, var3.x - var8.x, var3.y - var8.y, var3.z - var8.z, 0.0F, 0.0F, var11);
         this.a(var12, var2.x - var8.x, var2.y - var8.y, var2.z - var8.z, 0.0F, 1.0F, var11);
      }
   }

   public void a(Vec3 var1, Vec3 var2, float var3, float var4, int var5, int var6) {
      Vec3 var7 = var2.subtract(var1);
      Vec3 var8 = var1.add(var2).scale(0.5);
      Vec3 var9 = var7.cross(this.w.subtract(var8));
      double var10 = var9.length();
      if (!(var10 < 1.0E-9)) {
         Vec3 var12 = var9.scale(1.0 / var10);
         Vec3 var13 = var12.scale(var3 / 2.0F);
         Vec3 var14 = var12.scale(var4 / 2.0F);
         int var15 = a(var5);
         int var16 = a(var6);
         VertexConsumer var17 = a(a(h));
         this.a(var17, var1.x + var13.x, var1.y + var13.y, var1.z + var13.z, 0.0F, 0.0F, var15);
         this.a(var17, var2.x + var14.x, var2.y + var14.y, var2.z + var14.z, 1.0F, 0.0F, var16);
         this.a(var17, var2.x - var14.x, var2.y - var14.y, var2.z - var14.z, 1.0F, 1.0F, var16);
         this.a(var17, var1.x - var13.x, var1.y - var13.y, var1.z - var13.z, 0.0F, 1.0F, var15);
      }
   }

   public void a(Vec3 var1, Vec3 var2, float var3, int var4) {
      this.a(var1, var2, var3, var3, var4, var4);
   }

   public void a(List<Vec3> var1, float[] var2, int[] var3) {
      int var4 = var1.size();
      if (var4 >= 2) {
         VertexConsumer var5 = a(a(h));
         Vec3 var6 = null;
         Vec3 var7 = null;
         int var8 = 0;

         for (int var9 = 0; var9 < var4; var9++) {
            Vec3 var10 = (Vec3)var1.get(var9);
            Vec3 var11 = ((Vec3)var1.get(Math.min(var4 - 1, var9 + 1))).subtract((Vec3)var1.get(Math.max(0, var9 - 1)));
            Vec3 var12 = var11.cross(this.w.subtract(var10));
            double var13 = var12.length();
            if (!(var13 < 1.0E-9)) {
               var12 = var12.scale(var2[var9] / 2.0F / var13);
               Vec3 var15 = var10.add(var12);
               Vec3 var16 = var10.subtract(var12);
               int var17 = a(var3[var9]);
               if (var6 != null) {
                  this.a(var5, var6.x, var6.y, var6.z, 0.0F, 0.0F, var8);
                  this.a(var5, var15.x, var15.y, var15.z, 1.0F, 0.0F, var17);
                  this.a(var5, var16.x, var16.y, var16.z, 1.0F, 1.0F, var17);
                  this.a(var5, var7.x, var7.y, var7.z, 0.0F, 1.0F, var8);
               }

               var6 = var15;
               var7 = var16;
               var8 = var17;
            }
         }
      }
   }

   public void a(Identifier var1, Vec3 var2, Vec3 var3, Vec3 var4, int var5) {
      this.a(a(a(var1)), var2, var3, var4, a(var5), true);
   }

   public void a(Identifier var1, Vec3 var2, Vec3 var3, float var4, float var5, int var6) {
      Vec3[] var7 = a(var3, (double)var4, (double)var5);
      this.a(var1, var2, var7[0], var7[1], var6);
   }

   public void d(Vec3 var1, int var2, Vec3 var3, int var4, Vec3 var5, int var6, Vec3 var7, int var8) {
      this.a(a(a(t)), var1, a(var2), var3, a(var4), var5, a(var6), var7, a(var8), true);
   }

   public void b(Identifier var1, Vec3 var2, float var3, float var4, int var5) {
      this.a(a(c(var1)), var2, var3, var3, var4, var5, 15728880, true);
   }

   public void b(Identifier var1, Vec3 var2, float var3, float var4, float var5, int var6) {
      this.a(a(c(var1)), var2, var3, var4, var5, var6, 15728880, true);
   }

   void a(Identifier var1, Vec3 var2, Vec3 var3, Vec3 var4, Vec3 var5, float var6, float var7, float var8, float var9, int var10) {
      VertexConsumer var11 = a(c(var1));
      this.a(var11, var2.x, var2.y, var2.z, var6, var9, var10);
      this.a(var11, var3.x, var3.y, var3.z, var8, var9, var10);
      this.a(var11, var4.x, var4.y, var4.z, var8, var7, var10);
      this.a(var11, var5.x, var5.y, var5.z, var6, var7, var10);
   }

   public void b(Identifier var1, Vec3 var2, Vec3 var3, float var4, float var5, int var6) {
      Vec3[] var7 = a(var3, (double)var4, (double)var5);
      this.a(a(c(var1)), var2, var7[0], var7[1], var6, false);
   }

   public void e(Vec3 var1, int var2, Vec3 var3, int var4, Vec3 var5, int var6, Vec3 var7, int var8) {
      this.a(a(c(t)), var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   private void a(VertexConsumer var1, double var2, double var4, double var6, float var8, float var9, int var10) {
      var1.addVertex(this.F, (float)(var2 - this.w.x), (float)(var4 - this.w.y), (float)(var6 - this.w.z))
         .setColor(var10)
         .setUv(var8, var9)
         .setOverlay(OverlayTexture.NO_OVERLAY)
         .setLight(15728880)
         .setNormal(0.0F, 1.0F, 0.0F);
   }

   private void a(VertexConsumer var1, Vec3 var2, Vec3 var3, Vec3 var4, int var5, boolean var6) {
      boolean var7 = !var6 || var3.cross(var4).dot(this.w.subtract(var2)) >= 0.0;
      if (var7) {
         this.a(var1, var2.x - var3.x - var4.x, var2.y - var3.y - var4.y, var2.z - var3.z - var4.z, 0.0F, 1.0F, var5);
         this.a(var1, var2.x + var3.x - var4.x, var2.y + var3.y - var4.y, var2.z + var3.z - var4.z, 1.0F, 1.0F, var5);
         this.a(var1, var2.x + var3.x + var4.x, var2.y + var3.y + var4.y, var2.z + var3.z + var4.z, 1.0F, 0.0F, var5);
         this.a(var1, var2.x - var3.x + var4.x, var2.y - var3.y + var4.y, var2.z - var3.z + var4.z, 0.0F, 0.0F, var5);
      } else {
         this.a(var1, var2.x - var3.x + var4.x, var2.y - var3.y + var4.y, var2.z - var3.z + var4.z, 0.0F, 0.0F, var5);
         this.a(var1, var2.x + var3.x + var4.x, var2.y + var3.y + var4.y, var2.z + var3.z + var4.z, 1.0F, 0.0F, var5);
         this.a(var1, var2.x + var3.x - var4.x, var2.y + var3.y - var4.y, var2.z + var3.z - var4.z, 1.0F, 1.0F, var5);
         this.a(var1, var2.x - var3.x - var4.x, var2.y - var3.y - var4.y, var2.z - var3.z - var4.z, 0.0F, 1.0F, var5);
      }
   }

   private void a(VertexConsumer var1, Vec3 var2, int var3, Vec3 var4, int var5, Vec3 var6, int var7, Vec3 var8, int var9, boolean var10) {
      boolean var11 = !var10 || var4.subtract(var2).cross(var8.subtract(var2)).dot(this.w.subtract(var2)) >= 0.0;
      if (var11) {
         this.a(var1, var2.x, var2.y, var2.z, 0.0F, 0.0F, var3);
         this.a(var1, var4.x, var4.y, var4.z, 1.0F, 0.0F, var5);
         this.a(var1, var6.x, var6.y, var6.z, 1.0F, 1.0F, var7);
         this.a(var1, var8.x, var8.y, var8.z, 0.0F, 1.0F, var9);
      } else {
         this.a(var1, var8.x, var8.y, var8.z, 0.0F, 1.0F, var9);
         this.a(var1, var6.x, var6.y, var6.z, 1.0F, 1.0F, var7);
         this.a(var1, var4.x, var4.y, var4.z, 1.0F, 0.0F, var5);
         this.a(var1, var2.x, var2.y, var2.z, 0.0F, 0.0F, var3);
      }
   }

   public static Vec3[] a(Vec3 var0, double var1, double var3) {
      Vec3 var5 = var0.normalize();
      Vec3 var6 = Math.abs(var5.y) < 0.95 ? new Vec3(0.0, 1.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
      Vec3 var7 = var6.cross(var5).normalize();
      Vec3 var8 = var5.cross(var7);
      double var9 = Math.cos(var3);
      double var11 = Math.sin(var3);
      Vec3 var13 = var7.scale(var9).add(var8.scale(var11)).scale(var1);
      Vec3 var14 = var8.scale(var9).subtract(var7.scale(var11)).scale(var1);
      return new Vec3[]{var13, var14};
   }

   private void a(VertexConsumer var1, Vec3 var2, float var3, float var4, float var5, int var6, int var7, boolean var8) {
      float var9 = Mth.cos(var5);
      float var10 = Mth.sin(var5);
      float var11 = (this.G.x * var9 + this.H.x * var10) * var3;
      float var12 = (this.G.y * var9 + this.H.y * var10) * var3;
      float var13 = (this.G.z * var9 + this.H.z * var10) * var3;
      float var14 = (this.H.x * var9 - this.G.x * var10) * var4;
      float var15 = (this.H.y * var9 - this.G.y * var10) * var4;
      float var16 = (this.H.z * var9 - this.G.z * var10) * var4;
      float var17 = this.b(var2.x);
      float var18 = this.c(var2.y);
      float var19 = this.d(var2.z);

      for (int var20 = 0; var20 < 4; var20++) {
         float var21 = var20 != 0 && var20 != 3 ? 1.0F : -1.0F;
         float var22 = var20 < 2 ? -1.0F : 1.0F;
         float var23 = var21 < 0.0F ? 0.0F : 1.0F;
         float var24 = var22 < 0.0F ? 1.0F : 0.0F;
         float var25 = var17 + var11 * var21 + var14 * var22;
         float var26 = var18 + var12 * var21 + var15 * var22;
         float var27 = var19 + var13 * var21 + var16 * var22;
         if (var8) {
            var1.addVertex(this.F, var25, var26, var27)
               .setColor(var6)
               .setUv(var23, var24)
               .setOverlay(OverlayTexture.NO_OVERLAY)
               .setLight(var7)
               .setNormal(0.0F, 1.0F, 0.0F);
         } else {
            var1.addVertex(this.F, var25, var26, var27).setUv(var23, var24).setColor(var6).setLight(var7);
         }
      }
   }

   private static int a(int var0) {
      float var1 = (var0 >>> 24 & 0xFF) / 255.0F;
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static int a(int var0, float var1) {
      return Mth.clamp((int)(var1 * 255.0F), 0, 255) << 24 | var0 & 16777215;
   }

   public static int a(double var0) {
      double var2 = System.nanoTime() / 1.0E9 * 0.25 + var0;
      return Mth.hsvToRgb((float)(var2 - Math.floor(var2)), 0.7F, 1.0F) & 16777215;
   }

   public static int a(int var0, int var1, double var2) {
      var2 = Math.max(0.0, Math.min(1.0, var2));
      int var4 = (int)((var0 >> 16 & 0xFF) + ((var1 >> 16 & 0xFF) - (var0 >> 16 & 0xFF)) * var2);
      int var5 = (int)((var0 >> 8 & 0xFF) + ((var1 >> 8 & 0xFF) - (var0 >> 8 & 0xFF)) * var2);
      int var6 = (int)((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var2);
      return var4 << 16 | var5 << 8 | var6;
   }

   public static int b(int var0, float var1) {
      var1 = Math.max(0.0F, Math.min(1.0F, var1));
      int var2 = (int)((var0 >> 16 & 0xFF) * var1);
      int var3 = (int)((var0 >> 8 & 0xFF) * var1);
      int var4 = (int)((var0 & 0xFF) * var1);
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }

   public static float a(Vec3 var0) {
      ClientLevel var1 = Minecraft.getInstance().level;
      if (var1 == null) {
         return 1.0F;
      } else {
         BlockPos var2 = BlockPos.containing(var0);
         int var3 = var1.getBrightness(LightLayer.BLOCK, var2);
         int var4 = var1.getBrightness(LightLayer.SKY, var2) - var1.getSkyDarken();
         float var5 = Math.max(var3, Math.max(0, var4)) / 15.0F;
         return 0.2F + 0.8F * var5;
      }
   }

   static final class a implements VertexConsumer {
      private static final int d = 1;
      private static final int e = 2;
      private static final int f = 4;
      private static final int g = 8;
      private static final int h = 16;
      private static final int i = 32;
      float[] a = new float[2048];
      int[] b = new int[1024];
      int c;

      private int a() {
         return this.c - 1;
      }

      @Override
      public VertexConsumer addVertex(float var1, float var2, float var3) {
         if (this.c * 8 >= this.a.length) {
            this.a = Arrays.copyOf(this.a, this.a.length * 2);
            this.b = Arrays.copyOf(this.b, this.b.length * 2);
         }

         int var4 = this.c * 8;
         this.a[var4] = var1;
         this.a[var4 + 1] = var2;
         this.a[var4 + 2] = var3;
         this.b[this.c * 4] = 1;
         this.c++;
         return this;
      }

      @Override
      public VertexConsumer setColor(int var1, int var2, int var3, int var4) {
         return this.setColor((var4 & 0xFF) << 24 | (var1 & 0xFF) << 16 | (var2 & 0xFF) << 8 | var3 & 0xFF);
      }

      @Override
      public VertexConsumer setColor(int var1) {
         this.b[this.a() * 4] |= 2;
         this.b[this.a() * 4 + 1] = var1;
         return this;
      }

      @Override
      public VertexConsumer setUv(float var1, float var2) {
         int var3 = this.a() * 8;
         this.a[var3 + 3] = var1;
         this.a[var3 + 4] = var2;
         this.b[this.a() * 4] |= 4;
         return this;
      }

      @Override
      public VertexConsumer setUv1(int var1, int var2) {
         this.b[this.a() * 4] |= 8;
         this.b[this.a() * 4 + 2] = (var2 & 65535) << 16 | var1 & 65535;
         return this;
      }

      @Override
      public VertexConsumer setUv2(int var1, int var2) {
         this.b[this.a() * 4] |= 16;
         this.b[this.a() * 4 + 3] = (var2 & 65535) << 16 | var1 & 65535;
         return this;
      }

      @Override
      public VertexConsumer setNormal(float var1, float var2, float var3) {
         int var4 = this.a() * 8;
         this.a[var4 + 5] = var1;
         this.a[var4 + 6] = var2;
         this.a[var4 + 7] = var3;
         this.b[this.a() * 4] |= 32;
         return this;
      }

      @Override
      public VertexConsumer setLineWidth(float var1) {
         return this;
      }

      void a(VertexConsumer var1) {
         for (int var2 = 0; var2 < this.c; var2++) {
            int var3 = var2 * 8;
            int var4 = this.b[var2 * 4];
            var1.addVertex(this.a[var3], this.a[var3 + 1], this.a[var3 + 2]);
            if ((var4 & 2) != 0) {
               var1.setColor(this.b[var2 * 4 + 1]);
            }

            if ((var4 & 4) != 0) {
               var1.setUv(this.a[var3 + 3], this.a[var3 + 4]);
            }

            if ((var4 & 8) != 0) {
               var1.setUv1(this.b[var2 * 4 + 2] & 65535, this.b[var2 * 4 + 2] >>> 16);
            }

            if ((var4 & 16) != 0) {
               var1.setUv2(this.b[var2 * 4 + 3] & 65535, this.b[var2 * 4 + 3] >>> 16);
            }

            if ((var4 & 32) != 0) {
               var1.setNormal(this.a[var3 + 5], this.a[var3 + 6], this.a[var3 + 7]);
            }
         }
      }
   }
}
