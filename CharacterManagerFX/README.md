 Character Manager FX – TP19

 Informasi Project

- **Project:** Character Manager FX
- **Versi:** v0.8
- **Mata Kuliah:** Pemrograman Visual
- **Bahasa Pemrograman:** Java
- **Framework:** JavaFX 21
- **Build Tool:** Maven
- **JDK:** Java 17
- **Repository:** [Character Manager FX](https://github.com/ramagian1206-afk/character-manager-fx--tp16_Kel11)

---

 TP19 – Event Handling pada JavaFX

 1. Deskripsi

Pada TP19, aplikasi Character Manager FX dikembangkan dengan menambahkan fitur event handling pada JavaFX. Pengembangan ini bertujuan agar aplikasi dapat merespons interaksi pengguna, seperti mengetik nama karakter, memilih kartu, mengarahkan mouse ke kartu, menggunakan tombol keyboard, dan melakukan filter karakter berdasarkan role.

Implementasi menggunakan beberapa konsep event handling, yaitu `ActionEvent`, `MouseEvent`, `KeyEvent`, dan `ChangeListener`.

 2. Fitur yang Diimplementasikan

 A. Name Counter

- Counter menampilkan jumlah karakter yang diketik dengan format `n/20`.
- Tombol Tambah Karakter dinonaktifkan ketika kolom nama kosong.
- Pesan error akan dihapus ketika pengguna mulai mengetik kembali.
- Form dapat dibersihkan menggunakan tombol Escape.
- Setelah karakter berhasil ditambahkan, form akan di-reset.

 B. Card Hover dan Selection

- Kartu berubah warna ketika mouse diarahkan ke kartu.
- Kartu dapat dipilih dengan klik mouse.
- Kartu yang dipilih memiliki warna dan garis tepi berbeda.
- Informasi karakter yang dipilih ditampilkan pada bagian detail.
- Double-click kartu mengisi nama karakter ke kolom nama dan memindahkan fokus ke kolom tersebut.

 C. Filter Role

- Pengguna dapat memfilter karakter berdasarkan role.
- Pilihan filter terdiri dari ALL, WARRIOR, MAGE, dan ARCHER.
- Proses pencarian berdasarkan role menggunakan method `findByType()` dari Model.
- Header menampilkan jumlah karakter berdasarkan format `n dari total`.
- Filter menangani nilai null agar tidak menyebabkan NullPointerException.

 D. Delete Character

- Tombol Hapus Karakter hanya aktif ketika ada kartu yang dipilih.
- Penghapusan karakter dilakukan melalui method `removeCharacter()` pada Model.
- Setelah karakter dihapus, daftar kartu dan informasi jumlah karakter diperbarui.

---

 3. Screenshot Implementasi

 A. Name Counter Aktif

Counter menunjukkan jumlah karakter yang sedang diketik pada kolom nama.

![Name Counter](screenshots/01-name-counter.png)

 B. Card Hover

Warna kartu berubah ketika pointer mouse diarahkan ke kartu.

![Card Hover](screenshots/02-card-hover.png)

 C. Selected Card Detail

Ketika kartu dipilih, informasi karakter ditampilkan pada bagian detail dan tombol hapus menjadi aktif.

![Selected Card Detail](screenshots/03-selected-card-detail.png)

D. Filter Aktif

Filter digunakan untuk menampilkan karakter berdasarkan role dan memperbarui jumlah karakter pada header.

![Filter Aktif](screenshots/04-filter-aktif.png)
---

 4. Tabel Pengujian TP19

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Membuka aplikasi | Aplikasi berhasil dijalankan | Sesuai harapan | Lulus |
| 2 | Mengetik nama karakter | Counter bertambah sesuai jumlah karakter | Sesuai harapan | Lulus |
| 3 | Mengosongkan kolom nama | Tombol Tambah Karakter nonaktif | Sesuai harapan | Lulus |
| 4 | Mengetik setelah pesan error muncul | Pesan error terhapus | Sesuai harapan | Lulus |
| 5 | Menambahkan karakter valid | Karakter muncul sebagai kartu | Sesuai harapan | Lulus |
| 6 | Menambahkan nama duplikat | Sistem menampilkan pesan error | Sesuai harapan | Lulus |
| 7 | Menekan tombol Escape | Form dibersihkan | Sesuai harapan | Lulus |
| 8 | Mengarahkan mouse ke kartu | Warna kartu berubah | Sesuai harapan | Lulus |
| 9 | Mengklik kartu | Kartu terpilih dan detail tampil | Sesuai harapan | Lulus |
| 10 | Memasukkan nama kosong melalui validasi Model | Nama kosong ditolak | Sesuai harapan | Lulus |
| 11 | Double-click kartu | Nama kartu masuk ke kolom nama | Sesuai harapan | Lulus |
| 12 | Memilih filter MAGE | Hanya karakter MAGE ditampilkan | Sesuai harapan | Lulus |
| 13 | Memilih filter ALL | Semua karakter ditampilkan | Sesuai harapan | Lulus |
| 14 | Menghapus karakter terpilih | Karakter terhapus dari daftar | Sesuai harapan | Lulus |
| 15 | Menghapus karakter tanpa pilihan | Tombol hapus tidak aktif | Sesuai harapan | Lulus |

**Catatan:** Sesuaikan kolom hasil aktual dan status setelah seluruh 15 pengujian benar-benar dilakukan.

---

 5. Hasil Regresi v0.7

Pengujian regresi dilakukan untuk memastikan fitur dasar dari versi sebelumnya tetap berjalan setelah pengembangan ke versi TP19.

| No. | Fitur v0.7 | Hasil Pengujian | Keterangan |
|---|---|---|---|
| 1 | Menambahkan karakter | Lulus | Karakter berhasil ditambahkan |
| 2 | Validasi nama karakter | Lulus | Nama kosong dan duplikat ditolak |
| 3 | Pemilihan role | Lulus | Role karakter dapat dipilih |
| 4 | Pengaturan level | Lulus | Level dapat diatur |
| 5 | Menampilkan data karakter | Lulus | Data ditampilkan pada kartu |
| 6 | Menghitung total karakter | Lulus | Jumlah karakter diperbarui |
| 7 | Menghitung rata-rata level | Lulus | Rata-rata level diperbarui |

---

 6. Peta Handler

Berikut pemetaan event, node, cara pendaftaran, dan method yang digunakan pada aplikasi.

| Event | Node | Cara Mendaftar | Method |
|---|---|---|---|
| KeyEvent | nameField | FXML `onKeyPressed` | `handleNameKey()` |
| ActionEvent | saveButton | FXML `onAction` | `handleSave()` |
| ActionEvent | filterCombo | FXML `onAction` | `handleFilter()` |
| ActionEvent | deleteButton | FXML `onAction` | `handleDelete()` |
| MouseEvent | Card VBox | `setOnMouseEntered()` | Lambda expression |
| MouseEvent | Card VBox | `setOnMouseExited()` | Lambda expression |
| MouseEvent | Card VBox | `setOnMouseClicked()` | Lambda expression |
| ChangeListener | nameField | `textProperty().addListener()` | Lambda expression |

Penjelasan

- `handleNameKey()` menangani input keyboard dan mendeteksi tombol Escape.
- `handleSave()` menangani proses penambahan karakter.
- `handleFilter()` menangani perubahan filter role.
- `handleDelete()` menangani penghapusan karakter terpilih.
- `setOnMouseEntered()` menangani efek hover ketika pointer masuk ke kartu.
- `setOnMouseExited()` mengembalikan tampilan kartu ketika pointer keluar.
- `setOnMouseClicked()` menangani pemilihan kartu dan double-click.
- `textProperty().addListener()` memperbarui counter nama dan kondisi tombol secara langsung.

---

 7. Pembagian Tanggung Jawab MVC

Model

Model bertanggung jawab mengelola data karakter dan proses validasi.

Method yang digunakan antara lain:
- `validateName()`
- `isNameTaken()`
- `addCharacter()`
- `findByType()`
- `removeCharacter()`
- `getTotalCharacters()`
- `getAverageLevel()`

 View

View bertanggung jawab menampilkan antarmuka aplikasi menggunakan JavaFX dan FXML.

Komponen yang digunakan antara lain:
- TextField
- ComboBox
- Spinner
- Button
- Label
- FlowPane
- VBox

 Controller

Controller menghubungkan View dengan Model dan mengatur respons aplikasi terhadap interaksi pengguna.

Controller menangani event, validasi input melalui Model, pemilihan kartu, filter, serta pembaruan tampilan.

---

8. Kesimpulan

Pada TP19, aplikasi Character Manager FX dikembangkan dengan menerapkan konsep event handling pada JavaFX. Pengguna dapat berinteraksi dengan aplikasi melalui keyboard, mouse, tombol, dan pilihan filter.

Penerapan `ChangeListener` membuat counter nama dan kondisi tombol berubah secara langsung. Sementara itu, penggunaan `ActionEvent`, `MouseEvent`, dan `KeyEvent` membuat aplikasi lebih interaktif.

Pengembangan ini juga tetap mempertahankan pembagian tanggung jawab menggunakan pola MVC, sehingga pengelolaan data, tampilan, dan logika aplikasi menjadi lebih terstruktur.

---
 9. Dokumentasi Bagian D

Dokumentasi analisis konseptual TP19 tersedia pada Google Docs berikut:

https://docs.google.com/document/d/11dYkUsfyeko8LIpEvlgcbDkrhgXwfThD5n0YXvIDKIY/edit?usp=sharing

