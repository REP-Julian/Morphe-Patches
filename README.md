# REP-Julian · Morphe Patches

Morphe patch bundles for Android games. Install patches via **[Morphe](https://morpheapp.com)**.

> **Single source of truth** — previously spread across `Last-Extracted` and `lopikss-patches`. Everything is now here.

---

## 📦 Download

Get the latest `.mpp` from the [Releases](https://github.com/REP-Julian/Morphe-Patches/releases/latest) page and load it in Morphe desktop.

Morphe desktop auto-updates patches from this repo automatically.

---

## 🎮 Patched Games

### Punch Hero
| | |
|---|---|
| **Package** | `com.gamevil.punchhero.glo` |
| **Version** | 1.3.8 |
| **APK type** | APK (ARM64) |
| **Source** | [Google Play](https://play.google.com/store/apps/details?id=com.gamevil.punchhero.glo) |

| Patch | Description | Default |
|---|---|:---:|
| **Unlock All Costumes & Sets** | Unlocks all fighter costumes and costume sets | ✅ |
| **Zero Cost Shop & Upgrades** | Makes all shop items and upgrades free | ✅ |
| **Unlock All Arcade Boxers** | Unlocks all arcade mode boxers | ❌ |

---

### Last Extract
| | |
|---|---|
| **Package** | `com.xiaomo.lastextract` |
| **Version** | 0.0.45 |
| **APK type** | XAPK (ARM64) |
| **Source** | [Google Play](https://play.google.com/store/apps/details?id=com.xiaomo.lastextract) |

| Patch | Description | Default |
|---|---|:---:|
| **Zero Cost Shop, Upgrades, Blueprints & Skins** | Makes Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins free | ✅ |
| **Fix Return-to-Base & Sweep Crash** | Prevents null-pointer SIGSEGV in ActivityManager when returning to base or sweeping chapters | ✅ |
| **Unlock 120 FPS** | Forces `Application.set_targetFrameRate` to 120 FPS | ✅ |
| **No-Ads Premium & 8x EXP Boost** | Enables IsNoAdsPremium and multiplies Player EXP gained by 8x | ❌ |

---

### XP Hero
| | |
|---|---|
| **Package** | `io.supercent.weaponrpg` |
| **Versions** | 26.2.0, 27.0.0, 27.2.0 *(experimental)* |
| **APK type** | XAPK (ARM64) |
| **Source** | [Google Play](https://play.google.com/store/apps/details?id=io.supercent.weaponrpg) |

| Patch | Description | Default |
|---|---|:---:|
| **Free Tickets & Return** | Instant free Return portal uses, plus free daily ticket refills for PvP / Boss Raid / Heroes' Tomb / Challenge Tower | ❌ |
| **Hero Unlock & Upgrade** | Unlocks heroes and reduces upgrade costs | ✅ |
| **Trait Roll Picker** | Customise trait rolls | ✅ |
| **EXP Multiplier** | Multiply EXP gained | ✅ |
| **Party Skill Enhancements** | Enhance party skills | ✅ |
| **Modular Shop (v1.3.0+)** | Modular shop patches | ✅ |
| **Rune & Trait (v1.3.2+)** | Rune and trait patches | ✅ |
| **Ticket Cost** | Reduce ticket costs | ✅ |
| **Tomb Rune Drops** | Increase rune drops in Heroes' Tomb | ✅ |

---

## 🛠 Build from Source

```bash
git clone https://github.com/REP-Julian/Morphe-Patches.git
cd Morphe-Patches
./gradlew :patches:build
# Output: patches/build/libs/patches-*.mpp
```

Requires Java 21. Morphe patcher dependency is pulled from GitHub Packages — set `GITHUB_ACTOR` and `GITHUB_TOKEN` env vars.

---

## 📋 Changelog

See [CHANGELOG.md](CHANGELOG.md) or [Releases](https://github.com/REP-Julian/Morphe-Patches/releases).

---

## ⚖️ License

[GPLv3](LICENSE) · © REP-Julian
