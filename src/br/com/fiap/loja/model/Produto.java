package br.com.fiap.loja.model;

public class Produto {
    public double preco;
    public int quantidade;
    public String nome;
    public boolean garantia;

    public Categoria categoria;

    public double calcularDesconto(){
        //calcular o valor do produto com o desconto de 10%
        double desconto = preco * 0.1 ;
        double valorFinal = preco - desconto;
        return valorFinal;
    }

    public void alterarPreco(double novoPreco){
        preco = novoPreco;
    }

    public double calcDescontoPorProduto(int qtd){
        double descontoPorProduto;
        if (qtd >= 5 && qtd < 10 ){
            descontoPorProduto = preco * 0.85;
        } else if (qtd >= 10){
            descontoPorProduto = preco * 0.8;
        } else {
            descontoPorProduto = preco * 0.9;
        }
        return descontoPorProduto;
    }
}
