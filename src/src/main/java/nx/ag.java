package nx;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class ag extends cn {
   private static final int d = 8;
   private static final int e = 3;
   private static final int f = 20;
   private static final int g = -1000;
   public final fb a = this.a(new fb("Przerwa", 1.0, 0.0, 10.0, 1.0, " t"));
   public final fb b = this.a(new fb("Maks. odległość", 5.0, 2.0, 6.0, 0.5, " m"));
   public final ew c = this.a(new ew("Ignoruj spadające nacieki", true));
   private BlockPos h;
   private int i;
   private int j = -1000;
   private int k = -1000;
   private boolean l;
   private boolean m;
   private int n;
   private boolean o;

   public ag() {
      super("autodrip", "AutoDrip", "Trzymaj PPM na klapie: stawia naciek, otwiera klapę i powtarza.", ar.a, -1, false);
   }

   public boolean d() {
      return this.o && this.m();
   }

   @Override
   protected void b() {
      this.e();
   }

   private void e() {
      this.h = null;
      this.o = false;
      this.n = 0;
      this.j = this.k = -1000;
   }

   private static boolean a(BlockState var0) {
      return var0.is(Blocks.POINTED_DRIPSTONE);
   }

   private BlockPos a(Minecraft var1, LocalPlayer var2) {
      Vec3 var3 = var2.getViewVector(1.0F);
      Vec3 var4 = var2.getEyePosition();
      Vec3 var5 = var4.add(var3.scale(this.b.d()));

      for (int var6 = 0; var6 < 8; var6++) {
         BlockHitResult var7 = var1.level.clip(new ClipContext(var4, var5, Block.OUTLINE, Fluid.NONE, var2));
         if (var7.getType() != Type.BLOCK) {
            return null;
         }

         BlockPos var8 = var7.getBlockPos();
         BlockState var9 = var1.level.getBlockState(var8);
         if (var9.getBlock() instanceof TrapDoorBlock) {
            return var8.immutable();
         }

         if (!a(var9)) {
            return null;
         }

         Vec3 var10 = var7.getLocation();

         while (BlockPos.containing(var10).equals(var8) && var10.distanceToSqr(var4) < var5.distanceToSqr(var4)) {
            var10 = var10.add(var3.scale(0.05));
         }

         var4 = var10;
      }

      return null;
   }

   public InteractionResult a(Player var1, Level var2, InteractionHand var3, BlockHitResult var4) {
      if (this.m || !this.m() || !var2.isClientSide()) {
         return InteractionResult.PASS;
      } else if (var1.isShiftKeyDown() && !this.o) {
         return InteractionResult.PASS;
      } else if (this.h != null) {
         return InteractionResult.FAIL;
      } else {
         BlockState var5 = var2.getBlockState(var4.getBlockPos());
         return (InteractionResult)(var5.getBlock() instanceof TrapDoorBlock
               && var5.getValue(TrapDoorBlock.HALF) == Half.BOTTOM
               && bz.a(Minecraft.getInstance(), Items.POINTED_DRIPSTONE) >= 0
            ? InteractionResult.FAIL
            : InteractionResult.PASS);
      }
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         this.i++;
         boolean var3 = var1.options.keyUse.isDown() && var1.gui.screen() == null && (this.o || this.n > 0 || !var2.isShiftKeyDown());
         if (!var3) {
            this.e();
            this.l = false;
         } else {
            BlockPos var4 = this.a(var1, var2);
            if (var4 != null && !var4.equals(this.h)) {
               if (var1.level.getBlockState(var4).getValue(TrapDoorBlock.HALF) != Half.BOTTOM) {
                  if (this.h == null) {
                     this.a(var2, "klapa musi być na dolnej połówce bloku");
                  }
               } else if (bz.a(var1, Items.POINTED_DRIPSTONE) < 0) {
                  this.a(var2, "brak nacieków w hotbarze");
               } else {
                  this.e();
                  this.h = var4;
               }
            }

            if (this.h != null) {
               int var5 = 0;

               while (var5 < 2 && this.h != null && this.b(var1, var2) && !(this.a.d() > 0.0)) {
                  var5++;
               }
            }
         }
      }
   }

   private boolean b(Minecraft var1, LocalPlayer var2) {
      BlockState var3 = var1.level.getBlockState(this.h);
      if (!(var3.getBlock() instanceof TrapDoorBlock)) {
         this.e();
         return false;
      } else if (var2.getEyePosition().distanceTo(Vec3.atCenterOf(this.h)) > this.b.d() + 1.0) {
         this.a(var2, "za daleko od klapy");
         this.e();
         return false;
      } else {
         BlockPos var4 = this.h.below();
         BlockState var5 = var1.level.getBlockState(var4);
         if (var3.getValue(TrapDoorBlock.OPEN)) {
            return this.i - this.k >= 3 && this.a(var1, var2, var3);
         } else if (a(var5)) {
            if (this.k >= this.j && this.i - this.k < 20) {
               return false;
            } else if (this.i - this.j < this.a.d()) {
               return false;
            } else if (!this.a(var1, var2, var3)) {
               return false;
            } else {
               this.k = this.i;
               return true;
            }
         } else if (!var5.canBeReplaced()) {
            this.a(var2, "pod klapą musi być wolne miejsce");
            return false;
         } else {
            int var6 = bz.a(var1, Items.POINTED_DRIPSTONE);
            if (var6 < 0) {
               this.a(var2, "skończyły się nacieki");
               this.e();
               return false;
            } else {
               int var7 = Math.max(this.k + 8, this.j + 2) - this.i;
               BlockHitResult var8 = this.a(var1, var2, var4, var3.getValue(TrapDoorBlock.FACING));
               if (var8 == null) {
                  if (var7 > 2) {
                     return false;
                  }

                  this.o = true;
                  if (!var2.isShiftKeyDown() || ++this.n < 2) {
                     return false;
                  }

                  var8 = new BlockHitResult(new Vec3(this.h.getX() + 0.5, this.h.getY(), this.h.getZ() + 0.5), Direction.DOWN, this.h, false);
               }

               if (var7 > 0) {
                  return false;
               } else {
                  int var9 = var2.getInventory().getSelectedSlot();
                  var2.getInventory().setSelectedSlot(var6);
                  this.a(var1, var2, var8);
                  var2.getInventory().setSelectedSlot(var9);
                  this.o = false;
                  this.j = this.i;
                  return true;
               }
            }
         }
      }
   }

   private BlockHitResult a(Minecraft var1, LocalPlayer var2, BlockPos var3, Direction var4) {
      Direction[] var5 = new Direction[]{var4.getOpposite(), var4.getClockWise(), var4.getCounterClockWise(), var4};
      Vec3 var6 = var2.getEyePosition();
      BlockHitResult var7 = null;

      for (Direction var11 : var5) {
         BlockPos var12 = var3.relative(var11);
         if (a(var1, var12)) {
            Direction var13 = var11.getOpposite();
            Vec3 var14 = Vec3.atCenterOf(var12).add(var13.getStepX() * 0.5, -0.25, var13.getStepZ() * 0.5);
            if (!(var6.distanceTo(var14) > this.b.d() + 0.5)) {
               BlockHitResult var15 = new BlockHitResult(var14, var13, var12, false);
               if ((var6.x - var14.x) * var13.getStepX() + (var6.z - var14.z) * var13.getStepZ() > 0.0) {
                  return var15;
               }

               if (var7 == null) {
                  var7 = var15;
               }
            }
         }
      }

      return var7;
   }

   private static boolean a(Minecraft var0, BlockPos var1) {
      BlockState var2 = var0.level.getBlockState(var1);
      net.minecraft.world.level.block.Block var3 = var2.getBlock();
      if (var3 instanceof NoteBlock || var3 instanceof RespawnAnchorBlock) {
         return false;
      } else {
         return var0.level.getBlockEntity(var1) == null && var2.getMenuProvider(var0.level, var1) == null
            ? var2.isCollisionShapeFullBlock(var0.level, var1)
               || var2.is(Blocks.COBWEB)
               || var3 instanceof SlabBlock
               || var3 instanceof StairBlock
               || var3 instanceof WallBlock
            : false;
      }
   }

   private boolean a(Minecraft var1, LocalPlayer var2, BlockState var3) {
      this.o = false;
      if (var2.isShiftKeyDown()) {
         return false;
      } else {
         this.n = 0;
         AABB var4 = var3.getShape(var1.level, this.h).bounds();
         Vec3 var5 = var2.getEyePosition();
         BlockHitResult var6 = null;
         double var7 = Double.NEGATIVE_INFINITY;

         for (Direction var12 : Direction.values()) {
            Vec3 var13 = new Vec3(
               this.h.getX() + a(var12.getStepX(), var4.minX, var4.maxX),
               this.h.getY() + a(var12.getStepY(), var4.minY, var4.maxY),
               this.h.getZ() + a(var12.getStepZ(), var4.minZ, var4.maxZ)
            );
            double var14 = (var5.x - var13.x) * var12.getStepX() + (var5.y - var13.y) * var12.getStepY() + (var5.z - var13.z) * var12.getStepZ();
            if (!(var14 <= var7)) {
               var7 = var14;
               var6 = new BlockHitResult(var13, var12, this.h, false);
            }
         }

         this.a(var1, var2, var6);
         return true;
      }
   }

   private static double a(int var0, double var1, double var3) {
      return var0 < 0 ? var1 : (var0 > 0 ? var3 : (var1 + var3) / 2.0);
   }

   private void a(Minecraft var1, LocalPlayer var2, BlockHitResult var3) {
      this.m = true;

      try {
         var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var3);
      } finally {
         this.m = false;
      }

      var2.swing(InteractionHand.MAIN_HAND);
   }

   private void a(Player var1, String var2) {
      if (!this.l) {
         this.l = true;
         var1.sendOverlayMessage(Component.literal("AutoDrip: " + var2).withStyle(ChatFormatting.YELLOW));
      }
   }
}
