public class UjiPraktik3 {
    public static void main(String[] args) {
        System.out.println("=== UJI PRAKTIK 3: Repository List + Map ===");
        TransaksiRepository repo = new TransaksiRepository();
        repo.tambah(new Transaksi("TRX001", "Pembelian buku", 75000, "QRIS"));
        repo.tambah(new Transaksi("TRX002", "Pulsa", 50000, "EWallet"));
        repo.tambah(new Transaksi("TRX003", "Token listrik", 150000, "Transfer"));
        System.out.println("3 transaksi ditambahkan.");

        System.out.println("\nCari TRX002 (ada):");
        System.out.println(repo.cari("TRX002"));

        System.out.println("\nCari TRX999 (tidak ada):");
        Transaksi hasil = repo.cari("TRX999");
        System.out.println(hasil == null ? "null -> transaksi tidak ditemukan" : hasil);

        System.out.println("\nTambah ID duplikat TRX001:");
        try {
            repo.tambah(new Transaksi("TRX001", "Duplikat", 10000, "QRIS"));
        } catch (IllegalArgumentException e) {
            System.out.println("Ditolak: " + e.getMessage());
        }
    }
}
