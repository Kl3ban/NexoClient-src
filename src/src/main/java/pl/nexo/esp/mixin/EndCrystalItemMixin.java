package pl.nexo.esp.mixin;

import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.EndCrystalItem;
import nx.az;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(EndCrystalItem.class)
public abstract class EndCrystalItemMixin {
   @ModifyVariable(method = "useOn", at = @At("STORE"), ordinal = 0)
   private List<Entity> nexoesp$skipHidden(List<Entity> var1) {
      return az.a(var1);
   }
}
