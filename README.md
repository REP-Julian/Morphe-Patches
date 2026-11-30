<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:0b0c14,50:00f0ff,100:ff007f&height=190&section=header&text=REP-JULIAN%20MORPHE%20PATCHES&fontSize=36&fontColor=ffffff&fontAlignY=38&desc=Last%20Extract%20%E2%80%A2%20Punch%20Hero%20%E2%80%A2%20XP%20Hero&descAlignY=60&descSize=16" width="100%" alt="REP-Julian Morphe Patches Banner" />

[![Release](https://img.shields.io/badge/Release-v1.2.0-00F0FF?style=for-the-badge&logo=github&logoColor=0b0c14&labelColor=0b0c14)](https://github.com/REP-Julian/Morphe-Patches/releases/tag/v1.2.0)
[![Patches](https://img.shields.io/badge/Patches-23-FF007F?style=for-the-badge&logo=android&logoColor=white&labelColor=0b0c14)](#-patches-list)
[![Arch](https://img.shields.io/badge/ABI-arm64--v8a-7B2CBF?style=for-the-badge&logo=arm&logoColor=white&labelColor=0b0c14)](#-build-from-source)
[![License](https://img.shields.io/badge/License-GPLv3-00FF9F?style=for-the-badge&logo=gnu&logoColor=0b0c14&labelColor=0b0c14)](./LICENSE)

</div>

---

## ⚡ Install (Add Source)

Add this repository directly inside **Morphe Manager**:

1. Open **Morphe Manager** → **Settings** → **Sources** → **Add Source**.
2. Paste the repository URL:
   ```text
   https://github.com/REP-Julian/Morphe-Patches
   ```
3. Or download `patches-1.1.0.mpp` manually from **[Releases (v1.1.0)](https://github.com/REP-Julian/Morphe-Patches/releases/tag/v1.1.0)**.

> [!TIP]
> **Punch Hero (`1.3.8`) Base 64-bit APK:** The original Punch Hero `1.3.8` release is 32-bit only (`armeabi-v7a`). Download the unpatched, signed 64-bit (`arm64-v8a`) base APK (`punch-hero-1-3-8-arm64.apk`) directly from the **[v1.1.0 Release](https://github.com/REP-Julian/Morphe-Patches/releases/tag/v1.1.0)**.

---

## 🧩 Patches List

### 🎯 Last Extract (`com.xiaomo.lastextract`)
![Target](https://img.shields.io/badge/Target-v0.0.45-00F0FF?style=flat-square&labelColor=0b0c14) ![Count](https://img.shields.io/badge/Patches-4-FF007F?style=flat-square&labelColor=0b0c14)

| Icon | Patch | Default | Description |
| :---: | :--- | :---: | :--- |
| 🛡️ | **Last Extract \| Fix Return-to-Base & Sweep Crash** | `🟢 ON` | Prevents null-pointer SIGSEGV in `ActivityManager.OnBattleGiveUp` when returning to base or sweeping chapters. |
| ⚡ | **Last Extract \| No-Ads Premium & 8x EXP Boost** | `⚪ OFF` | Enables `IsNoAdsPremium` and multiplies Player EXP gained via `MoneyManager.AddMoney` by 8x. |
| 🖥️ | **Last Extract \| Unlock 120 FPS** | `🟢 ON` | Forces `UnityEngine.Application.set_targetFrameRate` to 120 FPS. |
| 💎 | **Last Extract \| Zero Cost Shop, Upgrades, Blueprints & Skins** | `🟢 ON` | Makes Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins free without breaking in-match money. |

---

### 🥊 Punch Hero (`com.gamevil.punchhero.glo`)
![Target](https://img.shields.io/badge/Target-v1.3.8%20(arm64--v8a)-99CC00?style=flat-square&labelColor=0b0c14) ![Count](https://img.shields.io/badge/Patches-4-FF007F?style=flat-square&labelColor=0b0c14)

| Icon | Patch | Default | Description |
| :---: | :--- | :---: | :--- |
| 🖥️ | **Punch Hero \| Unlock 120 FPS** | `🟢 ON` | Calls `Application.set_targetFrameRate(120)` at `GameManager.Start` and locks `targetFrameRate` to 120 FPS. |
| 🥊 | **Punch Hero \| Unlock All Arcade Boxers** | `⚪ OFF` | Unlocks all Arcade Mode opponents immediately. |
| 👕 | **Punch Hero \| Unlock All Costumes & Sets** | `🟢 ON` | Unlocks all hidden, event-league, and regular costumes and sets. |
| 🛒 | **Punch Hero \| Zero Cost Shop & Upgrades** | `🟢 ON` | Forces all `ShopItemInfo` coin and star prices to `0`. |

> [!NOTE]
> **Unavailable Game Mechanics (Legacy Servers Offline):**
> Punch Hero (`1.3.8`) was originally built against Cocosoft / Gamevil online services that are no longer active:
> - **Event League (`EventLeagueManager`)** — Live event schedules, banners, and rewards are fetched from remote servers and cannot be loaded offline. Event-league costumes and sets are unlocked directly in the shop by **Unlock All Costumes & Sets**.
> - **Gacha Shop (`GachaHelper` / `CocoGacha`)** — Remote gacha shop listings and pulls require the live Cocosoft gacha server.
> - **In-Game Notices (`CocoNotice`)** — Notice feeds point to `coconotice.cocosoft.co.kr/notice_v1`, which is offline.
> - **Online Leaderboards, Ads & IAP (`GamevilHelper`)** — Legacy Gamevil social/leaderboard, ad, and in-app purchase services are no longer reachable.
>
> Offline single-player modes (**Arcade**, **Career / World Series leagues**, **Training**, and **Shop customization**) work normally.

---

### ⚔️ XP Hero (`io.supercent.weaponrpg`)
![Target](https://img.shields.io/badge/Targets-v26.2.0%20%7C%20v27.0.0%20%7C%20v27.2.0-7B2CBF?style=flat-square&labelColor=0b0c14) ![Count](https://img.shields.io/badge/Patches-15-FF007F?style=flat-square&labelColor=0b0c14)

| Icon | Patch | Default | Targets | Description |
| :---: | :--- | :---: | :---: | :--- |
| 🎟️ | **XP Hero \| Choose S-Ticket Trait** | `⚪ OFF` | `27.2.0`, `27.0.0` | Choose S/SS/SSS rarity, stat and set icon in patch settings. S-ticket roll weights favor that combination. Combine with Free S-Ticket Rolls. |
| 🧬 | **XP Hero \| Free Hero Evolve** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: zero hero evolution materials and pieces. |
| ⬆️ | **XP Hero \| Free Hero Level Up** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: zero hero level-up resource costs. |
| 🧩 | **XP Hero \| Free Hero Upgrade (0 Shards)** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: shows 0 shards, credits +1 before upgrade, then consumes it. Net cost 0; do not combine with 1-shard fallback. |
| 🔥 | **XP Hero \| Free Party Skill Enhancements** | `⚪ OFF` | `27.2.0`, `27.0.0` | Experimental (`27.0.0`): zero all three material costs for 60 party-skill levels across six Boss Raid skills. |
| 🪨 | **XP Hero \| Free Rune Upgrades** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: zero both resource costs for all 1,440 rune upgrade levels. |
| 🎰 | **XP Hero \| Free S-Ticket Rolls** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: make S-Ticket rolls cost 0 in XP Hero `26.2.0`. |
| 🛒 | **XP Hero \| Free Shops** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Choose which shop categories have zero in-game currency prices (six toggles in patch settings). |
| 🌀 | **XP Hero \| Free Tickets & Return** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Instant free Return portal uses in the field (no daily-reset wait), plus free ticket refills; paid purchases unchanged. |
| 💾 | **XP Hero \| Free Trait Presets** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: zero save/load costs for four trait presets (not rerolls). |
| 🎲 | **XP Hero \| Free Trait Rerolls** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: change the ARM64 trait reroll cost calculator to return 0, including for locked traits. |
| 🛡️ | **XP Hero \| Hero Upgrade (1 Shard - Fallback)** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Confirmed working fallback; costs one shard. Disable when selecting Free Hero Upgrade (0 Shards). |
| 🏆 | **XP Hero \| Highest-Rarity Tomb Runes** | `⚪ OFF` | `27.2.0`, `27.0.0` | Every rune dropped in Heroes' Tomb uses the highest available grade for the selected difficulty, including three-ticket runs. |
| 💥 | **XP Hero \| Massive EXP Multiplier** | `⚪ OFF` | `27.2.0`, `27.0.0` | Monster EXP `1x–100000x` (default `10000x`). Optional EXPERIMENTAL level cap `2200` (original max `1500` default). |
| 👑 | **XP Hero \| Unlock All Heroes (FREE)** | `⚪ OFF` | `27.2.0`, `27.0.0`, `26.2.0` | Experimental: all heroes cost 0 unlock pieces; other unlock conditions may still apply. |

---

## 🛠️ Build from Source

Requires **JDK 21** and GitHub Packages credentials (`GITHUB_ACTOR` / `GITHUB_TOKEN` or `gpr.user` / `gpr.key`) for Morphe dependencies:

```bash
# Build Android .mpp bundle
./gradlew :patches:buildAndroid --no-daemon

# Build bundle and regenerate patches-list.json
./gradlew :patches:generatePatchesList --no-daemon
```

Output `.mpp` bundles are written to `patches/build/libs/`.

---

## ⚠️ Disclaimer & License

> [!WARNING]
> These patches are provided strictly for **educational, preservation, and personal offline use**. You are responsible for ensuring you own or have permission to modify any APK files you patch. Do not use these patches to disrupt online services or violate third-party terms of service.

Licensed under the **GNU General Public License v3.0 (GPLv3)** — see [LICENSE](./LICENSE) for full terms.

<div align="center">
<img src="https://capsule-render.vercel.app/api?type=waving&color=0:ff007f,50:00f0ff,100:0b0c14&height=90&section=footer" width="100%" alt="Footer" />
</div>
