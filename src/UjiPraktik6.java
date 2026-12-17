import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class UjiPraktik6 {
    public static void main(String[] args) throws Exception {
        System.out.println("=== UJI PRAKTIK 6: Muat CSV ke Collection ===");

        // A. Muat file hasil Praktik 5
        TransaksiRepository repo = new TransaksiRepository();
        repo.muat(Paths.get("data", "uji_praktik.csv"));
        System.out.println("Dimuat dari uji_praktik.csv: "
                + repo.jumlahTransaksi() + " transaksi");
        for (Transaksi t : repo.semua()) System.out.println(t);
        System.out.println("Cari TRX002 lewat Map: " + repo.cari("TRX002"));

        // B. Latihan: CSV berisi data tidak valid
        Path rusak = Paths.get("data", "uji_rusak.csv");
        Files.write(rusak, List.of(
            "id;deskripsi;nominal;metode",
            "TRX010;Beli kopi;25000;QRIS",
            "TRX011;Data rusak;dua puluh ribu;Tunai",
            "TRX012;Kolom kurang",
            "TRX010;ID ganda;5000;QRIS",
            "TRX013;Beli roti;15000;Tunai"
        ));
        System.out.println("\nMuat uji_rusak.csv (berisi data tidak valid):");
        TransaksiRepository repo2 = new TransaksiRepository();
        int dilewati = repo2.muat(rusak);
        System.out.println("Berhasil dimuat: " + repo2.jumlahTransaksi()
                + " transaksi, dilewati: " + dilewati + " baris");
        for (Transaksi t : repo2.semua()) System.out.println(t);
    }
}
