package nx;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class du extends cn {
   public final ev a = this.a(new ev("Wybrane bloki"));
   public final ew b = this.a(new ew("LPM dodaje blok do listy", false));
   public final fb c = this.a(new fb("Zasięg", 4.0, 2.0, 6.0, 0.5, " m"));
   public final fb d = this.a(new fb("Bloków na tick", 1.0, 1.0, 8.0, 1.0, ""));
   public final ew e = this.a(new ew("Dach", true));
   public final ew f = this.a(new ew("Podłoga", true));
   public final ew g = this.a(new ew("Rogi", false));
   public final ew h = this.a(new ew("Także moby", false));
   public final ew i = this.a(new ew("Celuj kamerą", false));
   public final ew j = this.a(new ew("Stawiaj też bez widoku", true));
   public final ew k = this.a(new ew("Wyłącz po zbudowaniu", true));
   public final ew l = this.a(new ew("Podgląd boxa", true));
   public final ey m = this.a(new ey("Kolor podglądu", 11889919));
   private final aq n = new aq();
   private List<BlockPos> o = List.of();
   private boolean p;
   private boolean q;

   public du() {
      super("trapplayer", "TrapPlayer", "Zamyka przeciwnika w boxie z wybranych bloków (pusta lista = dowolny pełny blok).", ar.a, -1, false);
      this.a.c("minecraft:obsidian");
   }

   @Override
   public boolean a_() {
      return false;
   }

   @Override
   protected void c() {
      this.q = false;
   }

   @Override
   protected void b() {
      this.n.c(Minecraft.getInstance().player);
      this.o = List.of();
   }

   @Override
   public void a(Minecraft var1) {
      LocalPlayer var2 = var1.player;
      this.o = List.of();
      if (var2 != null && var1.level != null && var1.gameMode != null) {
         this.d(var1);
         if (!co.l.d()) {
            LivingEntity var3 = !var2.isSpectator() && var2.isAlive() && !var2.isUsingItem() ? aq.a(var1, var2, this.c.d(), this.h.b()) : null;
            if (var3 == null) {
               this.n.c(var2);
            } else {
               List var4 = this.a(var1, var2, var3);
               this.o = var4;
               if (var4.isEmpty() && !this.n.b(var2)) {
                  this.n.c(var2);
                  if (this.k.b()) {
                     cw.a(cw.a.a, this.y, var3.getName().getString() + " jest w boxie", 4054148);
                     this.a_(false);
                  }
               } else {
                  int var5 = this.a(var1, var2);
                  if (var5 >= 0) {
                     this.q = false;
                  } else if (!this.q) {
                     MutableComponent var6 = Component.literal("TrapPlayer: brak wybranych bloków w hotbarze").withStyle(ChatFormatting.YELLOW);
                     var2.sendOverlayMessage(var6);
                     this.q = true;
                  }

                  ArrayList var7 = new ArrayList(var4);
                  var7.removeIf(var2x -> aq.a(var1, var2, var2x));
                  this.n.a(var1, var2, var7, var5, this.d.d().intValue(), this.i.b(), this.j.b());
               }
            }
         }
      }
   }

   private void d(Minecraft var1) {
      boolean var2 = var1.options.keyAttack.isDown() && var1.gui.screen() == null;
      if (var2 && !this.p && this.b.b() && var1.hitResult instanceof BlockHitResult var3) {
         BlockState var5 = var1.level.getBlockState(var3.getBlockPos());
         if (!var5.isAir() && this.a.c(BuiltInRegistries.BLOCK.getKey(var5.getBlock()).toString())) {
            nx.a.b();
         }
      }

      this.p = var2;
   }

   private List<BlockPos> a(Minecraft var1, LocalPlayer var2, LivingEntity var3) {
      AABB var4 = var3.getBoundingBox().deflate(0.001);
      int var5 = Mth.floor(var4.minX);
      int var6 = Mth.floor(var4.maxX);
      int var7 = Mth.floor(var4.minZ);
      int var8 = Mth.floor(var4.maxZ);
      int var9 = Mth.floor(var4.minY);
      int var10 = Math.max(var9 + 1, Mth.floor(var4.maxY));
      Vec3 var11 = var2.getEyePosition();
      Comparator var12 = Comparator.comparingDouble(var1x -> -var11.distanceToSqr(Vec3.atCenterOf(var1x)));
      ArrayList var13 = new ArrayList();
      ArrayList var14 = new ArrayList();
      ArrayList var15 = new ArrayList();

      for (int var16 = var5; var16 <= var6; var16++) {
         for (int var17 = var7; var17 <= var8; var17++) {
            if (this.f.b()) {
               a(var1, var13, new BlockPos(var16, var9 - 1, var17));
            }

            if (this.e.b()) {
               a(var1, var14, new BlockPos(var16, var10 + 1, var17));
            }
         }
      }

      for (int var22 = var9; var22 <= var10 + 1; var22++) {
         ArrayList var24 = new ArrayList();

         for (int var18 = var5 - 1; var18 <= var6 + 1; var18++) {
            for (int var19 = var7 - 1; var19 <= var8 + 1; var19++) {
               boolean var20 = var18 < var5 || var18 > var6;
               boolean var21 = var19 < var7 || var19 > var8;
               if (var20 && var21 ? this.g.b() && var22 <= var10 : var20 || var21) {
                  a(var1, var24, new BlockPos(var18, var22, var19));
               }
            }
         }

         var24.sort(var12);
         (var22 <= var10 ? var13 : var15).addAll(var24);
      }

      if (!var14.isEmpty() && var14.stream().noneMatch(var3x -> aq.a(var1, var2, var3x, this.j.b()) != null)) {
         for (BlockPos var25 : var15) {
            if (!aq.a(var1, var2, var25) && aq.a(var1, var2, var25, this.j.b()) != null) {
               var13.add(var25);
               break;
            }
         }
      }

      var13.addAll(var14);
      return var13;
   }

   private static void a(Minecraft var0, List<BlockPos> var1, BlockPos var2) {
      if (aq.a(var0, var2)) {
         var1.add(var2);
      }
   }

   private int a(Minecraft var1, LocalPlayer var2) {
      HashSet var3 = new HashSet();

      for (String var5 : this.a.d()) {
         Identifier var6 = Identifier.tryParse(var5);
         if (var6 != null) {
            var3.add(BuiltInRegistries.BLOCK.getValue(var6));
         }
      }

      if (var3.isEmpty()) {
         return dt.a(var1, var2);
      } else {
         int var9 = var2.getInventory().getSelectedSlot();

         for (int var10 = 0; var10 < 9; var10++) {
            int var11 = (var9 + var10) % 9;
            if (var2.getInventory().getItem(var11).getItem() instanceof BlockItem var7 && var3.contains(var7.getBlock())) {
               return var11;
            }
         }

         return -1;
      }
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      if (this.l.b()) {
         for (BlockPos var4 : this.o) {
            et.a(var1, new AABB(var4).deflate(0.02), -1879048192 | this.m.d(), et.a(1.5));
         }
      }
   }
}
