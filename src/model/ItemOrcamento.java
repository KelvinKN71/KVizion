package model;

public class ItemOrcamento {
    private java.util.List<ItemOrcamento> itensOrcamento = new java.util.ArrayList<>();

    private Produto produto;
    private int quantidade;
    private double subtotal;

    public ItemOrcamento(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.subtotal = produto.getPreco() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getSubtotal() {
        return subtotal;
    }
}