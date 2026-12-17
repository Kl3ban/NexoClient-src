package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

public class x extends cn {
   private static final String d = "Szybko";
   private static final String e = "Bez spowolnienia";
   public final fa a = this.a(new fa("Tryb", "Szybko", "Szybko", "Bez spowolnienia"));
   public final fb b = this.a(new fb("Prędkość", 6.5, 2.0, 15.0, 0.5, " m/s"));
   public final fb c = this.a(new fb("Góra / dół", 6.0, 1.0, 15.0, 0.5, " m/s"));
   private int f = 100;

   public x() {
      super("antiweb", "AntiWeb", "Szybkie poruszanie się w pajęczynach.", ar.c, -1, false);
   }

   public boolean a(Entity var1, BlockState var2) {
      if (this.m() && var1 == Minecraft.getInstance().player && var2.getBlock() == Blocks.COBWEB) {
         this.f = 0;
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected void b() {
      this.f = 100;
   }

   @Override
   public void b(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && this.f++ <= 0 && this.a.a("Szybko") && !var2.isPassenger() && !var2.getAbilities().flying) {
         boolean var3 = var1.gui.screen() == null;
         int var4 = a(var3 && var1.options.keyUp.isDown(), var3 && var1.options.keyDown.isDown());
         int var5 = a(var3 && var1.options.keyLeft.isDown(), var3 && var1.options.keyRight.isDown());
         int var6 = a(var3 && var1.options.keyJump.isDown(), var3 && var1.options.keyShift.isDown());
         Vec3 var7 = var2.getDeltaMovement();
         double var8 = 0.0;
         double var10 = 0.0;
         if (var4 != 0 || var5 != 0) {
            double var12 = Math.toRadians(var2.getYRot());
            double var14 = var5 * Math.cos(var12) - var4 * Math.sin(var12);
            double var16 = var4 * Math.cos(var12) + var5 * Math.sin(var12);
            double var18 = var2.onGround() ? var2.getSpeed() : 0.026;
            double var20 = Math.max(0.0, this.b.d() / 20.0 - var18) / Math.sqrt(var14 * var14 + var16 * var16);
            var8 = var14 * var20;
            var10 = var16 * var20;
         }

         var2.setDeltaMovement(var8, var6 != 0 ? var6 * this.c.d() / 20.0 : var7.y, var10);
      }
   }

   private static int a(boolean var0, boolean var1) {
      return (var0 ? 1 : 0) - (var1 ? 1 : 0);
   }
}
