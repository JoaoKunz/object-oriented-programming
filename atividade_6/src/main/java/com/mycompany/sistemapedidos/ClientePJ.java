package com.mycompany.sistemapedidos;

public class ClientePJ extends Cliente {
    
    private String cnpj;

    // Construtor que utiliza o construtor da classe mãe (super)
    public ClientePJ(String nome, String email, String cnpj) {
        super (nome, email); // Chama o construtor de Cliente
        this.cnpj = cnpj;
    }

    // --- Métodos Getter e Setter ---
    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }
    
}
