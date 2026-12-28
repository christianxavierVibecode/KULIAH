import java.util.Scanner;

public class Registrasi {
    private String nama;
    private int umur;
    private long biayaPelatihan;

    public void daftarPeserta(Scanner scanner) {
        System.out.println("=== REGISTRASI PELATIHAN ===");

        try {
            System.out.print("Nama  : ");
            nama = scanner.nextLine().trim();
            if (nama.isEmpty()) {
                throw new IllegalArgumentException("Nama peserta tidak boleh kosong.");
            }

            System.out.print("Umur  : ");
            umur = Integer.parseInt(scanner.nextLine().trim());
            if (umur < 17) {
                throw new IllegalArgumentException("Umur minimal peserta adalah 17 tahun.");
            }

            System.out.print("Biaya : ");
            biayaPelatihan = Long.parseLong(scanner.nextLine().trim());
            if (biayaPelatihan <= 0) {
                throw new IllegalArgumentException("Biaya pelatihan harus lebih besar dari nol.");
            }

            System.out.println();
            System.out.println("Registrasi berhasil!");
            System.out.println();
            new DetailRegistrasi().tampilkan();
        } catch (NumberFormatException e) {
            System.out.println();
            System.out.println("Registrasi gagal!");
            System.out.println("Umur dan biaya harus diisi dengan angka yang valid.");
        } catch (IllegalArgumentException e) {
            System.out.println();
            System.out.println("Registrasi gagal!");
            System.out.println(e.getMessage());
        }
    }

    private class DetailRegistrasi {
        private void tampilkan() {
            System.out.println("=== DETAIL REGISTRASI ===");
            System.out.println("Nama Peserta : " + nama);
            System.out.println("Umur         : " + umur + " tahun");
            System.out.println("Biaya        : Rp" + biayaPelatihan);
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Registrasi registrasi = new Registrasi();
            registrasi.daftarPeserta(scanner);
        }
    }
}
