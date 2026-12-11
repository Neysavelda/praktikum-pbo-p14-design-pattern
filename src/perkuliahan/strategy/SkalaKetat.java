package perkuliahan.strategy;

public class SkalaKetat implements SkalaPenilaian {

    @Override
    public String getNama() {
        return "Skala Ketat";
    }

    @Override
    public String keHuruf(int angka) {
        if (angka >= 90) return "A";
        if (angka >= 80) return "B";
        if (angka >= 70) return "C";
        if (angka >= 60) return "D";
        return "E";
    }
}