package com.mycompany.sistemapedidos;

public class PagamentoCartaoCredito implements IPagamento {
    // Removido o atributo numeroCartao que não estava no diagrama
    private StatusPagamento status;

    public PagamentoCartaoCredito() {
        this.status = StatusPagamento.PENDENTE;
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.printf("[Cartão de Crédito] Processando pagamento de R$%.2f... ", valor);
        // REGRA CORRIGIDA: aprova se for MENOR que 5000
        if (valor < 5000.0) {
            this.status = StatusPagamento.APROVADO;
            System.out.println("Aprovado.");
            return true;
        } else {
            this.status = StatusPagamento.RECUSADO;
            System.out.println("Recusado.");
            return false;
        }
    }

    @Override
    public StatusPagamento getStatus() {
        return status;
    }
}