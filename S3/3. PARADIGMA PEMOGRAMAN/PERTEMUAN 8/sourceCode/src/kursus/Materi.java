package kursus;

// Materi pembelajaran yang dimiliki oleh sebuah kursus.
public class Materi {
    private final String namaMateri;

    public Materi(String namaMateri) {
        this.namaMateri = namaMateri;
    }

    public String getNamaMateri() {
        return namaMateri;
    }
}
