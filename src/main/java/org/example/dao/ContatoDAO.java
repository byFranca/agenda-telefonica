package org.example.dao;

import org.example.conexao.Conexao;
import org.example.models.Contato;

import java.sql.*;

public class ContatoDAO {

    public void cadastrar(Contato contato) throws SQLException {

        try (Connection conexao = Conexao.getConnection()) {
            try {
                conexao.setAutoCommit(false);

                String sql = "INSERT INTO contatos (nome, telefone) VALUES (?, ?)";

                try (PreparedStatement psContato =
                             conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                    String nome = contato.getNome();
                    String telefone = contato.getTelefone();

                    psContato.setString(1, nome);
                    psContato.setString(2, telefone);

                    psContato.executeUpdate();

                    try (ResultSet rs = psContato.getGeneratedKeys()) {
                        if (rs.next()) {
                            int idContato = rs.getInt(1);
                        }
                    }
                }
                conexao.commit();
            } catch (SQLException e) {
                conexao.rollback();
                throw e;
            }
        }
    }

    public void apagar(int id) throws SQLException {

        try (Connection conexao = Conexao.getConnection()) {
            String sql = "DELETE FROM contatos WHERE id = ?";

            try (PreparedStatement psContato = conexao.prepareStatement(sql)) {
                psContato.setInt(1, id);
                psContato.executeUpdate();
            }

        }

    }





}
