# REP-Julian Morphe Patches

Consolidated Morphe patches repository for:
- **Last Extract** (`0.0.45`)
- **Punch Hero** (`com.gamevil.punchhero.glo` `1.3.8`, `arm64-v8a`)
- **XP Hero** (merged from `lopikss-patches`)

## Punch Hero Notes

### Patches (`v1.1.0`)
- **Punch Hero | Zero Cost Shop & Upgrades** (`default = true`) — Forces `ShopItemInfo.get_coin()` to `0`.
- **Punch Hero | Unlock All Costumes & Sets** (`default = true`) — Forces `ShopItemInfo.get_hide()` to `false`, `ShopItemInfo.get_purchased()` to `true`, `SetItemInfo.get_purchased()` to `true`, and `SaveData.IsItemPurchased(int)` to `true`.
- **Punch Hero | Unlock All Arcade Boxers** (`default = false`) — Forces `BoxerData.get_unlocked()` to `true`.

### Base 64-bit APK
The original Punch Hero `1.3.8` release is 32-bit only (`armeabi-v7a`). The unpatched, signed 64-bit (`arm64-v8a`) base APK (`punch-hero-1-3-8-arm64.apk`) is attached directly to the [v1.1.0 release](https://github.com/REP-Julian/Morphe-Patches/releases/tag/v1.1.0).

### Unavailable Game Mechanics (Legacy Servers Offline)
Punch Hero (`1.3.8`) was originally built against Cocosoft / Gamevil online services that are no longer active, so server-dependent features are unavailable:
- **Event League (`EventLeagueManager`)** — Live event schedules, banners, and rewards are fetched from remote servers and cannot be loaded offline. Event-league costumes and sets are unlocked directly in the shop by the **Unlock All Costumes & Sets** patch.
- **Gacha Shop (`GachaHelper` / `CocoGacha`)** — Remote gacha shop listings and pulls require the live Cocosoft gacha server.
- **In-Game Notices (`CocoNotice`)** — Notice feeds point to `coconotice.cocosoft.co.kr/notice_v1`, which is offline.
- **Online Leaderboards, Ads & IAP (`GamevilHelper`)** — Legacy Gamevil social/leaderboard, ad, and in-app purchase services are no longer reachable.

Offline single-player modes (Arcade, Career / World Series leagues, Training, and Shop customization) work normally.
