package br.com.fiap.loja.view;

import br.com.fiap.loja.model.Produto;
import br.com.fiap.loja.model.Categoria;

import java.util.Scanner;

public class    Terminal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        //ler os dados do produto
        System.out.println("Digite o nome do produto: ");
        String nome = entrada.next() + entrada.nextLine();

        System.out.println("Digite o preço do produto: ");
        double preco = entrada.nextDouble();

        System.out.println("Digite a Quantidade do produto: ");
        int quantidade = entrada.nextInt();

        System.out.println("Digite a Garantia: ");
        boolean garantia = entrada.nextBoolean();

        //receber os valores da categoria (nome e descrição)
        System.out.println("Digite o nome da categoria: ");
        String nomeCategoria = entrada.next() + entrada.nextLine();

        System.out.println("digite o a descrição da categoria: ");
        String descricaoCategoria = entrada.next() + entrada.nextLine();


        //criar o objeto produto
        Produto produto = new Produto();


        //atribuir os valores ao objeto
        produto.nome = nome;
        produto.preco = preco;
        produto.quantidade = quantidade;
        produto.garantia = garantia;


        //criar a categoria
        Categoria categoria = new Categoria();

        //adicionar os valores nos atributos da categoria
        categoria.nome = nomeCategoria;
        categoria.descricao = descricaoCategoria;

        //colocar a categoria no produto
        produto.categoria = categoria;

        //exibir os valores dos atributos
        System.out.println("Informações do produto");
        System.out.println("⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇⬇");
        System.out.println("R$:" + produto.preco + " | Quantidade: " + produto.quantidade);
        System.out.println("Nome: " + produto.nome + " | categoria: " + produto.categoria.nome);
        System.out.println("descrição: " + produto.categoria.descricao);

        if (produto.garantia = true) {
            System.out.println("o produto possui validade");
        } else {
            System.out.println("produto não possui validade");
        }
        System.out.println("|||||||||||||||||||||||||||||");

       // double desconto = produto.calcularDesconto();
        // System.out.println("preço final com desconto: " + desconto );

        System.out.println("quantas unidades deseja comprar: ");
        int qtd = entrada.nextInt();

        double descontoPorQtd = produto.calcDescontoPorProduto(qtd);
        System.out.println("preço final com desconto da quantidade de produtos: " + descontoPorQtd);

        System.out.println("||||||||||||||||||||||||||||||||||||||||||");

        System.out.println("deseja alterar o valor do produto?: ");
        boolean simNao = entrada.nextBoolean();

        if (simNao = true) {
            System.out.println("digite o novo valor do produto");
            double precoNovo = entrada.nextDouble();
            produto.alterarPreco(precoNovo);
            System.out.println("novo preço: " + produto.preco);
        } else {
            System.out.println("procedimento finalizado");
        }

    }
}
