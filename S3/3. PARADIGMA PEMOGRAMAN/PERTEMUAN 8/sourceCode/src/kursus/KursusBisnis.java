package kursus;

import instruktur.Instruktur;

// Turunan kursus bidang bisnis digital.
public class KursusBisnis extends Kursus {
    public KursusBisnis(String kode, String nama, int durasi, double biaya, Instruktur instruktur) {
        super(kode, nama, durasi, biaya, instruktur);
    }

    @Override
    public String getJenisKursus() {
        return "Bisnis Digital";
    }
}
