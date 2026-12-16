package org.example.view;

import org.example.dao.ContatoDAO;
import org.example.models.Contato;
import org.example.models.Endereco;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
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

    public TelaAgenda() {
        iniciarinterface();
        renderizarTabela();
    }

    public void iniciarinterface() {
        frame.setTitle("Agenda Telefonica");
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLayout(new BorderLayout(5, 5));

        JPanel painelSuperior = new JPanel(new BorderLayout());
        painelSuperior.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        painelSuperior.setBackground(branco);
        JLabel titulo = new JLabel("AGENDA TELEFÔNICA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));

        painelSuperior.add(titulo, BorderLayout.CENTER);
        frame.add(painelSuperior, BorderLayout.NORTH);

        String[] colunas = {"Nome", "Telefone", "Endereço"};
        modelo = new DefaultTableModel(colunas, 0);
        tabela = new JTable(modelo);
        tabela.setRowHeight(30);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane painelTabela = new JScrollPane(tabela);
        frame.add(painelTabela, BorderLayout.CENTER);

        JPanel painelInferior = new JPanel();
        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnExcluir = new JButton("Excluir");
        JButton btnSair = new JButton("Sair");

        btnCadastrar.setBackground(verde);
        btnEditar.setBackground(azul);
        btnExcluir.setBackground(vermelho);

        painelInferior.add(btnCadastrar);
        painelInferior.add(btnEditar);
        painelInferior.add(btnExcluir);
        painelInferior.add(btnSair);

        btnCadastrar.addActionListener(e -> abrirFormulario(null));
        btnEditar.addActionListener(e -> editarContato());
        btnExcluir.addActionListener(e -> apagarContato());
        btnSair.addActionListener(e -> {
            int opc = JOptionPane.showConfirmDialog(null, "Deseja sair do sistema?", "Sair", JOptionPane.YES_NO_OPTION);
            if (opc == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        frame.add(painelInferior, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    public void renderizarTabela() {
        try {
            contatos = dao.listar();
            modelo.setRowCount(0);

            for (int i = 0; i < contatos.size(); i++) {
                Contato contato = contatos.get(i);
                String endereco = formatarEndereco(contato.getEndereco());

                modelo.addRow(new Object[]{contato.getNome(), contato.getTelefone(), endereco});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao listar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String formatarEndereco(Endereco endereco) {
        String logradouro = endereco.getLogradouro();
        String cidade = endereco.getCidade();
        String numero = endereco.getNumero();
        String bairro = endereco.getBairro();
        String estado = endereco.getEstado();

        String enderecoFormatado = logradouro + ", " + numero
                + " - " + bairro + ", " + cidade + "/" + estado;

        return enderecoFormatado;
    }

    public Contato contatoSelecionado() {
        int linha = tabela.getSelectedRow();

        if (linha == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um contato na tabela", "Nenhum contato selecionado", JOptionPane.INFORMATION_MESSAGE);
            return null;
        }

        return contatos.get(linha);
    }

    public void editarContato() {
        Contato c = contatoSelecionado();
        if (c != null) {
            abrirFormulario(c);
        }
    }

    public void apagarContato() {
        Contato contato = contatoSelecionado();

        if (contato == null) {
            return;
        }

        int opc = JOptionPane.showConfirmDialog(null, "Apagar o contato " + contato.getNome() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opc == JOptionPane.YES_OPTION) {
            try {
                dao.apagar(contato.getId());
                renderizarTabela();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, "Erro ao apagar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void abrirFormulario(Contato contato) {
        Contato atual = contato;
        while (true) {
            Contato dados = pedirDados(atual);
            if (dados == null) {
                return;
            }

            try {
                if (atual == null) {
                    dao.cadastrar(dados);
                } else {
                    dao.editar(dados);
                }
                renderizarTabela();
                return;
            } catch (SQLException e) {
                if (e.getErrorCode() == 1062) {
                    JOptionPane.showMessageDialog(null, "Este telefone já está cadastrado!", "Telefone repetido", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
                atual = dados;
            }
        }
    }

    public Contato pedirDados(Contato contato) {
        JTextField txtNome = new JTextField(20);
        JTextField txtTelefone = new JTextField(20);
        JTextField txtLogradouro = new JTextField(20);
        JTextField txtNumero = new JTextField(20);
        JTextField txtBairro = new JTextField(20);
        JTextField txtCidade = new JTextField(20);
        JComboBox<String> cbEstado = new JComboBox<>(estados);

        if (contato != null) {
            txtNome.setText(contato.getNome());
            txtTelefone.setText(contato.getTelefone());
            txtLogradouro.setText(contato.getEndereco().getLogradouro());
            txtNumero.setText(contato.getEndereco().getNumero());
            txtBairro.setText(contato.getEndereco().getBairro());
            txtCidade.setText(contato.getEndereco().getCidade());
            cbEstado.setSelectedItem(contato.getEndereco().getEstado());
        }

        JPanel painel = new JPanel(new GridLayout(0, 2, 8, 8));
        painel.add(new JLabel("Nome:"));
        painel.add(txtNome);
        painel.add(new JLabel("Telefone:"));
        painel.add(txtTelefone);
        painel.add(new JLabel("Logradouro:"));
        painel.add(txtLogradouro);
        painel.add(new JLabel("Número:"));
        painel.add(txtNumero);
        painel.add(new JLabel("Bairro:"));
        painel.add(txtBairro);
        painel.add(new JLabel("Cidade:"));
        painel.add(txtCidade);
        painel.add(new JLabel("Estado:"));
        painel.add(cbEstado);

        String tituloJanela = (contato == null) ? "Novo contato" : "Editar contato";

        while (true) {
            int opc = JOptionPane.showConfirmDialog(null, painel, tituloJanela,
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

            if (opc != JOptionPane.OK_OPTION) {
                return null;
            }

            String nome = txtNome.getText().trim();
            String telefone = txtTelefone.getText().trim();
            String logradouro = txtLogradouro.getText().trim();
            String numero = txtNumero.getText().trim();
            String bairro = txtBairro.getText().trim();
            String cidade = txtCidade.getText().trim();
            String estado = (String) cbEstado.getSelectedItem();

            if (nome.isEmpty() || telefone.isEmpty() || logradouro.isEmpty()
                    || numero.isEmpty() || bairro.isEmpty() || cidade.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos!", "Atenção", JOptionPane.WARNING_MESSAGE);
                continue;
            }

            int idContato = 0;
            int idEndereco = 0;
            if (contato != null) {
                idContato = contato.getId();
                idEndereco = contato.getEndereco().getId();
            }

            Endereco endereco = new Endereco(idEndereco, logradouro, numero, bairro, cidade, estado);
            return new Contato(idContato, nome, telefone, endereco);
        }
    }
}

