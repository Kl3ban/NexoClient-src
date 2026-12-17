package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RespawnAnchorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class v extends cn {
   public final ew a = this.a(new ew("Kotwica znika od razu", true));
   public final ew b = this.a(new ew("Sam ładuje i wysadza (PPM)", true));
   public final ew c = this.a(new ew("SafeAnchor (blok osłony)", true));
   public final fa d = this.a(new fa("Blok osłony", "Glowstone", "Glowstone", "Obsydian", "Dowolny"));
   public final ew e = this.a(new ew("Tylko z PPM", true));
   public final fb f = this.a(new fb("Przerwa między krokami", 1.0, 0.0, 5.0, 1.0, " t"));
   public final ew g = this.a(new ew("Wróć do slotu", true));
   private BlockPos k;
   private int l;
   private int m = -1;
   private BlockPos n;
   public int h;
   public int i;
   public int j;

   public v() {
      super(
         "anchoroptimizer",
         "AnchorOptimizer",
         "Wysadzona kotwica znika od razu, więc następną stawiasz bez czekania. Może też sam ładować i wysadzać kotwicę (SafeAnchor stawia blok osłony).",
         ar.a,
         -1,
         false
      );
      this.d.g = () -> this.b.b() && this.c.b();
      this.c.g = this.b::b;
      this.e.g = this.b::b;
      this.f.g = this.b::b;
      this.g.g = this.b::b;
   }

   @Override
   protected void b() {
      this.a(Minecraft.getInstance().player);
      this.n = null;
   }

   private static boolean a(ItemStack var0) {
      return var0.is(Items.GLOWSTONE);
   }

   public void a(LocalPlayer var1, InteractionHand var2, BlockHitResult var3) {
      this.n = null;
      Minecraft var4 = Minecraft.getInstance();
      if (this.m() && this.a.b() && var4.level != null && var2 == InteractionHand.MAIN_HAND) {
         BlockState var5 = var4.level.getBlockState(var3.getBlockPos());
         if (var5.is(Blocks.RESPAWN_ANCHOR)) {
            int var6 = var5.getValue(RespawnAnchorBlock.CHARGE);
            if (var6 != 0 && var4.level.dimension() != Level.NETHER) {
               boolean var7 = !var1.getMainHandItem().isEmpty() || !var1.getOffhandItem().isEmpty();
               if (!var1.isShiftKeyDown() || !var7) {
                  if (var6 >= 4 || !a(var1.getMainHandItem()) && !a(var1.getOffhandItem())) {
                     this.n = var3.getBlockPos().immutable();
                  }
               }
            }
         }
      }
   }

   public void d() {
      BlockPos var1 = this.n;
      this.n = null;
      Minecraft var2 = Minecraft.getInstance();
      if (var1 != null && var2.level != null && var2.level.getBlockState(var1).is(Blocks.RESPAWN_ANCHOR)) {
         var2.level.setBlock(var1, Blocks.AIR.defaultBlockState(), 11);
         this.j++;
      }
   }

   private void a(LocalPlayer var1) {
      if (this.g.b() && this.m >= 0 && var1 != null) {
         var1.getInventory().setSelectedSlot(this.m);
      }

      this.m = -1;
      this.k = null;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (this.b.b() && var2 != null && var1.level != null && var1.gameMode != null && var1.gui.screen() == null) {
         if (this.l > 0) {
            this.l--;
         } else {
            if (this.k == null || !var1.level.getBlockState(this.k).is(Blocks.RESPAWN_ANCHOR)) {
               if (this.k != null) {
                  this.a(var2);
               }

               if (this.e.b() && !var1.options.keyUse.isDown()) {
                  return;
               }

               if (!(var1.hitResult instanceof BlockHitResult var3) || var3.getType() != Type.BLOCK) {
                  return;
               }

               if (!var1.level.getBlockState(var3.getBlockPos()).is(Blocks.RESPAWN_ANCHOR)) {
                  return;
               }

               this.k = var3.getBlockPos();
            }

            if (!var2.isShiftKeyDown()) {
               BlockState var6 = var1.level.getBlockState(this.k);
               if (this.c.b() && this.a(var1, var2)) {
                  this.l = this.f.d().intValue();
               } else {
                  BlockHitResult var7 = new BlockHitResult(Vec3.atCenterOf(this.k).add(0.0, 0.5, 0.0), Direction.UP, this.k, false);
                  if (var6.getValue(RespawnAnchorBlock.CHARGE) == 0) {
                     int var5 = bz.a(var1, Items.GLOWSTONE);
                     if (var5 < 0) {
                        this.a(var2);
                        return;
                     }

                     this.a(var2, var5);
                     var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var7);
                     var2.swing(InteractionHand.MAIN_HAND);
                  } else {
                     int var8 = this.d(var1);
                     if (var8 < 0) {
                        this.a(var2);
                        return;
                     }

                     this.a(var2, var8);
                     var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var7);
                     var2.swing(InteractionHand.MAIN_HAND);
                     this.h++;
                     this.a(var2);
                  }

                  this.l = this.f.d().intValue();
               }
            }
         }
      }
   }

   private void a(LocalPlayer var1, int var2) {
      if (this.m < 0) {
         this.m = var1.getInventory().getSelectedSlot();
      }

      var1.getInventory().setSelectedSlot(var2);
   }

   private int d(Minecraft var1) {
      int var2 = this.m >= 0 ? this.m : var1.player.getInventory().getSelectedSlot();
      if (!var1.player.getInventory().getItem(var2).is(Items.GLOWSTONE)) {
         return var2;
      } else {
         for (int var3 = 0; var3 < 9; var3++) {
            if (!var1.player.getInventory().getItem(var3).is(Items.GLOWSTONE)) {
               return var3;
            }
         }

         return -1;
      }
   }

   private boolean a(Minecraft var1, LocalPlayer var2) {
      double var3 = var2.getX() - (this.k.getX() + 0.5);
      double var5 = var2.getZ() - (this.k.getZ() + 0.5);
      Direction var7 = Math.abs(var3) > Math.abs(var5) ? (var3 > 0.0 ? Direction.EAST : Direction.WEST) : (var5 > 0.0 ? Direction.SOUTH : Direction.NORTH);
      BlockPos var8 = this.k.relative(var7);
      if (!var1.level.getBlockState(var8).canBeReplaced()) {
         return false;
      } else if (new AABB(var8).intersects(var2.getBoundingBox())) {
         return false;
      } else {
         BlockPos var9 = var8.below();
         if (var1.level.getBlockState(var9).canBeReplaced()) {
            return false;
         } else {
            int var10 = this.e(var1);
            if (var10 < 0) {
               return false;
            } else {
               this.a(var2, var10);
               BlockHitResult var11 = new BlockHitResult(Vec3.atCenterOf(var9).add(0.0, 0.5, 0.0), Direction.UP, var9, false);
               var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var11);
               var2.swing(InteractionHand.MAIN_HAND);
               this.i++;
               return true;
            }
         }
      }
   }

   private int e(Minecraft var1) {
      if (this.d.a("Glowstone")) {
         return bz.a(var1, Items.GLOWSTONE);
      } else if (this.d.a("Obsydian")) {
         return bz.a(var1, Items.OBSIDIAN);
      } else {
         for (int var2 = 0; var2 < 9; var2++) {
            ItemStack var3 = var1.player.getInventory().getItem(var2);
            if (var3.getItem() instanceof BlockItem var4
               && !var3.is(Items.RESPAWN_ANCHOR)
               && var4.getBlock().defaultBlockState().isCollisionShapeFullBlock(var1.level, BlockPos.ZERO)) {
               return var2;
            }
         }

         return -1;
      }
   }
}
