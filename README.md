# Sistem Informasi Perkuliahan — Contoh Penerapan Design Pattern

Mini project Java yang menerapkan lima design pattern GoF:

| Pattern | Kategori | Kelas |
|---|---|---|
| Singleton | Creational | `singleton/DatabaseAkademik` |
| Adapter | Structural | `adapter/LayananNilai` (Target), `adapter/SistemNilaiLama` (Adaptee), `adapter/NilaiLamaAdapter` (Adapter) |
| Observer | Behavioral | `observer/KelasKuliah` (Subject), `observer/PengamatKelas` (Observer), `observer/NotifikasiMahasiswa`, `observer/NotifikasiDosenWali`, `observer/LogAkademik` (Concrete Observer) |
| Strategy | Behavioral | `strategy/SkalaPenilaian` (Strategy), `strategy/SkalaStandar`, `strategy/SkalaKetat` (Concrete Strategy) |
| Command | Behavioral | `command/PerintahKrs` (Command), `command/AmbilMataKuliah`, `command/BatalMataKuliah` (Concrete Command), `command/RiwayatKrs` (Invoker), `command/KrsMahasiswa` (Receiver) |

## Struktur folder

```text
SistemPerkuliahan/
├── README.md
└── src/
    └── perkuliahan/
        ├── Main.java
        ├── model/
        │   ├── Mahasiswa.java
        │   └── MataKuliah.java
        ├── singleton/
        │   └── DatabaseAkademik.java
        ├── adapter/
        │   ├── LayananNilai.java
        │   ├── SistemNilaiLama.java
        │   └── NilaiLamaAdapter.java
        ├── observer/
        │   ├── PengamatKelas.java
        │   ├── KelasKuliah.java
        │   ├── NotifikasiMahasiswa.java
        │   ├── NotifikasiDosenWali.java
        │   └── LogAkademik.java
        ├── strategy/
        │   ├── SkalaPenilaian.java
        │   ├── SkalaStandar.java
        │   └── SkalaKetat.java
        └── command/
            ├── PerintahKrs.java
            ├── KrsMahasiswa.java
            ├── AmbilMataKuliah.java
            ├── BatalMataKuliah.java
            └── RiwayatKrs.java
```

## Cara menjalankan (Java 11+)

Dari folder `SistemPerkuliahan`:

**Linux / macOS**
```bash
javac -d bin $(find src -name "*.java")
java -cp bin perkuliahan.Main
```

**Windows (Command Prompt)**
```bat
dir /s /b src\*.java > sources.txt
javac -d bin @sources.txt
java -cp bin perkuliahan.Main
```

Atau buka folder ini di IntelliJ IDEA / NetBeans / VS Code, tandai `src` sebagai *source root*, lalu jalankan `perkuliahan.Main`.