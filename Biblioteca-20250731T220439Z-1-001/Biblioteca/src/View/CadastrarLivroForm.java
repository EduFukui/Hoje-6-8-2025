package View;

import Controller.LivroController;
import Model.Livro;

import javax.swing.*;
import java.awt.*;

public class CadastrarLivroForm  extends JInternalFrame {

    private LivroController controller;
    private JTextField txtId, txtTitulo, txtgenero, txtAutor,txtISBN;
    private JButton btnSalvar, btnBuscar;
    private Integer LivroIDParaEdicao;

    public CadastrarLivroForm(LivroController controller, Integer alunoID) {
        super("Cadastro de Livro", true, true, true, true); // Título, redimensionável, fechável, maximizável, iconificável
        this.controller = controller;
        this.LivroIDParaEdicao = alunoID;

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
        btnBuscar.addActionListener(e -> buscarLivro()); // Adiciona ação ao botão Buscar
        add(btnBuscar, gbc);
        row++;


        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("Titulo:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        txtTitulo = new JTextField(20);
        add(txtTitulo, gbc);
        row++;


        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("Genero:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2;
        txtgenero = new JTextField(20); // Preenche com a data atual por padrão
        add(txtgenero, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("Autor:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        txtAutor = new JTextField(20);
        add(txtAutor, gbc);
        row++;

        gbc.gridx = 0;
        gbc.gridy = row;
        add(new JLabel("ISBN:"), gbc);
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.gridwidth = 2; // Ocupa 2 colunas
        txtISBN = new JTextField(20);
        add(txtISBN, gbc);
        row++;

        // Botão Salvar
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 3; // Ocupa 3 colunas
        btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> salvarAluno()); // Adiciona ação ao botão Salvar
        add(btnSalvar, gbc);

        // Se um ID foi passado, carrega o dinossauro para edição
        if (LivroIDParaEdicao != null) {
            carregarLivroParaEdição(LivroIDParaEdicao);
            txtId.setText(String.valueOf(LivroIDParaEdicao));
            btnBuscar.setEnabled(false); // Desabilita o botão buscar se já está editando
        }
    }

    private void buscarLivro() {
        String idStr = JOptionPane.showInputDialog(this, "Digite o ID do Livro para buscar:");
        if (idStr != null && !idStr.trim().isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);
                carregarLivroParaEdição(id);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido. Por favor, digite um número.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void carregarLivroParaEdição(int id) {
        try {
            Livro livro = controller.buscarLivroPorId(id);
            if (livro != null) {
                txtId.setText(String.valueOf(livro.getId_livro()));
                txtTitulo.setText(livro.getTitulo());
                txtgenero.setText(String.valueOf(livro.getGenero()));
                txtAutor.setText(livro.getAutor());
                txtISBN.setText(livro.getISBN());
                LivroIDParaEdicao = livro.getId_livro(); // Define o ID para indicar que é uma edição
            } else {
                JOptionPane.showMessageDialog(this, "Livro com ID " + id + " não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                limparCampos(); // Limpa os campos se não encontrar
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao buscar livro: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void salvarAluno() {
        try {
            String titulo = txtTitulo.getText().trim();
            String genero = txtgenero.getText().trim();
            String autor = txtAutor.getText().trim();
            String ISBN = txtISBN.getText().trim();

            if (LivroIDParaEdicao == null) { // Se LivroIDParaEdicao é null, é um novo cadastro
                controller.cadastroLivro(titulo, genero, autor,ISBN);
                JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
            } else { // Caso contrário, é uma atualização
                System.out.println(LivroIDParaEdicao);
                controller.atualizarLivro(LivroIDParaEdicao, titulo, genero, autor,ISBN);
                JOptionPane.showMessageDialog(this, "Livro atualizado com sucesso!");
            }
            this.dispose(); // Fecha a janela após a operação bem-sucedida
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar Livro: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtgenero.setText("");
        txtAutor.setText("");
        txtISBN.setText("");
        LivroIDParaEdicao = null; // Reseta para modo de novo cadastro
        btnBuscar.setEnabled(true); // Habilita o botão buscar novamente
    }
}
