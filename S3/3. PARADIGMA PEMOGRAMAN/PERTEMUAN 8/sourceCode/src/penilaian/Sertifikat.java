package penilaian;

import peserta.Peserta;
import kursus.Kursus;

// Data sertifikat yang diterbitkan untuk peserta yang lulus.
public class Sertifikat {
    private final String nomorSertifikat;
    private final Peserta peserta;
    private final Kursus kursus;

    public Sertifikat(String nomorSertifikat, Peserta peserta, Kursus kursus) {
        this.nomorSertifikat = nomorSertifikat;
        this.peserta = peserta;
        this.kursus = kursus;
    }

    public String getNomorSertifikat() { return nomorSertifikat; }
    public Peserta getPeserta() { return peserta; }
    public Kursus getKursus() { return kursus; }
}
