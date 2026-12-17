package nx;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GlyphSource;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Font.Provider;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.glyphs.EffectGlyph;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FontDescription;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import pl.nexo.esp.mixin.FontManagerAccessor;
import pl.nexo.esp.mixin.MinecraftClientAccessor;
import pl.nexo.esp.mixin.TextRendererAccessor;

public final class ef {
   static final Identifier b = c("bold");
   public static final int a = 6;
   private static final Map<String, Font> c = new HashMap<>();
   static Map<Identifier, FontSet> d;
   private static float e = 1.0F;
   private static final Set<GpuTextureView> f = Collections.newSetFromMap(new WeakHashMap<>());

   private ef() {
   }

   private static Identifier c(String var0) {
      return Identifier.fromNamespaceAndPath("nexoesp", var0);
   }

   public static float a(float var0) {
      float var1 = e;
      e = var0;
      return var1;
   }

   private static double e(float var0) {
      return Minecraft.getInstance().getWindow().getGuiScale() * e * var0;
   }

   public static int b(float var0) {
      return Math.max(1, Math.min(6, (int)Math.ceil(e(var0) - 0.01)));
   }

   private static String a(String var0, float var1) {
      double var2 = e(var1) * 4.0;
      long var4 = Math.round(var2);
      if (var4 > 4L && var4 < 16L && var4 % 4L != 0L && Math.abs(var2 - var4) < 0.02) {
         return "q" + var0 + var4;
      } else {
         int var6 = b(var1);
         return (Math.abs(e(var1) - var6) > 0.01 ? "s" : "") + var0 + var6;
      }
   }

   private static boolean b() {
      return co.aJ != null && co.aJ.d.b();
   }

   public static Font a() {
      return c(1.0F);
   }

   public static Font c(float var0) {
      Minecraft var1 = Minecraft.getInstance();
      if (!b()) {
         return var1.font;
      } else {
         try {
            if (d == null) {
               d = ((FontManagerAccessor)((MinecraftClientAccessor)var1).nexoesp$getFontManager()).nexoesp$getFontStorages();
            }

            String var2 = a("", var0);
            return !d.containsKey(c("montserrat_" + var2))
               ? var1.font
               : c.computeIfAbsent(
                  var2,
                  var1x -> a(
                     var1,
                     c("montserrat_" + var1x),
                     c("montserrat_" + (!var1x.startsWith("s") && !var1x.startsWith("q") ? "b" + var1x : var1x.charAt(0) + "b" + var1x.substring(1)))
                  )
               );
         } catch (RuntimeException var3) {
            return var1.font;
         }
      }
   }

   public static MutableComponent a(String var0) {
      MutableComponent var1 = Component.literal(var0);
      return b() ? var1.withStyle(var0x -> var0x.withFont(new Resource(b))) : var1.withStyle(ChatFormatting.BOLD);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, boolean var2, double var3, double var5, int var7, int var8) {
      double var9 = e(1.0F);
      float var11 = d(1.0F);
      Font var12 = c(var11);
      int var13 = (int)(var7 / var11);
      MutableComponent var14 = a(var1, var2);

      for (int var15 = var1.length(); var15 > 0 && var12.width(var14) > var13; var15--) {
         var14 = a(var1.substring(0, var15 - 1).stripTrailing() + "…", var2);
      }

      eq.a(var0, (float)(Math.round(var3 * var9) / var9), (float)(Math.round(var5 * var9) / var9), var11);
      var0.text(var12, var14, 0, 0, var8, false);
      eq.a(var0);
   }

   public static float d(float var0) {
      double var1 = e(var0);
      double var3 = b() && var1 < 4.0 ? Math.round(var1 * 4.0) / 4.0 : Math.round(var1);
      return (float)(Math.max(1.0, Math.min(6.0, var3)) / var1) * var0;
   }

   public static int a(Component var0) {
      float var1 = d(1.0F);
      return (int)Math.ceil(c(var1).width(var0) * var1 - 0.01);
   }

   public static int b(String var0) {
      return a(Component.literal(var0));
   }

   public static void a(GuiGraphicsExtractor var0, Component var1, double var2, double var4, int var6) {
      double var7 = e(1.0F);
      float var9 = d(1.0F);
      eq.a(var0, (float)(Math.round(var2 * var7) / var7), (float)(Math.round((var4 + 4.0F * (1.0F - var9)) * var7) / var7), var9);
      var0.text(c(var9), var1, 0, 0, var6, false);
      eq.a(var0);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, double var2, double var4, int var6) {
      a(var0, Component.literal(var1), var2, var4, var6);
   }

   public static void a(GuiGraphicsExtractor var0, String var1, double var2, double var4, float var6, int var7) {
      float var8 = a(e * var6);
      float var9 = d(1.0F);
      double var10 = e(1.0F) / var6;
      double var12 = c(var9).width(var1) * var9 * var6;
      a(var8);
      eq.a(var0, (float)(Math.round((var2 - var12 / 2.0) * var10) / var10), (float)(Math.round(var4 * var10) / var10), var6);
      a(var8 * var6);
      a(var0, var1, 0.0, 0.0, var7);
      a(var8);
      eq.a(var0);
   }

   private static MutableComponent a(String var0, boolean var1) {
      return var1 ? a(var0) : Component.literal(var0);
   }

   private static Font a(Minecraft var0, final Identifier var1, final Identifier var2) {
      final Provider var3 = ((TextRendererAccessor)var0.font).nexoesp$getFonts();
      return new Font(new Provider() {
         @Override
         public GlyphSource glyphs(FontDescription var1x) {
            if (var1x instanceof Resource var2x) {
               FontSet var3x = var2x.id().equals(ef.b) ? ef.d.get(var2) : (var2x.id().equals(Minecraft.DEFAULT_FONT) ? ef.d.get(var1) : null);
               if (var3x != null) {
                  return var3x.source(false);
               }
            }

            return var3.glyphs(var1x);
         }

         @Override
         public EffectGlyph effect() {
            return var3.effect();
         }
      });
   }

   public static void a(GpuTextureView var0) {
      f.add(var0);
   }

   public static boolean b(GpuTextureView var0) {
      return f.contains(var0);
   }
}
