package lista05.delivery;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    String nomeCliente;
    Restaurante restaurante;
    double distanciaKm;
    List<ItemPedido> itens;

    public Pedido(String nomeCliente, Restaurante restaurante, double distanciaKm) {
        this.nomeCliente = nomeCliente;
        this.restaurante = restaurante;
        this.distanciaKm = distanciaKm;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public void adicionarItem(String nomePrato, double preco, int quantidade) {
        itens.add(new ItemPedido(nomePrato, preco, quantidade));
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (ItemPedido item : itens) {
            subtotal += item.preco * item.quantidade;
        }
        return subtotal;
    }

    public double calcularTotal() {
        double taxa = 2.0 + (1.5 * distanciaKm);
        return calcularSubtotal() + taxa;
    }

    public double calcularTotal(String tipoEntrega) {
        double taxa = 2.0 + (1.5 * distanciaKm);

        if (tipoEntrega.equalsIgnoreCase("expressa")) {
            taxa *= 2;
        } else if (tipoEntrega.equalsIgnoreCase("retirada")) {
            taxa = 0.0;
        }

        return calcularSubtotal() + taxa;
    }

    public double calcularTotal(String tipoEntrega, double cupomDesconto) {
        double total = calcularTotal(tipoEntrega);
        total -= cupomDesconto;
        if (total < 0) total = 0.0;
        return total;
    }

    public String resumoPedido() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ").append(nomeCliente).append("\n");
        sb.append("Restaurante: ").append(restaurante.info()).append("\n");
        sb.append("Itens:\n");
        for (ItemPedido item : itens) {
            sb.append(item.linha()).append("\n");
        }
        return sb.toString();
    }
}