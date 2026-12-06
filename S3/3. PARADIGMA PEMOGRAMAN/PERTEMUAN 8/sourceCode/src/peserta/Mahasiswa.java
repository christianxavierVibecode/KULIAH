package peserta;

// Jenis peserta mahasiswa.
public class Mahasiswa extends Peserta {
    public Mahasiswa(String idPeserta, String nama) {
        super(idPeserta, nama);
    }

    @Override
    public String getJenisPeserta() { return "Mahasiswa"; }
}
