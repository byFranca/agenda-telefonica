package org.example;

import org.example.dao.ContatoDAO;
import org.example.models.Contato;
import org.example.models.Endereco;

import java.sql.SQLException;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        try {
            ContatoDAO dao = new ContatoDAO();
            List<Contato> lista = dao.listar();
            for (Contato c : lista) {
                System.out.println(c.getId() + " | " + c.getNome() + " | " + c.getTelefone()
                        + " | " + c.getEndereco().getLogradouro());
            }
        } catch (SQLException e) {
            System.out.println("Mensagem: " + e.getMessage());
        }

    }
}
