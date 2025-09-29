package com.mycompany.sistemapedidos;

public class PagamentoBoleto implements IPagamento {
    private String codigoBarras;

    @Override
    public boolean processarPagamento(double valor) {
        System.out.printf("[Boleto] Processando pagamento de R$%.2f... ", valor);
        if (valor < 1000.0) {
            System.out.println("Aprovado.");
            return true;
        } else {
            System.out.println("Recusado.");
            return false;
        }
    }
}
