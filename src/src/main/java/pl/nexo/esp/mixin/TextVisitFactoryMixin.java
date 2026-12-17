package pl.nexo.esp.mixin;

import net.minecraft.util.StringDecomposer;
import nx.b;
import nx.co;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(StringDecomposer.class)
public abstract class TextVisitFactoryMixin {
   @ModifyVariable(
      method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private static String nexoesp$nameProtect(String var0) {
      var0 = b.a(var0);
      return co.aD != null && co.aD.m() ? co.aD.a(var0) : var0;
   }
}
