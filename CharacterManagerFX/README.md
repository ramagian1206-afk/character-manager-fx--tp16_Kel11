# character-manager-fx--tp16_Kel11
# Character Manager FX v0.7 — Kelompok [kode kelompok]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran
| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
|[Rahmat Hinsah Surya Putra] | [253303621251] | Model Manager | [ramagian1206-afk] | feature model |
| [Royson Fajar Simpatupang] | [253303621268] | View Manager       | [fajarsimatupang07] | feature/view |
| [Abida Nuraini] | [253303621249] | Controller Manager | [abidanuraini] | feature/controller |

## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
    git clone [https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11]
    cd [character-manager-fx--tp16_kel11]
    mvn javafx:run

## Struktur Project
    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot
![Aplikasi kosong](c:\Users\Admin\Downloads\WhatsApp Image 2026-12-14 at 14.39.40.jpeg)
![Aplikasi berisi data](c:\Users\Admin\Downloads\WhatsApp Image 2026-12-14 at 14.39.40.jpeg)
![Pesan error validasi](c:\Users\Admin\Downloads\WhatsApp Image 2026-12-14 at 14.39.40.jpeg)

## Bukti Model Bersih
Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: (kosong)

## Tabel Uji
| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|----|-------|------------------|-------------|------------------------|
| 1  | Nama kosong   | Pesan "Nama wajib diisi" | [isi] | Model / Controller |
| 2  | Level 0       | Pesan level tidak valid  | [isi] | [isi] |
| ...| ...           | ...                      | ...   | ...   |
| 10 | [kasus sendiri] | [isi]                  | [isi] | [isi] |

## Kolaborasi Git
- Merge strategy: [Squash and merge / Merge commit]
- Pull Request yang sudah merged:
  - [PR feature/model- #4
](https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11/pull/4)
  - [PR commitpenambahan feature/viuew](https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11/pull/3)
  - [PR cotrroller- #2
](https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11/pull/2)
- [PR feat(model): implement core model package and Maven configuration- #1
] (https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11/pull/1)

## Pembagian Kerja (jika kelompok 2 orang, tulis perangkapan peran)
1. Model Manager (feature/model)
Mengelola seluruh logika bisnis, validasi aturan data (level 1–99, cek duplikat nama), perhitungan statistik karakter (HP, Attack Power, getAverageLevel), serta membuat pengujian mandiri (ModelCheck.java) tanpa ketergantungan pada JavaFX/Swing.

2. View Manager (feature/view)
Merancang tata letak antarmuka pengguna di CharacterView.fxml menggunakan Scene Builder (BorderPane, form input, tombol, daftar kartu, dan status bar) serta memastikan seluruh fx:id dan onAction sesuai dengan CONTRACT.md tanpa menyisipkan logika kode.

3. Controller Manager (feature/controller)
Mengonfigurasi pom.xml, membangun titik masuk aplikasi (CharacterManagerApp.java), serta menulis alur penghubung di CharacterController.java untuk menangkap input pengguna, memvalidasi format dasar (trim(), NumberFormatException), memanggil Model, dan memperbarui tampilan layar.

## Analisis Individu (Google Docs, Bagian E di AP22)
- [Rahmat Hinsah Surya Putra]: [https://docs.google.com/document/d/1xb-L8tUCxxDqM9Qh7sj7grKYiAKiTn7lO5iRwgamd4o/edit?usp=sharing]
- [Royson Fajar Simatupang]: [https://docs.google.com/document/d/1OwLCThR9cPR8rjZLZafJhojTlPpuu6UPS0dAjL-j82M/edit?usp=sharing]
- [Abida Nuraini]: [https://docs.google.com/document/d/13663UsttrOcAAF6mryOfZB5eP1RiSXPolwvxImYAciI/edit?usp=sharing]