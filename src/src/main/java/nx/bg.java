package nx;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.DiodeBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.LiquidBlockContainer;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.RedStoneWireBlock;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.TripWireBlock;
import net.minecraft.world.level.block.TripWireHookBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class bg extends cn {
   private static final double[] d = new double[]{0.15, 0.85, 0.5, 0.3, 0.7};
   public final fb a = this.a(new fb("Opóźnienie", 0.0, 0.0, 10.0, 1.0, " t"));
   public final fb b = this.a(new fb("Zasięg wokół", 1.0, 0.0, 2.0, 1.0, " bl"));
   public final ew c = this.a(new ew("Nie wysyłaj kliknięcia do serwera", true));
   private final Deque<BlockPos> e = new ArrayDeque<>();
   private BlockPos f;
   private BlockHitResult g;
   private bg.b h = bg.b.a;
   private int i;
   private int j = -1;
   private int k = -1;
   private Item l;
   private boolean m;
   private boolean n;

   public bg() {
      super("errorkiller", "ErrorKiller", "Trzymasz blok i klikasz PPM na dźwignię/guzik: woda niszczy go, zabiera wodę i stawia twój blok.", ar.b, -1, false);
   }

   @Override
   protected void b() {
      this.e();
   }

   private void e() {
      this.e.clear();
      this.f = null;
      this.g = null;
      this.h = bg.b.a;
      this.i = 0;
      this.j = -1;
      this.k = -1;
      this.l = null;
   }

   private boolean f() {
      return this.f != null || !this.e.isEmpty();
   }

   public boolean d(Minecraft var1) {
      if (var1.player != null && var1.gameMode != null) {
         if (var1.hitResult instanceof BlockHitResult var2 && this.a(var1.player, InteractionHand.MAIN_HAND, var2)) {
            this.m = true;
            return true;
         } else {
            return this.m && var1.options.keyUse.isDown() && var1.player.getMainHandItem().getItem() instanceof BlockItem;
         }
      } else {
         return false;
      }
   }

   public boolean a(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (this.n || !this.m() || var4.level == null || var4.gui.screen() != null) {
         return false;
      } else if (var2 != InteractionHand.MAIN_HAND || var3 != var4.hitResult) {
         return false;
      } else if (this.f()) {
         return true;
      } else {
         ItemStack var5 = var1.getMainHandItem();
         if (var5.getItem() instanceof BlockItem var6 && !a(var6.getBlock().defaultBlockState())) {
            BlockPos var9 = a(var4.level, var3);
            if (var9 == null) {
               return false;
            } else {
               boolean var8 = this.c.b();
               if (e(var4) < 0) {
                  a(var1, var4.level.dimension() == Level.NETHER ? "w Netherze potrzebne wiadro lawy w hotbarze" : "brak wiadra z wodą/lawą w hotbarze");
                  return var8;
               } else if (b(var4, var1, var9) == null) {
                  a(var1, "nie widać ściany, na którą można wylać wiadro");
                  return var8;
               } else {
                  this.j = a(var1);
                  this.l = var6;
                  this.e.add(var9);
                  this.e.addAll(this.a(var4.level, var9));
                  this.a(var4, var1);
                  return true;
               }
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public void b(Minecraft var1) {
      if (!var1.options.keyUse.isDown()) {
         this.m = false;
      }

      if (this.f()) {
         LocalPlayer var2 = var1.player;
         if (var2 != null && var1.level != null && var1.gameMode != null && var2.isAlive()) {
            if (--this.i <= 0) {
               this.a(var1, var2);
            }
         } else {
            this.e();
         }
      }
   }

   private void a(Minecraft var1, LocalPlayer var2) {
      int var3 = this.a.d().intValue();

      boolean var4;
      do {
         if (this.f == null) {
            this.f = this.e.poll();
            this.h = bg.b.a;
            if (this.f == null) {
               this.e();
               return;
            }
         }
         var4 = switch (this.h) {
            case a -> this.b(var1, var2);
            case b -> this.c(var1, var2);
            case c -> this.d(var1, var2);
         };
         if (!this.f()) {
            this.e();
            return;
         }
      } while (!var4 || var3 <= 0);

      this.i = var3;
   }

   private boolean b(Minecraft var1, LocalPlayer var2) {
      BlockPos var3 = this.f;
      if (!a(var1.level.getBlockState(var3))) {
         this.f = null;
         return false;
      } else {
         this.k = e(var1);
         if (this.k < 0) {
            a(var2, "nie udało się zabrać cieczy – brak pełnego wiadra");
            this.e();
            return false;
         } else {
            bg.a var4 = b(var1, var2, var3);
            if (var4 == null) {
               this.f = null;
               return false;
            } else {
               this.a(var1, var2, this.k, var4);
               this.g = var4.c();
               if (a(var1.level.getBlockState(var3))) {
                  this.f = null;
               } else {
                  this.h = bg.b.b;
               }

               return true;
            }
         }
      }
   }

   private boolean c(Minecraft var1, LocalPlayer var2) {
      this.h = bg.b.c;
      if (!var1.level.getFluidState(this.f).isSource()) {
         return false;
      } else {
         int var3 = var2.getInventory().getItem(this.k).is(Items.BUCKET) ? this.k : bz.a(var1, Items.BUCKET);
         if (var3 < 0) {
            return false;
         } else {
            bg.a var4 = c(var1, var2, this.f);
            if (var4 == null) {
               return false;
            } else {
               this.a(var1, var2, var3, var4);
               return true;
            }
         }
      }
   }

   private boolean d(Minecraft var1, LocalPlayer var2) {
      BlockPos var3 = this.f;
      this.f = null;
      if (!var2.getInventory().getItem(this.j).is(this.l)) {
         this.e();
         return false;
      } else {
         BlockHitResult var4 = this.g != null && b(var1.level, this.g) ? this.g : a(var1, var2, var3);
         if (var4 == null) {
            a(var2, "nie ma o co zaczepić bloku");
            return false;
         } else {
            int var5 = a(var2);
            this.n = true;

            try {
               var2.getInventory().setSelectedSlot(this.j);
               var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var4);
               var2.swing(InteractionHand.MAIN_HAND);
            } finally {
               var2.getInventory().setSelectedSlot(var5);
               this.n = false;
            }

            return true;
         }
      }
   }

   private static BlockHitResult a(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      BlockHitResult var3 = null;
      double var4 = Double.MAX_VALUE;

      for (Direction var9 : Direction.values()) {
         Vec3 var10 = Vec3.atCenterOf(var2).add(var9.getStepX() * 0.5, var9.getStepY() * 0.5, var9.getStepZ() * 0.5);
         BlockHitResult var11 = new BlockHitResult(var10, var9.getOpposite(), var2.relative(var9), false);
         double var12 = var10.distanceToSqr(var1.getEyePosition());
         if (!(var12 >= var4) && b(var0.level, var11)) {
            var3 = var11;
            var4 = var12;
         }
      }

      return var3;
   }

   private void a(Minecraft var1, LocalPlayer var2, int var3, bg.a var4) {
      int var5 = a(var2);
      float var6 = var2.getYRot();
      float var7 = var2.getXRot();
      this.n = true;

      try {
         var2.getInventory().setSelectedSlot(var3);
         var2.setYRot(var4.a());
         var2.setXRot(var4.b());
         var1.gameMode.useItem(var2, InteractionHand.MAIN_HAND);
      } finally {
         var2.setYRot(var6);
         var2.setXRot(var7);
         var2.getInventory().setSelectedSlot(var5);
         this.n = false;
      }
   }

   private static BlockPos a(Level var0, BlockHitResult var1) {
      BlockPos var2 = var1.getBlockPos();
      BlockState var3 = var0.getBlockState(var2);
      if (a(var3)) {
         return var2.immutable();
      } else if (!var3.canBeReplaced() && b(var0, var1)) {
         BlockPos var4 = var2.relative(var1.getDirection());
         return a(var0.getBlockState(var4)) ? var4.immutable() : null;
      } else {
         return null;
      }
   }

   private List<BlockPos> a(Level var1, BlockPos var2) {
      ArrayList var3 = new ArrayList();
      int var4 = this.b.d().intValue();

      for (BlockPos var6 : BlockPos.betweenClosed(var2.offset(-var4, -var4, -var4), var2.offset(var4, var4, var4))) {
         if (!var6.equals(var2) && a(var1.getBlockState(var6))) {
            var3.add(var6.immutable());
         }
      }

      var3.sort(Comparator.comparingDouble(var1x -> var1x.distSqr(var2)));
      return var3;
   }

   private static boolean a(BlockState var0) {
      Block var1 = var0.getBlock();
      return var1 instanceof LeverBlock
         || var1 instanceof ButtonBlock
         || var1 instanceof BaseTorchBlock
         || var1 instanceof RedStoneWireBlock
         || var1 instanceof TripWireBlock
         || var1 instanceof TripWireHookBlock
         || var1 instanceof DiodeBlock;
   }

   private static boolean b(Level var0, BlockHitResult var1) {
      BlockPos var2 = var1.getBlockPos();
      BlockState var3 = var0.getBlockState(var2);
      Block var4 = var3.getBlock();
      return !var3.canBeReplaced()
         && !a(var3)
         && !var3.hasBlockEntity()
         && var3.getMenuProvider(var0, var2) == null
         && !(var4 instanceof DoorBlock)
         && !(var4 instanceof TrapDoorBlock)
         && !(var4 instanceof NoteBlock)
         && !(var4 instanceof RespawnAnchorBlock);
   }

   private static bg.a b(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      for (Direction var6 : Direction.values()) {
         BlockPos var7 = var2.relative(var6);
         BlockState var8 = var0.level.getBlockState(var7);
         if (!var8.getShape(var0.level, var7).isEmpty() && !(var8.getBlock() instanceof LiquidBlockContainer)) {
            for (double var12 : d) {
               for (double var17 : d) {
                  Vec3 var19 = switch (var6.getAxis()) {
                     case X -> new Vec3(var2.getX() + (var6.getStepX() > 0 ? 1 : 0), var2.getY() + var12, var2.getZ() + var17);
                     case Y -> new Vec3(var2.getX() + var12, var2.getY() + (var6.getStepY() > 0 ? 1 : 0), var2.getZ() + var17);
                     case Z -> new Vec3(var2.getX() + var12, var2.getY() + var17, var2.getZ() + (var6.getStepZ() > 0 ? 1 : 0));
                  };
                  bg.a var20 = a(var0, var1, var19, Fluid.NONE);
                  if (var20.c().getType() == Type.BLOCK && var20.c().getBlockPos().equals(var7) && var20.c().getDirection() == var6.getOpposite()) {
                     return var20;
                  }
               }
            }
         }
      }

      return null;
   }

   private static bg.a c(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      double[] var3 = new double[]{0.5, 0.15, 0.85};

      for (double var7 : var3) {
         for (double var12 : var3) {
            for (double var17 : var3) {
               bg.a var19 = a(var0, var1, new Vec3(var2.getX() + var7, var2.getY() + var12, var2.getZ() + var17), Fluid.SOURCE_ONLY);
               if (var19.c().getType() == Type.BLOCK && var19.c().getBlockPos().equals(var2)) {
                  return var19;
               }
            }
         }
      }

      return null;
   }

   private static bg.a a(Minecraft var0, LocalPlayer var1, Vec3 var2, Fluid var3) {
      Vec3 var4 = var1.getEyePosition();
      double var5 = var2.x - var4.x;
      double var7 = var2.y - var4.y;
      double var9 = var2.z - var4.z;
      float var11 = (float)(Math.toDegrees(Math.atan2(var9, var5)) - 90.0);
      var11 = var1.getYRot() + Mth.wrapDegrees(var11 - var1.getYRot());
      float var12 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var7, Math.sqrt(var5 * var5 + var9 * var9)))), -90.0F, 90.0F);
      Vec3 var13 = var4.add(Vec3.directionFromRotation(var12, var11).scale(var1.blockInteractionRange()));
      BlockHitResult var14 = var0.level.clip(new ClipContext(var4, var13, net.minecraft.world.level.ClipContext.Block.OUTLINE, var3, var1));
      return new bg.a(var11, var12, var14);
   }

   private static int e(Minecraft var0) {
      if (var0.level.dimension() != Level.NETHER) {
         int var1 = bz.a(var0, Items.WATER_BUCKET);
         if (var1 >= 0) {
            return var1;
         }
      }

      return bz.a(var0, Items.LAVA_BUCKET);
   }

   private static int a(LocalPlayer var0) {
      return var0.getInventory().getSelectedSlot();
   }

   private static void a(LocalPlayer var0, String var1) {
      Minecraft.getInstance().gui.hud.setOverlayMessage(Component.literal("ErrorKiller: " + var1).withStyle(ChatFormatting.YELLOW), false);
   }

   record a(float a, float b, BlockHitResult c) {
   }

   static enum b {
      a,
      b,
      c;
   }
}
