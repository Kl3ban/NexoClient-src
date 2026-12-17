package pl.nexo.esp.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.font.FontManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Minecraft.class)
public interface MinecraftClientAccessor {
   @Accessor("rightClickDelay")
   int nexoesp$getItemUseCooldown();

   @Accessor("rightClickDelay")
   void nexoesp$setItemUseCooldown(int var1);

   @Accessor("fontManager")
   FontManager nexoesp$getFontManager();
}
