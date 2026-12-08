<div align="center">

<img src=".github/banner.svg?v=1.15.2" alt="REP-Julian Morphe Patches" width="100%"/>

<br/><br/>

[![Latest Release](https://img.shields.io/github/v/release/REP-Julian/Morphe-Patches?style=for-the-badge&label=RELEASE&logo=github&labelColor=0f172a&color=38bdf8)](https://github.com/REP-Julian/Morphe-Patches/releases/latest)
[![Build Status](https://img.shields.io/github/actions/workflow/status/REP-Julian/Morphe-Patches/release.yml?style=for-the-badge&label=BUILD&logo=githubactions&labelColor=0f172a&color=22c55e)](https://github.com/REP-Julian/Morphe-Patches/actions)
[![Patches](https://img.shields.io/badge/PATCHES-37-a855f7?style=for-the-badge&labelColor=0f172a)](#all-patches)
[![License](https://img.shields.io/badge/LICENSE-GPLv3-c084fc?style=for-the-badge&labelColor=0f172a)](LICENSE)

<br/>

<a href="https://morphe.software/add-source?github=REP-Julian/Morphe-Patches">
  <img src=".github/icons/add-to-morphe.svg" height="44" alt="+ Add to Morphe"/>
</a>

</div>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/patches-icon.svg" width="28" align="absmiddle" alt=""/> Supported Games

> **[v1.15.2](https://github.com/REP-Julian/Morphe-Patches/releases/latest)** · `main` · **6 apps** · **37 patches** · [Changelog](CHANGELOG.md)

| Game | Package | Target Version | Format | Patches |
| :--- | :--- | :---: | :---: | :---: |
| <img src=".github/icons/last-extract.svg" width="24" height="24" align="absmiddle" alt=""/> [**Last Extract**](#last-extract) | `com.xiaomo.lastextract` | `v0.0.45` | `XAPK` | **4** patches |
| <img src=".github/icons/mini-militia.svg" width="24" height="24" align="absmiddle" alt=""/> [**Mini Militia**](#mini-militia) | `com.appsomniacs.da2` | `v5.6.0` | `APKS` | **4** patches |
| <img src=".github/icons/punch-hero.svg" width="24" height="24" align="absmiddle" alt=""/> [**Punch Hero**](#punch-hero) | `com.gamevil.punchhero.glo` | `v1.3.8` | `APK` | **4** patches |
| <img src=".github/icons/they-are-coming.svg" width="24" height="24" align="absmiddle" alt=""/> [**They Are Coming**](#they-are-coming) | `dev.onhit.theyarecoming` | `v1.30.1` | `APKS` | **5** patches |
| <img src=".github/icons/undead-slayer.svg" width="24" height="24" align="absmiddle" alt=""/> [**Undead Slayer**](#undead-slayer) | `com.nhncorp.skundeadgr` | `v2.0.0` | `APK` | **5** patches |
| <img src=".github/icons/xp-hero.svg" width="24" height="24" align="absmiddle" alt=""/> [**XP Hero**](#xp-hero) | `io.supercent.weaponrpg` | `v27.2.0` – `v27.0.0` | `XAPK` | **15** patches |

### All Patches

> `✅` Enabled by default · `⚙️` Optional (toggle in Morphe Manager)

<a id="last-extract"></a>
<details>
<summary><b>Last Extract</b> — 4 patches (<code>v0.0.45</code> · <code>XAPK</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ✅ | **Last Extract \| Fix Return-to-Base & Sweep Crash** | Prevents null-pointer SIGSEGV in ActivityManager.OnBattleGiveUp when returning to base or sweeping chapters. |
| ⚙️ | **Last Extract \| No-Ads Premium & 8x EXP Boost** | Enables IsNoAdsPremium and multiplies Player EXP gained via MoneyManager.AddMoney by 8x. |
| ✅ | **Last Extract \| Unlock 120 FPS** | Forces UnityEngine.Application.set_targetFrameRate to 120 FPS. |
| ✅ | **Last Extract \| Zero Cost Shop, Upgrades, Blueprints & Skins** | Makes Chip Chests, Gold, Stamina, Chip Slots/Recast, Armor/Part upgrades, Weapon Blueprints, and Character/Weapon Skins free without breaking in-match money. |

</details>

<a id="mini-militia"></a>
<details>
<summary><b>Mini Militia</b> — 4 patches (<code>v5.6.0</code> · <code>APKS</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ⚙️ | **Mini Militia \| Fix Facebook Login & MicroG Support (Experimental)** | Experimental: forces CustomTab/WebView OAuth (WEB_ONLY) for Facebook login and bypasses Google Play Services signature/availability checks for MicroG/GmsCore. |
| ✅ | **Mini Militia \| Level 1 Unlocks** | Unlocks Avatar, Armory, Store, Custom Games, Rewards, and Friends at level 1. |
| ⚙️ | **Mini Militia \| Overlay Mod Menu (Experimental)** | Experimental: injects the interactive Mini Militia overlay mod menu (combat, movement, speed presets, and drone zoom). |
| ✅ | **Mini Militia \| Remove Ads** | Blocks forced interstitial ads while keeping rewarded video callbacks safe. |

</details>

<a id="punch-hero"></a>
<details>
<summary><b>Punch Hero</b> — 4 patches (<code>v1.3.8</code> · <code>APK</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ✅ | **Punch Hero \| Fix Skill Unlock Popup** | Fixes the post-match skill unlock popup getting stuck by calling GUIEventHandler.instance.EndPopup() in UIPopupSkillUnlocked.Close(). |
| ⚙️ | **Punch Hero \| Unlock All Arcade Boxers** | Unlocks all Arcade Mode opponents immediately. |
| ✅ | **Punch Hero \| Unlock All Costumes & Sets** | Unlocks all hidden, event-league, and regular costumes and sets. |
| ✅ | **Punch Hero \| Zero Cost Shop & Upgrades** | Forces all ShopItemInfo coin and star prices to 0. |

</details>

<a id="they-are-coming"></a>
<details>
<summary><b>They Are Coming</b> — 5 patches (<code>v1.30.1</code> · <code>APKS</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ⚙️ | **They Are Coming \| Day Adder (Experimental)** | Experimental (bannable on leaderboards): adds a configurable number of days (1-9999) when finishing the shop in CampaignShop.Finish. |
| ⚙️ | **They Are Coming \| Force Unlock Campaign Shop (Experimental)** | Experimental: unlocks day-locked (buyableAfterDay / unbuyableAfterDay), prerequisite-locked (requireItem), and gold-locked items in CampaignShop.Start. |
| ✅ | **They Are Coming \| Free Campaign Shop** | Bypasses CampaignModel.balance checks and skips subtracting balance when buying non-gold items in CampaignShop.Choose. |
| ⚙️ | **They Are Coming \| Free Gold Shop (Experimental)** | Experimental: bypasses PlayerModel.gold checks and skips subtracting gold when buying gold items in CampaignShop.Choose. |
| ✅ | **They Are Coming \| No Ads & Instant Rewards** | Enables PlayerModel.adFree, disables AdMob/Unity interstitial ads, and auto-grants rewarded ad bonuses without watching ads. |

</details>

<a id="undead-slayer"></a>
<details>
<summary><b>Undead Slayer</b> — 5 patches (<code>v2.0.0</code> · <code>APK</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ✅ | **Undead Slayer \| 10x EXP Boost** | Multiplies combat EXP gained via Cha_Control.GainExp by 10x. |
| ✅ | **Undead Slayer \| Always 6-Star Hero Search** | Forces UI_map.GetGeneral to always summon a 6-star hero (g_grade = 5, Lv 120 cap) on both Gold and Jade searches. |
| ✅ | **Undead Slayer \| Free Shop ($0 Jade Packs)** | Sets all real-money Jade bundle prices in UI_cashshop to 0 and grants Jade via Test_CashBuy without faking currency balances. |
| ✅ | **Undead Slayer \| Max +4 Forge Upgrade & Free Gems** | Sets Forge hammer gauge to max (208f / +4) on first hit and allows upgrading without consuming gems. |
| ✅ | **Undead Slayer \| Unlock All Menus & Search** | Unlocks SKILL, RECORD, TRAINING, FORGE, PET, and SEARCH in Story Mode from Stage 1. |

</details>

<a id="xp-hero"></a>
<details>
<summary><b>XP Hero</b> — 15 patches (<code>v27.2.0</code> – <code>v27.0.0</code> · <code>XAPK</code>)</summary>

| Default | Patch | Description |
| :---: | :--- | :--- |
| ⚙️ | **XP Hero \| Choose S-Ticket Trait** | Choose S/SS/SSS rarity, stat and set icon in patch settings. S-ticket roll weights favor exactly that combination. Coin-roll rarity/synergy odds unchanged; same-rarity stats are shared. Combine with Free S-Ticket Rolls. |
| ⚙️ | **XP Hero \| Free Hero Evolve** | Experimental: zero hero evolution materials and pieces. |
| ⚙️ | **XP Hero \| Free Hero Level Up** | Experimental: zero hero level-up resource costs. |
| ⚙️ | **XP Hero \| Free Hero Upgrade (0 Shards)** | Experimental: shows 0 shards, credits +1 just before the normal 1-shard upgrade, then consumes it. Net cost 0; do not combine with 1-shard fallback. |
| ⚙️ | **XP Hero \| Free Party Skill Enhancements** | Experimental (27.0.0): zero all three material costs for 60 party-skill levels across six Boss Raid skills, including Battle Cry. In-game completion is not yet verified. |
| ⚙️ | **XP Hero \| Free Rune Upgrades** | Experimental: zero both resource costs for all 1,440 rune upgrade levels. |
| ⚙️ | **XP Hero \| Free S-Ticket Rolls** | Experimental: make S-Ticket rolls cost 0 in XP Hero 26.2.0. |
| ⚙️ | **XP Hero \| Free Shops** | Choose which shop categories have zero in-game currency prices. Open patch settings for six toggles. |
| ⚙️ | **XP Hero \| Free Tickets & Return** | Instant free Return portal uses in the field (no daily-reset wait), plus free ticket refills; paid purchases unchanged. |
| ⚙️ | **XP Hero \| Free Trait Presets** | Experimental: zero save/load costs for four trait presets (not rerolls). |
| ⚙️ | **XP Hero \| Free Trait Rerolls** | Experimental: change the ARM64 trait reroll cost calculator to return 0, including for locked traits. |
| ⚙️ | **XP Hero \| Hero Upgrade (1 Shard - Fallback)** | Confirmed working fallback; costs one shard. Disable when selecting Free Hero Upgrade (0 Shards). |
| ⚙️ | **XP Hero \| Highest-Rarity Tomb Runes** | Every rune dropped in Heroes' Tomb uses the highest available grade for the selected difficulty, including three-ticket runs. Original loot counts and ticket costs apply. |
| ⚙️ | **XP Hero \| Massive EXP Multiplier** | Monster EXP 1x–100000x (default 10000x). Optional EXPERIMENTAL level cap 2200; original max 1500 remains default. Extending player level might be rejected by server checks or break existing saves. |
| ⚙️ | **XP Hero \| Unlock All Heroes (FREE)** | Experimental: all heroes cost 0 unlock pieces; the native zero-amount consume path keeps its normal notifications. Other unlock conditions may still apply. |

</details>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/installing-icon.svg" width="28" align="absmiddle" alt=""/> Installing

Click **Add to Morphe** above, or manually add this repository URL in **Morphe Manager**:

```text
https://github.com/REP-Julian/Morphe-Patches
```

- Requires **Android 8.0+** and **Morphe Manager**.
- Enable **Pre-release patches** for this source if you want early builds.
- Updates are fetched automatically from [`patches-bundle.json`](patches-bundle.json).

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/building-icon.svg" width="28" align="absmiddle" alt=""/> Building

You need Java 21, the Android SDK (`ANDROID_HOME` or `sdk.dir` in `local.properties`), and a GitHub token with `read:packages`:

```bash
./gradlew :patches:buildAndroid --no-daemon
```

The build writes the Android-ready bundle (with `classes.dex`) to `patches/build/libs/`. See [CHANGELOG.md](CHANGELOG.md) for release history.

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/disclaimer-icon.svg" width="28" align="absmiddle" alt=""/> Disclaimer

Everything in this repository is shared strictly for **personal experimentation and educational study**, with no warranties of any kind.

- **Personal & lawful use only.** Apply these patches solely to software you already own, hold a valid license for, or that is freely distributed. Never use this project to bypass paid licenses, unlock commercial subscriptions, or share modified binaries.
- **Source code only — zero APKs.** This repository hosts Kotlin patch definitions, build scripts, and metadata exclusively. No original or patched `.apk` / `.xapk` files are stored or served here.
- **Strictly non-commercial.** All patches here are free and open. There are no paid features, private tiers, or donations required — avoid any third party attempting to sell this bundle.
- **Proceed at your own discretion.** Patching third-party applications can break functionality, void support, or violate a publisher's terms of service, potentially resulting in account suspension or lost progress. You assume full responsibility for any outcome.
- **Independent project.** `REP-Julian/Morphe-Patches` is a community effort and has no official link, partnership, or endorsement from Morphe, ReVanced, Google, or any game publisher. All product names and trademarks remain the property of their respective owners.
- **Copyright & takedown notices.** If you represent a rights holder and believe a file or patch here raises a legal concern, please open an issue specifying the exact path and details so it can be addressed promptly.

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/license-icon.svg" width="28" align="absmiddle" alt=""/> License

All original patch code and build tooling in `REP-Julian/Morphe-Patches` is released under the [GNU General Public License v3.0](LICENSE). In compliance with Morphe's upstream GPLv3 Section 7 terms:

- **Preserved notices (Section 7b):** Existing copyright headers, license texts, and legal disclaimers remain intact across all files.
- **Distinct identity (Sections 7c & 7e):** This is an independent third-party patch bundle built *to run with* Morphe; it does not claim Morphe's official name, branding, or endorsement.

This repository unifies earlier work from [Last-Extracted](https://github.com/REP-Julian/Last-Extracted) and [lopikss-patches](https://github.com/REP-Julian/lopikss-patches), standing on the open-source foundation of [ReVanced](https://github.com/ReVanced) and [Morphe](https://morphe.software). Full authorship and timestamps are preserved in the Git commit log.

<br/>

<img src=".github/footer.svg" width="100%" alt="Built for Morphe"/>
