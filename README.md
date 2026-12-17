# SmartPay Transaction Manager — Pertemuan 09 Java Collections Framework

Nama: Alfareza Tri Ribowo | NIM: 25040700087
Mata Kuliah: Pemrograman Berorientasi Objek | Dosen: Jumail, B.Sc., M.Sc.

Aplikasi console untuk mengelola transaksi menggunakan List (ArrayList), Map (HashMap),
Set (HashSet), Comparator, dan persistensi file CSV.

## Struktur
- src/Transaksi.java            : model transaksi (id, deskripsi, nominal, metode)
- src/TransaksiRepository.java  : List data utama + Map indeks ID, tambah/cari/sort/total/simpan/muat
- src/Main.java                 : menu aplikasi
- src/UjiPraktik2..6.java       : program uji untuk setiap langkah praktik
- data/transaksi.csv            : dibuat otomatis saat keluar dari aplikasi

## Menjalankan
    javac -d out src/*.java
    java -cp out Main

Uji per langkah: java -cp out UjiPraktik2 (sampai UjiPraktik6)
