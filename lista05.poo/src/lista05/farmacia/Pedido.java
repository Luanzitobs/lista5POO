package lista05.farmacia;

public class Pedido {
    String nomePaciente;
    String dataEntrega;
    Formula formula;

    public Pedido(String nomePaciente, String dataEntrega, Formula formula) {
        this.nomePaciente = nomePaciente;
        this.dataEntrega = dataEntrega;
        this.formula = formula;
    }

    public String resumo() {
        StringBuilder sb = new StringBuilder();
        sb.append("Paciente: ").append(nomePaciente).append("\n");
        sb.append("Entrega: ").append(dataEntrega).append("\n");
        sb.append(formula.gerarReceituario());

        return sb.toString();
    }
}