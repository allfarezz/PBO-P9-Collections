public class Transaksi {
    private String id;
    private String deskripsi;
    private double nominal;
    private String metode;

    public Transaksi(String id, String deskripsi,
                     double nominal, String metode) {
        this.id = id;
        this.deskripsi = deskripsi;
        this.nominal = nominal;
        this.metode = metode;
    }

    public String getId() { return id; }
    public double getNominal() { return nominal; }
    public String getDeskripsi() { return deskripsi; }
    public String getMetode() { return metode; }

    @Override
    public String toString() {
        return String.format("%-8s | %-20s | Rp %,12.0f | %s",
                id, deskripsi, nominal, metode);
    }
}
