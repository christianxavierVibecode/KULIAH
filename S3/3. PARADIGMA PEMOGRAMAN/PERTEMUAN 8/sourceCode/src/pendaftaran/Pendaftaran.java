package pendaftaran;

import java.time.LocalDate;
import peserta.Peserta;
import kursus.Kursus;

// Objek pendaftaran menghubungkan peserta dengan kursus.
public class Pendaftaran {
    private final Peserta peserta;
    private final Kursus kursus;
    private final LocalDate tanggal;
    private final String status;

    public Pendaftaran(Peserta peserta, Kursus kursus, LocalDate tanggal) {
        this.peserta = peserta;
        this.kursus = kursus;
        this.tanggal = tanggal;
        this.status = "Terdaftar";
    }

    public Peserta getPeserta() { return peserta; }
    public Kursus getKursus() { return kursus; }
    public LocalDate getTanggal() { return tanggal; }
    public String getStatus() { return status; }
}
