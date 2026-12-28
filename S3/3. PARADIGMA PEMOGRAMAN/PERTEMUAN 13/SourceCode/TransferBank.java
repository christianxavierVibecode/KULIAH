public class TransferBank implements Pembayaran {
    @Override
    public String tampilkanMetode() {
        return "Transfer Bank";
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.printf("Pembayaran sebesar Rp%.0f%n", jumlah);
        System.out.println("Pembayaran berhasil!");
    }
}
