package perkuliahan.command;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import perkuliahan.model.Mahasiswa;
import perkuliahan.model.MataKuliah;

public class KrsMahasiswa {
    private final Mahasiswa mahasiswa;
    private final int batasSks;
    private final List<MataKuliah> daftar = new ArrayList<>();

    public KrsMahasiswa(Mahasiswa mahasiswa, int batasSks) {
        this.mahasiswa = mahasiswa;
        this.batasSks = batasSks;
    }

    public boolean sudahDiambil(MataKuliah mk) {
        return indexOf(mk) != -1;
    }

    public int indexOf(MataKuliah mk) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).getKode().equals(mk.getKode())) {
                return i;
            }
        }
        return -1;
    }

    public void tambah(MataKuliah mk) {
        daftar.add(mk);
    }

    public void hapus(MataKuliah mk) {
        daftar.removeIf(m -> m.getKode().equals(mk.getKode()));
    }

    public void sisipkan(int posisi, MataKuliah mk) {
        daftar.add(posisi, mk);
    }

    public int getTotalSks() {
        int total = 0;
        for (MataKuliah mk : daftar) {
            total += mk.getSks();
        }
        return total;
    }

    public int getBatasSks() {
        return batasSks;
    }

    public String ringkasan() {
        String kodeList = daftar.isEmpty()
                ? "-"
                : daftar.stream().map(MataKuliah::getKode).collect(Collectors.joining(", "));
        return "KRS " + mahasiswa.getNama() + ": " + kodeList
                + " (" + getTotalSks() + "/" + batasSks + " SKS)";
    }
}