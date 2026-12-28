# Analisis Kebutuhan dan Diagram Registrasi

## Analisis kebutuhan

Program menerima nama, umur, dan biaya pelatihan dari pengguna. Nama tidak boleh kosong, umur harus minimal 17 tahun, dan biaya harus lebih besar dari nol. Umur dan biaya dibaca sebagai angka; format yang tidak valid ditangani dengan `NumberFormatException`, sedangkan data yang melanggar aturan ditolak menggunakan `IllegalArgumentException`.

`Registrasi` mengelola data dan alur pendaftaran. Pendaftaran memvalidasi nama dan umur sebelum meminta biaya, sehingga peserta yang belum memenuhi batas umur langsung mendapat pesan kegagalan. Jika seluruh data valid, inner class `DetailRegistrasi` menampilkan data peserta yang berhasil mendaftar.

## Class diagram

```mermaid
classDiagram
    class Registrasi {
        -String nama
        -int umur
        -long biayaPelatihan
        +daftarPeserta(scanner: Scanner) void
        +main(args: String[]) void
    }
    class DetailRegistrasi {
        -tampilkan() void
    }
    Registrasi *-- DetailRegistrasi : inner class
    DetailRegistrasi ..> Registrasi : membaca data peserta
```

## Sequence diagram

```mermaid
sequenceDiagram
    actor Pengguna
    participant Main as Registrasi.main
    participant R as Registrasi
    participant D as DetailRegistrasi

    Main->>R: buat objek Registrasi
    Main->>R: daftarPeserta(scanner)
    R->>Pengguna: minta nama
    Pengguna-->>R: masukkan nama
    R->>R: validasi nama
    R->>Pengguna: minta umur
    Pengguna-->>R: masukkan umur
    R->>R: parse dan validasi umur
    alt umur tidak valid atau kurang dari 17
        R-->>Pengguna: Registrasi gagal (format angka atau batas umur)
    else umur valid
        R->>Pengguna: minta biaya
        Pengguna-->>R: masukkan biaya
        R->>R: parse dan validasi biaya > 0
        alt biaya tidak valid atau bukan angka
            R-->>Pengguna: Registrasi gagal (format angka atau biaya)
        else semua data valid
            R-->>Pengguna: Registrasi berhasil
            R->>D: buat objek inner class
            D-->>Pengguna: tampilkan detail peserta
        end
    end
```

## Skenario uji

Jalankan `javac Registrasi.java` lalu `java Registrasi`. Masukkan satu set data untuk tiap skenario:

| Skenario | Nama | Umur | Biaya | Hasil yang diharapkan |
| --- | --- | --- | --- | --- |
| Registrasi berhasil | Andi | 20 | 500000 | Registrasi berhasil dan detail peserta ditampilkan |
| Umur di bawah minimum | Budi | 15 | — | Registrasi gagal dengan pesan umur minimal 17 tahun; biaya tidak diminta |
| Format angka salah | Citra | dua puluh | — | Registrasi gagal dengan pesan bahwa umur dan biaya harus berupa angka |
| Biaya tidak valid | Dedi | 21 | 0 | Registrasi gagal karena biaya harus lebih besar dari nol |
