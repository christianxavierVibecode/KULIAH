package Tugas;

public class Deadlock {

    static Object printer1 = new Object();
    static Object printer2 = new Object();

    public static void main(String[] args) {
        Thread A = new Thread(() -> {
            synchronized (printer1) {
                System.out.println("A menggunakan Printer 1");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("A menunggu Printer 2");
                // TODO 1: Gunakan synchronized untuk printer2
                synchronized (printer2) {
                    System.out.println("A menggunakan Printer 2");
                }
                System.out.println("A selesai menggunakan printer");
            }
        });

        Thread B = new Thread(() -> {
            synchronized (printer1) {
                System.out.println("B menggunakan Printer 1");

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }

                System.out.println("B menunggu Printer 2");

                synchronized (printer2) {
                    System.out.println("B menggunakan Printer 2");
                }
                System.out.println("B selesai menggunakan printer");
            }
        });

        A.start();
        B.start();
    }
}
