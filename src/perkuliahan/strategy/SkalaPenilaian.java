package perkuliahan.strategy;

public interface SkalaPenilaian {
    String getNama();
    String keHuruf(int angka);

    default double keBobot(String huruf) {
        switch (huruf) {
            case "A": return 4.0;
            case "B": return 3.0;
            case "C": return 2.0;
            case "D": return 1.0;
            default:  return 0.0;
        }
    }
}