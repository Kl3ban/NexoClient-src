package nx;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

final class aq {
   private static final int a = 6;
   private static final int b = 2;
   private static final int c = 4;
   private static int d = -100;
   private final Map<BlockPos, Integer> e = new HashMap<>();
   private BlockPos f;
   private int g = -1;
   private int h = -1;
   private int i;
   private int j = -100;

   static boolean a(LocalPlayer var0) {
      return Math.abs(var0.tickCount - d) <= 1;
   }

   boolean b(LocalPlayer var1) {
      return this.g >= 0 && Math.abs(var1.tickCount - this.j) < 4;
   }

   void c(LocalPlayer var1) {
      this.d(var1);
      this.f = null;
      this.e.clear();
   }

   private void d(LocalPlayer var1) {
      if (this.g >= 0 && var1 != null) {
         var1.getInventory().setSelectedSlot(this.g);
      }

      this.g = -1;
      this.h = -1;
   }

   boolean a(Minecraft var1, LocalPlayer var2, List<BlockPos> var3, int var4, int var5, boolean var6, boolean var7) {
      this.e.replaceAll((var0, var1x) -> var1x - 1);
      this.e.values().removeIf(var0 -> var0 <= 0);
      if (var4 < 0) {
         this.c(var2);
         return false;
      } else {
         if (this.f != null && this.a(var2, var4) && var3.contains(this.f) && this.b(var1, this.f)) {
            BlockHitResult var8 = a(var1, var2, this.f, var7);
            if (var8 != null && a(var2, var8.getLocation(), var6)) {
               this.a(var1, var2, var8, this.f);
               int var9 = var5 - 1;

               for (BlockPos var11 : var3) {
                  if (var9 <= 0) {
                     break;
                  }

                  BlockHitResult var12 = this.b(var1, var11) ? a(var1, var2, var11, var7) : null;
                  if (var12 != null) {
                     this.a(var1, var2, var12, var11);
                     var9--;
                  }
               }
            }
         }

         this.f = null;

         for (BlockPos var14 : var3) {
            BlockHitResult var15 = this.b(var1, var14) ? a(var1, var2, var14, var7) : null;
            if (var15 != null) {
               this.f = var14;
               this.a(var1, var2, var4);
               b(var2, var15.getLocation(), var6);
               d = var2.tickCount;
               return true;
            }
         }

         if (this.b(var2)) {
            this.a(var1, var2, var4);
            d = var2.tickCount;
            return true;
         } else {
            this.d(var2);
            return !this.e.isEmpty();
         }
      }
   }

   private boolean a(LocalPlayer var1, int var2) {
      return var1.getInventory().getSelectedSlot() == var2
         && this.h == var2
         && Math.abs(var1.tickCount - this.i) >= 2
         && var1.getMainHandItem().getItem() instanceof BlockItem;
   }

   private boolean b(Minecraft var1, BlockPos var2) {
      return !this.e.containsKey(var2) && a(var1, var2);
   }

   static boolean a(Minecraft var0, BlockPos var1) {
      return var0.level.getBlockState(var1).canBeReplaced();
   }

   private void a(Minecraft var1, LocalPlayer var2, BlockHitResult var3, BlockPos var4) {
      var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var3);
      var2.swing(InteractionHand.MAIN_HAND);
      this.j = var2.tickCount;
      this.e.put(var4, 6);
      d = var2.tickCount;
   }

   private void a(Minecraft var1, LocalPlayer var2, int var3) {
      int var4 = var2.getInventory().getSelectedSlot();
      if (this.h != var3 || var4 != var3) {
         this.h = var3;
         this.i = var2.tickCount;
      }

      if (var4 != var3) {
         if (this.g < 0) {
            this.g = var4;
         }

         var2.getInventory().setSelectedSlot(var3);
      }

      ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
   }

   static BlockHitResult a(Minecraft var0, LocalPlayer var1, BlockPos var2, boolean var3) {
      BlockHitResult var4 = dt.a(var0, var1, var2);
      if (var4 == null && var3) {
         double var5 = var1.blockInteractionRange();

         for (Direction var10 : Direction.values()) {
            BlockPos var11 = var2.relative(var10);
            BlockState var12 = var0.level.getBlockState(var11);
            if (!var12.getShape(var0.level, var11).isEmpty() && dt.a(var0.level, var11, var12)) {
               Vec3 var13 = Vec3.atCenterOf(var2).add(var10.getStepX() * 0.5, var10.getStepY() * 0.5, var10.getStepZ() * 0.5);
               if (!(var13.distanceToSqr(var1.getEyePosition()) > var5 * var5)) {
                  return new BlockHitResult(var13, var10.getOpposite(), var11, false);
               }
            }
         }

         return null;
      } else {
         return var4;
      }
   }

   private static float[] a(LocalPlayer var0, Vec3 var1) {
      Vec3 var2 = var1.subtract(var0.getEyePosition());
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      float var5 = var3 < 0.01 ? var0.getYRot() : (float)Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0F;
      return new float[]{var5, Mth.clamp((float)(-Math.toDegrees(Math.atan2(var2.y, var3))), -90.0F, 90.0F)};
   }

   private static boolean a(LocalPlayer var0, Vec3 var1, boolean var2) {
      float[] var3 = a(var0, var1);
      float var4 = var2 ? var0.getYRot() : dg.a(var0);
      float var5 = var2 ? var0.getXRot() : dg.b(var0);
      double var6 = Mth.wrapDegrees(var3[0] - var4) * Math.cos(Math.toRadians(var3[1]));
      return Math.abs(var6) < 12.0 && Math.abs(var3[1] - var5) < 12.0F;
   }

   private static void b(LocalPlayer var0, Vec3 var1, boolean var2) {
      float[] var3 = a(var0, var1);
      if (var2) {
         var0.setYRot(var0.getYRot() + Mth.wrapDegrees(var3[0] - var0.getYRot()));
         var0.setXRot(var3[1]);
      } else {
         dg.a(var0, var3[0], var3[1], 180.0F);
      }
   }

   static LivingEntity a(Minecraft var0, LocalPlayer var1, double var2, boolean var4) {
      LivingEntity var5 = null;
      double var6 = Double.MAX_VALUE;
      LivingEntity var8 = co.b != null ? co.b.e() : null;

      for (Entity var10 : var0.level.entitiesForRendering()) {
         if (var10 instanceof LivingEntity var11
            && var11 != var1
            && var11.isAlive()
            && !var11.isRemoved()
            && !(var11 instanceof Player var12 ? var12.isSpectator() || var12.isCreative() : !var4)
            && (co.aL == null || !co.aL.b(var11))) {
            double var14 = var1.distanceToSqr(var11);
            if (!(var14 > var2 * var2)) {
               if (var11 == var8) {
                  return var11;
               }

               if (!(var14 >= var6)) {
                  var5 = var11;
                  var6 = var14;
               }
            }
         }
      }

      return var5;
   }

   static boolean a(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      AABB var3 = new AABB(var2);
      if (var3.intersects(var1.getBoundingBox())) {
         return true;
      } else {
         for (Entity var5 : var0.level.getEntities(var1, var3)) {
            if (var5 instanceof LivingEntity) {
               return true;
            }
         }

         return false;
      }
   }
}
