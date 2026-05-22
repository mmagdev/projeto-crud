package br.com.cotiinformatica.controllers;

import br.com.cotiinformatica.entities.Produto;
import br.com.cotiinformatica.repositories.ProdutoRepository;

import java.util.Scanner;

public class ProdutoController {

    /*
    Método para que o usuário possa cadastrar um produto
    preenchendo os dados através do console (terminal)
     */

    public void cadastrarProduto() {

        var scanner = new Scanner(System.in);
        var produto = new Produto();

        System.out.print("Informe o nome do produto.......: ");
        produto.setNome(scanner.nextLine()); //set = preencher o nome

        System.out.print("Informe o preço do produto......:");
        produto.setPreco(Double.parseDouble(scanner.nextLine()));

        System.out.print("Informe a quantidade............:");
        produto.setQuantidade(Integer.parseInt(scanner.nextLine()));

        //Chamando o repositório para salvar os dados
        var produtoRepository = new ProdutoRepository();
        produtoRepository.inserir(produto);





    }

    /*
    Método para que o usuário possa atualizar um produto
    preenchendo os dados através do console (terminal)
     */

    public void atualizarProduto() {

        var scanner = new Scanner(System.in);
        var produto = new Produto();

        System.out.print("Informe o ID do produto.........: ");
        produto.setId(Integer.parseInt(scanner.nextLine())); //set = preencher o id

        System.out.print("Informe o nome do produto.......: ");
        produto.setNome(scanner.nextLine()); //set = preencher o nome

        System.out.print("Informe o preço do produto......:");
        produto.setPreco(Double.parseDouble(scanner.nextLine()));

        System.out.print("Informe a quantidade............:");
        produto.setQuantidade(Integer.parseInt(scanner.nextLine()));

        //Chamando o repositório para salvar os dados
        var produtoRepository = new ProdutoRepository();
        produtoRepository.atualizar(produto);
        produtoRepository.consultar();


    }

    public void excluirProduto() {

        var scanner = new Scanner(System.in);
        var produto = new Produto();

        System.out.print("Informe o ID do produto.........: ");
        var id = Integer.parseInt(scanner.nextLine());


        var produtoRepository = new ProdutoRepository();
        produtoRepository.excluir(id);
        produtoRepository.consultar();


    }


}
