package View;

import Controller.EmprestimoController;
import Model.Emprestimo;


import javax.swing.*;
import java.awt.*;

import java.time.LocalDate; // caso queria usar data
import java.time.format.DateTimeParseException; // caso queria usar datetime

public class CadastrarEmprestimoForm extends JInternalFrame {

    private EmprestimoController controller;
    private JTextField txtId, txtIDAluno, txtLivro, txtPreço;
    private JButton btnSalvar, btnBuscar;
    private Integer emprestimoIDParaEdicao;

    public CadastrarEmprestimoForm(EmprestimoController controller, Integer emprestimoID) {
        super("Cadastro de Emprestimo", true, true, true, true); // Título, redimensionável, fechável, maximizável, iconificável
        this.controller = controller;
        this.emprestimoIDParaEdicao = emprestimoID;

        setSize(500, 350); // Tamanho da janela interna
        setLayout(new GridBagLayout()); // Layout para organizar os componentes
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 40, 5, 40); // Espaçamento entre os componentes
        gbc.fill = GridBagConstraints.HORIZONTAL; // Preenche o espaço horizontalmente

        int row = 0; // Contador de linhas para o layout

        // Campo ID
        gbc.gridx = 0; gbc.gridy = row;
        add(new JLabel("ID:"), gbc);
        gbc.gridx = 1; gbc.gridy = row;
        txtId = new JTextField(10);
        txtId.setEditable(false); // ID não pode ser editado diretamente, apenas buscado
        add(txtId, gbc);
        gbc.gridx = 2; gbc.gridy = row;

        //Botao buscar
        btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarEmprestimp()); // Adiciona ação ao botão Buscar
        add(btnBuscar, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("ID do Aluno:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        txtIDAluno = new JTextField(20);
        add(txtIDAluno, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("ID do Livro:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        txtLivro = new JTextField(20); // Preenche com a data atual por padrão
        add(txtLivro, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("Preço:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        txtPreço = new JTextField(20);
        add(txtPreço, gbc);
        row++;

        // Botão Salvar
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 3; // Ocupa 3 colunas
        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvarEmprestimo()); // Adiciona ação ao botão Salvar
        add(btnSalvar, gbc);


        if (emprestimoIDParaEdicao != null) {
            carregarEmprestimoParaEdição(emprestimoIDParaEdicao);
            txtId.setText(String.valueOf(emprestimoIDParaEdicao));
            btnBuscar.setEnabled(false); // Desabilita o botão buscar se já está editando
        }
    }

    private void buscarEmprestimp() {
        String idStr = JOptionPane.showInputDialog(this, "Digite o ID do Emprestimo para buscar:");
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);
                carregarEmprestimoParaEdição(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido. Por favor, digite um número.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void carregarEmprestimoParaEdição(int id) {
        try {
            Emprestimo empre = controller.buscarEmprestimoPorId(id);
            if (empre != null) {
                txtId.setText(String.valueOf(empre.getId_emprestimo()));
                txtIDAluno.setText(String.valueOf(empre.getId_aluno()));
                txtLivro.setText(String.valueOf(empre.getId_livro()));
                txtPreço.setText(String.valueOf(empre.getPrice()));
                emprestimoIDParaEdicao = empre.getId_emprestimo(); // Define o ID para indicar que é uma edição
                System.out.println(empre.getId_aluno());
            } else {
                JOptionPane.showMessageDialog(this, "Emprestimo com ID " + id + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                limparCampos(); // Limpa os campos se não encontrar
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar Emprestimo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salvarEmprestimo() {
        try {
            int idAluno = Integer.parseInt(txtIDAluno.getText().trim());
            int idLivro = Integer.parseInt(txtLivro.getText().trim());
            int preco = Integer.parseInt(txtPreço.getText().trim());

            if (emprestimoIDParaEdicao == null) { // Se emprestimoIDParaEdicao é null, é um novo cadastro
                controller.cadastroEmprestimo(idAluno, idLivro, preco);
                JOptionPane.showMessageDialog(this, "Aluno cadastrado com sucesso!");
            } else { // Caso contrário, é uma atualização
                controller.atualizarEmprestimo(emprestimoIDParaEdicao, idAluno, idLivro, preco);
                JOptionPane.showMessageDialog(this, "Aluno atualizado com sucesso!");
            }
            this.dispose(); // Fecha a janela após a operação bem-sucedida
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar aluno: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtIDAluno.setText("");
        txtLivro.setText("");
        txtPreço.setText("");
        emprestimoIDParaEdicao = null; // Reseta para modo de novo cadastro
        btnBuscar.setEnabled(true); // Habilita o botão buscar novamente
    }
}
