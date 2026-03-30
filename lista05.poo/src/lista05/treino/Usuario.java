package lista05.treino;

public class Usuario {
    String nome;
    double pesoKg;
    double alturaM;
    int idadeAnos;
    String sexo;

    public Usuario(String nome, double pesoKg, double alturaM, int idadeAnos, String sexo) {
        this.nome = nome;
        this.pesoKg = pesoKg;
        this.alturaM = alturaM;
        this.idadeAnos = idadeAnos;
        this.sexo = sexo;
    }

    public String resumo() {
        return nome + " | " + idadeAnos + " anos | " + pesoKg + "kg";
    }

    public double calcularIMC() {
        return pesoKg / (alturaM * alturaM);
    }
}