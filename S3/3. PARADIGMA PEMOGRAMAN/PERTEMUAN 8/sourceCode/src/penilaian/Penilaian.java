package penilaian;

import pendaftaran.Pendaftaran;

// Menyimpan nilai tugas dan ujian serta menghitung hasil akhir peserta.
public class Penilaian {
    private final Pendaftaran pendaftaran;
    private double nilaiTugas;
    private double nilaiUjian;
    private final double standarLulus;

    public Penilaian(Pendaftaran pendaftaran, double nilaiTugas, double nilaiUjian, double standarLulus) {
        validasiNilai(nilaiTugas);
        validasiNilai(nilaiUjian);
        if (standarLulus < 0 || standarLulus > 100)
            throw new IllegalArgumentException("Standar lulus harus berada pada rentang 0-100.");
        this.pendaftaran = pendaftaran;
        this.standarLulus = standarLulus;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUjian = nilaiUjian;
    }

    private void validasiNilai(double nilai) {
        if (nilai < 0 || nilai > 100) throw new IllegalArgumentException("Nilai harus berada pada rentang 0-100.");
    }
    public void setNilaiTugas(double nilai) { validasiNilai(nilai); this.nilaiTugas = nilai; }
    public void setNilaiUjian(double nilai) { validasiNilai(nilai); this.nilaiUjian = nilai; }
    public double getNilaiTugas() { return nilaiTugas; }
    public double getNilaiUjian() { return nilaiUjian; }
    public double getStandarLulus() { return standarLulus; }
    public Pendaftaran getPendaftaran() { return pendaftaran; }

    // Nilai akhir dihitung dari rata-rata nilai tugas dan ujian.
    public double hitungNilaiAkhir() { return (nilaiTugas + nilaiUjian) / 2.0; }
    public boolean isLulus() { return hitungNilaiAkhir() >= standarLulus; }
    public String getStatusKelulusan() { return isLulus() ? "LULUS" : "TIDAK LULUS"; }
}
