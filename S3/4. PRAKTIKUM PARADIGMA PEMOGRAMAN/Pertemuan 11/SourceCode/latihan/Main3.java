// File : Latihan/Main3.java
interface Pembayaran {
    void prosesPembayaran();
}
class PembayaranUKT implements Pembayaran {
    private String nama;
    private double jumlah;
    public PembayaranUKT(String nama, double jumlah) {
        this.nama = nama;
        this.jumlah = jumlah;
    }
    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran UKT");
        System.out.println("Nama   : " + nama);
        System.out.printf("Jumlah : Rp%.0f%n", jumlah);
    }
}
class PembayaranWisuda implements Pembayaran {
    private String nama;
    private double jumlah;
    public PembayaranWisuda(String nama, double jumlah) {
        this.nama = nama;
        this.jumlah = jumlah;
    }

    @Override
    public void prosesPembayaran() {
        System.out.println("Pembayaran Wisuda");
        System.out.println("Nama   : " + nama);
        System.out.printf("Jumlah : Rp%.0f%n", jumlah);
    }
}
public class Main3 {
    public static void main(String[] args) {
        Pembayaran[] daftar = {
            new PembayaranUKT("Ani", 4000000),
            new PembayaranWisuda("Budi", 1500000)
        };
        for (Pembayaran p: daftar) {
            p.prosesPembayaran();
            System.out.println("----------------");
        }
    }
}