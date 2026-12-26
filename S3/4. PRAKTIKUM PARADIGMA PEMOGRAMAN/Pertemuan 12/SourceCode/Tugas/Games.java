package Tugas;

import java.util.Scanner;
import java.util.Random;

public class Games {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random acak = new Random();
        System.out.println("================================");
        System.out.println("      GAME TEBAK ANGKA");
        System.out.println("================================");

        String mainLagi;
        do {
            int angkaRahasia = acak.nextInt(10) + 1;
            int kesempatan = 5;
            boolean menang = false;
            System.out.println("\nTebak angka dari 1 sampai 10.");
            System.out.println("Kamu memiliki 5 kesempatan.");

            while (kesempatan > 0) {
                System.out.print("\nMasukkan tebakan: ");
                String jawaban = input.nextLine();
                try {
                    int tebakan = Integer.parseInt(jawaban);
                    if (tebakan < 1 || tebakan > 10) {
                        System.out.println("Kesalahan: angka harus 1 sampai 10!");
                        System.out.println("Angka tidak boleh keluar dari batas 1 sampai 10.");
                        continue;
                    }

                    kesempatan--;

                    if (tebakan == angkaRahasia) {
                        System.out.println("Hebat! Tebakan kamu benar!");
                        menang = true;
                        break;
                    } else if (tebakan < angkaRahasia) {
                        System.out.println("Terlalu kecil!");
                    } else {
                        System.out.println("Terlalu besar!");
                    }
                    System.out.println("Sisa kesempatan: " + kesempatan);

                } catch (NumberFormatException e) {
                    System.out.println("Kesalahan: masukkan angka, bukan huruf!");
                    System.out.println("Kesempatan tidak berkurang karena input bukan angka.");
                }
            }

            if (!menang) {
                System.out.println("\nKesempatan habis! Angka rahasianya adalah " + angkaRahasia);
            }
            System.out.println("Jumlah tebakan yang valid adalah " + (5 - kesempatan));

            do {
                System.out.print("Main lagi? (y/n): ");
                mainLagi = input.nextLine().trim();
                if (!mainLagi.equalsIgnoreCase("y") && !mainLagi.equalsIgnoreCase("n")) {
                    System.out.println("Masukkan y untuk ya atau n untuk tidak.");
                }
            } while (!mainLagi.equalsIgnoreCase("y") && !mainLagi.equalsIgnoreCase("n"));
        } while (mainLagi.equalsIgnoreCase("y"));

        System.out.println("Terima kasih sudah bermain!");
        input.close();
    }
}
