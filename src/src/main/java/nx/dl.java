package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

public class dl extends cn {
   public final fb a = this.a(new fb("Zasięg (chunki)", 6.0, 1.0, 12.0, 1.0, ""));
   public final ew b = this.a(new ew("Skrzynie", true));
   public final ey c = this.a(new ey("Kolor skrzyń", 16752688));
   public final ew d = this.a(new ew("Enderchesty", true));
   public final ey e = this.a(new ey("Kolor enderchestów", 10502399));
   public final ew f = this.a(new ew("Shulkery", true));
   public final ey g = this.a(new ey("Kolor shulkerów", 16736448));
   public final ew h = this.a(new ew("Beczki", true));
   public final ey i = this.a(new ey("Kolor beczek", 12615744));
   public final ew j = this.a(new ew("Piece / hoppery / dozowniki", false));
   public final ey k = this.a(new ey("Kolor innych", 9474192));
   private List<dl.a> l = List.of();
   private int m;

   public dl() {
      super("storageesp", "StorageESP", "Ramki wokół skrzyń i pojemników.", ar.d, -1, false);
   }

   @Override
   protected void c() {
      this.m = 0;
   }

   @Override
   protected void b() {
      this.l = List.of();
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         if (this.m-- <= 0) {
            this.m = 10;
            this.l = this.a(var1.level, var1.player.blockPosition());
         }
      }
   }

   private List<dl.a> a(ClientLevel var1, BlockPos var2) {
      ArrayList var3 = new ArrayList();
      int var4 = this.a.d().intValue();
      int var5 = var2.getX() >> 4;
      int var6 = var2.getZ() >> 4;

      for (int var7 = var5 - var4; var7 <= var5 + var4; var7++) {
         for (int var8 = var6 - var4; var8 <= var6 + var4; var8++) {
            if (var1.hasChunk(var7, var8)) {
               for (BlockEntity var10 : var1.getChunk(var7, var8).getBlockEntities().values()) {
                  int var11 = this.a(var10);
                  if (var11 >= 0) {
                     BlockPos var12 = var10.getBlockPos();
                     BlockState var13 = var1.getBlockState(var12);
                     VoxelShape var14 = var13.getShape(var1, var12);
                     AABB var15 = var14.isEmpty() ? new AABB(var12) : var14.bounds().move(var12);
                     var3.add(new dl.a(var15, var11));
                  }
               }
            }
         }
      }

      return var3;
   }

   private int a(BlockEntity var1) {
      if (var1 instanceof ChestBlockEntity) {
         return this.b.b() ? this.c.d() : -1;
      } else if (var1 instanceof EnderChestBlockEntity) {
         return this.d.b() ? this.e.d() : -1;
      } else if (var1 instanceof ShulkerBoxBlockEntity) {
         return this.f.b() ? this.g.d() : -1;
      } else if (var1 instanceof BarrelBlockEntity) {
         return this.h.b() ? this.i.d() : -1;
      } else if (!(var1 instanceof AbstractFurnaceBlockEntity) && !(var1 instanceof HopperBlockEntity) && !(var1 instanceof DispenserBlockEntity)) {
         return -1;
      } else {
         return this.j.b() ? this.k.d() : -1;
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      float var3 = et.a(1.5);

      for (dl.a var5 : this.l) {
         et.a(var1, var5.a(), 0xFF000000 | var5.b(), var3);
      }
   }

   record a(AABB a, int b) {
   }
}
