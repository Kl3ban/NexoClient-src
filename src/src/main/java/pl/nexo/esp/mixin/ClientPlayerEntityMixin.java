package pl.nexo.esp.mixin;

import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import nx.az;
import nx.co;
import nx.dg;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class ClientPlayerEntityMixin {
   @Inject(method = "tick", at = @At("HEAD"))
   private void nexoesp$rotationsBegin(CallbackInfo var1) {
      dg.c((LocalPlayer)this);
   }

   @Inject(method = "tick", at = @At("RETURN"))
   private void nexoesp$rotationsEnd(CallbackInfo var1) {
      dg.d((LocalPlayer)this);
   }

   @Inject(method = "moveTowardsClosestSpace", at = @At("HEAD"), cancellable = true)
   private void nexoesp$noBlockPush(double var1, double var3, CallbackInfo var5) {
      if (co.y != null && co.y.a((LocalPlayer)this)) {
         var5.cancel();
      }
   }

   @Inject(method = "sendPosition", at = @At("HEAD"), cancellable = true)
   private void nexoesp$airStuckPackets(CallbackInfo var1) {
      if (co.A != null && co.A.d()) {
         var1.cancel();
      }
   }

   @Inject(method = "raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;", at = @At("HEAD"), cancellable = true)
   private void nexoesp$freecamTarget(float var1, Entity var2, CallbackInfoReturnable<HitResult> var3) {
      if (co.I != null && co.I.f()) {
         LocalPlayer var4 = (LocalPlayer)this;
         double var5 = var4.blockInteractionRange();
         double var7 = var4.entityInteractionRange();
         Vec3 var9 = co.I.a(var1);
         Vec3 var10 = Vec3.directionFromRotation(co.I.h(), co.I.g());
         double var11 = Math.max(var5, var7);
         Vec3 var13 = var9.add(var10.scale(var11));
         BlockHitResult var14 = var2.level().clip(new ClipContext(var9, var13, Block.OUTLINE, Fluid.NONE, var2));
         double var15 = var14.getType() == Type.MISS ? var11 * var11 : var14.getLocation().distanceToSqr(var9);
         double var17 = Math.min(var7 * var7, var15);
         Vec3 var19 = var9.add(var10.scale(Math.sqrt(var17)));
         AABB var20 = new AABB(var9, var19).inflate(1.0);
         EntityHitResult var21 = ProjectileUtil.getEntityHitResult(
            var2,
            var9,
            var19,
            var20,
            var1x -> !var1x.isSpectator() && var1x.isPickable() && var1x != var2 && (co.H == null || !co.H.a(var1x)) && !az.a(var1x),
            var17
         );
         if (var21 != null) {
            var3.setReturnValue(var21);
         } else if (var14.getType() != Type.MISS && var15 <= var5 * var5) {
            var3.setReturnValue(var14);
         } else {
            var3.setReturnValue(BlockHitResult.miss(var13, Direction.getApproximateNearest(var10.x, var10.y, var10.z), BlockPos.containing(var13)));
         }
      }
   }

   @Inject(method = "raycastHitResult(FLnet/minecraft/world/entity/Entity;)Lnet/minecraft/world/phys/HitResult;", at = @At("RETURN"), cancellable = true)
   private void nexoesp$hitboxes(float var1, Entity var2, CallbackInfoReturnable<HitResult> var3) {
      if (co.J != null && co.J.m()) {
         HitResult var4 = (HitResult)var3.getReturnValue();
         HitResult var5 = co.J.a(var4, var2, var1);
         if (var5 != var4) {
            var3.setReturnValue(var5);
         }
      }
   }

   @ModifyArg(
      method = "pick(Lnet/minecraft/world/entity/Entity;DDF)Lnet/minecraft/world/phys/HitResult;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/projectile/ProjectileUtil;getEntityHitResult(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;D)Lnet/minecraft/world/phys/EntityHitResult;"
      ),
      index = 4
   )
   private static Predicate<Entity> nexoesp$skipHidden(Predicate<Entity> var0) {
      return var1 -> var0.test(var1) && (co.H == null || !co.H.a(var1)) && !az.a(var1);
   }
}
