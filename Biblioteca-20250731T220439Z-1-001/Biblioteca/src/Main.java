import Controller.AlunoController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import Controller.EmprestimoController;
import Controller.LivroController;
import Model.Aluno;
import Model.DAO.EmprestimoDAO;
import Model.DAO.LivroDAO;
import Model.Emprestimo;
import View.*;
//import View.ListaAlunoForm;

public class Main extends JFrame {

    private JDesktopPane desktopPane;
    private AlunoController alunoController;
    private LivroController livroController;
    private EmprestimoController emprestimoController;


    public Main() {
        super("Sistema de Gerenciamento de Alunos");
        this.alunoController = new AlunoController();

        LivroDAO dao = new LivroDAO();
        this.livroController = new LivroController(dao);

        EmprestimoDAO daoo = new EmprestimoDAO();
        this.emprestimoController = new EmprestimoController(daoo);


        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        desktopPane = new JDesktopPane();
        setContentPane(desktopPane);

        createMenuBar();
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuAluno = new JMenu("Alunos");
        JMenu menuEmprestimo = new JMenu("Emprestimo");
        JMenu menuLivro = new JMenu("Livro");

        JMenuItem itemCadastrarAluno = new JMenuItem("Cadastrar aluno");
        JMenuItem itemCadastrarEmprestimo = new JMenuItem("Cadastrar Emprestimo");
        JMenuItem itemCadastrarLivro = new JMenuItem("Cadastrar Livro");
        JMenuItem itemListarALuno = new JMenuItem("Listar Aluno");
        JMenuItem itemListaLivro = new JMenuItem("Listar Livro");
        JMenuItem itemListarEmprestimo = new JMenuItem("Listar Emprestimos");

        itemCadastrarAluno.addActionListener(e -> openAlunoForm(null));
        itemCadastrarEmprestimo.addActionListener(e -> openEmprestimoForm(null));
        itemCadastrarLivro.addActionListener(e -> openLivroForm(null));
        itemListarALuno.addActionListener(e -> openListaAlunoPanel());
        itemCadastrarLivro.addActionListener(e -> openListaLivroPanel());
        itemListarEmprestimo.addActionListener(e -> openListaEmprestimoPanel());

        menuAluno.add(itemCadastrarAluno);
        menuEmprestimo.add(itemCadastrarEmprestimo);
        menuLivro.add(itemCadastrarLivro);
        menuAluno.add(itemListarALuno);
        menuLivro.add(itemListaLivro);
        menuEmprestimo.add(itemListarEmprestimo);

        menuBar.add(menuAluno);
        menuBar.add(menuEmprestimo);
        menuBar.add(menuLivro);

        JMenu menuSair = new JMenu("Sair");
        JMenuItem itemSair = new JMenuItem("Sair do Sistema");
        itemSair.addActionListener(e -> System.exit(0));

        menuSair.add(itemSair);
        menuBar.add(menuSair);

        setJMenuBar(menuBar);
    }

    private void openAlunoForm(Integer idAluno) {
        CadastrarAlunoForm alunoForm = new CadastrarAlunoForm(alunoController, idAluno);
        desktopPane.add(alunoForm);
        alunoForm.setVisible(true);
        alunoForm.toFront();
    }
    private void openEmprestimoForm(Integer idEmpre) {
        CadastrarEmprestimoForm empre = new CadastrarEmprestimoForm(emprestimoController, idEmpre);
        desktopPane.add(empre);
        empre.setVisible(true);
        empre.toFront();
    }
    private void openLivroForm(Integer idLivro) {
        CadastrarLivroForm livro = new CadastrarLivroForm(livroController, idLivro);
        desktopPane.add(livro);
        livro.setVisible(true);
        livro.toFront();
    }


   private void openListaAlunoPanel() {
       ListaAlunoForm listaaluno = new ListaAlunoForm(alunoController);
       desktopPane.add(listaaluno);
       listaaluno.setVisible(true);
       listaaluno.toFront();
   }

    private void openListaLivroPanel() {
        ListaLivroForm listaaluno = new ListaLivroForm(livroController);
        desktopPane.add(listaaluno);
        listaaluno.setVisible(true);
        listaaluno.toFront();
    }

    private void openListaEmprestimoPanel() {
        ListaEmprestimoForm listaaluno = new ListaEmprestimoForm(emprestimoController);
        desktopPane.add(listaaluno);
        listaaluno.setVisible(true);
        listaaluno.toFront();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main().setVisible(true);
        });
    }
}