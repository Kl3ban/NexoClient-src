package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
   @Shadow
   private int noJumpDelay;

   @Inject(method = "aiStep", at = @At("HEAD"))
   private void nexoesp$noJumpDelay(CallbackInfo var1) {
      if (co.z != null && co.z.a((LivingEntity)this)) {
         this.noJumpDelay = 0;
      }
   }

   @Inject(method = "isPushable", at = @At("HEAD"), cancellable = true)
   private void nexoesp$noEntityPush(CallbackInfoReturnable<Boolean> var1) {
      if (co.y != null && co.y.b((LivingEntity)this)) {
         var1.setReturnValue(false);
      }
   }

   @Inject(method = "onSyncedDataUpdated(Lnet/minecraft/network/syncher/EntityDataAccessor;)V", at = @At("TAIL"))
   private void nexoesp$health(EntityDataAccessor<?> var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      LivingEntity var4 = (LivingEntity)this;
      if (var3 != null && var3.isSameThread() && var4.level() == var3.level && var4.getHealth() <= 0.0F) {
         co.a(var4);
      }
   }

   @Inject(method = "getCurrentSwingDuration", at = @At("RETURN"), cancellable = true)
   private void nexoesp$swingDuration(CallbackInfoReturnable<Integer> var1) {
      if (co.o != null) {
         var1.setReturnValue(co.o.a((LivingEntity)this, (Integer)var1.getReturnValue()));
      }
   }

   @Inject(method = "hasEffect", at = @At("HEAD"), cancellable = true)
   private void nexoesp$noBadEffect(Holder<MobEffect> var1, CallbackInfoReturnable<Boolean> var2) {
      if (this instanceof LocalPlayer && co.ad != null && co.ad.a(var1)) {
         var2.setReturnValue(false);
      }
   }

   @Inject(method = "getEffect", at = @At("HEAD"), cancellable = true)
   private void nexoesp$noBadEffectInstance(Holder<MobEffect> var1, CallbackInfoReturnable<MobEffectInstance> var2) {
      if (this instanceof LocalPlayer && co.ad != null && co.ad.a(var1)) {
         var2.setReturnValue(null);
      }
   }
}
