package View;

import Controller.EmprestimoController;
import Model.Emprestimo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListaEmprestimoForm extends JInternalFrame {

    private EmprestimoController controller;
    private JTable tabelaEmprestimo;
    private DefaultTableModel tableModel;
    private JButton btnAtualizar, btnRemover, btnBuscar;
    private JTextField txtBuscaPreco;

    public ListaEmprestimoForm(EmprestimoController controller) {
        super("Lista de Empréstimos", true, true, true, true);
        this.controller = controller;

        setSize(850, 500);
        setLayout(new BorderLayout());

        String[] colunas = {"ID", "ID Aluno", "ID Livro", "Preço"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaEmprestimo = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaEmprestimo);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscaPreco = new JTextField(20);
        btnBuscar = new JButton("Buscar por Preço");
        btnAtualizar = new JButton("Atualizar Tabela");
        btnRemover = new JButton("Remover Selecionado");

        panelAcoes.add(new JLabel("Preço:"));
        panelAcoes.add(txtBuscaPreco);
        panelAcoes.add(btnBuscar);
        panelAcoes.add(btnAtualizar);
        panelAcoes.add(btnRemover);
        add(panelAcoes, BorderLayout.NORTH);

        btnAtualizar.addActionListener(e -> carregarEmprestimosNaTabela());
        btnRemover.addActionListener(e -> removerEmprestimoSelecionado());
        btnBuscar.addActionListener(e -> buscarEmprestimoPorPreco());
    }

    private void carregarEmprestimosNaTabela() {
        tableModel.setRowCount(0);
        List<Emprestimo> emprestimos = controller.listarTodosEmprestimos();
        for (Emprestimo e : emprestimos) {
            tableModel.addRow(new Object[]{
                    e.getId_emprestimo(),
                    e.getId_aluno(),
                    e.getId_livro(),
                    e.getPrice()
            });
        }
    }

    private void removerEmprestimoSelecionado() {
        int selectedRow = tabelaEmprestimo.getSelectedRow();
        if (selectedRow >= 0) {
            int idEmprestimo = (int) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja remover o Empréstimo ID: " + idEmprestimo + "?",
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    controller.removerEmprestimos(idEmprestimo);
                    JOptionPane.showMessageDialog(this, "Empréstimo removido com sucesso!");
                    carregarEmprestimosNaTabela();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Erro ao remover empréstimo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um empréstimo para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscarEmprestimoPorPreco() {
        String precoBusca = txtBuscaPreco.getText().trim();
        tableModel.setRowCount(0);

        List<Emprestimo> emprestimos;
        if (precoBusca.isEmpty()) {
            emprestimos = controller.listarTodosEmprestimos();
        } else {
            emprestimos = controller.buscarEmprestimoPorPreço(precoBusca);
        }

        if (emprestimos.isEmpty() && !precoBusca.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum empréstimo encontrado com o preço: '" + precoBusca + "'", "Busca", JOptionPane.INFORMATION_MESSAGE);
        }

        for (Emprestimo e : emprestimos) {
            tableModel.addRow(new Object[]{
                    e.getId_emprestimo(),
                    e.getId_aluno(),
                    e.getId_livro(),
                    e.getPrice()
            });
        }
    }
}
