package peserta;

// Jenis peserta dari kalangan umum.
public class Umum extends Peserta {
    public Umum(String idPeserta, String nama) {
        super(idPeserta, nama);
    }

    @Override
    public String getJenisPeserta() { return "Umum"; }
}
