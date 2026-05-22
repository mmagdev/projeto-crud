package br.com.cotiinformatica.repositories;

import br.com.cotiinformatica.entities.Produto;
import br.com.cotiinformatica.factories.ConnectionFactory;

public class ProdutoRepository {

    private ConnectionFactory connectionFactory;

    //Método construtor
    public ProdutoRepository() {

        //Inicializando o atributo da classe ConnectionFactory
        connectionFactory = new ConnectionFactory();
    }

    /*
    Método para inserir um produto no banco de dados (gravar)
     */

    public void inserir(Produto produto) {

        try {


            var connection = connectionFactory.getConnection();

            //Escrevendo o script SQL para inserir um produto no banco de dados
            var statement = connection.prepareStatement("insert into produtos(nome, preco, quantidade)" +
                    "values(?,?,?)");
            statement.setString(1, produto.getNome());
            statement.setDouble(2, produto.getPreco());
            statement.setInt(3, produto.getQuantidade());
            statement.execute();

            //Fechando a conexão com o banco
            connection.close();

            //Mensagem de sucesso
            System.out.println("\nProduto inserido com sucesso!");


        }
        catch (Exception e) {
            System.out.println("\nErro: " + e.getMessage());
        }


    }

    public void atualizar(Produto produto) {

        try {
            var connection = connectionFactory.getConnection();

            var statement = connection.prepareStatement("update produtos set nome=?, preco=?, quantidade=? where id=?");

            statement.setString(1, produto.getNome());
            statement.setDouble(2, produto.getPreco());
            statement.setInt(3, produto.getQuantidade());
            statement.setInt(4, produto.getId());


            if(statement.executeUpdate() > 0) {
                System.out.println("\nProduto alterado com sucesso!");
            }
            else {
                System.out.println("\nNenhum produto atualizado. Verifique os dados e tente novamente. ");
            }

            connection.close();



        }
        catch (Exception e){
            System.out.println("\nErro: " + e.getMessage());
        }
    }
    /*
    Método para excluir um item do bd através do ID
     */

    public void excluir(Integer id) {

        try {

            var connection = connectionFactory.getConnection();

            var statement = connection.prepareStatement("delete from produtos where id=?");
            statement.setInt(1, id);

            if (statement.executeUpdate() > 0) {
                System.out.println("\nProduto excluído com sucesso!");

            } else {
                System.out.println("\nNenhum produto excluído. Verifique os dados informados");

            }

            connection.close();


        } catch (Exception e) {
            System.out.println("\nErro: " + e.getMessage());

        }
    }

        public void consultar() {

            try {
                var connection = connectionFactory.getConnection();


                var statement = connection.prepareStatement("select id, nome, preco, quantidade from produtos");
                var result = statement.executeQuery();

                System.out.println("\nConsulta de Produtos:\n");

                while(result.next()) {
                    System.out.println("Id do produto.........: " + result.getInt("id"));
                    System.out.println("Nome..................: " + result.getString("nome"));
                    System.out.println("Preço.................: " + result.getDouble("preco"));
                    System.out.println("Quantidade............: " + result.getInt("quantidade"));
                    System.out.println(".....");

                }

                connection.close();

            }
            catch (Exception e) {
                System.out.println("\nErro: " + e.getMessage());

            }


        }

    }

