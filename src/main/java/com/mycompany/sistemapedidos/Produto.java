package com.mycompany.sistemapedidos;

public class Produto {
    
    private String nome;
    private double preco;
    private int estoque;

    // Construtor que exige nome e preço na criação do objeto
    public Produto(String nome, double preco) {
        
        this.nome = nome;
        this.preco = preco;
        this.estoque = 0;
        
    }

    // --- Métodos Getters e Setters ---
    public String getNome() {
        
        return nome;
        
    }

    public void setNome(String nome) {
        
        this.nome = nome;
        
    }

    public double getPreco() {
        
        return preco;
        
    }

    public void setPreco(double preco) {
        
        this.preco = preco;
        
    }

    public int getEstoque() {
        
        return estoque;
        
    }

    public void setEstoque(int estoque) {
        
        this.estoque = estoque;
        
    }

    public void adicionarEstoque(int quantidade) {
        
        if (quantidade > 0) {
            
            this.estoque += quantidade;
            System.out.println(quantidade + " unidades adicionadas ao estoque de " + this.nome);
            
        } else {
            
            System.out.println("Erro: A quantidade para adicionar ao estoque deve ser positiva.");
            
        }
    }
    
}
