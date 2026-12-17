package nx;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;

public final class bn {
   private static final int a = 40;
   private static final int b = 10;
   private static final List<bn.a> c = new ArrayList<>();
   private static int d;

   private bn() {
   }

   public static void a(ClientLevel var0, BlockPos var1, BlockState var2) {
      if (a()) {
         if (var2.getBlock() instanceof LiquidBlock) {
            FluidState var3 = var2.getFluidState();
            if (var3.isSource()) {
               boolean var4 = var3.is(FluidTags.LAVA);
               if (var4 || var3.is(FluidTags.WATER)) {
                  BlockState var5 = var0.getBlockState(var1);
                  if (!var5.getFluidState().isSource() || !var5.getFluidState().getType().isSame(var3.getType())) {
                     if (d <= 0) {
                        if (a(var0, Vec3.atCenterOf(var1), b())) {
                           BlockPos var6 = var1.immutable();
                           c.removeIf(var1x -> var1x.a().equals(var6));
                           c.add(new bn.a(var6, var4, new int[]{0}));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void a(ItemStack var0) {
      if (var0.is(Items.WATER_BUCKET) || var0.is(Items.LAVA_BUCKET)) {
         d = 10;
      }
   }

   public static void a(Minecraft var0) {
      if (d > 0) {
         d--;
      }

      if (var0.level != null && var0.player != null && !c.isEmpty()) {
         if (!a()) {
            c.clear();
         } else {
            Iterator var1 = c.iterator();

            while (var1.hasNext()) {
               bn.a var2 = (bn.a)var1.next();
               if (++var2.c()[0] <= 40 && a(var0.level, var2.a())) {
                  boolean var3 = false;
                  if (co.i.m() && co.i.a(var2.b())) {
                     int var4 = co.i.a(var0, var2.a());
                     if (var4 == 2) {
                        return;
                     }

                     var3 = var4 == 1;
                  }

                  if (!var3 && co.f.m() && co.f.a(var2.b())) {
                     var3 = co.f.a(var0, var2.a());
                  }

                  if (var3) {
                     var1.remove();
                     return;
                  }
               } else {
                  var1.remove();
               }
            }
         }
      } else {
         if (var0.level == null) {
            c.clear();
         }
      }
   }

   public static boolean a(ClientLevel var0, BlockPos var1) {
      BlockState var2 = var0.getBlockState(var1);
      return var2.getBlock() instanceof LiquidBlock && var2.getFluidState().isSource();
   }

   private static boolean a() {
      return co.i != null && (co.i.m() || co.f.m());
   }

   private static double b() {
      double var0 = 0.0;
      if (co.i.m()) {
         var0 = Math.max(var0, co.i.g.d());
      }

      if (co.f.m()) {
         var0 = Math.max(var0, co.f.d.d());
      }

      return var0;
   }

   public static boolean a(ClientLevel var0, Vec3 var1, double var2) {
      Minecraft var4 = Minecraft.getInstance();
      double var5 = var2 * var2;

      for (AbstractClientPlayer var8 : var0.players()) {
         if (var8 != var4.player
            && var8.getId() >= 0
            && !var8.isSpectator()
            && (co.aL == null || !co.aL.a((Entity)var8))
            && (var8.position().distanceToSqr(var1) <= var5 || var8.getEyePosition().distanceToSqr(var1) <= var5)) {
            return true;
         }
      }

      return false;
   }

   record a(BlockPos a, boolean b, int[] c) {
   }
}
