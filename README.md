# Smart Tooltip Scroll

**Smart Tooltip Scroll (STS)** allows for scrollable and resizable tooltips, aiming for full compatibility with other mods.

---

## Features

*   **Scrollable Tooltips:** Easily scroll through tooltips that are too big to fit on your screen.
*   **Resizable Tooltips:** Customize the maximum width and height of tooltips.
*   **Pinned Headers:** The item name and header remain pinned at the very top of the tooltip while you scroll through the description.

---

## Compatibility

Current compatible mods:

* **Legendary Tooltips**
* **Obscure Tooltips**
* **EMI**
* **Tierify**
* **Spell Engine**
* **Pufferfish's Skills**
* **Tooltip Overhaul (WIP)**

If there's any mod that breaks functionality, request it and it will be added

---

## Building from Source

No prerequisite mods have to be published or installed: the handful of helpers STS used to take
from S-Lib are vendored into the jar, and YACL was dropped together with the config screen.

#### Clone STS and Build
```bash
git clone https://github.com/Stalemated/smart_tooltip_scroll.git
cd smart_tooltip_scroll
# Build the mod
gradlew.bat build # (Windows)
./gradlew build   # (Linux/macOS)
```

Output jars will be located in `[loader]/build/libs/` or `build/libs/` depending on the platform.

---

# Platform Support

| Platform | Versions             |
|----------|----------------------|
| Fabric   | 1.20.1, 1.21.1 (WIP) |
| Forge    | 1.20.1               |
| NeoForge | 1.21.1 (WIP)         |

---

## Dependencies

- None. S-Lib and YACL are **not** required by this fork.

#### Fabric only
- [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api)

## Configuration

There is no in-game config screen any more. Edit `config/smart-tooltip-scroll.json` and
restart the game; the file documents every option in its `_comments` block and is created
on first launch.
