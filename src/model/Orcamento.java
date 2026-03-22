package model;

import java.util.ArrayList;
import java.util.List;

public class Orcamento {

    private int id;
    private Cliente cliente;
    private List<ItemOrcamento> itens;
    private double valorTotal;

    public Orcamento(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.valorTotal = 0;
    }

    public void adicionarItem(ItemOrcamento item) {
        itens.add(item);
        valorTotal += item.getSubtotal();
    }

    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemOrcamento> getItens() {
        return itens;
    }

    public double getTotal() {
        return valorTotal;
    }
}