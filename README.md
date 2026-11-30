<div align="center">

<img src=".github/banner.svg" alt="REP-Julian Morphe Patches" width="100%"/>

<br/><br/>

[![Latest Release](https://img.shields.io/github/v/release/REP-Julian/Morphe-Patches?style=for-the-badge&label=RELEASE&logo=github&labelColor=0f172a&color=38bdf8)](https://github.com/REP-Julian/Morphe-Patches/releases/latest)
[![Build Status](https://img.shields.io/github/actions/workflow/status/REP-Julian/Morphe-Patches/release.yml?style=for-the-badge&label=BUILD&logo=githubactions&labelColor=0f172a&color=22c55e)](https://github.com/REP-Julian/Morphe-Patches/actions)
[![License](https://img.shields.io/badge/LICENSE-GPLv3-c084fc?style=for-the-badge&labelColor=0f172a)](https://www.gnu.org/licenses/gpl-3.0)

</div>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/patches-icon.svg" width="28" align="absmiddle" alt=""/> Patches list

> [v1.2.1](https://github.com/REP-Julian/Morphe-Patches/releases/latest) · `main` · **22 patches** · [Full details](PATCHES.md)

### Featured apps

<div align="center">

<table>
  <tr>
    <td align="center" width="180">
      <a href="PATCHES.md#last-extract">
        <img src=".github/icons/last-extract.svg" width="76" height="76" alt="Last Extract"/>
      </a>
      <br/>
      <a href="PATCHES.md#last-extract"><b>Last Extract</b></a>
      <br/>
      <sub><code>v0.0.45</code> · XAPK</sub>
      <br/>
      <sub>4 patches</sub>
    </td>
    <td align="center" width="180">
      <a href="PATCHES.md#punch-hero">
        <img src=".github/icons/punch-hero.svg" width="76" height="76" alt="Punch Hero"/>
      </a>
      <br/>
      <a href="PATCHES.md#punch-hero"><b>Punch Hero</b></a>
      <br/>
      <sub><code>v1.3.8</code> · APK</sub>
      <br/>
      <sub>3 patches</sub>
    </td>
    <td align="center" width="180">
      <a href="PATCHES.md#xp-hero">
        <img src=".github/icons/xp-hero.svg" width="76" height="76" alt="XP Hero"/>
      </a>
      <br/>
      <a href="PATCHES.md#xp-hero"><b>XP Hero</b></a>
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

## <img src=".github/icons/installing-icon.svg" width="28" align="absmiddle" alt=""/> Installing

Click the button below, or manually add this repo URL to **Morphe Manager**: `https://github.com/REP-Julian/Morphe-Patches`

<a href="https://morphe.software/add-source?github=REP-Julian/Morphe-Patches">
  <img src=".github/icons/add-to-morphe.svg" height="44" alt="+ Add to Morphe"/>
</a>

Manager needs Android 8.0 or later. Turn on **Pre-release patches** for this source to get early builds. Updates are fetched automatically from `patches-bundle.json`.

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

These patches are provided as is, without warranty of any kind, for **educational and personal use only**.

- **Use them only on apps you legally own.** They are for studying, accessibility tweaks, and personal customization of software you already own or that is free. They are not a piracy tool: do not redistribute patched copies of anyone's apps.
- **No apps are distributed here.** This repository holds patch source code and build scripts only. It hosts no APKs or XAPKs.
- **Non-commercial project.** There are no paid tiers, no ads, and nothing for sale. Do not sell these patches or patched apps, and be wary of anyone who does.
- **Use at your own risk.** Modifying apps can violate their terms of service and may lead to account restrictions, bans, data loss, or apps that no longer work. The authors accept no liability for any consequence of using these patches.
- **No affiliation.** This project is not affiliated with, endorsed by, or connected to Google, Morphe, ReVanced, or any app developer. All trademarks belong to their respective owners.
- **Takedown requests.** If you are a rights holder and believe something here infringes your rights, open an issue naming the exact file or patch and describing the concern. It will be reviewed promptly and in good faith.

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/license-icon.svg" width="28" align="absmiddle" alt=""/> License

REP-Julian's patches are licensed under the [GNU General Public License v3.0](https://www.gnu.org/licenses/gpl-3.0), with additional conditions under GPLv3 Section 7 inherited from Morphe:

- **Attribution (7b):** all original notices and disclaimers are preserved.
- **Name & branding (7c & 7e):** the `"Morphe"` name, logos, and trademarks are not used to brand this project, which is a third-party bundle *for use with* Morphe.

Consolidated from [Last-Extracted](https://github.com/REP-Julian/Last-Extracted) and [lopikss-patches](https://github.com/REP-Julian/lopikss-patches). Based on prior work by [ReVanced](https://github.com/ReVanced). Changes and their dates are recorded in the Git history.

<br/>

<img src=".github/footer.svg" width="100%" alt="Built for Morphe"/>
