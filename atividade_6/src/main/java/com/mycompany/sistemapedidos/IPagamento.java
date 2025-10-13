package com.mycompany.sistemapedidos;

public interface IPagamento {
    boolean processarPagamento(double valor);
    StatusPagamento getStatus(); 
}