package kursus;

import instruktur.Instruktur;

// Turunan kursus bidang pemrograman.
public class KursusPemrograman extends Kursus {
    public KursusPemrograman(String kode, String nama, int durasi, double biaya, Instruktur instruktur) {
        super(kode, nama, durasi, biaya, instruktur);
    }

    @Override
    public String getJenisKursus() {
        return "Pemrograman";
    }
}
