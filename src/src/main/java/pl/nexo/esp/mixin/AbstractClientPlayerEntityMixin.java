package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerSkin;
import nx.ax;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AbstractClientPlayer.class)
public abstract class AbstractClientPlayerEntityMixin {
   @Inject(method = "getSkin", at = @At("RETURN"), cancellable = true)
   private void nexoesp$skin(CallbackInfoReturnable<PlayerSkin> var1) {
      boolean var2 = this == Minecraft.getInstance().player;
      PlayerSkin var3 = (PlayerSkin)var1.getReturnValue();
      PlayerSkin var4 = var2 && co.aE != null ? co.aE.e() : null;
      if (var4 != null) {
         Texture var5 = co.aE.b.b() ? var4.cape() : var3.cape();
         var3 = new PlayerSkin(var4.body(), var5, var3.elytra(), var4.model(), var3.secure());
      }

      ax var6 = ax.a((Player)this);
      if (var6 != null && var6.i() != null) {
         var3 = new PlayerSkin(var3.body(), null, var3.elytra(), var3.model(), var3.secure());
      }

      if (var3 != var1.getReturnValue()) {
         var1.setReturnValue(var3);
      }
   }
}
