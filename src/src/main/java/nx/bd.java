package nx;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.phys.Vec3;

public class bd extends cn {
   public final ew a = this.a(new ew("Info na czacie", true));
   public final ew b = this.a(new ew("Napis nad głową", true));
   public final ew c = this.a(new ew("Tylko gdy leci", false));
   public final ew d = this.a(new ew("Powiadomienie o locie", true));
   public final ew e = this.a(new ew("Dźwięk", true));
   private final Set<UUID> f = new HashSet<>();
   private final Set<UUID> g = new HashSet<>();
   private final Map<UUID, Long> h = new HashMap<>();

   public bd() {
      super("elytradetector", "Elytra Detector", "Wykrywa graczy z elytrą.", ar.d, -1, false);
   }

   @Override
   protected void b() {
      this.f.clear();
      this.g.clear();
   }

   private boolean a(AbstractClientPlayer var1) {
      return var1.isFallFlying() ? true : !this.c.b() && var1.getItemBySlot(EquipmentSlot.CHEST).has(DataComponents.GLIDER);
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         HashSet var2 = new HashSet();

         for (AbstractClientPlayer var4 : var1.level.players()) {
            if (var4 != var1.player && var4.getId() >= 0 && this.a(var4)) {
               var2.add(var4.getUUID());
               if (this.a.b() && this.f.add(var4.getUUID())) {
                  int var5 = (int)var4.distanceTo(var1.player);
                  var1.player
                     .sendSystemMessage(
                        Component.literal("[Elytra] ")
                           .withStyle(ChatFormatting.GOLD)
                           .append(Component.literal(var4.getName().getString()).withStyle(ChatFormatting.WHITE))
                           .append(
                              Component.literal((var4.isFallFlying() ? " leci na elytrze" : " ma elytrę") + " (" + var5 + "m)").withStyle(ChatFormatting.GRAY)
                           )
                     );
               }
            }
         }

         this.f.retainAll(var2);
         HashSet var9 = new HashSet();
         long var10 = System.currentTimeMillis();

         for (AbstractClientPlayer var7 : var1.level.players()) {
            if (var7 != var1.player && var7.getId() >= 0 && var7.isFallFlying()) {
               var9.add(var7.getUUID());
               if (!this.g.contains(var7.getUUID()) && var10 - this.h.getOrDefault(var7.getUUID(), 0L) >= 8000L) {
                  this.h.put(var7.getUUID(), var10);
                  int var8 = (int)var7.distanceTo(var1.player);
                  if (this.d.b()) {
                     cw.a(cw.a.e, "Elytra • " + var7.getName().getString(), "leci na elytrze (" + var8 + "m)", 15773744);
                  }

                  if (this.e.b()) {
                     var1.getSoundManager().play(SimpleSoundInstance.forUI(SoundEvents.NOTE_BLOCK_PLING.value(), 1.6F, 0.7F));
                  }
               }
            }
         }

         this.g.clear();
         this.g.addAll(var9);
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (this.b.b() && var3.level != null && var3.player != null) {
         for (AbstractClientPlayer var5 : var3.level.players()) {
            if (var5 != var3.player && var5.getId() >= 0 && this.a(var5)) {
               Vec3 var6 = var5.getPosition(var2).add(0.0, var5.getBbHeight() + 0.9, 0.0);
               MutableComponent var7 = ef.a(var5.isFallFlying() ? "ELYTRA ✈" : "ELYTRA").withStyle(ChatFormatting.GOLD);
               et.a(var1, var6, var7, -1342177280);
            }
         }
      }
   }
}
