package nx;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ad extends cn {
   public final ew a = this.a(new ew("Na nogi", true));
   public final ew b = this.a(new ew("Na głowę", true));
   public final fb c = this.a(new fb("Zasięg", 4.0, 2.0, 6.0, 0.5, " m"));
   public final fb d = this.a(new fb("Wyprzedź ruch celu", 2.0, 0.0, 6.0, 1.0, " t"));
   public final fb e = this.a(new fb("Pajęczyn na tick", 1.0, 1.0, 2.0, 1.0, ""));
   public final ew f = this.a(new ew("Także moby", false));
   public final ew g = this.a(new ew("Celuj kamerą", false));
   public final ew h = this.a(new ew("Stawiaj też bez widoku", true));
   public final ew i = this.a(new ew("Wyłącz po postawieniu", false));
   private final aq j = new aq();
   private LivingEntity k;
   private Vec3 l;
   private boolean m;
   private boolean n;

   public ad() {
      super("autocobweb", "AutoCobweb", "Stawia pajęczynę przeciwnikowi na nogi i na głowę.", ar.a, -1, false);
   }

   boolean d() {
      return this.n && this.m();
   }

   @Override
   protected void c() {
      this.m = false;
   }

   @Override
   protected void b() {
      this.j.c(Minecraft.getInstance().player);
      this.k = null;
      this.n = false;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      this.n = false;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         LivingEntity var3 = !var2.isSpectator() && var2.isAlive() && !var2.isUsingItem() ? aq.a(var1, var2, this.c.d(), this.f.b()) : null;
         if (var3 == null) {
            this.k = null;
            this.j.c(var2);
         } else {
            Vec3 var4 = new Vec3(var3.getX(), var3.getY(), var3.getZ());
            Vec3 var5 = var3 == this.k ? var4.subtract(this.l) : Vec3.ZERO;
            this.k = var3;
            this.l = var4;
            List var6 = this.a(var1, var2, BlockPos.containing(var4.x + var5.x * this.d.d(), var4.y + 0.01, var4.z + var5.z * this.d.d()));
            if (var6.isEmpty() && this.i.b() && !this.j.b(var2)) {
               this.a_(false);
            } else {
               int var7 = bz.a(var1, Items.COBWEB);
               if (var7 >= 0) {
                  this.m = false;
               } else if (!var6.isEmpty() && !this.m) {
                  MutableComponent var8 = Component.literal("AutoCobweb: brak pajęczyny w hotbarze").withStyle(ChatFormatting.YELLOW);
                  var2.sendOverlayMessage(var8);
                  this.m = true;
               }

               this.n = this.j.a(var1, var2, var6, var7, this.e.d().intValue(), this.g.b(), this.h.b());
            }
         }
      }
   }

   private List<BlockPos> a(Minecraft var1, LocalPlayer var2, BlockPos var3) {
      ArrayList var4 = new ArrayList();

      for (int var5 = 0; var5 < 2; var5++) {
         if ((var5 == 0 ? this.a : this.b).b()) {
            BlockPos var6 = var3.above(var5);
            if (aq.a(var1, var6) && !new AABB(var6).intersects(var2.getBoundingBox())) {
               var4.add(var6);
            }
         }
      }

      return var4;
   }
}
