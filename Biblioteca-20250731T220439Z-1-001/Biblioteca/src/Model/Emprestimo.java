package Model;

public class Emprestimo {
    private int id_emprestimo;
    private int id_aluno;
    private int id_livro;
    private double price;

    public Emprestimo(int id_emprestimo, int alunoIdAluno, int livroIdLivro, double preço) {
        this.id_emprestimo = id_emprestimo;
        this.id_aluno = alunoIdAluno;
        this.id_livro = livroIdLivro;
        this.price = preço;
    }

    public Emprestimo(int id_aluno, int id_livro, double price) {
        this.id_aluno = id_aluno;
        this.id_livro = id_livro;
        this.price = price;
    }

    public int getId_emprestimo() {
        return id_emprestimo;
    }

    public void setId_emprestimo(int id_emprestimo) {
        this.id_emprestimo = id_emprestimo;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getId_livro() {
        return id_livro;
    }

    public void setId_livro(int id_livro) {
        this.id_livro = id_livro;
    }

    public int getId_aluno() {
        return id_aluno;
    }

    public void setId_aluno(int id_aluno) {
        this.id_aluno = id_aluno;
    }

    @Override
    public String toString() {
        return "Emprestimo [ID_Emprestimo=" + id_emprestimo + ", ID_Aluno=" + id_aluno + ", ID_livro=" + id_livro +
                ", Preço=" +price+ "]";
    }
}
