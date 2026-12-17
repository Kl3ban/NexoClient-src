package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundRespawnPacket;
import net.minecraft.network.protocol.game.ClientboundSetActionBarTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ClientPlayNetworkHandlerMixin {
   @Inject(method = "handleMovePlayer", at = @At("HEAD"))
   private void nexoesp$teleport(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread() && co.C != null) {
         co.C.e();
      }
   }

   @Inject(method = "handleRespawn", at = @At("HEAD"))
   private void nexoesp$respawn(ClientboundRespawnPacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread() && co.C != null) {
         co.C.e();
      }
   }

   @Inject(method = "handleSetEntityMotion", at = @At("HEAD"))
   private void nexoesp$velocity(ClientboundSetEntityMotionPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && co.C != null && var3.player != null && var1.id() == var3.player.getId()) {
         co.C.f();
      }
   }

   @Inject(method = "handleExplosion", at = @At("HEAD"))
   private void nexoesp$explosion(ClientboundExplodePacket var1, CallbackInfo var2) {
      if (Minecraft.getInstance().isSameThread() && co.C != null) {
         co.C.f();
      }
   }

   @Inject(method = "handleEntityEvent", at = @At("HEAD"))
   private void nexoesp$handleEntityEvent(ClientboundEntityEventPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && var3.level != null) {
         co.a(var1.getEntity(var3.level), var1.getEventId());
      }
   }

   @Inject(method = "setTitleText", at = @At("HEAD"))
   private void nexoesp$setTitleText(ClientboundSetTitleTextPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && var3.level != null) {
         co.a(var1.text());
      }
   }

   @Inject(method = "setSubtitleText", at = @At("HEAD"))
   private void nexoesp$setSubtitleText(ClientboundSetSubtitleTextPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && var3.level != null) {
         co.a(var1.text());
      }
   }

   @Inject(method = "setActionBarText", at = @At("HEAD"))
   private void nexoesp$setActionBarText(ClientboundSetActionBarTextPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && var3.level != null) {
         co.a(var1.text());
      }
   }

   @Inject(method = "handleSystemChat", at = @At("HEAD"))
   private void nexoesp$handleSystemChat(ClientboundSystemChatPacket var1, CallbackInfo var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.isSameThread() && var3.level != null) {
         co.a(var1.content());
      }
   }
}
