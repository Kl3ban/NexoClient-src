package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class af extends cn {
   public final ew a = this.a(new ew("Woda", true));
   public final ew b = this.a(new ew("Lawa", true));
   public final fb c = this.a(new fb("Zasięg", 4.5, 2.0, 5.0, 0.5, " m"));
   public final fb d = this.a(new fb("Odl. przeciwnika od źródła", 5.0, 1.0, 8.0, 0.5, " m"));
   public final ew e = this.a(new ew("Też istniejące źródła", false));
   public final fb f = this.a(new fb("Opóźnienie (skan)", 3.0, 1.0, 20.0, 1.0, " t"));
   private int g;
   private int h = -1;

   public af() {
      super("autodrain", "AutoDrain", "Pustym wiadrem zabiera wodę/lawę postawioną przez przeciwnika.", ar.a, -1, false);
   }

   public boolean a(boolean var1) {
      return var1 ? this.b.b() : this.a.b();
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
   }

   @Override
   public void b(Minecraft var1) {
      this.d(var1);
   }

   @Override
   public void a(Minecraft var1) {
      if (this.e.b() && var1.player != null && var1.level != null) {
         if (this.g > 0) {
            this.g--;
         } else {
            int var2 = (int)Math.ceil(this.c.d());
            BlockPos var3 = BlockPos.containing(var1.player.getEyePosition());

            for (BlockPos var5 : BlockPos.betweenClosed(var3.offset(-var2, -var2, -var2), var3.offset(var2, var2, var2))) {
               FluidState var6 = var1.level.getFluidState(var5);
               if (bn.a(var1.level, var5)
                  && this.a(var6.is(FluidTags.LAVA))
                  && bn.a(var1.level, Vec3.atCenterOf(var5), this.d.d())
                  && this.a(var1, var5.immutable())) {
                  this.g = this.f.d().intValue();
                  return;
               }
            }
         }
      }
   }

   public boolean a(Minecraft var1, BlockPos var2) {
      LocalPlayer var3 = var1.player;
      if (var3 == null || var1.level == null || var1.gameMode == null) {
         return false;
      } else if (var1.gui.screen() == null && !var3.isUsingItem() && this.h < 0) {
         int var5 = -1;
         InteractionHand var4;
         if (var3.getOffhandItem().is(Items.BUCKET) && !var3.getMainHandItem().is(Items.BUCKET)) {
            var4 = InteractionHand.OFF_HAND;
         } else {
            var5 = bz.a(var1, Items.BUCKET);
            if (var5 < 0) {
               return false;
            }

            var4 = InteractionHand.MAIN_HAND;
         }

         Vec3 var6 = this.a(var1, var3, var2);
         if (var6 == null) {
            return false;
         } else {
            Vec3 var7 = var3.getEyePosition();
            double var8 = var6.x - var7.x;
            double var10 = var6.y - var7.y;
            double var12 = var6.z - var7.z;
            float var14 = (float)(Math.toDegrees(Math.atan2(var12, var8)) - 90.0);
            float var15 = (float)(-Math.toDegrees(Math.atan2(var10, Math.sqrt(var8 * var8 + var12 * var12))));
            float var16 = var3.getYRot();
            float var17 = var3.getXRot();
            if (var5 >= 0) {
               this.h = var3.getInventory().getSelectedSlot();
               var3.getInventory().setSelectedSlot(var5);
            }

            var3.setYRot(var16 + Mth.wrapDegrees(var14 - var16));
            var3.setXRot(Mth.clamp(var15, -90.0F, 90.0F));
            var1.gameMode.useItem(var3, var4);
            var3.setYRot(var16);
            var3.setXRot(var17);
            return true;
         }
      } else {
         return false;
      }
   }

   private Vec3 a(Minecraft var1, LocalPlayer var2, BlockPos var3) {
      Vec3 var4 = var2.getEyePosition();
      double var5 = this.c.d() * this.c.d();
      double[] var7 = new double[]{0.5, 0.1, 0.9};

      for (double var11 : var7) {
         for (double var16 : var7) {
            for (double var21 : var7) {
               Vec3 var23 = new Vec3(var3.getX() + var11, var3.getY() + var16, var3.getZ() + var21);
               if (!(var4.distanceToSqr(var23) > var5)) {
                  Vec3 var24 = var4.add(var23.subtract(var4).normalize().scale(this.c.d() + 1.0));
                  BlockHitResult var25 = var1.level.clip(new ClipContext(var4, var24, Block.OUTLINE, Fluid.SOURCE_ONLY, var2));
                  if (var25.getType() == Type.BLOCK && var25.getBlockPos().equals(var3)) {
                     return var23;
                  }
               }
            }
         }
      }

      return null;
   }

   private void d(Minecraft var1) {
      if (this.h >= 0 && var1.player != null) {
         var1.player.getInventory().setSelectedSlot(this.h);
      }

      this.h = -1;
   }
}
