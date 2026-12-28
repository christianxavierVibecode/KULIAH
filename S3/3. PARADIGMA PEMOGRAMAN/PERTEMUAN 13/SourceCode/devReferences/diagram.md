# Analisis dan Diagram Sistem Pembayaran Digital

## Analisis kebutuhan

- Sistem menyediakan tiga metode: E-Wallet, Transfer Bank, dan Kartu Kredit.
- Ketiga metode mengikuti kontrak `Pembayaran`, dengan operasi untuk mendapatkan nama metode dan memproses pembayaran.
- Program menyimpan objek dengan tipe `Pembayaran`, lalu memproses nominal Rp250.000 pada setiap objek. Pemanggilan `prosesPembayaran` dijalankan melalui implementasi kelas konkret masing-masing.
- Keluaran menampilkan nama metode, nominal pembayaran, dan status berhasil.

## Class diagram

```mermaid
classDiagram
    class Pembayaran {
        <<interface>>
        +tampilkanMetode() String
        +prosesPembayaran(jumlah: double) void
    }

    class EWallet {
        +tampilkanMetode() String
        +prosesPembayaran(jumlah: double) void
    }

    class TransferBank {
        +tampilkanMetode() String
        +prosesPembayaran(jumlah: double) void
    }

    class KartuKredit {
        +tampilkanMetode() String
        +prosesPembayaran(jumlah: double) void
    }

    class SistemPembayaranDigital {
        +main(args: String[]) void
    }

    Pembayaran <|.. EWallet
    Pembayaran <|.. TransferBank
    Pembayaran <|.. KartuKredit
    SistemPembayaranDigital ..> Pembayaran : menggunakan array
```

## Sequence diagram

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main as SistemPembayaranDigital
    participant Daftar as Pembayaran[]
    participant Metode as Objek Pembayaran
    participant Konsol

    Pengguna->>Main: menjalankan program
    Main->>Konsol: tampilkan judul
    Main->>Daftar: buat EWallet, TransferBank, KartuKredit
    loop setiap metode dalam daftar
        Main->>Metode: tampilkanMetode()
        Note over Main,Metode: Objek konkret bergantian: EWallet, TransferBank, KartuKredit
        Metode-->>Main: nama metode
        Main->>Konsol: tampilkan nama metode
        Main->>Metode: prosesPembayaran(250000)
        Metode->>Konsol: tampilkan nominal pembayaran
        Metode->>Konsol: tampilkan pembayaran berhasil
    end
    Main-->>Pengguna: program selesai
```

## Menjalankan program

Dari folder utama proyek, kompilasi dan jalankan:

```text
javac Pembayaran.java EWallet.java TransferBank.java KartuKredit.java SistemPembayaranDigital.java
java SistemPembayaranDigital
```

## Output

```text
=== SISTEM PEMBAYARAN DIGITAL ===

Metode: E-Wallet
Pembayaran sebesar Rp250000
Pembayaran berhasil!

Metode: Transfer Bank
Pembayaran sebesar Rp250000
Pembayaran berhasil!

Metode: Kartu Kredit
Pembayaran sebesar Rp250000
Pembayaran berhasil!
```
