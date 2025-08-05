package View;

import Controller.LivroController;
import Model.Livro;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListaLivroForm extends JInternalFrame {

    private LivroController controller;
    private JTable tabelaLivro;
    private DefaultTableModel tableModel;
    private JButton btnAtualizar, btnRemover, btnBuscar;
    private JTextField txtBuscaTitulo;

    public ListaLivroForm(LivroController controller) {
        super("Lista de Livros", true, true, true, true);
        this.controller = controller;

        setSize(850, 500);
        setLayout(new BorderLayout());

        // Colunas da tabela
        String[] colunas = {"ID", "Título", "Gênero", "Autor", "ISBN"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // impede edição direta na tabela
            }
        };
        tabelaLivro = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaLivro);
        add(scrollPane, BorderLayout.CENTER);

        // Painel superior com botões e campo de busca
        JPanel panelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscaTitulo = new JTextField(20);
        btnBuscar = new JButton("Buscar por Título");
        btnAtualizar = new JButton("Atualizar Tabela");
        btnRemover = new JButton("Remover Selecionado");

        panelAcoes.add(new JLabel("Título:"));
        panelAcoes.add(txtBuscaTitulo);
        panelAcoes.add(btnBuscar);
        panelAcoes.add(btnAtualizar);
        panelAcoes.add(btnRemover);
        add(panelAcoes, BorderLayout.NORTH);

        // Listeners dos botões
        btnAtualizar.addActionListener(e -> carregarLivrosNaTabela());
        btnRemover.addActionListener(e -> removerLivroSelecionado());
        btnBuscar.addActionListener(e -> buscarLivroPorTitulo());

        // Carrega livros ao abrir
        carregarLivrosNaTabela();
    }

    private void carregarLivrosNaTabela() {
        tableModel.setRowCount(0);
        List<Livro> livros = controller.listarTodosLivros();
        for (Livro l : livros) {
            tableModel.addRow(new Object[]{
                    l.getId_livro(),
                    l.getTitulo(),
                    l.getGenero(),
                    l.getAutor(),
                    l.getISBN()
            });
        }
    }

    private void removerLivroSelecionado() {
        int selectedRow = tabelaLivro.getSelectedRow();
        if (selectedRow >= 0) {
            int idLivro = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja remover o Livro ID: " + idLivro + "?",
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    controller.removerLivros(idLivro);
                    JOptionPane.showMessageDialog(this, "Livro removido com sucesso!");
                    carregarLivrosNaTabela();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Erro ao remover livro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um livro para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscarLivroPorTitulo() {
        String tituloBusca = txtBuscaTitulo.getText().trim();
        tableModel.setRowCount(0);

        List<Livro> livros;
        if (tituloBusca.isEmpty()) {
            livros = controller.listarTodosLivros();
        } else {
            livros = controller.buscarLivroPorNome(tituloBusca);
        }

        if (livros.isEmpty() && !tituloBusca.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Nenhum livro encontrado com o título: '" + tituloBusca + "'",
                    "Busca", JOptionPane.INFORMATION_MESSAGE);
        }

        for (Livro l : livros) {
            tableModel.addRow(new Object[]{
                    l.getId_livro(),
                    l.getTitulo(),
                    l.getGenero(),
                    l.getAutor(),
                    l.getISBN()
            });
        }
    }
}
