package com.mycompany.sistemapedidos;

public class Cliente {
    
    private String nome;
    private String email;

    // Construtor que exige nome e e-mail na criação do objeto
    public Cliente(String nome, String email) {
        
        this.nome = nome;
        this.email = email;
        
    }

    // --- Métodos Getters e Setters ---
    public String getNome() {
        
        return nome;
        
    }

    public void setNome(String nome) {
        
        this.nome = nome;
        
    }

    public String getEmail() {
        
        return email;
        
    }

    public void setEmail(String email) {
        
        this.email = email;
        
    }
    
}
