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


}
