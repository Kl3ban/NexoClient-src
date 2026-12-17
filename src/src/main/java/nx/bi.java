package nx;

import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.phys.Vec3;

public class bi extends cn {
   private static final int f = 1000;
   private static final long g = 250000000L;
   public final fb a = this.a(new fb("Opóźnienie", 200.0, 50.0, 400.0, 10.0, " ms"));
   public final ew b = this.a(new ew("Wypuść przy ataku/użyciu", true));
   public final ew c = this.a(new ew("Wypuść po oberwaniu", true));
   public final ew d = this.a(new ew("Duszek (gdzie widzi cię serwer)", true));
   public final ey e = this.a(new ey("Kolor duszka", 10475775));
   private final Deque<bi.a> h = new ArrayDeque<>();
   private ClientLevel i;
   private ClientPacketListener j;
   private boolean k;
   private long l;
   private volatile Vec3 m;
   private volatile float n;
   private volatile float o;
   private Vec3 p;
   private float q;
   private float r;
   private long s;

   public bi() {
      super("fakelag", "FakeLag", "Opóźnia twoje pakiety jak prawdziwy lag: inni widzą cię tam, gdzie byłeś przed chwilą.", ar.c, -1, false);
   }

   @Override
   public boolean a_() {
      return false;
   }

   public synchronized boolean a(Packet<?> var1) {
      if (!this.k && this.m()) {
         Minecraft var2 = Minecraft.getInstance();
         if (!this.d(var2)) {
            this.h.clear();
            this.i = var2.level;
            this.j = var2.getConnection();
            this.m = null;
         }

         if (var2.player != null && this.i != null && this.j != null) {
            long var3 = System.nanoTime();
            if (var3 < this.l) {
               this.c(var1);
               return false;
            } else if (!(var1 instanceof ServerboundAcceptTeleportationPacket) && (!this.b.b() || !b(var1)) && this.h.size() < 1000) {
               this.a(var3);
               this.h.add(new bi.a(var1, var3 + this.a.d().longValue() * 1000000L));
               return true;
            } else {
               this.g();
               this.c(var1);
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean b(Packet<?> var0) {
      return var0 instanceof ServerboundAttackPacket
         || var0 instanceof ServerboundInteractPacket
         || var0 instanceof ServerboundUseItemOnPacket
         || var0 instanceof ServerboundUseItemPacket
         || var0 instanceof ServerboundSwingPacket
         || var0 instanceof ServerboundSetCarriedItemPacket
         || var0 instanceof ServerboundContainerClickPacket;
   }

   private void c(Packet<?> var1) {
      if (var1 instanceof ServerboundMovePlayerPacket var2) {
         if (var2.hasPosition()) {
            this.m = new Vec3(var2.getX(0.0), var2.getY(0.0), var2.getZ(0.0));
         }

         this.n = var2.getYRot(this.n);
         this.o = var2.getXRot(this.o);
      }
   }

   public synchronized void e() {
      if (this.m()) {
         this.h.removeIf(var0 -> !(var0.a() instanceof ServerboundKeepAlivePacket) && !(var0.a() instanceof ServerboundPongPacket));
         this.g();
         this.m = null;
         this.p = null;
         this.l = System.nanoTime() + 250000000L;
      }
   }

   public synchronized void f() {
      if (this.m() && this.c.b()) {
         this.g();
      }
   }

   @Override
   public void b(Minecraft var1) {
      this.a(System.nanoTime());
   }

   @Override
   public void a(Minecraft var1) {
      this.a(System.nanoTime());
   }

   @Override
   public void a(GuiGraphicsExtractor var1, float var2) {
      this.a(System.nanoTime());
   }

   @Override
   protected synchronized void b() {
      this.g();
      this.i = null;
      this.j = null;
      this.m = null;
      this.p = null;
      this.l = 0L;
   }

   @Override
   public void a(eu var1) {
      Minecraft var2 = Minecraft.getInstance();
      Vec3 var3 = this.m;
      if (this.d.b() && var3 != null && var2.player != null) {
         long var4 = System.nanoTime();
         double var6 = Math.min(0.1, (var4 - this.s) / 1.0E9);
         this.s = var4;
         if (this.p == null || this.p.distanceToSqr(var3) > 64.0) {
            this.p = var3;
            this.q = this.n;
         }

         double var8 = 1.0 - Math.exp(-var6 * 25.0);
         Vec3 var10 = this.p.lerp(var3, var8);
         this.r = this.r + (float)var10.subtract(this.p).length() * 2.2F;
         boolean var11 = var10.distanceToSqr(this.p) > 1.0E-6;
         this.p = var10;
         float var12 = (this.n - this.q) % 360.0F;
         if (var12 > 180.0F) {
            var12 -= 360.0F;
         }

         if (var12 < -180.0F) {
            var12 += 360.0F;
         }

         this.q += var12 * (float)var8;
         double var13 = Math.sqrt(this.p.distanceToSqr(var2.player.position()));
         float var15 = (float)Math.max(0.0, Math.min(1.0, (var13 - 0.25) / 0.5)) * 0.55F;
         eo.a(var1, eo.a(var2.player), this.p, new eo.b(this.q, this.o, var11 ? (float)Math.sin(this.r) * 0.6F : 0.0F, 0.05F), 1.0, eu.a(this.e.d(), var15));
      } else {
         this.p = null;
      }
   }

   private boolean d(Minecraft var1) {
      return this.i != null && var1.level == this.i && var1.getConnection() == this.j;
   }

   private synchronized void a(long var1) {
      while (!this.h.isEmpty() && this.h.peek().b() <= var1) {
         this.h();
      }
   }

   private synchronized void g() {
      while (!this.h.isEmpty()) {
         this.h();
      }
   }

   private void h() {
      bi.a var1 = this.h.poll();
      if (!this.d(Minecraft.getInstance())) {
         this.h.clear();
      } else {
         this.k = true;

         try {
            this.j.send(var1.a());
            this.c(var1.a());
         } finally {
            this.k = false;
         }
      }
   }

   record a(Packet<?> a, long b) {
   }
}
