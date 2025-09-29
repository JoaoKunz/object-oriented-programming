// SistemaPedidos.java
package com.mycompany.sistemapedidos;

public class SistemaPedidos {

    public static void main(String[] args) {
        // --- 1. Criando Produtos ---
        System.out.println("- Criando Produtos -");
        Produto teclado = new Produto("Teclado Fortrek", 100.00);
        Produto mousepad = new Produto("Mouse Pad Preto", 25.00);
        Produto mouse = new Produto("Mouse Dell Preto", 80.00);
        System.out.println("Produtos criados\n");

        // --- 2. Criando Clientes ---
        System.out.println("- Criando Clientes -");
        ClientePF clientePF1 = new ClientePF("Roberto", "roberto@gmail.com", "111.222.333-44");
        ClientePJ clientePJ1 = new ClientePJ("Tech Solutions Ltda", "contato@techsolutions.com", "12.345.678/0001-99");
        System.out.println("Clientes criados\n");

        // Teste do cartão de crédito
        System.out.println("\n* Teste do cartão de crédito *");
        
        // Criando um pedido cujo valor total seja 150 reais
        Pedido pedidoCartao1 = new Pedido(101, "em andamento", clientePF1);
        pedidoCartao1.adicionarItem(teclado, 1); // 100.00
        pedidoCartao1.adicionarItem(mousepad, 2); // 50.00
        double totalPedido1 = pedidoCartao1.calcularTotal();

        // Associando o pagamento e invocando o método
        PagamentoCartaoCredito pagamentoCartao = new PagamentoCartaoCredito();
        pedidoCartao1.setMetodoPagamento(pagamentoCartao);
        boolean status1 = pedidoCartao1.getMetodoPagamento().processarPagamento(totalPedido1);
        System.out.printf("Resultado do Pedido 1 (Cartão - R$%.2f): Pagamento %s\n", totalPedido1, status1 ? "APROVADO" : "RECUSADO");


        // Criando um segundo pedido cujo valor total seja 500 reais
        Pedido pedidoCartao2 = new Pedido(102, "em andamento", clientePJ1);
        pedidoCartao2.adicionarItem(teclado, 5); // 500.00
        double totalPedido2 = pedidoCartao2.calcularTotal();

        // Associando e invocando o método
        pedidoCartao2.setMetodoPagamento(pagamentoCartao);
        boolean status2 = pedidoCartao2.getMetodoPagamento().processarPagamento(totalPedido2);
        System.out.printf("Resultado do Pedido 2 (Cartão - R$%.2f): Pagamento %s\n", totalPedido2, status2 ? "APROVADO" : "RECUSADO");


        // Teste do boleto
        System.out.println("\n* Teste do boleto *");

        // Criando um terceiro pedido cujo valor total seja 800 reais
        Pedido pedidoBoleto1 = new Pedido(201, "em andamento", clientePF1);
        pedidoBoleto1.adicionarItem(mouse, 10); // 800.00
        double totalPedido3 = pedidoBoleto1.calcularTotal();
        
        // Associando e invocando o método
        PagamentoBoleto pagamentoBoleto = new PagamentoBoleto();
        pedidoBoleto1.setMetodoPagamento(pagamentoBoleto);
        boolean status3 = pedidoBoleto1.getMetodoPagamento().processarPagamento(totalPedido3);
        System.out.printf("Resultado do Pedido 3 (Boleto - R$%.2f): Pagamento %s\n", totalPedido3, status3 ? "APROVADO" : "RECUSADO");
        
        // Criando um quarto pedido cujo valor total seja 1500 reais
        Pedido pedidoBoleto2 = new Pedido(202, "em andamento", clientePJ1);
        pedidoBoleto2.adicionarItem(teclado, 15); // 1500.00
        double totalPedido4 = pedidoBoleto2.calcularTotal();

        // Associando e invocando o método
        pedidoBoleto2.setMetodoPagamento(pagamentoBoleto);
        boolean status4 = pedidoBoleto2.getMetodoPagamento().processarPagamento(totalPedido4);
        System.out.printf("Resultado do Pedido 4 (Boleto - R$%.2f): Pagamento %s\n", totalPedido4, status4 ? "APROVADO" : "RECUSADO");
    }
}