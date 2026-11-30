<div align="center">

<img src=".github/banner.svg" alt="REP-Julian Morphe Patches" width="100%"/>

<br/><br/>

[![Latest Release](https://img.shields.io/github/v/release/REP-Julian/Morphe-Patches?style=for-the-badge&label=DOWNLOAD&logo=github&labelColor=0f172a&color=38bdf8)](https://github.com/REP-Julian/Morphe-Patches/releases/latest)
[![Build Status](https://img.shields.io/github/actions/workflow/status/REP-Julian/Morphe-Patches/release.yml?style=for-the-badge&label=BUILD&logo=githubactions&labelColor=0f172a&color=22c55e)](https://github.com/REP-Julian/Morphe-Patches/actions)
[![License](https://img.shields.io/badge/LICENSE-GPLv3-c084fc?style=for-the-badge&labelColor=0f172a)](LICENSE)

</div>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/patches-icon.svg" width="28" align="absmiddle" alt=""/> Patches list

> [v1.2.1](https://github.com/REP-Julian/Morphe-Patches/releases/latest) · `main` · **22 patches** · [Full details](#patch-catalog)

### Featured apps

<div align="center">

<table>
  <tr>
    <td align="center" width="180">
      <a href="#last-extract">
        <img src=".github/icons/last-extract.svg" width="76" height="76" alt="Last Extract"/>
      </a>
      <br/>
      <a href="#last-extract"><b>Last Extract</b></a>
      <br/>
      <sub><code>v0.0.45</code> · XAPK</sub>
      <br/>
      <sub>4 patches</sub>
    </td>
    <td align="center" width="180">
      <a href="#punch-hero">
        <img src=".github/icons/punch-hero.svg" width="76" height="76" alt="Punch Hero"/>
      </a>
      <br/>
      <a href="#punch-hero"><b>Punch Hero</b></a>
      <br/>
      <sub><code>v1.3.8</code> · APK</sub>
      <br/>
      <sub>3 patches</sub>
    </td>
    <td align="center" width="180">
      <a href="#xp-hero">
        <img src=".github/icons/xp-hero.svg" width="76" height="76" alt="XP Hero"/>
      </a>
      <br/>
      <a href="#xp-hero"><b>XP Hero</b></a>
      <br/>
      <sub><code>v26.2 – v27.2</code> · XAPK</sub>
      <br/>
      <sub>15 patches</sub>
    </td>
  </tr>
</table>

</div>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## Quick Start

### Morphe Manager (Android)

1. Open **Morphe Manager** and go to **Sources** -> **+**
2. Add this repository:
   ```text
   https://github.com/REP-Julian/Morphe-Patches
   ```
3. Select your target APK/XAPK and apply patches. Updates arrive automatically via `patches-bundle.json`.

### Morphe Desktop

1. Download `patches-1.2.1.mpp` from [Releases](https://github.com/REP-Julian/Morphe-Patches/releases/latest).
2. Load the `.mpp` bundle in **Morphe Desktop**, pick your APK/XAPK, and patch.

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

<a id="patch-catalog"></a>

## Patch Catalog

<a id="last-extract"></a>

### <img src=".github/icons/last-extract.svg" width="32" align="absmiddle" alt=""/> Last Extract

> **Package:** `com.xiaomo.lastextract` · **Target:** `0.0.45` · **Type:** `XAPK (ARM64)` · **4 patches**

<details open>
<summary><b>View patches (4)</b></summary>

<br/>

| Patch | Description | Default |
| :--- | :--- | :---: |
| **Fix Return-to-Base & Sweep Crash** | Prevents null-pointer `SIGSEGV` in `ActivityManager.OnBattleGiveUp` when returning to base or sweeping chapters. | `ON` |
| **Unlock 120 FPS** | Forces `UnityEngine.Application.set_targetFrameRate` to 120 FPS. | `ON` |
| **Zero Cost Shop, Upgrades, Blueprints & Skins** | Makes Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Skins free without breaking in-match money. | `ON` |
| **No-Ads Premium & 8x EXP Boost** | Enables `IsNoAdsPremium` and multiplies Player EXP gained via `MoneyManager.AddMoney` by 8x. | `OFF` |

</details>

<br/>

<a id="punch-hero"></a>

### <img src=".github/icons/punch-hero.svg" width="32" align="absmiddle" alt=""/> Punch Hero

> **Package:** `com.gamevil.punchhero.glo` · **Target:** `1.3.8` · **Type:** `APK (ARM64)` · **3 patches**

<details open>
<summary><b>View patches (3)</b></summary>

<br/>

| Patch | Description | Default |
| :--- | :--- | :---: |
| **Unlock All Costumes & Sets** | Unlocks all shop costumes and costume sets. | `ON` |
| **Zero Cost Shop & Upgrades** | Makes shop items, training, and skill upgrades free (`0` cost) in `Punch Hero`. | `ON` |
| **Unlock All Arcade Boxers** | Unlocks all Arcade opponents for selection. | `OFF` |

</details>

<br/>

<a id="xp-hero"></a>

### <img src=".github/icons/xp-hero.svg" width="32" align="absmiddle" alt=""/> XP Hero

> **Package:** `io.supercent.weaponrpg` · **Targets:** `26.2.0` · `27.0.0` · `27.2.0` · **Type:** `XAPK (ARM64)` · **15 patches**

<details open>
<summary><b>View patches (15)</b></summary>

<br/>

| Patch | Description | Targets | Default |
| :--- | :--- | :--- | :---: |
| **Choose S-Ticket Trait** | Pick a specific S-Ticket trait when rolling traits (`Options`). | `27.0.0`, `27.2.0` | `OFF` |
| **Free Hero Evolve** | Makes hero evolution free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Hero Level Up** | Makes hero level-ups free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Hero Upgrade (0 Shards)** | Makes hero upgrades cost 0 shards. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Party Skill Enhancements** | Makes party skill enhancements free. | `27.0.0`, `27.2.0` | `OFF` |
| **Free Rune Upgrades** | Makes rune upgrades free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free S-Ticket Rolls** | Makes S-Ticket rolls free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Shops** | Makes in-game shop purchases free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Tickets & Return** | Free daily ticket refills (PvP / Boss Raid / Tomb / Tower) and instant Return. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Trait Presets** | Unlocks and applies trait presets for free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Free Trait Rerolls** | Makes trait rerolls free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Hero Upgrade (1 Shard - Fallback)** | Fallback mode setting hero upgrades to 1 shard. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |
| **Highest-Rarity Tomb Runes** | Forces highest-rarity rune drops in Heroes' Tomb. | `27.0.0`, `27.2.0` | `OFF` |
| **Massive EXP Multiplier** | Multiplies EXP gained (`Options`). | `27.0.0`, `27.2.0` | `OFF` |
| **Unlock All Heroes (FREE)** | Unlocks all heroes for free. | `26.2.0`, `27.0.0`, `27.2.0` | `OFF` |

</details>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## Build from Source

<details>
<summary><b>Requirements &amp; Gradle build steps</b></summary>

<br/>

**Requirements:** Java 21 · Android SDK (`ANDROID_HOME`) · Git · `GITHUB_ACTOR` &amp; `GITHUB_TOKEN` (for Morphe packages)

```bash
git clone https://github.com/REP-Julian/Morphe-Patches.git
cd Morphe-Patches

export GITHUB_ACTOR=your_username
export GITHUB_TOKEN=your_pat
./gradlew :patches:buildAndroid --no-daemon

# Output (includes classes.dex for Morphe Manager)
# patches/build/libs/patches-*.mpp
```

</details>

<br/>

<div align="center">

<sub>Consolidated from <a href="https://github.com/REP-Julian/Last-Extracted">Last-Extracted</a> and <a href="https://github.com/REP-Julian/lopikss-patches">lopikss-patches</a> · See <a href="CHANGELOG.md">CHANGELOG.md</a></sub>

<br/><br/>

<img src=".github/footer.svg" width="100%" alt="Built for Morphe"/>

</div>
