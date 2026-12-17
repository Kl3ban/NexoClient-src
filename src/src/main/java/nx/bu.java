package nx;

import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class bu extends cn {
   public final fb a = this.a(new fb("Szerokość", 150.0, 100.0, 300.0, 5.0, "%"));
   public final fb b = this.a(new fb("Wysokość", 120.0, 100.0, 300.0, 5.0, "%"));
   public final ew c = this.a(new ew("Tylko gracze", true));
   public final ew d = this.a(new ew("Przez bloki", true));
   public final ew e = this.a(new ew("Rysuj ramki", true));
   public final ey f = this.a(new ey("Kolor", 16777215));

   public bu() {
      super("hitboxes", "Hitboxes", "Większe hitboxy innych graczy: osobno szerokość i wysokość.", ar.a, -1, false);
   }

   private boolean a(Entity var1) {
      if (!(var1 instanceof LivingEntity var2 && var1 != Minecraft.getInstance().player)) {
         return false;
      } else if (!(var1 instanceof Player) && (this.c.b() || !(var1 instanceof Mob))) {
         return false;
      } else {
         return var2.isAlive() && !var1.isSpectator() && var1.isPickable() ? co.H == null || !co.H.a(var1) : false;
      }
   }

   private AABB a(AABB var1) {
      Vec3 var2 = var1.getCenter();
      double var3 = this.a.d() / 200.0;
      double var5 = this.b.d() / 200.0;
      double var7 = (var1.maxX - var1.minX) * var3;
      double var9 = (var1.maxY - var1.minY) * var5;
      double var11 = (var1.maxZ - var1.minZ) * var3;
      return new AABB(var2.x - var7, var2.y - var9, var2.z - var11, var2.x + var7, var2.y + var9, var2.z + var11);
   }

   public HitResult a(HitResult var1, Entity var2, float var3) {
      Minecraft var4 = Minecraft.getInstance();
      if (this.m() && var2 != null && var4.level != null && var4.player != null) {
         if (var1 instanceof EntityHitResult) {
            return var1;
         } else {
            Vec3 var5 = var2.getEyePosition(var3);
            Vec3 var6 = var2.getViewVector(var3);
            double var7 = var4.player.entityInteractionRange();
            Vec3 var9 = var5.add(var6.scale(var7));
            double var10 = var7 * var7;
            if (!this.d.b() && var1 != null && var1.getType() == Type.BLOCK) {
               var10 = Math.min(var10, var1.getLocation().distanceToSqr(var5));
            }

            Entity var12 = null;
            Vec3 var13 = null;

            for (Entity var15 : var4.level.entitiesForRendering()) {
               if (this.a(var15)) {
                  AABB var16 = this.a(var15.getBoundingBox().inflate(var15.getPickRadius()));
                  Vec3 var17;
                  if (var16.contains(var5)) {
                     if (var16.getCenter().subtract(var5).dot(var6) <= 0.0) {
                        continue;
                     }

                     var17 = var5;
                  } else {
                     Optional var18 = var16.clip(var5, var9);
                     if (var18.isEmpty()) {
                        continue;
                     }

                     var17 = (Vec3)var18.get();
                  }

                  double var20 = var17.distanceToSqr(var5);
                  if (!(var20 > var10)) {
                     var10 = var20;
                     var12 = var15;
                     var13 = var17;
                  }
               }
            }

            return (HitResult)(var12 == null ? var1 : new EntityHitResult(var12, var13));
         }
      } else {
         return var1;
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (this.e.b() && var3.level != null && var3.player != null) {
         int var4 = -1073741824 | this.f.d();

         for (Entity var6 : var3.level.entitiesForRendering()) {
            if (this.a(var6) && !(var6.distanceToSqr(var3.player) > 4096.0)) {
               Vec3 var7 = var6.getPosition(var2).subtract(var6.position());
               et.a(var1, this.a(var6.getBoundingBox().move(var7).inflate(var6.getPickRadius())), var4, et.a(1.5));
            }
         }
      }
   }
}
