package perkuliahan.command;

import perkuliahan.model.MataKuliah;

public class BatalMataKuliah implements PerintahKrs {
    private final KrsMahasiswa krs;
    private final MataKuliah mk;
    private int posisiAsal = -1;
    private String pesan;

    public BatalMataKuliah(KrsMahasiswa krs, MataKuliah mk) {
        this.krs = krs;
        this.mk = mk;
    }

    @Override
    public boolean execute() {
        posisiAsal = krs.indexOf(mk);
        if (posisiAsal == -1) {
            pesan = "Hapus " + mk.getKode() + " ditolak: belum diambil";
            return false;
        }
        krs.hapus(mk);
        pesan = "Hapus " + mk.getKode() + " dari KRS";
        return true;
    }

    @Override
    public void undo() {
        if (posisiAsal >= 0) {
            krs.sisipkan(posisiAsal, mk);
            pesan = "Kembalikan " + mk.getKode() + " ke KRS";
        }
    }

    @Override
    public String getPesan() {
        return pesan;
    }
}