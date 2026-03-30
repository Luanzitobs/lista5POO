package lista05.treino;

import java.util.ArrayList;
import java.util.List;

public class Treino {
    Usuario usuario;
    List<Serie> series;

    public Treino(Usuario usuario) {
        this.usuario = usuario;
        this.series = new ArrayList<>();
    }

    public void adicionarSerie(Serie s) {
        series.add(s);
    }

    public void adicionarSerie(String exercicio, int repeticoes, double cargaKg) {
        series.add(new Serie(exercicio, repeticoes, cargaKg));
    }

    public double calcularVolume() {
        double total = 0.0;
        for (Serie s : series) {
            total += s.getVolume();
        }
        return total;
    }

    public double calcularVolume(String nomeExercicio) {
        double total = 0.0;
        for (Serie s : series) {
            if (s.nomeExercicio.equalsIgnoreCase(nomeExercicio)) {
                total += s.getVolume();
            }
        }
        return total;
    }

    public int fcMaxima() {
        if (usuario.sexo.equalsIgnoreCase("M")) {
            return 220 - usuario.idadeAnos;
        } else {
            return 226 - usuario.idadeAnos;
        }
    }

    public String avaliar() {
        double volume = calcularVolume();
        double imc = usuario.calcularIMC();

        if (imc >= 18.5 && imc <= 29.9) {
            if (volume >= 1000) {
                return "Treino adequado";
            } else {
                return "Aumentar carga";
            }
        } else {
            return "Consulte um profissional";
        }
    }

    public String relatorio() {
        StringBuilder sb = new StringBuilder();

        sb.append(usuario.resumo()).append("\n");

        for (Serie s : series) {
            sb.append(s.linha()).append("\n");
        }

        sb.append("Volume total: ").append(calcularVolume());

        return sb.toString();
    }
}