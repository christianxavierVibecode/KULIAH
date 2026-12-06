# Sistem Kursus dan Pelatihan Online (Java)

## Kebutuhan

-   JDK 17 atau lebih baru.

## Menjalankan program

Jalankan perintah berikut dari direktori `SistemKursusJava`:

``` bash
javac -Xlint:all -d out $(find src -name "*.java")
java -cp out main.Main
```

Pada Windows Command Prompt, jika perintah `find` tidak tersedia,
gunakan PowerShell:

``` powershell
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -Xlint:all -d out $files
java -cp out main.Main
```

## Struktur package

Program terdiri dari 14 class yang dikelompokkan ke dalam 6 package
berdasarkan fungsi dan tanggung jawabnya.

  -----------------------------------------------------------------------
  Package                 Class                   Fungsi
  ----------------------- ----------------------- -----------------------
  `peserta`               `Peserta`               Kelas abstrak induk
                                                  untuk seluruh jenis
                                                  peserta.

  `peserta`               `Mahasiswa`             Menyimpan data peserta
                                                  dengan jenis mahasiswa.

  `peserta`               `Umum`                  Menyimpan data peserta
                                                  umum.

  `peserta`               `Karyawan`              Menyimpan data peserta
                                                  dengan jenis karyawan.

  `kursus`                `Kursus`                Kelas abstrak induk
                                                  untuk seluruh jenis
                                                  kursus.

  `kursus`                `KursusPemrograman`     Merepresentasikan
                                                  kursus pemrograman.

  `kursus`                `KursusDesain`          Merepresentasikan
                                                  kursus desain.

  `kursus`                `KursusBisnis`          Merepresentasikan
                                                  kursus bisnis digital.

  `kursus`                `Materi`                Menyimpan data materi
                                                  pembelajaran.

  `instruktur`            `Instruktur`            Menyimpan data
                                                  instruktur kursus.

  `pendaftaran`           `Pendaftaran`           Menghubungkan peserta
                                                  dengan kursus dan
                                                  menyimpan data
                                                  transaksi pendaftaran.

  `penilaian`             `Penilaian`             Mengelola nilai,
                                                  menghitung nilai akhir,
                                                  dan menentukan
                                                  kelulusan.

  `penilaian`             `Sertifikat`            Menyimpan data
                                                  sertifikat peserta yang
                                                  telah lulus.

  `main`                  `Main`                  Menjadi titik awal
                                                  eksekusi program dan
                                                  mengatur proses utama.
  -----------------------------------------------------------------------

Nilai akhir dihitung dari rata-rata nilai tugas dan ujian. Peserta
dinyatakan lulus jika nilai akhir minimal 70.

## Class Diagram

Class Diagram berikut menggambarkan struktur statis program, meliputi
pembagian package, atribut, method, pewarisan (inheritance), serta
hubungan antarclass.

``` mermaid
classDiagram
direction TB

namespace peserta {
    class Peserta {
        <<abstract>>
        -String idPeserta
        -String nama
        +Peserta(String idPeserta, String nama)
        +getIdPeserta() String
        +getNama() String
        +setNama(String nama) void
        +getJenisPeserta() String
    }

    class Mahasiswa {
        +Mahasiswa(String idPeserta, String nama)
        +getJenisPeserta() String
    }

    class Umum {
        +Umum(String idPeserta, String nama)
        +getJenisPeserta() String
    }

    class Karyawan {
        +Karyawan(String idPeserta, String nama)
        +getJenisPeserta() String
    }
}

namespace kursus {
    class Kursus {
        <<abstract>>
        -String kodeKursus
        -String namaKursus
        -int durasiPertemuan
        -double biaya
        -Instruktur instruktur
        -List~Materi~ daftarMateri
        +Kursus(String kodeKursus, String namaKursus, int durasiPertemuan, double biaya, Instruktur instruktur)
        +getKodeKursus() String
        +getNamaKursus() String
        +setNamaKursus(String namaKursus) void
        +getDurasiPertemuan() int
        +getBiaya() double
        +setBiaya(double biaya) void
        +setDurasiPertemuan(int durasi) void
        +getInstruktur() Instruktur
        +setInstruktur(Instruktur instruktur) void
        +tambahMateri(Materi materi) void
        +getDaftarMateri() List~Materi~
        +getJenisKursus() String
    }

    class KursusPemrograman {
        +KursusPemrograman(String kode, String nama, int durasi, double biaya, Instruktur instruktur)
        +getJenisKursus() String
    }

    class KursusDesain {
        +KursusDesain(String kode, String nama, int durasi, double biaya, Instruktur instruktur)
        +getJenisKursus() String
    }

    class KursusBisnis {
        +KursusBisnis(String kode, String nama, int durasi, double biaya, Instruktur instruktur)
        +getJenisKursus() String
    }

    class Materi {
        -String namaMateri
        +Materi(String namaMateri)
        +getNamaMateri() String
    }
}

namespace instruktur {
    class Instruktur {
        -String idInstruktur
        -String nama
        +Instruktur(String idInstruktur, String nama)
        +getIdInstruktur() String
        +getNama() String
        +setNama(String nama) void
    }
}

namespace pendaftaran {
    class Pendaftaran {
        -Peserta peserta
        -Kursus kursus
        -LocalDate tanggal
        -String status
        +Pendaftaran(Peserta peserta, Kursus kursus, LocalDate tanggal)
        +getPeserta() Peserta
        +getKursus() Kursus
        +getTanggal() LocalDate
        +getStatus() String
    }
}

namespace penilaian {
    class Penilaian {
        -Pendaftaran pendaftaran
        -double nilaiTugas
        -double nilaiUjian
        -double standarLulus
        +Penilaian(Pendaftaran pendaftaran, double nilaiTugas, double nilaiUjian, double standarLulus)
        -validasiNilai(double nilai) void
        +setNilaiTugas(double nilai) void
        +setNilaiUjian(double nilai) void
        +getNilaiTugas() double
        +getNilaiUjian() double
        +getStandarLulus() double
        +getPendaftaran() Pendaftaran
        +hitungNilaiAkhir() double
        +isLulus() boolean
        +getStatusKelulusan() String
    }

    class Sertifikat {
        -String nomorSertifikat
        -Peserta peserta
        -Kursus kursus
        +Sertifikat(String nomorSertifikat, Peserta peserta, Kursus kursus)
        +getNomorSertifikat() String
        +getPeserta() Peserta
        +getKursus() Kursus
    }
}

namespace main {
    class Main {
        +main(String[] args)$ void
    }
}

%% Inheritance
Peserta <|-- Mahasiswa
Peserta <|-- Umum
Peserta <|-- Karyawan

Kursus <|-- KursusPemrograman
Kursus <|-- KursusDesain
Kursus <|-- KursusBisnis

%% Relasi antarkelas
Kursus "1" --> "1" Instruktur : instruktur
Kursus "1" o-- "0..*" Materi : daftarMateri

Pendaftaran "0..*" --> "1" Peserta : peserta
Pendaftaran "0..*" --> "1" Kursus : kursus

Penilaian "0..*" --> "1" Pendaftaran : pendaftaran

Sertifikat "0..*" --> "1" Peserta : peserta
Sertifikat "0..*" --> "1" Kursus : kursus

%% Dependency dari Main berdasarkan alur program
Main ..> Mahasiswa : 1. Membuat peserta
Main ..> Instruktur : 2. Membuat instruktur
Main ..> KursusPemrograman : 3. Membuat kursus
Main ..> Materi : 4. Membuat materi
Main ..> Kursus : 4. tambahMateri()
Main ..> Pendaftaran : 5. Membuat pendaftaran
Main ..> Penilaian : 6. Membuat penilaian
Main ..> Penilaian : 7. Menghitung dan mengecek kelulusan
Main ..> Sertifikat : 8. Membuat sertifikat jika lulus
```

## Sequence Diagram

Sequence Diagram berikut menggambarkan urutan komunikasi antarobjek
ketika program dijalankan. Diagram dimulai dari pemanggilan `main()` dan
berlanjut melalui pembuatan peserta, instruktur, kursus, materi,
pendaftaran, penilaian, hingga penerbitan sertifikat.

``` mermaid
sequenceDiagram
    autonumber

    actor User as Pengguna
    participant Main as Main
    participant Mahasiswa
    participant Peserta as Peserta (Abstract)
    participant Instruktur
    participant KP as KursusPemrograman
    participant Kursus as Kursus (Abstract)
    participant M1 as Materi 1
    participant M2 as Materi 2
    participant Pendaftaran
    participant Penilaian
    participant Sertifikat

    %% 1. Memulai program dan membuat peserta
    User->>Main: Menjalankan main()
    activate Main

    Main->>Mahasiswa: new Mahasiswa("PS001", "Andi")
    activate Mahasiswa
    Mahasiswa->>Peserta: super("PS001", "Andi")
    activate Peserta
    Peserta-->>Mahasiswa: Inisialisasi atribut peserta
    deactivate Peserta
    Mahasiswa-->>Main: Objek Mahasiswa
    deactivate Mahasiswa

    %% 2. Membuat instruktur dan kursus
    Main->>Instruktur: new Instruktur("I001", "Budi")
    activate Instruktur
    Instruktur-->>Main: Objek Instruktur
    deactivate Instruktur

    Main->>KP: new KursusPemrograman("K001", "Pemrograman Java", 8, 750000, instruktur)
    activate KP
    KP->>Kursus: super(kode, nama, durasi, biaya, instruktur)
    activate Kursus
    Kursus-->>KP: Inisialisasi atribut kursus
    deactivate Kursus
    KP-->>Main: Objek KursusPemrograman
    deactivate KP

    %% 3. Menambahkan materi
    Main->>M1: new Materi("Pengenalan Java")
    M1-->>Main: Objek Materi 1
    Main->>Kursus: tambahMateri(Materi 1)
    Kursus-->>Main: Materi ditambahkan

    Main->>M2: new Materi("Dasar Pemrograman Berorientasi Objek")
    M2-->>Main: Objek Materi 2
    Main->>Kursus: tambahMateri(Materi 2)
    Kursus-->>Main: Materi ditambahkan

    %% 4. Membuat pendaftaran
    Main->>Pendaftaran: new Pendaftaran(peserta, kursus, tanggal)
    activate Pendaftaran
    Note right of Pendaftaran: Status pendaftaran: Terdaftar
    Pendaftaran-->>Main: Objek Pendaftaran
    deactivate Pendaftaran

    %% 5. Membuat dan memvalidasi penilaian
    Main->>Penilaian: new Penilaian(pendaftaran, 85, 90, 70)
    activate Penilaian
    Penilaian->>Penilaian: validasiNilai(85)
    Penilaian->>Penilaian: validasiNilai(90)
    Penilaian-->>Main: Objek Penilaian
    deactivate Penilaian

    %% 6. Menghitung nilai akhir dan status kelulusan
    Main->>Penilaian: hitungNilaiAkhir()
    activate Penilaian
    Penilaian->>Penilaian: (85 + 90) / 2.0
    Penilaian-->>Main: 87.5
    deactivate Penilaian

    Main->>Penilaian: getStatusKelulusan()
    activate Penilaian
    Penilaian->>Penilaian: isLulus()
    Penilaian->>Penilaian: hitungNilaiAkhir()
    Penilaian-->>Penilaian: 87.5 >= 70
    Penilaian-->>Main: "LULUS"
    deactivate Penilaian

    %% 7. Memeriksa kelulusan dan menerbitkan sertifikat
    Main->>Penilaian: isLulus()
    activate Penilaian
    Penilaian->>Penilaian: hitungNilaiAkhir()
    Penilaian-->>Main: true
    deactivate Penilaian

    alt Peserta dinyatakan LULUS
        Main->>Sertifikat: new Sertifikat("SRT001", peserta, kursus)
        activate Sertifikat
        Sertifikat-->>Main: Objek Sertifikat
        deactivate Sertifikat

        Main->>Sertifikat: getNomorSertifikat()
        Sertifikat-->>Main: "SRT001"

        Main->>Sertifikat: getPeserta()
        Sertifikat-->>Main: Objek Peserta

        Main->>Sertifikat: getKursus()
        Sertifikat-->>Main: Objek Kursus
    else Peserta TIDAK LULUS
        Note over Main,Sertifikat: Sertifikat tidak dibuat
    end

    %% 8. Mengakhiri program
    Main-->>User: Menampilkan hasil eksekusi
    deactivate Main
```

## Konsep OOP yang Diterapkan

-   **Inheritance:** `Mahasiswa`, `Umum`, dan `Karyawan` mewarisi
    `Peserta`; sedangkan `KursusPemrograman`, `KursusDesain`, dan
    `KursusBisnis` mewarisi `Kursus`.
-   **Abstraction:** `Peserta` dan `Kursus` digunakan sebagai abstract
    class.
-   **Encapsulation:** atribut kelas dikelola melalui akses dan method
    yang disediakan oleh masing-masing kelas.
-   **Association:** `Pendaftaran` menghubungkan objek `Peserta` dengan
    objek `Kursus`.
-   **Polymorphism:** jenis peserta dan jenis kursus dapat
    direpresentasikan melalui kelas turunan dari kelas abstraknya.

## Aturan Penilaian

Nilai akhir diperoleh dari rata-rata nilai tugas dan nilai ujian:

`Nilai Akhir = (Nilai Tugas + Nilai Ujian) / 2`

Peserta dinyatakan lulus apabila nilai akhir lebih besar atau sama
dengan 70. Sertifikat diterbitkan apabila peserta memenuhi ketentuan
kelulusan tersebut.
