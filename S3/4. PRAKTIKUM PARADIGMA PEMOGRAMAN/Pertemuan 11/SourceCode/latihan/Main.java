// File : Latihan/Main.java
class Pegawai {
    protected String nama;
    protected double gajiPokok;
    public Pegawai(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }
    public double hitungGaji() {
        return gajiPokok;
    }
}
class Dosen extends Pegawai {
    private double tunjanganMengajar;
    public Dosen(String nama, double gajiPokok,
        double tunjanganMengajar) {
        super(nama, gajiPokok);
        this.tunjanganMengajar = tunjanganMengajar;
    }
    @Override
    public double hitungGaji() {
        return gajiPokok + tunjanganMengajar;
    }
}
class Staf extends Pegawai {
    private double tunjanganAdministrasi;
    public Staf(String nama, double gajiPokok,
        double tunjanganAdministrasi) {
        super(nama, gajiPokok);
        this.tunjanganAdministrasi = tunjanganAdministrasi;
    }
    @Override
    public double hitungGaji() {
        return gajiPokok + tunjanganAdministrasi;
    }
}
public class Main {
    public static void main(String[] args) {
        Pegawai[] daftar = {
            new Dosen("Rina", 5000000, 2000000),
            new Staf("Budi", 4000000, 1000000)
        };
        for (Pegawai p: daftar) {
            System.out.println(
                p.nama + " menerima gaji Rp" +
                p.hitungGaji()
            );
        }
    }
}