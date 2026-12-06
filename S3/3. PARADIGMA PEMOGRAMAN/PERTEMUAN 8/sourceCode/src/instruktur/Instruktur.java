package instruktur;

// Menyimpan data instruktur kursus.
public class Instruktur {
    private final String idInstruktur;
    private String nama;

    public Instruktur(String idInstruktur, String nama) {
        this.idInstruktur = idInstruktur;
        this.nama = nama;
    }

    public String getIdInstruktur() {
        return idInstruktur;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
}
