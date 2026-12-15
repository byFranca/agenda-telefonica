package org.example;

import org.example.conexao.Conexao;
import java.sql.Connection;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        try (Connection conexao = Conexao.getConnection()) {
            System.out.println("conectou certinho");
        } catch (SQLException e) {
            System.out.println("erro ao conectar com o banco!! ");
            System.out.println("Codigo: " + e.getErrorCode());
            System.out.println("Mensagem: " + e.getMessage());
        }
    }
}
