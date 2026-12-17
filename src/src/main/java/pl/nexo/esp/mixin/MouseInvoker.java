package pl.nexo.esp.mixin;

import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MouseHandler.class)
public interface MouseInvoker {
   @Invoker("onMove")
   void nexoesp$move(long var1, double var3, double var5);
}
