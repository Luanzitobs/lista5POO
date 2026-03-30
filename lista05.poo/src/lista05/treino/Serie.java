package lista05.treino;

public class Serie {
    String nomeExercicio;
    int repeticoes;
    double cargaKg;

    public Serie(String nomeExercicio, int repeticoes, double cargaKg) {
        this.nomeExercicio = nomeExercicio;
        this.repeticoes = repeticoes;
        this.cargaKg = cargaKg;
    }

    public double getVolume() {
        return repeticoes * cargaKg;
    }

    public String linha() {
        return nomeExercicio + ": " + repeticoes + "x " + cargaKg + "kg";
    }
}