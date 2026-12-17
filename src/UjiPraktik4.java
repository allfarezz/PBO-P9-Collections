public class UjiPraktik4 {
    public static void main(String[] args) {
        System.out.println("=== UJI PRAKTIK 4: Tampil, Urut, Hitung ===");
        TransaksiRepository repo = new TransaksiRepository();
        repo.tambah(new Transaksi("TRX001", "Pembelian buku", 75000, "QRIS"));
        repo.tambah(new Transaksi("TRX002", "Pulsa", 50000, "EWallet"));
        repo.tambah(new Transaksi("TRX003", "Token listrik", 150000, "Transfer"));

        System.out.println("Sebelum diurutkan (urutan input):");
        for (Transaksi t : repo.semua()) System.out.println(t);

        repo.urutkanNominalTerbesar();
        System.out.println("\nSetelah urutkanNominalTerbesar():");
        for (Transaksi t : repo.semua()) System.out.println(t);

        System.out.println("\njumlahTransaksi() = " + repo.jumlahTransaksi());
        System.out.printf("totalNominal()    = Rp %,.0f%n", repo.totalNominal());
    }
}
