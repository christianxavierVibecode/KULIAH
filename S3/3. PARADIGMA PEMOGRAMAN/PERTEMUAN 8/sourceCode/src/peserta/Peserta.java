package peserta;

// Kelas abstrak sebagai induk seluruh jenis peserta.
public abstract class Peserta {
    private final String idPeserta;
    private String nama;

    public Peserta(String idPeserta, String nama) {
        this.idPeserta = idPeserta;
        this.nama = nama;
    }

    public String getIdPeserta() { return idPeserta; }
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    // Mengembalikan jenis peserta sesuai kelas turunannya.
    public abstract String getJenisPeserta();
}
