package nx;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import org.lwjgl.glfw.GLFW;

public class bp extends cn {
   public final fd a = this.a(new fd("Znajomi", "Dodaj nick...", 16));
   public final ew b = this.a(new ew("Środkowy przycisk: dodaj/usuń", true));
   public final ew c = this.a(new ew("Nie atakuj znajomych", true));
   public final ew d = this.a(new ew("Party = znajomi", true));
   public final ey e = this.a(new ey("Kolor znajomych", 5635976));
   public final ew f = this.a(new ew("Pokazuj mój serwer", true));
   public final ew g = this.a(new ew("Udostępniaj moje kosmetyki", true));
   public final ew h = this.a(new ew("Pokazuj kosmetyki znajomych", true));
   private boolean i;

   public bp() {
      super("friends", "Friends", "Lista znajomych (bez ataku, własny kolor w ESP, serwer i kosmetyki).", ar.f, -1, true);
   }

   public static String a(Player var0) {
      return var0.getGameProfile().name();
   }

   public boolean a(Entity var1) {
      return var1 instanceof Player var2 && this.a(var2.getGameProfile().name());
   }

   public boolean a(String var1) {
      return this.m() && var1 != null ? this.a.b(var1) || this.d.b() && ea.a(var1) : false;
   }

   public boolean b(Entity var1) {
      return this.c.b() && this.a(var1);
   }

   public int e() {
      return this.e.d();
   }

   @Override
   public void a(Minecraft var1) {
      eb.b();
      if (var1.level != null && var1.player != null && this.h.b()) {
         for (Player var3 : var1.level.players()) {
            if (var3 != var1.player && !(var3.distanceToSqr(var1.player) > 2304.0)) {
               ax var4 = ax.a(var3);
               if (var4 != null) {
                  var4.b(var3);
               }
            }
         }
      }

      boolean var7 = var1.gui.screen() == null && this.b.b() && GLFW.glfwGetMouseButton(var1.getWindow().handle(), 2) == 1;
      if (var7 && !this.i && var1.player != null && var1.hitResult instanceof EntityHitResult var8 && var8.getEntity() instanceof Player var9) {
         String var11 = var9.getGameProfile().name();
         boolean var6 = this.a.c(var11);
         if (!var6) {
            this.a.d(var11);
         }

         nx.a.b();
         var1.player
            .sendSystemMessage(
               Component.literal("[Friends] ")
                  .withStyle(ChatFormatting.GREEN)
                  .append(Component.literal(var11 + (var6 ? " dodany do znajomych" : " usunięty ze znajomych")).withStyle(ChatFormatting.GRAY))
            );
      }

      this.i = var7;
   }
}
