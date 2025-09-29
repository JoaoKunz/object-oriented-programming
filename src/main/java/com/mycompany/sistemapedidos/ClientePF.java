package com.mycompany.sistemapedidos;

public class ClientePF extends Cliente {
    
    private String cpf;

    // Construtor que utiliza o construtor da classe mãe (super)
    public ClientePF(String nome, String email, String cpf) {
        super (nome, email); // Chama o construtor de Cliente
        this.cpf = cpf;
    }

    // --- Métodos Getter e Setter ---
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
        
    }
    
}
