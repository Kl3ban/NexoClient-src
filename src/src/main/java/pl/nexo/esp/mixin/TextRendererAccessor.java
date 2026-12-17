package pl.nexo.esp.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.Provider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Font.class)
public interface TextRendererAccessor {
   @Accessor("provider")
   Provider nexoesp$getFonts();
}
