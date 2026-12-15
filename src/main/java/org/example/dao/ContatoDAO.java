package org.example.dao;

import org.example.conexao.Conexao;
import org.example.models.Contato;
import org.example.models.Endereco;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContatoDAO {

    public void cadastrar(Contato contato) throws SQLException {

        try (Connection conexao = Conexao.getConnection()) {
            try {
                conexao.setAutoCommit(false);

                String sql = "INSERT INTO contatos (nome, telefone) VALUES (?, ?)";

                int idContato = 0;
                try (PreparedStatement psContato =
                             conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                    String nome = contato.getNome();
                    String telefone = contato.getTelefone();

                    psContato.setString(1, nome);
                    psContato.setString(2, telefone);

                    psContato.executeUpdate();

                    try (ResultSet rs = psContato.getGeneratedKeys()) {
                        if (rs.next()) {
                            idContato = rs.getInt(1);
                        }
                    }
                }

                inserirEndereco(conexao, idContato, contato.getEndereco());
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


    private void inserirEndereco(Connection conexao, int idContato, Endereco endereco) throws SQLException {
        String sql = "INSERT INTO enderecos (contato_id, logradouro, numero, bairro, cidade, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conexao.prepareStatement(sql)) {
            ps.setInt(1, idContato);
            ps.setString(2, endereco.getLogradouro());
            ps.setString(3, endereco.getNumero());
            ps.setString(4, endereco.getBairro());
            ps.setString(5, endereco.getCidade());
            ps.setString(6, endereco.getEstado());
            ps.executeUpdate();
        }
    }

    public List<Contato> listar() throws SQLException {
        String sql = "SELECT c.id, c.nome, c.telefone, e.id as endereco_id, e.logradouro, e.numero, e.bairro, e.cidade, e.estado " +
                "FROM contatos c " +
                "LEFT JOIN enderecos e " +
                "ON c.id = e.contato_id ";

        List<Contato> contatos = new ArrayList<>();

        try (Connection conexao = Conexao.getConnection()) {
            PreparedStatement ps = conexao.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Endereco endereco = new Endereco(
                        rs.getInt("endereco_id"),
                        rs.getString("logradouro"),
                        rs.getString("numero"),
                        rs.getString("bairro"),
                        rs.getString("cidade"),
                        rs.getString("estado")
                );

                Contato contato = new Contato(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("telefone"),
                        endereco
                );

                contatos.add(contato);
            }
        }

        return contatos;
    }
}



