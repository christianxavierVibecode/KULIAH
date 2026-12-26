package Tugas;

class Kendaraan {

    String merek = "Honda";
    int tahunProduksi = 2024;

    // LENGKAPI 1:
    // Buat Inner Class bernama Mesin
    class Mesin {
        int kapasitas;
        String bahanBakar;

        // LENGKAPI 2:
        // Buat konstruktor Mesin
        Mesin(int kapasitas, String bahanBakar) {
            this.kapasitas = kapasitas;
            this.bahanBakar = bahanBakar;
        }

        // LENGKAPI 3:
        // Buat method tampilInformasi()
        void tampilInformasi() {
            // tampilkan merek kendaraan
            System.out.println("Merek: " + merek);

            // tampilkan tahun produksi
            System.out.println("Tahun Produksi: " + tahunProduksi);

            // tampilkan kapasitas mesin
            System.out.println("Kapasitas Mesin: " + kapasitas);

            // tampilkan jenis bahan bakar
            System.out.println("Bahan Bakar: " + bahanBakar);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // LENGKAPI 4:
        // Buat objek Kendaraan
        Kendaraan kendaraan = new Kendaraan();

        // LENGKAPI 5:
        // Buat objek Inner Class Mesin
        // Kapasitas mesin = 150
        // Bahan bakar = Bensin
        Kendaraan.Mesin mesin = kendaraan.new Mesin(150, "Bensin");

        // LENGKAPI 6:
        // Panggil method tampilInformasi()
        mesin.tampilInformasi();
    }
}
