package tugas;

interface PembayaranKuliah {
    public double hitungDiskon();

    public double hitungTotalBayar();

    public void tampilkanTagihan();
}

class Mahasiswa implements PembayaranKuliah {
    String nama;
    String nim;
    double biayaKuliah;
    int jumlahSKS;

    // Kontruktor Mahasiswa
    Mahasiswa(String nama, String nim, int biayaKuliah, int jumlahSKS) {
        this.nama = nama;
        this.nim = nim;
        this.biayaKuliah = biayaKuliah;
        this.jumlahSKS = jumlahSKS;
    }

    // Method dari Interface PembayaranKuliah
    @Override
    public double hitungDiskon() {
        if (jumlahSKS >= 20) {
            return biayaKuliah * 0.1;
        } else {
            return biayaKuliah * 0;
        }
    }

    // Method dari Interface PembayaranKuliah
    @Override
    public double hitungTotalBayar() {
        return biayaKuliah - hitungDiskon();
    }

    // Method dari Interface PembayaranKuliah
    @Override
    public void tampilkanTagihan() {
        System.out.println("=========================================");
        System.out.println("           INFORMASI MAHASISWA           ");
        System.out.println("=========================================");
        System.out.printf("%-15s : %s%n", "Nama", nama);
        System.out.printf("%-15s : %s%n", "NIM", nim);
        System.out.printf("%-15s : %d%n", "Jumlah SKS", jumlahSKS);
        System.out.printf("%-15s : Rp%,.2f%n", "Biaya Kuliah", biayaKuliah);
        System.out.printf("%-15s : Rp%,.2f%n", "Diskon", hitungDiskon());
        System.out.printf("%-15s : Rp%,.2f%n", "Total Bayar", hitungTotalBayar());
        System.out.println("=========================================");

    }

}

public class Main {
    public static void main(String[] args) {
        Mahasiswa Andi = new Mahasiswa("Andi", "26001", 4000000, 22);
        Mahasiswa Sinta = new Mahasiswa("Sinta", "26002", 4000000, 18);

        Andi.tampilkanTagihan();
        System.out.println();
        Sinta.tampilkanTagihan();
    }
}
