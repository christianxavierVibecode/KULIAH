package main;

import java.time.LocalDate;
import java.text.NumberFormat;
import java.util.Locale;

import peserta.Peserta;
import peserta.Mahasiswa;
import instruktur.Instruktur;
import kursus.Kursus;
import kursus.KursusPemrograman;
import kursus.Materi;
import pendaftaran.Pendaftaran;
import penilaian.Penilaian;
import penilaian.Sertifikat;

// Menjalankan contoh penggunaan sistem kursus dan pelatihan.
public class Main {
    public static void main(String[] args) {
        // Membuat data peserta.
        Peserta peserta = new Mahasiswa("PS001", "Andi");

        // Membuat instruktur dan kursus beserta materi pembelajarannya.
        Instruktur instruktur = new Instruktur("I001", "Budi");
        Kursus kursus = new KursusPemrograman(
                "K001", "Pemrograman Java", 8, 750000, instruktur);
        kursus.tambahMateri(new Materi("Pengenalan Java"));
        kursus.tambahMateri(new Materi("Dasar Pemrograman Berorientasi Objek"));

        // Mendaftarkan peserta ke kursus.
        Pendaftaran pendaftaran = new Pendaftaran(
                peserta, kursus, LocalDate.of(2026, 11, 10));

        // Mencatat nilai tugas dan ujian, kemudian menghitung kelulusan.
        Penilaian penilaian = new Penilaian(pendaftaran, 85, 90, 70);

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        rupiah.setMaximumFractionDigits(0);

        // Menampilkan data sesuai format output pada soal.
        System.out.println("========================================");
        System.out.println("SISTEM KURSUS DAN PELATIHAN ONLINE");
        System.out.println("========================================");
        System.out.println("\nDATA PESERTA");
        System.out.println("ID Peserta : " + peserta.getIdPeserta());
        System.out.println("Nama       : " + peserta.getNama());
        System.out.println("Jenis      : " + peserta.getJenisPeserta());

        System.out.println("\nDATA KURSUS");
        System.out.println("Kode Kursus : " + kursus.getKodeKursus());
        System.out.println("Nama Kursus : " + kursus.getNamaKursus());
        System.out.println("Instruktur  : " + kursus.getInstruktur().getNama());
        System.out.println("Durasi      : " + kursus.getDurasiPertemuan() + " Pertemuan");
        System.out.println("Biaya       : " + rupiah.format(kursus.getBiaya()));

        System.out.println("\nPENDAFTARAN");
        System.out.println("Tanggal : " + pendaftaran.getTanggal().format(
                java.time.format.DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("id-ID"))));
        System.out.println("Status  : " + pendaftaran.getStatus());

        System.out.println("\nHASIL PENILAIAN");
        System.out.println("Nilai Tugas : " + penilaian.getNilaiTugas());
        System.out.println("Nilai Ujian : " + penilaian.getNilaiUjian());
        System.out.println("Nilai Akhir : " + penilaian.hitungNilaiAkhir());

        System.out.println("\nKETERANGAN");
        System.out.println("Standar Lulus : " + penilaian.getStandarLulus());
        System.out.println("Status        : " + penilaian.getStatusKelulusan());

        // Sertifikat hanya dibuat apabila peserta dinyatakan lulus.
        if (penilaian.isLulus()) {
            Sertifikat sertifikat = new Sertifikat("SRT001", peserta, kursus);
            System.out.println("\nSERTIFIKAT");
            System.out.println("Nomor Sertifikat : " + sertifikat.getNomorSertifikat());
            System.out.println("Nama Peserta     : " + sertifikat.getPeserta().getNama());
            System.out.println("Nama Kursus      : " + sertifikat.getKursus().getNamaKursus());
            System.out.println("Status           : Sertifikat Diterbitkan");
        }
    }
}
