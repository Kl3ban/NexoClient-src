package nx;

import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

// License system REMOVED at the mod author's request (clean-src rebuild).
//
// The original LicenseManager (this class in the shipped jar) did all of:
//   - derived a hardware ID (Windows MachineGuid via `reg query`,
//     macOS IOPlatformUUID via `ioreg`, Linux /etc/machine-id, CPU info,
//     SHA-256 hashed) and sent it with the license key to a Supabase
//     backend (POST /rest/v1/rpc/activate_license, every 15 minutes too),
//   - stored key+hwid in config/license.properties,
//   - gated every module (cn.m()) and the ClickGUI behind a valid license.
//
// This stub keeps the exact public API used by the rest of the mod
// (a(Path), a(), b(), c(), d(), e(), a(String), a(String, String) and the
// nested enum/exception types below) so that every other file compiles
// and behaves exactly as it did in the licensed state:
//   - a()  -> always true, so all modules/ClickGUI work without a key,
//   - a(Path) -> no-op: no license.properties is read or written,
//   - b()/c() -> empty: no HWID is collected any more,
//   - d() -> null: features that need the licensed Supabase backend
//     (Party in ea, social sync in eb) take their original "no license"
//     code path and stay offline instead of calling the network,
//   - a(String, String) (the old RPC transport) -> throws, performs no
//     network IO at all.
// See RAPORT-CLEAN-SRC.md in the project root for details.
public final class r {
   private r() {
   }

   public static void a(Path var0) {
      // No-op: license file loading and HWID computation removed.
   }

   public static boolean a() {
      return true;
   }

   public static String b() {
      return "";
   }

   public static String c() {
      return "";
   }

   public static String d() {
      return null;
   }

   public static boolean e() {
      return false;
   }

   public static CompletableFuture<r.a> a(String var0) {
      return CompletableFuture.completedFuture(r.a.a);
   }

   public static String a(String var0, String var1) {
      throw new b(0, "license-system-removed");
   }

   public static enum a {
      a("Licencja aktywna!"),
      b("Nieprawidłowy klucz."),
      c("Ten klucz został zablokowany."),
      d("Ten klucz jest już przypisany do innego komputera."),
      e("Brak połączenia z serwerem licencji."),
      f("Mod nie ma ustawionego adresu Supabase (LicenseManager.java).");

      public final String g;

      private a(String var3) {
         this.g = var3;
      }
   }

   public static final class b extends RuntimeException {
      public final int a;

      public b(int var1, String var2) {
         super(var2);
         this.a = var1;
      }
   }
}
