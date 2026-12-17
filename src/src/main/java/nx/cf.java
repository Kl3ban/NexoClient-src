package nx;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class cf {
   private cf() {
   }

   public static boolean a(Minecraft var0, KeyMapping var1) {
      Key var2 = KeyMappingHelper.getBoundKeyOf(var1);
      if (var2 != InputConstants.UNKNOWN && var2.getValue() != -1) {
         long var3 = var0.getWindow().handle();
         if (var2.getType() == Type.MOUSE) {
            return GLFW.glfwGetMouseButton(var3, var2.getValue()) == 1;
         } else {
            return var2.getType() == Type.SCANCODE ? false : InputConstants.isKeyDown(var0.getWindow(), var2.getValue());
         }
      } else {
         return false;
      }
   }
}
