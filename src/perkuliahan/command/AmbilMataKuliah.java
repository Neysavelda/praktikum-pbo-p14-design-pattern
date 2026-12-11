package perkuliahan.command;

import perkuliahan.model.MataKuliah;

public class AmbilMataKuliah implements PerintahKrs {
    private final KrsMahasiswa krs;
    private final MataKuliah mk;
    private String pesan;

    public AmbilMataKuliah(KrsMahasiswa krs, MataKuliah mk) {
        this.krs = krs;
        this.mk = mk;
    }

    @Override
    public boolean execute() {
        if (krs.sudahDiambil(mk)) {
            pesan = "Ambil " + mk.getKode() + " ditolak: sudah diambil";
            return false;
        }
        if (krs.getTotalSks() + mk.getSks() > krs.getBatasSks()) {
            pesan = "Ambil " + mk.getKode() + " ditolak: melebihi batas "
                    + krs.getBatasSks() + " SKS";
            return false;
        }
        krs.tambah(mk);
        pesan = "Ambil " + mk.getKode() + " (" + mk.getNama() + ", " + mk.getSks() + " SKS)";
        return true;
    }

    @Override
    public void undo() {
        krs.hapus(mk);
        pesan = "Batal ambil " + mk.getKode();
    }

    @Override
    public String getPesan() {
        return pesan;
    }
}