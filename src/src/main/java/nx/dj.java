package nx;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.core.ClientAsset.DownloadedTexture;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public class dj extends cn {
   public final fe a = this.a(new fe("Nick gracza", "", "wpisz nick i Enter", 16, true));
   public final ew b = this.a(new ew("Peleryna gracza", true));
   private static final HttpClient c = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).followRedirects(Redirect.NORMAL).build();
   private volatile PlayerSkin d;
   private String e = "";
   private boolean f;

   public dj() {
      super("skinchanger", "SkinChanger", "Zmienia twój skin na skin wybranego gracza (tylko u ciebie).", ar.d, -1, false);
   }

   public PlayerSkin e() {
      return this.m() ? this.d : null;
   }

   @Override
   protected void b() {
      this.e = "";
      this.d = null;
   }

   @Override
   public void a(Minecraft var1) {
      String var2 = this.a.d().trim();
      if (!var2.equalsIgnoreCase(this.e) && !this.f) {
         this.e = var2;
         if (var2.isEmpty()) {
            this.d = null;
         } else {
            this.f = true;
            CompletableFuture.<dj.a>supplyAsync(() -> this.a(var2)).whenComplete((var3, var4) -> var1.execute(() -> {
               this.f = false;
               if (var2.equalsIgnoreCase(this.a.d().trim())) {
                  if (var4 == null && var3 != null) {
                     try {
                        this.d = this.a(var1, var3);
                        cw.a(cw.a.e, "SkinChanger", "Skin: " + var3.a(), 5635976);
                     } catch (Exception var6) {
                        this.d = null;
                        cw.a(cw.a.e, "SkinChanger", "Zły plik skina: " + a(var6), 16733525);
                     }
                  } else {
                     this.d = null;
                     String var5 = var4 != null ? a(var4) : "nie ma takiego gracza";
                     cw.a(cw.a.e, "SkinChanger", "Nie udało się: " + var5, 16733525);
                  }
               }
            }));
         }
      }
   }

   private PlayerSkin a(Minecraft var1, dj.a var2) {
      String var3 = var2.a().toLowerCase(Locale.ROOT);
      Identifier var4 = Identifier.fromNamespaceAndPath("nexoesp", "skinchanger/skin_" + var3);
      NativeImage var5 = a(NativeImage.read(var2.b()));
      var1.getTextureManager().register(var4, new DynamicTexture(var4::toString, var5));
      Identifier var6 = null;
      if (var2.e() != null) {
         var6 = Identifier.fromNamespaceAndPath("nexoesp", "skinchanger/cape_" + var3);
         var1.getTextureManager().register(var6, new DynamicTexture(var6::toString, NativeImage.read(var2.e())));
      }

      return new PlayerSkin(
         new DownloadedTexture(var4, var2.c()),
         var6 != null ? new ResourceTexture(var6, var6) : null,
         null,
         var2.d() ? PlayerModelType.SLIM : PlayerModelType.WIDE,
         false
      );
   }

   private static NativeImage a(NativeImage var0) {
      if (var0.getWidth() == 64 && var0.getHeight() == 32) {
         NativeImage var1 = new NativeImage(64, 64, true);
         var1.copyFrom(var0);
         var0.close();
         var1.fillRect(0, 32, 64, 32, 0);
         var1.copyRect(4, 16, 16, 32, 4, 4, true, false);
         var1.copyRect(8, 16, 16, 32, 4, 4, true, false);
         var1.copyRect(0, 20, 24, 32, 4, 12, true, false);
         var1.copyRect(4, 20, 16, 32, 4, 12, true, false);
         var1.copyRect(8, 20, 8, 32, 4, 12, true, false);
         var1.copyRect(12, 20, 16, 32, 4, 12, true, false);
         var1.copyRect(44, 16, -8, 32, 4, 4, true, false);
         var1.copyRect(48, 16, -8, 32, 4, 4, true, false);
         var1.copyRect(40, 20, 0, 32, 4, 12, true, false);
         var1.copyRect(44, 20, -8, 32, 4, 12, true, false);
         var1.copyRect(48, 20, -16, 32, 4, 12, true, false);
         var1.copyRect(52, 20, -8, 32, 4, 12, true, false);
         return var1;
      } else {
         return var0;
      }
   }

   private dj.a a(String var1) {
      try {
         JsonObject var2 = d("https://api.minecraftservices.com/minecraft/profile/lookup/name/" + var1);
         if (var2 == null) {
            var2 = d("https://api.mojang.com/users/profiles/minecraft/" + var1);
         }

         if (var2 != null && var2.has("id")) {
            String var3 = var2.get("id").getAsString().replace("-", "");
            String var4 = var2.has("name") ? var2.get("name").getAsString() : var1;
            JsonObject var5 = d("https://sessionserver.mojang.com/session/minecraft/profile/" + var3);
            if (var5 == null) {
               throw new RuntimeException("brak profilu gracza");
            } else {
               JsonObject var6 = null;
               JsonArray var7 = var5.getAsJsonArray("properties");
               if (var7 != null) {
                  for (JsonElement var9 : var7) {
                     JsonObject var10 = var9.getAsJsonObject();
                     if ("textures".equals(var10.get("name").getAsString())) {
                        String var11 = new String(Base64.getDecoder().decode(var10.get("value").getAsString()), StandardCharsets.UTF_8);
                        var6 = JsonParser.parseString(var11).getAsJsonObject().getAsJsonObject("textures");
                     }
                  }
               }

               if (var6 != null && var6.has("SKIN")) {
                  JsonObject var17 = var6.getAsJsonObject("SKIN");
                  String var18 = b(var17.get("url").getAsString());
                  boolean var19 = var17.has("metadata")
                     && var17.getAsJsonObject("metadata").has("model")
                     && "slim".equals(var17.getAsJsonObject("metadata").get("model").getAsString());
                  byte[] var20 = e(var18);
                  byte[] var12 = null;
                  if (this.b.b() && var6.has("CAPE")) {
                     try {
                        var12 = e(b(var6.getAsJsonObject("CAPE").get("url").getAsString()));
                     } catch (Exception var14) {
                     }
                  }

                  return new dj.a(var4, var20, var18, var19, var12);
               } else {
                  throw new RuntimeException(var4 + " ma domyślny skin");
               }
            }
         } else {
            return null;
         }
      } catch (RuntimeException var15) {
         throw var15;
      } catch (Exception var16) {
         throw new RuntimeException("brak połączenia z Mojang", var16);
      }
   }

   private static String b(String var0) {
      return var0.startsWith("http://") ? "https://" + var0.substring(7) : var0;
   }

   private static JsonObject d(String var0) {
      HttpResponse var1 = c.send(f(var0), BodyHandlers.ofString());
      return var1.statusCode() == 200 && !((String)var1.body()).isBlank() ? JsonParser.parseString((String)var1.body()).getAsJsonObject() : null;
   }

   private static byte[] e(String var0) {
      HttpResponse var1 = c.send(f(var0), BodyHandlers.ofByteArray());
      if (var1.statusCode() != 200) {
         throw new RuntimeException("nie pobrano tekstury (" + var1.statusCode() + ")");
      } else {
         return (byte[])var1.body();
      }
   }

   private static HttpRequest f(String var0) {
      return HttpRequest.newBuilder(URI.create(var0)).timeout(Duration.ofSeconds(10L)).header("User-Agent", "NexoClient").GET().build();
   }

   private static String a(Throwable var0) {
      Throwable var1 = var0;

      while (var1.getCause() != null && (var1.getMessage() == null || var1.getMessage().startsWith("java."))) {
         var1 = var1.getCause();
      }

      return var1.getMessage() == null ? var1.getClass().getSimpleName() : var1.getMessage().replaceFirst("^[\\w.]+Exception: ", "");
   }

   record a(String a, byte[] b, String c, boolean d, byte[] e) {
   }
}
