package com.mycompany.sistemapedidos;

public class ItemPedido {
 
    private Produto produto;
    private int quantidade;
    
    //Construtor 
    public ItemPedido(Produto produto, int quantidade) {
        
        this.produto = produto;
        this.quantidade = quantidade;
        
    }
    
    //Métodos Get e Set
    public Produto getProduto() {
        
        return produto;
        
    }
    
    public int getQuantidade() {
        
        return quantidade;
        
    }
    
    public void setProduto(Produto produto) {
        
        this.produto = produto;
        
    }
    
    public void setQuantidade(int quantidade) {
        
        this.quantidade = quantidade;
        
    }
    
    //Método Subtotal
    
    public double getSubtotal() {
        
        return produto.getPreco() * quantidade; 
        
    }
    
}
