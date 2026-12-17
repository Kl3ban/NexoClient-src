package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class aj extends cn {
   public final fb a = this.a(new fb("Min. wysokość spadania", 1.5, 0.5, 10.0, 0.5, " m"));
   public final fb b = this.a(new fb("Zasięg", 3.0, 2.0, 4.5, 0.1, " m"));
   public final ew c = this.a(new ew("Gracze", true));
   public final ew d = this.a(new ew("Wrogie moby", false));
   public final ew e = this.a(new ew("Obróć się do celu", true));
   public final ew f = this.a(new ew("Wróć do slotu", true));
   private boolean h;
   private int i = -1;
   private int j;
   private static double k = Double.NaN;
   public int g;

   static void a(Player var0) {
      if (!var0.onGround() && !var0.isInWater() && !var0.isFallFlying() && !var0.getAbilities().flying && !var0.onClimbable()) {
         if (Double.isNaN(k) || var0.getY() > k) {
            k = var0.getY();
         }
      } else {
         k = var0.getY();
      }
   }

   static double b(Player var0) {
      return Double.isNaN(k) ? 0.0 : Math.max(0.0, k - var0.getY());
   }

   public aj() {
      super("automace", "AutoMace", "Spadając na przeciwnika, sam bierze buzdygan i uderza z całej wysokości upadku.", ar.a, -1, false);
   }

   @Override
   protected void b() {
      this.a(Minecraft.getInstance().player);
      this.h = false;
   }

   private void a(LocalPlayer var1) {
      if (this.i >= 0 && var1 != null) {
         var1.getInventory().setSelectedSlot(this.i);
      }

      this.i = -1;
      this.j = 0;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         if (this.j > 0 && --this.j == 0) {
            this.a(var2);
         }

         a((Player)var2);
         if (!var2.onGround() && !var2.isInWater() && !var2.isFallFlying() && !var2.getAbilities().flying) {
            if (!this.h && var1.gui.screen() == null && !(b(var2) < this.a.d()) && !(var2.getDeltaMovement().y >= 0.0)) {
               int var3 = bz.a(var1, Items.MACE);
               if (var3 >= 0) {
                  LivingEntity var4 = this.a(var1, var2);
                  if (var4 != null) {
                     if (this.e.b()) {
                        Vec3 var5 = var4.getBoundingBox().getCenter().subtract(var2.getEyePosition());
                        float var6 = (float)Math.toDegrees(Math.atan2(var5.z, var5.x)) - 90.0F;
                        float var7 = Mth.clamp((float)(-Math.toDegrees(Math.atan2(var5.y, Math.sqrt(var5.x * var5.x + var5.z * var5.z)))), -90.0F, 90.0F);
                        dg.a(var2, var6, var7, 180.0F);
                     }

                     int var8 = var2.getInventory().getSelectedSlot();
                     if (var8 != var3) {
                        if (this.i < 0) {
                           this.i = var8;
                        }

                        var2.getInventory().setSelectedSlot(var3);
                     }

                     var1.gameMode.attack(var2, var4);
                     var2.swing(InteractionHand.MAIN_HAND);
                     this.h = true;
                     this.g++;
                     if (this.f.b() && this.i >= 0) {
                        this.j = 2;
                     } else {
                        this.i = -1;
                     }
                  }
               }
            }
         } else {
            this.h = false;
         }
      }
   }

   private LivingEntity a(Minecraft var1, LocalPlayer var2) {
      Vec3 var3 = var2.getEyePosition();
      double var4 = this.b.d() * this.b.d();
      LivingEntity var6 = null;

      for (Entity var8 : var1.level.entitiesForRendering()) {
         if (var8 instanceof LivingEntity var9
            && var8 != var2
            && var9.isAlive()
            && !var8.isSpectator()
            && !(var8 instanceof Player var10 ? !this.c.b() || co.aL != null && co.aL.a((Entity)var10) : !this.d.b() || !(var8 instanceof Monster))
            && !(var8.getY() > var2.getY())) {
            double var12 = a(var3, var8.getBoundingBox());
            if (!(var12 > var4)) {
               var6 = var9;
               var4 = var12;
            }
         }
      }

      return var6;
   }

   private static double a(Vec3 var0, AABB var1) {
      double var2 = Mth.clamp(var0.x, var1.minX, var1.maxX);
      double var4 = Mth.clamp(var0.y, var1.minY, var1.maxY);
      double var6 = Mth.clamp(var0.z, var1.minZ, var1.maxZ);
      return var0.distanceToSqr(var2, var4, var6);
   }
}
