public class SistemPembayaranDigital {
    public static void main(String[] args) {
        System.out.println("=== SISTEM PEMBAYARAN DIGITAL ===");
        System.out.println();

        // Interface dipakai sebagai tipe umum untuk seluruh metode pembayaran.
        Pembayaran[] metodePembayaran = {
                new EWallet(),
                new TransferBank(),
                new KartuKredit()
        };
        double jumlah = 250_000;

        for (int i = 0; i < metodePembayaran.length; i++) {
            Pembayaran metode = metodePembayaran[i];
            System.out.println("Metode: " + metode.tampilkanMetode());

            // Polimorfisme: implementasi dipilih sesuai kelas objek saat program berjalan.
            metode.prosesPembayaran(jumlah);

            if (i < metodePembayaran.length - 1) {
                System.out.println();
            }
        }
    }
}
