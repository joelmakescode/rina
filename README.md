# rina

Ein Paper-Plugin für Minecraft **26.3**. Jedes Feature lebt in einem eigenen Paket und wird zentral beim Plugin-Start aktiviert.

## Features

| Feature | Was es tut |
|---|---|
| **Welcome** | Blendet die Standard-Join-Nachricht aus und schickt neuen Spielern eine eigene Begrüßung (konfigurierbar per MiniMessage). |
| **Starter Item** | Gibt Spielern beim **ersten** Join ein Startschwert mit eigenem Modell (`rina:test_sword`) in die Haupthand. |

## Voraussetzungen

- Java **25** (wird über die Gradle-Toolchain automatisch verwendet)
- Kein lokales Gradle nötig, der Wrapper (`./gradlew`) ist im Projekt enthalten
- Für das eigene Item-Modell: das Resource Pack im Client (siehe [Resource Pack](#resource-pack))

## Bauen, Starten, Testen

```bash
./gradlew build        # Plugin-JAR bauen (inkl. Tests) → build/libs/
./gradlew runServer    # Paper-26.3-Testserver im Ordner run/ starten
./gradlew test         # nur die Tests ausführen
```

Einen einzelnen Test laufen lassen:

```bash
./gradlew test --tests '*StarterItemServiceTest'
```

## Qualitätschecks und Pipeline

| Werkzeug | Prüft | Befehl |
|---|---|---|
| **Spotless** (palantir-java-format) | Formatierung von Java- und Gradle-Dateien | `./gradlew spotlessCheck` prüft, `./gradlew spotlessApply` formatiert |
| **PMD** (Regeln in `config/pmd/ruleset.xml`) | Toter Code und typische Fehlerquellen | `./gradlew pmdMain pmdTest` |
| **Commit-Checker** (`scripts/check-commit-msg.sh`) | Commit-Nachrichten nach [Conventional Commits](https://www.conventionalcommits.org/de/) | läuft als `commit-msg`-Hook |

`./gradlew check` führt Format-Check, Linter und Tests gemeinsam aus.

Den Commit-Checker einmal pro Klon aktivieren:

```bash
./gradlew installGitHooks
```

Danach werden Commits abgelehnt, deren erste Zeile nicht so aussieht: `<typ>(<bereich>): <beschreibung>`, z. B. `feat(starteritem): give sword only on first join`. Erlaubte Typen: `feat`, `fix`, `docs`, `style`, `refactor`, `perf`, `test`, `build`, `ci`, `chore`, `revert`.

Die GitHub-Actions-Pipeline (`.github/workflows/ci.yml`) läuft bei jedem Push auf `main` und bei Pull Requests. Sie führt `./gradlew check` aus und prüft die Commit-Nachrichten der neuen Commits.

## Projektstruktur

```
src/main/java/de/jmc/rina/
├── Rina.java                  # Einstiegspunkt: lädt Config, registriert und aktiviert alle Features
├── config/
│   └── RinaConfig.java        # liest und validiert config.yml
└── feature/
    ├── Feature.java           # gemeinsames Interface: enable() / disable()
    ├── welcome/
    │   ├── WelcomeFeature.java    # registriert den Listener
    │   ├── WelcomeListener.java   # reagiert auf PlayerJoinEvent
    │   └── WelcomeService.java    # baut die Begrüßungsnachricht
    └── starteritem/
        ├── StarterItemFeature.java
        ├── StarterItemListener.java  # gibt das Item nur, wenn hasPlayedBefore() false ist
        └── StarterItemService.java   # baut das ItemStack mit ITEM_MODEL-Komponente
```

Jedes Feature folgt demselben Muster: **Service** (Logik, gut testbar), **Listener** (reagiert auf Events) und **Feature** (verdrahtet beides und meldet den Listener an).

### Ein neues Feature hinzufügen

1. Paket unter `feature/<name>/` anlegen.
2. Service, Listener und eine Klasse anlegen, die `Feature` implementiert, nach dem Vorbild von `welcome/`.
3. In `Rina.onEnable()` per `features.add(new <Name>Feature(...))` eintragen.
4. Tests unter `src/test/java/de/jmc/rina/feature/<name>/` anlegen.

## Konfiguration

`src/main/resources/config.yml` wird beim ersten Start nach `plugins/rina/config.yml` kopiert.

| Schlüssel | Standard | Bedeutung |
|---|---|---|
| `welcome.message` | `<green>Welcome on this Server, <player>!` | Begrüßung im [MiniMessage-Format](https://docs.advntr.dev/minimessage/format.html). `<player>` wird durch den Spielernamen ersetzt (Tags im Namen werden **nicht** ausgewertet). |
| `autosave-minutes` | `5` | Muss ≥ 1 sein, sonst deaktiviert sich das Plugin. Wird bereits eingelesen, aber noch von keinem Feature verwendet. |

## Resource Pack

Ein Paper-Plugin kann keine neuen Items registrieren. Das Startschwert ist ein normales `WOODEN_SWORD` mit der Daten-Komponente `minecraft:item_model`. Wie es aussieht, kommt aus einem Resource Pack im Client.

### Verweiskette

```
ItemStack (item_model = rina:test_sword)
  └─▶ assets/rina/items/test_sword.json          Item-Modell-Definition (seit 1.21.4)
        └─▶ assets/rina/models/item/test_sword.json   Modell (Export aus Blockbench)
              └─▶ assets/rina/textures/item/test_sword.png
```

Grundregel: `namespace:pfad` → `assets/<namespace>/<art>/<pfad>.<endung>`.
Wichtig: `item_model` zeigt auf die Datei in **`items/`**, nicht auf die in `models/`.

### Pack-Aufbau

```
rina-pack/
├── pack.mcmeta
└── assets/rina/
    ├── items/test_sword.json
    ├── models/item/test_sword.json
    └── textures/item/test_sword.png
```

`pack.mcmeta` für 26.3 (Resource-Pack-Format **97.1**). Ab Format 65 sind `min_format` und `max_format` Pflicht:

```json
{
    "pack": {
        "min_format": [97, 1],
        "max_format": [97, 1],
        "description": "TestPack"
    }
}
```

### Installieren und testen

1. Den Ordner `rina-pack` nach `~/Library/Application Support/minecraft/resourcepacks/` legen (macOS).
2. Im Spiel unter *Optionen → Ressourcenpakete* aktivieren.
3. Nach Änderungen neu laden: **F3+T** (auf dem MacBook **fn+F3+T**).
4. Ohne Plugin testen: `/give @s wooden_sword[minecraft:item_model='rina:test_sword']`

Das Pack liegt aktuell **außerhalb** dieses Repositories im Minecraft-Ordner und wird noch nicht vom Server an die Spieler verteilt.

### Fehlersuche

| Symptom | Wahrscheinliche Ursache |
|---|---|
| Pack wird als fehlerhaft angezeigt | `pack.mcmeta` prüfen (Formatnummer, `min_format`/`max_format`). Details in `minecraft/logs/latest.log`. |
| Ganzer lila-schwarzer Würfel | Item-Definition oder Modell nicht gefunden. `item_model`-Wert prüfen, z. B. mit `/data get entity @s SelectedItem`. |
| Richtige Form, aber kariert | Textur nicht gefunden. `"textures"` im Modell muss `rina:item/test_sword` lauten. |

## Tests

Die Tests laufen mit **JUnit 6**, **AssertJ** und **MockBukkit** (simulierter Server).

| Testklasse | Prüft |
|---|---|
| `RinaTest` | Begrüßungsnachricht beim Join, Standard-Join-Nachricht ausgeblendet |
| `WelcomeServiceTest` | Platzhalter `<player>`, keine Tag-Auswertung im Spielernamen |
| `StarterItemServiceTest` | Basis-Item und `ITEM_MODEL` des Startschwerts |
| `StarterItemListenerTest` | Neuer Spieler bekommt das Schwert; zurückkehrender Spieler bekommt es nicht erneut |

### Bekannte Fallstricke

- **Versionen sind absichtlich fest gepinnt.** `paper-api` steht auf `26.3.build.252-stable`, weil MockBukkit `4.119.0` neuere Builds (ab 253, neue Registry `minecraft:world_clock`) noch nicht unterstützt. Ältere Builds (z. B. 200) sind ebenfalls inkompatibel. Versionen nur **gemeinsam** anheben und danach `./gradlew test` ausführen.
- **MockBukkit verliert Daten-Komponenten beim Kopieren.** Nach `clone()` oder dem Einlegen ins Inventar liefert `getData(ITEM_MODEL)` `null`, und `equals` ignoriert die Komponente. `ITEM_MODEL` wird deshalb nur im `StarterItemServiceTest` direkt am erzeugten `ItemStack` geprüft.
- **`hasPlayedBefore()` auf dem echten Server** hängt an der Spielerdatei in `run/world/players/`. Um das Startschwert beim manuellen Testen erneut zu bekommen, die Datei des eigenen Spielers löschen.
