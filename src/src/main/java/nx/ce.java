package nx;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

public class ce extends bx {
   private static final int c = 11;
   public final ew a = this.a(new ew("Tylko włączone moduły", false));
   public final ew b = this.a(new ew("Tło", true));

   public ce() {
      super("keybindshud", "Keybindy", "Moduły i ich klawisze, cały czas na ekranie.", -1, false, 1.0, 0.5);
   }

   private List<ce.a> q() {
      List var1 = co.a
         .stream()
         .filter(var1x -> !var1x.B.isUnbound() && (!this.a.b() || var1x.b_() && var1x.m()))
         .map(var0 -> new ce.a(var0.y, "[" + var0.C.b() + "]", var0.b_() && var0.m()))
         .toList();
      return var1.isEmpty() ? List.of(new ce.a(this.a.b() ? "Nic nie jest włączone" : "Brak przypisanych klawiszy", "", false)) : var1;
   }

   @Override
   public int e() {
      Font var1 = ef.a();
      int var2 = 90;

      for (ce.a var4 : this.q()) {
         var2 = Math.max(var2, 12 + ef.a(en.a(var4.a())) + 10 + ef.b(var4.b()));
      }

      return var2;
   }

   @Override
   public int f() {
      return 18 + this.q().size() * 11;
   }

   @Override
   protected void a(GuiGraphicsExtractor var1, float var2, boolean var3) {
      if (!by.a(Minecraft.getInstance(), var3)) {
         Font var4 = ef.a();
         int var5 = this.e();
         if (this.b.b()) {
            en.c(var1, 0, 0, var5, this.f());
         }

         int var6 = en.a(var1, var4, 0, 1, var5, "Keybindy") + 2;

         for (ce.a var8 : this.q()) {
            ef.a(var1, (Component)(var8.c() ? en.a(var8.a()) : Component.literal(var8.a())), 6.0, (double)var6, var8.c() ? en.b() : -1775376);
            ef.a(var1, var8.b(), (double)(var5 - 6 - ef.b(var8.b())), (double)var6, var8.c() ? en.a() : -1775376);
            var6 += 11;
         }
      }
   }

   record a(String a, String b, boolean c) {
   }
}
