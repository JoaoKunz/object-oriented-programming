package com.mycompany.sistemapedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numero;
    private String status;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private IPagamento metodoPagamento;

    public Pedido(int numero, String status, Cliente cliente) {
        this.numero = numero;
        this.status = status;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto, int quantidade) {
        this.itens.add(new ItemPedido(produto, quantidade));
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }
    public IPagamento getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(IPagamento metodoPagamento) { this.metodoPagamento = metodoPagamento; }
}