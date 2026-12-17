package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class cl extends cn {
   public final ew a = this.a(new ew("Z miecza", true));
   public final ew b = this.a(new ew("Z siekiery", false));
   public final ew c = this.a(new ew("Tylko gdy spadasz", true));
   public final fb d = this.a(new fb("Min. wysokość spadania", 1.5, 0.0, 10.0, 0.5, " m"));
   public final ew e = this.a(new ew("Wróć do broni", true));
   private int g = -1;
   public int f;

   public cl() {
      super("maceswap", "MaceSwap", "Attribute swap: bijesz mieczem, a cios idzie z buzdyganu (sam przełącza i wraca do miecza).", ar.a, -1, false);
      this.d.g = this.c::b;
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.player != null) {
         aj.a(var1.player);
      }
   }

   public void a(Player var1, Entity var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (this.m() && var1 == var3.player && this.g < 0) {
         ItemStack var4 = var1.getMainHandItem();
         boolean var5 = var4.is(ItemTags.SWORDS);
         boolean var6 = var4.is(ItemTags.AXES);
         if (var5 && this.a.b() || var6 && this.b.b()) {
            if (!this.c.b() || !var1.onGround() && !(aj.b(var1) < this.d.d())) {
               int var7 = bz.a(var3, Items.MACE);
               if (var7 >= 0) {
                  this.g = var1.getInventory().getSelectedSlot();
                  var1.getInventory().setSelectedSlot(var7);
                  this.f++;
               }
            }
         }
      }
   }

   public void e() {
      if (this.g >= 0) {
         Minecraft var1 = Minecraft.getInstance();
         if (this.e.b() && var1.player != null && var1.gameMode != null) {
            var1.player.getInventory().setSelectedSlot(this.g);
            ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
         }

         this.g = -1;
      }
   }
}
