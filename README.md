# Jain Panchang for Android TV

A Digambar Jain panchang (जैन पंचांग) for the TV remote. It opens to a month calendar: each day
shows its tithi and the Moon's shape. Ashtami, Chaturdashi, festivals and Tirthankara kalyanaks
are marked in saffron. On the right are the chosen day's details.

![Jain Panchang on a TV](screenshot.jpg)

* **Works offline.** Sun and Moon positions are calculated on the TV. It requests no permissions
  and has no network access, ads or tracking.
* **Udaya tithi.** Each day gets the tithi running at sunrise in your city. Skipped (kshaya) and
  repeated (vriddhi) tithis are handled.
* **Day details.** Tithi end time, next tithi, nakshatra, sunrise, sunset, festival, kalyanaks,
  and the next four parv days and kalyanaks (आगामी).
* **Header.** Lunar months, Vira Nirvana Samvat and Vikram Samvat.
* **Months.** Purnimant (north Indian Jain calendars) or Amanta (Gujarat, Maharashtra, south).
  Only the Krishna paksha month name differs between them.
* **Accuracy.** Tithi end times are within a few minutes of printed panchangs. Checked against
  published Jain calendars for 2025 to 2028. If your community's printed calendar differs by a
  day, follow the printed one.

## Festivals

Mahavir Janma Kalyanak, Akshaya Tritiya, Shrut Panchami, Veer Shasan Jayanti, Moksha Saptami,
Raksha Bandhan, Das Lakshan (all ten days, each with its dharma), Sugandh Dashami, Anant
Chaturdashi, Kshamavani, Mahavir Nirvan / Deepawali (Kartik Amavasya at dusk), Gautam Ganadhar
Kevalgyan / Vira Nirvana Samvat new year, and Ashtahnika (Ashadh, Kartik, Phalgun).

## Kalyanaks

Garbha, Janma, Tap, Gyan and Moksha of all 24 Tirthankaras, from the Digambar table in the
Wikipedia article [Panch Kalyanaka](https://en.wikipedia.org/wiki/Panch_Kalyanaka), checked
date by date against the
[पंच कल्याणक तिथियाँ chart on Jinvani Sangrah](https://www.jinvanisangrah.com/category/%E0%A4%85%E0%A4%A8%E0%A5%8D%E0%A4%AF-%E0%A4%89%E0%A4%AA%E0%A4%AF%E0%A5%8B%E0%A4%97%E0%A5%80-%E0%A4%AA%E0%A4%BE%E0%A4%A0%E0%A5%8D%E0%A4%AF-%E0%A4%B8%E0%A4%BE%E0%A4%AE%E0%A4%97%E0%A5%8D%E0%A4%B0/%E0%A4%AA%E0%A4%82%E0%A4%9A-%E0%A4%95%E0%A4%B2%E0%A5%8D%E0%A4%AF%E0%A4%BE%E0%A4%A3%E0%A4%95-%E0%A4%A4%E0%A4%BF%E0%A4%A5%E0%A4%BF%E0%A4%AF%E0%A4%BE%E0%A4%81-panch-kalyanak-tithiyan/)
and encyclopediaofjainism.com. Where sources disagreed, the Jinvani date is used, with one
exception: Mahavir's Kevalgyan stays on Vaishakh Shukla 10, the widely followed date (the chart
gives Shukla 12). Mahavir Janma and Moksha and Parshvanath Moksha appear as festivals.

The table is `KALYANAK_TITHIS` in `JainPanchang.java`. Corrections with a source are welcome.

## Remote

| Button | Does |
| --- | --- |
| ◀ ▶ | previous / next day |
| ▲ ▼ | previous / next week |
| CH+ / CH− (or ⏩ ⏪) | next / previous month |
| OK | jump to today |
| Hold OK, or Menu | settings: city, month style |
| Back | leave |

On first open the app asks for your city, which it uses to calculate sunrise. The list covers
cities across India plus a few abroad. Times are shown in the TV's own time zone. To add a
place, add a row to `Cities.java`.

## Install

1. Download `jain-panchang.apk` from [Releases](../../releases).
2. Install it on the TV, using any one of these:
   * **Downloader app:** enter the APK link.
   * **Pen drive:** copy the APK onto it, then open it from a file manager on the TV.
   * **ADB:** run `adb install jain-panchang.apk`.

The app appears in the TV's app list as **Jain Panchang**.

### On the cleanyourtv launcher

The app also declares a [cleanyourtv](https://github.com/Gathin23/cleanyourtv) home card,
labelled "Jain Panchang". The first time you go Home after installing, the launcher asks
whether to show it. You can also turn it on later under Settings > Module cards. Selecting the
card opens the calendar.

## Build

No Gradle needed. You need a JDK 17 or newer, and the Android SDK with build-tools 34 and
platform 34:

```bash
ANDROID_SDK=~/Library/Android/sdk ./build.sh
```

The output is `out/jain-panchang.apk`. Without a key it is signed with a local debug key; set
`KEYSTORE`, `KEYSTORE_PASS` and `KEY_ALIAS` for a release build. `tools/MakeArt.java` draws the
banner and icon.

| File | What it holds |
| --- | --- |
| `JainPanchang.java` | All the calendar calculations: tithi, month, festivals, kalyanaks, sunrise. Plain Java with no Android code. |
| `PanchangActivity.java` | The calendar screen and settings. |
| `Cities.java` | The city list. |

## Permissions

None.

## Tested on

Hisense HiSmartTV A4 (Vu firmware), Android TV 9.

## Licence

MIT, see [LICENSE](LICENSE). The bundled Outfit font is under the SIL Open Font Licence
(`assets/OFL.txt`).
