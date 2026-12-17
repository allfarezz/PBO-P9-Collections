import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TransaksiRepository {
    private List<Transaksi> daftar = new ArrayList<>();
    private Map<String, Transaksi> indeks = new HashMap<>();

    // ===== Praktik 3: tambah dan cari (List + Map) =====
    public void tambah(Transaksi t) {
        if (indeks.containsKey(t.getId())) {
            throw new IllegalArgumentException("ID sudah ada");
        }
        daftar.add(t);
        indeks.put(t.getId(), t);
    }

    public Transaksi cari(String id) {
        return indeks.get(id);
    }

    // ===== Praktik 4: tampilkan, urutkan, hitung =====
    public List<Transaksi> semua() {
        return new ArrayList<>(daftar);
    }

    public void urutkanNominalTerbesar() {
        daftar.sort(
            Comparator.comparingDouble(Transaksi::getNominal)
                      .reversed()
        );
    }

    public double totalNominal() {
        double total = 0;
        for (Transaksi t : daftar) {
            total += t.getNominal();
        }
        return total;
    }

    public int jumlahTransaksi() {
        return daftar.size();
    }

    // ===== Praktik 5: simpan List ke CSV =====
    public void simpan(Path file) throws IOException {
        List<String> baris = new ArrayList<>();
        baris.add("id;deskripsi;nominal;metode");
        for (Transaksi t : daftar) {
            baris.add(t.getId() + ";" + t.getDeskripsi()
                + ";" + t.getNominal() + ";" + t.getMetode());
        }
        Files.createDirectories(file.getParent());
        Files.write(file, baris);
    }

    // ===== Praktik 6: muat CSV ke Collection =====
    // Latihan: baris CSV yang tidak valid dilewati, bukan membuat program error.
    // Mengembalikan jumlah baris yang dilewati.
    public int muat(Path file) throws IOException {
        if (!Files.exists(file)) return 0;
        List<String> baris = Files.readAllLines(file);
        int tidakValid = 0;
        for (int i = 1; i < baris.size(); i++) {
            if (baris.get(i).isBlank()) continue;
            String[] p = baris.get(i).split(";", 4);
            if (p.length != 4) {
                System.out.println("  [lewati] baris " + (i + 1)
                        + " kolom tidak lengkap: " + baris.get(i));
                tidakValid++;
                continue;
            }
            try {
                Transaksi t = new Transaksi(
                    p[0], p[1], Double.parseDouble(p[2]), p[3]);
                if (!indeks.containsKey(t.getId())) {
                    tambah(t);
                } else {
                    System.out.println("  [lewati] baris " + (i + 1)
                            + " ID ganda: " + p[0]);
                    tidakValid++;
                }
            } catch (NumberFormatException e) {
                System.out.println("  [lewati] baris " + (i + 1)
                        + " nominal bukan angka: " + p[2]);
                tidakValid++;
            }
        }
        return tidakValid;
    }

    // ===== Pengembangan (slide 25) =====
    public boolean hapus(String id) {
        Transaksi t = indeks.remove(id);
        if (t == null) return false;
        daftar.remove(t);
        return true;
    }

    public Set<String> metodeUnik() {
        Set<String> hasil = new HashSet<>();
        for (Transaksi t : daftar) {
            hasil.add(t.getMetode());
        }
        return hasil;
    }

    public List<Transaksi> filterMetode(String metode) {
        List<Transaksi> hasil = new ArrayList<>();
        for (Transaksi t : daftar) {
            if (t.getMetode().equalsIgnoreCase(metode)) {
                hasil.add(t);
            }
        }
        return hasil;
    }

    public Map<String, Double> totalPerMetode() {
        Map<String, Double> hasil = new TreeMap<>();
        for (Transaksi t : daftar) {
            hasil.merge(t.getMetode(), t.getNominal(), Double::sum);
        }
        return hasil;
    }
}
