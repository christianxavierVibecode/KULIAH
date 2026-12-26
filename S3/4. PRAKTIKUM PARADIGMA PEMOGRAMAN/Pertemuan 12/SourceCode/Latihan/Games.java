package Latihan;

import java.util.Scanner;
import java.util.Random;

public class Games {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random acak = new Random();
        int angkaRahasia = acak.nextInt(10) + 1;
        int tebakan;
        int kesempatan = 3;
        boolean menang = false;
        System.out.println("================================");
        System.out.println("      GAME TEBAK ANGKA");
        System.out.println("================================");
        System.out.println("Tebak angka dari 1 sampai 10.");
        System.out.println("Kamu memiliki 3 kesempatan.");
        while (kesempatan > 0) {
            System.out.print("\nMasukkan tebakan: ");
            String jawaban = input.nextLine();
            try {
                tebakan = Integer.parseInt(jawaban);
                if (tebakan < 1 || tebakan > 10) {
                    System.out.println(
                            "Kesalahan: angka harus 1 sampai 10!");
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
                System.out.println(
                        "Sisa kesempatan: " + kesempatan);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Kesalahan: masukkan angka, bukan huruf!");
            }
        }
        if (!menang) {
            System.out.println(
                    "\nKesempatan habis! Angka rahasianya adalah "
                            + angkaRahasia);
        }
        System.out.println("Terima kasih sudah bermain!");
        input.close();
    }
}
