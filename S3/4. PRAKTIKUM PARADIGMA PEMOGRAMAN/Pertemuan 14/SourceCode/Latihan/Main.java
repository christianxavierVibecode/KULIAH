package Latihan;

class Rekening {
    int saldo = 1000000;

    void tarik(String nama, int jumlah) {
        int saldoAwal = saldo;
        System.out.println(nama + " membaca saldo: " + saldoAwal);

        // TODO 1: Tambahkan jeda 1 detik
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (saldoAwal >= jumlah) {
            // TODO 2: Kurangi saldo berdasarkan saldoAwal
            saldo = saldoAwal - jumlah;
            System.out.println(nama + " berhasil menarik uang");
        } else {
            System.out.println(nama + " gagal menarik uang");
        }
    }
}

class Nasabah extends Thread {
    Rekening rekening;
    String nama;
    int jumlah;

    Nasabah(Rekening r, String n, int j) {
        rekening = r;
        nama = n;
        jumlah = j;
    }

    public void run() {
        rekening.tarik(nama, jumlah);
    }
}

public class Main {
    public static void main(String[] args) {

        Rekening r = new Rekening();

        Nasabah A = new Nasabah(r, "Nasabah A", 700000);
        Nasabah B = new Nasabah(r, "Nasabah B", 500000);

        A.start();
        B.start();
    }
}
