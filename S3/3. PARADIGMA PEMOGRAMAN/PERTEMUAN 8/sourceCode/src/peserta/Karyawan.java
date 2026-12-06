package peserta;

// Jenis peserta karyawan perusahaan.
public class Karyawan extends Peserta {
    public Karyawan(String idPeserta, String nama) {
        super(idPeserta, nama);
    }

    @Override
    public String getJenisPeserta() { return "Karyawan"; }
}
