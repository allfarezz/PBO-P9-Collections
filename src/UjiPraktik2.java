public class UjiPraktik2 {
    public static void main(String[] args) {
        System.out.println("=== UJI PRAKTIK 2: Class Transaksi ===");
        Transaksi t = new Transaksi(
            "TRX001",
            "Pembelian buku",
            75000,
            "QRIS"
        );
        System.out.println("ID        : " + t.getId());
        System.out.println("Deskripsi : " + t.getDeskripsi());
        System.out.println("Nominal   : " + t.getNominal());
        System.out.println("Metode    : " + t.getMetode());
    }
}
