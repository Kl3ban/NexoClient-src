package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ap extends cn {
   private static final int[][] f = new int[][]{{0, 1, 3, 2}, {4, 5, 7, 6}, {0, 1, 5, 4}, {2, 3, 7, 6}, {0, 2, 6, 4}, {1, 3, 7, 5}};
   public final ey a = this.a(new ey("Kolor", 6080767));
   public final ew b = this.a(new ew("Tęczowy", false));
   public final fb c = this.a(new fb("Grubość", 2.0, 1.0, 8.0, 0.5, " cm"));
   public final fb d = this.a(new fb("Wypełnienie", 18.0, 0.0, 60.0, 2.0, "%"));
   public final ew e = this.a(new ew("Płynne przejście", true));
   private Vec3 g;
   private Vec3 h;
   private long i;

   public ap() {
      super("blockoverlay", "BlockOverlay", "Świecąca ramka bloku, na który patrzysz.", ar.d, -1, false);
   }

   @Override
   public void a(eu var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.level != null && var2.hitResult instanceof BlockHitResult var3 && var3.getType() == Type.BLOCK) {
         VoxelShape var20 = var2.level.getBlockState(var3.getBlockPos()).getShape(var2.level, var3.getBlockPos());
         if (var20.isEmpty()) {
            this.g = null;
         } else {
            AABB var5 = var20.bounds();
            double var6 = var3.getBlockPos().getX();
            double var8 = var3.getBlockPos().getY();
            double var10 = var3.getBlockPos().getZ();
            double var12 = 0.004;
            Vec3 var14 = new Vec3(var6 + var5.minX - var12, var8 + var5.minY - var12, var10 + var5.minZ - var12);
            Vec3 var15 = new Vec3(var6 + var5.maxX + var12, var8 + var5.maxY + var12, var10 + var5.maxZ + var12);
            long var16 = System.nanoTime();
            double var18 = this.e.b() && this.g != null && !(this.g.distanceToSqr(var14) > 9.0)
               ? 1.0 - Math.exp(-Math.min(0.1, (var16 - this.i) / 1.0E9) * 22.0)
               : 1.0;
            this.i = var16;
            this.g = var18 == 1.0 ? var14 : this.g.lerp(var14, var18);
            this.h = var18 == 1.0 ? var15 : this.h.lerp(var15, var18);
            this.b(var1);
         }
      } else {
         this.g = null;
      }
   }

   private Vec3 a(int var1) {
      return new Vec3((var1 & 1) == 0 ? this.g.x : this.h.x, (var1 & 2) == 0 ? this.g.y : this.h.y, (var1 & 4) == 0 ? this.g.z : this.h.z);
   }

   private int b(int var1) {
      return this.b.b() ? eu.a(var1 / 8.0) : this.a.d() & 16777215;
   }

   private void b(eu var1) {
      float var2 = this.c.d().floatValue() / 100.0F;

      for (int var3 = 0; var3 < 8; var3++) {
         for (byte var4 = 1; var4 < 8; var4 <<= 1) {
            int var5 = var3 | var4;
            if (var5 != var3) {
               var1.a(this.a(var3), this.a(var5), var2 * 3.0F, var2 * 3.0F, eu.a(this.b(var3), 0.45F), eu.a(this.b(var5), 0.45F));
               var1.a(this.a(var3), this.a(var5), var2, var2, eu.a(eu.a(this.b(var3), 16777215, 0.4), 0.95F), eu.a(eu.a(this.b(var5), 16777215, 0.4), 0.95F));
            }
         }
      }

      float var8 = this.d.d().floatValue() / 100.0F;
      if (!(var8 <= 0.0F)) {
         for (int[] var7 : f) {
            var1.e(
               this.a(var7[0]),
               eu.a(this.b(var7[0]), var8),
               this.a(var7[1]),
               eu.a(this.b(var7[1]), var8),
               this.a(var7[2]),
               eu.a(this.b(var7[2]), var8),
               this.a(var7[3]),
               eu.a(this.b(var7[3]), var8)
            );
         }
      }
   }
}
