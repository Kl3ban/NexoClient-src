package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class ai extends cn {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public final ew d = this.a(new ew("Woda", true));
   public final ew e = this.a(new ew("Lawa", true));
   public final fb f = this.a(new fb("Zasięg", 4.5, 2.0, 5.0, 0.5, " m"));
   public final fb g = this.a(new fb("Odl. przeciwnika od źródła", 5.0, 1.0, 8.0, 0.5, " m"));
   public final ew h = this.a(new ew("Kamera na ciecz (prawdziwy klik)", false));
   public final ew i = this.a(new ew("Głowa w pajęczynie: tyłem do cieczy", true));
   public final ew j = this.a(new ew("Kamera wraca po kliknięciu", true));
   private BlockPos m;
   private float n;
   private float o;
   private boolean p;
   private int q;
   public int k;
   public int l;

   public ai() {
      super(
         "autolever",
         "AutoLever",
         "Dźwignią zabiera wodę/lawę postawioną przez przeciwnika (też za ścianą, z obrotem kamery albo z pajęczyny).",
         ar.a,
         -1,
         false
      );
      this.j.g = () -> this.h.b() || this.i.b();
   }

   public boolean a(boolean var1) {
      return var1 ? this.e.b() : this.d.b();
   }

   @Override
   public void a(Minecraft var1) {
      if (this.m != null && ++this.q > 3) {
         this.m = null;
      }

      if (this.p && var1.player != null && this.m == null) {
         var1.player.setYRot(this.n);
         var1.player.setXRot(this.o);
         this.p = false;
      }
   }

   public int a(Minecraft var1, BlockPos var2) {
      LocalPlayer var3 = var1.player;
      if (var3 != null && var1.level != null && var1.gameMode != null && var1.gui.screen() == null) {
         int var5 = -1;
         InteractionHand var4;
         if (var3.getOffhandItem().is(Items.LEVER)) {
            var4 = InteractionHand.OFF_HAND;
         } else {
            var5 = bz.a(var1, Items.LEVER);
            if (var5 < 0) {
               return 0;
            }

            var4 = InteractionHand.MAIN_HAND;
         }

         BlockPos var6 = BlockPos.containing(var3.getEyePosition());
         if (this.i.b() && var1.level.getBlockState(var6).is(Blocks.COBWEB)) {
            for (Direction var8 : Plane.HORIZONTAL) {
               if (var6.relative(var8).equals(var2)) {
                  Direction var9 = var8.getOpposite();
                  float var10 = (float)Math.toDegrees(Math.atan2(-var9.getStepX(), var9.getStepZ()));
                  if (!this.a(var3, var2, var10, 0.0F)) {
                     return 2;
                  }

                  BlockHitResult var11 = new BlockHitResult(var3.getEyePosition(), var8, var6, true);
                  return this.a(var1, var3, var4, var5, var11, true);
               }
            }
         }

         Vec3 var23 = var3.getEyePosition();
         double var24 = this.f.d() * this.f.d();
         BlockHitResult var25 = null;
         double var26 = Double.MAX_VALUE;

         for (Direction var16 : Direction.values()) {
            BlockPos var17 = var2.relative(var16);
            BlockState var18 = var1.level.getBlockState(var17);
            Direction var19 = var16.getOpposite();
            if (var18.isFaceSturdy(var1.level, var17, var19)) {
               Vec3 var20 = Vec3.atCenterOf(var17).add(Vec3.atLowerCornerOf(var19.getUnitVec3i()).scale(0.5));
               double var21 = var23.distanceToSqr(var20);
               if (!(var21 > var24) && !(var21 >= var26)) {
                  var25 = new BlockHitResult(var20, var19, var17, false);
                  var26 = var21;
               }
            }
         }

         if (var25 == null) {
            return 0;
         } else {
            if (this.h.b()) {
               Vec3 var27 = var25.getLocation().subtract(var23);
               float var28 = (float)Math.toDegrees(Math.atan2(var27.z, var27.x)) - 90.0F;
               float var29 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var27.y, Math.sqrt(var27.x * var27.x + var27.z * var27.z)))), -90.0F, 90.0F);
               if (!this.a(var3, var2, var28, var29)) {
                  return 2;
               }

               HitResult var30 = var3.pick(this.f.d(), 1.0F, false);
               if (var30 instanceof BlockHitResult var31 && var30.getType() == Type.BLOCK && var31.getBlockPos().relative(var31.getDirection()).equals(var2)) {
                  var25 = var31;
               }
            }

            return this.a(var1, var3, var4, var5, var25, false);
         }
      } else {
         return 0;
      }
   }

   private boolean a(LocalPlayer var1, BlockPos var2, float var3, float var4) {
      if (var2.equals(this.m)) {
         return true;
      } else {
         if (!this.p) {
            this.n = var1.getYRot();
            this.o = var1.getXRot();
         }

         var1.setYRot(var1.getYRot() + Mth.wrapDegrees(var3 - var1.getYRot()));
         var1.setXRot(var4);
         this.m = var2.immutable();
         this.q = 0;
         this.p = this.j.b();
         return false;
      }
   }

   private int a(Minecraft var1, LocalPlayer var2, InteractionHand var3, int var4, BlockHitResult var5, boolean var6) {
      this.m = null;
      int var7 = var2.getInventory().getSelectedSlot();
      if (var4 >= 0) {
         var2.getInventory().setSelectedSlot(var4);
      }

      boolean var8 = var2.isShiftKeyDown();
      if (!var8) {
         var2.connection.send(new ServerboundPlayerInputPacket(a(var2, true)));
      }

      var1.gameMode.useItemOn(var2, var3, var5);
      if (!var8) {
         var2.connection.send(new ServerboundPlayerInputPacket(a(var2, false)));
      }

      var2.swing(var3);
      if (var4 >= 0) {
         var2.getInventory().setSelectedSlot(var7);
      }

      this.k++;
      if (var6) {
         this.l++;
      }

      return 1;
   }

   private static Input a(LocalPlayer var0, boolean var1) {
      Input var2 = var0.input.keyPresses;
      return new Input(var2.forward(), var2.backward(), var2.left(), var2.right(), var2.jump(), var1, var2.sprint());
   }
}
