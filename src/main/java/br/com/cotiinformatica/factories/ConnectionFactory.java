package br.com.cotiinformatica.factories;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

    /*
    Método para retornar uma conexão
    com o banco de dados
     */

    public Connection getConnection() {

        try {

            //Definindo as variáveis para conexão com o banco de dados
            var host = "jdbc:mysql://localhost:3307/bd_produtos" //Endereço do bd e nome do servidor
                    + "?useSSL=false"                         // Não usar SSL (criptografia de rede)
                    + "&serverTimezone=America/Sao_Paulo"     // Fuso horário de SP
                    + "&allowPublicKeyRetrieval=true";        // Autenticação padrão (usuário e senha)
            var user = "coti";
            var pass = "coti";

            //Abrindo conexão com o banco de dados
            var connection = DriverManager.getConnection(host, user, pass);

            //Retornando a conexão com o banco
            return connection;


        }
        catch (Exception e) {
            System.out.println("\nFalha ao estabelecer a conexão com o MySQL.");
            return null;

        }

    }

}


