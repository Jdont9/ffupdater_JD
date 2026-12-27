<!-- ALL-CONTRIBUTORS-BADGE:START - Do not remove or modify this section -->
[![All Contributors](https://img.shields.io/badge/all_contributors-22-orange.svg?style=flat-square)](#contributors-)
<!-- ALL-CONTRIBUTORS-BADGE:END -->

**English** | [Français](README.fr.md)

# JDupdater

> **This is a personal fork of [Tobi823/ffupdater](https://github.com/Tobi823/ffupdater)**, maintained by me for my own devices. It adds support for GrapheneOS Vanadium/TrichromeLibrary and removes a few browsers I don't use. Large parts of this fork (new app integrations, CI/build fixes, this README section, etc.) were written with the help of the AI assistant Claude (Anthropic) rather than entirely by hand. Use at your own risk; it's not affiliated with or endorsed by the upstream FFUpdater project. This fork isn't published on F-Droid; grab the APK from the [Releases page](https://github.com/Jdont9/ffupdater_JD/releases) instead.

Installs and updates the following browsers:

Software from Mozilla or based on Firefox:

- [Fennec F-Droid](https://f-droid.org/packages/org.mozilla.fennec_fdroid/)
- [Firefox Browser](https://play.google.com/store/apps/details?id=org.mozilla.firefox),
  [Firefox for Android Beta](https://play.google.com/store/apps/details?id=org.mozilla.firefox_beta),
  [Firefox Nightly](https://play.google.com/store/apps/details?id=org.mozilla.firefox)
  ([GitHub Repository](https://github.com/mozilla-mobile/firefox-android))
- [Firefox Klar](https://play.google.com/store/apps/details?id=org.mozilla.klar)
- [Iceraven](https://github.com/fork-maintainers/iceraven-browser)
- [Waterfox](https://github.com/BrowserWorks/waterfox-android)
- [Tor Browser](https://www.torproject.org/download),
  [Tor Browser Alpha](https://www.torproject.org/download/alpha/)
- [WebLibre](https://github.com/FaFre/WebLibre) (built on Mozilla's Gecko engine, not a Firefox fork)

Browser which are better than Google Chrome:

- [Cromite](https://github.com/uazo/cromite)
- [Kromite](https://github.com/askanen/kromite) (Cromite fork with stricter privacy defaults; arm64, Android 10+)
- [Chromium](https://www.chromium.org/chromium-projects/)
- [DuckDuckGo Browser](https://github.com/duckduckgo/Android)
- [Ungoogled Chromium](https://github.com/ungoogled-software/ungoogled-chromium-android) (Chromium without Google
  web services; browser-only APK, ARM 32/64-bit, Android 10+)
- [Vanadium](https://gitlab.com/grapheneos/platform_external_vanadium) (GrapheneOS's hardened Chromium;
  now a single standalone `VanadiumBrowser.apk`, no separate library needed; the old
  Trichrome layout is still available as a "Legacy Trichrome mode" option in the advanced Vanadium settings)
- [Titanium Browser](https://github.com/jqssun/android-titanium-browser)

Other applications:

- [Orbot](https://github.com/guardianproject/orbot)

My other applications (hidden by default; turn on **Settings > Foreground > "Show the maintainer's other apps"**
to show them in their own "My other applications" section of the "Add app" screen. They are installed and
updated from their GitHub Releases like everything else. Apps that are already installed stay in the list and
keep being updated even if the option is off):

- [JD Audiobook Reader](https://github.com/Jdont9/JDAudiobook) - a simple, fast audiobook player for Android
- [Asclépios AV](https://github.com/Jdont9/Asclepios) - a realtime malware scanner for Android (fork of Hypatia)

JDupdater checks for updates in the background and downloads them as well. Apps can be updated without user
interaction with:

- Android 12 or higher
- rooted smartphone
- [Shizuku](https://shizuku.rikka.app/) / [Sui](https://github.com/RikkaApps/Sui) with Android 6 or higher

## FAQ

- By clicking on the "i"-Icon, you can see the time of the last successful background update check.
- Please reopen JDupdater after moving it to the internal/external storage.
- When the 'power save mode' is activated, JDupdater's behavior changes. If the mode is on for less than 24
  hours, JDupdater will not perform any background update checks. However, if it remains on for longer,
  JDupdater will check for updates in the background, but it will not download them in the background.

## Advanced settings

Some settings are hidden by default because most people never need them. They only concern **Vanadium**:

- **How to unlock them:** on the main screen, tap the "JDupdater" title in the toolbar **5 times within 3
  seconds**. A message confirms "Advanced Vanadium settings unlocked", and a new "Vanadium" section appears at
  the bottom of the settings. Repeating the same gesture hides it again (the values you set are kept).
- **Legacy Trichrome mode** (off by default): by default JDupdater downloads the single `VanadiumBrowser.apk`.
  Turn this on to use the old layout instead (`TrichromeChrome.apk` plus the `TrichromeLibrary.apk` shared
  library, installed first). Only useful if a branch still ships the old files.
- **GrapheneOS branch** (default `17-qpr2`): the branch of
  [grapheneos/platform_external_vanadium](https://gitlab.com/grapheneos/platform_external_vanadium) Vanadium is
  downloaded from. GrapheneOS opens a new branch for every new Android release (e.g. `17`, `16-qpr2`), so change
  it here when it moves on.
- **Prebuilt subfolder** (default `arm64`): the folder under `prebuilt/` of that branch which contains
  the APK(s). It has changed between branches before (e.g. `arm64-multilib` on branch 17), so change it here if
  needed.

## Source Code Contributors

<!-- ALL-CONTRIBUTORS-LIST:START - Do not remove or modify this section -->
<!-- prettier-ignore-start -->
<!-- markdownlint-disable -->
<table>
  <tbody>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/StoyanDimitrov"><img src="https://avatars.githubusercontent.com/u/10962709?v=4?s=100" width="100px;" alt="StoyanDimitrov"/><br /><sub><b>StoyanDimitrov</b></sub></a><br /><a href="#translation-StoyanDimitrov" title="Translation">🌍</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/SkewedZeppelin"><img src="https://avatars.githubusercontent.com/u/8296104?v=4?s=100" width="100px;" alt="SkewedZeppelin"/><br /><sub><b>SkewedZeppelin</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=SkewedZeppelin" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://www.linestarve.com/"><img src="https://avatars.githubusercontent.com/u/2261204?v=4?s=100" width="100px;" alt="Wolfgang Faust"/><br /><sub><b>Wolfgang Faust</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=wolfgang42" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/gnuhead-chieb"><img src="https://avatars.githubusercontent.com/u/41156994?v=4?s=100" width="100px;" alt="gnuhead-chieb"/><br /><sub><b>gnuhead-chieb</b></sub></a><br /><a href="#translation-gnuhead-chieb" title="Translation">🌍</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Nickoriginal"><img src="https://avatars.githubusercontent.com/u/85299944?v=4?s=100" width="100px;" alt="Nickoriginal"/><br /><sub><b>Nickoriginal</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=Nickoriginal" title="Documentation">📖</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/motuzj"><img src="https://avatars.githubusercontent.com/u/30744041?v=4?s=100" width="100px;" alt="Juraj Motuz"/><br /><sub><b>Juraj Motuz</b></sub></a><br /><a href="#translation-motuzj" title="Translation">🌍</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/metezd"><img src="https://avatars.githubusercontent.com/u/37701679?v=4?s=100" width="100px;" alt="metezd"/><br /><sub><b>metezd</b></sub></a><br /><a href="#translation-metezd" title="Translation">🌍</a></td>
    </tr>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/gdonisi"><img src="https://avatars.githubusercontent.com/u/82442402?v=4?s=100" width="100px;" alt="Giovanni Donisi"/><br /><sub><b>Giovanni Donisi</b></sub></a><br /><a href="#translation-gdonisi" title="Translation">🌍</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/jerryjean"><img src="https://avatars.githubusercontent.com/u/17931090?v=4?s=100" width="100px;" alt="Jerry Jean-Baptiste"/><br /><sub><b>Jerry Jean-Baptiste</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=jerryjean" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/rusty-snake"><img src="https://avatars.githubusercontent.com/u/41237666?v=4?s=100" width="100px;" alt="rusty-snake"/><br /><sub><b>rusty-snake</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=rusty-snake" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Usland123"><img src="https://avatars.githubusercontent.com/u/72984028?v=4?s=100" width="100px;" alt="Usland123"/><br /><sub><b>Usland123</b></sub></a><br /><a href="#translation-Usland123" title="Translation">🌍</a> <a href="https://github.com/Tobi823/ffupdater/commits?author=Usland123" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/e406hsy"><img src="https://avatars.githubusercontent.com/u/47596290?v=4?s=100" width="100px;" alt="홍순용"/><br /><sub><b>홍순용</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=e406hsy" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/ubergeek77"><img src="https://avatars.githubusercontent.com/u/3455585?v=4?s=100" width="100px;" alt="ubergeek77"/><br /><sub><b>ubergeek77</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=ubergeek77" title="Documentation">📖</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/guy-teube"><img src="https://avatars.githubusercontent.com/u/18379228?v=4?s=100" width="100px;" alt="guy-teube"/><br /><sub><b>guy-teube</b></sub></a><br /><a href="#translation-guy-teube" title="Translation">🌍</a></td>
    </tr>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/nortio"><img src="https://avatars.githubusercontent.com/u/22685799?v=4?s=100" width="100px;" alt="nortio"/><br /><sub><b>nortio</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=nortio" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/chenxiaolong"><img src="https://avatars.githubusercontent.com/u/646253?v=4?s=100" width="100px;" alt="Andrew Gunnerson"/><br /><sub><b>Andrew Gunnerson</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=chenxiaolong" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/TeeTeeHaa"><img src="https://avatars.githubusercontent.com/u/739754?v=4?s=100" width="100px;" alt="TeeTeeHaa"/><br /><sub><b>TeeTeeHaa</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/issues?q=author%3ATeeTeeHaa" title="Bug reports">🐛</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/kewisch"><img src="https://avatars.githubusercontent.com/u/607198?v=4?s=100" width="100px;" alt="Philipp Kewisch"/><br /><sub><b>Philipp Kewisch</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=kewisch" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/kazushi3"><img src="https://avatars.githubusercontent.com/u/57816457?v=4?s=100" width="100px;" alt="kazushi3"/><br /><sub><b>kazushi3</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=kazushi3" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://coool.id.lv/about"><img src="https://avatars.githubusercontent.com/u/8421903?v=4?s=100" width="100px;" alt="ℂ𝕠𝕠𝕠𝕝 (𝕘𝕚𝕥𝕙𝕦𝕓.𝕔𝕠𝕞/ℂ𝕠𝕠𝕠𝕝)"/><br /><sub><b>ℂ𝕠𝕠𝕠𝕝 (𝕘𝕚𝕥𝕙𝕦𝕓.𝕔𝕠𝕞/ℂ𝕠𝕠𝕠𝕝)</b></sub></a><br /><a href="#translation-Coool" title="Translation">🌍</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://lisa-yuki.de"><img src="https://avatars.githubusercontent.com/u/86305405?v=4?s=100" width="100px;" alt="Lisa"/><br /><sub><b>Lisa</b></sub></a><br /><a href="https://github.com/Tobi823/ffupdater/commits?author=BloxerExists" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Jdont9"><img src="https://github.com/Jdont9.png?size=100" width="100px;" alt="Jdont9"/><br /><sub><b>Jdont9</b></sub></a><br /><a href="https://github.com/Jdont9/ffupdater_JD/commits?author=Jdont9" title="Code">💻</a></td>
    </tr>
  </tbody>
  <tfoot>
    <tr>
      <td align="center" size="13px" colspan="7">
        <img src="https://raw.githubusercontent.com/all-contributors/all-contributors-cli/1b8533af435da9854653492b1327a23a4dbd0a10/assets/logo-small.svg">
          <a href="https://all-contributors.js.org/docs/en/bot/usage">Add your contributions</a>
        </img>
      </td>
    </tr>
  </tfoot>
</table>

<!-- markdownlint-restore -->
<!-- prettier-ignore-end -->

<!-- ALL-CONTRIBUTORS-LIST:END -->

## Additional documentation

[Security measures](docs/security_measures.md)

[Download sources](docs/download_sources.md)

[F-Droid repository / APK files / other distribution channels](docs/other_distribution_channels.md)

[3rd-party libraries](docs/3rd_party_libraries.md)

[Deprecated browsers](docs/deprecated_browsers.md)

[Maintainer](docs/maintainer.md)

[My goals](GOALS.md)

[Changelog](CHANGELOG.md) ([Français](CHANGELOG.fr.md))

## Git repositories

- This fork: https://github.com/Jdont9/ffupdater_JD
- Upstream project: https://github.com/Tobi823/ffupdater

## License

````
FFUpdater -- Updater for privacy friendly browser
Copyright (C) 2026 Jdont9 https://github.com/Jdont9
Copyright (C) 2019-2023 Tobias Hellmann https://github.com/Tobi823
Copyright (C) 2015-2019 Boris Kraut <krt@nurfuerspam.de>

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program. If not, see <http://www.gnu.org/licenses/>.
````