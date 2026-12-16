package org.example.view;

import org.example.dao.ContatoDAO;
import org.example.models.Contato;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TelaAgenda {

    private ContatoDAO dao = new ContatoDAO();
    private List<Contato> contatos = new ArrayList<>();

    private String[] estados = {"AC", "AL", "AP", "AM", "BA", "CE", "DF", "ES", "GO", "MA", "MT", "MS", "MG",
            "PA", "PB", "PR", "PE", "PI", "RJ", "RN", "RS", "RO", "RR", "SC", "SP", "SE", "TO"};

    Color branco = new Color(236, 240, 241);
    Color azul = new Color(52, 152, 219);
    Color verde = new Color(46, 204, 113);
    Color vermelho = new Color(231, 76, 60);

    JFrame frame = new JFrame();
    DefaultTableModel modelo;
    JTable tabela;

    public TelaAgenda(){
        iniciarinterface();
    }

    public void iniciarinterface(){
        frame.setTitle("Agenda Telefonica");
        frame.setSize(400, 600);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(5, 5));

        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelSuperior.setBackground(branco);
        JLabel titulo = new JLabel("AGENDA TELEFÔNICA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelSuperior.add(titulo, BorderLayout.CENTER);
        frame.add(painelSuperior, BorderLayout.NORTH);

        String[] colunas = {"Nome", "Numero", "Endereço"};
        modelo = new DefaultTableModel(colunas , 0);
        tabela = new JTable(modelo);
        tabela.setRowHeight(30);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane painelTabela = new JScrollPane(tabela);
        frame.add(painelTabela, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
