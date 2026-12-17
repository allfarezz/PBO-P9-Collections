import java.nio.file.Path;
import java.nio.file.Paths;

public class UjiPraktik5 {
    public static void main(String[] args) throws Exception {
        System.out.println("=== UJI PRAKTIK 5: Simpan ke CSV ===");
        TransaksiRepository repo = new TransaksiRepository();
        repo.tambah(new Transaksi("TRX001", "Pembelian buku", 75000, "QRIS"));
        repo.tambah(new Transaksi("TRX002", "Pulsa", 50000, "EWallet"));

        Path file = Paths.get("data", "uji_praktik.csv");
        repo.simpan(file);
        System.out.println(repo.jumlahTransaksi() + " transaksi disimpan ke "
                + file.toAbsolutePath());
    }
}
