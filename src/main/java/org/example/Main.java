package org.example;

import org.example.dao.ContatoDAO;
import org.example.models.Contato;
import org.example.models.Endereco;

import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        ContatoDAO dao = new ContatoDAO();
        Endereco end = new Endereco("Rua das Flores", "123", "Centro", "Marília", "SP");
        Contato c = new Contato("Maria", "11999990000", end);

        try {
            dao.cadastrar(c);
            System.out.println("cadastrou!");
        } catch (SQLException e) {
            System.out.println("Código: " + e.getErrorCode());
            System.out.println("Mensagem: " + e.getMessage());
        }

    }
}
