package nx;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class dz extends cn {
   public final fb a = this.a(new fb("Zasięg", 8.0, 2.0, 16.0, 1.0, " chunk"));
   public final fb b = this.a(new fb("Min. głębokość", 20.0, 5.0, 200.0, 5.0, " m"));
   public final ey c = this.a(new ey("Kolor", 16747038));
   public final ew d = this.a(new ew("Napis", true));
   public final fb e = this.a(new fb("Skala napisu", 1.2, 0.5, 3.0, 0.1, "x"));
   public final ew f = this.a(new ew("Powiadomienie o nowej", true));
   public final ew g = this.a(new ew("Linia do wkopki", false));
   private List<dz.a> h = List.of();
   private final Set<Long> i = new HashSet<>();
   private int j;

   public dz() {
      super("wkopkaesp", "WkopkaESP", "Zaznacza dziury wykopane od powierzchni do bedrocka.", ar.d, -1, false);
   }

   @Override
   protected void c() {
      this.j = 0;
      this.i.clear();
      this.h = List.of();
   }

   @Override
   public void a(Minecraft var1) {
      if (var1.level != null && var1.player != null) {
         if (this.j++ % 30 == 0) {
            boolean var2 = this.j == 1;
            this.h = this.a(var1.level, var1.player.blockPosition());
            if (this.f.b() && !var2) {
               for (dz.a var8 : this.h) {
                  long var5 = BlockPos.asLong(var8.b(), 0, var8.c());
                  if (this.i.add(var5)) {
                     cw.a(cw.a.e, "WkopkaESP", "Wkopka na " + var8.b() + ", " + var8.c() + " (" + var8.a() + " m)", this.c.d());
                  }
               }
            } else {
               for (dz.a var4 : this.h) {
                  this.i.add(BlockPos.asLong(var4.b(), 0, var4.c()));
               }
            }
         }
      } else {
         this.h = List.of();
      }
   }

   private List<dz.a> a(ClientLevel var1, BlockPos var2) {
      int var3 = this.a.d().intValue();
      int var4 = var2.getX() >> 4;
      int var5 = var2.getZ() >> 4;
      int var6 = var1.getMinY();
      HashSet var7 = new HashSet();
      HashMap var8 = new HashMap();
      new MutableBlockPos();

      for (int var10 = var4 - var3; var10 <= var4 + var3; var10++) {
         for (int var11 = var5 - var3; var11 <= var5 + var3; var11++) {
            if (var1.getChunkSource().hasChunk(var10, var11)) {
               for (int var12 = 0; var12 < 16; var12++) {
                  for (int var13 = 0; var13 < 16; var13++) {
                     int var14 = (var10 << 4) + var12;
                     int var15 = (var11 << 4) + var13;
                     int var16 = var1.getHeight(Types.MOTION_BLOCKING, var14, var15);
                     if (var16 <= var6 + 10) {
                        int var17 = a(var1, var14, var15, var16);
                        if (var17 >= 0 && !(var17 - var16 < this.b.d())) {
                           long var18 = BlockPos.asLong(var14, 0, var15);
                           var7.add(var18);
                           var8.put(var18, new int[]{var16, var17});
                        }
                     }
                  }
               }
            }
         }
      }

      return a(var7, var8);
   }

   private static int a(ClientLevel var0, int var1, int var2, int var3) {
      int[][] var4 = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
      int var5 = Integer.MAX_VALUE;

      for (int[] var9 : var4) {
         int var10 = -1;

         for (int var11 = 1; var11 <= 4; var11++) {
            int var12 = var1 + var9[0] * var11;
            int var13 = var2 + var9[1] * var11;
            if (!var0.getChunkSource().hasChunk(var12 >> 4, var13 >> 4)) {
               return -1;
            }

            int var14 = var0.getHeight(Types.MOTION_BLOCKING, var12, var13);
            if (var14 > var3 + 4) {
               var10 = var14;
               break;
            }
         }

         if (var10 < 0) {
            return -1;
         }

         var5 = Math.min(var5, var10);
      }

      return var5;
   }

   private static List<dz.a> a(Set<Long> var0, Map<Long, int[]> var1) {
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();

      for (long var5 : var0) {
         if (var3.add(var5)) {
            int var7 = Integer.MAX_VALUE;
            int var8 = Integer.MAX_VALUE;
            int var9 = Integer.MIN_VALUE;
            int var10 = Integer.MIN_VALUE;
            int var11 = Integer.MAX_VALUE;
            int var12 = Integer.MIN_VALUE;
            ArrayDeque var13 = new ArrayDeque();
            var13.add(var5);

            while (!var13.isEmpty()) {
               long var14 = (Long)var13.poll();
               int var16 = BlockPos.getX(var14);
               int var17 = BlockPos.getZ(var14);
               int[] var18 = (int[])var1.get(var14);
               var7 = Math.min(var7, var16);
               var8 = Math.min(var8, var17);
               var9 = Math.max(var9, var16);
               var10 = Math.max(var10, var17);
               var11 = Math.min(var11, var18[0]);
               var12 = Math.max(var12, var18[1]);

               for (int var19 = -1; var19 <= 1; var19++) {
                  for (int var20 = -1; var20 <= 1; var20++) {
                     long var21 = BlockPos.asLong(var16 + var19, 0, var17 + var20);
                     if (var0.contains(var21) && var3.add(var21)) {
                        var13.add(var21);
                     }
                  }
               }
            }

            if (var9 - var7 <= 4 && var10 - var8 <= 4) {
               var2.add(new dz.a(var7, var8, var9, var10, var11, var12));
            }
         }
      }

      return var2;
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      Minecraft var3 = Minecraft.getInstance();
      if (var3.player != null && !var3.gui.hud.isHidden()) {
         Vec3 var4 = var3.player.getEyePosition(var2);
         int var5 = 0xFF000000 | this.c.d();
         int var6 = 1610612736 | this.c.d();

         for (dz.a var8 : this.h) {
            AABB var9 = new AABB(var8.b(), var8.f(), var8.c(), var8.d() + 1, var8.g(), var8.e() + 1);
            et.b(var1, var9, var5, et.a(2.5));

            for (int var10 = var8.f() + 16; var10 < var8.g(); var10 += 16) {
               et.b(var1, new AABB(var9.minX, var10, var9.minZ, var9.maxX, var10, var9.maxZ), var6, et.a(1.0));
            }

            if (this.g.b()) {
               Vec3 var13 = new Vec3((var9.minX + var9.maxX) / 2.0, var8.g(), (var9.minZ + var9.maxZ) / 2.0);
               Vec3 var11 = var4.add(var3.player.getViewVector(var2).scale(2.0));
               et.a(var1, var11, var13, var6 | -1610612736, et.a(1.5));
            }

            if (this.d.b()) {
               Vec3 var14 = new Vec3((var9.minX + var9.maxX) / 2.0, var8.g() + 0.6, (var9.minZ + var9.maxZ) / 2.0);
               int var15 = (int)var4.distanceTo(var14);
               MutableComponent var12 = Component.literal("Wkopka")
                  .withColor(this.c.d())
                  .append(Component.literal("  ↓" + var8.a() + " m").withColor(16777215))
                  .append(Component.literal("  " + var15 + " m").withColor(11579568));
               et.a(var1, var14, var12, -1073741824, this.e.d().floatValue());
            }
         }
      }
   }

   public record a(int a, int b, int c, int d, int e, int f) {
      int a() {
         return this.f - this.e;
      }

      public int b() {
         return this.a;
      }

      public int c() {
         return this.b;
      }

      public int d() {
         return this.c;
      }

      public int e() {
         return this.d;
      }

      public int f() {
         return this.e;
      }

      public int g() {
         return this.f;
      }
   }
}
