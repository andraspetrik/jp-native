# jp-native: az első verzió specifikációja

Dátum: 2026-12-25
Állapot: jóváhagyásra vár

## Cél

Nyílt forráskódú, offline is teljes értékű jegyzetapp közös Compose Multiplatform felülettel asztali gépre (macOS, Windows, Linux), Androidra és iOS-re.

A projekt három, külön is használható lépésből áll. Ez a dokumentum csak az elsőt írja le.

1. **Alap jegyzetapp** (ez a dokumentum)
2. Markdown-előnézet, `.md` import és export
3. Joplin-kompatibilis szinkronizáció

## Az első verzió funkciói

- Jegyzet létrehozása, szerkesztése, áthelyezése másik jegyzetfüzetbe
- Jegyzetfüzet létrehozása, átnevezése, egymásba ágyazása
- Törlés a lomtárba, visszaállítás, végleges törlés megerősítéssel
- Keresés a jegyzetek címében és szövegében
- Automatikus mentés

Nincs benne: Markdown-előnézet, import és export, szinkronizáció, titkosítás, címkék, csatolmányok, teendők.

## Felépítés

| Modul | Feladat | Függ ettől |
|---|---|---|
| `core` | Adatmodell, adatbázis, `NoteRepository`, keresés | – |
| `ui` | Közös Compose képernyők, állapotkezelés | `core` |
| `androidApp` | Android-indítóprojekt | `ui` |
| `desktopApp` | Asztali indítóprojekt (JVM) | `ui` |
| `iosApp` | Xcode-indítóprojekt | `ui` |

- A `ui` csak a `NoteRepository` interfészen át éri el az adatokat, az adatbázist nem ismeri.
- Adatbázis: SQLDelight. Aszinkron működés: coroutines és Flow.
- A függőségeket kézzel, konstruktoron át adjuk át, keretrendszer nélkül.
- Csomagnév: `io.github.andraspetrik.jpnative` (kötőjel nem lehet benne).
- A build JDK 21-et használ, Gradle wrapperrel. A függőségek pontos verzióját a megvalósítási terv rögzíti.

## Adatmodell

| `note` mező | Jelentés |
|---|---|
| `id` | 32 karakteres, kisbetűs hexadecimális azonosító |
| `parent_id` | A jegyzetfüzet azonosítója |
| `title` | Cím |
| `body` | Markdown-szöveg |
| `created_time`, `updated_time` | Unix-idő ezredmásodpercben |
| `deleted_time` | A lomtárba helyezés ideje, 0, ha nincs törölve |

A `folder` tábla mezői: `id`, `parent_id` (gyökérszinten üres), `title`, `created_time`, `updated_time`, `deleted_time`.

Szabályok:

- Minden jegyzet pontosan egy jegyzetfüzetben van. Első indításkor létrejön egy alapértelmezett jegyzetfüzet.
- Jegyzetfüzet nem helyezhető át saját magába vagy a leszármazottjába.
- Jegyzetfüzet törlésekor a teljes tartalma a lomtárba kerül, azonos `deleted_time` értékkel. Visszaállításkor az ugyanazzal az értékkel törölt tartalom is visszajön.
- Ha visszaállításkor a szülő jegyzetfüzet még törölt vagy már nem létezik, a jegyzet az első nem törölt jegyzetfüzetbe, a jegyzetfüzet a gyökérszintre kerül. Ha nincs nem törölt jegyzetfüzet, létrejön egy új alapértelmezett.
- A végleges törlés eltávolítja a sort. A szinkronhoz szükséges törlési napló a harmadik lépés feladata.

## Felület

- Széles ablakban három panel: jegyzetfüzetek, jegyzetlista, szerkesztő.
- Keskeny képernyőn ugyanezek külön képernyők, vissza-navigációval.
- A lista módosítási idő szerint csökkenő sorrendű.
- A keresés a kis- és nagybetűt nem különbözteti meg, az ékezetes betűknél sem, és a lomtárban lévő jegyzeteket kihagyja.
- A felület nyelve magyar és angol, a rendszer nyelve szerint, minden más nyelvnél angol.

## Adatáramlás

1. A felület Flow-n keresztül figyeli a listát és a megnyitott jegyzetet.
2. Gépeléskor a szöveg azonnal a szerkesztő állapotába kerül, majd 500 ms szünet után mentődik.
3. Jegyzetváltáskor, visszalépéskor és az app háttérbe kerülésekor a mentés azonnal megtörténik.
4. A mentés frissíti az `updated_time` értékét, a lista a Flow miatt magától frissül. Ha a tartalom nem változott, nincs mentés.

## Hibakezelés

- Sikertelen mentésnél látható hibaüzenet jelenik meg újrapróbálási lehetőséggel, a szöveg a szerkesztőben marad.
- Ha az adatbázis nem nyitható meg, hibaképernyő jelenik meg. Az app nem törli és nem írja felül a meglévő fájlt.
- Jegyzet tartalma nem kerülhet naplóba.

## Tesztelés és CI

- A `core` közös tesztjei JVM-en, Androidon és iOS-szimulátoron futnak valódi SQLite-adatbázissal: műveletek, lomtár, beágyazás, keresés ékezetekkel.
- Az automatikus mentés tesztjei virtuális időt használnak.
- A GitHub Actions minden pull requestnél lefuttatja a teszteket, és lebuildeli mindhárom alkalmazást.

## Licenc

AGPL-3.0-or-later, a teljes szöveg a `LICENSE` fájlban.

- Az App Store feltételei és az AGPL között ismert feszültség van. Amíg minden kód egyetlen szerzőé, ő dönthet a közzétételről. Külső hozzájárulások elfogadása előtt el kell dönteni, kell-e App Store-kivétel vagy hozzájárulói nyilatkozat.
- Joplin-kód átvétele előtt ellenőrizni kell az adott fájl licencét, és meg kell tartani a szerzői jogi jelzéseket.

## Mikor kész?

- Az app elindul asztali gépen, Android-emulátoron és iOS-szimulátoron.
- A felsorolt funkciók mindhárom platformon működnek, és a jegyzetek újraindítás után is megvannak.
- A tesztek és a CI sikeresek.
- A README leírja a célt, a buildelést, a licencet és a további lépéseket.
