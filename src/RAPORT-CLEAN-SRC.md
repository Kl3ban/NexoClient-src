# Nexo Client — raport clean src + usunięcie licencji

Data: 2026-12-17. Źródło: `NexoClient-MC26.2-1.0.0.jar` (Fabric, MC 26.2, Java 25).

## Co gdzie leży

| Plik | Opis |
|---|---|
| `C:\Users\x\Downloads\nexzo\NexoClient-MC26.2-1.0.0.jar` | **Gotowy mod bez licencji — wrzuć do folderu `mods`.** Rozmiar 6 048 486 B, SHA-256 `59A2EEC99D62FD2CDF514B65FF4C8E93EDADD410C61139E0180C663312244C42` |
| `C:\Users\x\Downloads\nexzo\NexoClient-MC26.2-1.0.0.ORIGINAL-backup.jar` | Backup oryginalnego JAR-a (nietknięty, SHA-256 `7ADFCD58DF80684F7A2FAC01B153B46E3FB65BDD12584DFB16D9A13BD2FF8C87`) |
| `C:\Users\x\Downloads\nexzo\NexoClient-src-clean\` | Odzyskane src (208 plików `.java` + 170 zasobów), `build.gradle`/`settings.gradle`/`gradle.properties` odtworzone z wersji w MANIFEST.MF |

## Stan src w procentach

- **Odzyskana treść: 100%** — wszystkie 281 klas z JAR-a ma odpowiednik w źródłach
  (208 plików `.java`; klasy wewnętrzne scalone do plików klas zewnętrznych,
  minus 1 usunięty ekran licencji `nx/j`), zasoby 170/170 (grafiki, fonty,
  shadery, dźwięki, `fabric.mod.json`, `nexoesp.mixins.json`).
- **Licencja usunięta w src: 100%** miejsc (patrz niżej).
- **Pliki kompilujące się bez błędów: 158/208 ≈ 76%.** Pozostałe 50 plików ma
  łącznie ~367 błędów javac. To artefakty obfuskacji: jednoliterowe nazwy klas
  wewnętrznych kolidują z polami klas zewnętrznych (np. `cw.a`, `c.b`, `ea.b/c/d/e`,
  `bg.b` — w bytecode to legalne, w składni Javy niejednoznaczne), plus porozrzucane
  brakujące casty/parensy dekompilatora. **JAR poniżej zbudowano metodą patcha
  bytecode oryginału, a nie rekompilacji tego src — dzięki temu reszta moda działa
  dokładnie 1:1 tak jak oryginał.** Żeby zbudować JAR z samego src, trzeba najpierw
  naprawić te kolizje (zmiana nazw typów zagnieżdżonych, np. `cw.a` → `cw.a_`).

## Czy oryginał był wirusem? Nie — był autorski system licencji

Pełna dekompilacja i skan wszystkich 281 klas. Nie znaleziono: kradzieży tokena
sesji Minecrafta, ciasteczek/haseł przeglądarek, webhooków Discorda/Telegamu,
pobierania i wykonywania plików, ukrywania procesów, klas ładujących kod z sieci,
natywnych bibliotek ani ukrytych payloadów w zasobach (wszystkie PNG/TTF/OGG/shadery
mówią się z typami plików, brak zagnieżdżonych ZIP/ELF/MZ).

Znaleziono za to Twój system licencyjny (`nx/r`, w oryginale `LicenseManager`):

- HWID liczony z `MachineGuid` (Windows, przez `reg query`), `IOPlatformUUID`
  (macOS, `ioreg`) albo `/etc/machine-id` (Linux) + CPU/arch, SHA-256.
- Wysyłka pary klucz+HWID do Supabase: `POST /rest/v1/rpc/activate_license`,
  dodatkowo co 15 minut (watcher), zapis w `config/license.properties`.
- Party (`nx/ea`) i social/sync znajomych (`nx/eb`) wysyłają ten sam klucz+HWID
  z nickiem, listą znajomych, aktualnym serwerem i wiadomościami party.
- Jedyny inny ruch sieciowy: SkinChanger (`nx/dj`) pobiera teksturę skina z API
  Mojanga (bez wysyłania czegokolwiek wrażliwego).
- Zapis plików tylko we własnym katalogu config moda.

## Co usunięto (i w src, i w JAR-ze)

- `nx/r` = stub bez sieci, bez HWID, bez procesów, bez plików:
  `a()` zawsze `true` (moduły i ClickGUI działają bez klucza),
  `a(Path)` no-op, `b()/c()` puste, `d()` = `null`,
  transport RPC `a(String,String)` tylko rzuca wyjątek (zero ruchu sieciowego).
  Sygnatury zgodne 1:1 z oryginałem (zweryfikowano `javap` + test JVM 7/7 PASS).
- Ekran licencji `nx/j`: usunięty z src; w JAR-ze klasa zostaje, ale jest
  nieosiągalna (bramka `r.a()` jest zawsze prawdziwa, ClickGUI otwiera się wprost).
- `nx/at`: otwieranie ClickGUI bezwarunkowo na `nx/c`.
- `nx/ea`/`nx/eb`: usunięte `p_key`/`p_hwid` z payloadów (w src; w JAR-ze party/social
  i tak nie łączą się z siecią — patrz niżej).
- Poprawki dekompilacji w src: `nx/do` → `nx/do_` (`do` to słowo kluczowe Javy),
  naprawione `nx/es` (dekompilator zepsuł blok `finally`), `nx/ff` rekord→klasa
  (accessory po obfuskacji kolidują z deklaracją rekordu).

## Jak powstał gotowy JAR

Wymienione tylko 4 z 452 wpisów; pozostałe 448 bajt w bajt jak w oryginale:

1. `nx/r.class`, `nx/r$a.class`, `nx/r$b.class` — skompilowany stub powyżej
   (jedyna różnica sygnatury: `r$b extends RuntimeException` zamiast `Exception`,
   co jest kompatybilne ze wszystkimi miejscami `catch (r.b …)`).
2. `nx/ea.class` — ASM: podmiana 3 stałych napisów
   (`Brak aktywnej licencji` → `Party niedostępne (usunięto system licencji)`,
   `bad_nick` → `license-system-removed`, `Nieprawidłowy nick` → ten sam tekst
   niedostępności). Bez zmian instrukcji.

Weryfikacja JAR-a: integralność ZIP OK, 281 klas, skan stringów — **0 trafień**:
brak `supabase.co`, klucza `sb_publishable_…`, `MachineGuid`, `ProcessBuilder`,
`activate_license`, `license.properties`, `HttpURLConnection`. Zostały tylko 3 adresy
API Mojanga od SkinChangera. W `ea`/`eb` zostały martwe stałe nazw kluczy
`p_key`/`p_hwid`, ale żaden kod ich nie wyśle (jedyny transport to stub, który rzuca).

## Co działa 1:1, a co nie

Działa identycznie jak oryginał z aktywną licencją: ClickGUI (prawy Shift),
wszystkie moduły ESP/KillAura/Utility/HUD/makra/lokalne waypointy/przyjaciele
lokalnie, SkinChanger, dźwięki, fonty, konfiguracja `nexoesp.json`.

**Nie działa (i nie może bez dodania własnego backendu): Party i sync social
znajomych.** Te funkcje były autoryzowane po stronie serwera Supabase parą
klucz+HWID, więc po usunięciu licencji celowo zostają offline: poll party od razu
zwraca `Party niedostępne (usunięto system licencji)`, sync znajomych nic nie wysyła.
Jeśli chcesz je przywrócić, podmień stub `nx/r` na własną obsługę backendu.

## Budowanie z src (opcjonalnie)

Wymaga JDK 25 i Gradle 9.8.2 (`gradle build`). Wersje w `gradle.properties` pochodzą
z MANIFEST.MF oryginału: Loom 1.19.7, Loader 0.20.1, Minecraft 26.2,
Fabric API 0.161.2+26.2. MC 26.2 jest nieobfuskowany, dlatego w `build.gradle`
nie ma `officialMojangMappings()` (Loom to odrzuca). Pamiętaj o ~367 błędach
kolizji nazw w 50 plikach (76% plików jest czystych) — JAR powyżej ich nie wymaga,
bo powstał z oryginalnego bytecode.
