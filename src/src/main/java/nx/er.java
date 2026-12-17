package nx;

import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BeaconRenderer;
import net.minecraft.world.phys.Vec3;

public final class er {
   private er() {
   }

   public static void a(LevelRenderContext var0) {
      dx var1 = co.Q;
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var1.m() && var1.f.b() && var2.level != null && var0.submitNodeCollector() != null) {
         PoseStack var3 = var0.poseStack() != null ? var0.poseStack() : new PoseStack();
         Vec3 var4 = var2.gameRenderer.mainCamera().position();
         float var5 = Math.floorMod(var2.level.getGameTime(), 40) + var2.getDeltaTracker().getGameTimeDeltaPartialTick(true);
         float var6 = var1.h.d().floatValue();

         for (ff var8 : fg.d()) {
            var3.pushPose();
            var3.translate(var8.d() - var4.x, var8.e() - var4.y, var8.f() - var4.z);
            BeaconRenderer.submitBeaconBeam(
               var3,
               var0.submitNodeCollector(),
               BeaconRenderer.BEAM_LOCATION,
               1.0F,
               var5,
               0,
               var1.g.d().intValue(),
               0xFF000000 | var1.a(var8),
               0.2F * var6,
               0.25F * var6
            );
            var3.popPose();
         }
      }
   }
}
