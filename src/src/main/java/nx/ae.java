package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public class ae extends cn {
   public final ew a = this.a(new ew("Stawiaj kryształy", true));
   public final ew b = this.a(new ew("Zbijaj kryształy", true));
   public final ew c = this.a(new ew("Stawiaj tylko z PPM", true));
   public final fb d = this.a(new fb("Przerwa stawiania", 0.0, 0.0, 10.0, 1.0, " t"));
   public final fb e = this.a(new fb("Przerwa zbijania", 0.0, 0.0, 10.0, 1.0, " t"));
   private int h;
   private int i;
   public int f;
   public int g;

   public ae() {
      super("autocrystal", "AutoCrystal", "FastCrystal: szybkie stawianie i zbijanie kryształów endu pod celownikiem.", ar.a, -1, false);
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (this.h > 0) {
         this.h--;
      }

      if (this.i > 0) {
         this.i--;
      }

      if (var2 != null && var1.level != null && var1.gameMode != null && var1.gui.screen() == null) {
         if (var2.getMainHandItem().is(Items.END_CRYSTAL) && !var2.isUsingItem()) {
            HitResult var3 = var1.hitResult;
            if (this.b.b() && var3 instanceof EntityHitResult var4 && var4.getEntity() instanceof EndCrystal var9) {
               if (this.i <= 0 && var9.isAlive()) {
                  var1.gameMode.attack(var2, var9);
                  var2.swing(InteractionHand.MAIN_HAND);
                  this.i = this.e.d().intValue();
                  this.g++;
               }
            } else if (this.a.b() && this.h <= 0 && (!this.c.b() || var1.options.keyUse.isDown())) {
               if (var3 instanceof BlockHitResult var8 && var3.getType() == Type.BLOCK) {
                  BlockPos var5 = var8.getBlockPos();
                  BlockState var10 = var1.level.getBlockState(var5);
                  if (var10.is(Blocks.OBSIDIAN) || var10.is(Blocks.BEDROCK)) {
                     BlockPos var7 = var5.above();
                     if (var1.level.isEmptyBlock(var7)) {
                        if (var1.level.getEntities(null, new AABB(var7).expandTowards(0.0, 1.0, 0.0)).isEmpty()) {
                           var1.gameMode.useItemOn(var2, InteractionHand.MAIN_HAND, var8);
                           var2.swing(InteractionHand.MAIN_HAND);
                           this.h = this.d.d().intValue();
                           this.f++;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
