#!/usr/bin/env python3
"""Auto-generate README.md and update .github/banner.svg from patches-list.json."""

import json
import os
import re
from collections import OrderedDict

REPO = "REP-Julian/Morphe-Patches"

ICON_MAP = {
    "Last Extract": ".github/icons/last-extract.svg",
    "Punch Hero": ".github/icons/punch-hero.svg",
    "XP Hero": ".github/icons/xp-hero.svg",
    "Undead Slayer": ".github/icons/undead-slayer.svg",
    "They Are Coming": ".github/icons/they-are-coming.svg",
    "Mini Militia": ".github/icons/mini-militia.svg",
}


def slugify(name: str) -> str:
    return re.sub(r"[^a-z0-9]+", "-", name.lower()).strip("-")


def format_versions(targets: list) -> str:
    vers = [t.get("version") for t in (targets or []) if t.get("version")]
    if not vers:
        return "Any"
    if len(vers) == 1:
        return f"`v{vers[0]}`"
    return f"`v{vers[0]}` – `v{vers[-1]}`"


def escape_md(text: str) -> str:
    return (text or "").replace("|", "\\|").replace("\n", " ").strip()


def main() -> None:
    with open("patches-list.json", "r", encoding="utf-8") as f:
        plist = json.load(f)

    ver = os.environ.get("RELEASE_VERSION") or plist.get("version") or "0.0.0"
    patches = plist.get("patches", [])
    total_patches = len(patches)

    # Group patches by app name while preserving order
    apps: "OrderedDict[str, dict]" = OrderedDict()
    for p in patches:
        pkgs = p.get("compatiblePackages") or []
        if not pkgs:
            key = "Universal"
            apps.setdefault(
                key,
                {
                    "name": key,
                    "packageName": "All apps",
                    "apkFileType": "APK",
                    "versions": "Any",
                    "patches": [],
                },
            )
            apps[key]["patches"].append(p)
            continue
        for pkg in pkgs:
            name = pkg.get("name") or pkg.get("packageName") or "Unknown"
            if name not in apps:
                apps[name] = {
                    "name": name,
                    "packageName": pkg.get("packageName") or "",
                    "apkFileType": pkg.get("apkFileType") or "APK",
                    "versions": format_versions(pkg.get("targets") or []),
                    "patches": [],
                }
            apps[name]["patches"].append(p)

    app_count = len(apps)

    # 1. Update .github/banner.svg
    banner_path = ".github/banner.svg"
    if os.path.exists(banner_path):
        with open(banner_path, "r", encoding="utf-8") as f:
            banner = f.read()
        banner = re.sub(r">v\d+\.\d+\.\d+</text>", f">v{ver}</text>", banner)
        banner = re.sub(
            r">\d+ APPS?</text>",
            f">{app_count} {'APP' if app_count == 1 else 'APPS'}</text>",
            banner,
        )
        banner = re.sub(
            r">\d+ PATCH(?:ES)?</text>",
            f">{total_patches} {'PATCH' if total_patches == 1 else 'PATCHES'}</text>",
            banner,
        )
        with open(banner_path, "w", encoding="utf-8") as f:
            f.write(banner)

    # 2. Build Supported Games table
    table_rows = []
    for app in apps.values():
        name = app["name"]
        icon = ICON_MAP.get(name)
        icon_html = (
            f'<img src="{icon}" width="24" height="24" align="absmiddle" alt=""/> '
            if icon and os.path.exists(icon)
            else ""
        )
        pkg = f"`{app['packageName']}`" if app["packageName"] else "—"
        cnt = len(app["patches"])
        cnt_label = f"**{cnt}** {'patch' if cnt == 1 else 'patches'}"
        slug = slugify(name)
        table_rows.append(
            f"| {icon_html}[**{name}**](#{slug}) | {pkg} | {app['versions']} | `{app['apkFileType']}` | {cnt_label} |"
        )
    games_table = "\n".join(
        [
            "| Game | Package | Target Version | Format | Patches |",
            "| :--- | :--- | :---: | :---: | :---: |",
            *table_rows,
        ]
    )

    # 3. Build collapsible per-game patch lists
    details_blocks = []
    for app in apps.values():
        name = app["name"]
        slug = slugify(name)
        cnt = len(app["patches"])
        rows = []
        for p in app["patches"]:
            pname = escape_md(p.get("name", ""))
            # Strip leading "<App> | " prefix for cleaner table display
            short_name = re.sub(rf"^{re.escape(name)}\s*\|\s*", "", pname, flags=re.I)
            desc = escape_md(p.get("description", ""))
            default_badge = "✅" if p.get("default") else "⚙️"
            rows.append(f"| {default_badge} | **{short_name}** | {desc} |")
        patch_table = "\n".join(
            [
                "| Default | Patch | Description |",
                "| :---: | :--- | :--- |",
                *rows,
            ]
        )
        details_blocks.append(
            f'<a id="{slug}"></a>\n'
            f"<details>\n"
            f"<summary><b>{name}</b> — {cnt} {'patch' if cnt == 1 else 'patches'} ({app['versions']} · <code>{app['apkFileType']}</code>)</summary>\n\n"
            f"{patch_table}\n\n"
            f"</details>"
        )
    all_details = "\n\n".join(details_blocks)

    # 4. Assemble README.md
    readme = f"""<div align="center">

<img src=".github/banner.svg?v={ver}" alt="REP-Julian Morphe Patches" width="100%"/>

<br/><br/>

[![Latest Release](https://img.shields.io/github/v/release/{REPO}?style=for-the-badge&label=RELEASE&logo=github&labelColor=0f172a&color=38bdf8)](https://github.com/{REPO}/releases/latest)
[![Build Status](https://img.shields.io/github/actions/workflow/status/{REPO}/release.yml?style=for-the-badge&label=BUILD&logo=githubactions&labelColor=0f172a&color=22c55e)](https://github.com/{REPO}/actions)
[![Patches](https://img.shields.io/badge/PATCHES-{total_patches}-a855f7?style=for-the-badge&labelColor=0f172a)](PATCHES.md)
[![License](https://img.shields.io/badge/LICENSE-GPLv3-c084fc?style=for-the-badge&labelColor=0f172a)](LICENSE)

<br/>

<a href="https://morphe.software/add-source?github={REPO}">
  <img src=".github/icons/add-to-morphe.svg" height="44" alt="+ Add to Morphe"/>
</a>

</div>

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/patches-icon.svg" width="28" align="absmiddle" alt=""/> Supported Games

> **[v{ver}](https://github.com/{REPO}/releases/latest)** · `main` · **{app_count} apps** · **{total_patches} patches** · [Changelog](CHANGELOG.md) · [Full details](PATCHES.md)

{games_table}

### All Patches

> `✅` Enabled by default · `⚙️` Optional (toggle in Morphe Manager)

{all_details}

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/installing-icon.svg" width="28" align="absmiddle" alt=""/> Installing

Click **Add to Morphe** above, or manually add this repository URL in **Morphe Manager**:

```text
https://github.com/{REPO}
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
- **Independent project.** `{REPO}` is a community effort and has no official link, partnership, or endorsement from Morphe, ReVanced, Google, or any game publisher. All product names and trademarks remain the property of their respective owners.
- **Copyright & takedown notices.** If you represent a rights holder and believe a file or patch here raises a legal concern, please open an issue specifying the exact path and details so it can be addressed promptly.

<br/>

<img src=".github/divider.svg" width="100%" alt=""/>

## <img src=".github/icons/license-icon.svg" width="28" align="absmiddle" alt=""/> License

All original patch code and build tooling in `{REPO}` is released under the [GNU General Public License v3.0](LICENSE). In compliance with Morphe's upstream GPLv3 Section 7 terms:

- **Preserved notices (Section 7b):** Existing copyright headers, license texts, and legal disclaimers remain intact across all files.
- **Distinct identity (Sections 7c & 7e):** This is an independent third-party patch bundle built *to run with* Morphe; it does not claim Morphe's official name, branding, or endorsement.

This repository unifies earlier work from [Last-Extracted](https://github.com/REP-Julian/Last-Extracted) and [lopikss-patches](https://github.com/REP-Julian/lopikss-patches), standing on the open-source foundation of [ReVanced](https://github.com/ReVanced) and [Morphe](https://morphe.software). Full authorship and timestamps are preserved in the Git commit log.

<br/>

<img src=".github/footer.svg" width="100%" alt="Built for Morphe"/>
"""

    with open("README.md", "w", encoding="utf-8") as f:
        f.write(readme)

    print(f"Updated README.md and banner.svg -> v{ver} ({app_count} apps, {total_patches} patches)")


if __name__ == "__main__":
    main()
