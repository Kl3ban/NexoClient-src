package nx;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class bs extends cn {
   public final ey a = this.a(new ey("Kolor", 6086911));
   public final ew b = this.a(new ew("Tęczowy", false));
   public final fb c = this.a(new fb("Rozmiar", 0.8, 0.3, 2.0, 0.1, " m"));
   public final fb d = this.a(new fb("Czas", 16.0, 6.0, 40.0, 1.0, " t"));

   public bs() {
      super("hitbubbles", "HitBubbles", "Bąbel w miejscu trafienia.", ar.d, -1, false);
   }

   public void a(Entity var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (var2.player != null) {
         Vec3 var3 = var2.player.getEyePosition();
         AABB var4 = var1.getBoundingBox();
         Vec3 var5 = new Vec3(
            Math.max(var4.minX, Math.min(var3.x, var4.maxX)),
            Math.max(var4.minY + (var4.maxY - var4.minY) * 0.4, Math.min(var3.y - 0.2, var4.maxY - 0.2)),
            Math.max(var4.minZ, Math.min(var3.z, var4.maxZ))
         );
         Vec3 var6 = var3.subtract(var5);
         var6 = var6.length() < 0.001 ? eg.b : var6.normalize();
         this.a(var5.add(var6.scale(0.1)), var6);
      }
   }

   private void a(Vec3 var1, Vec3 var2) {
      int var3 = this.b.b() ? eu.a(eg.a.nextDouble()) : this.a.d();
      int var4 = eu.a(var3, 16777215, 0.5);
      float var5 = this.c.d().floatValue();
      int var6 = this.d.d().intValue();
      eg.b(eu.f, var1, var2, var6).a(var5 * 0.1F, var5).a(var4, var3).a(0.95F).b(0.0F, 0.6F);
      eg.b(eu.a, var1, var2, var6).a(var5 * 0.1F, var5 * 0.9F).a(var3).a(0.3F).b(0.0F, 0.8F);
      eg.b(eu.f, var1.add(var2.scale(0.05)), var2, var6).a(var5 * 0.05F, var5 * 0.6F).a(var4).a(0.6F).b(0.0F, 0.7F).c(2);

      for (int var7 = 0; var7 < 8; var7++) {
         eg.a(var1, new Vec3(eg.a(0.07), eg.a(0.07) + 0.02, eg.a(0.07)), var6 + eg.a.nextInt(8))
            .a(eu.f)
            .a(0.02F, 0.05F + eg.a.nextFloat() * 0.06F)
            .a(var4, var3)
            .a(0.8F)
            .a(-0.003)
            .b(0.9)
            .b(0.1F, 0.4F);
      }
   }
}
