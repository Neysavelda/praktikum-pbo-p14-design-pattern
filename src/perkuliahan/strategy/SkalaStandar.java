package perkuliahan.strategy;

public class SkalaStandar implements SkalaPenilaian {

    @Override
    public String getNama() {
        return "Skala Standar";
    }

    @Override
    public String keHuruf(int angka) {
        if (angka >= 85) return "A";
        if (angka >= 75) return "B";
        if (angka >= 60) return "C";
        if (angka >= 50) return "D";
        return "E";
    }
}