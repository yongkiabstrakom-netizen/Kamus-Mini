# Kamus Mini JavaFX

Aplikasi kamus sederhana untuk menerjemahkan kosakata Bahasa Inggris ke Bahasa Indonesia menggunakan JavaFX dan `HashMap`.

## Fitur
- Pencarian kata melalui tampilan GUI.
- Terjemahan ditampilkan pada kolom hasil yang tidak bisa diedit.
- Pencarian tidak membedakan huruf besar dan kecil.
- Menampilkan peringatan **"Kata tidak ada di kamus."** jika kata tidak ditemukan.
- Tombol Hapus untuk mengosongkan kolom.
- Data kamus lebih dari 100 kosakata.

## Teknologi
- Java 25 (sesuaikan jika memakai JDK yang lebih baru)
- JavaFX 25
- `java.util.HashMap`

## Cara menjalankan di IntelliJ IDEA
1. Ekstrak folder proyek.
2. Buka IntelliJ IDEA, pilih **Open**, lalu pilih folder `KamusMiniJavaFX`.
3. Pastikan Project SDK menggunakan JDK 25.
4. Tunggu IntelliJ mengimpor dependency Maven. Jika belum, buka panel Maven lalu tekan **Reload All Maven Projects**.
5. Buka `src/main/java/org/example/kamusmini/MainApp.java`.
6. Jalankan melalui panel Maven: `Plugins` -> `javafx` -> `javafx:run`.

Alternatif melalui terminal pada folder proyek:
```bash
mvn clean javafx:run
```

## Contoh pengujian
| Input | Hasil yang diharapkan |
|---|---|
| hello | Kata tidak ada di kamus (kata ini memang tidak dimasukkan) |
| book | buku |
| computer | komputer |
| family | keluarga |
| school | sekolah |
| xyzabc | Peringatan kata tidak ada di kamus |

## Struktur proyek
```text
KamusMiniJavaFX/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── org/
                └── example/
                    └── kamusmini/
                        └── MainApp.java
```

## Dokumentasi untuk GitHub
Setelah aplikasi berhasil dijalankan, ambil screenshot:
1. Tampilan utama aplikasi.
2. Contoh pencarian kata yang berhasil, misalnya `computer`.
3. Peringatan ketika kata tidak ditemukan, misalnya `xyzabc`.

Unggah screenshot ke folder `screenshots/` di repositori GitHub, lalu tambahkan gambar tersebut ke README jika diperlukan.

## Catatan
Data kamus disimpan sementara di dalam `HashMap` pada kode program. Aplikasi ini merupakan kamus Inggris ke Indonesia sesuai spesifikasi tugas.
