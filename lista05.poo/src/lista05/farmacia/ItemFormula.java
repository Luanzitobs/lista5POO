package lista05.farmacia;

public class ItemFormula {
    Ingrediente ingrediente;
    double quantidade;
    String observacao;

    public ItemFormula(Ingrediente ingrediente, double quantidade) {
        this.ingrediente = ingrediente;
        this.quantidade = quantidade;
        this.observacao = "";
    }

    public ItemFormula(Ingrediente ingrediente, double quantidade, String observacao) {
        this.ingrediente = ingrediente;
        this.quantidade = quantidade;
        this.observacao = observacao;
    }
}