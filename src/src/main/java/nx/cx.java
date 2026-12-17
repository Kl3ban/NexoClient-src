package nx;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class cx extends cn {
   private static final String o = "Wszystko";
   private static final String p = "Tylko rudy";
   private static final String q = "Tylko wybrane";
   private static final float r = 0.7F;
   public final fa a = this.a(new fa("Co kopać", "Wszystko", "Wszystko", "Tylko rudy", "Tylko wybrane"));
   public final ev b = this.a(new ev("Wybrane bloki"));
   public final ew c = this.a(new ew("LPM dodaje blok do listy", false));
   public final fb d = this.a(new fb("Zasięg", 4.5, 2.0, 6.0, 0.5, " m"));
   public final fb e = this.a(new fb("Wysokość", 5.0, 1.0, 8.0, 1.0, ""));
   public final fb f = this.a(new fb("Głębokość pod nogami", 0.0, 0.0, 5.0, 1.0, ""));
   public final fb g = this.a(new fb("Bloków na tick", 4.0, 1.0, 20.0, 1.0, ""));
   public final ew h = this.a(new ew("Szybkie kopanie", true));
   public final ew i = this.a(new ew("Najpierw rudy", true));
   public final ew j = this.a(new ew("Dobieraj narzędzie", true));
   public final ew k = this.a(new ew("Cichy obrót", true));
   public final ew l = this.a(new ew("Omijaj skrzynie", true));
   public final ew m = this.a(new ew("Podświetl blok", true));
   public final ey n = this.a(new ey("Kolor", 16735354));
   private BlockPos s;
   private final Set<Block> t = new HashSet<>();
   private boolean u;
   private int v = -1;
   private boolean w;

   public cx() {
      super("nuker", "Nuker", "Sam kopie bloki wokół ciebie: wszystko, rudy albo tylko wybrane bloki.", ar.b, -1, false);
   }

   @Override
   public boolean a_() {
      return false;
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
   }

   public boolean e() {
      return this.s != null && !this.w && this.m();
   }

   private void d(Minecraft var1) {
      if (this.s != null && var1.gameMode != null && var1.player != null) {
         this.w = true;

         try {
            var1.gameMode.stopDestroyBlock();
         } finally {
            this.w = false;
         }
      }

      this.s = null;
      if (this.v >= 0 && var1.player != null) {
         var1.player.getInventory().setSelectedSlot(this.v);
      }

      this.v = -1;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 == null || var1.level == null || var1.gameMode == null) {
         this.s = null;
      } else if (var1.options.keyAttack.isDown() && var1.gui.screen() == null) {
         if (this.c.b() && !this.u && var1.hitResult instanceof BlockHitResult var12) {
            BlockState var15 = var1.level.getBlockState(var12.getBlockPos());
            if (!var15.isAir() && this.b.c(BuiltInRegistries.BLOCK.getKey(var15.getBlock()).toString())) {
               nx.a.b();
            }
         }

         this.u = true;
         this.d(var1);
      } else {
         this.u = false;
         this.t.clear();

         for (String var4 : this.b.d()) {
            Identifier var5 = Identifier.tryParse(var4);
            if (var5 != null) {
               this.t.add(BuiltInRegistries.BLOCK.getValue(var5));
            }
         }

         if (!var2.isSpectator() && var2.isAlive() && !var2.isUsingItem()) {
            ClientPlayerInteractionManagerAccessor var11 = (ClientPlayerInteractionManagerAccessor)var1.gameMode;
            HashSet var13 = new HashSet();

            for (int var16 = this.g.d().intValue(); var16 > 0; var16--) {
               if (this.s == null || var13.contains(this.s) || !this.b(var1, var2, this.s)) {
                  this.s = this.a(var1, var2, var13);
               }

               if (this.s == null) {
                  this.d(var1);
                  return;
               }

               BlockState var6 = var1.level.getBlockState(this.s);
               if (this.j.b() && !var2.isCreative()) {
                  this.a(var2, var6);
               }

               var11.nexoesp$syncSelectedSlot();
               if (this.k.b() && var13.isEmpty() && !dg.a()) {
                  a(var2, this.s);
               }

               Direction var7 = a(var1, var2, this.s);
               var11.nexoesp$setBlockBreakingCooldown(0);
               float var8 = var6.getDestroyProgress(var2, var1.level, this.s);
               boolean var9 = var2.isCreative() || var8 >= 1.0F;
               if (this.h.b() && !var9) {
                  if (var8 >= 0.7F) {
                     var1.gameMode.startDestroyBlock(this.s, var7);
                  }

                  boolean var10 = var8 >= 0.7F || var11.nexoesp$getBreakingProgress() >= 0.7F;
                  if (var10 && this.s.equals(var11.nexoesp$getBreakingPos())) {
                     var11.nexoesp$setBreakingProgress(1.0F);
                  }
               }

               if (var9) {
                  var1.gameMode.startDestroyBlock(this.s, var7);
               } else {
                  var1.gameMode.continueDestroyBlock(this.s, var7);
               }

               if (var13.isEmpty()) {
                  var2.swing(InteractionHand.MAIN_HAND);
               }

               if (!var9 && !var1.level.getBlockState(this.s).isAir()) {
                  return;
               }

               var13.add(this.s);
            }
         } else {
            this.d(var1);
         }
      }
   }

   private static void a(LocalPlayer var0, BlockPos var1) {
      Vec3 var2 = Vec3.atCenterOf(var1).subtract(var0.getEyePosition());
      double var3 = Math.sqrt(var2.x * var2.x + var2.z * var2.z);
      dg.a(var0, (float)Math.toDegrees(Math.atan2(var2.z, var2.x)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var2.y, var3))), 180.0F);
   }

   private static Direction a(Minecraft var0, LocalPlayer var1, BlockPos var2) {
      Vec3 var3 = var1.getEyePosition().subtract(Vec3.atCenterOf(var2));
      Direction var4 = Direction.UP;
      double var5 = -1.0E9;

      for (Direction var10 : Direction.values()) {
         double var11 = var3.x * var10.getStepX() + var3.y * var10.getStepY() + var3.z * var10.getStepZ();
         if (var11 > 0.5 && var0.level.getBlockState(var2.relative(var10)).isAir()) {
            var11 += 100.0;
         }

         if (var11 > var5) {
            var5 = var11;
            var4 = var10;
         }
      }

      return var4;
   }

   private BlockPos a(Minecraft var1, LocalPlayer var2, Set<BlockPos> var3) {
      int var4 = (int)Math.ceil(this.d.d());
      BlockPos var5 = var2.blockPosition();
      Vec3 var6 = var2.getEyePosition();
      BlockPos var7 = null;
      double var8 = Double.MAX_VALUE;

      for (int var10 = -this.f.d().intValue(); var10 < this.e.d().intValue(); var10++) {
         for (int var11 = -var4; var11 <= var4; var11++) {
            for (int var12 = -var4; var12 <= var4; var12++) {
               BlockPos var13 = var5.offset(var11, var10, var12);
               if (!var3.contains(var13) && this.b(var1, var2, var13)) {
                  double var14 = var6.distanceToSqr(Vec3.atCenterOf(var13));
                  if (this.i.b() && a(var1.level.getBlockState(var13).getBlock())) {
                     var14 -= 1000.0;
                  }

                  if (var14 < var8) {
                     var8 = var14;
                     var7 = var13;
                  }
               }
            }
         }
      }

      return var7;
   }

   private boolean b(Minecraft var1, LocalPlayer var2, BlockPos var3) {
      BlockState var4 = var1.level.getBlockState(var3);
      if (!var4.isAir() && !(var4.getDestroySpeed(var1.level, var3) < 0.0F) && !var4.getShape(var1.level, var3).isEmpty()) {
         int var5 = var3.getY() - var2.blockPosition().getY();
         if (var5 >= -this.f.d().intValue() && var5 < this.e.d().intValue()) {
            if (new AABB(var3).distanceToSqr(var2.getEyePosition()) > this.d.d() * this.d.d()) {
               return false;
            } else if (this.l.b() && var1.level.getBlockEntity(var3) != null) {
               return false;
            } else if (this.a.a("Tylko rudy")) {
               return a(var4.getBlock());
            } else {
               return this.a.a("Tylko wybrane") ? this.t.contains(var4.getBlock()) : true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean a(Block var0) {
      String var1 = BuiltInRegistries.BLOCK.getKey(var0).getPath();
      return var1.endsWith("_ore") || var1.equals("ancient_debris");
   }

   private void a(LocalPlayer var1, BlockState var2) {
      int var3 = var1.getInventory().getSelectedSlot();
      int var4 = var3;
      float var5 = a(var1.getInventory().getItem(var3), var2);

      for (int var6 = 0; var6 < 9; var6++) {
         float var7 = a(var1.getInventory().getItem(var6), var2);
         if (var7 > var5) {
            var5 = var7;
            var4 = var6;
         }
      }

      if (var4 != var3) {
         if (this.v < 0) {
            this.v = var3;
         }

         var1.getInventory().setSelectedSlot(var4);
      }
   }

   private static float a(ItemStack var0, BlockState var1) {
      return var0.isDamageableItem() && var0.getMaxDamage() - var0.getDamageValue() < 10 ? 0.0F : var0.getDestroySpeed(var1);
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (this.m.b() && this.s != null && var3.level != null && var3.gameMode != null) {
         float var4 = Math.min(1.0F, ((ClientPlayerInteractionManagerAccessor)var3.gameMode).nexoesp$getBreakingProgress());
         et.a(var1, new AABB(this.s).deflate(var4 * 0.35), 0xFF000000 | this.n.d(), et.a(2.0));
      }
   }
}
