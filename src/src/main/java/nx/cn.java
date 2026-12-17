package nx;

import com.mojang.blaze3d.platform.InputConstants.Type;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public abstract class cn {
   private static final Category a = Category.register(Identifier.fromNamespaceAndPath("nexoesp", "main"));
   public final String x;
   public final String y;
   public final String z;
   public final ar A;
   public final KeyMapping B;
   public final ez C;
   public final List<fc<?>> D = new ArrayList<>();
   private boolean b;

   protected cn(String var1, String var2, String var3, ar var4, int var5, boolean var6) {
      this.x = var1;
      this.y = var2;
      this.z = var3;
      this.A = var4;
      this.b = var6;
      this.B = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.nexoesp." + var1, Type.KEYSYM, var5, a));
      this.C = new ez(this.B);
   }

   protected cn(String var1, String var2, ar var3) {
      this.x = var1;
      this.y = var2;
      this.z = "";
      this.A = var3;
      this.B = null;
      this.C = null;
      this.b = true;
   }

   protected static KeyMapping c(String var0) {
      return KeyMappingHelper.registerKeyMapping(new KeyMapping("key.nexoesp." + var0, Type.KEYSYM, -1, a));
   }

   protected <S extends fc<?>> S a(S var1) {
      this.D.add(var1);
      return (S)var1;
   }

   public boolean m() {
      return this.b && r.a();
   }

   public void a_(boolean var1) {
      if (this.b != var1) {
         this.b = var1;
         if (var1) {
            this.c();
         } else {
            this.b();
         }
      }
   }

   protected final void n() {
      this.a_(false);
   }

   protected void c() {
   }

   protected void b() {
   }

   public void b(Minecraft var1) {
   }

   public void a(Minecraft var1) {
   }

   public void a(GuiGraphicsExtractor var1, float var2) {
   }

   public void a(eu var1) {
   }

   public boolean a_() {
      return true;
   }

   public void o() {
      this.a_(!this.b);
      cw.a(cw.a.a, this.y, this.b ? "Włączono" : "Wyłączono", this.b ? 4054148 : 14701909);
   }

   public boolean p() {
      return this.b;
   }

   public boolean b_() {
      return true;
   }

   public void a_(Minecraft var1) {
      if (r.a()) {
         this.o();
         nx.a.b();
         boolean var2 = co.aI != null && co.aI.m() && co.aI.a.b();
         if (var1.player != null && !var2) {
            var1.player.sendOverlayMessage(Component.literal(this.y + ": ").append(b(this.b)));
         }
      }
   }

   public static Component b(boolean var0) {
      return var0 ? Component.literal("WŁ").withStyle(ChatFormatting.GREEN) : Component.literal("WYŁ").withStyle(ChatFormatting.RED);
   }
}
