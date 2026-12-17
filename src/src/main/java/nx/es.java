package nx;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

// Cleaned-up decompilation: Vineflower emitted a broken semaphore/finally
// reconstruction for this method (with an infinite loop). This version
// preserves the original bytecode behaviour (verified against CFR 0.152):
// load icon_16..256.png from the mod resources, set them as the window
// icon once, then free all native image buffers.
public final class es {
   private static final int[] b = new int[]{16, 24, 32, 48, 64, 128, 256};
   private static boolean c;
   public static boolean a;

   private es() {
   }

   public static void a(long var0) {
      if (c || var0 == 0L) {
         return;
      }

      c = true;
      ByteBuffer[] var2 = new ByteBuffer[b.length];
      GLFWImage.Buffer var3 = GLFWImage.malloc(b.length);

      try {
         for (int var4 = 0; var4 < b.length; var4++) {
            ByteBuffer var5 = a("/assets/nexoesp/window/icon_" + b[var4] + ".png");

            try (MemoryStack var6 = MemoryStack.stackPush()) {
               IntBuffer var7 = var6.mallocInt(1);
               IntBuffer var8 = var6.mallocInt(1);
               IntBuffer var9 = var6.mallocInt(1);
               var2[var4] = STBImage.stbi_load_from_memory(var5, var7, var8, var9, 4);
               if (var2[var4] == null) {
                  throw new IllegalStateException(STBImage.stbi_failure_reason());
               }

               ((GLFWImage)var3.get(var4)).set(var7.get(0), var8.get(0), var2[var4]);
            } finally {
               MemoryUtil.memFree(var5);
            }
         }

         GLFW.glfwSetWindowIcon(var0, var3);
         a = true;
      } catch (Throwable var10) {
         System.err.println("[Nexo] Nie udało się ustawić ikony okna: " + var10);
      } finally {
         var3.close();

         for (ByteBuffer var11 : var2) {
            if (var11 != null) {
               STBImage.stbi_image_free(var11);
            }
         }
      }
   }

   private static ByteBuffer a(String var0) {
      try (InputStream var1 = es.class.getResourceAsStream(var0)) {
         if (var1 == null) {
            throw new FileNotFoundException(var0);
         }

         byte[] var2 = var1.readAllBytes();
         ByteBuffer var3 = MemoryUtil.memAlloc(var2.length);
         var3.put(var2).flip();
         return var3;
      }
   }
}
