package latihan;

interface InformasiBuku {
    void tampilkanInfo();
}

class Buku implements InformasiBuku {
    String judul;
    String pengarang;
    double harga;

    Buku(String j, String p, double h) {
        judul = j;
        pengarang = p;
        harga = h;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Judul: " + judul);
        System.out.println("Pengarang: " + pengarang);
        System.out.println("Harga: Rp" + harga);
    }
}

public class Main {
    public static void main(String[] args) {
        Buku b = new Buku(
                "Belajar Java",
                "Andi",
                75000);
        b.tampilkanInfo();
    }
}
