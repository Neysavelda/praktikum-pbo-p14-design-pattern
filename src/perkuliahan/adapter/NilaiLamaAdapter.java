package perkuliahan.adapter;

import perkuliahan.strategy.SkalaPenilaian;
import perkuliahan.strategy.SkalaStandar;

/**
 * ADAPTER PATTERN - Adapter
 *
 * Problem : Sistem baru butuh nilai huruf (A-E) dan bobot (4.0-0.0),
 *           sedangkan sistem lama hanya memberi angka 0-100 dalam
 *           format teks. Kode sistem lama tidak boleh diubah.
 * Solution: Adapter mengimplementasikan interface LayananNilai (Target)
 *           dan menerjemahkan data dari SistemNilaiLama (Adaptee).
 */

public class NilaiLamaAdapter implements LayananNilai {

    private final SistemNilaiLama sistemLama;
    private final SkalaPenilaian skala;

    public NilaiLamaAdapter(SistemNilaiLama sistemLama) {
        this(sistemLama, new SkalaStandar());
    }

    public NilaiLamaAdapter(SistemNilaiLama sistemLama, SkalaPenilaian skala) {
        this.sistemLama = sistemLama;
        this.skala = skala;
    }

    private int ambilAngka(String nim, String kodeMk) {
        String raw = sistemLama.ambilDataMentah(nim, kodeMk);
        return raw == null ? 0 : Integer.parseInt(raw.split(";")[2]);
    }

    @Override
    public String getNilaiHuruf(String nim, String kodeMk) {
        return skala.keHuruf(ambilAngka(nim, kodeMk));
    }

    @Override
    public double getBobot(String nim, String kodeMk) {
        return skala.keBobot(getNilaiHuruf(nim, kodeMk));
    }
}
