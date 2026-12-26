package Latihan;

class Mahasiswa {
    String nama = "Budi";
    String nim = "23541001";

    // LENGKAPI 1:
    // Buat Inner Class bernama Nilai
    class Nilai {
        double uts;
        double uas;
        double tugas;

        // LENGKAPI 2:
        // Buat konstruktor untuk mengisi nilai
        Nilai(double uts, double uas, double tugas) {
            this.uts = uts;
            this.uas = uas;
            this.tugas = tugas;
        }

        // LENGKAPI 3:
        // Buat method hitungNilaiAkhir()
        // Ketentuan perhitungan:
        // Nilai akhir = (UTS × 30%) + (UAS × 40%) + (Tugas × 30%).
        double hitungNilaiAkhir() {
            return (uts * 0.3) + (uas * 0.4) + (tugas * 0.3);
        }

        // LENGKAPI 4:
        // Buat method tampilNilai()
        void tampilNilai() {
            // tampilkan nama mahasiswa
            System.out.println("Nama: " + nama);

            // tampilkan NIM
            System.out.println("NIM: " + nim);

            // tampilkan nilai UTS, UAS, dan tugas
            System.out.println("UTS: " + uts);
            System.out.println("UAS: " + uas);
            System.out.println("Tugas: " + tugas);

            // tampilkan nilai akhir
            System.out.println("Nilai Akhir: " + hitungNilaiAkhir());
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // LENGKAPI 5:
        // Buat objek Mahasiswa
        Mahasiswa mhs = new Mahasiswa();

        // LENGKAPI 6:
        // Buat objek Inner Class Nilai
        // UTS = 80, UAS = 90, Tugas = 85
        Mahasiswa.Nilai nilai = mhs.new Nilai(80, 90, 85);

        // LENGKAPI 7:
        // Panggil method tampilNilai()
        nilai.tampilNilai();
    }
}
