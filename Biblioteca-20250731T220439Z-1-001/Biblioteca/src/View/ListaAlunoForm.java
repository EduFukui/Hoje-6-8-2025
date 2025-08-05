package View;

import Controller.AlunoController;
import Model.Aluno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListaAlunoForm extends JInternalFrame {

    private AlunoController controller;
    private JTable tabelaAluno;
    private DefaultTableModel tableModel;
    private JButton btnAtualizar, btnRemover, btnBuscar;
    private JTextField txtBuscaNome;

    public ListaAlunoForm(AlunoController controller) { // Altere o tipo do parâmetro
        super("Lista de Alunos", true, true, true, true);
        this.controller = controller; // Atribui o novo controller

        setSize(850, 500);
        setLayout(new BorderLayout());

        String[] colunas = {"ID", "Nome", "Idade", "Telefone"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaAluno = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaAluno);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelAcoes = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtBuscaNome = new JTextField(20);
        btnBuscar = new JButton("Buscar por Nome");
        btnAtualizar = new JButton("Atualizar Tabela");
        btnRemover = new JButton("Remover Selecionado");

        panelAcoes.add(new JLabel("Nome:"));
        panelAcoes.add(txtBuscaNome);
        panelAcoes.add(btnBuscar);
        panelAcoes.add(btnAtualizar);
        panelAcoes.add(btnRemover);
        add(panelAcoes, BorderLayout.NORTH);

        btnAtualizar.addActionListener(e -> carregarAlunoNaTabela());
        btnRemover.addActionListener(e -> removerAlunoSelecionado());
        btnBuscar.addActionListener(e -> buscarAlunoPorNome());

    }


    private void carregarAlunoNaTabela() {
        tableModel.setRowCount(0); // Limpa as linhas existentes na tabela
        List<Aluno> aluno = controller.listarTodosAlunos(); // Busca todos os aluno
        System.out.println(aluno.getFirst().getId());
        for (Aluno a : aluno) {
            System.out.println(a.getId());
            tableModel.addRow(new Object[]{
                    a.getId(),
                    a.getNome(),
                    a.getIdade(),
                    a.getTelefone()
            });
        }
    }


    private void removerAlunoSelecionado() {
        int selectedRow = tabelaAluno.getSelectedRow(); // Obtém a linha selecionada
        if (selectedRow >= 0) { // Verifica se alguma linha foi selecionada
            int idaluno = (int) tableModel.getValueAt(selectedRow, 0); // Obtém o ID da célula da tabela

            // Confirmação antes de remover
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Tem certeza que deseja remover o Aluno ID: " + idaluno + "?",
                    "Confirmar Remoção", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    controller.removerAlunos(idaluno); // Chama o controller para remover
                    JOptionPane.showMessageDialog(this, "Aluno removido com sucesso!");
                    carregarAlunoNaTabela(); // Atualiza a tabela após a remoção
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Erro ao remover Aluno: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um Aluno para remover.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }


    private void buscarAlunoPorNome() {
        String nomeBusca = txtBuscaNome.getText().trim(); // Obtém o texto do campo de busca
        tableModel.setRowCount(0); // Limpa a tabela

        List<Aluno> aluno;
        if (nomeBusca.isEmpty()) {
            // Se o campo de busca estiver vazio, lista todos
            aluno = controller.listarTodosAlunos();
        } else {
            // Caso contrário, busca por nome
            aluno = controller.buscarAlunoPorNome(nomeBusca);
        }

        if (aluno.isEmpty() && !nomeBusca.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhum Aluno encontrado com o nome: '" + nomeBusca + "'", "Busca", JOptionPane.INFORMATION_MESSAGE);
        }

        for (Aluno b : aluno) {
            tableModel.addRow(new Object[]{
                    b.getId(),
                    b.getNome(),
                    b.getIdade(),
                    b.getTelefone()
            });
        }
    }
}
