package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class am extends cn {
   public final ew a = this.a(new ew("Wróć do slotu", true));
   public final ew b = this.a(new ew("Chroń prawie zepsute", true));
   private int c = -1;

   public am() {
      super("autotool", "AutoTool", "Wybiera najlepsze narzędzie do kopanego bloku.", ar.b, -1, false);
   }

   @Override
   protected void b() {
      this.c = -1;
   }

   @Override
   public void b(Minecraft var1) {
      if (var1.player != null && var1.level != null) {
         boolean var2 = var1.gui.screen() == null
            && var1.options.keyAttack.isDown()
            && var1.hitResult instanceof BlockHitResult var3
            && !var1.level.getBlockState(var3.getBlockPos()).isAir();
         if (!var2) {
            if (this.c >= 0 && this.a.b()) {
               var1.player.getInventory().setSelectedSlot(this.c);
            }

            this.c = -1;
         } else {
            BlockState var9 = var1.level.getBlockState(((BlockHitResult)var1.hitResult).getBlockPos());
            int var10 = var1.player.getInventory().getSelectedSlot();
            int var5 = var10;
            float var6 = this.a(var1.player.getInventory().getItem(var10), var9);

            for (int var7 = 0; var7 < 9; var7++) {
               float var8 = this.a(var1.player.getInventory().getItem(var7), var9);
               if (var8 > var6) {
                  var6 = var8;
                  var5 = var7;
               }
            }

            if (var5 != var10) {
               if (this.c < 0) {
                  this.c = var10;
               }

               var1.player.getInventory().setSelectedSlot(var5);
            }
         }
      }
   }

   private float a(ItemStack var1, BlockState var2) {
      return this.b.b() && var1.isDamageableItem() && var1.getMaxDamage() - var1.getDamageValue() < 10 ? 0.0F : var1.getDestroySpeed(var2);
   }
}
