package pl.nexo.esp.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import nx.co;
import nx.eh;
import nx.eu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemInHandRenderer.class)
public abstract class HeldItemRendererMixin {
   @Inject(method = "submitArmWithItem", at = @At("HEAD"))
   private void nexoesp$handFxBegin(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      if (co.aa != null) {
         co.aa.a(var8.last().pose());
      }
   }

   @Inject(method = "submitArmWithItem", at = @At("TAIL"))
   private void nexoesp$handFxEnd(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      eh.a(0, 0.0);
      if (co.aa != null && co.aa.m()) {
         co.aa
            .a(
               (var1x, var2x) -> var9.order(1).submitCustomGeometry(new PoseStack(), eu.a(var1x), (var1xx, var2xx) -> var2x.accept(var2xx)),
               var4 == InteractionHand.MAIN_HAND,
               var5
            );
      }
   }

   @Inject(
      method = "submitArmWithItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/ItemInHandRenderer;renderItem(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemDisplayContext;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V"
      )
   )
   private void nexoesp$viewModel(
      AbstractClientPlayer var1,
      float var2,
      float var3,
      InteractionHand var4,
      float var5,
      ItemStack var6,
      float var7,
      PoseStack var8,
      SubmitNodeCollector var9,
      int var10,
      CallbackInfo var11
   ) {
      HumanoidArm var12 = var4 == InteractionHand.MAIN_HAND ? var1.getMainArm() : var1.getMainArm().getOpposite();
      if (co.N != null && co.N.m()) {
         co.N.a(var8, var12, var6);
      }

      if (co.aa != null) {
         co.aa.a(var8, var8.last().pose(), var12, var4 == InteractionHand.MAIN_HAND, var6.isEmpty());
      }

      if (co.ab != null) {
         co.ab.a(var4 == InteractionHand.MAIN_HAND, var6.isEmpty());
      }
   }

   @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
   private void nexoesp$swing(float var1, PoseStack var2, int var3, HumanoidArm var4, CallbackInfo var5) {
      if (co.o != null && co.o.e()) {
         co.o.a(var2, var3, var1);
         var5.cancel();
      }
   }

   @ModifyArg(
      method = "renderItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/item/ItemStackRenderState;submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;III)V"
      ),
      index = 4
   )
   private int nexoesp$handFireMask(int var1) {
      return eh.a(var1);
   }
}
