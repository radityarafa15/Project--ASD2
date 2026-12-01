# Sistem Rekomendasi Pengambilan Mata Kuliah

Proyek 2 Algoritma dan Struktur Data, Teknik Informatika FILKOM UB.

Program membaca `matakuliah.csv`, `prasyarat.csv`, dan `mhs_xx.txt`, lalu menampilkan
mata kuliah yang bisa diambil semester berikutnya serta mata kuliah yang belum bisa
diambil beserta alasannya.

## Anggota Kelompok

| Nama | NIM | Tugas |
| --- | --- | --- |
| Raditya Rafa Pratama | 255150207111020 | Struktur data dan parser |
| Joseph Pratama Lase | 255150201111012 | Algoritma rekomendasi |
| Mukhammad Dito Okviansyah Ramdhan Putra | 255150200111013 | Main, integrasi, dan testing |

## Pembagian File

- **Raditya Rafa Pratama**: `MataKuliah`, `NodeAdj`, `LinkedList`, `HashTable`, `Graf`, `DataMahasiswa`, `PembacaFile`, `TestStrukturData`
- **Joseph Pratama Lase**: `Rekomendasi`, `MKBelum`, `HasilRekomendasi`, `TestLogikaRekomendasi`
- **Mukhammad Dito Okviansyah Ramdhan Putra**: `Main`, `TestRekomendasi`, README

## Struktur Data

Semua struktur data dibuat sendiri, tanpa koleksi bawaan Java.

- **Graf berarah (DAG)** dengan adjacency list. Setiap mata kuliah adalah vertex, dan setiap
  baris `A;B` di `prasyarat.csv` menjadi edge A → B. List yang disimpan adalah
  `prasyaratDari[B]`, yaitu daftar prasyarat langsung milik B.
- **LinkedList** generic untuk menampung hasil rekomendasi.
- **HashTable** dengan chaining untuk mengubah kode MK menjadi indeks vertex dalam O(1).

## Algoritma

1. Baca semua file dan bangun graf.
2. Untuk setiap MK yang belum lulus dan ditawarkan di semester berikutnya
   (Ganjil/Genap/Keduanya), jalankan DFS mundur lewat `prasyaratDari[]`.
3. DFS mencatat setiap prasyarat yang belum lulus secara post-order, sehingga alasan
   tersusun dari MK paling dasar.
4. Hasil DFS kosong berarti MK bisa diambil.
5. Skripsi (SKR) hanya bisa diambil jika semua MK wajib lainnya sudah lulus.

Kompleksitas: O(V × (V + E)), dengan V = 37 dan E = 19.

## Struktur Folder

```
src/
  MataKuliah.java        data satu mata kuliah (vertex)
  NodeAdj.java           node adjacency list
  LinkedList.java        linked list generic
  HashTable.java         hash table kode MK -> indeks
  Graf.java              graf prasyarat
  DataMahasiswa.java     semester berikutnya dan MK lulus
  PembacaFile.java       parser ketiga file input
  MKBelum.java           MK yang belum bisa diambil dan alasannya
  HasilRekomendasi.java  hasil akhir rekomendasi
  Rekomendasi.java       algoritma DFS dan aturan Skripsi
  Main.java              program utama
  TestStrukturData.java  pengujian struktur data dan parser
  TestLogikaRekomendasi.java  pengujian logika algoritma
  TestRekomendasi.java   pengujian integrasi Main dan hasil yang dicetak
data/
  matakuliah.csv, prasyarat.csv, mhs_01.txt, mhs_02.txt, mhs_03.txt
```

## Cara Menjalankan di VS Code

1. Buka **VS Code**, lalu pilih **File > Open Folder**. Pilih folder utama
   `Project--ASD2` yang berisi `src`, `data`, dan `README.md`, bukan folder `src` saja.

2. Pastikan **JDK 8 atau lebih baru** sudah terpasang. Buka tab **Extensions**
   (`Ctrl+Shift+X`), lalu pasang **Extension Pack for Java** dari Microsoft jika
   dukungan Java belum tersedia.

3. Buka `src/Main.java`, lalu tunggu sampai VS Code selesai memuat proyek Java.
   Klik **Run** yang muncul di atas metode `main()`. Alternatifnya, klik kanan
   di dalam editor lalu pilih **Run Java**. VS Code akan mengompilasi dan
   menjalankan program.

4. Klik panel **Terminal** tempat program berjalan. Pada tiga pertanyaan berikut,
   langsung tekan **Enter** satu per satu untuk memakai file bawaan:

   ```text
   File mata kuliah [data/matakuliah.csv]:
   File prasyarat [data/prasyarat.csv]:
   File mahasiswa [data/mhs_01.txt]:
   ```

   Tidak perlu mengetik ulang teks di dalam tanda kurung siku. Masukkan jawaban
   di **Terminal**, karena **Debug Console** tidak menerima input program.

5. Program akan menampilkan semester berikutnya, daftar MK yang bisa diambil,
   total SKS, serta MK yang belum bisa diambil beserta alasannya. Untuk file bawaan
   `mhs_01.txt`, hasilnya adalah **11 MK dengan total 30 SKS**.

6. Untuk mencoba mahasiswa lain, jalankan kembali `Main.java`. Tekan Enter pada
   pertanyaan pertama dan kedua, lalu ketik `data/mhs_02.txt` atau `data/mhs_03.txt`
   pada pertanyaan file mahasiswa, kemudian tekan Enter.

Jika muncul error **file tidak ditemukan**, periksa lokasi folder proyek dan
penulisan path. Gunakan `data/matakuliah.csv`, `data/prasyarat.csv`, dan
`data/mhs_01.txt`. Ekstensi file mahasiswa adalah `.txt`, bukan `/txt`.
Path relatif tersebut dibaca dari folder kerja program, yaitu folder utama proyek.

### Menjalankan Pengujian di VS Code

1. Buka salah satu file pengujian di folder `src`.
2. Klik **Run** di atas metode `main()` pada file tersebut.
3. Periksa hasilnya di panel **Terminal**, lalu ulangi untuk file lainnya:

   | File | Hasil yang diharapkan |
   | --- | --- |
   | `TestStrukturData.java` | Jumlah MK 37, jumlah relasi 19, serta contoh prasyarat dan profil mahasiswa. |
   | `TestLogikaRekomendasi.java` | `Semua uji logika rekomendasi lulus.` |
   | `TestRekomendasi.java` | `Semua uji integrasi rekomendasi lulus.` |

Pengujian memakai folder `data` secara otomatis. Peringatan semester tidak valid
pada tes integrasi berasal dari kasus input salah yang sengaja diuji.

Rujukan: [pengaturan Java di VS Code](https://code.visualstudio.com/docs/java/java-tutorial)
dan [menjalankan Java serta input terminal](https://code.visualstudio.com/docs/java/java-debugging).

`Main` sudah menghubungkan parser ke `Rekomendasi.hitung(graf, mahasiswa)` dan
menampilkan daftar serta total SKS dari `HasilRekomendasi`. MK yang sudah lulus
atau tidak ditawarkan pada semester berikutnya tidak masuk kedua daftar.

`TestRekomendasi` memeriksa hasil yang benar-benar dicetak Main untuk ketiga data
mahasiswa, input interaktif dan bawaan, file gagal dibaca, semester tidak valid,
graf kosong, penanganan siklus, Skripsi, dan tampilan ketika semua MK sudah lulus.

| Input | Total MK yang bisa diambil | Total SKS |
| --- | --- | --- |
| mhs_01.txt | 11 | 30 |
| mhs_02.txt | 4 | 12 |
| mhs_03.txt | 8 | 22 |

Total SKS adalah jumlah seluruh MK yang memenuhi syarat, tanpa pembatasan beban SKS.
Program keluar dengan status 0 jika berhasil dan 1 jika input atau perhitungan gagal.
Parser tetap dapat memberi peringatan dan melewati baris yang tidak valid.

## Contoh Output (mhs_01.txt)

```
Data input berhasil dibaca.
Jumlah MK: 37, jumlah relasi: 19
MK lulus: 7
Semester berikutnya: genap

Daftar MK yang bisa diambil:
 1. BD    Basis Data                                  3 SKS
 2. PLAN  Pemrograman Lanjut                          5 SKS
 3. SO    Sistem Operasi                              5 SKS
 4. MD    Matematika Diskret                          2 SKS
 5. AL    Aljabar Linear                              2 SKS
 6. EP    Etika Profesi                               2 SKS
 7. BING  Bahasa Inggris                              2 SKS
 8. PANC  Pancasila                                   2 SKS
 9. KWU   Kewirausahaan                               2 SKS
10. KWN   Kewarganegaraan                             2 SKS
11. CAP   Capstone Project                            3 SKS
Total: 30 SKS

Daftar MK yang belum bisa diambil semester depan:
PAW: belum lulus SO, IMK
DAA: belum lulus PLAN, ASD
KI: belum lulus SO, JK
KALJ: belum lulus AL, KA
SKR: belum lulus 29 MK wajib lainnya
```
