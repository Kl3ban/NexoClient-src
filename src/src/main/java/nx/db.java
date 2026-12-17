package nx;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.ClipContext.Block;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;

public class db extends cn {
   private static final int i = 300;
   public final ew a = this.a(new ew("Podgląd własnego rzutu", true));
   public final ey b = this.a(new ey("Kolor podglądu", 4251903));
   public final ew c = this.a(new ew("Perły innych graczy", true));
   public final ew d = this.a(new ew("Własne rzucone perły", true));
   public final ew e = this.a(new ew("Tagi (nick, odległość, czas)", true));
   public final ey f = this.a(new ey("Kolor pereł innych", 16733559));
   public final ew g = this.a(new ew("Waypoint poza zasięgiem", true));
   public final fb h = this.a(new fb("Czas waypointu", 20.0, 10.0, 30.0, 1.0, " s"));
   private final Map<Integer, db.a> j = new HashMap<>();
   private final List<db.c> k = new ArrayList<>();
   private ClientLevel l;
   private Vec3 m = Vec3.ZERO;

   public db() {
      super("pearltracker", "PearlTracker", "Pokazuje, gdzie wylądują perły endu.", ar.d, -1, false);
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      LocalPlayer var4 = var3.player;
      if (var3.level != null && var4 != null) {
         this.a(var1, var4);
         if (this.c.b() || this.d.b()) {
            for (Entity var6 : var3.level.entitiesForRendering()) {
               if (var6 instanceof ThrownEnderpearl var7 && !var7.isRemoved()) {
                  Entity var8 = var7.getOwner();
                  boolean var9 = var8 == var4;
                  if (var9 ? this.d.b() : this.c.b()) {
                     db.d var10 = a(var3.level, var7, var7.getPosition(var2), var7.getDeltaMovement());
                     int var11 = 0xFF000000 | var9 ? this.b.d() : this.f.d();
                     this.a(var1, var10, var11);
                     if (this.e.b() && var10.b() != null) {
                        String var12 = var8 != null ? var8.getName().getString() : "?";
                        a(var1, var4, var10, Component.literal(var12).withColor(var9 ? this.b.d() : this.f.d()));
                     }
                  }
               }
            }
         }

         if (this.a.b() && (var4.getMainHandItem().is(Items.ENDER_PEARL) || var4.getOffhandItem().is(Items.ENDER_PEARL))) {
            float var13 = var4.getViewYRot(var2);
            float var14 = var4.getViewXRot(var2);
            Vec3 var15 = var4.getEyePosition(var2).subtract(0.0, 0.1, 0.0);
            db.d var16 = a(var3.level, var4, var15, a(var4, var13, var14));
            List var17 = var16.a().size() > 3 ? var16.a().subList(3, var16.a().size()) : var16.a();
            this.a(var1, new db.d(var17, var16.b(), var16.c()), 0xFF000000 | this.b.d());
         }
      }
   }

   private void a(GuiGraphicsExtractor var1, db.d var2, int var3) {
      et.a(var1, var2.a(), var3, et.a(2.0));
      if (var2.b() != null) {
         Vec3 var4 = var2.b();
         et.a(var1, new AABB(var4.x - 0.3, var4.y - 0.02, var4.z - 0.3, var4.x + 0.3, var4.y + 0.06, var4.z + 0.3), var3, et.a(2.0));
      }
   }

   private static void a(GuiGraphicsExtractor var0, LocalPlayer var1, db.d var2, MutableComponent var3) {
      Vec3 var4 = var2.b();
      int var5 = (int)var1.position().distanceTo(var4);
      MutableComponent var6 = var3.append(Component.literal(String.format(Locale.ROOT, "  %dm  %.1fs", var5, var2.c() / 20.0)).withStyle(ChatFormatting.GRAY));
      et.a(var0, var4.add(0.0, 0.7, 0.0), var6, -1342177280);
   }

   private static Vec3 a(LocalPlayer var0, float var1, float var2) {
      float var3 = var1 * (float) (Math.PI / 180.0);
      float var4 = var2 * (float) (Math.PI / 180.0);
      Vec3 var5 = new Vec3(-Mth.sin(var3) * Mth.cos(var4), -Mth.sin(var4), Mth.cos(var3) * Mth.cos(var4));
      Vec3 var6 = var5.normalize().scale(1.5);
      Vec3 var7 = var0.getDeltaMovement();
      return var6.add(var7.x, var0.onGround() ? 0.0 : var7.y, var7.z);
   }

   private static db.d a(ClientLevel var0, Entity var1, Vec3 var2, Vec3 var3) {
      ArrayList var4 = new ArrayList();
      var4.add(var2);
      MutableBlockPos var5 = new MutableBlockPos();

      for (int var6 = 0; var6 < 300; var6++) {
         Vec3 var7 = var2.add(var3);
         BlockHitResult var8 = var0.clip(new ClipContext(var2, var7, Block.COLLIDER, Fluid.NONE, var1));
         if (var8.getType() != Type.MISS) {
            var4.add(var8.getLocation());
            return new db.d(var4, var8.getLocation(), var6 + 1);
         }

         var2 = var7;
         var4.add(var7);
         if (var7.y < var0.getMinY() - 64) {
            break;
         }

         var5.set(var7.x, var7.y, var7.z);
         boolean var9 = var0.getFluidState(var5).is(FluidTags.WATER);
         var3 = var3.scale(var9 ? 0.8 : 0.99).subtract(0.0, 0.03, 0.0);
      }

      return new db.d(var4, null, 300);
   }

   @Override
   protected void b() {
      this.j.clear();
      this.k.clear();
   }

   public List<Vec3> e() {
      return this.k.stream().map(var0 -> var0.b().a()).toList();
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      if (var1.level != null && var2 != null) {
         Vec3 var3 = new Vec3(var2.getX(), var2.getY(), var2.getZ());
         if (var1.level != this.l) {
            this.l = var1.level;
            this.j.clear();
            this.k.clear();
         } else if (var3.distanceToSqr(this.m) > 2304.0) {
            this.j.clear();
         }

         this.m = var3;
         this.k.removeIf(var2x -> var2x.d() < System.currentTimeMillis() || System.currentTimeMillis() > var2x.c() && a(var1, var2, var2x.a(), var2x.b().a()));
         if (!this.g.b()) {
            this.j.clear();
         } else {
            HashSet var4 = new HashSet();

            for (Entity var6 : var1.level.entitiesForRendering()) {
               if (var6 instanceof ThrownEnderpearl var7 && !var7.isRemoved() && var7.getOwner() != var2) {
                  Vec3 var8 = new Vec3(var7.getX(), var7.getY(), var7.getZ());
                  db.a var9 = this.j.computeIfAbsent(var7.getId(), var0 -> new db.a());
                  if (var9.b == null) {
                     var9.b = var8;
                     var9.e = var8.y - 1.5;
                  }

                  if (var7.getOwner() != null) {
                     var9.a = var7.getOwner().getName().getString();
                  }

                  var9.c = var8;
                  var9.d = var7.getDeltaMovement();
                  var9.e = a(var1.level, var8, var9.e);
                  var9.f++;
                  var9.g = 0;
                  var4.add(var7.getId());
               }
            }

            this.j.entrySet().removeIf(var4x -> {
               db.a var5 = var4x.getValue();
               if (!var4.contains(var4x.getKey()) && ++var5.g >= 3) {
                  db.b var6x = a(var1.level, var2, var5);
                  if (var6x != null && var6x.c() <= 4 && var5.g < 12) {
                     return false;
                  } else {
                     if (var6x != null) {
                        this.a(var1, var2, var5, var6x);
                     }

                     return true;
                  }
               } else {
                  return false;
               }
            });
         }
      }
   }

   private void a(Minecraft var1, LocalPlayer var2, db.a var3, db.b var4) {
      int var5 = Math.max(0, var4.c() - var3.g);
      if (var5 != 0 || !a(var1, var2, var3.a, var4.a())) {
         double var6 = var4.a().x - var3.b.x;
         double var8 = var4.a().z - var3.b.z;
         if (var3.f <= 60 || !(var6 * var6 + var8 * var8 < 4.0)) {
            if (!(var4.a().distanceToSqr(new Vec3(var2.getX(), var2.getY(), var2.getZ())) < 576.0)) {
               if (!var3.a.equals("?")) {
                  this.k.removeIf(var1x -> var1x.a().equals(var3.a));
               }

               long var10 = System.currentTimeMillis();
               this.k.add(new db.c(var3.a, var4, var10 + (var5 == 0 ? 0L : (var5 + 20) * 50L), var10 + var5 * 50L + (long)(this.h.d() * 1000.0)));
            }
         }
      }
   }

   private static boolean a(Minecraft var0, LocalPlayer var1, String var2, Vec3 var3) {
      for (Player var5 : var0.level.players()) {
         if (var5 != var1) {
            if (var5.getName().getString().equals(var2)) {
               return true;
            }

            if (var2.equals("?") && var5.distanceToSqr(var3.x, var3.y, var3.z) < 36.0) {
               return true;
            }
         }
      }

      return false;
   }

   private static db.b a(ClientLevel var0, Entity var1, db.a var2) {
      Vec3 var3 = var2.c;
      Vec3 var4 = var2.d;
      double var5 = var2.e;
      MutableBlockPos var7 = new MutableBlockPos();

      for (int var8 = 0; var8 < 300; var8++) {
         Vec3 var9 = var3.add(var4);
         boolean var10 = false;
         if (a(var0, var9)) {
            BlockHitResult var11 = var0.clip(new ClipContext(var3, var9, Block.COLLIDER, Fluid.NONE, var1));
            if (var11.getType() != Type.MISS) {
               return new db.b(var11.getLocation(), false, var8 + 1);
            }

            var5 = a(var0, var9, var5);
            var7.set(var9.x, var9.y, var9.z);
            var10 = var0.getFluidState(var7).is(FluidTags.WATER);
         } else if (var4.y < 0.0 && var9.y <= var5) {
            return new db.b(new Vec3(var9.x, var5, var9.z), true, var8 + 1);
         }

         var3 = var9;
         if (var9.y < var0.getMinY() - 64) {
            return null;
         }

         var4 = var4.scale(var10 ? 0.8 : 0.99).subtract(0.0, 0.03, 0.0);
      }

      return null;
   }

   private static boolean a(ClientLevel var0, Vec3 var1) {
      return var0.getChunkSource().hasChunk(Mth.floor(var1.x) >> 4, Mth.floor(var1.z) >> 4);
   }

   private static double a(ClientLevel var0, Vec3 var1, double var2) {
      if (!var0.dimensionType().hasCeiling() && a(var0, var1)) {
         int var4 = var0.getHeight(Types.MOTION_BLOCKING, Mth.floor(var1.x), Mth.floor(var1.z));
         return var4 <= var0.getMinY() ? var2 : var4;
      } else {
         return var2;
      }
   }

   private void a(GuiGraphicsExtractor var1, LocalPlayer var2) {
      for (db.c var4 : this.k) {
         double var5 = (var4.d() - System.currentTimeMillis()) / 1000.0;
         if (!(var5 <= 0.0)) {
            int var7 = (int)(255.0 * Math.min(1.0, var5 / 1.5));
            int var8 = var7 << 24 | this.f.d();
            Vec3 var9 = var4.b().a();
            et.a(var1, new AABB(var9.x - 0.25, var9.y, var9.z - 0.25, var9.x + 0.25, var9.y + 0.5, var9.z + 0.25), var8, et.a(2.0));
            et.a(var1, var9.add(0.0, 0.5, 0.0), var9.add(0.0, 1.6, 0.0), var8, et.a(2.0));
            int var10 = (int)Math.sqrt(var2.distanceToSqr(var9.x, var9.y, var9.z));
            MutableComponent var11 = Component.literal(var4.a().equals("?") ? "Perła" : var4.a())
               .withColor(this.f.d())
               .append(
                  Component.literal(String.format(Locale.ROOT, "  %s%dm  %.0fs", var4.b().b() ? "~" : "", var10, Math.ceil(var5)))
                     .withStyle(ChatFormatting.GRAY)
               );
            et.a(var1, var9.add(0.0, 1.8, 0.0), var11, -1342177280, 0.9F);
         }
      }
   }

   static final class a {
      String a = "?";
      Vec3 b;
      Vec3 c;
      Vec3 d;
      double e;
      int f;
      int g;
   }

   record b(Vec3 a, boolean b, int c) {
   }

   record c(String a, db.b b, long c, long d) {
   }

   record d(List<Vec3> a, Vec3 b, int c) {
   }
}
