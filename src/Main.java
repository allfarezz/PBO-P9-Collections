import java.nio.file.*;
import java.util.*;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        TransaksiRepository repo = new TransaksiRepository();
        Path file = Paths.get("data", "transaksi.csv");
        repo.muat(file);
        System.out.println("Data dimuat: " + repo.jumlahTransaksi()
                + " transaksi dari " + file.toAbsolutePath());

        int pilih;
        do {
            tampilkanMenu();
            pilih = bacaInt("Pilih: ");

            switch (pilih) {
                case 1 -> tambah(repo);
                case 2 -> tampilkan(repo.semua());
                case 3 -> cari(repo);
                case 4 -> {
                    repo.urutkanNominalTerbesar();
                    System.out.println("Diurutkan dari nominal terbesar:");
                    tampilkan(repo.semua());
                }
                case 5 -> System.out.printf(
                        "Jumlah transaksi: %d%nTotal nominal  : Rp %,.0f%n",
                        repo.jumlahTransaksi(), repo.totalNominal());
                case 6 -> hapus(repo);
                case 7 -> filter(repo);
                case 8 -> System.out.println("Metode pembayaran unik (Set): "
                        + repo.metodeUnik());
                case 9 -> laporanPerMetode(repo);
                case 0 -> {
                    repo.simpan(file);
                    System.out.println("Data tersimpan. Sampai jumpa!");
                }
                default -> System.out.println("Menu tidak tersedia.");
            }
        } while (pilih != 0);
    }

    private static void tampilkanMenu() {
        System.out.println("\n===== SMARTPAY TRANSACTION MANAGER =====");
        System.out.println("1 Tambah | 2 Tampil | 3 Cari");
        System.out.println("4 Urut nominal | 5 Total | 0 Keluar");
        System.out.println("6 Hapus | 7 Filter metode | 8 Metode unik | 9 Total per metode");
    }

    private static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
            }
        }
    }

    private static double bacaNominal(String pesan) {
        while (true) {
            System.out.print(pesan);
            try {
                double n = Double.parseDouble(in.nextLine().trim());
                if (n > 0) return n;
                System.out.println("Nominal harus lebih dari 0.");
            } catch (NumberFormatException e) {
                System.out.println("Nominal harus berupa angka.");
            }
        }
    }

    private static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = in.nextLine().trim();
            if (s.isEmpty()) {
                System.out.println("Tidak boleh kosong.");
            } else if (s.contains(";")) {
                System.out.println("Tidak boleh mengandung titik koma (;).");
            } else {
                return s;
            }
        }
    }

    private static void tambah(TransaksiRepository repo) {
        String id = bacaTeks("ID transaksi : ").toUpperCase();
        String deskripsi = bacaTeks("Deskripsi    : ");
        double nominal = bacaNominal("Nominal (Rp) : ");
        String metode = bacaTeks("Metode       : ");
        try {
            repo.tambah(new Transaksi(id, deskripsi, nominal, metode));
            System.out.println("Transaksi " + id + " berhasil ditambahkan.");
        } catch (IllegalArgumentException e) {
            System.out.println("DITOLAK: " + e.getMessage() + " (" + id + ")");
        }
    }

    private static void tampilkan(List<Transaksi> data) {
        if (data.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.printf("%-8s | %-20s | %15s | %s%n",
                "ID", "Deskripsi", "Nominal", "Metode");
        for (Transaksi t : data) {
            System.out.println(t);
        }
    }

    private static void cari(TransaksiRepository repo) {
        String id = bacaTeks("Masukkan ID: ").toUpperCase();
        Transaksi hasil = repo.cari(id);
        if (hasil != null) {
            System.out.println("Ditemukan:");
            System.out.println(hasil);
        } else {
            System.out.println("Transaksi dengan ID " + id + " tidak ditemukan.");
        }
    }

    private static void hapus(TransaksiRepository repo) {
        String id = bacaTeks("ID yang dihapus: ").toUpperCase();
        if (repo.hapus(id)) {
            System.out.println("Transaksi " + id + " dihapus.");
        } else {
            System.out.println("Transaksi dengan ID " + id + " tidak ditemukan.");
        }
    }

    private static void filter(TransaksiRepository repo) {
        String metode = bacaTeks("Metode: ");
        List<Transaksi> hasil = repo.filterMetode(metode);
        System.out.println("Transaksi dengan metode " + metode + ":");
        tampilkan(hasil);
    }

    private static void laporanPerMetode(TransaksiRepository repo) {
        Map<String, Double> laporan = repo.totalPerMetode();
        if (laporan.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        System.out.println("Laporan total per metode (Map):");
        for (Map.Entry<String, Double> e : laporan.entrySet()) {
            System.out.printf("  %-10s : Rp %,.0f%n", e.getKey(), e.getValue());
        }
    }
}
