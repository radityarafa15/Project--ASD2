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
- **Joseph Pratama Lase**: `Rekomendasi`, `MKBelum`, `HasilRekomendasi`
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
  TestRekomendasi.java   pengujian algoritma dan hasil akhir
data/
  matakuliah.csv, prasyarat.csv, mhs_01.txt, mhs_02.txt, mhs_03.txt
```

## Cara Menjalankan

Butuh JDK 8 atau lebih baru. Jalankan dari folder utama proyek.

Kompilasi:

```
javac -d out src/*.java
```

Jika PowerShell menolak `src/*.java`:

```
javac -d out (Get-ChildItem src\*.java).FullName
```

Jalankan dengan tiga file sebagai argumen:

```
java -cp out Main data/matakuliah.csv data/prasyarat.csv data/mhs_01.txt
```

Atau jalankan tanpa argumen, lalu tekan Enter untuk memakai nilai bawaan:

```
java -cp out Main
```

Pengujian:

```
java -cp out TestStrukturData data/
java -cp out TestRekomendasi data/
```

## Contoh Output (mhs_01.txt)

```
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
