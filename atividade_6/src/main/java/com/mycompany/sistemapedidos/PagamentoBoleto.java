package com.mycompany.sistemapedidos;

public class PagamentoBoleto implements IPagamento {
    // Removido o atributo codigoBarras que não estava no diagrama
    private StatusPagamento status;

    public PagamentoBoleto() {
        this.status = StatusPagamento.PENDENTE;
    }

    @Override
    public boolean processarPagamento(double valor) {
        System.out.printf("[Boleto] Gerando boleto de R$%.2f... ", valor);
        //CORREÇÃO: Sempre aprova, pois a geração do boleto é instantânea.
        this.status = StatusPagamento.APROVADO;
        System.out.println("Gerado com sucesso (Aprovado).");
        return true;
    }

    @Override
    public StatusPagamento getStatus() {
        return status;
    }
}