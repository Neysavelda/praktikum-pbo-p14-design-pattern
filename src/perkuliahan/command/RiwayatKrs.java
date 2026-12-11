package perkuliahan.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class RiwayatKrs {
    private final Deque<PerintahKrs> riwayat = new ArrayDeque<>();

    public void jalankan(PerintahKrs perintah) {
        if (perintah.execute()) {
            riwayat.push(perintah);
            System.out.println("  [OK]     " + perintah.getPesan());
        } else {
            System.out.println("  [GAGAL]  " + perintah.getPesan());
        }
    }

    public void undo() {
        if (riwayat.isEmpty()) {
            System.out.println("  [UNDO]   Tidak ada perintah untuk dibatalkan");
            return;
        }
        PerintahKrs terakhir = riwayat.pop();
        terakhir.undo();
        System.out.println("  [UNDO]   " + terakhir.getPesan());
    }

    public int jumlahRiwayat() {
        return riwayat.size();
    }
}