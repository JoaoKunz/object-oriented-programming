package com.mycompany.sistemapedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private int numero;
    private StatusPedido status;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private IPagamento metodoPagamento;

    public Pedido(int numero, Cliente cliente) {
        this.numero = numero;
        this.status = StatusPedido.PENDENTE;
        this.cliente = cliente;
        this.itens = new ArrayList<>();
}

    public void adicionarItem(Produto produto, int quantidade) {
    //verifica se um item com o mesmo produto já existe na lista
    for (ItemPedido item : itens) {
        if (item.getProduto().getNome().equals(produto.getNome())) {
            //se encontrar so soma a nova quantidade e sai do método
            item.setQuantidade(item.getQuantidade() + quantidade);
            return;
        }
    }
    //se o loop terminou sem encontrar o produto, cria um novo item
    this.itens.add(new ItemPedido(produto, quantidade));
}

    public double calcularTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }
    
    public boolean confirmarPedido() {
    //Verifica se o status do pedido atual é PENDENTE.
    if (this.status != StatusPedido.PENDENTE) {
        System.err.println("Erro: O pedido não está com o status PENDENTE.");
        return false;
    }

    //Verifica se o método de pagamento foi definido.
    if (this.metodoPagamento == null) {
        System.err.println("Erro: Nenhum método de pagamento foi definido.");
        return false;
    }

    //Chama o método processarPagamento.
    boolean pagamentoAprovado = this.metodoPagamento.processarPagamento(this.calcularTotal());

    //com base no retorno, atualiza o status do pedido.
    if (pagamentoAprovado) {
        this.status = StatusPedido.PROCESSANDO;
    } else {
        //se o pagamento for recusado, o pedido continua PENDENTE
        this.status = StatusPedido.PENDENTE;
    }

    //retorna o mesmo boolean que recebeu do método de pagamento.
    return pagamentoAprovado;
}

    public int getNumero() { return numero; }
    public Cliente getCliente() { return cliente; }
    public IPagamento getMetodoPagamento() { return metodoPagamento; }
    public void setMetodoPagamento(IPagamento metodoPagamento) { this.metodoPagamento = metodoPagamento; }
}