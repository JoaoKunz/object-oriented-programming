package com.mycompany.sistemapedidos;

public class PagamentoCartaoCredito implements IPagamento {
    private String numeroCartao;

    @Override
    public boolean processarPagamento(double valor) {
        System.out.printf("[Cartão de Crédito] Processando pagamento de R$%.2f... ", valor);
        if (valor < 200.0) {
            System.out.println("Aprovado.");
            return true;
        } else {
            System.out.println("Recusado.");
            return false;
        }
    }
}