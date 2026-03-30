package lista05.farmacia;

import java.util.ArrayList;
import java.util.List;

public class Formula {
    private String nome;
    private List<ItemFormula> itens;

    public Formula(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public void adicionarIngrediente(Ingrediente ing, double quantidade) {
        itens.add(new ItemFormula(ing, quantidade));
    }

    public void adicionarIngrediente(Ingrediente ing, double quantidade, String observacao) {
        itens.add(new ItemFormula(ing, quantidade, observacao));
    }

    public double calcularCusto() {
        double total = 0.0;
        for (ItemFormula item : itens) {
            total += item.ingrediente.custoUnitario * item.quantidade;
        }
        return total;
    }

    // margem como decimal (0.30 = 30%)
    public double calcularCusto(double margemLucro) {
        double custoBase = calcularCusto();
        return custoBase * (1 + margemLucro);
    }

    public double calcularCusto(double margemLucro, double desconto) {
        double custo = calcularCusto(margemLucro);
        return custo - desconto;
    }

    public String gerarReceituario() {
        StringBuilder sb = new StringBuilder();
        sb.append("Fórmula: ").append(nome).append("\n");

        for (ItemFormula item : itens) {
            sb.append(item.ingrediente.nome)
                    .append(" - ")
                    .append(item.quantidade)
                    .append(" ")
                    .append(item.ingrediente.unidade);

            if (item.observacao != null && !item.observacao.isEmpty()) {
                sb.append(" (").append(item.observacao).append(")");
            }

            sb.append("\n");
        }

        return sb.toString();
    }
}