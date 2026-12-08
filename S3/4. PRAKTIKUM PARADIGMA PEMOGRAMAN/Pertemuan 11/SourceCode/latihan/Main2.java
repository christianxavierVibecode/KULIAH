// File : Latihan/Main2.java
class Kendaraan {
    protected String merk;
    // Constructor class induk
    public Kendaraan(String merk) {
        this.merk = merk;
    }
    public void tampilkanInfo() {
        System.out.println("Kendaraan: " + merk);
    }
}
class Mobil extends Kendaraan {
    private int jumlahPintu;
    // Constructor class Mobil
    public Mobil(String merk, int jumlahPintu) {
        super(merk);
        this.jumlahPintu = jumlahPintu;
    }
    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis       : Mobil");
        System.out.println("Merk        : " + merk);
        System.out.println("Jumlah pintu: " + jumlahPintu);
    }
}
class Motor extends Kendaraan {
    private String jenisMotor;
    // Constructor class Motor
    public Motor(String merk, String jenisMotor) {
        super(merk);
        this.jenisMotor = jenisMotor;
    }
    @Override
    public void tampilkanInfo() {
        System.out.println("Jenis motor : " + jenisMotor);
        System.out.println("Merk        : " + merk);
    }
}
public class Main2 {
    public static void main(String[] args) {
        Kendaraan[] daftar = {
            new Mobil("Toyota", 4),
            new Motor("Honda", "Matic")
        };
        for (Kendaraan k: daftar) {
            k.tampilkanInfo();
            System.out.println("----------------");
        }
    }
}