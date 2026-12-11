package perkuliahan;

import java.util.List;

import perkuliahan.adapter.LayananNilai;
import perkuliahan.adapter.NilaiLamaAdapter;
import perkuliahan.adapter.SistemNilaiLama;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;
import perkuliahan.observer.KelasKuliah;
import perkuliahan.observer.LogAkademik;
import perkuliahan.observer.NotifikasiDosenWali;
import perkuliahan.observer.NotifikasiMahasiswa;
import perkuliahan.singleton.DatabaseAkademik;
import perkuliahan.strategy.SkalaKetat;
import perkuliahan.strategy.SkalaPenilaian;
import perkuliahan.strategy.SkalaStandar;
import perkuliahan.command.AmbilMataKuliah;
import perkuliahan.command.BatalMataKuliah;
import perkuliahan.command.KrsMahasiswa;
import perkuliahan.command.RiwayatKrs;

/**
 * Titik masuk program: simulasi alur Sistem Informasi Perkuliahan
 * yang menerapkan Singleton, Adapter, dan Observer.
 */
public class Main {

    public static void main(String[] args) {

        // ===== 1. SINGLETON =====
        System.out.println("=== 1. SINGLETON: DatabaseAkademik ===");
        DatabaseAkademik db1 = DatabaseAkademik.getInstance();
        DatabaseAkademik db2 = DatabaseAkademik.getInstance();   // tidak membuat objek baru
        System.out.println("db1 == db2 ? " + (db1 == db2));

        db1.tambahMahasiswa(new Mahasiswa("2201001", "Andi"));
        db1.tambahMahasiswa(new Mahasiswa("2201002", "Siti"));
        db1.tambahMataKuliah(new MataKuliah("IF201", "Pemrograman Berorientasi Objek", 3));
        db1.tambahMataKuliah(new MataKuliah("IF202", "Basis Data", 3));
        System.out.println("Dibaca dari db2: " + db2.getMahasiswa("2201002").getNama());

        // ===== 2. ADAPTER =====
        System.out.println("\n=== 2. ADAPTER: Sistem Nilai Lama -> KHS ===");
        LayananNilai layananNilai = new NilaiLamaAdapter(new SistemNilaiLama());

        for (String nim : List.of("2201001", "2201002")) {
            Mahasiswa m = db1.getMahasiswa(nim);
            double totalMutu = 0;
            int totalSks = 0;
            System.out.println("KHS " + m.getNama() + " (" + nim + ")");

            for (String kode : List.of("IF201", "IF202")) {
                MataKuliah mk = db1.getMataKuliah(kode);
                String huruf = layananNilai.getNilaiHuruf(nim, kode);
                double bobot = layananNilai.getBobot(nim, kode);
                totalMutu += bobot * mk.getSks();
                totalSks += mk.getSks();
                System.out.printf("  %-32s %d SKS  %s (%.1f)%n", mk.getNama(), mk.getSks(), huruf, bobot);
            }
            System.out.printf("  IPS = %.2f%n", totalMutu / totalSks);
        }

        // ===== 3. OBSERVER =====
        System.out.println("\n=== 3. OBSERVER: Notifikasi Kelas ===");
        KelasKuliah kelasPBO = new KelasKuliah("IF201-A", "Senin 08:00");
        NotifikasiMahasiswa andi = new NotifikasiMahasiswa(db1.getMahasiswa("2201001"));
        NotifikasiMahasiswa siti = new NotifikasiMahasiswa(db1.getMahasiswa("2201002"));

        kelasPBO.attach(andi);
        kelasPBO.attach(siti);
        kelasPBO.attach(new NotifikasiDosenWali("Dr. Budi"));
        kelasPBO.attach(new LogAkademik());

        System.out.println("> Dosen mengubah jadwal:");
        kelasPBO.ubahJadwal("Rabu 13:00");

        System.out.println("> Siti mengundurkan diri (detach), lalu nilai diumumkan:");
        kelasPBO.detach(siti);
        kelasPBO.umumkanNilai();

        // ===== 4. STRATEGY =====
        System.out.println("\n=== 4. STRATEGY: Skala Penilaian ===");
        SistemNilaiLama sistemLama = new SistemNilaiLama();
        for (SkalaPenilaian skala : List.of(new SkalaStandar(), new SkalaKetat())) {
            System.out.println(skala.getNama() + ":");
            LayananNilai layanan = new NilaiLamaAdapter(sistemLama, skala);
            for (String nim : List.of("2201001", "2201002")) {
                Mahasiswa m = db1.getMahasiswa(nim);
                String h1 = layanan.getNilaiHuruf(nim, "IF201");
                double b1 = layanan.getBobot(nim, "IF201");
                String h2 = layanan.getNilaiHuruf(nim, "IF202");
                double b2 = layanan.getBobot(nim, "IF202");
                double ips = (b1 * 3 + b2 * 3) / 6.0;
                System.out.printf("  %-4s : IF201 %s (%.1f), IF202 %s (%.1f) -> IPS %.2f%n",
                        m.getNama(), h1, b1, h2, b2, ips);
            }
        }
        
        // ===== 5. COMMAND =====
        System.out.println("\n=== 5. COMMAND: KRS dengan Undo ===");
        db1.tambahMataKuliah(new MataKuliah("IF203", "Struktur Data", 3));
        db1.tambahMataKuliah(new MataKuliah("IF204", "Jaringan Komputer", 3));

        Mahasiswa andiMhs = db1.getMahasiswa("2201001");
        KrsMahasiswa krsAndi = new KrsMahasiswa(andiMhs, 9);
        RiwayatKrs riwayat = new RiwayatKrs();

        System.out.println("> Andi mengisi KRS (batas 9 SKS):");
        riwayat.jalankan(new AmbilMataKuliah(krsAndi, db1.getMataKuliah("IF201")));
        riwayat.jalankan(new AmbilMataKuliah(krsAndi, db1.getMataKuliah("IF202")));
        riwayat.jalankan(new AmbilMataKuliah(krsAndi, db1.getMataKuliah("IF203")));
        riwayat.jalankan(new AmbilMataKuliah(krsAndi, db1.getMataKuliah("IF204")));
        riwayat.jalankan(new AmbilMataKuliah(krsAndi, db1.getMataKuliah("IF201")));
        System.out.println("  " + krsAndi.ringkasan());

        System.out.println("> Andi menghapus IF202, lalu menekan undo dua kali:");
        riwayat.jalankan(new BatalMataKuliah(krsAndi, db1.getMataKuliah("IF202")));
        System.out.println("  " + krsAndi.ringkasan());
        riwayat.undo();
        System.out.println("  " + krsAndi.ringkasan());
        riwayat.undo();
        System.out.println("  " + krsAndi.ringkasan());
    }
}
