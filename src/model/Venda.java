package model;

import java.util.ArrayList;
import java.util.List;

public class Venda {
    
    private int id;
    private Cliente cliente;
    private List<ItemVenda> itens;
    private double valorTotal;

    public Venda(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
        this.valorTotal = 0;
    }

    public void adicionarItem(ItemVenda item) {
    itens.add(item);
    valorTotal += item.getSubtotal();
}

public double getTotal() {
    return valorTotal;
}

    // GETTERS (ESSENCIAL PRO DAO)
    public int getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<ItemVenda> getItens() {
        return itens;
    }

}