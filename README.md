# Kalkulator Resistor — APK Aja

**Kode warna 4 gelang dan 5 gelang** (10 warna digit, pengali hitam…biru/emas/perak, toleransi coklat…perak) beserta rentang nilai minimum–maksimum. — aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/kalkulator-resistor/). Tanpa iklan, tanpa pelacakan, tanpa izin apa pun.

## Fitur

- **Kode warna 4 gelang dan 5 gelang** (10 warna digit, pengali hitam…biru/emas/perak, toleransi coklat…perak) beserta rentang nilai minimum–maksimum.
- **Kode SMD** 3 digit (103 = 10 kΩ), 4 digit (4702 = 47 kΩ), dan notasi R (4R7 = 4,7 Ω).
- **Seri & paralel** dua resistor: R1 + R2 dan R1 ‖ R2.
- **Resistor LED**: R = (Vs − Vf) / I dengan saran nilai standar E12 terdekat (dibulatkan ke atas).
- **Tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| 4 gelang | digit1 digit2 × pengali ± toleransi |
| 5 gelang | digit1 digit2 digit3 × pengali ± toleransi |
| SMD 3 digit | 2 digit pertama × 10^(digit ke-3) |
| SMD 4 digit | 3 digit pertama × 10^(digit ke-4) |
| Seri / paralel | R1 + R2 ; (R1 × R2) / (R1 + R2) |
| E12 | 10, 12, 15, 18, 22, 27, 33, 39, 47, 56, 68, 82 per dekade |

## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-resistor-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/kalkulator-resistor/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-resistor-1.0.0.apk
```

Bandingkan dengan isi `apkaja-resistor-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.resistor` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | ±50 KB |

## Privasi

Semua data (isian terakhir) disimpan lokal memakai `SharedPreferences`. Aplikasi tidak memiliki izin internet dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest (tanpa izin)
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/resistor/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/resistor-1.0.0.apk + dist/resistor-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Resistor Calculator** — offline Android app for 4/5-band color codes, SMD codes (3/4 digit, R notation), series/parallel and LED resistor with E12 suggestion. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
