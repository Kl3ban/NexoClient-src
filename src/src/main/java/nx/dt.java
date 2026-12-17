package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Plane;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.HoneyBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.SculkSensorBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.TntBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class dt extends cn {
   public final fb a = this.a(new fb("Zasięg", 4.0, 2.0, 6.0, 0.5, " m"));
   public final fb b = this.a(new fb("Przerwa między seriami", 0.0, 0.0, 10.0, 1.0, " t"));
   public final fb c = this.a(new fb("Ataków na tick", 24.0, 1.0, 60.0, 1.0, ""));
   public final ew d = this.a(new ew("Niszcz wagony/obrazy/ramki", true));
   public final ew e = this.a(new ew("Niszcz bannery", true));
   public final ew f = this.a(new ew("Niszcz sculk sensory (motyka)", true));
   public final ew g = this.a(new ew("Niszcz bloki miodu", true));
   public final ew h = this.a(new ew("Niszcz tabliczki", true));
   public final ew i = this.a(new ew("Niszcz dźwignie i guziki", true));
   public final fb j = this.a(new fb("Przerwa między bannerami", 0.0, 0.0, 6.0, 1.0, " t"));
   public final ew k = this.a(new ew("Celuj kamerą", true));
   public final ew l = this.a(new ew("Pajęczyna pod nogami", true));
   public final ew m = this.a(new ew("Zamuruj tubę nad głową", true));
   public final ew n = this.a(new ew("Tylko gdy w pułapce", true));
   private static final double[] o = new double[]{0.5, 0.15, 0.85};
   private static final int p = 5;
   private final dt.a q = new dt.a("brak pajęczyny w hotbarze");
   private final dt.a r = new dt.a("brak pełnego bloku w hotbarze");
   private int s;
   private int t = -1;
   private BlockPos u;
   private int v;
   private final Map<BlockPos, Integer> w = new HashMap<>();
   private boolean E;
   private BlockPos F;
   private int G;
   private boolean H;
   private boolean I;
   private BlockHitResult J;

   public dt() {
      super(
         "trapescaper",
         "Trap Escaper",
         "W pułapce: pajęczyna pod nogi, blok nad głowę, potem niszczy bannery, sculk sensory, miód, tabliczki, dźwignie, guziki i byty wokół.",
         ar.a,
         -1,
         false
      );
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
   }

   private void d(Minecraft var1) {
      this.q.a();
      this.r.a();
      this.s = 0;
      this.f(var1);
      this.v = 0;
      this.w.clear();
      this.E = false;
      this.F = null;
      this.a(var1.player);
   }

   private void a(LocalPlayer var1) {
      if (this.t >= 0 && var1 != null) {
         var1.getInventory().setSelectedSlot(this.t);
      }

      this.t = -1;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         boolean var3 = this.a(var1.level, var2);
         if (var3) {
            this.F = var2.blockPosition();
            this.G = 0;
         } else if (this.n.b() && !this.b(var2)) {
            this.d(var1);
            return;
         }

         this.e(var1);
         boolean var4 = this.F != null && this.F.getX() == var2.blockPosition().getX() && this.F.getZ() == var2.blockPosition().getZ();
         if ((var4 || !this.n.b()) && this.a(var1, var2, var3)) {
            this.f(var1);
         } else {
            List var5 = this.d.b() ? this.d(var1, var2) : List.of();
            boolean var6 = this.f(var1, var2);
            if (!var6) {
               this.f(var1);
            }

            if (var5.isEmpty() && !var6 && this.v == 0) {
               this.a(var2);
               if (!var3) {
                  this.F = null;
               }
            } else {
               int var7 = var6 && this.u != null ? a(var2, var1.level.getBlockState(this.u)) : -1;
               if (var7 < 0 && !var6) {
                  var7 = c(var2);
               }

               if (var7 >= 0) {
                  this.a(var1, var2, var7);
               }

               if (var6) {
                  this.g(var1, var2);
               }

               if (this.s > 0) {
                  this.s--;
               } else {
                  if (this.a(var1, var2, var5)) {
                     this.s = this.b.d().intValue();
                  }
               }
            }
         }
      }
   }

   private void a(Minecraft var1, LocalPlayer var2, int var3) {
      int var4 = var2.getInventory().getSelectedSlot();
      if (var4 != var3) {
         if (this.t < 0) {
            this.t = var4;
         }

         var2.getInventory().setSelectedSlot(var3);
      }

      ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
   }

   private boolean a(Minecraft var1, LocalPlayer var2, boolean var3) {
      if (!var2.onGround() && Math.abs(var2.getDeltaMovement().y) > 0.12) {
         this.q.b = this.r.b = false;
         return false;
      } else {
         return this.l.b() && a(var1, var2, this.q, var3) && this.a(var1, var2, this.q, b(var1, var2), bz.a(var1, Items.COBWEB))
            ? true
            : this.m.b() && a(var1, var2, this.r, var3) && this.a(var1, var2, this.r, c(var1, var2), a(var1, var2));
      }
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, dt.a var2, boolean var3) {
      if (var2.c != null) {
         BlockPos var4 = var1.blockPosition();
         boolean var5 = var4.getX() != var2.d.getX() || var4.getZ() != var2.d.getZ() || Math.abs(var4.getY() - var2.d.getY()) > 1;
         if (var3 && var5) {
            var2.a();
         } else {
            if (++var2.e >= 40 || !var0.level.getBlockState(var2.c).canBeReplaced()) {
               return false;
            }

            var2.c = null;
            var2.f = 4;
         }
      }

      if (var2.f > 0) {
         var2.f--;
         return false;
      } else {
         return true;
      }
   }

   private boolean a(Minecraft var1, LocalPlayer var2, dt.a var3, BlockHitResult var4, int var5) {
      if (var4 == null) {
         var3.b = false;
         return false;
      } else if (var5 < 0) {
         var3.b = false;
         if (!var3.g) {
            MutableComponent var7 = Component.literal("TrapEscaper: " + var3.a).withStyle(ChatFormatting.YELLOW);
            var2.sendOverlayMessage(var7);
         }

         var3.g = true;
         return false;
      } else {
         this.a(var1, var2, var5);
         this.a(var2, var4.getLocation());
         if (!var3.b) {
            var3.b = true;
            return true;
         } else {
            var3.b = false;
            BlockPos var6 = var4.getBlockPos().relative(var4.getDirection());
            var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var4);
            var2.swing(InteractionHand.MAIN_HAND);
            if (var1.level.getBlockState(var6).canBeReplaced()) {
               var3.f = 4;
            } else {
               var3.c = var6;
               var3.d = var2.blockPosition();
               var3.e = 0;
            }

            return true;
         }
      }
   }

   private static BlockHitResult b(Minecraft var0, LocalPlayer var1) {
      BlockPos var2 = var1.blockPosition();
      return var0.level.getBlockState(var2).canBeReplaced() ? a(var0, var1, var2) : null;
   }

   private static BlockHitResult c(Minecraft var0, LocalPlayer var1) {
      BlockPos var2 = var1.blockPosition();
      int var3 = Mth.ceil(var1.getBoundingBox().maxY - 0.001);

      for (int var4 = var3; var4 <= var3 + 1; var4++) {
         BlockPos var5 = new BlockPos(var2.getX(), var4, var2.getZ());
         BlockState var6 = var0.level.getBlockState(var5);
         if (!var6.getCollisionShape(var0.level, var5).isEmpty()) {
            return null;
         }

         if (var6.canBeReplaced()) {
            BlockHitResult var7 = a(var0, var1, var5);
            if (var7 != null) {
               return var7;
            }
         }
      }

      return null;
   }

   static BlockHitResult a(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      for (Direction var6 : Direction.values()) {
         BlockPos var7 = var2.relative(var6);
         BlockState var8 = var0.level.getBlockState(var7);
         VoxelShape var9 = var8.getShape(var0.level, var7);
         if (!var9.isEmpty() && a(var0.level, var7, var8)) {
            AABB var10 = var9.bounds().move(var7);

            for (double var14 : o) {
               for (double var19 : o) {
                  Vec3 var21 = switch (var6) {
                     case WEST -> new Vec3(var10.maxX, a(var10.minY, var10.maxY, var14), a(var10.minZ, var10.maxZ, var19));
                     case EAST -> new Vec3(var10.minX, a(var10.minY, var10.maxY, var14), a(var10.minZ, var10.maxZ, var19));
                     case DOWN -> new Vec3(a(var10.minX, var10.maxX, var14), var10.maxY, a(var10.minZ, var10.maxZ, var19));
                     case UP -> new Vec3(a(var10.minX, var10.maxX, var14), var10.minY, a(var10.minZ, var10.maxZ, var19));
                     case NORTH -> new Vec3(a(var10.minX, var10.maxX, var14), a(var10.minY, var10.maxY, var19), var10.maxZ);
                     case SOUTH -> new Vec3(a(var10.minX, var10.maxX, var14), a(var10.minY, var10.maxY, var19), var10.minZ);
                  };
                  BlockHitResult var22 = a(var0, var1, var7, var21);
                  if (var22 != null && var22.getDirection() == var6.getOpposite()) {
                     return var22;
                  }
               }
            }
         }
      }

      return null;
   }

   static boolean a(Level var0, BlockPos var1, BlockState var2) {
      Block var3 = var2.getBlock();
      return var3 instanceof AbstractBannerBlock
         ? true
         : !var2.canBeReplaced()
            && !var2.hasBlockEntity()
            && var2.getMenuProvider(var0, var1) == null
            && !(var3 instanceof DoorBlock)
            && !(var3 instanceof TrapDoorBlock)
            && !(var3 instanceof FenceGateBlock)
            && !(var3 instanceof NoteBlock)
            && !(var3 instanceof LeverBlock)
            && !(var3 instanceof ButtonBlock);
   }

   private static double a(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static BlockHitResult a(Minecraft var0, LocalPlayer var1, BlockPos var2, Vec3 var3) {
      Vec3 var4 = var1.getEyePosition();
      Vec3 var5 = var3.subtract(var4);
      double var6 = var5.length();
      if (!(var6 < 1.0E-4) && !(var6 > var1.blockInteractionRange())) {
         Vec3 var8 = var4.add(var5.scale((var6 + 0.05) / var6));
         BlockHitResult var9 = var0.level.clip(new ClipContext(var4, var8, net.minecraft.world.level.ClipContext.Block.OUTLINE, Fluid.NONE, var1));
         if (var9.getType() != Type.BLOCK) {
            return null;
         } else if (var9.getBlockPos().equals(var2)) {
            return var9;
         } else if (!var0.level.getBlockState(var9.getBlockPos()).is(Blocks.COBWEB)) {
            return null;
         } else {
            BlockHitResult var10 = var0.level.clip(new ClipContext(var4, var8, net.minecraft.world.level.ClipContext.Block.COLLIDER, Fluid.NONE, var1));
            if (var10.getType() == Type.BLOCK && !var10.getBlockPos().equals(var2)) {
               return null;
            } else {
               VoxelShape var11 = var0.level.getBlockState(var2).getShape(var0.level, var2);
               return var11.clip(var4, var8, var2);
            }
         }
      } else {
         return null;
      }
   }

   private void a(LocalPlayer var1, Vec3 var2) {
      Vec3 var3 = var2.subtract(var1.getEyePosition());
      double var4 = Math.sqrt(var3.x * var3.x + var3.z * var3.z);
      float var6 = var4 < 0.01 ? var1.getYRot() : (float)Math.toDegrees(Math.atan2(var3.z, var3.x)) - 90.0F;
      float var7 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var3.y, var4))), -90.0F, 90.0F);
      if (this.k.b()) {
         var1.setYRot(var1.getYRot() + Mth.wrapDegrees(var6 - var1.getYRot()));
         var1.setXRot(var7);
      } else if (!dg.a()) {
         dg.a(var1, var6, var7, 180.0F);
      }
   }

   private boolean b(LocalPlayer var1) {
      if (this.F != null && ++this.G <= 160) {
         BlockPos var2 = var1.blockPosition();
         return Math.abs(var2.getX() - this.F.getX()) <= 1 && Math.abs(var2.getZ() - this.F.getZ()) <= 1 && Math.abs(var2.getY() - this.F.getY()) <= 3;
      } else {
         return false;
      }
   }

   private boolean a(Level var1, LocalPlayer var2) {
      BlockPos var3 = var2.blockPosition();

      for (Direction var5 : Plane.HORIZONTAL) {
         if (a(var1, var3.relative(var5)) || a(var1, var3.above().relative(var5))) {
            return false;
         }
      }

      return true;
   }

   private static boolean a(Level var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      return !(var2.getBlock() instanceof AbstractBannerBlock) && var2.getCollisionShape(var0, var1).isEmpty();
   }

   private List<Entity> d(Minecraft var1, LocalPlayer var2) {
      double var3 = this.a.d();
      ArrayList var5 = new ArrayList();

      for (Entity var7 : var1.level.getEntities(var2, var2.getBoundingBox().inflate(var3))) {
         if (a(var7) && var7.isAlive() && var2.distanceToSqr(var7) < var3 * var3) {
            var5.add(var7);
         }
      }

      var5.sort(Comparator.comparingDouble(var2::distanceToSqr));
      return var5;
   }

   private boolean a(Minecraft var1, LocalPlayer var2, List<Entity> var3) {
      int var4 = this.c.d().intValue();
      boolean var5 = false;

      for (Entity var7 : var3) {
         int var8 = var7 instanceof VehicleEntity ? 3 : (!(var7 instanceof ArmorStand) && !(var7 instanceof ItemFrame) ? 1 : 2);

         for (int var9 = 0; var9 < var8 && var4 > 0; var4--) {
            var1.gameMode.attack(var2, var7);
            var5 = true;
            var9++;
         }
      }

      if (var5) {
         var2.swing(InteractionHand.MAIN_HAND);
      }

      return var5;
   }

   private static boolean a(Entity var0) {
      return var0 instanceof VehicleEntity || var0 instanceof HangingEntity || var0 instanceof ArmorStand;
   }

   private BlockHitResult b(Minecraft var1, LocalPlayer var2, BlockPos var3) {
      BlockState var4 = var1.level.getBlockState(var3);
      if (!this.a(var4)) {
         return null;
      } else {
         VoxelShape var5 = var4.getShape(var1.level, var3);
         if (var5.isEmpty()) {
            return null;
         } else {
            AABB var6 = var5.bounds().move(var3);

            for (double var10 : o) {
               for (double var15 : o) {
                  for (double var20 : o) {
                     Vec3 var22 = new Vec3(a(var6.minX, var6.maxX, var10), a(var6.minY, var6.maxY, var15), a(var6.minZ, var6.maxZ, var20));
                     BlockHitResult var23 = a(var1, var2, var3, var22);
                     if (var23 != null) {
                        return var23;
                     }
                  }
               }
            }

            return null;
         }
      }
   }

   private BlockPos e(Minecraft var1, LocalPlayer var2) {
      int var3 = (int)Math.ceil(this.a.d());
      double var4 = this.a.d();
      BlockPos var6 = var2.blockPosition();
      Vec3 var7 = var2.getEyePosition();
      float var8 = dg.a(var2);
      BlockPos var9 = null;
      double var10 = Double.MAX_VALUE;

      for (BlockPos var13 : BlockPos.betweenClosed(var6.offset(-var3, -var3, -var3), var6.offset(var3, var3, var3))) {
         if (this.a(var1.level.getBlockState(var13))) {
            Vec3 var14 = Vec3.atCenterOf(var13).subtract(var7);
            double var15 = var14.length();
            if (!(var15 >= var4)) {
               double var17 = Math.abs(Mth.wrapDegrees((float)Math.toDegrees(Math.atan2(var14.z, var14.x)) - 90.0F - var8));
               double var19 = var15 + var17 / 180.0;
               if (!(var19 >= var10) && this.b(var1, var2, var13) != null) {
                  var9 = var13.immutable();
                  var10 = var19;
               }
            }
         }
      }

      return var9;
   }

   private boolean f(Minecraft var1, LocalPlayer var2) {
      BlockHitResult var3 = this.u == null ? null : this.b(var1, var2, this.u);
      this.I = var3 != null;
      if (var3 == null) {
         this.f(var1);
         BlockPos var4 = this.e(var1, var2);
         if (var4 == null) {
            if (this.v > 0) {
               this.v--;
            }

            return false;
         }

         this.u = var4;
         var3 = this.b(var1, var2, var4);
      }

      this.J = var3;
      this.a(var2, var3.getLocation());
      return true;
   }

   private void g(Minecraft var1, LocalPlayer var2) {
      if (this.v > 0) {
         this.v--;
      } else if (this.I) {
         BlockPos var3 = this.u;
         ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$setBlockBreakingCooldown(0);
         var1.gameMode.continueDestroyBlock(var3, this.J.getDirection());
         var2.swing(InteractionHand.MAIN_HAND);
         if (!this.a(var1.level.getBlockState(var3))) {
            this.w.put(var3, 0);
            this.v = Math.max(this.j.d().intValue(), this.E ? 5 : 0);
            this.u = this.e(var1, var2);
            if (this.u != null) {
               this.a(var2, this.b(var1, var2, this.u).getLocation());
            }
         }
      }
   }

   private void e(Minecraft var1) {
      this.w.entrySet().removeIf(var2 -> {
         if (this.a(var1.level.getBlockState(var2.getKey()))) {
            this.E = true;
            return true;
         } else {
            var2.setValue(var2.getValue() + 1);
            return var2.getValue() > 40;
         }
      });
   }

   public boolean e() {
      return this.u != null && !this.H && this.m();
   }

   private void f(Minecraft var1) {
      if (this.u != null && var1.gameMode != null && var1.player != null && var1.level != null) {
         this.H = true;

         try {
            var1.gameMode.stopDestroyBlock();
         } finally {
            this.H = false;
         }
      }

      this.u = null;
   }

   private boolean a(BlockState var1) {
      Block var2 = var1.getBlock();
      if (var2 instanceof AbstractBannerBlock) {
         return this.e.b();
      } else if (var2 instanceof SculkSensorBlock) {
         return this.f.b();
      } else if (var2 instanceof HoneyBlock) {
         return this.g.b();
      } else if (var2 instanceof SignBlock) {
         return this.h.b();
      } else {
         return !(var2 instanceof LeverBlock) && !(var2 instanceof ButtonBlock) ? false : this.i.b();
      }
   }

   private static int a(LocalPlayer var0, BlockState var1) {
      Block var2 = var1.getBlock();
      if (var2 instanceof SculkSensorBlock) {
         for (int var3 = 0; var3 < 9; var3++) {
            if (var0.getInventory().getItem(var3).is(ItemTags.HOES)) {
               return var3;
            }
         }

         return -1;
      } else {
         return !(var2 instanceof AbstractBannerBlock) && !(var2 instanceof SignBlock) ? -1 : c(var0);
      }
   }

   private static int c(LocalPlayer var0) {
      for (int var1 = 0; var1 < 9; var1++) {
         if (var0.getInventory().getItem(var1).getItem() instanceof AxeItem) {
            return var1;
         }
      }

      return -1;
   }

   static int a(Minecraft var0, LocalPlayer var1) {
      for (int var2 = 0; var2 < 9; var2++) {
         if (var1.getInventory().getItem(var2).getItem() instanceof BlockItem var3) {
            BlockState var5 = var3.getBlock().defaultBlockState();
            if (var5.isCollisionShapeFullBlock(var0.level, var1.blockPosition())
               && !var5.hasBlockEntity()
               && !(var3.getBlock() instanceof FallingBlock)
               && !(var3.getBlock() instanceof TntBlock)) {
               return var2;
            }
         }
      }

      return -1;
   }

   static final class a {
      final String a;
      boolean b;
      BlockPos c;
      BlockPos d;
      int e;
      int f;
      boolean g;

      a(String var1) {
         this.a = var1;
      }

      void a() {
         this.b = false;
         this.c = null;
         this.e = 0;
         this.f = 0;
         this.g = false;
      }
   }
}
