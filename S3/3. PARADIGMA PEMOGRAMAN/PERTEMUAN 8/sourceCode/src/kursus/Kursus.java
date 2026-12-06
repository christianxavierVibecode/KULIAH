package kursus;

import instruktur.Instruktur;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Kelas abstrak induk kursus. Instruktur dan materi merupakan komponen kursus.
public abstract class Kursus {
    private final String kodeKursus;
    private String namaKursus;
    private int durasiPertemuan;
    private double biaya;
    private Instruktur instruktur;
    private final List<Materi> daftarMateri = new ArrayList<>();

    public Kursus(String kodeKursus, String namaKursus, int durasiPertemuan,
            double biaya, Instruktur instruktur) {
        this.kodeKursus = kodeKursus;
        this.namaKursus = namaKursus;
        if (durasiPertemuan <= 0)
            throw new IllegalArgumentException("Durasi harus lebih dari 0.");
        if (biaya < 0)
            throw new IllegalArgumentException("Biaya tidak boleh negatif.");
        this.durasiPertemuan = durasiPertemuan;
        this.biaya = biaya;
        this.instruktur = instruktur;
    }

    public String getKodeKursus() {
        return kodeKursus;
    }

    public String getNamaKursus() {
        return namaKursus;
    }

    public void setNamaKursus(String namaKursus) {
        this.namaKursus = namaKursus;
    }

    public int getDurasiPertemuan() {
        return durasiPertemuan;
    }

    public double getBiaya() {
        return biaya;
    }

    public void setBiaya(double biaya) {
        if (biaya < 0)
            throw new IllegalArgumentException("Biaya tidak boleh negatif.");
        this.biaya = biaya;
    }

    public void setDurasiPertemuan(int durasi) {
        if (durasi <= 0)
            throw new IllegalArgumentException("Durasi harus lebih dari 0.");
        this.durasiPertemuan = durasi;
    }

    public Instruktur getInstruktur() {
        return instruktur;
    }

    public void setInstruktur(Instruktur instruktur) {
        this.instruktur = instruktur;
    }

    public void tambahMateri(Materi materi) {
        daftarMateri.add(materi);
    }

    public List<Materi> getDaftarMateri() {
        return Collections.unmodifiableList(daftarMateri);
    }

    public abstract String getJenisKursus();
}
