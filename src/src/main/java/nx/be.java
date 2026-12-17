package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.decoration.painting.Painting;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;
import net.minecraft.world.level.block.AbstractBannerBlock;
import net.minecraft.world.level.block.entity.BannerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class be extends cn {
   public final ew a = this.a(new ew("Bannery", true));
   public final ew b = this.a(new ew("Wagoniki", true));
   public final ew c = this.a(new ew("Ramki na przedmioty", true));
   public final ew d = this.a(new ew("Obrazy", true));

   public be() {
      super("entityvisibility", "EntityVisibility", "Ukrywa bannery, wagoniki, ramki i obrazy (bez interakcji).", ar.d, -1, false);
   }

   private static boolean e() {
      return Minecraft.getInstance().isSameThread();
   }

   public boolean a(Entity var1) {
      if (!this.m()) {
         return false;
      } else if (var1 instanceof AbstractMinecart) {
         return this.b.b();
      } else if (var1 instanceof ItemFrame) {
         return this.c.b();
      } else {
         return var1 instanceof Painting ? this.d.b() : false;
      }
   }

   public boolean a(BlockEntity var1) {
      return this.m() && this.a.b() && var1 instanceof BannerBlockEntity;
   }

   public boolean a(BlockState var1) {
      return this.a.b() && var1.getBlock() instanceof AbstractBannerBlock && this.m() && e();
   }
}
