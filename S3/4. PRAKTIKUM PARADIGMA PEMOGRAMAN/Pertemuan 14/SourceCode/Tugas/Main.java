package Tugas;

class Rekening {
    int saldo = 1000000;

    // TODO 1: Tambahkan synchronized pada method ini
    synchronized void tarik(String nama, int jumlah) {

        System.out.println(nama + " ingin menarik Rp" + jumlah);
        if (saldo >= jumlah) {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            // TODO 2: Kurangi saldo
            saldo -= jumlah;
            System.out.println(nama + " berhasil menarik uang");
        } else {
            System.out.println(nama + " gagal, saldo tidak cukup");
        }
        System.out.println("Saldo sekarang: Rp" + saldo);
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
