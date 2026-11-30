<div align="center">

<img src=".github/banner.svg" alt="REP-Julian Morphe Patches" width="100%"/>

<br/>

![Version](https://img.shields.io/badge/version-1.2.1-00FFFF?style=for-the-badge&labelColor=0a0a1a&color=00FFFF)
![Games](https://img.shields.io/badge/games-3-FF10F0?style=for-the-badge&labelColor=0a0a1a&color=FF10F0)
![Architecture](https://img.shields.io/badge/arch-ARM64-39FF14?style=for-the-badge&labelColor=0a0a1a&color=39FF14)
![License](https://img.shields.io/badge/license-GPLv3-FFD700?style=for-the-badge&labelColor=0a0a1a&color=FFD700)

[![Latest Release](https://img.shields.io/github/v/release/REP-Julian/Morphe-Patches?style=for-the-badge&label=DOWNLOAD&logo=github&labelColor=0a0a1a&color=00FFFF)](https://github.com/REP-Julian/Morphe-Patches/releases/latest)
[![Build Status](https://img.shields.io/github/actions/workflow/status/REP-Julian/Morphe-Patches/release.yml?style=for-the-badge&label=BUILD&labelColor=0a0a1a&color=39FF14)](https://github.com/REP-Julian/Morphe-Patches/actions)

<br/>

> **`// Single repository. All patches. Auto-updated.`**
>
> *Previously spread across `Last-Extracted` and `lopikss-patches` — everything consolidated here.*

</div>

---

## `> GETTING STARTED`

```
1. Download the latest .mpp from Releases
2. Open Morphe Desktop
3. Load the .mpp file
4. Select your APK and apply patches
```

[![⬇ Download patches-1.2.1.mpp](https://img.shields.io/badge/⬇_DOWNLOAD-patches--1.2.1.mpp-00FFFF?style=for-the-badge&labelColor=0a0a1a)](https://github.com/REP-Julian/Morphe-Patches/releases/latest)

> Morphe Desktop **auto-updates** patches from this repo — no manual download needed after first setup.

---

## `> PATCHED GAMES`

<br/>

<div align="center">

### ◈ &nbsp;PUNCH HERO&nbsp; ◈

</div>

```
Package  : com.gamevil.punchhero.glo
Version  : 1.3.8
APK Type : APK  (ARM64)
Platform : Google Play
```

| Patch | Description | Default |
|:---|:---|:---:|
| 🟦 **Unlock All Costumes & Sets** | Unlocks every fighter costume and costume set | ✅ ON |
| 🟦 **Zero Cost Shop & Upgrades** | All shop items and upgrades are free | ✅ ON |
| 🟪 **Unlock All Arcade Boxers** | Unlocks all arcade mode boxers | ⬜ OFF |

> **`[FIX]`** Removed 120 FPS patch — it targeted the wrong offset in V2 `libil2cpp.so`, causing a null-pointer SIGSEGV on startup.

<br/>

---

<div align="center">

### ◈ &nbsp;LAST EXTRACT&nbsp; ◈

</div>

```
Package  : com.xiaomo.lastextract
Version  : 0.0.45
APK Type : XAPK  (ARM64)
Platform : Google Play
```

| Patch | Description | Default |
|:---|:---|:---:|
| 🟦 **Zero Cost Shop, Upgrades, Blueprints & Skins** | Chip Chests, Gold, Stamina, Slots, Armor, Blueprints & Skins — all free | ✅ ON |
| 🟦 **Fix Return-to-Base & Sweep Crash** | Prevents SIGSEGV null-ptr in ActivityManager on base-return or chapter sweep | ✅ ON |
| 🟦 **Unlock 120 FPS** | Forces `Application.set_targetFrameRate` to 120 FPS | ✅ ON |
| 🟪 **No-Ads Premium & 8× EXP Boost** | Enables `IsNoAdsPremium` and multiplies EXP earned by 8× | ⬜ OFF |

<br/>

---

<div align="center">

### ◈ &nbsp;XP HERO&nbsp; ◈

</div>

```
Package  : io.supercent.weaponrpg
Versions : 26.2.0 / 27.0.0 / 27.2.0  (experimental)
APK Type : XAPK  (ARM64)
Platform : Google Play
```

| Patch | Description | Default |
|:---|:---|:---:|
| 🟦 **Hero Unlock & Upgrade** | Unlocks heroes and reduces upgrade costs | ✅ ON |
| 🟦 **Trait Roll Picker** | Customise trait rolls | ✅ ON |
| 🟦 **EXP Multiplier** | Multiply EXP earned | ✅ ON |
| 🟦 **Party Skill Enhancements** | Enhance party skills | ✅ ON |
| 🟦 **Modular Shop** | Modular shop patches (v1.3.0+) | ✅ ON |
| 🟦 **Rune & Trait** | Rune and trait patches (v1.3.2+) | ✅ ON |
| 🟦 **Ticket Cost** | Reduce ticket costs | ✅ ON |
| 🟦 **Tomb Rune Drops** | Increase rune drops in Heroes' Tomb | ✅ ON |
| 🟪 **Free Tickets & Return** | Free daily ticket refills for PvP / Boss Raid / Tomb / Tower + instant Return | ⬜ OFF |

<br/>

---

## `> BUILD FROM SOURCE`

<details>
<summary><b>🔧 Click to expand build instructions</b></summary>

<br/>

**Requirements:** Java 21 · Git · `GITHUB_ACTOR` + `GITHUB_TOKEN` env vars (for Morphe patcher dependency)

```bash
# Clone
git clone https://github.com/REP-Julian/Morphe-Patches.git
cd Morphe-Patches

# Build
export GITHUB_ACTOR=your_username
export GITHUB_TOKEN=your_pat
./gradlew :patches:build

# Output
# patches/build/libs/patches-*.mpp
```

> The `.mpp` output is the patch bundle — load it directly in Morphe Desktop.

</details>

---

## `> AUTO-UPDATE`

Morphe Desktop reads from `patches-bundle.json` in this repo:

```json
{
  "download_url": "https://github.com/REP-Julian/Morphe-Patches/releases/download/v1.2.1/patches-1.2.1.mpp",
  "version": "1.2.1"
}
```

Whenever a new version is released here, Morphe Desktop will automatically prompt to update.

---

## `> CHANGELOG`

See [`CHANGELOG.md`](CHANGELOG.md) or the [Releases page](https://github.com/REP-Julian/Morphe-Patches/releases).

---

<div align="center">

**`// PREVIOUSLY AT`**

[`REP-Julian/Last-Extracted`](https://github.com/REP-Julian/Last-Extracted) &nbsp;·&nbsp; [`REP-Julian/lopikss-patches`](https://github.com/REP-Julian/lopikss-patches)

*Those repos now redirect here.*

<br/>

![GPLv3](https://img.shields.io/badge/license-GPLv3-FFD700?style=flat-square&labelColor=0a0a1a)
&nbsp;©&nbsp;REP-Julian

</div>
