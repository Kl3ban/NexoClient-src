package pl.nexo.esp;

import com.mojang.brigadier.arguments.StringArgumentType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionResult;
import nx.a;
import nx.bn;
import nx.cf;
import nx.cn;
import nx.co;
import nx.de;
import nx.ec;
import nx.eg;
import nx.ek;
import nx.er;
import nx.es;
import nx.eu;
import nx.i;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NexoEspClient implements ClientModInitializer {
   public static final String MOD_ID = "nexoesp";
   public static final Logger LOGGER = LoggerFactory.getLogger("nexoesp");
   private static final Map<cn, Boolean> KEY_STATE = new HashMap<>();

   @Override
   public void onInitializeClient() {
      co.a();
      ek.a();
      this.registerCommands();
      ClientTickEvents.START_CLIENT_TICK.register(var0 -> {
         for (cn var2 : co.a) {
            if (var2.m()) {
               safe(var2, () -> var2.b(var0));
            }
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(var0 -> {
         for (cn var2 : co.a) {
            while (var2.B.consumeClick()) {
            }

            boolean var3 = cf.a(var0, var2.B);
            boolean var4 = KEY_STATE.getOrDefault(var2, false);
            KEY_STATE.put(var2, var3);
            if (var3 && !var4 && var0.gui.screen() == null) {
               var2.a_(var0);
            }
         }

         for (cn var8 : co.a) {
            if (var8.m()) {
               safe(var8, () -> var8.a(var0));
            }
         }

         eg.a(var0);

         try {
            bn.a(var0);
            es.a(var0.getWindow().handle());
            if (co.R != null) {
               co.R.e();
            }

            if (co.au != null) {
               co.au.d(var0);
            }

            if (co.aJ != null && !co.aJ.b.b() && var0.gui.screen() instanceof TitleScreen var7) {
               var0.gui.setScreen(new i(var7));
            }
         } catch (RuntimeException var5) {
            LOGGER.error("FluidWatcher rzucił wyjątek", (Throwable)var5);
         }
      });
      UseItemCallback.EVENT.register((var0, var1, var2) -> {
         if (var1.isClientSide()) {
            bn.a(var0.getItemInHand(var2));
         }

         return InteractionResult.PASS;
      });
      UseBlockCallback.EVENT.register((var0, var1, var2, var3) -> (InteractionResult)(co.g != null ? co.g.a(var0, var1, var2, var3) : InteractionResult.PASS));
      ClientPlayConnectionEvents.DISCONNECT.register((var0, var1) -> var1.execute(() -> {
         co.b();
         co.K.e();
      }));
      LevelRenderEvents.COLLECT_SUBMITS.register(er::a);
      LevelRenderEvents.COLLECT_SUBMITS.register(var0 -> eu.a(var0, var0x -> {
         for (cn var2 : co.a) {
            if (var2.m()) {
               safe(var2, () -> var2.a(var0x));
            }
         }

         eg.a(var0x);
      }));
      LivingEntityRenderLayerRegistrationCallback.EVENT.register((var0, var1, var2, var3) -> {
         if (var1 instanceof AvatarRenderer var4) {
            var2.register(new ec(var4));
         }
      });
      AttackEntityCallback.EVENT.register((var0, var1, var2, var3, var4) -> {
         if (var1.isClientSide()) {
            de.a(var0, var3);
            if (co.ax != null && co.ax.m()) {
               co.ax.a(var3);
            }

            if (co.T != null && co.T.m()) {
               co.T.a(var3);
            }

            if (co.W != null && co.W.m()) {
               co.W.a(var3);
            }

            if (co.X != null && co.X.m()) {
               co.X.a(var3);
            }
         }

         return InteractionResult.PASS;
      });
      HudElementRegistry.attachElementBefore(VanillaHudElements.CROSSHAIR, Identifier.fromNamespaceAndPath("nexoesp", "overlay"), (var0, var1) -> {
         float var2 = var1.getGameTimeDeltaPartialTick(true);

         for (cn var4 : co.a) {
            if (var4.m()) {
               safe(var4, () -> var4.a(var0, var2));
            }
         }
      });
   }

   private void registerCommands() {
      ClientCommandRegistrationCallback.EVENT
         .register(
            (var0, var1) -> var0.register(
               ClientCommands.literal("nexo")
                  .then(
                     ClientCommands.literal("config")
                        .then(ClientCommands.literal("save").then(ClientCommands.argument("nazwa", StringArgumentType.greedyString()).executes(var0x -> {
                           String var1x = StringArgumentType.getString(var0x, "nazwa");
                           boolean var2 = a.a(var1x);
                           feedback(var0x.getSource(), var2 ? "§aZapisano config §f" + var1x : "§cBłędna nazwa configu");
                           return 1;
                        })))
                        .then(ClientCommands.literal("load").then(ClientCommands.argument("nazwa", StringArgumentType.greedyString()).executes(var0x -> {
                           String var1x = StringArgumentType.getString(var0x, "nazwa");
                           boolean var2 = a.b(var1x);
                           feedback(var0x.getSource(), var2 ? "§aWczytano config §f" + var1x : "§cNie znaleziono configu §f" + var1x);
                           return 1;
                        })))
                        .then(ClientCommands.literal("delete").then(ClientCommands.argument("nazwa", StringArgumentType.greedyString()).executes(var0x -> {
                           String var1x = StringArgumentType.getString(var0x, "nazwa");
                           boolean var2 = a.c(var1x);
                           feedback(var0x.getSource(), var2 ? "§aUsunięto config §f" + var1x : "§cNie znaleziono configu §f" + var1x);
                           return 1;
                        })))
                        .then(ClientCommands.literal("list").executes(var0x -> {
                           List var1x = a.f();
                           feedback(var0x.getSource(), var1x.isEmpty() ? "§7Brak zapisanych configów" : "§eConfigi: §f" + String.join(", ", var1x));
                           return 1;
                        }))
                        .executes(var0x -> {
                           feedback(var0x.getSource(), "§e/nexo config §7<save|load|delete|list> <nazwa>");
                           return 1;
                        })
                  )
            )
         );
   }

   private static void feedback(FabricClientCommandSource var0, String var1) {
      var0.sendFeedback(Component.literal("[Nexo] ").append(Component.literal(var1)));
   }

   private static void safe(cn var0, Runnable var1) {
      try {
         var1.run();
      } catch (RuntimeException var3) {
         LOGGER.error("Moduł {} rzucił wyjątek – wyłączam go", var0.y, var3);
         var0.a_(false);
      }
   }
}
