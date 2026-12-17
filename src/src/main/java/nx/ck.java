package nx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class ck extends cn {
   private static final int e = 40;
   private static final int f = 50;
   public final ey a = this.a(new ey("Kolor", 16733525));
   public final ew b = this.a(new ew("Info na czacie", true));
   public final ew c = this.a(new ew("Czas od wylogowania", true));
   public final fb d = this.a(new fb("Skala nametagu", 1.0, 0.5, 3.0, 0.05, "x"));
   private final Map<UUID, ck.a> g = new HashMap<>();
   private final List<ck.b> h = new ArrayList<>();
   private ClientLevel i;

   public ck() {
      super("logoutspot", "LogoutSpot", "Pokazuje, gdzie gracze się wylogowali.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.e();
   }

   public void e() {
      this.g.clear();
      this.h.clear();
      this.i = null;
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null && var1.getConnection() != null) {
         if (var1.level != this.i) {
            this.e();
            this.i = var1.level;
         }

         HashMap var2 = new HashMap();

         for (AbstractClientPlayer var4 : var1.level.players()) {
            if (var4 != var1.player && var4.getId() >= 0) {
               var2.put(var4.getUUID(), var4);
            }
         }

         this.h.removeIf(var1x -> var2.containsKey(var1x.a()));
         Iterator var7 = this.g.entrySet().iterator();

         while (var7.hasNext()) {
            Entry var8 = (Entry)var7.next();
            if (!var2.containsKey(var8.getKey())) {
               ck.a var5 = (ck.a)var8.getValue();
               if (var1.getConnection().getPlayerInfo((UUID)var8.getKey()) == null) {
                  if (this.h.size() >= 50) {
                     this.h.remove(0);
                  }

                  this.h.add(new ck.b((UUID)var8.getKey(), var5.a(), var5.b(), var5.c(), System.currentTimeMillis()));
                  if (this.b.b()) {
                     Vec3 var6 = var5.b().getCenter();
                     var1.player
                        .sendSystemMessage(
                           Component.literal("[LogoutSpot] ")
                              .withStyle(ChatFormatting.LIGHT_PURPLE)
                              .append(
                                 Component.literal(var5.a() + String.format(" wylogował się na %d %d %d", (int)var6.x, (int)var6.y, (int)var6.z))
                                    .withStyle(ChatFormatting.GRAY)
                              )
                        );
                  }

                  var7.remove();
               } else if (var5.d() >= 40) {
                  var7.remove();
               } else {
                  var8.setValue(new ck.a(var5.a(), var5.b(), var5.c(), var5.d() + 1));
               }
            }
         }

         for (AbstractClientPlayer var10 : var2.values()) {
            this.g.put(var10.getUUID(), new ck.a(var10.getName().getString(), var10.getBoundingBox(), var10.getHealth() + var10.getAbsorptionAmount(), 0));
         }
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && !this.h.isEmpty()) {
         int var4 = 0xFF000000 | this.a.d();

         for (ck.b var6 : this.h) {
            et.a(var1, var6.c(), var4, et.a(2.0));
            Vec3 var7 = new Vec3(var6.c().getCenter().x, var6.c().maxY + 0.3, var6.c().getCenter().z);
            int var8 = (int)var3.player.position().distanceTo(var6.c().getCenter());
            MutableComponent var9 = Component.literal(var6.b())
               .withStyle(ChatFormatting.WHITE)
               .append(Component.literal(String.format(" %.0f HP", var6.d())).withStyle(ChatFormatting.RED))
               .append(Component.literal(" " + var8 + "m").withStyle(ChatFormatting.GRAY));
            if (this.c.b()) {
               var9.append(Component.literal(" " + a(System.currentTimeMillis() - var6.e()) + " temu").withStyle(ChatFormatting.YELLOW));
            }

            et.a(var1, var7, var9, -1342177280, this.d.d().floatValue());
         }
      }
   }

   private static String a(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      if (var2 < 60L) {
         return var2 + "s";
      } else {
         long var4 = var2 / 60L;
         return var4 < 60L ? String.format("%dm %02ds", var4, var2 % 60L) : String.format("%dh %02dm", var4 / 60L, var4 % 60L);
      }
   }

   record a(String a, AABB b, float c, int d) {
   }

   record b(UUID a, String b, AABB c, float d, long e) {
   }
}
