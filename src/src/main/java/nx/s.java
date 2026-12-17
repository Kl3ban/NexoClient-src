package nx;

import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class s extends cn {
   private static final double[] m = new double[]{0.0, 0.25, 0.5, 0.75, 1.0};
   public final fb a = this.a(new fb("Siła", 5.0, 1.0, 10.0, 0.25, ""));
   public final fb b = this.a(new fb("Zasięg ciosu", 3.0, 2.5, 6.0, 0.1, " m"));
   public final fb c = this.a(new fb("Maks. kąt", 45.0, 10.0, 180.0, 5.0, "°"));
   public final ew d = this.a(new ew("Tylko z bronią", true));
   public final ew e = this.a(new ew("Tylko gdy trzymasz LPM", false));
   public final ew f = this.a(new ew("Pionowo", true));
   public final ew g = this.a(new ew("Wolny pion na celu", true));
   public final ew h = this.a(new ew("Gracze", true));
   public final ew i = this.a(new ew("Moby", false));
   public final ew j = this.a(new ew("Zwierzęta", false));
   public final ew k = this.a(new ew("Przez ściany", false));
   public final ew l = this.a(new ew("Pomijaj drużynę", true));
   private long n;
   private LivingEntity o;
   private Vec3 p;
   private Vec3 q;

   public s() {
      super("aimassist", "AimAssist", "Płynnie pomaga celować w najbliższy cel.", ar.a, -1, false);
   }

   public LivingEntity a() {
      return this.m() ? this.o : null;
   }

   @Override
   protected void b() {
      this.o = null;
      this.p = this.q = null;
      this.n = 0L;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null) {
         LivingEntity var3 = null;
         Vec3 var4 = null;
         double var5 = Double.MAX_VALUE;
         Vec3 var7 = var2.getEyePosition();

         for (Entity var9 : var1.level.entitiesForRendering()) {
            if (var9 instanceof LivingEntity var10 && this.a(var2, var10, var7)) {
               Vec3 var11 = var10.getBoundingBox().getCenter().subtract(var7).normalize();
               double var12 = Math.acos(Mth.clamp(var2.getViewVector(1.0F).dot(var11), -1.0, 1.0));
               if (!(var12 >= var5)) {
                  Vec3 var14 = this.a(var1, var2, var10, var7);
                  if (var14 != null) {
                     var5 = var12;
                     var3 = var10;
                     var4 = var14;
                  }
               }
            }
         }

         if (var3 != this.o) {
            this.q = null;
         }

         this.o = var3;
         this.p = var4;
      } else {
         this.b();
      }
   }

   private Vec3 a(Minecraft var1, LocalPlayer var2, LivingEntity var3, Vec3 var4) {
      AABB var5 = var3.getBoundingBox();

      for (double var6 = this.b.d(); var6 <= this.b.d() + 1.01; var6 += 0.5) {
         ArrayList var8 = new ArrayList();
         Vec3 var9 = Vec3.ZERO;

         for (double var13 : m) {
            for (double var18 : m) {
               for (double var23 : m) {
                  boolean var25 = var13 == 0.0 || var13 == 1.0 || var18 == 0.0 || var18 == 1.0 || var23 == 0.0 || var23 == 1.0;
                  if (var25 || var13 == 0.5 && var23 == 0.5) {
                     Vec3 var26 = new Vec3(var13, var18, var23);
                     Vec3 var27 = a(var5, var26);
                     if (!(var27.distanceToSqr(var4) > var6 * var6) && (this.k.b() || !a(var1, var2, var4, var27))) {
                        var8.add(var26);
                        var9 = var9.add(var26);
                     }
                  }
               }
            }
         }

         if (!var8.isEmpty()) {
            Vec3 var28 = new Vec3(var9.x / var8.size(), var9.y / var8.size(), var9.z / var8.size());
            double var29 = Mth.clamp((var4.y - var5.minY) / (var5.maxY - var5.minY), 0.15, 0.9);
            Vec3 var30 = new Vec3((0.5 + var28.x) / 2.0, (var29 + var28.y) / 2.0, (0.5 + var28.z) / 2.0);
            if (!this.k.b() && a(var1, var2, var4, a(var5, var30))) {
               Vec3 var14 = (Vec3)var8.get(0);

               for (Vec3 var32 : var8) {
                  if (var32.distanceToSqr(var28) < var14.distanceToSqr(var28)) {
                     var14 = var32;
                  }
               }

               return var14;
            }

            return var30;
         }
      }

      return null;
   }

   private static Vec3 a(AABB var0, Vec3 var1) {
      return new Vec3(var0.minX + (var0.maxX - var0.minX) * var1.x, var0.minY + (var0.maxY - var0.minY) * var1.y, var0.minZ + (var0.maxZ - var0.minZ) * var1.z);
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, Vec3 var2, Vec3 var3) {
      return var0.level.clip(new ClipContext(var2, var3, Block.COLLIDER, Fluid.NONE, var1)).getType() != Type.MISS;
   }

   @Override
   public void a(eu var1) {
      Minecraft var2 = Minecraft.getInstance();
      LocalPlayer var3 = var2.player;
      long var4 = System.nanoTime();
      float var6 = this.n == 0L ? 0.016666668F : Mth.clamp((float)(var4 - this.n) / 1.0E9F, 0.001F, 0.1F);
      if (var3 != null
         && this.o != null
         && this.p != null
         && var2.gui.screen() == null
         && this.o.isAlive()
         && !this.o.isRemoved()
         && !var3.isUsingItem()
         && (!this.e.b() || var2.options.keyAttack.isDown())
         && (!this.d.b() || a(var3))) {
         this.n = var4;
         Vec3 var7 = var3.getEyePosition(var1.x);
         AABB var8 = this.o.getBoundingBox().move(this.o.getPosition(var1.x).subtract(this.o.position()));
         Vec3 var9 = a(var8, this.p).subtract(var7);
         this.q = this.q == null ? var9 : this.q.lerp(var9, 1.0 - Math.exp(-var6 / 0.06));
         float var10 = (float)Math.toDegrees(Math.atan2(this.q.z, this.q.x)) - 90.0F;
         float var11 = (float)(-Math.toDegrees(Math.atan2(this.q.y, Math.hypot(this.q.x, this.q.z))));
         float var12 = Mth.wrapDegrees(var10 - var3.getYRot());
         float var13 = this.f.b() ? var11 - var3.getXRot() : 0.0F;
         if (!(Math.abs(var12) > this.c.d())) {
            if (this.g.b() && Math.abs(var12) < 8.0F && Math.abs(var13) <= 13.0F) {
               Vec3 var14 = var3.getViewVector(1.0F).scale(this.b.d() + 1.0);
               if (var8.contains(var7) || var8.clip(var7, var7.add(var14)).isPresent()) {
                  var13 = 0.0F;
               }
            }

            if (!(Math.hypot(var12, var13) < 0.35)) {
               double var20 = this.a.d() * 3.5;
               double var16 = var12 * (1.0 - Math.exp(-var20 * var6));
               double var18 = var13 * (1.0 - Math.exp(-var20 * 0.65 * var6));
               var3.turn(var16 / 0.15, var18 / 0.15);
            }
         }
      } else {
         this.n = 0L;
         this.q = null;
      }
   }

   private static boolean a(LocalPlayer var0) {
      String var1 = BuiltInRegistries.ITEM.getKey(var0.getMainHandItem().getItem()).getPath();
      return var1.endsWith("_sword") || var1.endsWith("_axe") || var1.endsWith("_spear") || var1.equals("mace") || var1.equals("trident");
   }

   private boolean a(LocalPlayer var1, LivingEntity var2, Vec3 var3) {
      if (var2 != var1 && var2.isAlive() && !var2.isRemoved() && !(var2.getHealth() <= 0.0F) && !var2.isInvisible()) {
         double var4 = this.b.d() + 1.0 + var1.getDeltaMovement().length() * 3.0;
         if (var2.getBoundingBox().distanceToSqr(var3) > var4 * var4) {
            return false;
         } else if (this.l.b() && var1.isAlliedTo(var2)) {
            return false;
         } else if (co.aL != null && co.aL.b(var2)) {
            return false;
         } else if (var2 instanceof Player var6) {
            return this.h.b() && !var6.isSpectator() && !var6.isCreative();
         } else {
            return var2 instanceof AgeableMob ? this.j.b() : this.i.b() && var2 instanceof Mob;
         }
      } else {
         return false;
      }
   }
}
