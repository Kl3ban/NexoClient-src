package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult.Type;
import pl.nexo.esp.mixin.MinecraftClientAccessor;

public class bl extends cn {
   public final fb a = this.a(new fb("Opóźnienie", 0.0, 0.0, 4.0, 1.0, " t"));
   public final ew b = this.a(new ew("Też przełączanie dźwigni", true));

   public bl() {
      super("fastlever", "FastLever", "Szybkie stawianie dźwigni (FastPlace tylko dla dźwigni).", ar.b, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null && var1.level != null) {
         if (this.a(var1, var1.player)) {
            MinecraftClientAccessor var2 = (MinecraftClientAccessor)var1;
            int var3 = this.a.d().intValue();
            if (var2.nexoesp$getItemUseCooldown() > var3) {
               var2.nexoesp$setItemUseCooldown(var3);
            }
         }
      }
   }

   boolean a(Minecraft var1, LocalPlayer var2) {
      ItemStack var3 = var2.getMainHandItem();
      ItemStack var4 = var2.getOffhandItem();
      if (var3.is(Items.LEVER)) {
         return true;
      } else {
         boolean var5 = var1.hitResult instanceof BlockHitResult var6 && var6.getType() == Type.BLOCK;
         if (!var5) {
            return false;
         } else {
            BlockHitResult var8 = (BlockHitResult)var1.hitResult;
            return this.b.b() && !var2.isShiftKeyDown() && var1.level.getBlockState(var8.getBlockPos()).is(Blocks.LEVER)
               ? true
               : var4.is(Items.LEVER) && (var3.isEmpty() || var3.is(ItemTags.SWORDS) || var3.is(Items.MACE));
         }
      }
   }
}
