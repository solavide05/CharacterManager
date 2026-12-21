# Character Manager – AP16 TP12

## Sprint #5: Layout, UI Responsif & Analisis MVC

**Mata Kuliah:** Java Visual  
**Tugas:** AP16 – TP12  
**Nama:** Sola Vide Br Surbakti  
**NIM:** 253303621205  
**Program Studi:** Sistem Informasi  
**Tahun:** 2026

---

## 1. Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menampilkan data karakter berdasarkan nama, jenis karakter, dan level.

Pada Sprint #5, aplikasi dikembangkan dengan menerapkan Layout Manager, Nested Panels, tampilan responsif, dan konsep Model-View-Controller (MVC).

Pengembangan ini bertujuan menghasilkan tampilan aplikasi yang terstruktur, mudah digunakan, serta dapat menyesuaikan ukuran jendela.

## 2. Teknologi yang Digunakan

- Java
- Java Swing
- Visual Studio Code
- Git dan GitHub
- BorderLayout
- GridLayout
- BoxLayout
- JScrollPane
- Model-View-Controller (MVC)

## 3. Struktur Folder Proyek

```text
CharacterManager/
│
├── src/
│   ├── Main.java
│   │
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterType.java
│               │   └── CharacterManager.java
│               │
│               └── view/
│                   ├── AppTheme.java
│                   └── MainWindow.java
│
├── screenshot/
│   ├── TampilanAwal-TP12.png
│   ├── Diperlebar-TP12.png
│   └── Diperkecil-TP12.png
│
└── README.md
```

## 4. Data Karakter

Aplikasi menggunakan delapan data karakter dengan jenis dan level yang berbeda.

| No. | Nama      | Jenis   | Level |
| --- | --------- | ------- | ----- |
| 1   | Arjuna    | WARRIOR | 5     |
| 2   | Merlin    | MAGE    | 3     |
| 3   | Athena    | ARCHER  | 4     |
| 4   | Gatotkaca | WARRIOR | 7     |
| 5   | Morgana   | MAGE    | 1     |
| 6   | Artemis   | ARCHER  | 6     |
| 7   | Bima      | WARRIOR | 8     |
| 8   | Circe     | MAGE    | 2     |

Data tersebut digunakan untuk menampilkan kartu karakter, menghitung statistik, dan memperlihatkan legenda jenis karakter.

## 5. Penerapan Layout Manager

Aplikasi menggunakan beberapa Layout Manager untuk mengatur posisi dan susunan komponen.

### A. BorderLayout

BorderLayout digunakan sebagai layout utama pada MainWindow.

Pembagian wilayahnya adalah:

- **NORTH:** Header dan panel statistik.
- **CENTER:** Daftar karakter.
- **EAST:** Legenda jenis karakter.
- **SOUTH:** Status bar dan informasi versi.
- **WEST:** Tidak digunakan.

Pembagian ini membuat setiap bagian aplikasi memiliki posisi yang jelas.

### B. GridLayout

GridLayout digunakan pada panel statistik dengan susunan dua baris dan dua kolom.

Informasi yang ditampilkan meliputi:

1. Total karakter.
2. Rata-rata level.
3. Level tertinggi.
4. Jumlah role yang digunakan.

GridLayout dipilih agar setiap kartu statistik memiliki ukuran yang sama.

### C. BoxLayout

BoxLayout digunakan pada panel legenda dengan orientasi vertikal (`BoxLayout.Y_AXIS`).

Legenda dibuat secara otomatis menggunakan:

```java
for (CharacterType type : CharacterType.values()) {
    JLabel chip = new JLabel(type.name());

    // Pengaturan tampilan legenda
}
```

Pengaturan jarak menggunakan:

- `Box.createVerticalStrut()` untuk memberikan jarak antar-komponen.
- `Box.createVerticalGlue()` untuk mengisi ruang kosong pada bagian bawah legenda.

Dengan demikian, legenda dapat menampilkan seluruh jenis karakter berdasarkan enum CharacterType.

### D. JScrollPane

JScrollPane digunakan untuk membungkus daftar karakter.

Setiap kartu karakter dimasukkan ke dalam panel daftar, kemudian panel tersebut ditempatkan dalam JScrollPane.

Penggunaan JScrollPane memungkinkan daftar karakter tetap dapat diakses ketika jumlah karakter bertambah atau ukuran jendela diperkecil.

## 6. Panel Tambahan

Panel tambahan yang digunakan adalah **Panel Statistik**.

Panel ini menampilkan empat informasi utama:

1. Total karakter.
2. Rata-rata level karakter.
3. Level tertinggi.
4. Jumlah jenis karakter yang digunakan.

Panel statistik menggunakan GridLayout dengan susunan dua baris dan dua kolom.

GridLayout dipilih karena setiap informasi memiliki ruang yang sama sehingga tampilannya lebih konsisten dan teratur.

## 7. Wireframe Tampilan

Berikut rancangan sederhana susunan antarmuka aplikasi Character Manager.

```text
+------------------------------------------------------+
|                    HEADER (NORTH)                    |
+------------------------------------------------------+
|                   PANEL STATISTIK                    |
|  Total Karakter | Rata-rata Level                    |
|  Level Tertinggi| Role Digunakan                     |
+------------------------------------------+-----------+
|                                          |           |
|             DAFTAR KARAKTER              |  LEGENDA  |
|                                          |           |
|  [Arjuna]                                |  Warrior  |
|  [Merlin]                                |  Mage     |
|  [Athena]                                |  Archer   |
|  [Gatotkaca]                             |  Healer   |
|  [Morgana]                               |           |
|  [Artemis]                               |           |
|  [Bima]                                  |           |
|  [Circe]                                 |           |
|                                          |           |
+------------------------------------------+-----------+
| STATUS BAR                     |  v0.5               |
+------------------------------------------------------+
```

## 8. Dokumentasi Screenshot

Bagian ini menunjukkan hasil implementasi aplikasi dan pengujian perubahan ukuran jendela.

### A. Tampilan Awal

Screenshot aplikasi ketika pertama kali dijalankan.

![Tampilan Awal](screenshot/TampilanAwal-TP12.png)

### B. Tampilan Jendela Diperlebar

Screenshot aplikasi setelah ukuran jendela diperlebar.

![Tampilan Jendela Diperlebar](screenshot/Diperlebar-TP12.png)

### C. Tampilan Jendela Diperkecil

Screenshot aplikasi setelah ukuran jendela diperkecil.

![Tampilan Jendela Diperkecil](screenshot/Diperkecil-TP12.png)

## 9. Pengamatan Responsivitas

Pengujian dilakukan dengan mengubah ukuran jendela aplikasi untuk mengetahui bagaimana komponen menyesuaikan ruang yang tersedia.

| Kondisi Pengujian | Prediksi | Hasil Pengamatan |
| ----------------- | -------- | ---------------- |
| Tampilan awal | Seluruh komponen utama terlihat. | Diisi berdasarkan hasil pengujian. |
| Jendela diperlebar | Area daftar karakter memperoleh ruang horizontal lebih besar. | Diisi berdasarkan hasil pengujian. |
| Jendela diperkecil | Area tampilan menjadi lebih sempit dan scrollbar dapat digunakan jika diperlukan. | Diisi berdasarkan hasil pengujian. |
| Penggunaan scrollbar | Daftar karakter tetap dapat diakses melalui scrollbar. | Diisi berdasarkan hasil pengujian. |

## 10. Analisis Nested Panels

Nested Panels merupakan teknik menyusun beberapa panel di dalam panel lainnya untuk membagi antarmuka aplikasi menjadi bagian-bagian yang lebih terorganisasi.

Pada Character Manager, panel utama menggunakan BorderLayout. Di dalamnya terdapat:

- Panel header.
- Panel statistik.
- Panel daftar karakter.
- Panel legenda.
- Panel status.

Setiap panel dapat menggunakan Layout Manager yang berbeda sesuai kebutuhan.

Penggunaan Nested Panels membuat struktur antarmuka lebih terorganisasi, memudahkan pengaturan komponen, dan membantu proses pengembangan aplikasi.

## 11. Analisis Pemilihan Layout

Pemilihan Layout Manager disesuaikan dengan kebutuhan setiap bagian aplikasi.

**BorderLayout** digunakan sebagai layout utama karena dapat membagi tampilan menjadi beberapa wilayah.

**GridLayout** digunakan pada panel statistik karena setiap kartu informasi perlu memiliki ukuran yang sama.

**BoxLayout** digunakan pada legenda karena jenis karakter disusun secara vertikal.

**JScrollPane** digunakan agar daftar karakter tetap dapat diakses ketika ruang tampilan terbatas.

Pemilihan layout yang sesuai membantu menghasilkan tampilan aplikasi yang lebih terstruktur dan mudah digunakan.

## 12. Penerapan Model-View-Controller (MVC)

Aplikasi Character Manager menerapkan konsep Model-View-Controller (MVC) untuk memisahkan pengelolaan data dan tampilan aplikasi.

### A. Model

Model bertanggung jawab terhadap data dan aturan karakter.

Kelas yang digunakan:

- `Character.java`
- `CharacterType.java`
- `CharacterManager.java`

### B. View

View bertanggung jawab menampilkan antarmuka aplikasi.

Kelas yang digunakan:

- `MainWindow.java`
- `AppTheme.java`

### C. Controller

Controller bertugas mengatur interaksi antara Model dan View.

Pemisahan tanggung jawab dalam MVC membantu kode lebih mudah dipelihara, diuji, dan dikembangkan.

Contohnya, tampilan daftar karakter dapat dikembangkan menggunakan JTable tanpa harus mengubah struktur utama data karakter pada Model.

## 13. Penggunaan revalidate() dan repaint()

Dalam Java Swing, `revalidate()` dan `repaint()` memiliki fungsi yang berbeda.

**revalidate()** digunakan untuk meminta Swing menghitung ulang tata letak komponen setelah terjadi perubahan struktur komponen.

**repaint()** digunakan untuk meminta Swing menggambar ulang tampilan komponen.

Keduanya berguna ketika komponen ditambahkan, dihapus, atau diubah setelah aplikasi ditampilkan agar perubahan dapat diperbarui dengan benar.

## 14. Link Dokumentasi Analisis

Dokumentasi analisis AP16 TP12 dibuat dalam Google Docs.

Dokumen tersebut membahas Layout Manager, BorderLayout, GridLayout, BoxLayout, JScrollPane, Nested Panels, dan prinsip Model-View-Controller.

**Link Google Docs:**

[Dokumentasi Analisis AP16 TP12](https://docs.google.com/document/d/10winHpUOzXYAxqMp81Kk-hggBwltiYe4m3MFMS4acfA/edit?usp=sharing)

## 15. Kesimpulan

Melalui Sprint #5, aplikasi Character Manager dikembangkan dengan menerapkan beberapa Layout Manager untuk menghasilkan antarmuka yang lebih terstruktur.

Penggunaan BorderLayout, GridLayout, BoxLayout, dan JScrollPane membantu mengatur komponen sesuai fungsinya.

Penambahan panel statistik memberikan informasi tambahan mengenai data karakter, sedangkan legenda role membantu pengguna mengenali jenis karakter.

Selain itu, penerapan konsep MVC membantu memisahkan pengelolaan data dan tampilan aplikasi sehingga program lebih mudah dikembangkan dan dipelihara.

---

**Character Manager – AP16 TP12**  
Java Visual | 2026
