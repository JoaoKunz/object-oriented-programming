package com.mycompany.sistemapedidos;

public class SistemaPedidos {

    public static void main(String[] args) {
        // --- Criando Produtos ---
        System.out.println("- Criando Produtos -");
        Produto teclado = new Produto("Teclado Fortrek", 100.00);
        Produto mousepad = new Produto("Mouse Pad Preto", 25.00);
        Produto mouse = new Produto("Mouse Dell Preto", 80.00);
        System.out.println("Produtos criados\n");

        // --- Criando Clientes ---
        System.out.println("- Criando Clientes -");
        ClientePF clientePF1 = new ClientePF("Roberto", "roberto@gmail.com", "111.222.333-44");
        ClientePJ clientePJ1 = new ClientePJ("Tech Solutions Ltda", "contato@techsolutions.com", "12.345.678/0001-99");
        System.out.println("Clientes criados\n");


        //Teste cartã
        System.out.println("\n* Teste 1: Cartão de Crédito (Valor < 5000) - Deve APROVAR *");
        //corrigindo a chamada do construtor de Pedido
        Pedido pedidoCartao1 = new Pedido(101, clientePF1);
        pedidoCartao1.adicionarItem(teclado, 1); // R$ 100.00
        pedidoCartao1.adicionarItem(mousepad, 2); // R$ 50.00
        double totalPedido1 = pedidoCartao1.calcularTotal();

        //configura e confirma o pedido
        PagamentoCartaoCredito pagCartao = new PagamentoCartaoCredito();
        pedidoCartao1.setMetodoPagamento(pagCartao);
        boolean status1 = pedidoCartao1.confirmarPedido();
        System.out.printf("Resultado do Pedido 1 (Cartão - R$%.2f): Pagamento %s\n", totalPedido1, status1 ? "APROVADO" : "RECUSADO");


        //Teste do cartão credito (recusado)
        System.out.println("\n* Teste 2: Cartão de Crédito (Valor > 5000) - Deve RECUSAR *");
        Pedido pedidoCartao2 = new Pedido(102, clientePJ1);
        pedidoCartao2.adicionarItem(teclado, 51); // R$ 5100.00
        double totalPedido2 = pedidoCartao2.calcularTotal();

        //Cnfigura e confirma o pedido
        pedidoCartao2.setMetodoPagamento(pagCartao); // Reutilizando o mesmo objeto de pagamento
        boolean status2 = pedidoCartao2.confirmarPedido();
        System.out.printf("Resultado do Pedido 2 (Cartão - R$%.2f): Pagamento %s\n", totalPedido2, status2 ? "APROVADO" : "RECUSADO");


        //Teste do boleto (SEMPRE APROVA) ---
        System.out.println("\n* Teste 3: Boleto - Deve SEMPRE APROVAR *");
        Pedido pedidoBoleto1 = new Pedido(201, clientePF1);
        pedidoBoleto1.adicionarItem(mouse, 100); // R$ 8000.00
        double totalPedido3 = pedidoBoleto1.calcularTotal();
        
        //configura e confirma o pedido
        PagamentoBoleto pagBoleto = new PagamentoBoleto();
        pedidoBoleto1.setMetodoPagamento(pagBoleto);
        boolean status3 = pedidoBoleto1.confirmarPedido();
        System.out.printf("Resultado do Pedido 3 (Boleto - R$%.2f): Geração %s\n", totalPedido3, status3 ? "APROVADA" : "RECUSADA");
    }
    
}