package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import pl.nexo.esp.mixin.ClientPlayerInteractionManagerAccessor;

public class di extends cn {
   public final fb a = this.a(new fb("Zasięg", 3.0, 2.0, 4.5, 0.1, " m"));
   public final ew b = this.a(new ew("Tylko cel pod celownikiem", false));
   public final ew c = this.a(new ew("Stun hit po zbiciu", true));
   public final ew d = this.a(new ew("Wróć do slotu", true));
   private int f = -1;
   private int g;
   private int h = -1;
   private Entity i;
   public int e;

   public di() {
      super("shieldbreaker", "ShieldBreaker", "Przeciwnik z tarczą: sam bierze siekierę, zbija tarczę i wraca do broni.", ar.a, -1, false);
   }

   @Override
   protected void b() {
      this.d(Minecraft.getInstance());
      this.h = -1;
      this.i = null;
   }

   private void d(Minecraft var1) {
      if (this.f >= 0 && var1.player != null && var1.gameMode != null) {
         var1.player.getInventory().setSelectedSlot(this.f);
         ((ClientPlayerInteractionManagerAccessor)var1.gameMode).nexoesp$syncSelectedSlot();
      }

      this.f = -1;
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         if (this.g > 0) {
            this.g--;
         }

         if (this.h >= 0) {
            if (--this.h < 0) {
               if (this.d.b()) {
                  this.d(var1);
               }

               if (this.i != null && this.i.isAlive() && var1.gui.screen() == null) {
                  var1.gameMode.attack(var2, this.i);
                  var2.swing(InteractionHand.MAIN_HAND);
               }

               this.i = null;
            }
         } else {
            if (this.f >= 0 && this.d.b()) {
               this.d(var1);
            }

            if (this.g <= 0 && var1.gui.screen() == null) {
               Player var3 = this.a(var1, var2);
               if (var3 != null) {
                  int var4 = -1;

                  for (int var5 = 0; var5 < 9; var5++) {
                     if (var2.getInventory().getItem(var5).is(ItemTags.AXES)) {
                        var4 = var5;
                     }
                  }

                  if (var4 >= 0) {
                     int var6 = var2.getInventory().getSelectedSlot();
                     if (var6 != var4) {
                        this.f = var6;
                        var2.getInventory().setSelectedSlot(var4);
                     }

                     var1.gameMode.attack(var2, var3);
                     var2.swing(InteractionHand.MAIN_HAND);
                     this.e++;
                     this.g = 10;
                     if (this.c.b()) {
                        this.i = var3;
                        this.h = 1;
                     }
                  }
               }
            }
         }
      }
   }

   private Player a(Minecraft var1, LocalPlayer var2) {
      double var3 = this.a.d() * this.a.d();
      if (this.b.b()) {
         return var1.hitResult instanceof EntityHitResult var11 && var11.getEntity() instanceof Player var10 && a(var10, var2, var3) ? var10 : null;
      } else {
         Player var5 = null;

         for (Player var7 : var1.level.players()) {
            if (a(var7, var2, var3)) {
               double var8 = a(var2.getEyePosition(), var7.getBoundingBox());
               if (var5 == null || var8 < a(var2.getEyePosition(), var5.getBoundingBox())) {
                  var5 = var7;
               }
            }
         }

         return var5;
      }
   }

   private static boolean a(Player var0, LocalPlayer var1, double var2) {
      if (var0 == var1 || !var0.isAlive() || var0.isSpectator() || !var0.isBlocking()) {
         return false;
      } else {
         return co.aL != null && co.aL.a((Entity)var0) ? false : a(var1.getEyePosition(), var0.getBoundingBox()) <= var2;
      }
   }

   private static double a(Vec3 var0, AABB var1) {
      double var2 = Mth.clamp(var0.x, var1.minX, var1.maxX);
      double var4 = Mth.clamp(var0.y, var1.minY, var1.maxY);
      double var6 = Mth.clamp(var0.z, var1.minZ, var1.maxZ);
      return var0.distanceToSqr(var2, var4, var6);
   }
}
