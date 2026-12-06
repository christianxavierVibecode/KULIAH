package kursus;

import instruktur.Instruktur;

// Turunan kursus bidang desain.
public class KursusDesain extends Kursus {
    public KursusDesain(String kode, String nama, int durasi, double biaya, Instruktur instruktur) {
        super(kode, nama, durasi, biaya, instruktur);
    }

    @Override
    public String getJenisKursus() {
        return "Desain";
    }
}
